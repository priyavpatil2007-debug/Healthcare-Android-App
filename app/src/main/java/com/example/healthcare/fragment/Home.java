package com.example.healthcare.fragment;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.AssetFileDescriptor;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import androidx.fragment.app.Fragment;

import com.example.healthcare.HealthKnowledge;
import com.example.healthcare.LocalProfile;
import com.example.healthcare.R;
import com.example.healthcare.ResultActivity;
import com.example.healthcare.UiUtil;
import com.example.healthcare.activity_emergrncy;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ServerValue;
import com.google.firebase.database.ValueEventListener;

import org.tensorflow.lite.Interpreter;

import java.io.FileInputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class Home extends Fragment {

    /** Output order of the on-device TFLite model. */
    private static final String[] ML_ORDER = {
            "Diabetes", "HeartDisease", "KidneyDisease", "Fever", "Malaria", "Pneumonia", "Anemia", "Normal"
    };

    private EditText age;
    private TextView txtSelected, txtGreeting;
    private LinearLayout symptomContainer;
    private ChipGroup severityGroup, durationGroup;
    private Button checkDisease;

    private DatabaseReference databaseReference;
    private Interpreter tflite;

    private final Map<String, Chip> chips = new LinkedHashMap<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        age = view.findViewById(R.id.age);
        txtSelected = view.findViewById(R.id.txtSelected);
        txtGreeting = view.findViewById(R.id.txtGreeting);
        TextView txtTip = view.findViewById(R.id.txtTip);
        symptomContainer = view.findViewById(R.id.symptomContainer);
        severityGroup = view.findViewById(R.id.severityGroup);
        durationGroup = view.findViewById(R.id.durationGroup);
        checkDisease = view.findViewById(R.id.checkdisease);
        FloatingActionButton sosButton = view.findViewById(R.id.sosButton);

        UiUtil.applyTopInset(view.findViewById(R.id.topBar));

        try {
            databaseReference = FirebaseDatabase.getInstance().getReference("PredictionResults");
        } catch (Exception e) {
            databaseReference = null;
        }

        // SOS button
        Animation pulseAnim = AnimationUtils.loadAnimation(requireContext(), R.anim.pulse);
        sosButton.startAnimation(pulseAnim);
        sosButton.setOnClickListener(v -> startActivity(new Intent(getActivity(), activity_emergrncy.class)));

        // Language switch (AppCompat per-app language: recreates screens and remembers the choice)
        view.findViewById(R.id.langHindi).setOnClickListener(v -> setAppLanguage("hi"));
        view.findViewById(R.id.langMarathi).setOnClickListener(v -> setAppLanguage("mr"));
        view.findViewById(R.id.langEnglish).setOnClickListener(v -> setAppLanguage("en"));

        txtTip.setText(HealthKnowledge.tipOfTheDay(System.currentTimeMillis()));

        buildSymptomChips(inflater);
        updateSelectedCount();
        showGreeting();

        // on-device AI model (optional signal for the scoring engine)
        try {
            tflite = new Interpreter(loadModelFile());
        } catch (Exception e) {
            tflite = null;
        }

        Animation buttonAnim = AnimationUtils.loadAnimation(requireContext(), R.anim.button_click);
        checkDisease.setOnClickListener(v -> {
            v.startAnimation(buttonAnim);
            v.postDelayed(this::predictDisease, 150);
        });

        return view;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (tflite != null) {
            tflite.close();
            tflite = null;
        }
    }

    // ---------------------------------------------------------------- UI

    private void setAppLanguage(String code) {
        AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(code));
    }

    private void buildSymptomChips(LayoutInflater inflater) {
        String lang = UiUtil.lang(requireContext());
        symptomContainer.removeAllViews();
        chips.clear();

        for (String[] g : HealthKnowledge.GROUPS) {
            TextView title = UiUtil.text(requireContext(), HealthKnowledge.pick(lang, g[1], g[2], g[3]),
                    13, UiUtil.MUTED, true);
            LinearLayout.LayoutParams tp = UiUtil.matchWrap(requireContext(), 14);
            symptomContainer.addView(title, tp);

            ChipGroup group = new ChipGroup(requireContext());
            for (HealthKnowledge.Symptom s : HealthKnowledge.SYMPTOMS.values()) {
                if (!s.group.equals(g[0])) continue;
                Chip chip = (Chip) inflater.inflate(R.layout.item_symptom_chip, group, false);
                chip.setText(s.name(lang));
                chip.setTag(s.id);
                chip.setOnCheckedChangeListener((b, checked) -> updateSelectedCount());
                group.addView(chip);
                chips.put(s.id, chip);
            }
            symptomContainer.addView(group, UiUtil.matchWrap(requireContext(), 0));
        }
    }

    private void updateSelectedCount() {
        int n = 0;
        for (Chip c : chips.values()) if (c.isChecked()) n++;
        txtSelected.setText(n == 0 ? "" : getString(R.string.selected_count, n));
    }

    private void showGreeting() {
        String name = LocalProfile.get(requireContext(), "name");
        applyProfile(name, LocalProfile.get(requireContext(), "age"));

        if (!TextUtils.isEmpty(name)) return;

        // profile not stored on this phone yet (e.g. registered before this update) - fetch once
        FirebaseUser u = null;
        try {
            u = FirebaseAuth.getInstance().getCurrentUser();
        } catch (Exception ignored) {
        }
        if (u == null) return;

        FirebaseDatabase.getInstance().getReference("Patients").child(u.getUid())
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot s) {
                        if (!isAdded() || !s.exists()) return;
                        LocalProfile.save(requireContext(),
                                s.child("name").getValue(String.class),
                                s.child("age").getValue(String.class),
                                s.child("gender").getValue(String.class),
                                s.child("village").getValue(String.class),
                                s.child("disease").getValue(String.class),
                                s.child("emergency").getValue(String.class),
                                s.child("email").getValue(String.class));
                        applyProfile(s.child("name").getValue(String.class), s.child("age").getValue(String.class));
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });
    }

    private void applyProfile(String name, String ageValue) {
        if (txtGreeting == null) return;
        if (!TextUtils.isEmpty(name)) {
            txtGreeting.setText(getString(R.string.greeting_hello, name.trim().split(" ")[0]));
        }
        if (age != null && TextUtils.isEmpty(age.getText()) && !TextUtils.isEmpty(ageValue)) {
            age.setText(ageValue);
        }
    }

    // ------------------------------------------------------------ prediction

    private MappedByteBuffer loadModelFile() throws Exception {
        AssetFileDescriptor fd = requireContext().getAssets().openFd("disease_model.tflite");
        FileInputStream in = new FileInputStream(fd.getFileDescriptor());
        FileChannel channel = in.getChannel();
        return channel.map(FileChannel.MapMode.READ_ONLY, fd.getStartOffset(), fd.getDeclaredLength());
    }

    private static float f(Set<String> sel, String id) {
        return sel.contains(id) ? 1f : 0f;
    }

    /** Runs the original TFLite model; returns its top disease id (or null) and stores its confidence (0..1). */
    private String runModel(int ageValue, Set<String> sel, float[] confOut) {
        if (tflite == null) return null;
        try {
            float[][] input = new float[][]{{
                    ageValue, f(sel, "fever"), f(sel, "cough"), f(sel, "fatigue"), f(sel, "breathing"),
                    f(sel, "urination"), f(sel, "dizziness"), f(sel, "chills"), f(sel, "weightloss")
            }};
            float[][] output = new float[1][8];
            tflite.run(input, output);

            int best = 0;
            for (int i = 1; i < 8; i++) if (output[0][i] > output[0][best]) best = i;
            confOut[0] = Math.max(0f, Math.min(1f, output[0][best]));
            return ML_ORDER[best];
        } catch (Exception e) {
            return null;
        }
    }

    private void predictDisease() {
        if (!isAdded()) return;

        Set<String> selected = new LinkedHashSet<>();
        for (Map.Entry<String, Chip> e : chips.entrySet()) {
            if (e.getValue().isChecked()) selected.add(e.getKey());
        }
        if (selected.isEmpty()) {
            Toast.makeText(getContext(), R.string.select_one_symptom, Toast.LENGTH_SHORT).show();
            return;
        }

        int userAge;
        try {
            userAge = Integer.parseInt(age.getText().toString().trim());
        } catch (NumberFormatException e) {
            userAge = -1;
        }
        if (userAge < 1 || userAge > 120) {
            age.setError(getString(R.string.enter_valid_age));
            age.requestFocus();
            return;
        }

        int severity = severityGroup.getCheckedChipId() == R.id.sevSevere ? 2
                : severityGroup.getCheckedChipId() == R.id.sevModerate ? 1 : 0;
        int cid = durationGroup.getCheckedChipId();
        int duration = cid == R.id.dur0 ? 0 : cid == R.id.dur2 ? 2 : cid == R.id.dur3 ? 3 : 1;

        float[] conf = new float[1];
        String mlId = runModel(userAge, selected, conf);

        HealthKnowledge.Diagnosis dg = HealthKnowledge.diagnose(selected, userAge, severity, duration, mlId, conf[0]);

        // anonymous result log (same node the app already used)
        try {
            if (databaseReference != null) {
                Map<String, Object> row = new HashMap<>();
                row.put("age", String.valueOf(userAge));
                row.put("disease", dg.topId());
                row.put("confidence", dg.topPct());
                row.put("urgency", dg.urgency);
                row.put("symptoms", HealthKnowledge.join(",", dg.symptomIds));
                row.put("time", ServerValue.TIMESTAMP);
                databaseReference.push().setValue(row);
            }
        } catch (Exception ignored) {
        }

        Intent intent = new Intent(getActivity(), ResultActivity.class);
        intent.putExtra("diagnosis", dg);
        startActivity(intent);
        if (getActivity() != null) {
            getActivity().overridePendingTransition(R.anim.fade_in, android.R.anim.fade_out);
        }
    }
}
