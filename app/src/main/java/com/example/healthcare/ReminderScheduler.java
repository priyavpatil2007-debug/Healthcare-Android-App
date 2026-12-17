package com.example.healthcare;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/** Daily medicine reminders: stored on the phone and scheduled with AlarmManager. */
public final class ReminderScheduler {

    public static final String CHANNEL_ID = "medicine_channel";
    private static final String PREF = "REMINDERS";
    private static final String KEY = "items";

    public static final class Reminder {
        public int id;
        public String name;
        public int hour, minute;
    }

    private ReminderScheduler() {}

    public static void ensureChannel(Context c) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(CHANNEL_ID, "Medicine reminders",
                    NotificationManager.IMPORTANCE_HIGH);
            ch.setDescription("Daily reminders to take your medicines");
            NotificationManager nm = c.getSystemService(NotificationManager.class);
            if (nm != null) nm.createNotificationChannel(ch);
        }
    }

    public static List<Reminder> list(Context c) {
        List<Reminder> out = new ArrayList<>();
        try {
            JSONArray arr = new JSONArray(prefs(c).getString(KEY, "[]"));
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                Reminder r = new Reminder();
                r.id = o.getInt("id");
                r.name = o.getString("name");
                r.hour = o.getInt("hour");
                r.minute = o.getInt("minute");
                out.add(r);
            }
        } catch (JSONException ignored) {
        }
        return out;
    }

    public static boolean exists(Context c, int id) {
        for (Reminder r : list(c)) if (r.id == id) return true;
        return false;
    }

    public static Reminder add(Context c, String name, int hour, int minute) {
        Reminder r = new Reminder();
        r.id = (int) (System.currentTimeMillis() & 0x7fffffff);
        r.name = name; r.hour = hour; r.minute = minute;
        List<Reminder> all = list(c);
        all.add(r);
        save(c, all);
        schedule(c, r.id, r.name, r.hour, r.minute);
        return r;
    }

    public static void remove(Context c, int id) {
        List<Reminder> all = list(c);
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).id == id) { all.remove(i); break; }
        }
        save(c, all);
        cancel(c, id);
    }

    public static void rescheduleAll(Context c) {
        for (Reminder r : list(c)) schedule(c, r.id, r.name, r.hour, r.minute);
    }

    /** Schedules the NEXT occurrence of hour:minute (the receiver schedules the following day). */
    public static void schedule(Context c, int id, String name, int hour, int minute) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;

        Calendar t = Calendar.getInstance();
        t.set(Calendar.HOUR_OF_DAY, hour);
        t.set(Calendar.MINUTE, minute);
        t.set(Calendar.SECOND, 0);
        t.set(Calendar.MILLISECOND, 0);
        if (t.getTimeInMillis() <= System.currentTimeMillis()) t.add(Calendar.DAY_OF_YEAR, 1);

        Intent i = new Intent(c, ReminderReceiver.class);
        i.putExtra("id", id);
        i.putExtra("medicine", name);
        i.putExtra("hour", hour);
        i.putExtra("minute", minute);
        PendingIntent pi = PendingIntent.getBroadcast(c, id, i,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, t.getTimeInMillis(), pi);
    }

    private static void cancel(Context c, int id) {
        AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        PendingIntent pi = PendingIntent.getBroadcast(c, id, new Intent(c, ReminderReceiver.class),
                PendingIntent.FLAG_NO_CREATE | PendingIntent.FLAG_IMMUTABLE);
        if (pi != null && am != null) {
            am.cancel(pi);
            pi.cancel();
        }
    }

    public static String formatTime(int hour, int minute) {
        int h12 = hour % 12 == 0 ? 12 : hour % 12;
        return String.format(java.util.Locale.US, "%d:%02d %s", h12, minute, hour < 12 ? "AM" : "PM");
    }

    private static void save(Context c, List<Reminder> all) {
        JSONArray arr = new JSONArray();
        try {
            for (Reminder r : all) {
                JSONObject o = new JSONObject();
                o.put("id", r.id); o.put("name", r.name); o.put("hour", r.hour); o.put("minute", r.minute);
                arr.put(o);
            }
        } catch (JSONException ignored) {
        }
        prefs(c).edit().putString(KEY, arr.toString()).apply();
    }

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }
}
