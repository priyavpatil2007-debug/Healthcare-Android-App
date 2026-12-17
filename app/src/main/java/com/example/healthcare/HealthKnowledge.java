package com.example.healthcare;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Offline medical knowledge base + symptom scoring engine + chatbot brain.
 * Pure Java (no Android classes) so it can be unit-tested on the JVM.
 *
 * NOTE: This is health EDUCATION content, not a diagnosis tool.
 */
public final class HealthKnowledge {

    private HealthKnowledge() {}

    // ------------------------------------------------------------------ models

    public static final class Symptom {
        public final String id, en, hi, mr, group, redText;
        public final List<String> aliases = new ArrayList<>();

        Symptom(String id, String en, String hi, String mr, String group, String aliasesPipe, String redText) {
            this.id = id; this.en = en; this.hi = hi; this.mr = mr; this.group = group; this.redText = redText;
            addAliases(aliases, aliasesPipe);
            addAliases(aliases, en.toLowerCase(Locale.ROOT) + "|" + hi + "|" + mr);
        }

        public boolean isRedFlag() { return redText != null; }

        public String name(String lang) { return pick(lang, en, hi, mr); }
    }

    public static final class Medicine {
        public final String name, how;
        public final boolean rx; // true = prescription / doctor only

        Medicine(String name, String how, boolean rx) { this.name = name; this.how = how; this.rx = rx; }
    }

    public static final class Disease {
        public final String id, en, hi, mr, emoji, specialist, description;
        public final int urgency;   // 0 self-care, 1 see a doctor soon, 2 urgent
        public final int ageBias;   // 0 none, 1 more common in adults 40+, 2 more common in children
        public String quickHi = "", quickMr = "";
        public final LinkedHashMap<String, Integer> weights = new LinkedHashMap<>();
        public final List<String> precautions = new ArrayList<>();
        public final List<String> goodFood = new ArrayList<>();
        public final List<String> badFood = new ArrayList<>();
        public final List<String> firstAid = new ArrayList<>();
        public final List<String> whenDoctor = new ArrayList<>();
        public final List<String> aliases = new ArrayList<>();
        public final List<Medicine> medicines = new ArrayList<>();

        Disease(String id, String en, String hi, String mr, String emoji, int urgency, int ageBias,
                String specialist, String description) {
            this.id = id; this.en = en; this.hi = hi; this.mr = mr; this.emoji = emoji;
            this.urgency = urgency; this.ageBias = ageBias; this.specialist = specialist;
            this.description = description;
            addAliases(aliases, en.toLowerCase(Locale.ROOT) + "|" + hi + "|" + mr);
        }

        public String name(String lang) { return pick(lang, en, hi, mr); }
        public Disease w(String symptom, int weight) { weights.put(symptom, weight); return this; }
        public Disease pre(String... a) { Collections.addAll(precautions, a); return this; }
        public Disease good(String... a) { Collections.addAll(goodFood, a); return this; }
        public Disease bad(String... a) { Collections.addAll(badFood, a); return this; }
        public Disease aid(String... a) { Collections.addAll(firstAid, a); return this; }
        public Disease doc(String... a) { Collections.addAll(whenDoctor, a); return this; }
        public Disease alias(String pipe) { addAliases(aliases, pipe); return this; }
        public Disease med(String name, String how, boolean rx) { medicines.add(new Medicine(name, how, rx)); return this; }
        public Disease quick(String hi, String mr) { this.quickHi = hi; this.quickMr = mr; return this; }
    }

    public static final class Section {
        public final String heading;
        public final List<String> items = new ArrayList<>();
        public final String style; // "info", "do", "dont", "warn"

        Section(String heading, String style, String... items) {
            this.heading = heading; this.style = style; Collections.addAll(this.items, items);
        }
    }

    /** Generic information page: first aid topic, vaccination guide, disease page... */
    public static final class Topic {
        public final String id, emoji, en, hi, mr, subtitle;
        public final int urgency;
        public final List<Section> sections = new ArrayList<>();
        public final List<String> aliases = new ArrayList<>();

