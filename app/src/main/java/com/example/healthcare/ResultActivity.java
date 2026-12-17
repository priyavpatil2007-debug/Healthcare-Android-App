package com.example.healthcare;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ResultActivity extends AppCompatActivity {

    private HealthKnowledge.Diagnosis dg;
    private HealthKnowledge.Disease top;
    private String lang;

    private TextView txtDisease, txtDiseaseSub, txtConfidence, txtLoading, txtEmoji;
    private ProgressBar progressConfidence, aiLoader;
    private ImageView imgDisease;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @SuppressWarnings("deprecation")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        UiUtil.applyTopInset(findViewById(R.id.root));

        Object extra = getIntent().getSerializableExtra("diagnosis");
        if (!(extra instanceof HealthKnowledge.Diagnosis)) {
            finish();
            return;
        }
        dg = (HealthKnowledge.Diagnosis) extra;
        lang = UiUtil.lang(this);
        top = HealthKnowledge.disease(dg.unclear ? "Normal" : dg.topId());

        txtDisease = findViewById(R.id.txtDisease);
        txtDiseaseSub = findViewById(R.id.txtDiseaseSub);
        txtConfidence = findViewById(R.id.txtConfidence);
        txtLoading = findViewById(R.id.txtLoading);
        txtEmoji = findViewById(R.id.txtEmoji);
        progressConfidence = findViewById(R.id.progressConfidence);
        aiLoader = findViewById(R.id.aiLoader);
        imgDisease = findViewById(R.id.imgDisease);

        // Save once (not again after rotation)
        if (savedInstanceState == null) {
            HistoryStore.add(this, dg);
            getSharedPreferences("AI_RESULT", MODE_PRIVATE).edit()
                    .putString("disease", dg.topId())
                    .putInt("pct", dg.topPct())
                    .putInt("urgency", dg.urgency)
                    .putLong("time", dg.time)
                    .apply();
        }

        wireButtons();

        handler.postDelayed(this::showResult, 1400);
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    private void showResult() {
        aiLoader.setVisibility(View.GONE);
        txtLoading.setText("Analysis Complete");
        findViewById(R.id.resultContent).setVisibility(View.VISIBLE);

        // headline
        txtDisease.setText(dg.unclear ? "No clear match" : top.name(lang));
        txtDiseaseSub.setText(top.description);
        setDiseaseIcon(top);
        animateConfidence(dg.unclear ? 0 : dg.topPct());

        // urgency
        int color = UiUtil.urgencyColor(dg.urgency);
        Button risk = findViewById(R.id.btnRisk);
        risk.setText(HealthKnowledge.urgencyShort(dg.urgency));
        risk.setBackgroundTintList(ColorStateList.valueOf(color));

        View banner = findViewById(R.id.urgencyBanner);
        banner.setBackground(UiUtil.rounded(this, color, 16));
        TextView bt = findViewById(R.id.txtUrgencyTitle);
        TextView bm = findViewById(R.id.txtUrgencyMsg);
        String icon = dg.urgency >= 2 ? "🚨 " : dg.urgency == 1 ? "🩺 " : "🏠 ";
        bt.setText(icon + HealthKnowledge.urgencyLabel(dg.urgency));
        if (!dg.redFlags.isEmpty()) {
            bm.setText(HealthKnowledge.join("\n", dg.redFlags));
        } else if (dg.urgency >= 2) {
            bm.setText("Please visit a hospital or call 108 now.");
        } else if (dg.urgency == 1) {
            bm.setText("Visit a doctor or your nearest health centre within 1-2 days.");
        } else {
            bm.setText("Rest, drink fluids and watch your symptoms. See a doctor if they get worse.");
        }
        if (dg.urgency >= 2) {
            Button call = findViewById(R.id.btnCall108);
            call.setVisibility(View.VISIBLE);
            call.setOnClickListener(v -> UiUtil.dial(this, "108"));
        }

        fillCards();
    }

    private void fillCards() {
        LinearLayout box = findViewById(R.id.dynamicContainer);
        box.removeAllViews();

        // other possible conditions
        if (dg.matches.size() > 0) {
            LinearLayout card = UiUtil.addCard(this, box);
            card.addView(UiUtil.text(this, "📊  Possible conditions (tap to read)", 16, UiUtil.BLUE, true));
            for (HealthKnowledge.Match m : dg.matches) {
                final HealthKnowledge.Disease d = HealthKnowledge.disease(m.id);
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.VERTICAL);
                row.setPadding(0, UiUtil.dp(this, 10), 0, 0);

                LinearLayout line = new LinearLayout(this);
                line.setOrientation(LinearLayout.HORIZONTAL);
                TextView name = UiUtil.text(this, d.emoji + "  " + d.name(lang), 15, UiUtil.TEXT, true);
                line.addView(name, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
                line.addView(UiUtil.text(this, m.pct + "%", 15, UiUtil.BLUE, true));
                row.addView(line);

                ProgressBar pb = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
                pb.setMax(100);
                pb.setProgress(m.pct);
                pb.setProgressTintList(ColorStateList.valueOf(UiUtil.BLUE));
                row.addView(pb, UiUtil.matchWrap(this, 4));

                row.setOnClickListener(v -> openDetails(d.id));
                card.addView(row);
            }
        }

        // what the user reported
        LinearLayout rep = UiUtil.addCard(this, box);
        rep.addView(UiUtil.text(this, "📝  You reported", 16, UiUtil.BLUE, true));
        List<String> names = new ArrayList<>();
        for (String id : dg.symptomIds) {
            HealthKnowledge.Symptom s = HealthKnowledge.SYMPTOMS.get(id);
            if (s != null) names.add(s.name(lang));
        }
        rep.addView(UiUtil.text(this, HealthKnowledge.join(", ", names), 15, UiUtil.TEXT, false), UiUtil.matchWrap(this, 6));
        String[] sev = {"Mild", "Moderate", "Severe"};
        String[] dur = {"started today", "1-3 days", "4-7 days", "over a week"};
        rep.addView(UiUtil.text(this, "Age " + dg.age + "  •  " + sev[Math.max(0, Math.min(2, dg.severity))]
                + "  •  " + dur[Math.max(0, Math.min(3, dg.duration))], 13, UiUtil.MUTED, false), UiUtil.matchWrap(this, 6));

        // advice
        if (!top.precautions.isEmpty()) {
            LinearLayout adv = UiUtil.addCard(this, box);
            adv.addView(UiUtil.text(this, "✅  What you can do now", 16, UiUtil.GREEN, true));
            UiUtil.addBullets(this, adv, top.precautions, "•", UiUtil.TEXT);
        }
        if (!top.whenDoctor.isEmpty()) {
            LinearLayout w = UiUtil.addCard(this, box);
            w.addView(UiUtil.text(this, "⚠️  See a doctor if", 16, 0xFFB45309, true));
            UiUtil.addBullets(this, w, top.whenDoctor, "•", UiUtil.TEXT);
            if (!top.specialist.isEmpty()) {
                w.addView(UiUtil.text(this, "Which doctor: " + top.specialist, 13, UiUtil.MUTED, false), UiUtil.matchWrap(this, 10));
            }
        }
    }

    private void wireButtons() {
        final String id = top.id;
        findViewById(R.id.btnFirstAid).setOnClickListener(v -> {
            Intent i = new Intent(this, FirstAidActivity.class);
            i.putExtra("disease", id);
            startActivity(i);
        });
        findViewById(R.id.btnMedicine).setOnClickListener(v -> {
            Intent i = new Intent(this, MedicineAcitivty.class);
            i.putExtra("disease", id);
            startActivity(i);
        });
        findViewById(R.id.btnDiet).setOnClickListener(v -> {
            Intent i = new Intent(this, DietActivity.class);
            i.putExtra("disease", id);
            startActivity(i);
        });
        findViewById(R.id.btnHospital).setOnClickListener(v -> startActivity(new Intent(this, MapsActivity.class)));
        findViewById(R.id.btnLearn).setOnClickListener(v -> openDetails(id));
        findViewById(R.id.btnShare).setOnClickListener(v -> shareReport());
    }

    private void openDetails(String diseaseId) {
        Intent i = new Intent(this, TopicDetailActivity.class);
        i.putExtra("type", "disease");
        i.putExtra("id", diseaseId);
        startActivity(i);
    }

    private void shareReport() {
        List<String> names = new ArrayList<>();
        for (String id : dg.symptomIds) {
            HealthKnowledge.Symptom s = HealthKnowledge.SYMPTOMS.get(id);
            if (s != null) names.add(s.en);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ArogyaAI Symptom Report\n");
        sb.append(DateFormat.getDateTimeInstance().format(new Date(dg.time))).append("\n\n");
        sb.append("Age: ").append(dg.age).append("\n");
        sb.append("Symptoms: ").append(HealthKnowledge.join(", ", names)).append("\n");
        sb.append("Possible condition: ").append(dg.unclear ? "No clear match" : top.en)
                .append(dg.unclear ? "" : " (" + dg.topPct() + "% symptom match)").append("\n");
        sb.append("Advice: ").append(HealthKnowledge.urgencyLabel(dg.urgency)).append("\n");
        for (String r : dg.redFlags) sb.append("! ").append(r).append("\n");
        sb.append("\nGeneral guidance only - not a medical diagnosis.");

        Intent send = new Intent(Intent.ACTION_SEND);
        send.setType("text/plain");
        send.putExtra(Intent.EXTRA_TEXT, sb.toString());
        startActivity(Intent.createChooser(send, "Share report"));
    }

    private void animateConfidence(int value) {
        ValueAnimator animator = ValueAnimator.ofInt(0, value);
        animator.setDuration(1200);
        animator.addUpdateListener(a -> {
            int p = (int) a.getAnimatedValue();
            progressConfidence.setProgress(p);
            txtConfidence.setText(p + "%");
        });
        animator.start();
    }

    private void setDiseaseIcon(HealthKnowledge.Disease d) {
        int res;
        switch (d.id) {
            case "Fever": res = R.drawable.ic_fever; break;
            case "Diabetes": res = R.drawable.ic_diabetes; break;
            case "Anemia": res = R.drawable.ic_anemia; break;
            case "Pneumonia": res = R.drawable.ic_lung; break;
            case "HeartDisease": res = R.drawable.ic_heart; break;
            case "Malaria": res = R.drawable.ic_malaria; break;
            case "Normal": res = R.drawable.ic_normal; break;
            default: res = 0;
        }
        if (res != 0) {
            imgDisease.setImageResource(res);
            imgDisease.setVisibility(View.VISIBLE);
            txtEmoji.setVisibility(View.GONE);
        } else {
            txtEmoji.setText(d.emoji);
            txtEmoji.setVisibility(View.VISIBLE);
            imgDisease.setVisibility(View.GONE);
        }
    }
}
