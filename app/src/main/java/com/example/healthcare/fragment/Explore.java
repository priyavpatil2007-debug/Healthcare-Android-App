package com.example.healthcare.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.healthcare.HealthKnowledge;
import com.example.healthcare.HealthToolsActivity;
import com.example.healthcare.HistoryActivity;
import com.example.healthcare.LibraryActivity;
import com.example.healthcare.MapsActivity;
import com.example.healthcare.MedicineAcitivty;
import com.example.healthcare.R;
import com.example.healthcare.TopicDetailActivity;
import com.example.healthcare.UiUtil;
import com.example.healthcare.activity_emergrncy;

/** Hub of extra features. */
public class Explore extends Fragment {

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_explore, container, false);
        UiUtil.applyTopInset(view.findViewById(R.id.exploreHeader));

        LinearLayout box = view.findViewById(R.id.exploreContent);
        final Context c = requireContext();

        // Tip of the day
        LinearLayout tip = UiUtil.addCard(c, box);
        tip.addView(UiUtil.text(c, "💡 Health tip of the day", 14, UiUtil.BLUE, true));
        tip.addView(UiUtil.text(c, HealthKnowledge.tipOfTheDay(System.currentTimeMillis()), 15, UiUtil.TEXT, false), UiUtil.matchWrap(c, 6));

        // Emergency strip
        LinearLayout sos = new LinearLayout(c);
        sos.setOrientation(LinearLayout.HORIZONTAL);
        sos.setGravity(Gravity.CENTER_VERTICAL);
        sos.setBackground(UiUtil.rounded(c, UiUtil.RED, 16));
        int pad = UiUtil.dp(c, 16);
        sos.setPadding(pad, pad, pad, pad);
        sos.addView(UiUtil.text(c, "🚨", 28, 0xFFFFFFFF, false));
        LinearLayout t = new LinearLayout(c);
        t.setOrientation(LinearLayout.VERTICAL);
        t.setPadding(UiUtil.dp(c, 12), 0, 0, 0);
        t.addView(UiUtil.text(c, "Emergency help", 17, 0xFFFFFFFF, true));
        t.addView(UiUtil.text(c, "Call 108, share location, helplines", 13, 0xFFFFE4E6, false));
        sos.addView(t);
        sos.setOnClickListener(v -> startActivity(new Intent(getActivity(), activity_emergrncy.class)));
        box.addView(sos, UiUtil.matchWrap(c, 12));

        String[][] items = {
                {"📚", "Disease Library", "21 conditions: symptoms, diet, care"},
                {"🚑", "First Aid Guide", "Snake bite, burns, CPR & more"},
                {"🧮", "Health Tools", "BMI, BP, sugar, water tracker"},
                {"💊", "Medicine Reminders", "Never miss a dose"},
                {"🗂", "My Health History", "Past symptom checks"},
                {"🏥", "Nearby Hospitals", "Find care on the map"},
                {"💉", "Vaccination Guide", "Child & pregnancy schedule"},
                {"☎️", "Helpline Numbers", "108, 112, 102 and more"},
        };
        final Runnable[] actions = {
                () -> open(LibraryActivity.class, "mode", "diseases"),
                () -> open(LibraryActivity.class, "mode", "firstaid"),
                () -> open(HealthToolsActivity.class, null, null),
                () -> open(MedicineAcitivty.class, null, null),
                () -> open(HistoryActivity.class, null, null),
                () -> open(MapsActivity.class, null, null),
                () -> {
                    Intent i = new Intent(getActivity(), TopicDetailActivity.class);
                    i.putExtra("type", "vaccines");
                    startActivity(i);
                },
                () -> open(activity_emergrncy.class, null, null),
        };

        for (int i = 0; i < items.length; i += 2) {
            LinearLayout row = new LinearLayout(c);
            row.setOrientation(LinearLayout.HORIZONTAL);
            for (int j = i; j < i + 2 && j < items.length; j++) {
                final int idx = j;
                LinearLayout card = new LinearLayout(c);
                card.setOrientation(LinearLayout.VERTICAL);
                card.setBackground(UiUtil.rounded(c, 0xFFFFFFFF, 16));
                card.setElevation(UiUtil.dp(c, 2));
                card.setPadding(pad, pad, pad, pad);
                card.addView(UiUtil.text(c, items[j][0], 30, UiUtil.TEXT, false));
                card.addView(UiUtil.text(c, items[j][1], 16, UiUtil.TEXT, true), UiUtil.matchWrap(c, 6));
                TextView sub = UiUtil.text(c, items[j][2], 12, UiUtil.MUTED, false);
                card.addView(sub, UiUtil.matchWrap(c, 2));
                card.setOnClickListener(v -> actions[idx].run());

                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
                int m = UiUtil.dp(c, 6);
                lp.setMargins(j % 2 == 0 ? 0 : m, 0, j % 2 == 0 ? m : 0, 0);
                row.addView(card, lp);
            }
            box.addView(row, UiUtil.matchWrap(c, 12));
        }

        TextView disc = UiUtil.text(c, "ArogyaAI is for health education. It does not replace a doctor.", 12, UiUtil.MUTED, false);
        disc.setGravity(Gravity.CENTER);
        box.addView(disc, UiUtil.matchWrap(c, 20));
        return view;
    }

    private void open(Class<?> cls, String key, String value) {
        Intent i = new Intent(getActivity(), cls);
        if (key != null) i.putExtra(key, value);
        startActivity(i);
    }
}