        Topic(String id, String emoji, String en, String hi, String mr, String subtitle, int urgency, String aliasesPipe) {
            this.id = id; this.emoji = emoji; this.en = en; this.hi = hi; this.mr = mr;
            this.subtitle = subtitle; this.urgency = urgency;
            addAliases(aliases, aliasesPipe);
            addAliases(aliases, en.toLowerCase(Locale.ROOT) + "|" + hi + "|" + mr);
        }

        public String title(String lang) { return pick(lang, en, hi, mr); }
        public Topic sec(String heading, String style, String... items) { sections.add(new Section(heading, style, items)); return this; }
    }

    public static final class Match implements Serializable {
        private static final long serialVersionUID = 1L;
        public final String id;
        public final int pct;
        public Match(String id, int pct) { this.id = id; this.pct = pct; }
    }

    public static final class Diagnosis implements Serializable {
        private static final long serialVersionUID = 1L;
        public final ArrayList<String> symptomIds = new ArrayList<>();
        public final ArrayList<Match> matches = new ArrayList<>();
        public final ArrayList<String> redFlags = new ArrayList<>();
        public boolean unclear;
        public int urgency;
        public int age, severity, duration;
        public long time = System.currentTimeMillis();

        public String topId() { return matches.isEmpty() ? "Normal" : matches.get(0).id; }
        public int topPct() { return matches.isEmpty() ? 0 : matches.get(0).pct; }
    }

    // ---------------------------------------------------------------- registry

    public static final LinkedHashMap<String, Symptom> SYMPTOMS = new LinkedHashMap<>();
    public static final LinkedHashMap<String, Disease> DISEASES = new LinkedHashMap<>();
    public static final List<Topic> FIRST_AID = new ArrayList<>();
    public static final List<String> TIPS = new ArrayList<>();
    /** {number, English label, Hindi label, Marathi label} */
    public static final List<String[]> HELPLINES = new ArrayList<>();
    public static Topic VACCINES;

    /** Symptom groups in display order: {key, en, hi, mr}. */
    public static final String[][] GROUPS = {
            {"general", "General", "सामान्य", "सामान्य"},
            {"head", "Head, Eyes & Throat", "सिर, आँख और गला", "डोके, डोळे आणि घसा"},
            {"chest", "Chest & Breathing", "छाती और सांस", "छाती आणि श्वास"},
            {"stomach", "Stomach & Urine", "पेट और पेशाब", "पोट आणि लघवी"},
            {"skin", "Skin & Joints", "त्वचा और जोड़", "त्वचा आणि सांधे"},
    };

    static {
        SymptomData.load();
        DiseaseData.load();
        TopicData.load();
    }

    static void add(Symptom s) { SYMPTOMS.put(s.id, s); }
    static void add(Disease d) { DISEASES.put(d.id, d); }

    // ----------------------------------------------------------------- helpers

    public static String pick(String lang, String en, String hi, String mr) {
        if ("hi".equals(lang)) return hi;
        if ("mr".equals(lang)) return mr;
        return en;
    }

    static void addAliases(List<String> target, String pipe) {
        if (pipe == null) return;
        for (String s : pipe.split("\\|")) {
            String t = s.trim().toLowerCase(Locale.ROOT);
            if (t.length() > 0 && !target.contains(t)) target.add(t);
        }
    }

