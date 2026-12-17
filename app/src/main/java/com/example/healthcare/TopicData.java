package com.example.healthcare;

import com.example.healthcare.HealthKnowledge.Topic;

/** First aid library, vaccination guide, helplines and daily health tips. */
final class TopicData {

    private TopicData() {}

    private static Topic fa(String id, String emoji, String en, String hi, String mr, String subtitle, int urgency, String aliases) {
        Topic t = new Topic(id, emoji, en, hi, mr, subtitle, urgency, aliases);
        HealthKnowledge.FIRST_AID.add(t);
        return t;
    }

    static void load() {

        fa("snakebite", "🐍", "Snake Bite", "साँप का काटना", "साप चावणे",
                "Treat every snake bite as an emergency. Anti-snake venom (ASV) at a hospital is the only proven treatment.", 2,
                "snake|snake bite|snakebite|साँप|सांप|साप|सर्प|साप चावला|सांप काटा")
                .sec("Do this", "do",
                        "Keep the person calm and as still as possible - movement spreads venom",
                        "Keep the bitten limb still and slightly below heart level",
                        "Remove rings, bangles, watches and tight clothing before swelling starts",
                        "Note the time of the bite and take a photo of the snake only if it is safe",
                        "Go to the nearest hospital with anti-snake venom immediately; call 108")
                .sec("Do NOT", "dont",
                        "Do not cut the wound, suck the venom or apply ice",
                        "Do not tie a tight tourniquet or rope",
                        "Do not give alcohol, tea or herbal / tantric treatments",
                        "Do not waste time with a quack or ojha - go to hospital",
                        "Do not try to catch or kill the snake")
                .sec("Go to hospital urgently - signs of venom", "warn",
                        "Swelling or pain that spreads, bleeding from the bite or gums",
                        "Drooping eyelids, blurred vision, difficulty swallowing or breathing",
                        "Drowsiness, vomiting or sudden weakness");

        fa("burns", "🔥", "Burns & Scalds", "जलना / झुलसना", "भाजणे",
                "Cool the burn quickly with clean running water - this limits the damage.", 1,
                "burn|burns|scald|scalds|जल गया|जला|भाजले|भाजला|भाजणे|झुलस|गरम पाणी पडले")
                .sec("Do this", "do",
                        "Hold the burn under cool (not ice-cold) running tap water for 20 minutes",
                        "Remove rings, watches and tight items near the burn before it swells",
                        "Cover loosely with a clean, non-fluffy cloth or cling film",
                        "Give sips of water if the person is awake and the burn is large",
                        "Keep the person warm; protect the burned area from dirt")
                .sec("Do NOT", "dont",
                        "Do not apply ice, butter, ghee, toothpaste, haldi or ink",
                        "Do not burst blisters",
                        "Do not remove clothing stuck to the burn",
                        "Do not use fluffy cotton directly on the wound")
                .sec("Call 108 / go to hospital if", "warn",
                        "Burn is larger than the person's palm, or on the face, hands, feet or private parts",
                        "Burn is deep, white/black, or caused by chemicals or electricity",
                        "The person is a child or elderly, or has trouble breathing after smoke");

        fa("bleeding", "🩹", "Bleeding & Cuts", "खून बहना / कटना", "रक्तस्त्राव / जखम",
                "Firm direct pressure stops most bleeding.", 1,
                "bleeding|blood|cut|wound|खून बह|कट गया|जखम|रक्तस्त्राव|खून निकल")
                .sec("Do this", "do",
                        "Wash your hands if possible, then press firmly on the wound with a clean cloth",
                        "Keep pressing for at least 10 minutes without peeking",
                        "Raise the injured arm or leg above the heart level",
                        "If blood soaks through, add more cloth on top - do not remove the first one",
                        "Once bleeding stops, clean with clean water and cover with a bandage")
                .sec("Do NOT", "dont",
                        "Do not apply powder, mud, turmeric or tobacco on the wound",
                        "Do not remove objects stuck deep in the wound",
                        "Do not use a tight tourniquet unless bleeding is life-threatening and pressure fails")
                .sec("Call 108 / go to hospital if", "warn",
                        "Bleeding does not stop after 10 minutes of pressure",
                        "Wound is deep, gaping, or caused by a rusty or dirty object (needs tetanus injection)",
                        "The person feels faint, cold or confused");

        fa("choking", "😮", "Choking (Adult)", "गले में कुछ फँसना", "घशात काही अडकणे",
                "A choking person who cannot cough, speak or breathe needs help immediately.", 2,
                "choking|choke|choked|गला अटक|गले में फँस|घशात अडकले|गुदमर")
                .sec("Do this", "do",
                        "Ask 'Are you choking?' - if they can cough, encourage them to keep coughing",
                        "If they cannot cough, speak or breathe: give up to 5 firm back blows between the shoulder blades",
                        "Then give up to 5 abdominal thrusts: stand behind, fist above the navel, pull sharply inward and upward",
                        "Alternate 5 back blows and 5 abdominal thrusts until the object comes out",
                        "If the person becomes unconscious, call 108 and start CPR")
                .sec("Do NOT", "dont",
                        "Do not slap the back while the person is lying down",
                        "Do not put fingers blindly in the mouth",
                        "For babies under 1 year: give 5 back blows and 5 chest thrusts (NOT abdominal thrusts)");

        fa("cpr", "🫀", "CPR (Hands-only)", "सीपीआर (दिल की मालिश)", "सीपीआर (हृदय मालिश)",
                "For a person who is unresponsive and not breathing normally. Starting early saves lives.", 2,
                "cpr|resuscitation|not breathing|stopped breathing|सीपीआर|सांस बंद|श्वास बंद|दिल बंद|हृदय बंद")
                .sec("Do this", "do",
                        "Check if the person responds and breathes normally - if not, shout for help and call 108",
                        "Place the person flat on their back on a firm surface",
                        "Put the heel of one hand on the centre of the chest, other hand on top",
                        "Push hard and fast: 5-6 cm deep, 100-120 compressions per minute, let the chest rise fully each time",
                        "Keep going without stopping until help arrives or the person starts breathing")
                .sec("Remember", "info",
                        "Do not stop to check again and again; swap with another person every 2 minutes if you are tired",
                        "If an AED is available, switch it on and follow its voice instructions");

        fa("fracture", "🦴", "Fracture / Sprain", "हड्डी टूटना / मोच", "हाड मोडणे / मुरगळणे",
                "Keep the injured part still and get it checked.", 1,
                "fracture|broken bone|sprain|bone|हड्डी|मोच|हाड मोडले|हाड|मुरगळ")
                .sec("Do this", "do",
                        "Keep the injured part still; support it in the position found",
                        "Make a splint with a stick, folded newspaper or cardboard - include the joint above and below",
                        "Apply a cold pack wrapped in cloth for 15-20 minutes",
                        "Raise the limb if it does not cause pain",
                        "Take the person to hospital for an X-ray")
                .sec("Do NOT", "dont",
                        "Do not try to straighten the bone or push it back in",
                        "Do not massage or let a local 'hadwaid' pull the limb",
                        "Do not give food or drink if surgery may be needed")
                .sec("Call 108 if", "warn",
                        "Bone is sticking out, bleeding heavily or the limb looks bent",
                        "Neck, back or head injury - do not move the person",
                        "Fingers or toes turn blue/cold");

        fa("heatstroke", "☀️", "Heat Stroke", "लू लगना", "उष्माघात (उन्हाचा झटका)",
                "A medical emergency in summer. Cool the person down quickly.", 2,
                "heat stroke|heatstroke|sunstroke|sun stroke|लू लग|उष्माघात|उन्हाचा|तापमान जास्त")
                .sec("Do this", "do",
                        "Move the person to a cool, shaded place immediately",
                        "Remove extra clothing and fan the person",
                        "Cool the body with wet cloths on the neck, armpits, groin and forehead",
                        "Give sips of ORS or cool water only if fully awake",
                        "Call 108 - heat stroke needs hospital care")
                .sec("Signs", "warn",
                        "Body very hot with little or no sweating, headache, dizziness",
                        "Confusion, fast pulse, fainting or fits")
                .sec("Do NOT", "dont",
                        "Do not give fluids if the person is unconscious or vomiting",
                        "Do not give tea, coffee or alcohol");

        fa("dogbite", "🐕", "Dog / Animal Bite", "कुत्ते / जानवर का काटना", "कुत्रा / प्राणी चावणे",
                "Rabies is fatal but preventable with prompt washing and vaccination.", 2,
                "dog bite|dogbite|animal bite|rabies|monkey|कुत्ता|कुत्रा|कुत्ते|रेबीज|रेबिज|पिसाळलेला")
                .sec("Do this", "do",
                        "Wash the wound immediately with soap and running water for 15 minutes",
                        "Apply antiseptic such as povidone-iodine after washing",
                        "Go to a hospital the same day for anti-rabies vaccine; severe bites may also need immunoglobulin",
                        "Do not wait to see if the animal falls sick",
                        "Also ask about a tetanus injection")
                .sec("Do NOT", "dont",
                        "Do not apply chilli, turmeric, oil or any home remedy to the wound",
                        "Do not stitch or tightly bandage the wound",
                        "Do not delay vaccination even if the dog looks healthy");

        fa("seizure", "⚡", "Seizure / Fits", "दौरा / मिर्गी", "फिट / झटके",
                "Most seizures stop on their own within 1-3 minutes. Protect the person from injury.", 1,
                "seizure|fits|epilepsy|convulsion|दौरा|मिर्गी|फिट|झटके|आकडी")
                .sec("Do this", "do",
                        "Move hard or sharp objects away and cushion the head",
                        "Loosen tight clothing around the neck",
                        "Note the time the seizure started",
                        "After the shaking stops, gently turn the person on their side (recovery position)",
                        "Stay with them until fully awake")
                .sec("Do NOT", "dont",
                        "Do not hold the person down or put anything in the mouth",
                        "Do not give water, food or medicine until fully awake",
                        "Do not make them smell shoes or onion")
                .sec("Call 108 if", "warn",
                        "Seizure lasts more than 5 minutes or repeats",
                        "First seizure, injury, pregnancy or trouble breathing afterwards");

        fa("fainting", "😵", "Fainting", "बेहोशी / चक्कर", "चक्कर / बेशुद्ध होणे",
                "Usually from low blood pressure, heat or not eating. Lay the person down.", 1,
                "faint|fainting|fainted|unconscious|बेहोश|बेहोशी|चक्कर आकर गिर|बेशुद्ध|चक्कर येऊन")
                .sec("Do this", "do",
                        "Lay the person flat on their back and raise the legs about 30 cm",
                        "Loosen tight clothes and give fresh air",
                        "Check breathing - if not breathing normally, call 108 and start CPR",
                        "Once awake, let them sit up slowly and give sips of water or ORS",
                        "Turn on the side if they vomit")
                .sec("Do NOT", "dont",
                        "Do not splash water on the face or slap the person",
                        "Do not give anything to eat or drink while unconscious",
                        "Do not make them stand up quickly");

        fa("poisoning", "☠️", "Poisoning", "ज़हर खाना", "विषबाधा",
                "Act fast. Take the container or sample to the hospital.", 2,
                "poison|poisoning|poisonous|pesticide|insecticide|ज़हर|जहर|विष|कीटनाशक|विषबाधा|किटकनाशक")
                .sec("Do this", "do",
                        "Call 108 and take the person to hospital immediately",
                        "Take the container, packet or sample with you so doctors know what was taken",
                        "If poison is on the skin or clothes: remove the clothes and wash the skin with plenty of water",
                        "If awake, keep the person calm; if drowsy, lay them on their side",
                        "Fresh air if poison was inhaled (e.g., gas) - protect yourself first")
                .sec("Do NOT", "dont",
                        "Do not make the person vomit (no salt water, no finger in the throat)",
                        "Do not give milk, ghee or home remedies",
                        "Do not wait for symptoms to appear");

        fa("electricshock", "🔌", "Electric Shock", "बिजली का झटका", "विजेचा धक्का",
                "Do not touch the person until the power is off.", 2,
                "electric|electric shock|electrocution|current|बिजली का झटका|करंट|विजेचा धक्का|शॉक")
                .sec("Do this", "do",
                        "Switch off the power at the main switch or remove the plug",
                        "If you cannot switch off, push the person away using a dry wooden stick or dry cloth - stand on dry ground",
                        "Call 108 even if the person seems fine",
                        "If not breathing, start CPR",
                        "Cool any burns with running water and cover loosely")
                .sec("Do NOT", "dont",
                        "Do not touch the person while they are in contact with current",
                        "Do not use metal or wet objects");

        fa("stroke", "🧠", "Stroke (Brain Attack)", "लकवा / स्ट्रोक", "पक्षाघात / स्ट्रोक",
                "Every minute counts. Remember FAST.", 2,
                "stroke|paralysis|lakwa|लकवा|पक्षाघात|स्ट्रोक|अर्धांगवायू")
                .sec("Remember FAST", "info",
                        "F - Face drooping on one side when smiling",
                        "A - Arm weakness: cannot lift one arm",
                        "S - Speech slurred or confused",
                        "T - Time: call 108 immediately and note the time symptoms began")
                .sec("Do this", "do",
                        "Call 108 and go to a hospital with CT scan facilities",
                        "Keep the person lying with head slightly raised",
                        "Note the time when symptoms started",
                        "Loosen clothing and keep calm")
                .sec("Do NOT", "dont",
                        "Do not give food, water or tablets (including aspirin)",
                        "Do not wait to see if it gets better");

        fa("heartattack", "💔", "Heart Attack", "हार्ट अटैक", "हृदयविकाराचा झटका",
                "Chest pain or pressure with sweating or breathlessness may be a heart attack.", 2,
                "heart attack|हार्ट अटैक|दिल का दौरा|हृदयविकार|हृदयविकाराचा")
                .sec("Do this", "do",
                        "Call 108 immediately - do not drive yourself",
                        "Sit the person down in a comfortable position and keep calm",
                        "Loosen tight clothing",
                        "If not allergic and 108/doctor advises, chew one 300 mg aspirin tablet",
                        "If the person collapses and is not breathing, start hands-only CPR")
                .sec("Warning signs", "warn",
                        "Chest pressure, tightness or pain lasting more than a few minutes",
                        "Pain spreading to arm, jaw, neck or back; cold sweat, nausea, breathlessness");

        // ---------------------------------------------------------- vaccination
        HealthKnowledge.VACCINES = new Topic("vaccines", "💉", "Vaccination Guide", "टीकाकरण गाइड", "लसीकरण मार्गदर्शक",
                "Based on India's Universal Immunisation Programme (UIP). Schedules are updated by the government - confirm with your ASHA / ANM / Anganwadi.", 0, "")
                .sec("At birth", "info", "BCG", "OPV-0 (oral polio, zero dose)", "Hepatitis B birth dose")
                .sec("6 weeks", "info", "OPV-1, Pentavalent-1", "Rotavirus-1", "fIPV-1 (injectable polio)", "PCV-1 (pneumococcal)")
                .sec("10 weeks", "info", "OPV-2, Pentavalent-2", "Rotavirus-2")
                .sec("14 weeks", "info", "OPV-3, Pentavalent-3", "Rotavirus-3", "fIPV-2", "PCV-2")
                .sec("9-12 months", "info", "Measles-Rubella (MR) dose 1", "JE dose 1 (in endemic districts)", "fIPV-3", "PCV booster", "Vitamin A first dose")
                .sec("16-24 months", "info", "MR dose 2", "JE dose 2 (in endemic districts)", "DPT booster 1", "OPV booster", "Vitamin A every 6 months till age 5")
                .sec("5-6 years", "info", "DPT booster 2")
                .sec("10 and 16 years", "info", "Td (tetanus-diphtheria) at 10 years", "Td at 16 years")
                .sec("Pregnant women", "info", "Td dose 1 as early as possible in pregnancy", "Td dose 2 after 4 weeks (or a Td booster if vaccinated in the last 3 years)", "IFA tablets and calcium as advised by ANM")
                .sec("Remember", "warn", "Carry the MCP (Mother-Child Protection) card to every visit",
                        "Mild fever after vaccination is common - give paracetamol drops/tablet as advised",
                        "Missed a dose? Do not restart - just take the next dose as soon as possible");

        // ------------------------------------------------------------ helplines
        h("108", "Ambulance (emergency)", "एम्बुलेंस (आपातकाल)", "रुग्णवाहिका (आणीबाणी)");
        h("112", "National emergency number", "राष्ट्रीय आपातकालीन नंबर", "राष्ट्रीय आणीबाणी क्रमांक");
        h("102", "Mother & child ambulance", "माँ और बच्चे की एम्बुलेंस", "माता व बाल रुग्णवाहिका");
        h("104", "Health helpline (state)", "स्वास्थ्य हेल्पलाइन (राज्य)", "आरोग्य हेल्पलाइन (राज्य)");
        h("181", "Women helpline", "महिला हेल्पलाइन", "महिला हेल्पलाइन");
        h("1098", "Childline", "चाइल्डलाइन", "चाइल्डलाइन");
        h("14416", "Tele-MANAS mental health helpline", "टेली-मानस मानसिक स्वास्थ्य हेल्पलाइन", "टेली-मानस मानसिक आरोग्य हेल्पलाइन");

        // ----------------------------------------------------------------- tips
        String[] tips = {
                "Wash your hands with soap for 20 seconds before eating and after using the toilet.",
                "Drink at least 8 glasses of clean, boiled or filtered water every day.",
                "Walk briskly for 30 minutes a day - it protects your heart and controls sugar.",
                "Eat a rainbow: include at least 2-3 different coloured vegetables every day.",
                "Sleep 7-8 hours. Poor sleep raises the risk of BP, diabetes and low mood.",
                "Cover water storage tanks and empty coolers weekly to stop mosquito breeding.",
                "Cut down on salt: less than 1 teaspoon (5 g) a day helps keep blood pressure normal.",
                "Do not ignore a cough lasting more than 2 weeks - get tested for TB for free.",
                "Use ORS, not just plain water, when you have loose motions.",
                "Never stop BP, sugar or TB medicines on your own, even when you feel better.",
                "Pregnant? Take IFA and calcium tablets and attend every ANC check-up.",
                "Wash fruits and vegetables well and eat freshly cooked food.",
                "Quit tobacco - your heart, lungs and wallet will thank you within weeks.",
                "Check your blood pressure and sugar once a year after age 30.",
                "Get children vaccinated on time - keep the MCP card safe.",
                "Take 5 minutes of deep breathing daily to reduce stress.",
                "Do not take antibiotics without a doctor's advice - it causes resistance.",
                "Cook with a chimney or ventilation - smoke from chulha harms the lungs.",
                "Eat iron-rich food (spinach, jaggery, dates) with lemon for better absorption.",
                "Wear a helmet and seat belt - most road injuries are preventable.",
                "Sit less: stand up and stretch for 2 minutes every hour.",
                "Limit sugary drinks; choose coconut water, buttermilk or lemon water.",
                "Breastfeed exclusively for the first 6 months.",
                "Keep emergency numbers 108 and 112 saved and visible at home.",
                "Look after your mental health too - talk to someone you trust when you feel low.",
                "Dry your feet properly and check them daily if you have diabetes.",
                "Protect your eyes - rest from screens every 20 minutes (20-20-20 rule).",
                "Keep medicines out of children's reach.",
        };
        java.util.Collections.addAll(HealthKnowledge.TIPS, tips);
    }

    private static void h(String number, String en, String hi, String mr) {
        HealthKnowledge.HELPLINES.add(new String[]{number, en, hi, mr});
    }
}
