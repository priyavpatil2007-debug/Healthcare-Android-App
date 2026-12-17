# ArogyaAI - what was added (v1.1)

## Medical brain (HealthKnowledge.java, SymptomData, DiseaseData, TopicData)
- 41 symptoms (was 8) in English / Hindi / Marathi, grouped by body area
- 21 conditions (was 7) + "no major concern": symptoms, care, medicines (OTC vs Doctor Rx), diet, first aid, when to see a doctor
- Scoring engine: top-3 matches, age adjustment, severity + duration, red-flag detection (chest pain, coughing blood, stiff neck + fever, confusion...)
- The original TFLite model is still used as an extra signal
- 14 first-aid guides (snake bite, burns, CPR, choking, dog bite, stroke, heart attack...)
- Vaccination guide (India UIP), helplines, 28 daily health tips

## New / upgraded screens
- Home: greeting, daily tip, grouped symptom chips, severity, duration, age pre-fill
- Result: urgency banner, top-3 conditions, what to do, when to see a doctor, share report
- Report, Diet, Medicine, First Aid: now driven by the knowledge base
- Medicine reminders: real daily alarms (time picker), custom reminders, survive reboot
- Explore tab: Disease Library, First Aid Guide, Health Tools (BMI, BP, sugar, water), History, Vaccination, Helplines
- Ask AI tab: bubbles, quick questions, typing indicator, understands symptoms in 3 languages, voice input
- Profile tab: details, emergency contact, language, logout
- Login screen (the manifest referenced LoginActivity but it did not exist)
- SOS: removed the fake "Ambulance dispatched / ETA 12 min / PHC Lucknow" card. Now: call 108/112, call emergency contact, send GPS location by SMS, helplines

## Fixes
- Medicine reminder previously never fired (no receiver in manifest, no notification channel)
- First Aid never matched "HeartDisease" (id mismatch)
- Language switch now uses AppCompat per-app locale and is remembered

## Things you should still do
- Your Google Maps API key is hard-coded in AndroidManifest.xml and MapsActivity.java: restrict it in Google Cloud Console (package name + SHA-1) or move it to local.properties
- Firebase Realtime Database rules: make sure Patients/{uid} can only be read/written by that user
- Have a doctor review the medical content before public release
