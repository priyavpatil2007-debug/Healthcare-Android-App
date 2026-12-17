package com.example.healthcare.fragment;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.healthcare.DietActivity;
import com.example.healthcare.FirstAidActivity;
import com.example.healthcare.HealthKnowledge;
import com.example.healthcare.HistoryActivity;
import com.example.healthcare.MedicineAcitivty;
import com.example.healthcare.R;
import com.example.healthcare.TopicDetailActivity;
import com.example.healthcare.UiUtil;

import java.text.DateFormat;
import java.util.Date;

/** Shows the latest symptom-check result (kept in SharedPreferences "AI_RESULT"). */
public class Report extends Fragment {

    public Report() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_report, container, false);
        UiUtil.applyTopInset(view.findViewById(R.id.reportRoot));

        SharedPreferences prefs = requireActivity().getSharedPreferences("AI_RESULT", android.content.Context.MODE_PRIVATE);
        final String id = prefs.getString("disease", null);

        view.findViewById(R.id.btnHistory).setOnClickListener(v ->
                startActivity(new Intent(getActivity(), HistoryActivity.class)));

        if (id == null) {
            view.findViewById(R.id.emptyState).setVisibility(View.VISIBLE);
            view.findViewById(R.id.reportContent).setVisibility(View.GONE);
            return view;
        }

        String lang = UiUtil.lang(requireContext());
        HealthKnowledge.Disease d = HealthKnowledge.disease(id);

        ((TextView) view.findViewById(R.id.diseaseName)).setText(d.emoji + "  " + d.name(lang));
        int pct = prefs.getInt("pct", 0);
        long time = prefs.getLong("time", 0);
        int urgency = prefs.getInt("urgency", 0);
        String when = time > 0 ? DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT).format(new Date(time)) : "";
        ((TextView) view.findViewById(R.id.txtReportMeta)).setText(when + "  •  " + pct + "% match  •  "
                + HealthKnowledge.urgencyShort(urgency));

        loadPrecautions((LinearLayout) view.findViewById(R.id.precautionContainer), d);

        view.findViewById(R.id.btnMedicine).setOnClickListener(v -> open(MedicineAcitivty.class, id));
        view.findViewById(R.id.btnDiet).setOnClickListener(v -> open(DietActivity.class, id));
        view.findViewById(R.id.btnFirstAidReport).setOnClickListener(v -> open(FirstAidActivity.class, id));
        view.findViewById(R.id.btnLearnReport).setOnClickListener(v -> {
            Intent i = new Intent(getActivity(), TopicDetailActivity.class);
            i.putExtra("type", "disease");
            i.putExtra("id", id);
            startActivity(i);
        });
        return view;
    }

    private void open(Class<?> cls, String id) {
        Intent intent = new Intent(getActivity(), cls);
        intent.putExtra("disease", id);
        startActivity(intent);
    }

    private void loadPrecautions(LinearLayout box, HealthKnowledge.Disease d) {
        box.removeAllViews();
        Animation animation = AnimationUtils.loadAnimation(requireContext(), R.anim.slide_in);

        for (String p : d.precautions) {
            LinearLayout card = new LinearLayout(getContext());
            card.setOrientation(LinearLayout.HORIZONTAL);
            card.setPadding(30, 30, 30, 30);
            card.setBackgroundResource(R.drawable.card_bg);
            card.setLayoutParams(UiUtil.matchWrap(requireContext(), 8));

            TextView tv = new TextView(getContext());
            tv.setText("✔ " + p);
            tv.setTextSize(16);
            tv.setTextColor(UiUtil.TEXT);
            card.addView(tv);

            card.startAnimation(animation);
            box.addView(card);
        }
    }
}
