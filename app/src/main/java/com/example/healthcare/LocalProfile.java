package com.example.healthcare;

import android.content.Context;
import android.content.SharedPreferences;

/** Copy of the patient profile kept on the phone so SOS and Home work even without internet. */
public final class LocalProfile {

    private static final String PREF = "PROFILE";

    private LocalProfile() {}

    public static void save(Context c, String name, String age, String gender, String village,
                            String condition, String emergency, String email) {
        c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit()
                .putString("name", name == null ? "" : name)
                .putString("age", age == null ? "" : age)
                .putString("gender", gender == null ? "" : gender)
                .putString("village", village == null ? "" : village)
                .putString("disease", condition == null ? "" : condition)
                .putString("emergency", emergency == null ? "" : emergency)
                .putString("email", email == null ? "" : email)
                .apply();
    }

    public static String get(Context c, String key) {
        return prefs(c).getString(key, "");
    }

    public static void set(Context c, String key, String value) {
        prefs(c).edit().putString(key, value).apply();
    }

    public static void clear(Context c) {
        prefs(c).edit().clear().apply();
    }

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }
}
