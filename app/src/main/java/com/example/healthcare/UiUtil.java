package com.example.healthcare;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;
import java.util.Locale;

/** Small helpers used by many screens so the UI code stays short and consistent. */
public final class UiUtil {

    public static final int BLUE = 0xFF0F4C81;
    public static final int GREEN = 0xFF16A34A;
    public static final int AMBER = 0xFFF59E0B;
    public static final int RED = 0xFFDC2626;
    public static final int TEXT = 0xFF0F172A;
    public static final int MUTED = 0xFF64748B;

    private UiUtil() {}

    public static int dp(Context c, float v) {
        return Math.round(v * c.getResources().getDisplayMetrics().density);
    }

    /** "en", "hi" or "mr" - follows the app language the user picked. */
    public static String lang(Context c) {
        String s = c.getResources().getConfiguration().getLocales().get(0).getLanguage();
        if ("hi".equals(s) || "mr".equals(s)) return s;
        return "en";
    }

    public static GradientDrawable rounded(Context c, int fill, float radiusDp) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(fill);
        g.setCornerRadius(dp(c, radiusDp));
        return g;
    }

    public static GradientDrawable rounded(Context c, int fill, float radiusDp, int stroke, float strokeDp) {
        GradientDrawable g = rounded(c, fill, radiusDp);
        g.setStroke(dp(c, strokeDp), stroke);
        return g;
    }

    public static int urgencyColor(int urgency) {
        if (urgency >= 2) return RED;
        if (urgency == 1) return AMBER;
        return GREEN;
    }

    public static TextView text(Context c, CharSequence s, float sp, int color, boolean bold) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(sp);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        return t;
    }

    public static LinearLayout.LayoutParams matchWrap(Context c, int topDp) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        p.topMargin = dp(c, topDp);
        return p;
    }

    /** White rounded card (vertical LinearLayout) added to [parent]. */
    public static LinearLayout addCard(Context c, LinearLayout parent) {
        LinearLayout card = new LinearLayout(c);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(rounded(c, 0xFFFFFFFF, 16));
        card.setElevation(dp(c, 2));
        int pad = dp(c, 16);
        card.setPadding(pad, pad, pad, pad);
        parent.addView(card, matchWrap(c, 12));
        return card;
    }

    public static void addBullets(Context c, LinearLayout parent, List<String> items, String bullet, int color) {
        for (String it : items) {
            TextView t = text(c, bullet + "  " + it, 15, color, false);
            t.setLineSpacing(0, 1.15f);
            LinearLayout.LayoutParams lp = matchWrap(c, 6);
            parent.addView(t, lp);
        }
    }

    /** Renders one knowledge-base section as a card (green = do, red = don't, amber = warning, blue = info). */
    public static void addSection(Context c, LinearLayout parent, HealthKnowledge.Section s) {
        int color; String icon; String bullet;
        switch (s.style) {
            case "do":   color = GREEN; icon = "✅"; bullet = "•"; break;
            case "dont": color = RED;   icon = "🚫"; bullet = "•"; break;
            case "warn": color = 0xFFB45309; icon = "⚠️"; bullet = "•"; break;
            default:     color = BLUE;  icon = "ℹ️"; bullet = "•"; break;
        }
        LinearLayout card = addCard(c, parent);
        card.addView(text(c, icon + "  " + s.heading, 17, color, true));
        addBullets(c, card, s.items, bullet, TEXT);
    }

    /** Pads [v] so its content is not hidden behind the status bar (edge-to-edge on Android 15+). */
    public static void applyTopInset(final View v) {
        final int top = v.getPaddingTop();
        ViewCompat.setOnApplyWindowInsetsListener(v, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(view.getPaddingLeft(), top + bars.top, view.getPaddingRight(), view.getPaddingBottom());
            return insets;
        });
        ViewCompat.requestApplyInsets(v);
    }

    /** Pads [v] so its content is not hidden behind the navigation bar. */
    public static void applyBottomInset(final View v) {
        final int bottom = v.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(v, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), bottom + bars.bottom);
            return insets;
        });
        ViewCompat.requestApplyInsets(v);
    }

    /** Fills the shared header (@layout/view_header) and wires the back arrow. */
    public static void setupHeader(final Activity a, String title) {
        TextView t = a.findViewById(R.id.headerTitle);
        View back = a.findViewById(R.id.btnBack);
        View bar = a.findViewById(R.id.headerBar);
        if (t != null) t.setText(title);
        if (back != null) back.setOnClickListener(v -> a.finish());
        if (bar != null) applyTopInset(bar);
    }

    public static void dial(Context c, String number) {
        try {
            c.startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + number)));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(c, "No phone app found", Toast.LENGTH_SHORT).show();
        }
    }

    public static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase(Locale.ROOT) + s.substring(1);
    }
}
