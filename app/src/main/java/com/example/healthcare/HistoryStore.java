package com.example.healthcare;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/** Keeps the last symptom checks on the phone (works offline, nothing leaves the device). */
public final class HistoryStore {

    private static final String PREF = "HISTORY";
    private static final String KEY = "items";
    private static final int MAX = 50;

    public static final class Entry {
        public long time;
        public String disease;
        public int pct;
        public int urgency;
        public List<String> symptoms = new ArrayList<>();
    }

    private HistoryStore() {}

    public static void add(Context c, HealthKnowledge.Diagnosis d) {
        try {
            JSONArray old = new JSONArray(prefs(c).getString(KEY, "[]"));
            JSONArray out = new JSONArray();

            JSONObject o = new JSONObject();
            o.put("time", d.time);
            o.put("disease", d.topId());
            o.put("pct", d.topPct());
            o.put("urgency", d.urgency);
            JSONArray syms = new JSONArray();
            for (String s : d.symptomIds) syms.put(s);
            o.put("symptoms", syms);
            out.put(o);

            for (int i = 0; i < old.length() && out.length() < MAX; i++) out.put(old.get(i));
            prefs(c).edit().putString(KEY, out.toString()).apply();
        } catch (JSONException ignored) {
        }
    }

    public static List<Entry> all(Context c) {
        List<Entry> list = new ArrayList<>();
        try {
            JSONArray arr = new JSONArray(prefs(c).getString(KEY, "[]"));
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                Entry e = new Entry();
                e.time = o.optLong("time");
                e.disease = o.optString("disease", "Normal");
                e.pct = o.optInt("pct");
                e.urgency = o.optInt("urgency");
                JSONArray s = o.optJSONArray("symptoms");
                if (s != null) for (int j = 0; j < s.length(); j++) e.symptoms.add(s.optString(j));
                list.add(e);
            }
        } catch (JSONException ignored) {
        }
        return list;
    }

    public static void clear(Context c) {
        prefs(c).edit().remove(KEY).apply();
    }

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
    }
}
