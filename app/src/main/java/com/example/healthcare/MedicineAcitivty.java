package com.example.healthcare;

import android.Manifest;
import android.app.TimePickerDialog;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.Calendar;

/** Medicines for a condition (education only) + real daily medicine reminders. */
public class MedicineAcitivty extends AppCompatActivity {

    LinearLayout medicineContainer, reminderContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicine_acitivty);
        UiUtil.setupHeader(this, "💊 Medicines & Reminders");

        medicineContainer = findViewById(R.id.medicineContainer);
        reminderContainer = findViewById(R.id.reminderContainer);

        ReminderScheduler.ensureChannel(this);
        askNotificationPermission();

        String id = getIntent().getStringExtra("disease");
        TextView title = findViewById(R.id.txtMedicineTitle);
        if (id == null) {
            title.setVisibility(View.GONE);
            medicineContainer.setVisibility(View.GONE);
        } else {
            HealthKnowledge.Disease d = HealthKnowledge.disease(id);
            title.setText("Commonly used for " + d.name(UiUtil.lang(this)));
            loadMedicines(d);
        }

        findViewById(R.id.btnAddReminder).setOnClickListener(v -> askCustomReminder());
        renderReminders();
    }

    private void askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33
                && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 201);
        }
    }

    private void loadMedicines(HealthKnowledge.Disease d) {
        medicineContainer.removeAllViews();
        Animation animation = AnimationUtils.loadAnimation(this, R.anim.medicine_slide);

        for (final HealthKnowledge.Medicine m : d.medicines) {
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.HORIZONTAL);
            card.setGravity(Gravity.CENTER_VERTICAL);
            card.setBackground(UiUtil.rounded(this, 0xFFFFFFFF, 16));
            card.setElevation(UiUtil.dp(this, 2));
            int pad = UiUtil.dp(this, 14);
            card.setPadding(pad, pad, pad, pad);

            TextView icon = UiUtil.text(this, "💊", 26, UiUtil.TEXT, false);
            icon.setPadding(0, 0, UiUtil.dp(this, 12), 0);

            LinearLayout col = new LinearLayout(this);
            col.setOrientation(LinearLayout.VERTICAL);
            col.addView(UiUtil.text(this, m.name, 16, UiUtil.TEXT, true));
            col.addView(UiUtil.text(this, "⏰ " + m.how, 13, UiUtil.MUTED, false));

            TextView badge = UiUtil.text(this, m.rx ? "Doctor Rx" : "OTC", 11, 0xFFFFFFFF, true);
            badge.setBackground(UiUtil.rounded(this, m.rx ? UiUtil.AMBER : UiUtil.GREEN, 10));
            int bp = UiUtil.dp(this, 7);
            badge.setPadding(bp, UiUtil.dp(this, 2), bp, UiUtil.dp(this, 2));
            LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            blp.topMargin = UiUtil.dp(this, 4);
            col.addView(badge, blp);

            TextView bell = UiUtil.text(this, "🔔", 24, UiUtil.TEXT, false);
            bell.setPadding(UiUtil.dp(this, 8), UiUtil.dp(this, 8), UiUtil.dp(this, 4), UiUtil.dp(this, 8));
            bell.setContentDescription("Set reminder");
            bell.setOnClickListener(v -> pickTime(m.name));

            card.addView(icon);
            card.addView(col, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
            card.addView(bell);
            card.startAnimation(animation);
            medicineContainer.addView(card, UiUtil.matchWrap(this, 10));
        }
    }

    private void askCustomReminder() {
        final EditText input = new EditText(this);
        input.setHint("Medicine name");
        input.setSingleLine(true);
        new AlertDialog.Builder(this)
                .setTitle("New reminder")
                .setView(input)
                .setPositiveButton("Next", (d, w) -> {
                    String name = input.getText().toString().trim();
                    if (name.isEmpty()) {
                        Toast.makeText(this, "Enter a medicine name", Toast.LENGTH_SHORT).show();
                    } else {
                        pickTime(name);
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void pickTime(final String name) {
        Calendar now = Calendar.getInstance();
        new TimePickerDialog(this, (view, hour, minute) -> {
            ReminderScheduler.add(this, name, hour, minute);
            Toast.makeText(this, "Daily reminder set for " + name + " at "
                    + ReminderScheduler.formatTime(hour, minute), Toast.LENGTH_LONG).show();
            renderReminders();
        }, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), false).show();
    }

    private void renderReminders() {
        reminderContainer.removeAllViews();
        java.util.List<ReminderScheduler.Reminder> list = ReminderScheduler.list(this);
        if (list.isEmpty()) {
            reminderContainer.addView(UiUtil.text(this, "No reminders yet. Tap 🔔 on a medicine or add your own.", 14, UiUtil.MUTED, false));
            return;
        }
        for (final ReminderScheduler.Reminder r : list) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setBackground(UiUtil.rounded(this, 0xFFFFFFFF, 14));
            int pad = UiUtil.dp(this, 14);
            row.setPadding(pad, pad, pad, pad);

            LinearLayout col = new LinearLayout(this);
            col.setOrientation(LinearLayout.VERTICAL);
            col.addView(UiUtil.text(this, r.name, 16, UiUtil.TEXT, true));
            col.addView(UiUtil.text(this, "Every day at " + ReminderScheduler.formatTime(r.hour, r.minute), 13, UiUtil.MUTED, false));
            row.addView(col, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            TextView del = UiUtil.text(this, "🗑", 22, UiUtil.RED, false);
            del.setPadding(UiUtil.dp(this, 10), UiUtil.dp(this, 6), UiUtil.dp(this, 4), UiUtil.dp(this, 6));
            del.setContentDescription("Delete reminder");
            del.setOnClickListener(v -> {
                ReminderScheduler.remove(this, r.id);
                renderReminders();
            });
            row.addView(del);
            reminderContainer.addView(row, UiUtil.matchWrap(this, 8));
        }
    }
}
