package com.example.healthcare;

import android.content.Intent;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class FirstAidActivity extends AppCompatActivity {

    TextView txtDiseaseName;
    TextView step1, step2, step3, step4, step5;
    Button btnHospital;

    TextToSpeech textToSpeech;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first_aid);

        txtDiseaseName = findViewById(R.id.txtDiseaseName);

        step1 = findViewById(R.id.step1);
        step2 = findViewById(R.id.step2);
        step3 = findViewById(R.id.step3);
        step4 = findViewById(R.id.step4);
        step5 = findViewById(R.id.step5);
        btnHospital = findViewById(R.id.btnHospital);
        btnHospital.setOnClickListener(v -> {
            Intent intent = new Intent(FirstAidActivity.this, MapsActivity.class);
            startActivity(intent);
        });

        String disease = getIntent().getStringExtra("disease");

        setFirstAidSteps(disease);

        findViewById(R.id.btnSpeak).setOnClickListener(v -> speakSteps());
        findViewById(R.id.btnCall108).setOnClickListener(v -> UiUtil.dial(this, "108"));

        textToSpeech = new TextToSpeech(this, status -> {
            if (status != TextToSpeech.ERROR) {
                String l = UiUtil.lang(this);
                Locale loc = "hi".equals(l) ? new Locale("hi", "IN") : "mr".equals(l) ? new Locale("mr", "IN") : Locale.US;
                if (textToSpeech.isLanguageAvailable(loc) < TextToSpeech.LANG_AVAILABLE) loc = Locale.US;
                textToSpeech.setLanguage(loc);
            }
        });
    }

    private void setFirstAidSteps(String diseaseId){

        HealthKnowledge.Disease d = HealthKnowledge.disease(diseaseId);
        TextView[] views = {step1, step2, step3, step4, step5};

        txtDiseaseName.setText(d.emoji + "  " + d.name(UiUtil.lang(this)));

        for (int i = 0; i < views.length; i++) {
            if (i < d.firstAid.size()) {
                views[i].setVisibility(android.view.View.VISIBLE);
                views[i].setText((i + 1) + ".  " + d.firstAid.get(i));
            } else {
                views[i].setVisibility(android.view.View.GONE);
            }
        }
    }

    private void speakSteps(){
        if (textToSpeech == null) return;

        String text =
                step1.getText().toString() + ". " +
                        step2.getText().toString() + ". " +
                        step3.getText().toString() + ". " +
                        step4.getText().toString() + ". " +
                        step5.getText().toString();

        textToSpeech.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
    }

    @Override
    protected void onDestroy() {
        if(textToSpeech != null){
            textToSpeech.stop();
            textToSpeech.shutdown();
        }
        super.onDestroy();
    }
}

