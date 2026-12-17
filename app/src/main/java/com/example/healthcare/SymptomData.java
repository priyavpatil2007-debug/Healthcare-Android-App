package com.example.healthcare;

/** All selectable symptoms (English / Hindi / Marathi). */
final class SymptomData {

    private SymptomData() {}

    private static void s(String id, String en, String hi, String mr, String group, String aliases) {
        HealthKnowledge.add(new HealthKnowledge.Symptom(id, en, hi, mr, group, aliases, null));
    }

    private static void red(String id, String en, String hi, String mr, String group, String aliases, String redText) {
        HealthKnowledge.add(new HealthKnowledge.Symptom(id, en, hi, mr, group, aliases, redText));
    }

    static void load() {
        // ---- General
        s("fever", "Fever", "बुखार", "ताप", "general", "temperature|high temp|तप|ज्वर");
        s("chills", "Chills", "ठंड लगना", "थंडी वाजणे", "general", "shivering|कंपकंपी|थंडी|थंड लगना");
        s("fatigue", "Fatigue", "थकान", "थकवा", "general", "tired|tiredness|weakness|weak|कमजोरी|अशक्तपणा|थकलो");
        s("bodyache", "Body ache", "बदन दर्द", "अंगदुखी", "general", "body pain|body ache|बदन टूटना|अंग दुखत|अंगदुखी|हाथ पैर दर्द");
        s("weightloss", "Weight loss", "वजन कम होना", "वजन कमी होणे", "general", "losing weight|weight loss|वजन घट|वजन कम");
        s("lossappetite", "Loss of appetite", "भूख न लगना", "भूक न लागणे", "general", "no appetite|not hungry|भूक लागत नाही|भूख नहीं");
        s("sweating", "Excessive sweating", "ज़्यादा पसीना", "जास्त घाम येणे", "general", "sweating|sweat|पसीना|घाम");
        s("nightsweats", "Night sweats", "रात में पसीना", "रात्री घाम येणे", "general", "night sweat|रात को पसीना|रात्री घाम");
        s("thirst", "Excessive thirst", "बहुत प्यास लगना", "खूप तहान लागणे", "general", "very thirsty|thirsty|dry mouth|प्यास|तहान");
        s("paleskin", "Pale skin", "त्वचा का फीका पड़ना", "त्वचा फिकट होणे", "general", "pale|pallor|paleness|फीकी|फिकट");
        s("swelling", "Swelling (feet / face)", "सूजन (पैर / चेहरा)", "सूज (पाय / चेहरा)", "general", "swollen|swelling|puffy|सूजन|सूज");
        red("confusion", "Confusion / fainting", "भ्रम / बेहोशी", "गोंधळ / बेशुद्धी", "general", "confused|confusion|unconscious|fainted|बेहोश|बेशुद्ध|गोंधळ",
                "Confusion, fainting or unresponsiveness is a medical emergency.");

        // ---- Head, eyes & throat
        s("headache", "Headache", "सिरदर्द", "डोकेदुखी", "head", "head ache|head pain|सिर दर्द|डोके दुखत|डोकं दुखत|डोक दुखत");
        s("dizziness", "Dizziness", "चक्कर आना", "गरगरणे", "head", "dizzy|giddy|vertigo|चक्कर|गरगर");
        s("sorethroat", "Sore throat", "गले में खराश", "घसा दुखणे", "head", "throat pain|throat|गला खराब|गले में दर्द|घसा खवखव|घसा दुखत");
        s("runnynose", "Runny nose", "नाक बहना", "नाक वाहणे", "head", "running nose|blocked nose|nose|नाक बह|नाक वाह|सर्दी|जुकाम|पडसे");
        s("sneezing", "Sneezing", "छींकें आना", "शिंका येणे", "head", "sneeze|छींक|शिंक");
        s("lightsens", "Sensitivity to light", "रोशनी से परेशानी", "प्रकाशाचा त्रास", "head", "light sensitivity|bright light|तेज रोशनी");
        red("stiffneck", "Stiff neck", "गर्दन में अकड़न", "मान ताठ होणे", "head", "neck stiffness|stiff neck|गर्दन अकड़|मान ताठ",
                "Stiff neck with fever can be a sign of meningitis - go to a hospital immediately.");
        s("blurredvision", "Blurred vision", "धुंधला दिखना", "अंधुक दिसणे", "head", "blurry|blurred|blur vision|धुंधला|अंधुक");
        s("wateryeyes", "Watery / itchy eyes", "आँखों से पानी आना", "डोळ्यांतून पाणी येणे", "head", "watery eyes|itchy eyes|red eyes|आँखों में खुजली|डोळे खाजणे");
        s("painbehindeyes", "Pain behind the eyes", "आँखों के पीछे दर्द", "डोळ्यांमागे दुखणे", "head", "behind eyes|eye pain|आँखों के पीछे|डोळ्यांमागे");
        s("losssmell", "Loss of smell / taste", "गंध या स्वाद न आना", "वास किंवा चव न येणे", "head", "loss of smell|loss of taste|no smell|no taste|स्वाद नहीं|चव नाही|वास येत नाही");

        // ---- Chest & breathing
        s("cough", "Cough", "खांसी", "खोकला", "chest", "coughing|dry cough|खासी|खोकला|खांसी");
        s("breathing", "Breathing difficulty", "सांस लेने में कठिनाई", "श्वास घेण्यास त्रास", "chest", "breathless|breathlessness|short of breath|shortness of breath|difficulty breathing|can't breathe|सांस फूल|दम लागत|धाप|सांस की तकलीफ");
        s("wheezing", "Wheezing", "सांस में सीटी की आवाज़", "श्वास घेताना घरघर", "chest", "wheeze|whistling|घरघर|सीटी");
        red("chestpain", "Chest pain / pressure", "सीने में दर्द", "छातीत दुखणे", "chest", "chest pain|chest tightness|pain in chest|सीने में दर्द|छाती दुखत|छातीत दुखत|छातीत दुखणे",
                "Chest pain or pressure can be a heart attack - call 108 now, do not wait.");
        s("palpitations", "Fast heartbeat", "दिल की तेज़ धड़कन", "हृदयाचे ठोके वाढणे", "chest", "palpitation|racing heart|heart racing|fast heartbeat|धड़कन|धडधड");
        red("bloodcough", "Coughing blood", "खांसी में खून", "खोकल्यातून रक्त", "chest", "blood in sputum|coughing blood|blood cough|खून की खांसी|खोकल्यातून रक्त|बलगम में खून",
                "Coughing up blood needs urgent medical evaluation (possible TB or lung disease).");

        // ---- Stomach & urine
        s("nausea", "Nausea", "जी मिचलाना", "मळमळ", "stomach", "nauseous|feel like vomiting|मिचली|मळमळ");
        s("vomiting", "Vomiting", "उल्टी", "उलट्या", "stomach", "vomit|throwing up|उल्टी|उलटी|उलट्या");
        s("diarrhea", "Loose motions", "दस्त", "जुलाब", "stomach", "diarrhoea|diarrhea|loose motion|loose stool|watery stool|दस्त|जुलाब|पतली टट्टी");
        s("stomachpain", "Stomach pain", "पेट दर्द", "पोटदुखी", "stomach", "abdominal pain|belly pain|tummy|stomach ache|stomach pain|पेट दर्द|पेट दुखत|पोट दुखत|पेट में दर्द");
        s("urination", "Frequent urination", "बार-बार पेशाब", "वारंवार लघवी", "stomach", "frequent urination|urinating a lot|pee often|बार बार पेशाब|वारंवार लघवी|जास्त लघवी");
        s("burningurine", "Burning urination", "पेशाब में जलन", "लघवीत जळजळ", "stomach", "burning urine|burning while urinating|painful urination|पेशाब में जलन|लघवीत जळजळ|लघवी करताना जळजळ");
        s("darkurine", "Dark yellow urine", "गहरे रंग का पेशाब", "गडद रंगाची लघवी", "stomach", "dark urine|yellow urine|गहरा पेशाब|गडद लघवी");
        s("backpain", "Back / flank pain", "कमर दर्द", "पाठदुखी", "stomach", "back pain|backache|lower back|कमर दर्द|पीठ दुखत|पाठ दुखत");

        // ---- Skin & joints
        s("rash", "Skin rash", "त्वचा पर दाने", "अंगावर पुरळ", "skin", "rash|red spots|skin rash|दाने|चकत्ते|पुरळ");
        s("itching", "Itching", "खुजली", "खाज", "skin", "itch|itchy|खुजली|खाज|खाजवणे");
        s("jointpain", "Joint pain", "जोड़ों में दर्द", "सांधेदुखी", "skin", "joint pain|joints|arthritis|जोड़ों का दर्द|सांधे दुखत|गुडघे दुखत");
        s("yellowing", "Yellow eyes / skin", "आँखों/त्वचा का पीला पड़ना", "डोळे/त्वचा पिवळी पडणे", "skin", "yellow eyes|yellow skin|yellowish|आँखें पीली|त्वचा पीली|डोळे पिवळे");
    }
}
