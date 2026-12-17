package com.example.healthcare;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

/** Searchable list: mode "diseases" (Disease Library) or "firstaid" (First Aid Guide). */
public class LibraryActivity extends AppCompatActivity {

    private LinearLayout list;
    private String mode, lang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_library);

        mode = getIntent().getStringExtra("mode");
        if (mode == null) mode = "diseases";
        lang = UiUtil.lang(this);

        boolean diseases = mode.equals("diseases");
        UiUtil.setupHeader(this, diseases ? "📚 Disease Library" : "🚑 First Aid Guide");
        list = findViewById(R.id.listContainer);

        EditText search = findViewById(R.id.etSearch);
        search.setHint(diseases ? "Search diseases or symptoms..." : "Search snake bite, burns, CPR...");
        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void afterTextChanged(Editable s) { render(s.toString()); }
        });

        render("");
    }

    private void render(String query) {
        list.removeAllViews();
        String q = query.trim().toLowerCase(Locale.ROOT);
        int shown = 0;

        if (mode.equals("diseases")) {
            for (HealthKnowledge.Disease d : HealthKnowledge.DISEASES.values()) {
                if (d.id.equals("Normal")) continue;
                if (!q.isEmpty() && !matchesDisease(d, q)) continue;
                addRow(d.emoji, d.name(lang), d.description, d.urgency, "disease", d.id);
                shown++;
            }
        } else {
            for (HealthKnowledge.Topic t : HealthKnowledge.FIRST_AID) {
                if (!q.isEmpty() && !matchesTopic(t, q)) continue;
                addRow(t.emoji, t.title(lang), t.subtitle, t.urgency, "firstaid", t.id);
                shown++;
            }
        }
        if (shown == 0) {
            TextView none = UiUtil.text(this, "Nothing found. Try another word.", 15, UiUtil.MUTED, false);
            none.setPadding(UiUtil.dp(this, 8), UiUtil.dp(this, 24), 0, 0);
            list.addView(none);
        }
    }

    private boolean matchesDisease(HealthKnowledge.Disease d, String q) {
        for (String a : d.aliases) if (a.contains(q)) return true;
        for (String sid : d.weights.keySet()) {
            HealthKnowledge.Symptom s = HealthKnowledge.SYMPTOMS.get(sid);
            if (s != null && (s.en.toLowerCase(Locale.ROOT).contains(q) || s.hi.contains(q) || s.mr.contains(q))) return true;
        }
        return false;
    }

    private boolean matchesTopic(HealthKnowledge.Topic t, String q) {
        for (String a : t.aliases) if (a.contains(q)) return true;
        return t.subtitle.toLowerCase(Locale.ROOT).contains(q);
    }

    private void addRow(String emoji, String title, String subtitle, int urgency, final String type, final String id) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setBackground(UiUtil.rounded(this, 0xFFFFFFFF, 14));
        row.setElevation(UiUtil.dp(this, 2));
        row.setGravity(android.view.Gravity.CENTER_VERTICAL);
        int pad = UiUtil.dp(this, 14);
        row.setPadding(pad, pad, pad, pad);

        TextView em = UiUtil.text(this, emoji, 30, UiUtil.TEXT, false);
        em.setPadding(0, 0, UiUtil.dp(this, 12), 0);
        row.addView(em);

        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.addView(UiUtil.text(this, title, 17, UiUtil.TEXT, true));
        TextView sub = UiUtil.text(this, subtitle, 13, UiUtil.MUTED, false);
        sub.setMaxLines(2);
        sub.setEllipsize(android.text.TextUtils.TruncateAt.END);
        col.addView(sub);
        row.addView(col, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        if (urgency >= 2) {
            TextView dot = UiUtil.text(this, "🚨", 18, UiUtil.RED, false);
            row.addView(dot);
        }

        row.setOnClickListener(v -> {
            Intent i = new Intent(this, TopicDetailActivity.class);
            i.putExtra("type", type);
            i.putExtra("id", id);
            startActivity(i);
        });
        list.addView(row, UiUtil.matchWrap(this, 10));
    }
}
