package com.example.healthcare;

import com.example.healthcare.HealthKnowledge.Disease;

/**
 * Condition knowledge. Medicines listed are COMMON ADULT options for education only.
 * rx = true means "prescription / doctor decides".
 */
final class DiseaseData {

    private DiseaseData() {}

    private static Disease d(String id, String en, String hi, String mr, String emoji, int urgency, int ageBias,
                             String specialist, String description) {
        Disease x = new Disease(id, en, hi, mr, emoji, urgency, ageBias, specialist, description);
        HealthKnowledge.add(x);
        return x;
    }

    static void load() {

        d("Diabetes", "Diabetes", "मधुमेह (डायबिटीज़)", "मधुमेह", "🍬", 1, 1, "General physician / Diabetologist",
                "A long-term condition where blood sugar stays too high because the body cannot use insulin properly.")
                .w("thirst", 5).w("urination", 5).w("fatigue", 3).w("weightloss", 3).w("blurredvision", 3).w("lossappetite", 1).w("dizziness", 1)
                .alias("diabetes|sugar|diabetic|blood sugar|शुगर|साखर|डायबिटीज|मधुमेह|मधुमेह")
                .pre("Avoid sugar, sweets and sweet drinks", "Walk briskly for 30 minutes daily", "Never skip meals; eat at fixed times",
                        "Check blood sugar regularly (fasting and 2 hours after meals)", "Look after your feet: check daily for cuts, wear proper footwear")
                .doc("Blood sugar is above 250 mg/dL or you feel very thirsty with vomiting", "Wounds that do not heal, tingling or numbness in feet", "Vision becomes blurry suddenly")
                .good("Brown rice / jowar / bajra roti", "Daliya (broken wheat)", "Karela (bitter gourd)", "Methi (fenugreek)", "Dal and sprouts", "Green vegetables & salad")
                .bad("Sugar, jaggery and sweets", "Cold drinks and packaged juices", "Maida (refined flour)", "White rice in large amounts", "Fried food")
                .aid("If sugar is LOW (shaky, sweating, confused) and the person is awake: give 3 teaspoons sugar or glucose in water", "Recheck sugar after 15 minutes; repeat if still low",
                        "Never give food or drink if the person is unconscious", "Do not give extra insulin without a doctor's advice", "Call 108 if the person is unconscious or does not recover")
                .med("Metformin", "Usually with meals; dose decided by doctor", true)
                .med("Glimepiride / Glipizide", "Before breakfast; risk of low sugar", true)
                .med("Insulin", "Only as prescribed; rotate injection sites", true)
                .quick("मीठा कम खाएँ, रोज़ 30 मिनट चलें और शुगर नियमित जाँचें।", "गोड कमी खा, रोज ३० मिनिटे चाला आणि साखर नियमित तपासा.");

        d("HeartDisease", "Heart Disease", "हृदय रोग", "हृदयरोग", "❤️", 2, 1, "Cardiologist",
                "Problems with the heart or blood vessels, such as blocked arteries, which can cause chest pain or a heart attack.")
                .w("chestpain", 5).w("breathing", 4).w("palpitations", 3).w("sweating", 3).w("dizziness", 2).w("fatigue", 2).w("swelling", 2)
                .alias("heart|heart attack|cardiac|हार्ट|हृदय|हृदयरोग|दिल की बीमारी|हार्ट अटैक")
                .pre("Cut down oily, fried and salty food", "Walk or exercise 30 minutes daily", "Stop tobacco and alcohol", "Check blood pressure and cholesterol regularly", "Manage stress and sleep 7-8 hours")
                .doc("Chest pain, pressure or heaviness - even if it comes and goes", "Pain spreading to arm, jaw or back with sweating", "Breathlessness while resting or swelling in feet")
                .good("Oats and whole grains", "Green leafy vegetables", "Fruits (apple, papaya, guava)", "Nuts like almonds & walnuts in small amounts", "Fish or lean protein, dal")
                .bad("Deep-fried food, samosa, vada pav", "Butter, ghee in large amounts", "Red meat", "Extra salt, pickles, papad", "Packaged and fast food")
                .aid("Call 108 immediately - do not drive yourself", "Sit the person down, keep them calm and loosen tight clothes", "If not allergic and 108/doctor advises, chew one 300 mg aspirin tablet",
                        "Do not give food or water; stay with the person", "If the person collapses and does not breathe, start hands-only CPR")
                .med("Aspirin (antiplatelet)", "Only if your doctor has advised it", true)
                .med("Atorvastatin (cholesterol)", "Usually at night; prescribed", true)
                .med("Beta-blocker / BP tablets", "Do not stop suddenly; prescribed", true)
                .quick("तेलकट खाना टालें, रोज़ व्यायाम करें। सीने में दर्द हो तो तुरंत 108 पर कॉल करें।", "तेलकट अन्न टाळा, रोज व्यायाम करा. छातीत दुखल्यास लगेच 108 वर कॉल करा.");

        d("KidneyDisease", "Kidney Disease", "गुर्दे की बीमारी", "मूत्रपिंडाचा आजार", "🫘", 1, 1, "Nephrologist / General physician",
                "Kidneys lose their ability to filter waste and extra water from the blood. Often caused by diabetes or high blood pressure.")
                .w("swelling", 5).w("fatigue", 3).w("backpain", 3).w("urination", 2).w("nausea", 2).w("lossappetite", 2).w("itching", 2).w("breathing", 1)
                .alias("kidney|kidney disease|renal|गुर्दे|किडनी|मूत्रपिंड")
                .pre("Control blood sugar and blood pressure", "Reduce salt in food", "Drink water as advised by your doctor (not too much if swelling)", "Avoid painkillers like diclofenac and ibuprofen unless prescribed", "Get urine and creatinine tests every 6 months if you have diabetes or BP")
                .doc("Swelling of face, feet or legs that keeps increasing", "Passing very little urine, or blood in urine", "Nausea, itching and extreme tiredness together")
                .good("Apple, papaya, pear", "Cabbage, cauliflower, bottle gourd", "Egg white", "Red grapes", "Rice and roti in moderate amounts")
                .bad("Extra salt, pickles, papad", "Banana, coconut water and tomato in excess (high potassium) - ask your doctor", "Processed and packaged food", "Soft drinks and colas", "Over-the-counter painkillers")
                .aid("Rest and keep legs raised to reduce swelling", "Do not take painkillers like diclofenac or ibuprofen", "Cut salt completely for now", "Note the amount of urine passed in a day", "See a doctor soon for blood and urine tests")
                .med("Blood pressure medicines (e.g., ACE inhibitors)", "Prescribed to protect kidneys", true)
                .med("Diuretics (water tablets)", "Only if prescribed", true)
                .med("Avoid NSAID painkillers", "Diclofenac / ibuprofen can harm kidneys", true)
                .quick("नमक कम करें, शुगर और बीपी नियंत्रित रखें, और बिना सलाह दर्द की दवा न लें।", "मीठ कमी खा, साखर व बीपी नियंत्रणात ठेवा आणि सल्ल्याशिवाय वेदनाशामक घेऊ नका.");

        d("Fever", "Viral Fever", "वायरल बुखार", "विषाणूजन्य ताप", "🌡️", 0, 2, "General physician",
                "A general rise in body temperature (above 38°C / 100.4°F), most often from a viral infection that settles in 3-5 days.")
                .w("fever", 5).w("bodyache", 3).w("headache", 2).w("chills", 2).w("fatigue", 2).w("sorethroat", 1).w("lossappetite", 1)
                .alias("viral fever|viral|बुखार|ताप|fever|temperature")
                .pre("Take plenty of rest", "Drink water, ORS, soups and coconut water", "Eat light food like khichdi", "Wipe the body with a lukewarm wet cloth", "Check temperature every 4-6 hours")
                .doc("Fever lasts more than 3 days", "Temperature is above 103°F (39.4°C)", "Fever with rash, severe headache, vomiting, stiff neck, or breathlessness")
                .good("Khichdi and dal soup", "Coconut water, ORS, lemon water", "Boiled vegetables", "Fruit like orange, pomegranate", "Plenty of warm fluids")
                .bad("Spicy and oily food", "Cold drinks and ice cream", "Street food", "Tea/coffee in excess")
                .aid("Let the person rest in a cool, airy room", "Give plenty of water, ORS or soup", "Sponge forehead and body with lukewarm (not cold) water", "Give paracetamol as per dose if needed", "See a doctor if fever lasts more than 3 days")
                .med("Paracetamol 500 mg", "Adult: 1 tablet every 6 hours if needed (max 4 tablets in 24 hours)", false)
                .med("ORS", "Sip frequently through the day", false)
                .med("Antibiotics", "Not needed for viral fever - only if doctor finds bacterial infection", true)
                .quick("आराम करें, खूब पानी/ORS पिएँ। 3 दिन से ज़्यादा बुखार रहे तो डॉक्टर को दिखाएँ।", "विश्रांती घ्या, भरपूर पाणी/ORS प्या. ३ दिवसांपेक्षा जास्त ताप राहिल्यास डॉक्टरांना दाखवा.");

        d("Malaria", "Malaria", "मलेरिया", "मलेरिया (हिवताप)", "🦟", 1, 0, "General physician",
                "A mosquito-borne infection causing high fever with shivering, usually coming in cycles. It needs a blood test and proper treatment.")
                .w("fever", 5).w("chills", 5).w("headache", 3).w("sweating", 3).w("nausea", 2).w("vomiting", 2).w("bodyache", 2).w("fatigue", 2)
                .alias("malaria|मलेरिया|हिवताप|thandi bukhar")
                .pre("Get a malaria blood test (RDT/smear) - free at government health centres", "Sleep under a mosquito net", "Do not let water collect around the house", "Use repellents and wear full sleeves in the evening", "Complete the full course of treatment")
                .doc("Fever with shivering that comes and goes", "Fever with confusion, yellow eyes, very dark urine or fits (can be severe malaria)", "Vomiting so that medicines cannot be kept down")
                .good("Papaya and pomegranate", "Soups and dal water", "Boiled and light food", "Coconut water and ORS", "Herbal tea (tulsi, ginger)")
                .bad("Oily and spicy food", "Street food and uncovered food", "Cold drinks", "Alcohol")
                .aid("Keep the person hydrated with ORS and water", "Cool with a lukewarm wet cloth during fever spikes", "Give paracetamol for fever", "Take the person for a malaria test the same day", "Start antimalarial medicine only as prescribed")
                .med("Paracetamol 500 mg", "For fever; adult 1 tablet every 6 hours", false)
                .med("Chloroquine / ACT (artemisinin combination)", "Only after positive test; complete the full course", true)
                .med("ORS", "Keep sipping to avoid dehydration", false)
                .quick("मच्छरदानी लगाएँ, खून की जाँच कराएँ और पूरा इलाज लें।", "मच्छरदाणी वापरा, रक्त तपासणी करा आणि पूर्ण उपचार घ्या.");

        d("Pneumonia", "Pneumonia", "निमोनिया", "न्यूमोनिया", "🫁", 2, 0, "Pulmonologist / General physician",
                "An infection of the lungs that fills air sacs with fluid or pus. It can be serious in children, the elderly and weak people.")
                .w("cough", 5).w("breathing", 5).w("fever", 4).w("chestpain", 3).w("chills", 3).w("fatigue", 2).w("bloodcough", 2).w("wheezing", 1)
                .alias("pneumonia|निमोनिया|न्यूमोनिया|chest infection|lung infection")
                .pre("See a doctor - pneumonia usually needs antibiotics", "Rest and drink plenty of warm fluids", "Sit upright or use extra pillows to breathe easier", "Avoid smoke, dust and cold exposure", "Complete the full antibiotic course")
                .doc("Fast or difficult breathing, or chest indrawing in a child", "Lips or fingertips turn blue", "High fever with chest pain or coughing blood", "Child under 5 or an elderly person with these symptoms")
                .good("Warm soups and dal", "Ginger-tulsi tea with honey (over 1 year of age)", "Garlic in food", "Boiled vegetables and khichdi", "Plenty of warm water")
                .bad("Cold drinks and ice cream", "Fried and processed food", "Smoking and smoke exposure", "Alcohol")
                .aid("Help the person sit upright to ease breathing", "Encourage slow, deep breaths", "Give warm fluids in small sips", "Monitor breathing rate and fever", "Go to a hospital the same day - do not delay")
                .med("Antibiotics (e.g., amoxicillin / azithromycin)", "Only after a doctor examines; complete the course", true)
                .med("Paracetamol 500 mg", "For fever or chest pain; adult every 6 hours", false)
                .med("Oxygen / nebulisation", "Given in hospital if breathing is low", true)
                .quick("निमोनिया में जल्दी इलाज ज़रूरी है। तेज़ सांस या नीले होंठ हों तो तुरंत अस्पताल जाएँ।", "न्यूमोनियात लवकर उपचार महत्त्वाचे आहेत. जलद श्वास किंवा निळे ओठ असल्यास लगेच रुग्णालयात जा.");

        d("Anemia", "Anemia", "एनीमिया (खून की कमी)", "रक्तक्षय (अॅनिमिया)", "🩸", 1, 0, "General physician / Gynaecologist",
                "Low haemoglobin in the blood, often due to lack of iron. Very common in women, adolescent girls and pregnant women in India.")
                .w("fatigue", 5).w("paleskin", 5).w("dizziness", 4).w("palpitations", 2).w("breathing", 2).w("headache", 2).w("lossappetite", 1)
                .alias("anemia|anaemia|low hemoglobin|low haemoglobin|खून की कमी|एनीमिया|रक्तक्षय|अॅनिमिया|अशक्तपणा")
                .pre("Get a haemoglobin (Hb) test", "Eat iron-rich food with vitamin C (lemon, amla)", "Take iron-folic acid (IFA) tablets as advised - free at government centres", "Do not drink tea or coffee right after meals", "Deworm as advised and treat heavy periods")
                .doc("Extreme tiredness, breathlessness or fast heartbeat even at rest", "Pregnant woman with pale skin and weakness", "Black stools or heavy bleeding")
                .good("Spinach, methi and other green leafy vegetables", "Beetroot, pomegranate, dates", "Jaggery (in small amount), sesame, peanuts", "Dal, sprouts, eggs", "Amla and lemon (vitamin C helps iron absorption)")
                .bad("Tea or coffee right after meals", "Packaged and processed food", "Excess milk with iron tablets (take separately)", "Junk food")
                .aid("Let the person sit or lie down and rest", "Give iron-rich food or a glass of fruit juice if conscious", "Avoid heavy physical work", "Check for dizziness when standing up", "Visit a health centre for a blood test and IFA tablets")
                .med("Iron-folic acid (IFA) tablet", "Usually once daily after food; dose as advised by doctor/ASHA", false)
                .med("Vitamin C / lemon water", "Helps iron absorption", false)
                .med("Injectable iron / transfusion", "For severe anemia - doctor decides", true)
                .quick("हरी सब्ज़ियाँ, चुकंदर और खजूर खाएँ; IFA गोली डॉक्टर/आशा की सलाह से लें।", "हिरव्या भाज्या, बीट आणि खजूर खा; IFA गोळी डॉक्टर/आशा यांच्या सल्ल्याने घ्या.");

        d("Normal", "No major concern", "कोई गंभीर समस्या नहीं", "गंभीर समस्या नाही", "✅", 0, 0, "",
                "Your symptoms do not clearly match a known condition. This is usually minor, but keep an eye on how you feel.")
                .alias("healthy|normal|fit")
                .pre("Drink 8-10 glasses of water daily", "Eat a balanced diet with fruits and vegetables", "Walk or exercise 30 minutes daily", "Sleep 7-8 hours", "Visit a doctor for a routine check-up once a year")
                .doc("Symptoms last more than a week", "Symptoms keep getting worse", "You have new symptoms or feel something is wrong")
                .good("Fruits and vegetables", "Whole grains", "Milk, curd, dal and eggs", "Nuts in small amounts", "Plenty of water")
                .bad("Junk and fried food", "Soft drinks and excess sugar", "Tobacco and alcohol", "Skipping meals")
                .aid("No serious condition detected", "Rest and stay hydrated", "Eat a healthy diet", "Monitor your symptoms for 24-48 hours", "See a doctor if you feel worse")
                .med("No medicines needed", "Rest, fluids and a healthy routine are enough", false)
                .quick("आराम करें, पानी पिएँ और लक्षण बढ़ें तो डॉक्टर को दिखाएँ।", "विश्रांती घ्या, पाणी प्या आणि लक्षणे वाढल्यास डॉक्टरांना दाखवा.");

        d("CommonCold", "Common Cold", "सर्दी-जुकाम", "सर्दी-पडसे", "🤧", 0, 2, "General physician",
                "A mild viral infection of the nose and throat. Usually gets better by itself in 5-7 days.")
                .w("runnynose", 5).w("sneezing", 5).w("sorethroat", 3).w("cough", 3).w("headache", 1).w("fever", 1).w("bodyache", 1).w("fatigue", 1)
                .alias("common cold|cold|सर्दी|जुकाम|पडसे|सर्दी जुकाम")
                .pre("Rest and drink warm fluids", "Steam inhalation 2-3 times a day", "Gargle with warm salt water", "Cover mouth and nose when sneezing; wash hands", "Use saline nasal drops for a blocked nose")
                .doc("Symptoms last more than 10 days", "High fever, ear pain or difficulty breathing", "A child under 2 years has a cold with fast breathing")
                .good("Warm water, ginger-tulsi tea, haldi milk", "Hot soups and dal", "Vitamin C foods: lemon, amla, orange", "Honey with warm water (not for under 1 year)")
                .bad("Cold drinks and ice cream", "Curd and chilled food at night", "Dusty and smoky places")
                .aid("Rest in a warm room", "Take steam inhalation", "Gargle with warm salt water", "Sip warm fluids frequently", "See a doctor if it lasts more than 10 days")
                .med("Paracetamol 500 mg", "For fever or body ache; adult every 6 hours if needed", false)
                .med("Cetirizine 10 mg", "Once at night for sneezing/runny nose; causes sleepiness", false)
                .med("Saline nasal drops", "As needed for blocked nose", false)
                .quick("गरम पानी पिएँ, भाप लें और आराम करें। यह आमतौर पर 5-7 दिन में ठीक हो जाता है।", "गरम पाणी प्या, वाफ घ्या आणि विश्रांती घ्या. साधारण ५-७ दिवसांत बरे होते.");

        d("Flu", "Influenza (Flu)", "इन्फ्लूएंज़ा (फ्लू)", "इन्फ्लूएंझा (फ्लू)", "🤒", 0, 0, "General physician",
                "A viral infection that comes on suddenly with high fever, body aches and cough. Stronger than a common cold.")
                .w("fever", 5).w("bodyache", 4).w("cough", 4).w("headache", 3).w("chills", 3).w("fatigue", 3).w("sorethroat", 2).w("runnynose", 2).w("losssmell", 1)
                .alias("flu|influenza|फ्लू|इन्फ्लूएंजा|इन्फ्लुएंझा|swine flu|h1n1")
                .pre("Stay at home and rest for at least 3-5 days", "Drink lots of fluids", "Wear a mask around others and wash hands often", "Cover cough and sneeze", "Get a yearly flu vaccine if you are elderly, pregnant or have a chronic illness")
                .doc("Breathing difficulty or chest pain", "Fever lasts more than 3 days or comes back after improving", "You are pregnant, elderly, a small child or have diabetes/heart/lung disease")
                .good("Warm soups, dal and khichdi", "Ginger-tulsi tea with honey", "Fruits rich in vitamin C", "Coconut water and ORS", "Plenty of warm fluids")
                .bad("Cold and oily food", "Alcohol and smoking", "Dehydration - do not skip fluids")
                .aid("Rest in a warm room and isolate from others", "Drink fluids frequently", "Take paracetamol for fever and body ache", "Wear a mask around family members", "Go to a doctor if breathing becomes difficult")
                .med("Paracetamol 500 mg", "Adult: 1 tablet every 6 hours if needed", false)
                .med("ORS / warm fluids", "Keep hydrated", false)
                .med("Oseltamivir (antiviral)", "Only if the doctor prescribes (usually for high-risk people)", true)
                .quick("घर पर आराम करें, खूब तरल पिएँ और मास्क पहनें। साँस में तकलीफ हो तो डॉक्टर को दिखाएँ।", "घरी विश्रांती घ्या, भरपूर द्रव प्या आणि मास्क वापरा. श्वास घेण्यास त्रास झाल्यास डॉक्टरांना दाखवा.");

        d("Dengue", "Dengue", "डेंगू", "डेंग्यू", "🦟", 1, 0, "General physician / Hospital",
                "A mosquito-borne viral fever with severe body pain and low platelets. It can turn serious around days 3-7 of illness.")
                .w("fever", 5).w("painbehindeyes", 5).w("jointpain", 4).w("bodyache", 3).w("headache", 3).w("rash", 3).w("fatigue", 3).w("nausea", 2).w("vomiting", 2)
                .alias("dengue|डेंगू|डेंग्यू|breakbone")
                .pre("Get a dengue test (NS1 / IgM) and platelet count", "Drink 3-4 litres of fluids daily (ORS, coconut water, juice)", "Rest completely", "Prevent mosquito bites; remove stagnant water (coolers, tyres, pots)", "Use paracetamol ONLY for fever - avoid aspirin, ibuprofen, diclofenac")
                .doc("Bleeding from gums or nose, black stools, blood in vomit", "Severe stomach pain, repeated vomiting, or very drowsy/restless", "Cold, clammy skin or a sudden drop in fever with weakness (warning signs)")
                .good("Papaya and papaya leaf juice (supportive only)", "Coconut water, ORS, fruit juices", "Pomegranate and kiwi", "Soft, light food like khichdi and soups", "Plenty of water")
                .bad("Oily and spicy food", "Aspirin, ibuprofen and diclofenac painkillers", "Street food and stale food", "Dark-coloured foods if vomiting (hard to see blood)")
                .aid("Give plenty of fluids and rest", "Give paracetamol only for fever - NO aspirin or ibuprofen", "Check platelet count as the doctor advises", "Watch for bleeding or severe stomach pain", "Go to a hospital immediately if warning signs appear")
                .med("Paracetamol 500 mg", "Only painkiller to use; adult every 6 hours (max 4 tablets/day)", false)
                .med("ORS / fluids", "3-4 litres a day", false)
                .med("Aspirin / Ibuprofen / Diclofenac", "AVOID - can cause bleeding", true)
                .quick("खूब तरल पिएँ, सिर्फ पैरासिटामोल लें (एस्पिरिन/ब्रूफेन नहीं) और प्लेटलेट जाँच कराएँ।", "भरपूर द्रव प्या, फक्त पॅरासिटामॉल घ्या (अॅस्पिरिन/ब्रुफेन नको) आणि प्लेटलेट तपासणी करा.");

        d("Typhoid", "Typhoid", "टाइफाइड", "टायफॉइड (विषमज्वर)", "🌡️", 1, 0, "General physician",
                "A bacterial infection spread by contaminated food and water, causing prolonged fever and stomach trouble.")
                .w("fever", 5).w("stomachpain", 3).w("headache", 3).w("lossappetite", 3).w("fatigue", 3).w("diarrhea", 2).w("nausea", 2).w("rash", 1)
                .alias("typhoid|टाइफाइड|टायफॉइड|enteric fever|विषमज्वर")
                .pre("Get a blood culture or Widal-type test as advised", "Drink only boiled or filtered water", "Eat freshly cooked hot food; avoid street food", "Wash hands with soap before eating and after toilet", "Take the full antibiotic course")
                .doc("Fever for more than 3 days with stomach pain", "Severe stomach pain, black stools or confusion", "Persistent vomiting or signs of dehydration")
                .good("Khichdi, soft rice and dal", "Boiled potatoes and vegetables", "Curd/buttermilk (if tolerated)", "Coconut water, ORS", "Well-cooked, light food")
                .bad("Raw salads and cut fruits sold outside", "Spicy, oily and street food", "Unboiled water and ice", "Heavy, hard-to-digest food")
                .aid("Give ORS and boiled water often", "Give soft, light food", "Give paracetamol for fever", "Get tested at a health centre", "Start antibiotics only as prescribed")
                .med("Paracetamol 500 mg", "For fever; adult every 6 hours", false)
                .med("Antibiotics (e.g., azithromycin / cefixime)", "Only after diagnosis; complete the full course", true)
                .med("ORS", "Prevent dehydration", false)
                .quick("उबला पानी पिएँ, ताज़ा गरम खाना खाएँ और जाँच कराकर पूरा इलाज लें।", "उकळलेले पाणी प्या, ताजे गरम अन्न खा आणि तपासणी करून पूर्ण उपचार घ्या.");

        d("Tuberculosis", "Tuberculosis (TB)", "क्षयरोग (टीबी)", "क्षयरोग (टीबी)", "🫁", 1, 0, "Chest physician / TB centre",
                "A bacterial lung infection that spreads through the air. It is fully curable with free government treatment (DOTS).")
                .w("cough", 5).w("bloodcough", 5).w("weightloss", 4).w("nightsweats", 4).w("fever", 3).w("fatigue", 3).w("lossappetite", 2).w("chestpain", 2)
                .alias("tuberculosis|tb|टीबी|क्षयरोग|क्षय|खोकला जास्त दिवस|टी.बी.")
                .pre("Get a sputum test and chest X-ray free at the nearest government centre", "Cover your mouth when coughing and keep rooms ventilated", "Take every dose of treatment; never stop early", "Eat protein-rich food and get Nikshay Poshan support if eligible", "Test close family members")
                .doc("Cough for more than 2 weeks", "Coughing blood, night sweats or unexplained weight loss", "Fever that comes every evening")
                .good("Dal, eggs, milk, paneer", "Groundnuts, sprouts", "Jaggery, dates and green vegetables", "Fruits and curd", "Plenty of clean water")
                .bad("Tobacco and bidi", "Alcohol", "Junk and low-nutrition food", "Skipping medicines")
                .aid("Cover mouth and nose when coughing", "Keep windows open for fresh air", "Go for a sputum test and chest X-ray", "Start DOTS treatment as soon as diagnosed", "If coughing a lot of blood, go to hospital immediately")
                .med("TB treatment (4-drug combination)", "Free under government programme; taken for 6+ months", true)
                .med("Vitamin B6 (pyridoxine)", "Given with some TB medicines by doctor", true)
                .med("Never stop TB medicine early", "Missing doses can cause drug-resistant TB", true)
                .quick("2 हफ्ते से ज़्यादा खांसी हो तो सरकारी केंद्र पर मुफ़्त बलगम जाँच कराएँ। इलाज बीच में न छोड़ें।", "२ आठवड्यांपेक्षा जास्त खोकला असल्यास सरकारी केंद्रात मोफत थुंकी तपासणी करा. उपचार मध्येच सोडू नका.");

        d("Asthma", "Asthma", "दमा (अस्थमा)", "दमा (अस्थमा)", "🌬️", 1, 0, "Chest physician",
                "A long-term condition where the airways become narrow and swollen, causing wheezing and breathlessness, often triggered by dust, smoke or cold.")
                .w("wheezing", 5).w("breathing", 5).w("cough", 3).w("chestpain", 2).w("fatigue", 1)
                .alias("asthma|अस्थमा|दमा|wheezing|breathing problem")
                .pre("Avoid triggers: dust, smoke, strong smells, cold air", "Keep your reliever inhaler with you at all times", "Use controller medicines daily as prescribed", "Keep the home clean; wash bedsheets weekly", "Do not smoke or stay near smoke from chulha/firewood without ventilation")
                .doc("Reliever inhaler is not helping or is needed more often", "Difficulty speaking in full sentences", "Lips turn blue or the person is very drowsy")
                .good("Warm water and warm fluids", "Fruits and vegetables rich in vitamin C", "Ginger, garlic and turmeric in food", "Light, home-cooked meals")
                .bad("Cold drinks and ice cream", "Dust and smoke", "Foods you know trigger your symptoms", "Smoking")
                .aid("Sit upright and stay calm; loosen tight clothes", "Use the reliever (blue) inhaler as prescribed", "Move away from dust, smoke or the trigger", "Take slow breaths through the nose, out through pursed lips", "Call 108 if there is no improvement in 10-15 minutes")
                .med("Salbutamol (reliever) inhaler", "As prescribed during an attack", true)
                .med("Inhaled corticosteroid (controller)", "Daily, even when well; rinse mouth after", true)
                .med("Montelukast / antihistamine", "Only if the doctor advises", true)
                .quick("धूल और धुएँ से बचें, इन्हेलर साथ रखें। साँस न आए तो तुरंत 108 पर कॉल करें।", "धूळ व धूर टाळा, इनहेलर सोबत ठेवा. श्वास घेता न आल्यास लगेच 108 वर कॉल करा.");

        d("Gastroenteritis", "Gastroenteritis (Stomach Infection)", "पेट का संक्रमण (गैस्ट्रो)", "पोटाचा संसर्ग (गॅस्ट्रो)", "🤢", 0, 2, "General physician / Paediatrician",
                "Infection of the stomach and gut from contaminated food or water, causing loose motions and vomiting. Dehydration is the main danger.")
                .w("diarrhea", 5).w("vomiting", 4).w("stomachpain", 4).w("nausea", 4).w("fever", 2).w("fatigue", 2).w("thirst", 1)
                .alias("gastro|gastroenteritis|stomach infection|food poisoning|loose motion|diarrhoea|diarrhea|दस्त|जुलाब|उल्टी दस्त|उलट्या जुलाब|गैस्ट्रो|गॅस्ट्रो")
                .pre("Start ORS immediately - after every loose stool", "Drink boiled/filtered water", "Eat light food: rice, banana, curd, khichdi", "Wash hands with soap before eating and after toilet", "Give zinc to children as advised by the doctor")
                .doc("Blood in stools or black stools", "No urine for 8 hours, very dry mouth, sunken eyes or extreme weakness", "Vomiting so that nothing stays down, or fever above 102°F", "Child, elderly or pregnant woman with loose motions")
                .good("ORS, coconut water, rice water", "Rice with curd, khichdi", "Banana, apple (boiled/stewed)", "Boiled potato, toast", "Buttermilk (if tolerated)")
                .bad("Milk in large amounts at first", "Spicy, oily and street food", "Raw salads", "Caffeine and alcohol")
                .aid("Give ORS in small, frequent sips", "Keep the person resting", "Continue feeding light food and breastfeeding for babies", "Watch for signs of dehydration", "Go to a health centre if symptoms last more than 2 days")
                .med("ORS", "After every loose stool; the main treatment", false)
                .med("Zinc (children)", "As advised by doctor for 10-14 days", false)
                .med("Antibiotics / anti-diarrhoeal tablets", "Do NOT take unless a doctor prescribes", true)
                .quick("हर दस्त के बाद ORS पिएँ। पेशाब बंद हो या खून आए तो तुरंत अस्पताल जाएँ।", "प्रत्येक जुलाबानंतर ORS प्या. लघवी बंद झाली किंवा रक्त आले तर लगेच रुग्णालयात जा.");

        d("UTI", "Urinary Tract Infection (UTI)", "मूत्र मार्ग संक्रमण (UTI)", "मूत्रमार्गाचा संसर्ग (UTI)", "🚽", 1, 0, "General physician / Gynaecologist / Urologist",
                "A bacterial infection of the bladder or urinary tract, more common in women. Causes burning and frequent urination.")
                .w("burningurine", 5).w("urination", 4).w("stomachpain", 2).w("backpain", 2).w("fever", 2).w("chills", 1).w("nausea", 1)
                .alias("uti|urine infection|urinary infection|burning urine|पेशाब में जलन|लघवीत जळजळ|मूत्र संक्रमण")
                .pre("Drink 3 litres of water a day", "Do not hold urine; empty the bladder fully", "Keep the private area clean and dry; wear cotton underwear", "Wipe front to back after toilet", "Get a urine test before starting antibiotics")
                .doc("Fever, chills or back/flank pain (may be a kidney infection)", "Blood in urine", "Symptoms are not better in 2 days, or you are pregnant or diabetic")
                .good("Plenty of water and coconut water", "Barley water", "Curd and buttermilk", "Fruits with high water content (watermelon, cucumber)")
                .bad("Too much tea/coffee", "Alcohol", "Spicy food during an infection", "Holding urine for long")
                .aid("Drink plenty of water to flush the bladder", "Do not hold urine", "Apply a warm compress on the lower abdomen for comfort", "Get a urine test at a health centre", "Take antibiotics only as prescribed")
                .med("Antibiotics (as per urine culture)", "Doctor prescribes; complete the full course", true)
                .med("Paracetamol 500 mg", "For pain or fever; adult every 6 hours", false)
                .med("Plenty of water", "Helps flush the infection", false)
                .quick("खूब पानी पिएँ, पेशाब न रोकें और जाँच कराकर एंटीबायोटिक डॉक्टर की सलाह से लें।", "भरपूर पाणी प्या, लघवी रोखू नका आणि तपासणी करून अँटिबायोटिक डॉक्टरांच्या सल्ल्याने घ्या.");

        d("Migraine", "Migraine", "माइग्रेन", "मायग्रेन", "🤕", 0, 0, "Neurologist / General physician",
                "A recurring, often one-sided throbbing headache with nausea and sensitivity to light and sound.")
                .w("headache", 5).w("lightsens", 4).w("nausea", 3).w("vomiting", 2).w("dizziness", 2).w("blurredvision", 2)
                .alias("migraine|माइग्रेन|मायग्रेन|आधाशीशी|आधा सिर दर्द")
                .pre("Rest in a quiet, dark room", "Apply a cold cloth to the forehead", "Drink water and do not skip meals", "Keep a regular sleep schedule", "Note and avoid your triggers (stress, hunger, strong smells, bright light)")
                .doc("Sudden, worst-ever headache", "Headache with fever, stiff neck, confusion, weakness or trouble speaking", "Headaches are getting more frequent or severe", "Headache after a head injury")
                .good("Water and regular meals", "Magnesium-rich foods: nuts, banana, green vegetables", "Ginger tea", "Whole grains")
                .bad("Skipping meals", "Too much tea/coffee", "Alcohol", "Processed and very salty food")
                .aid("Lie down in a quiet, dark room", "Place a cold or wet cloth on the forehead", "Drink water and take a paracetamol early in the attack", "Avoid screens and loud noise", "See a doctor if headaches are frequent")
                .med("Paracetamol 500 mg", "Take early in the attack; not more than 2-3 days a week", false)
                .med("Anti-nausea medicine", "Only if prescribed", true)
                .med("Preventive medicines / triptans", "Prescribed by a doctor for frequent migraines", true)
                .quick("शांत अंधेरे कमरे में आराम करें, पानी पिएँ और समय पर खाना खाएँ।", "शांत, अंधाऱ्या खोलीत विश्रांती घ्या, पाणी प्या आणि वेळेवर जेवा.");

        d("Hypertension", "High Blood Pressure", "उच्च रक्तचाप (हाई बीपी)", "उच्च रक्तदाब (हाय बीपी)", "🫀", 1, 1, "General physician / Cardiologist",
                "Blood pressure stays high (140/90 or above). Often has no symptoms but silently damages the heart, brain and kidneys.")
                .w("headache", 3).w("dizziness", 3).w("blurredvision", 3).w("palpitations", 2).w("chestpain", 2).w("fatigue", 1)
                .alias("bp|blood pressure|hypertension|high bp|हाई बीपी|बीपी|रक्तचाप|रक्तदाब|ब्लड प्रेशर")
                .pre("Check BP regularly - at home or at the health centre", "Cut salt to less than 1 teaspoon a day", "Walk 30 minutes daily and keep a healthy weight", "Stop tobacco and limit alcohol", "Take BP medicines daily, even if you feel well")
                .doc("BP is 180/120 or higher, or you have a severe headache, chest pain or confusion (go to hospital now)", "BP stays above 140/90 on two different days", "Sudden weakness, trouble speaking or vision loss")
                .good("Fruits and vegetables", "Banana, tomato and leafy greens (potassium)", "Oats and whole grains", "Low-fat milk and curd", "Garlic and flaxseed")
                .bad("Extra salt, pickles, papad, chips", "Packaged and instant food", "Fried and oily food", "Too much tea/coffee and alcohol")
                .aid("Sit down and rest in a calm place", "Take slow, deep breaths", "Take your BP tablet only if already prescribed", "Do not take extra tablets on your own", "If BP is very high with chest pain or confusion, call 108")
                .med("Amlodipine / Telmisartan / Atenolol", "Examples of BP tablets; the doctor chooses and sets the dose", true)
                .med("Low-dose aspirin", "Only if your doctor advises", true)
                .med("Never stop BP tablets suddenly", "Can cause a dangerous spike", true)
                .quick("नमक कम करें, रोज़ चलें और बीपी की दवा नियमित लें। बीपी बहुत ज़्यादा हो तो अस्पताल जाएँ।", "मीठ कमी खा, रोज चाला आणि बीपीची औषधे नियमित घ्या. बीपी खूप जास्त असल्यास रुग्णालयात जा.");

        d("Jaundice", "Jaundice / Hepatitis", "पीलिया / हेपेटाइटिस", "कावीळ / हिपॅटायटिस", "🟡", 1, 0, "General physician / Gastroenterologist",
                "Yellowing of the eyes and skin from liver trouble, often hepatitis A or E from contaminated water. Needs a liver function test.")
                .w("yellowing", 5).w("darkurine", 4).w("fatigue", 3).w("lossappetite", 3).w("nausea", 3).w("stomachpain", 2).w("fever", 2).w("itching", 2).w("vomiting", 1)
                .alias("jaundice|hepatitis|पीलिया|कावीळ|हेपेटाइटिस|हिपॅटायटिस|liver")
                .pre("Get a liver function test (bilirubin, SGOT/SGPT) and hepatitis tests", "Rest and drink boiled water", "Avoid alcohol and self-medication, including herbal/desi remedies", "Eat fresh, light, low-fat home-cooked food", "Wash hands; keep food and water clean")
                .doc("Yellow eyes or skin with dark urine - see a doctor in 1-2 days", "Confusion, drowsiness, vomiting blood or swelling of the belly", "Pregnant woman or newborn baby with jaundice")
                .good("Boiled water, sugarcane juice, coconut water", "Khichdi, rice, boiled vegetables", "Fruits like papaya, orange, pomegranate", "Buttermilk", "Low-fat, light home food")
                .bad("Alcohol", "Fried, oily and spicy food", "Street food", "Herbal powders and unknown medicines", "Excess paracetamol and other medicines without advice")
                .aid("Rest and give boiled water or ORS", "Give light, low-fat food", "Stop all unnecessary medicines and alcohol", "Get a liver function test the same week", "Go to hospital if confusion or vomiting blood")
                .med("No specific home medicine", "Treatment depends on the cause; the doctor decides", true)
                .med("ORS / fluids", "Keep hydrated", false)
                .med("Avoid self-medication", "Many tablets and herbal products can harm the liver", true)
                .quick("उबला पानी पिएँ, हल्का खाना खाएँ और शराब व बिना सलाह दवाएँ न लें। लिवर जाँच कराएँ।", "उकळलेले पाणी प्या, हलके अन्न खा आणि दारू व सल्ल्याशिवाय औषधे घेऊ नका. यकृत तपासणी करा.");

        d("Allergy", "Allergy", "एलर्जी", "अॅलर्जी", "🌼", 0, 0, "General physician / Skin specialist",
                "The body overreacts to dust, pollen, food, or other triggers, causing sneezing, itching, watery eyes or rash.")
                .w("sneezing", 4).w("wateryeyes", 4).w("itching", 4).w("rash", 4).w("runnynose", 3).w("cough", 1).w("wheezing", 1)
                .alias("allergy|allergic|एलर्जी|अॅलर्जी|अलर्जी|hives|पित्त")
                .pre("Identify and avoid your trigger (dust, pollen, certain foods)", "Wash face and eyes with clean water after exposure", "Keep bedding clean and dust-free", "Do not scratch; keep nails short", "Wear a mask in dusty places")
                .doc("Swelling of lips, face or tongue, or trouble breathing (emergency - call 108)", "Widespread hives or rash that spreads quickly", "Symptoms do not improve in 3-4 days")
                .good("Fruits and vegetables", "Turmeric, ginger and garlic in food", "Plenty of water", "Home-cooked fresh meals")
                .bad("Foods that trigger your allergy (e.g., shellfish, peanuts, eggs)", "Dust and smoke", "Cold drinks if they trigger symptoms")
                .aid("Move away from the trigger", "Wash the skin or eyes with clean cool water", "Apply a cool, wet cloth to itchy skin", "Take an antihistamine tablet if needed", "Call 108 if lips/face swell or breathing becomes difficult")
                .med("Cetirizine 10 mg", "Once daily at night for adults; may cause sleepiness", false)
                .med("Calamine lotion", "For itchy skin", false)
                .med("Steroid tablets / adrenaline injection", "Doctor decides - for severe allergy", true)
                .quick("एलर्जी का कारण पहचानकर उससे बचें; होंठ या चेहरा सूजे तो तुरंत 108 पर कॉल करें।", "अॅलर्जीचे कारण ओळखून टाळा; ओठ किंवा चेहरा सुजल्यास लगेच 108 वर कॉल करा.");

        d("Dehydration", "Dehydration", "डिहाइड्रेशन (पानी की कमी)", "निर्जलीकरण (पाण्याची कमतरता)", "💧", 1, 2, "General physician",
                "The body loses more water than it takes in, from heat, fever, vomiting or loose motions. Dangerous for children and the elderly.")
                .w("thirst", 5).w("dizziness", 4).w("fatigue", 3).w("headache", 2).w("palpitations", 2).w("diarrhea", 2).w("vomiting", 2)
                .alias("dehydration|dehydrated|heat exhaustion|पानी की कमी|निर्जलीकरण|डिहाइड्रेशन|पाण्याची कमतरता|उन्हाचा त्रास")
                .pre("Drink water regularly - do not wait to feel thirsty", "Use ORS during diarrhoea, vomiting or heat", "Avoid going out in peak afternoon sun", "Wear light cotton clothes and cover your head", "Urine should be light yellow - dark means you need more fluids")
                .doc("Very dry mouth, no urine for 8 hours or sunken eyes", "Confusion, fainting or very fast heartbeat", "Child or elderly person who cannot drink")
                .good("ORS, lemon water with salt and sugar", "Coconut water, buttermilk", "Watermelon, cucumber, orange", "Plenty of plain water")
                .bad("Tea, coffee and cold drinks in excess", "Alcohol", "Salty and very spicy food", "Working in the sun without breaks")
                .aid("Move the person to a cool, shaded place", "Give ORS or water in small, frequent sips", "Loosen clothing and fan the person", "Wipe with a cool, wet cloth", "If confused, fainting or unable to drink - go to hospital / call 108")
                .med("ORS", "Small, frequent sips; main treatment", false)
                .med("Homemade ORS", "1 litre boiled water + 6 level teaspoons sugar + half teaspoon salt", false)
                .med("IV fluids", "Given in hospital for severe dehydration", true)
                .quick("थोड़ा-थोड़ा करके ORS या पानी पिएँ। बेहोशी या चक्कर हो तो अस्पताल जाएँ।", "थोडे थोडे ORS किंवा पाणी प्या. बेशुद्धी किंवा चक्कर आल्यास रुग्णालयात जा.");

        d("Chikungunya", "Chikungunya", "चिकनगुनिया", "चिकनगुनिया", "🦟", 1, 0, "General physician",
                "A mosquito-borne viral fever with severe joint pain and swelling. The joint pain can last weeks.")
                .w("fever", 5).w("jointpain", 5).w("rash", 3).w("bodyache", 3).w("headache", 2).w("fatigue", 2).w("swelling", 1)
                .alias("chikungunya|chikunguniya|चिकनगुनिया|चिकुनगुनिया|चिकनगुण्या")
                .pre("Rest and drink plenty of fluids", "Use paracetamol for fever and pain", "Gentle movement and warm compress for stiff joints", "Prevent mosquito bites; remove stagnant water", "Get a dengue test too, as the symptoms are similar")
                .doc("Fever with bleeding or severe stomach pain (could be dengue)", "Joint pain that lasts more than 2 weeks", "Elderly, newborn or pregnant person with these symptoms")
                .good("Fluids, soups and coconut water", "Fruits rich in vitamin C", "Turmeric milk", "Light, easily digestible food")
                .bad("Oily and spicy food", "Aspirin, ibuprofen or diclofenac until dengue is ruled out", "Cold and stale food")
                .aid("Rest and give plenty of fluids", "Give paracetamol for fever and pain", "Warm compress on stiff joints (after fever settles)", "Do not give aspirin or ibuprofen until a doctor confirms it is not dengue", "See a doctor if joint pain lasts beyond 2 weeks")
                .med("Paracetamol 500 mg", "Adult: 1 tablet every 6 hours if needed", false)
                .med("ORS / fluids", "Keep hydrated", false)
                .med("NSAID painkillers", "Only after dengue is ruled out and a doctor advises", true)
                .quick("आराम करें, पानी पिएँ और जोड़ों के दर्द के लिए सिर्फ पैरासिटामोल लें। डेंगू की जाँच भी कराएँ।", "विश्रांती घ्या, पाणी प्या आणि सांधेदुखीसाठी फक्त पॅरासिटामॉल घ्या. डेंग्यूची तपासणीही करा.");
    }
}
