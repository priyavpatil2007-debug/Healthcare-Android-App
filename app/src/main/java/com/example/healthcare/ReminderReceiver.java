package com.example.healthcare;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import androidx.core.app.NotificationCompat;

public class ReminderReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String medicine = intent.getStringExtra("medicine");
        int id = intent.getIntExtra("id", -1);
        int hour = intent.getIntExtra("hour", -1);
        int minute = intent.getIntExtra("minute", 0);

        ReminderScheduler.ensureChannel(context);

        PendingIntent open = PendingIntent.getActivity(context, 0,
                new Intent(context, SplashScreenActivity.class),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(context, ReminderScheduler.CHANNEL_ID)
                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle("💊 Medicine Reminder")
                        .setContentText("Time to take: " + medicine)
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setContentIntent(open)
                        .setAutoCancel(true);

        NotificationManager manager =
                (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager != null) manager.notify(id == -1 ? 1 : id, builder.build());

        // repeat every day - but only if the reminder has not been deleted meanwhile
        if (id != -1 && hour >= 0 && ReminderScheduler.exists(context, id)) {
            ReminderScheduler.schedule(context, id, medicine, hour, minute);
        }
    }
}
