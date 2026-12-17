package com.example.healthcare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private LinearLayout box;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);
        UiUtil.setupHeader(this, "🗂 My Health History");
        box = findViewById(R.id.historyContainer);

        findViewById(R.id.btnClearHistory).setOnClickListener(v -> {
            new androidx.appcompat.app.AlertDialog.Builder(this)
                    .setTitle("Clear history?")
                    .setMessage("All saved symptom checks on this phone will be deleted.")
                    .setPositiveButton("Delete", (d, w) -> {
                        HistoryStore.clear(this);
                        render();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
        render();
    }

    private void render() {
        box.removeAllViews();
        String lang = UiUtil.lang(this);
        List<HistoryStore.Entry> items = HistoryStore.all(this);
        findViewById(R.id.btnClearHistory).setEnabled(!items.isEmpty());

        if (items.isEmpty()) {
            LinearLayout c = UiUtil.addCard(this, box);
            c.addView(UiUtil.text(this, "No checks yet", 18, UiUtil.TEXT, true));
            c.addView(UiUtil.text(this, "Your symptom checks will appear here so you can track how you feel over time.", 14, UiUtil.MUTED, false), UiUtil.matchWrap(this, 6));
            return;
        }

        for (HistoryStore.Entry e : items) {
            final HealthKnowledge.Disease d = HealthKnowledge.disease(e.disease);
            LinearLayout card = UiUtil.addCard(this, box);

            LinearLayout top = new LinearLayout(this);
            top.setOrientation(LinearLayout.HORIZONTAL);
            top.addView(UiUtil.text(this, d.emoji + "  " + d.name(lang), 17, UiUtil.TEXT, true),
                    new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
            TextView badge = UiUtil.text(this, HealthKnowledge.urgencyShort(e.urgency), 12, 0xFFFFFFFF, true);
            badge.setBackground(UiUtil.rounded(this, UiUtil.urgencyColor(e.urgency), 12));
            int p = UiUtil.dp(this, 8);
            badge.setPadding(p, UiUtil.dp(this, 3), p, UiUtil.dp(this, 3));
            top.addView(badge);
            card.addView(top);

            card.addView(UiUtil.text(this, DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT)
                    .format(new Date(e.time)) + "  •  " + e.pct + "% match", 12, UiUtil.MUTED, false), UiUtil.matchWrap(this, 2));

            List<String> names = new ArrayList<>();
            for (String id : e.symptoms) {
                HealthKnowledge.Symptom s = HealthKnowledge.SYMPTOMS.get(id);
                if (s != null) names.add(s.name(lang));
            }
            card.addView(UiUtil.text(this, HealthKnowledge.join(", ", names), 14, 0xFF334155, false), UiUtil.matchWrap(this, 6));

            card.setOnClickListener(v -> {
                Intent i = new Intent(this, TopicDetailActivity.class);
                i.putExtra("type", "disease");
                i.putExtra("id", d.id);
                startActivity(i);
            });
        }
    }
}
