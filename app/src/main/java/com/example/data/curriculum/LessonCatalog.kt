package com.example.data.curriculum

import com.example.data.model.Lesson
import com.example.data.model.LessonPhrase
import com.example.data.model.LessonUnit
import com.example.data.model.NativeLanguage
import com.example.data.model.NativeLanguage.*
import com.example.data.model.ProficiencyLevel
import com.example.data.model.QuizQuestion

object LessonCatalog {
    val allLessons: List<Lesson> by lazy {
        foundationsLessons() + workAndSocialLessons()
    }

    fun findLesson(lessonId: String): Lesson? =
        allLessons.firstOrNull { it.lessonId == lessonId }

    fun wordOfTheDay(): LessonPhrase =
        allLessons.first().phrases[1]

    private fun foundationsLessons(): List<Lesson> = listOf(
        Lesson(
            lessonId = "greetings_intro",
            unit = LessonUnit.FOUNDATIONS,
            level = ProficiencyLevel.BEGINNER,
            durationMinutes = 5,
            xpReward = 50,
            premiumOnly = false,
            title = mapOf(
                EN to "Warm Greetings & Introductions",
                HI to "अभिवादन और परिचय",
                TE to "పలకరింపులు & పరిచయం",
                TA to "வாழ்த்துகளும் அறிமுகமும்",
                KN to "ಶುಭಾಶಯಗಳು ಮತ್ತು ಪರಿಚಯ",
                ML to "അഭിവാദ്യങ്ങളും പരിചയപ്പെടുത്തലും",
                BN to "অভিবাদন ও পরিচয়",
                MR to "अभिवादन आणि ओळख",
                GU to "અભિવાદન અને પરિચય",
                PA to "ਸਤ ਸ੍ਰੀ ਅਕਾਲ ਅਤੇ ਜਾਣ-ਪਛਾਣ"
            ),
            subtitle = mapOf(
                EN to "Start any conversation naturally and politely.",
                HI to "किसी भी बातचीत की स्वाभाविक और विनम्र शुरुआत करें।",
                TE to "ఏ సంభాషణనైనా సహజంగా మరియు మర్యాదగా ప్రారంభించండి.",
                TA to "எந்த உரையாடலையும் இயல்பாகவும் பணிவாகவும் தொடங்குங்கள்.",
                KN to "ಯಾವುದೇ ಸಂಭಾಷಣೆಯನ್ನು ಸಹಜವಾಗಿ ಮತ್ತು ವಿನಯದಿಂದ ಆರಂಭಿಸಿ.",
                ML to "ഏത് സംഭാഷണവും സ്വാഭാവികമായും മര്യാദയോടെയും തുടങ്ങൂ.",
                BN to "যেকোনো কথোপকথন স্বাভাবিক ও ভদ্রভাবে শুরু করুন।",
                MR to "कोणत्याही संभाषणाची नैसर्गिक आणि नम्र सुरुवात करा.",
                GU to "કોઈપણ વાતચીતની સહજ અને નમ્ર શરૂઆત કરો.",
                PA to "ਕਿਸੇ ਵੀ ਗੱਲਬਾਤ ਦੀ ਸਹਿਜ ਅਤੇ ਨਿਮਰ ਸ਼ੁਰੂਆਤ ਕਰੋ।"
            ),
            phrases = listOf(
                LessonPhrase(
                    phraseId = "greet_01",
                    englishText = "Nice to meet you!",
                    phonetic = "naiss too meet yoo",
                    exampleSentence = "Hello, I am Priya. Nice to meet you!",
                    grammarTip = "Use this the first time you meet someone new. Reply with 'Nice to meet you too!'",
                    translations = mapOf(
                        EN to "A polite phrase said when meeting someone for the first time.",
                        HI to "आपसे मिलकर खुशी हुई!",
                        TE to "మిమ్మల్ని కలవడం చాలా ఆనందంగా ఉంది!",
                        TA to "உங்களைச் சந்தித்ததில் மகிழ்ச்சி!",
                        KN to "ನಿಮ್ಮನ್ನು ಭೇಟಿಯಾಗಿ ಸಂತೋಷವಾಯಿತು!",
                        ML to "നിങ്ങളെ പരിചയപ്പെട്ടതിൽ സന്തോഷം!",
                        BN to "আপনার সাথে দেখা হয়ে ভালো লাগল!",
                        MR to "तुम्हाला भेटून आनंद झाला!",
                        GU to "તમને મળીને આનંદ થયો!",
                        PA to "ਤੁਹਾਨੂੰ ਮਿਲ ਕੇ ਖੁਸ਼ੀ ਹੋਈ!"
                    )
                ),
                LessonPhrase(
                    phraseId = "greet_02",
                    englishText = "How have you been?",
                    phonetic = "how hav yoo been",
                    exampleSentence = "Hi Arjun! Long time no see — how have you been?",
                    grammarTip = "Warmer than 'How are you?' when speaking to someone you already know.",
                    translations = mapOf(
                        EN to "Asking how someone has been doing lately.",
                        HI to "आप कैसे रहे हैं?",
                        TE to "మీరు ఇటీవల ఎలా ఉన్నారు?",
                        TA to "நீங்கள் சமீபமாக எப்படி இருக்கிறீர்கள்?",
                        KN to "ನೀವು ಹೇಗಿದ್ದೀರಿ?",
                        ML to "നിങ്ങൾക്ക് സുഖമല്ലേ?",
                        BN to "আপনি কেমন আছেন ইদানীং?",
                        MR to "तुम्ही कसे आहात?",
                        GU to "તમે કેમ છો?",
                        PA to "ਤੁਸੀਂ ਕਿਵੇਂ ਹੋ?"
                    )
                ),
                LessonPhrase(
                    phraseId = "greet_03",
                    englishText = "I am from Bengaluru, India.",
                    phonetic = "ai am from ben-ga-loo-roo",
                    exampleSentence = "I am from Bengaluru, and I work in design.",
                    grammarTip = "Always use 'from' before your city or country name.",
                    translations = mapOf(
                        EN to "Stating your home city or country.",
                        HI to "मैं बेंगलुरु, भारत से हूँ।",
                        TE to "నేను బెంగళూరు, భారతదేశం నుండి వచ్చాను.",
                        TA to "நான் பெங்களூரு, இந்தியாவிலிருந்து வருகிறேன்.",
                        KN to "ನಾನು ಭಾರತದ ಬೆಂಗಳೂರಿನವನು.",
                        ML to "ഞാൻ ഇന്ത്യയിലെ ബെംഗളൂരുവിൽ നിന്നാണ്.",
                        BN to "আমি ভারতের বেঙ্গালুরু থেকে এসেছি।",
                        MR to "मी बंगळुरू, भारतातील आहे.",
                        GU to "હું બેંગલુરુ, ભારતનો છું.",
                        PA to "ਮੈਂ ਬੈਂਗਲੁਰੂ, ਭਾਰਤ ਤੋਂ ਹਾਂ।"
                    )
                ),
                LessonPhrase(
                    phraseId = "greet_04",
                    englishText = "Have a wonderful day ahead!",
                    phonetic = "hav a wun-der-ful day a-hed",
                    exampleSentence = "Thanks for your time. Have a wonderful day ahead!",
                    grammarTip = "A friendly closing expression for morning or afternoon conversations.",
                    translations = mapOf(
                        EN to "Wishing someone a great rest of their day.",
                        HI to "आपका आगे का दिन शुभ हो!",
                        TE to "మీకు ముందున్న రోజు అద్భుతంగా గడవాలి!",
                        TA to "உங்களுக்கு இன்றைய நாள் சிறப்பாக அமையட்டும்!",
                        KN to "ನಿಮ್ಮ ಮುಂದಿನ ದಿನ ಶುಭವಾಗಿರಲಿ!",
                        ML to "നിങ്ങൾക്ക് നല്ലൊരു ദിവസം ആശംസിക്കുന്നു!",
                        BN to "আপনার বাকি দিনটি খুব সুন্দর কাটুক!",
                        MR to "तुमचा पुढील दिवस आनंदात जावो!",
                        GU to "તમારો આજનો દિવસ સરસ રહે!",
                        PA to "ਤੁਹਾਡਾ ਅੱਜ ਦਾ ਦਿਨ ਵਧੀਆ ਰਹੇ!"
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    questionId = "gq_1",
                    promptEnglish = "Which phrase is best when meeting someone for the first time?",
                    promptNative = mapOf(
                        HI to "किसी से पहली बार मिलते समय कौन सा वाक्य सबसे सही है?",
                        TE to "ఎవరినైనా మొదటిసారి కలిసినప్పుడు ఏ వాక్యం సరైనది?",
                        TA to "ஒருவரை முதன்முதலில் சந்திக்கும்போது எந்த வாக்கியம் சிறந்தது?"
                    ),
                    options = listOf("Nice to meet you!", "Long time no see!", "See you yesterday!"),
                    correctIndex = 0,
                    explanation = "'Nice to meet you!' is the standard polite greeting for first introductions."
                ),
                QuizQuestion(
                    questionId = "gq_2",
                    promptEnglish = "Complete: 'I am ___ Hyderabad.'",
                    promptNative = mapOf(
                        HI to "खाली जगह भरें: 'I am ___ Hyderabad.'",
                        TE to "ఖాళీని పూరించండి: 'I am ___ Hyderabad.'",
                        TA to "நிரப்புக: 'I am ___ Hyderabad.'"
                    ),
                    options = listOf("at", "from", "to"),
                    correctIndex = 1,
                    explanation = "Use 'from' to tell someone where you come from."
                ),
                QuizQuestion(
                    questionId = "gq_3",
                    promptEnglish = "How can you warmly end a morning conversation?",
                    promptNative = mapOf(
                        HI to "सुबह की बातचीत को विनम्रता से कैसे समाप्त करें?",
                        TE to "ఉదయం సంభాషణను మర్యాదగా ఎలా ముగించవచ్చు?",
                        TA to "காலை உரையாடலை பணிவாக எவ்வாறு முடிக்கலாம்?"
                    ),
                    options = listOf("Go away now.", "Have a wonderful day ahead!", "Why did you call?"),
                    correctIndex = 1,
                    explanation = "'Have a wonderful day ahead!' leaves a warm, positive impression."
                )
            )
        ),
        Lesson(
            lessonId = "polite_requests",
            unit = LessonUnit.FOUNDATIONS,
            level = ProficiencyLevel.BEGINNER,
            durationMinutes = 5,
            xpReward = 50,
            premiumOnly = false,
            title = mapOf(
                EN to "Polite Requests & Daily Manners",
                HI to "विनम्र अनुरोध और शिष्टाचार",
                TE to "మర్యాదపూర్వక అభ్యర్థనలు",
                TA to "பணிவான வேண்டுகோள்கள்",
                KN to "ವಿನಯಪೂರ್ವಕ ವಿನಂತಿಗಳು",
                ML to "മര്യാദയോടെയുള്ള അഭ്യർത്ഥനകൾ",
                BN to "ভদ্র অনুরোধ ও শিষ্টাচার",
                MR to "नम्र विनंती आणि शिष्टाचार",
                GU to "નમ્ર વિનંતી અને શિષ્ટાચાર",
                PA to "ਨਿਮਰ ਬੇਨਤੀਆਂ ਅਤੇ ਸ਼ਿਸ਼ਟਾਚਾਰ"
            ),
            subtitle = mapOf(
                EN to "Ask for help, water, directions, and favors politely.",
                HI to "मदद, पानी, रास्ता या सुविधा विनम्रता से माँगें।",
                TE to "సహాయం, నీరు, దారి మర్యాదగా అడగండి.",
                TA to "உதவி, தண்ணீர், வழி ஆகியவற்றை பணிவாகக் கேளுங்கள்.",
                KN to "ಸಹಾಯ, ನೀರು, ದಾರಿ ವಿನಯದಿಂದ ಕೇಳಿ.",
                ML to "സഹായവും വെള്ളവും വഴിയും മര്യാദയോടെ ചോദിക്കൂ.",
                BN to "সাহায্য, জল বা দিকনির্দেশ ভদ্রভাবে চান।",
                MR to "मदत, पाणी किंवा पत्ता नम्रपणे मागा.",
                GU to "મદદ, પાણી કે રસ્તો નમ્રતાથી પૂછો.",
                PA to "ਮਦਦ, ਪਾਣੀ ਜਾਂ ਰਸਤਾ ਨਿਮਰਤਾ ਨਾਲ ਪੁੱਛੋ।"
            ),
            phrases = listOf(
                LessonPhrase(
                    phraseId = "pol_01",
                    englishText = "Could you please help me?",
                    phonetic = "kud yoo pleez help mee",
                    exampleSentence = "Excuse me, could you please help me find this platform?",
                    grammarTip = "'Could you please...' sounds much softer than 'Help me!'",
                    translations = mapOf(
                        EN to "A very polite way to ask someone for assistance.",
                        HI to "क्या आप कृपया मेरी मदद कर सकते हैं?",
                        TE to "దయచేసి నాకు సహాయం చేయగలరా?",
                        TA to "தயவுசெய்து எனக்கு உதவ முடியுமா?",
                        KN to "ದಯವಿಟ್ಟು ನನಗೆ ಸಹಾಯ ಮಾಡುತ್ತೀರಾ?",
                        ML to "ദയവായി എന്നെ സഹായിക്കാമോ?",
                        BN to "আপনি কি দয়া করে আমাকে সাহায্য করতে পারবেন?",
                        MR to "तुम्ही कृपया मला मदत करू शकाल का?",
                        GU to "શું તમે કૃપા કરીને મારી મદદ કરી શકશો?",
                        PA to "ਕੀ ਤੁਸੀਂ ਕਿਰਪਾ ਕਰਕੇ ਮੇਰੀ ਮਦਦ ਕਰ ਸਕਦੇ ਹੋ?"
                    )
                ),
                LessonPhrase(
                    phraseId = "pol_02",
                    englishText = "Could I have a glass of water, please?",
                    phonetic = "kud ai hav a glaas of waw-ter",
                    exampleSentence = "Could I have a glass of water, please? Thank you!",
                    grammarTip = "Use 'Could I have...' at restaurants, homes, and offices.",
                    translations = mapOf(
                        EN to "Politely asking for drinking water.",
                        HI to "क्या मुझे एक गिलास पानी मिल सकता है?",
                        TE to "నాకు ఒక గ్లాసు నీళ్లు ఇస్తారా, దయచేసి?",
                        TA to "எனக்கு ஒரு கிளாஸ் தண்ணீர் கிடைக்குமா?",
                        KN to "ನನಗೆ ಒಂದು ಲೋಟ ನೀರು ಸಿಗಬಹುದೇ?",
                        ML to "എനിക്ക് ഒരു ഗ്ലാസ് വെള്ളം തരാമോ?",
                        BN to "আমি কি এক গ্লাস জল পেতে পারি?",
                        MR to "मला एक ग्लास पाणी मिळेल का?",
                        GU to "મને એક ગ્લાસ પાણી મળશે?",
                        PA to "ਕੀ ਮੈਨੂੰ ਇੱਕ ਗਲਾਸ ਪਾਣੀ ਮਿਲ ਸਕਦਾ ਹੈ?"
                    )
                ),
                LessonPhrase(
                    phraseId = "pol_03",
                    englishText = "Would you mind repeating that slowly?",
                    phonetic = "wud yoo maind ri-pee-ting that",
                    exampleSentence = "Sorry, I missed that. Would you mind repeating that slowly?",
                    grammarTip = "Use this confidently whenever someone speaks English too quickly.",
                    translations = mapOf(
                        EN to "Asking someone to repeat something more slowly.",
                        HI to "क्या आप इसे धीरे से दोहरा सकते हैं?",
                        TE to "దాన్ని కొంచెం నెమ్మదిగా మళ్లీ చెప్తారా?",
                        TA to "அதை மெதுவாக மீண்டும் சொல்ல முடியுமா?",
                        KN to "ಅದನ್ನು ನಿಧಾನವಾಗಿ ಮತ್ತೆ ಹೇಳುತ್ತೀರಾ?",
                        ML to "അത് സാവധാനം ഒന്നുകൂടി പറയാമോ?",
                        BN to "আপনি কি ওটা আরেকবার ধীরে বলবেন?",
                        MR to "तुम्ही ते हळू पुन्हा सांगाल का?",
                        GU to "શું તમે તે ધીમેથી ફરી કહેશો?",
                        PA to "ਕੀ ਤੁਸੀਂ ਇਹ ਹੌਲੀ-ਹੌਲੀ ਦੁਬਾਰਾ ਦੱਸੋਗੇ?"
                    )
                ),
                LessonPhrase(
                    phraseId = "pol_04",
                    englishText = "Thank you so much for your patience.",
                    phonetic = "thank yoo so much for yor pay-shuns",
                    exampleSentence = "I appreciate your help — thank you so much for your patience.",
                    grammarTip = "Use 'for your patience' when someone waited or explained carefully.",
                    translations = mapOf(
                        EN to "Expressing gratitude when someone waits or helps calmly.",
                        HI to "आपके धैर्य के लिए बहुत-बहुत धन्यवाद।",
                        TE to "మీ సహనానికి చాలా ధన్యవాదాలు.",
                        TA to "உங்கள் பொறுமைக்கு மிக்க நன்றி.",
                        KN to "ನಿಮ್ಮ ತಾಳ್ಮೆಗೆ ತುಂಬಾ ಧನ್ಯವಾದಗಳು.",
                        ML to "നിങ്ങളുടെ ക്ഷമയ്ക്ക് വളരെ നന്ദി.",
                        BN to "আপনার ধৈর্যের জন্য অসংখ্য ধন্যবাদ।",
                        MR to "तुमच्या संयमाबद्दल खूप खूप धन्यवाद.",
                        GU to "તમારી ધીરજ બદલ ખૂબ ખૂબ આભાર.",
                        PA to "ਤੁਹਾਡੇ ਸਬਰ ਲਈ ਬਹੁਤ ਧੰਨਵਾਦ।"
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    questionId = "pq_1",
                    promptEnglish = "Which request sounds the most polite?",
                    promptNative = mapOf(HI to "कौन सा अनुरोध सबसे विनम्र है?"),
                    options = listOf("Give me water!", "Could I have a glass of water, please?", "Water now."),
                    correctIndex = 1,
                    explanation = "'Could I have... please?' is polite and natural anywhere."
                ),
                QuizQuestion(
                    questionId = "pq_2",
                    promptEnglish = "Someone spoke too fast. What do you say?",
                    promptNative = mapOf(HI to "किसी ने बहुत तेज़ बोला। आप क्या कहेंगे?"),
                    options = listOf("Stop talking!", "Would you mind repeating that slowly?", "No English."),
                    correctIndex = 1,
                    explanation = "Asking politely to repeat slowly shows confidence, not weakness."
                ),
                QuizQuestion(
                    questionId = "pq_3",
                    promptEnglish = "Pick the best ending: 'Thank you so much for your ___.'",
                    promptNative = mapOf(HI to "सही शब्द चुनें: 'Thank you so much for your ___.'"),
                    options = listOf("patience", "angry", "fast"),
                    correctIndex = 0,
                    explanation = "'Patience' means calmly waiting or helping without rushing."
                )
            )
        ),
        Lesson(
            lessonId = "shopping_markets",
            unit = LessonUnit.FOUNDATIONS,
            level = ProficiencyLevel.BEGINNER,
            durationMinutes = 5,
            xpReward = 55,
            premiumOnly = false,
            title = mapOf(
                EN to "Shopping, Prices & Payments",
                HI to "खरीदारी, दाम और भुगतान",
                TE to "షాపింగ్, ధరలు & చెల్లింపులు",
                TA to "கடைப்பிடித்தல் மற்றும் விலை",
                KN to "ಖರೀದಿ, ಬೆಲೆ ಮತ್ತು ಪಾವತಿ",
                ML to "ഷോപ്പിംഗും വിലയും പേയ്‌മെന്റും",
                BN to "কেনাকাটা, দাম ও পেমেন্ট",
                MR to "खरेदी, किमती आणि पेमेंट",
                GU to "ખરીદી, ભાવ અને ચુકવણી",
                PA to "ਖ਼ਰੀਦਦਾਰੀ, ਕੀਮਤ ਅਤੇ ਭੁਗਤਾਨ"
            ),
            subtitle = mapOf(
                EN to "Ask prices, check sizes, and pay with UPI or card.",
                HI to "दाम पूछें, साइज़ देखें और UPI या कार्ड से भुगतान करें।",
                TE to "ధర అడగండి, సైజు చూడండి, UPI లేదా కార్డ్ తో చెల్లించండి.",
                TA to "விலை கேட்டு UPI அல்லது கார்டில் பணம் செலுத்துங்கள்.",
                KN to "ಬೆಲೆ ಕೇಳಿ, ಗಾತ್ರ ನೋಡಿ, UPI ಅಥವಾ ಕಾರ್ಡ್ ಮೂಲಕ ಪಾವತಿಸಿ.",
                ML to "വില ചോദിക്കാനും UPI വഴി പണം നൽകാനും പഠിക്കൂ.",
                BN to "দাম জিজ্ঞাসা করুন ও UPI বা কার্ডে পেমেন্ট করুন।",
                MR to "किंमत विचारा आणि UPI किंवा कार्डने पैसे भरा.",
                GU to "ભાવ પૂછો અને UPI કે કાર્ડથી ચુકવણી કરો.",
                PA to "ਕੀਮਤ ਪੁੱਛੋ ਅਤੇ UPI ਜਾਂ ਕਾਰਡ ਨਾਲ ਭੁਗਤਾਨ ਕਰੋ।"
            ),
            phrases = listOf(
                LessonPhrase(
                    phraseId = "shop_01",
                    englishText = "How much does this cost?",
                    phonetic = "how much duz this kost",
                    exampleSentence = "Excuse me, how much does this cotton kurta cost?",
                    grammarTip = "Use 'does this' for one item and 'do these' for multiple items.",
                    translations = mapOf(
                        EN to "Asking the price of a single item.",
                        HI to "इसकी कीमत कितनी है?",
                        TE to "దీని ధర ఎంత?",
                        TA to "இதன் விலை என்ன?",
                        KN to "ಇದರ ಬೆಲೆ ಎಷ್ಟು?",
                        ML to "ഇതിന്റെ വില എത്രയാണ്?",
                        BN to "এটার দাম কত?",
                        MR to "याची किंमत किती आहे?",
                        GU to "આની કિંમત કેટલી છે?",
                        PA to "ਇਸਦੀ ਕੀਮਤ ਕਿੰਨੀ ਹੈ?"
                    )
                ),
                LessonPhrase(
                    phraseId = "shop_02",
                    englishText = "Do you have this in a medium size?",
                    phonetic = "doo yoo hav this in a mee-dee-um saiz",
                    exampleSentence = "I like this color. Do you have this in a medium size?",
                    grammarTip = "Swap 'medium' with 'small', 'large', or 'extra large'.",
                    translations = mapOf(
                        EN to "Checking if another clothing size is available.",
                        HI to "क्या आपके पास यह मीडियम साइज़ में है?",
                        TE to "ఇది మీడియం సైజులో ఉందా?",
                        TA to "இது மீடியம் அளவில் உள்ளதா?",
                        KN to "ಇದು ಮೀಡಿಯಂ ಅಳತೆಯಲ್ಲಿ ಇದೆಯೇ?",
                        ML to "ഇത് മീഡിയം സൈസിൽ ഉണ്ടോ?",
                        BN to "এটা কি মিডিয়াম সাইজে আছে?",
                        MR to "हे मध्यम आकाराचे मिळेल का?",
                        GU to "શું આ મીડિયમ સાઇઝમાં છે?",
                        PA to "ਕੀ ਇਹ ਮੀਡੀਅਮ ਸਾਈਜ਼ ਵਿੱਚ ਹੈ?"
                    )
                ),
                LessonPhrase(
                    phraseId = "shop_03",
                    englishText = "Can I pay using UPI?",
                    phonetic = "kan ai pay yoo-zing yoo-pee-ai",
                    exampleSentence = "Is the scanner active? Can I pay using UPI?",
                    grammarTip = "Clear, everyday phrase for cafés, autos, and retail shops.",
                    translations = mapOf(
                        EN to "Asking to pay digitally with UPI.",
                        HI to "क्या मैं UPI से भुगतान कर सकता हूँ?",
                        TE to "నేను UPI ద్వారా చెల్లించవచ్చా?",
                        TA to "நான் UPI மூலம் பணம் செலுத்தலாமா?",
                        KN to "ನಾನು UPI ಮೂಲಕ ಪಾವತಿಸಬಹುದೇ?",
                        ML to "എനിക്ക് UPI വഴി പണമടക്കാമോ?",
                        BN to "আমি কি UPI দিয়ে পেমেন্ট করতে পারি?",
                        MR to "मी UPI ने पैसे देऊ शकतो का?",
                        GU to "શું હું UPI થી ચુકવણી કરી શકું?",
                        PA to "ਕੀ ਮੈਂ UPI ਰਾਹੀਂ ਭੁਗਤਾਨ ਕਰ ਸਕਦਾ ਹਾਂ?"
                    )
                ),
                LessonPhrase(
                    phraseId = "shop_04",
                    englishText = "Could I get a receipt, please?",
                    phonetic = "kud ai get a ri-seet pleez",
                    exampleSentence = "Thank you — could I get a receipt, please?",
                    grammarTip = "Note the silent 'p' in receipt: say 'ri-SEET'.",
                    translations = mapOf(
                        EN to "Requesting a printed or digital bill.",
                        HI to "क्या मुझे रसीद मिल सकती है?",
                        TE to "నాకు బిల్లు రసీదు ఇస్తారా?",
                        TA to "எனக்கு ரசீது கிடைக்குமா?",
                        KN to "ನನಗೆ ಬಿಲ್ ರಸೀದಿ ಕೊಡುತ್ತೀರಾ?",
                        ML to "എനിക്ക് രസീത് തരാമോ?",
                        BN to "আমি কি রসিদ পেতে পারি?",
                        MR to "मला पावती मिळेल का?",
                        GU to "મને બિલની રસીદ મળશે?",
                        PA to "ਕੀ ਮੈਨੂੰ ਰਸੀਦ ਮਿਲ ਸਕਦੀ ਹੈ?"
                    )
                )
            ),
            quiz = listOf(
                QuizQuestion(
                    questionId = "sq_1",
                    promptEnglish = "How is the word 'receipt' pronounced?",
                    promptNative = mapOf(HI to "'receipt' शब्द कैसे बोला जाता है?"),
                    options = listOf("ri-SEET (silent p)", "re-see-pt", "rek-eet"),
                    correctIndex = 0,
                    explanation = "The letter 'p' in 'receipt' is always silent."
                ),
                QuizQuestion(
                    questionId = "sq_2",
                    promptEnglish = "Choose the right phrase for one item's price:",
                    promptNative = mapOf(HI to "एक चीज़ का दाम पूछने के लिए सही वाक्य चुनें:"),
                    options = listOf("How much does this cost?", "How many cost this?", "What price you?"),
                    correctIndex = 0,
                    explanation = "Use 'How much does this cost?' for a single item."
                ),
                QuizQuestion(
                    questionId = "sq_3",
                    promptEnglish = "Which phrase checks for a larger size?",
                    promptNative = mapOf(HI to "बड़ा साइज़ पूछने के लिए कौन सा वाक्य है?"),
                    options = listOf("Do you have this in a large size?", "Give big one.", "Is cloth tall?"),
                    correctIndex = 0,
                    explanation = "'Do you have this in a [size] size?' works in every store."
                )
            )
        )
    )
}
