package com.wallatel.app;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Keeps the list of upcoming reminders the page sends, and sets one alarm per reminder.
 * Alarms are set again after the phone restarts (see BootReceiver).
 */
public final class Reminders {

    static final String PREFS = "wallatel";
    private static final int MAX = 200;

    private Reminders() { }

    static void save(Context c, String json) {
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString("reminders", json).apply();
    }

    static void scheduleAll(Context c) {
        SharedPreferences p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;

        int old = p.getInt("count", 0);
        for (int i = 0; i < old; i++) am.cancel(pending(c, i, null, null, null));

        int n = 0;
        try {
            JSONArray list = new JSONArray(p.getString("reminders", "[]"));
            long now = System.currentTimeMillis();
            for (int i = 0; i < list.length() && n < MAX; i++) {
                JSONObject o = list.getJSONObject(i);
                long at = o.optLong("at", 0);
                if (at <= now) continue;
                PendingIntent pi = pending(c, n, o.optString("title", "Wallatel"), o.optString("body", ""), o.optString("open", ""));
                boolean exact = Build.VERSION.SDK_INT < 31 || am.canScheduleExactAlarms();
                try {
                    // Exact alarms arrive on time even when the phone is idle.
                    if (exact) am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
                    else am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
                } catch (SecurityException e) {
                    am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
                }
                n++;
            }
        } catch (Exception ignored) { }
        p.edit().putInt("count", n).apply();
    }

    private static PendingIntent pending(Context c, int i, String title, String body, String open) {
        Intent in = new Intent(c, ReminderReceiver.class);
        in.setAction("com.wallatel.REMIND");
        in.setData(Uri.parse("wallatel://reminder/" + i));
        if (title != null) {
            in.putExtra("title", title);
            in.putExtra("body", body);
            in.putExtra("id", i);
            in.putExtra("open", open);
        }
        return PendingIntent.getBroadcast(c, i, in,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }
}
