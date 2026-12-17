package com.example.healthcare.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import androidx.fragment.app.Fragment;

import com.example.healthcare.HistoryActivity;
import com.example.healthcare.LocalProfile;
import com.example.healthcare.MainActivity;
import com.example.healthcare.R;
import com.example.healthcare.UiUtil;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Profile extends Fragment {

    private View root;
    private LinearLayout box;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        root = inflater.inflate(R.layout.fragment_profile, container, false);
        UiUtil.applyTopInset(root.findViewById(R.id.profileHeader));
        box = root.findViewById(R.id.profileContent);

        TextView initial = root.findViewById(R.id.txtInitial);
        initial.setBackground(UiUtil.rounded(requireContext(), 0xFFFFFFFF, 42));

        render();
        refreshFromFirebase();
        return root;
    }

    private void refreshFromFirebase() {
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
                        render();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                    }
                });
    }

    private void render() {
        final Context c = requireContext();
        box.removeAllViews();

        String name = LocalProfile.get(c, "name");
        ((TextView) root.findViewById(R.id.txtProfileName)).setText(name.isEmpty() ? "Your profile" : name);
        ((TextView) root.findViewById(R.id.txtInitial)).setText(name.isEmpty() ? "?" : name.substring(0, 1).toUpperCase());
        String village = LocalProfile.get(c, "village");
        ((TextView) root.findViewById(R.id.txtProfileSub)).setText(
                village.isEmpty() ? LocalProfile.get(c, "email") : "📍 " + village);

        // details
        LinearLayout info = UiUtil.addCard(c, box);
        info.addView(UiUtil.text(c, "Personal details", 17, UiUtil.BLUE, true));
        addRow(info, "Age", LocalProfile.get(c, "age"));
        addRow(info, "Gender", LocalProfile.get(c, "gender"));
        addRow(info, "Known condition", LocalProfile.get(c, "disease"));
        addRow(info, "Email", LocalProfile.get(c, "email"));

        // emergency contact
        LinearLayout em = UiUtil.addCard(c, box);
        em.addView(UiUtil.text(c, "🚨 Emergency contact", 17, UiUtil.RED, true));
        String num = LocalProfile.get(c, "emergency");
        em.addView(UiUtil.text(c, num.isEmpty() ? "Not added yet" : num, 18, UiUtil.TEXT, true), UiUtil.matchWrap(c, 8));
        em.addView(UiUtil.text(c, "Used by the SOS screen to call or message your family with your location.", 12, UiUtil.MUTED, false), UiUtil.matchWrap(c, 4));
        Button edit = new Button(c);
        edit.setText(num.isEmpty() ? "Add number" : "Change number");
        edit.setOnClickListener(v -> editEmergency());
        em.addView(edit, UiUtil.matchWrap(c, 8));

        // language
        LinearLayout lang = UiUtil.addCard(c, box);
        lang.addView(UiUtil.text(c, "🌐 Language / भाषा / भाषा", 17, UiUtil.BLUE, true));
        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.HORIZONTAL);
        String[][] langs = {{"en", "English"}, {"hi", "हिन्दी"}, {"mr", "मराठी"}};
        for (final String[] l : langs) {
            Button b = new Button(c);
            b.setText(l[1]);
            b.setAllCaps(false);
            b.setOnClickListener(v -> AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(l[0])));
            row.addView(b, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        }
        lang.addView(row, UiUtil.matchWrap(c, 8));

        // history + logout
        Button hist = new Button(c);
        hist.setText("🗂 My health history");
        hist.setOnClickListener(v -> startActivity(new Intent(getActivity(), HistoryActivity.class)));
        box.addView(hist, UiUtil.matchWrap(c, 12));

        Button logout = new Button(c);
        logout.setText("Log out");
        logout.setBackgroundTintList(android.content.res.ColorStateList.valueOf(UiUtil.RED));
        logout.setTextColor(0xFFFFFFFF);
        logout.setOnClickListener(v -> new AlertDialog.Builder(c)
                .setTitle("Log out?")
                .setMessage("You can log in again with your email and password.")
                .setPositiveButton("Log out", (d, w) -> logout())
                .setNegativeButton("Cancel", null)
                .show());
        box.addView(logout, UiUtil.matchWrap(c, 12));

        TextView ver = UiUtil.text(c, "ArogyaAI 1.1 - Early disease awareness for rural India", 12, UiUtil.MUTED, false);
        ver.setGravity(Gravity.CENTER);
        box.addView(ver, UiUtil.matchWrap(c, 16));
    }

    private void addRow(LinearLayout parent, String label, String value) {
        Context c = requireContext();
        LinearLayout r = new LinearLayout(c);
        r.setOrientation(LinearLayout.HORIZONTAL);
        TextView l = UiUtil.text(c, label, 14, UiUtil.MUTED, false);
        r.addView(l, new LinearLayout.LayoutParams(UiUtil.dp(c, 130), ViewGroup.LayoutParams.WRAP_CONTENT));
        r.addView(UiUtil.text(c, value.isEmpty() ? "-" : value, 15, UiUtil.TEXT, true));
        parent.addView(r, UiUtil.matchWrap(c, 8));
    }

    private void editEmergency() {
        final Context c = requireContext();
        final EditText input = new EditText(c);
        input.setInputType(InputType.TYPE_CLASS_PHONE);
        input.setHint("Phone number");
        input.setText(LocalProfile.get(c, "emergency"));
        new AlertDialog.Builder(c)
                .setTitle("Emergency contact")
                .setView(input)
                .setPositiveButton("Save", (d, w) -> {
                    String num = input.getText().toString().trim();
                    if (num.length() < 8) {
                        Toast.makeText(c, "Enter a valid phone number", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    LocalProfile.set(c, "emergency", num);
                    try {
                        FirebaseUser u = FirebaseAuth.getInstance().getCurrentUser();
                        if (u != null) {
                            FirebaseDatabase.getInstance().getReference("Patients").child(u.getUid())
                                    .child("emergency").setValue(num);
                        }
                    } catch (Exception ignored) {
                    }
                    render();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void logout() {
        try {
            FirebaseAuth.getInstance().signOut();
        } catch (Exception ignored) {
        }
        LocalProfile.clear(requireContext());
        Intent i = new Intent(getActivity(), MainActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
    }
}
