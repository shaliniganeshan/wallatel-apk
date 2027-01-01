package com.wallatel.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** Shows one reminder notification. Tapping it opens Wallatel on the right screen. */
public class ReminderReceiver extends BroadcastReceiver {

    static final String CHANNEL = "reminders";

    @Override
    public void onReceive(Context c, Intent in) {
        NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm == null) return;

        NotificationChannel ch = new NotificationChannel(CHANNEL, "Payment reminders",
                NotificationManager.IMPORTANCE_HIGH);
        ch.setDescription("EMIs, card dues, SIPs, insurance, money to collect and salary day");
        nm.createNotificationChannel(ch);

        Intent open = new Intent(c, MainActivity.class);
        open.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        String screen = in.getStringExtra("open");
        if (screen != null && !screen.isEmpty()) open.putExtra("open", screen);
        int id = in.getIntExtra("id", 0);
        PendingIntent tap = PendingIntent.getActivity(c, 2000 + id, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        String title = in.getStringExtra("title");
        String body = in.getStringExtra("body");
        if (title == null) title = "Wallatel";
        if (body == null) body = "";

        Notification n = new Notification.Builder(c, CHANNEL)
                .setSmallIcon(R.drawable.ic_stat)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(new Notification.BigTextStyle().bigText(body))
                .setAutoCancel(true)
                .setContentIntent(tap)
                .build();
        try {
            nm.notify(1000 + id, n);
        } catch (SecurityException ignored) { }
    }
}
