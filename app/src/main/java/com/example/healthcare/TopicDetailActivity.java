package com.example.healthcare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/** Shows any knowledge-base page: a disease ("disease"), a first aid topic ("firstaid") or "vaccines". */
public class TopicDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic_detail);

        String type = getIntent().getStringExtra("type");
        String id = getIntent().getStringExtra("id");
        String lang = UiUtil.lang(this);

        HealthKnowledge.Topic topic;
        if ("disease".equals(type)) {
            topic = HealthKnowledge.diseaseTopic(HealthKnowledge.disease(id), lang);
        } else if ("vaccines".equals(type)) {
            topic = HealthKnowledge.VACCINES;
        } else {
            topic = HealthKnowledge.topicById(id);
        }
        if (topic == null) {
            finish();
            return;
        }

        UiUtil.setupHeader(this, topic.emoji + " " + topic.title(lang));
        LinearLayout box = findViewById(R.id.detailContainer);

        // intro card
        LinearLayout intro = UiUtil.addCard(this, box);
        TextView big = UiUtil.text(this, topic.emoji, 44, UiUtil.TEXT, false);
        intro.addView(big);
        intro.addView(UiUtil.text(this, topic.title(lang), 22, UiUtil.TEXT, true));
        if (!"en".equals(lang)) {
            intro.addView(UiUtil.text(this, topic.en, 13, UiUtil.MUTED, false));
        }
        TextView sub = UiUtil.text(this, topic.subtitle, 15, 0xFF334155, false);
        sub.setLineSpacing(0, 1.15f);
        intro.addView(sub, UiUtil.matchWrap(this, 8));

        if (topic.urgency >= 2) {
            Button call = new Button(this);
            call.setText("🚑 Call 108");
            call.setTextColor(0xFFFFFFFF);
            call.setBackgroundTintList(android.content.res.ColorStateList.valueOf(UiUtil.RED));
            call.setOnClickListener(v -> UiUtil.dial(this, "108"));
            intro.addView(call, UiUtil.matchWrap(this, 12));
        }

        for (HealthKnowledge.Section s : topic.sections) {
            UiUtil.addSection(this, box, s);
        }

        if ("disease".equals(type)) {
            final String did = id;
            Button check = new Button(this);
            check.setText("🩺 Check my symptoms");
            check.setOnClickListener(v -> {
                Intent i = new Intent(this, BottomNavigation.class);
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(i);
            });
            box.addView(check, UiUtil.matchWrap(this, 12));
        }

        TextView disc = UiUtil.text(this, "General health information only - not a substitute for a doctor. In an emergency call 108.", 12, UiUtil.MUTED, false);
        disc.setGravity(android.view.Gravity.CENTER);
        box.addView(disc, UiUtil.matchWrap(this, 16));
    }
}