    public static String join(String sep, Collection<String> parts) {
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            if (sb.length() > 0) sb.append(sep);
            sb.append(p);
        }
        return sb.toString();
    }

    public static Disease disease(String id) {
        Disease d = id == null ? null : DISEASES.get(id);
        return d != null ? d : DISEASES.get("Normal");
    }

    public static String urgencyLabel(int urgency) {
        if (urgency >= 2) return "Urgent - get medical help now";
        if (urgency == 1) return "See a doctor soon";
        return "Self-care is usually enough";
    }

    public static String urgencyShort(int urgency) {
        if (urgency >= 2) return "High Risk";
        if (urgency == 1) return "Medium Risk";
        return "Low Risk";
    }

    public static String tipOfTheDay(long timeMillis) {
        if (TIPS.isEmpty()) return "";
        int day = (int) (timeMillis / 86400000L);
        return TIPS.get(Math.abs(day) % TIPS.size());
    }

    /** Builds a generic info page for a disease so it can be shown in TopicDetailActivity. */
    public static Topic diseaseTopic(Disease d, String lang) {
        Topic t = new Topic(d.id, d.emoji, d.en, d.hi, d.mr, d.description, d.urgency, null);
        List<String> syms = new ArrayList<>();
        for (String sid : d.weights.keySet()) {
            Symptom s = SYMPTOMS.get(sid);
            if (s != null) syms.add(s.name(lang));
        }
        if (!syms.isEmpty()) t.sec("Common symptoms", "info", syms.toArray(new String[0]));
        if (!d.precautions.isEmpty()) t.sec("What you can do", "do", d.precautions.toArray(new String[0]));
        if (!d.whenDoctor.isEmpty()) t.sec("See a doctor if", "warn", d.whenDoctor.toArray(new String[0]));
        if (!d.firstAid.isEmpty()) t.sec("First aid steps", "do", d.firstAid.toArray(new String[0]));
        if (!d.goodFood.isEmpty()) t.sec("Foods to eat", "do", d.goodFood.toArray(new String[0]));
        if (!d.badFood.isEmpty()) t.sec("Foods to avoid", "dont", d.badFood.toArray(new String[0]));
        if (!d.specialist.isEmpty()) t.sec("Which doctor?", "info", d.specialist);
        return t;
    }

    public static Topic topicById(String id) {
        if ("vaccines".equals(id)) return VACCINES;
        for (Topic t : FIRST_AID) if (t.id.equals(id)) return t;
        return null;
    }

    // ------------------------------------------------------------------ engine

    /**
     * Scores every condition against the selected symptoms.
     *
     * @param severity 0 mild, 1 moderate, 2 severe
     * @param duration 0 under a day, 1 one to three days, 2 four to seven days, 3 over a week
     * @param mlId     optional prediction from the on-device TFLite model (or null)
     * @param mlConf   0..1 confidence of the ML prediction
     */
    public static Diagnosis diagnose(Collection<String> selected, int age, int severity, int duration,
                                     String mlId, float mlConf) {
        Diagnosis dg = new Diagnosis();
        dg.age = age; dg.severity = severity; dg.duration = duration;
        Set<String> sel = new LinkedHashSet<>(selected);
        dg.symptomIds.addAll(sel);

        final List<Match> scored = new ArrayList<>();
        final Map<String, Double> raws = new LinkedHashMap<>();

        if (!sel.isEmpty()) {
            for (Disease d : DISEASES.values()) {
                if (d.id.equals("Normal")) continue;
                double hit = 0, total = 0;
                int matched = 0;
                boolean core = false;
                for (int w : d.weights.values()) total += w;
                for (String s : sel) {
                    Integer w = d.weights.get(s);
                    if (w != null) { hit += w; matched++; if (w >= 4) core = true; }
                }
                if (matched == 0 || total == 0) continue;

                double coverage = hit / total;
                double precision = (double) matched / sel.size();
                double evidence = 0.55 + 0.15 * Math.min(3, matched);
                double raw = (0.6 * coverage + 0.4 * precision) * evidence;
                if (!core) raw *= 0.6;

                if (d.ageBias == 1) { if (age >= 40) raw *= 1.10; else if (age > 0 && age < 18) raw *= 0.70; }
                if (d.ageBias == 2 && age > 0 && age <= 15) raw *= 1.08;

                if (mlId != null && mlId.equals(d.id) && mlConf >= 0.5f) raw += 0.10 * Math.min(1f, mlConf);

                raws.put(d.id, raw);
            }
        }

        List<String> ids = new ArrayList<>(raws.keySet());
        Collections.sort(ids, new Comparator<String>() {
            @Override public int compare(String a, String b) { return Double.compare(raws.get(b), raws.get(a)); }
        });
        for (String id : ids) {
            double raw = raws.get(id);
            if (raw < 0.15 || scored.size() >= 3) continue;
            scored.add(new Match(id, (int) Math.round(Math.min(0.95, raw) * 100)));
        }
        dg.matches.addAll(scored);
        dg.unclear = scored.isEmpty();

        // ---- urgency
        int urg = dg.unclear ? 0 : disease(dg.topId()).urgency;
        if (severity >= 2) urg = Math.min(2, urg + 1);
        if (duration >= 3 && (sel.contains("fever") || sel.contains("cough") || sel.contains("weightloss")
                || sel.contains("diarrhea") || sel.contains("vomiting"))) urg = Math.max(urg, 1);

        for (String s : sel) {
            Symptom sym = SYMPTOMS.get(s);
            if (sym == null || !sym.isRedFlag()) continue;
            if (s.equals("stiffneck") && !sel.contains("fever")) continue; // only a red flag together with fever
            dg.redFlags.add(sym.redText);
            urg = 2;
        }
        if (sel.contains("breathing") && severity >= 2) {
            dg.redFlags.add("Severe difficulty in breathing needs immediate medical attention.");
            urg = 2;
        }
        if (age > 0 && age < 5 && sel.contains("fever") && severity >= 1) {
            dg.redFlags.add("Fever in a small child should be checked by a doctor the same day.");
            urg = Math.max(urg, 1);
        }
        dg.urgency = urg;
        return dg;
    }

    // --------------------------------------------------------------- chatbot

    private static final String DISCLAIMER_EN = "\n\n⚠ This is general health information, not a diagnosis. Please see a doctor for proper advice.";
    private static final String DISCLAIMER_HI = "\n\n⚠ यह सामान्य जानकारी है, निदान नहीं। सही सलाह के लिए डॉक्टर से मिलें।";
    private static final String DISCLAIMER_MR = "\n\n⚠ ही सामान्य माहिती आहे, निदान नाही. योग्य सल्ल्यासाठी डॉक्टरांना भेटा.";

    private static String disclaimer(String lang) { return pick(lang, DISCLAIMER_EN, DISCLAIMER_HI, DISCLAIMER_MR); }

    private static boolean has(String norm, Set<String> tokens, String alias) {
        if (alias.length() <= 3) return tokens.contains(alias);
        return norm.contains(alias);
    }

    private static boolean hasAny(String norm, Set<String> tokens, String... words) {
        for (String w : words) if (has(norm, tokens, w)) return true;
        return false;
    }

    private static Set<String> tokenize(String norm) {
        Set<String> out = new LinkedHashSet<>();
        for (String t : norm.split("[^\\p{L}\\p{M}\\p{N}]+")) if (t.length() > 0) out.add(t);
        return out;
    }

    private static boolean looksDevanagari(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= 0x0900 && c <= 0x097F) return true;
        }
        return false;
    }

    /** Devanagari is shared by Hindi and Marathi - guess which one from common words. */
    private static String devanagariLanguage(Set<String> tokens, String uiLang) {
        String[] marathi = {"मला", "माझ्या", "माझे", "माझी", "आहे", "आहेत", "आणि", "नाही", "होत", "होतोय", "करा", "काय", "किती", "झाले", "आलं", "येत", "दुखत", "वाटत", "घ्यावे", "तुम्ही", "मी", "चावला", "आला"};
        String[] hindi = {"मुझे", "मेरा", "मेरी", "मेरे", "है", "हैं", "और", "नहीं", "क्या", "कैसे", "करें", "हो", "रहा", "रही", "दर्द", "लग", "आपको", "में", "का", "की", "के", "काटा"};
        int m = 0, h = 0;
        for (String t : tokens) {
            for (String w : marathi) if (t.equals(w)) m++;
            for (String w : hindi) if (t.equals(w)) h++;
        }
        if (m > h) return "mr";
        if (h > m) return "hi";
        return "en".equals(uiLang) ? "hi" : uiLang;
    }

    private static String bullets(Collection<String> items, int max) {
        StringBuilder sb = new StringBuilder();
        int n = 0;
        for (String s : items) {
            if (n++ >= max) break;
            sb.append("• ").append(s).append('\n');
        }
        return sb.toString().trim();
    }

    /** @param lang UI language "en", "hi" or "mr" - used when the question itself has no clear script. */
    public static String answer(String question, String lang) {
        String norm = question == null ? "" : question.toLowerCase(Locale.ROOT).trim();
        Set<String> tokens = tokenize(norm);
        if (looksDevanagari(norm)) lang = devanagariLanguage(tokens, lang);

        if (norm.isEmpty()) return pick(lang, "Please type your health question.", "कृपया अपना स्वास्थ्य प्रश्न लिखें।", "कृपया तुमचा आरोग्य प्रश्न लिहा.");

        if (hasAny(norm, tokens, "hello", "hi", "hey", "namaste", "namaskar", "नमस्ते", "नमस्कार", "हैलो", "हॅलो")) {
            return pick(lang,
                    "Namaste! 🙏 I'm your ArogyaAI health assistant.\nYou can ask me about symptoms (\"I have fever and body pain\"), diseases (\"diabetes diet\"), or emergencies (\"snake bite\").",
                    "नमस्ते! 🙏 मैं आपका ArogyaAI स्वास्थ्य सहायक हूँ।\nआप लक्षण (\"मुझे बुखार और बदन दर्द है\"), बीमारी (\"डायबिटीज़ आहार\") या आपात स्थिति (\"साँप का काटना\") के बारे में पूछ सकते हैं।",
                    "नमस्कार! 🙏 मी तुमचा ArogyaAI आरोग्य सहाय्यक आहे.\nतुम्ही लक्षणे (\"मला ताप आणि अंगदुखी आहे\"), आजार (\"मधुमेह आहार\") किंवा आणीबाणी (\"साप चावला\") याबद्दल विचारू शकता.");
        }
        if (hasAny(norm, tokens, "thanks", "thank", "thx", "धन्यवाद", "शुक्रिया", "आभार")) {
            return pick(lang, "You're welcome! Stay healthy 🌿", "आपका स्वागत है! स्वस्थ रहें 🌿", "तुमचे स्वागत आहे! निरोगी रहा 🌿");
        }

        // emergencies / first aid topics
        for (Topic t : FIRST_AID) {
            for (String a : t.aliases) {
                if (has(norm, tokens, a)) return firstAidReply(t, lang);
            }
        }
        if (hasAny(norm, tokens, "ambulance", "emergency", "108", "112", "एम्बुलेंस", "रुग्णवाहिका", "आपातकाल", "आणीबाणी")) {
            return pick(lang,
                    "🚨 Emergency numbers:\n• 108 - Ambulance\n• 112 - National emergency number\n• 102 - Mother & child ambulance\nOpen the red SOS button on the Home screen for one-tap calling and location sharing.",
                    "🚨 आपातकालीन नंबर:\n• 108 - एम्बुलेंस\n• 112 - राष्ट्रीय आपातकालीन नंबर\n• 102 - माँ और बच्चे की एम्बुलेंस\nहोम स्क्रीन पर लाल SOS बटन से सीधे कॉल और लोकेशन शेयर करें।",
                    "🚨 आणीबाणी क्रमांक:\n• 108 - रुग्णवाहिका\n• 112 - राष्ट्रीय आणीबाणी क्रमांक\n• 102 - माता व बाल रुग्णवाहिका\nहोम स्क्रीनवरील लाल SOS बटणाने थेट कॉल व लोकेशन शेअर करा.");
        }
        if (hasAny(norm, tokens, "hospital", "clinic", "doctor near", "दवाखाना", "अस्पताल", "रुग्णालय", "हॉस्पिटल")) {
            return pick(lang,
                    "🏥 Open the Explore tab → \"Nearby Hospitals\" to see hospitals around you on the map.",
                    "🏥 Explore टैब → \"नज़दीकी अस्पताल\" खोलकर अपने पास के अस्पताल नक्शे पर देखें।",
                    "🏥 Explore टॅब → \"जवळचे रुग्णालय\" उघडून तुमच्या जवळची रुग्णालये नकाशावर पाहा.");
        }
        if (hasAny(norm, tokens, "bmi", "weight check", "ideal weight")) {
            return pick(lang,
                    "⚖ Use Explore → Health Tools to calculate your BMI, check blood pressure/sugar readings and track water intake.",
                    "⚖ Explore → Health Tools में BMI, ब्लड प्रेशर/शुगर जांच और पानी ट्रैकर उपलब्ध है।",
                    "⚖ Explore → Health Tools मध्ये BMI, रक्तदाब/साखर तपासणी आणि पाणी ट्रॅकर आहे.");
        }
        if (hasAny(norm, tokens, "vaccine", "vaccination", "immunisation", "immunization", "टीका", "लसीकरण", "लस")) {
            return pick(lang,
                    "💉 Open Explore → Vaccination Guide for the India child & pregnancy immunisation schedule. Your ASHA/ANM can confirm dates.",
                    "💉 Explore → टीकाकरण गाइड में बच्चों और गर्भवती महिलाओं का टीकाकरण कार्यक्रम देखें। तारीख की पुष्टि ASHA/ANM से करें।",
                    "💉 Explore → लसीकरण मार्गदर्शक मध्ये बालक व गर्भवती महिलांचे लसीकरण वेळापत्रक पाहा. तारखा ASHA/ANM कडून निश्चित करा.");
        }

        // disease by name
        Disease hit = null;
        for (Disease d : DISEASES.values()) {
            if (d.id.equals("Normal")) continue;
            for (String a : d.aliases) {
                if (has(norm, tokens, a)) { hit = d; break; }
            }
            if (hit != null) break;
        }

        // symptoms described in free text
        List<String> found = new ArrayList<>();
        for (Symptom s : SYMPTOMS.values()) {
            for (String a : s.aliases) {
                if (has(norm, tokens, a)) { found.add(s.id); break; }
            }
        }
        boolean wantsDetail = hasAny(norm, tokens, "diet", "food", "eat", "medicine", "medicines", "tablet", "tablets",
                "treatment", "symptom", "symptoms", "prevent", "prevention", "आहार", "खाना", "खाणे", "दवा", "दवाई",
                "औषध", "गोळी", "इलाज", "उपचार", "लक्षण", "लक्षणे", "बचाव", "काळजी");
        // "I have fever and body pain" should be handled as symptoms, not as the disease called Fever
        boolean softDisease = hit != null && (hit.id.equals("Fever") || hit.id.equals("CommonCold")
                || hit.id.equals("Dehydration") || hit.id.equals("Allergy") || hit.id.equals("Migraine"));
        if (hit != null && !(softDisease && found.size() >= 2 && !wantsDetail)) return diseaseReply(hit, norm, tokens, lang);
        if (!found.isEmpty()) return symptomReply(found, lang);

        return pick(lang,
                "🤔 I couldn't understand that. Try asking like:\n• \"I have fever and headache\"\n• \"Diabetes diet\"\n• \"Snake bite first aid\"\n• \"What is dengue?\"",
                "🤔 मैं समझ नहीं पाया। इस तरह पूछें:\n• \"मुझे बुखार और सिरदर्द है\"\n• \"डायबिटीज़ आहार\"\n• \"साँप के काटने पर क्या करें\"\n• \"डेंगू क्या है?\"",
                "🤔 मला समजले नाही. असे विचारा:\n• \"मला ताप आणि डोकेदुखी आहे\"\n• \"मधुमेह आहार\"\n• \"साप चावल्यास काय करावे\"\n• \"डेंग्यू म्हणजे काय?\"");
    }

    private static String firstAidReply(Topic t, String lang) {
        StringBuilder sb = new StringBuilder();
        sb.append(t.emoji).append(' ').append(t.title(lang)).append("\n");
        if (t.urgency >= 2) {
            sb.append(pick(lang, "🚨 Call 108 / go to the nearest hospital immediately.\n",
                    "🚨 तुरंत 108 पर कॉल करें / नज़दीकी अस्पताल जाएँ।\n",
                    "🚨 ताबडतोब 108 वर कॉल करा / जवळच्या रुग्णालयात जा.\n"));
        }
        for (Section s : t.sections) {
            if (s.style.equals("do") || s.style.equals("dont")) {
                String label = s.style.equals("do") && s.heading.equals("Do this") ? pick(lang, "Do this", "यह करें", "हे करा")
                        : s.style.equals("dont") && s.heading.equals("Do NOT") ? pick(lang, "Do NOT", "यह न करें", "हे करू नका") : s.heading;
                sb.append('\n').append(s.style.equals("do") ? "✅ " : "🚫 ").append(label).append(":\n").append(bullets(s.items, 5)).append('\n');
            }
        }
        sb.append("\n").append(pick(lang, "Open Explore → First Aid Guide for full steps.", "पूरी जानकारी के लिए Explore → First Aid Guide खोलें।", "सविस्तर माहितीसाठी Explore → First Aid Guide उघडा."));
        return sb.toString().trim();
    }

    private static String diseaseReply(Disease d, String norm, Set<String> tokens, String lang) {
        StringBuilder sb = new StringBuilder();
        sb.append(d.emoji).append(' ').append(d.name(lang));
        if (!"en".equals(lang)) sb.append(" (").append(d.en).append(')');
        sb.append('\n');

        boolean wantDiet = hasAny(norm, tokens, "diet", "food", "eat", "khana", "आहार", "खाना", "खाणे", "खाऊ", "भोजन");
        boolean wantMed = hasAny(norm, tokens, "medicine", "medicines", "tablet", "tablets", "drug", "treatment", "दवा", "दवाई", "औषध", "गोळी", "गोळ्या", "इलाज", "उपचार");
        boolean wantSym = hasAny(norm, tokens, "symptom", "symptoms", "sign", "signs", "लक्षण", "लक्षणे");
        boolean wantPrev = hasAny(norm, tokens, "prevent", "prevention", "avoid", "precaution", "बचाव", "रोकथाम", "प्रतिबंध", "काळजी", "सावधानी");

        if (wantDiet) {
            sb.append("\n🥗 ").append(pick(lang, "Good foods", "खाने योग्य", "खाण्यास योग्य")).append(":\n").append(bullets(d.goodFood, 6));
            sb.append("\n\n🚫 ").append(pick(lang, "Avoid", "परहेज़ करें", "टाळा")).append(":\n").append(bullets(d.badFood, 6));
        } else if (wantMed) {
            sb.append("\n💊 ").append(pick(lang, "Commonly used (adult)", "सामान्यतः उपयोग (वयस्क)", "सामान्यतः वापर (प्रौढ)")).append(":\n");
            for (Medicine m : d.medicines) {
                sb.append("• ").append(m.name).append(" - ").append(m.how).append(m.rx ? "  [Doctor Rx]" : "  [OTC]").append('\n');
            }
            sb.append('\n').append(pick(lang, "Never start prescription medicines without a doctor.",
                    "डॉक्टर की सलाह के बिना कोई प्रिस्क्रिप्शन दवा शुरू न करें।",
                    "डॉक्टरांच्या सल्ल्याशिवाय कोणतेही प्रिस्क्रिप्शन औषध सुरू करू नका."));
        } else if (wantSym) {
            List<String> names = new ArrayList<>();
            for (String sid : d.weights.keySet()) { Symptom s = SYMPTOMS.get(sid); if (s != null) names.add(s.name(lang)); }
            sb.append("\n").append(pick(lang, "Common symptoms", "सामान्य लक्षण", "सामान्य लक्षणे")).append(":\n").append(bullets(names, 10));
        } else if (wantPrev) {
            sb.append("\n").append(pick(lang, "Precautions", "सावधानियाँ", "काळजी")).append(":\n").append(bullets(d.precautions, 6));
        } else {
            sb.append(d.description).append("\n");
            List<String> names = new ArrayList<>();
            for (String sid : d.weights.keySet()) { Symptom s = SYMPTOMS.get(sid); if (s != null) names.add(s.name(lang)); }
            sb.append("\n").append(pick(lang, "Symptoms", "लक्षण", "लक्षणे")).append(": ").append(join(", ", names.subList(0, Math.min(6, names.size()))));
            sb.append("\n\n").append(pick(lang, "What to do", "क्या करें", "काय करावे")).append(":\n").append(bullets(d.precautions, 4));
            if (!d.whenDoctor.isEmpty()) sb.append("\n\n🩺 ").append(pick(lang, "See a doctor if", "डॉक्टर को दिखाएँ यदि", "डॉक्टरांना दाखवा जर")).append(":\n").append(bullets(d.whenDoctor, 3));
            String q = pick(lang, "", d.quickHi, d.quickMr);
            if (q.length() > 0) sb.append("\n\n").append(q);
        }
        sb.append(disclaimer(lang));
        return sb.toString();
    }

    private static String symptomReply(List<String> found, String lang) {
        Diagnosis dg = diagnose(found, 0, 0, 1, null, 0f);
        StringBuilder sb = new StringBuilder();
        List<String> names = new ArrayList<>();
        for (String id : found) names.add(SYMPTOMS.get(id).name(lang));
        sb.append("📝 ").append(pick(lang, "You mentioned", "आपने बताया", "तुम्ही सांगितले")).append(": ").append(join(", ", names)).append("\n");

        if (!dg.redFlags.isEmpty()) {
            sb.append("\n🚨 ").append(join("\n🚨 ", dg.redFlags)).append("\n");
            sb.append(pick(lang, "Call 108 or go to the nearest hospital now.\n", "तुरंत 108 पर कॉल करें या नज़दीकी अस्पताल जाएँ।\n", "ताबडतोब 108 वर कॉल करा किंवा जवळच्या रुग्णालयात जा.\n"));
        }
        if (dg.matches.isEmpty()) {
            sb.append("\n").append(pick(lang, "I could not match these to a specific condition. Rest, drink fluids and see a doctor if it continues.",
                    "ये लक्षण किसी विशेष बीमारी से मेल नहीं खाते। आराम करें, तरल पदार्थ लें और ठीक न हो तो डॉक्टर को दिखाएँ।",
                    "ही लक्षणे विशिष्ट आजाराशी जुळली नाहीत. विश्रांती घ्या, द्रव प्या आणि बरे वाटत नसेल तर डॉक्टरांना दाखवा."));
        } else {
            sb.append("\n").append(pick(lang, "Possible conditions (not a diagnosis)", "संभावित स्थितियाँ (निदान नहीं)", "संभाव्य स्थिती (निदान नाही)")).append(":\n");
            for (Match m : dg.matches) {
                Disease d = disease(m.id);
                sb.append(d.emoji).append(' ').append(d.name(lang)).append(" - ").append(m.pct).append("% ").append(pick(lang, "match", "मेल", "जुळणी")).append('\n');
            }
            if (dg.redFlags.isEmpty()) {
                Disease top = disease(dg.topId());
                sb.append("\n").append(pick(lang, "Suggested care", "सुझाव", "सल्ला")).append(":\n").append(bullets(top.precautions, 3));
                String q = pick(lang, "", top.quickHi, top.quickMr);
                if (q.length() > 0) sb.append("\n\n").append(q);
            }
        }
        sb.append("\n\n").append(pick(lang, "For a detailed check with age & severity use the Home → Symptom Check.",
                "उम्र और गंभीरता के साथ पूरी जांच के लिए Home → Symptom Check उपयोग करें।",
                "वय व तीव्रतेसह सविस्तर तपासणीसाठी Home → Symptom Check वापरा."));
        sb.append(disclaimer(lang));
        return sb.toString();
    }
}
