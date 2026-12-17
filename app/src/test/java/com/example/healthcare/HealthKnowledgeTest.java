package com.example.healthcare;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import java.util.Arrays;

/** Sanity tests for the offline symptom engine (pure JVM, no Android needed). */
public class HealthKnowledgeTest {

    private HealthKnowledge.Diagnosis run(int age, int sev, int dur, String... symptoms) {
        return HealthKnowledge.diagnose(Arrays.asList(symptoms), age, sev, dur, null, 0f);
    }

    @Test
    public void everySymptomKeyInDiseasesExists() {
        for (HealthKnowledge.Disease d : HealthKnowledge.DISEASES.values()) {
            for (String s : d.weights.keySet()) {
                assertTrue(d.id + " uses unknown symptom " + s, HealthKnowledge.SYMPTOMS.containsKey(s));
            }
            assertEquals(d.id + " needs 5 first-aid steps", 5, d.firstAid.size());
        }
    }

    @Test
    public void classicPatternsRankCorrectly() {
        assertEquals("Diabetes", run(50, 0, 3, "thirst", "urination", "fatigue", "blurredvision").topId());
        assertEquals("Malaria", run(25, 1, 1, "fever", "chills", "sweating", "headache").topId());
        assertEquals("Dengue", run(22, 1, 1, "fever", "painbehindeyes", "jointpain", "rash").topId());
        assertEquals("CommonCold", run(20, 0, 1, "runnynose", "sneezing", "sorethroat").topId());
        assertEquals("Tuberculosis", run(35, 1, 3, "cough", "weightloss", "nightsweats", "bloodcough").topId());
        assertEquals("UTI", run(28, 0, 1, "burningurine", "urination").topId());
    }

    @Test
    public void redFlagsForceHighUrgency() {
        assertEquals(2, run(55, 1, 0, "chestpain").urgency);
        assertEquals(2, run(30, 1, 0, "stiffneck", "fever").urgency);
        assertEquals(0, run(30, 0, 0, "stiffneck").urgency); // stiff neck alone is not a red flag
    }

    @Test
    public void chatbotAnswersInTheLanguageAsked() {
        assertTrue(HealthKnowledge.answer("मला ताप आणि डोकेदुखी आहे", "en").contains("तुम्ही सांगितले"));
        assertTrue(HealthKnowledge.answer("snake bite", "en").contains("108"));
    }
}
