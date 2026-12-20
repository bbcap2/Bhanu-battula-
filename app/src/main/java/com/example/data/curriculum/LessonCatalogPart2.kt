package com.example.data.curriculum

import com.example.data.model.Lesson
import com.example.data.model.LessonPhrase
import com.example.data.model.LessonUnit
import com.example.data.model.NativeLanguage.*
import com.example.data.model.ProficiencyLevel
import com.example.data.model.QuizQuestion

internal fun workAndSocialLessons(): List<Lesson> = listOf(
    Lesson(
        lessonId = "office_standup",
        unit = LessonUnit.WORK_AND_TRAVEL,
        level = ProficiencyLevel.ELEMENTARY,
        durationMinutes = 5,
        xpReward = 60,
        premiumOnly = false,
        title = mapOf(
            EN to "Office Updates & Emails",
            HI to "ऑफ़िस अपडेट और ईमेल",
            TE to "ఆఫీస్ అప్‌డేట్స్ & ఇమెయిల్స్",
            TA to "அலுவலகப் புதுப்பிப்புகள்",
            KN to "ಕಚೇರಿ ಅಪ್‌ಡೇಟ್ ಮತ್ತು ಇಮೇಲ್",
            ML to "ഓഫീസ് അപ്‌ഡേറ്റുകളും ഇമെയിലുകളും",
            BN to "অফিস আপডেট ও ইমেইল",
            MR to "ऑफिस अपडेट्स आणि ईमेल",
            GU to "ઓફિસ અપડેટ્સ અને ઇમેઇલ્સ",
            PA to "ਦਫ਼ਤਰ ਅੱਪਡੇਟ ਅਤੇ ਈਮੇਲਾਂ"
        ),
        subtitle = mapOf(
            EN to "Share clear progress updates in meetings and messages.",
            HI to "मीटिंग और ईमेल में स्पष्ट रूप से काम का अपडेट दें।",
            TE to "మీటింగ్స్‌లో స్పష్టంగా పని అప్‌డేట్స్ చెప్పండి.",
            TA to "கூட்டங்களில் தெளிவாகப் பணியின் நிலையைக் கூறுங்கள்.",
            KN to "ಸಭೆಗಳಲ್ಲಿ ಸ್ಪಷ್ಟವಾಗಿ ಕೆಲಸದ ಮಾಹಿತಿ ನೀಡಿ.",
            ML to "മീറ്റിംഗുകളിൽ വ്യക്തമായി അപ്‌ഡേറ്റുകൾ നൽകൂ.",
            BN to "মিটিং ও মেসেজে স্পষ্টভাবে কাজের আপডেট দিন।",
            MR to "मीटिंगमध्ये स्पष्टपणे कामाचा आढावा द्या.",
            GU to "મીટિંગમાં સ્પષ્ટ રીતે કામનું અપડેટ આપો.",
            PA to "ਮੀਟਿੰਗਾਂ ਵਿੱਚ ਸਪੱਸ਼ਟ ਤਰੀਕੇ ਨਾਲ ਅੱਪਡੇਟ ਦਿਓ।"
        ),
        phrases = listOf(
            LessonPhrase(
                phraseId = "off_01",
                englishText = "I will share the update by 5 PM today.",
                phonetic = "ai wil shair thee up-dayt bai faiv pee-em",
                exampleSentence = "Thanks for checking in. I will share the update by 5 PM today.",
                grammarTip = "Use 'by' before a deadline time ('by 5 PM', 'by Monday').",
                translations = mapOf(
                    EN to "Committing to a clear deadline.",
                    HI to "मैं आज शाम 5 बजे तक अपडेट साझा करूँगा।",
                    TE to "నేను ఈరోజు సాయంత్రం 5 గంటలలోపు అప్‌డేట్ పంపిస్తాను.",
                    TA to "இன்று மாலை 5 மணிக்குள் புதுப்பிப்பைப் பகிர்கிறேன்.",
                    KN to "ನಾನು ಇಂದು ಸಂಜೆ 5 ಗಂಟೆಯೊಳಗೆ ಮಾಹಿತಿ ಹಂಚಿಕೊಳ್ಳುತ್ತೇನೆ.",
                    ML to "ഇന്ന് വൈകുന്നേരം 5 മണിക്കകം ഞാൻ അപ്‌ഡേറ്റ് പങ്കിടാം.",
                    BN to "আমি আজ বিকেল ৫টার মধ্যে আপডেটটি দেব।",
                    MR to "मी आज संध्याकाळी 5 वाजेपर्यंत अपडेट देईन.",
                    GU to "હું આજે સાંજે 5 વાગ્યા સુધીમાં અપડેટ મોકલીશ.",
                    PA to "ਮੈਂ ਅੱਜ ਸ਼ਾਮ 5 ਵਜੇ ਤੱਕ ਅੱਪਡੇਟ ਸਾਂਝਾ ਕਰਾਂਗਾ।"
                )
            ),
            LessonPhrase(
                phraseId = "off_02",
                englishText = "Could we move this meeting to tomorrow?",
                phonetic = "kud wee moov this mee-ting too too-mo-ro",
                exampleSentence = "I am in a client call — could we move this meeting to tomorrow?",
                grammarTip = "Professional way to reschedule without sounding abrupt.",
                translations = mapOf(
                    EN to "Politely asking to reschedule a meeting.",
                    HI to "क्या हम यह मीटिंग कल पर रख सकते हैं?",
                    TE to "ఈ మీటింగ్‌ను రేపటికి మార్చుకోవచ్చా?",
                    TA to "இந்தக் கூட்டத்தை நாளைக்கு மாற்றலாமா?",
                    KN to "ಈ ಸಭೆಯನ್ನು ನಾಳೆಗೆ ಮುಂದೂಡಬಹುದೇ?",
                    ML to "ഈ മീറ്റിംഗ് നാളത്തേക്ക് മാറ്റാമോ?",
                    BN to "আমরা কি এই মিটিংটা কাল করতে পারি?",
                    MR to "आपण ही मीटिंग उद्या घेऊ शकतो का?",
                    GU to "શું આપણે આ મીટિંગ કાલે રાખી શકીએ?",
                    PA to "ਕੀ ਅਸੀਂ ਇਹ ਮੀਟਿੰਗ ਕੱਲ੍ਹ ਰੱਖ ਸਕਦੇ ਹਾਂ?"
                )
            ),
            LessonPhrase(
                phraseId = "off_03",
                englishText = "I am currently working on the report.",
                phonetic = "ai am ker-ent-lee wer-king on the ri-port",
                exampleSentence = "Good morning — I am currently working on the monthly report.",
                grammarTip = "'Currently' adds a crisp, professional tone to status updates.",
                translations = mapOf(
                    EN to "Sharing what task you are actively handling.",
                    HI to "मैं अभी रिपोर्ट पर काम कर रहा हूँ।",
                    TE to "నేను ప్రస్తుతం రిపోర్ట్‌పై పని చేస్తున్నాను.",
                    TA to "நான் தற்போது அறிக்கையில் பணியாற்றுகிறேன்.",
                    KN to "ನಾನು ಪ್ರಸ್ತುತ ವರದಿಯ ಮೇಲೆ ಕೆಲಸ ಮಾಡುತ್ತಿದ್ದೇನೆ.",
                    ML to "ഞാൻ ഇപ്പോൾ റിപ്പോർട്ടിൽ പ്രവർത്തിച്ചുകൊണ്ടിരിക്കുകയാണ്.",
                    BN to "আমি বর্তমানে রিপোর্টটি নিয়ে কাজ করছি।",
                    MR to "मी सध्या अहवालावर काम करत आहे.",
                    GU to "હું હાલમાં રિપોર્ટ પર કામ કરી રહ્યો છું.",
                    PA to "ਮੈਂ ਇਸ ਵੇਲੇ ਰਿਪੋਰਟ 'ਤੇ ਕੰਮ ਕਰ ਰਿਹਾ ਹਾਂ।"
                )
            ),
            LessonPhrase(
                phraseId = "off_04",
                englishText = "Please find the attached file.",
                phonetic = "pleez faind thee a-tacht fail",
                exampleSentence = "Hi team, please find the attached file for tomorrow's review.",
                grammarTip = "Classic clear opening for emails with documents or PDFs.",
                translations = mapOf(
                    EN to "Standard email line referencing an attachment.",
                    HI to "कृपया संलग्न फ़ाइल देखें।",
                    TE to "దయచేసి జతచేసిన ఫైల్‌ను చూడండి.",
                    TA to "தயவுசெய்து இணைக்கப்பட்ட கோப்பைப் பார்க்கவும்.",
                    KN to "ದಯವಿಟ್ಟು ಲಗತ್ತಿಸಲಾದ ಫೈಲ್ ನೋಡಿ.",
                    ML to "ദയവായി ഒപ്പമുള്ള ഫയൽ പരിശോധിക്കൂ.",
                    BN to "দয়া করে সংযুক্ত ফাইলটি দেখুন।",
                    MR to "कृपया जोडलेली फाईल पहा.",
                    GU to "કૃપા કરીને જોડેલી ફાઇલ જુઓ.",
                    PA to "ਕਿਰਪਾ ਕਰਕੇ ਨਾਲ ਲੱਗੀ ਫ਼ਾਈਲ ਵੇਖੋ।"
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                questionId = "oq_1",
                promptEnglish = "Fill in the blank: 'I will send it ___ 5 PM.'",
                promptNative = mapOf(HI to "सही शब्द भरें: 'I will send it ___ 5 PM.'"),
                options = listOf("by", "on", "with"),
                correctIndex = 0,
                explanation = "Use 'by' to specify a deadline time."
            ),
            QuizQuestion(
                questionId = "oq_2",
                promptEnglish = "Which phrase politely reschedules a meeting?",
                promptNative = mapOf(HI to "मीटिंग कल रखने के लिए विनम्र वाक्य चुनें:"),
                options = listOf("No meeting today.", "Could we move this meeting to tomorrow?", "Cancel all."),
                correctIndex = 1,
                explanation = "'Could we move...' invites agreement politely."
            ),
            QuizQuestion(
                questionId = "oq_3",
                promptEnglish = "Best line when sending a PDF in an email?",
                promptNative = mapOf(HI to "ईमेल में PDF भेजते समय सही वाक्य क्या है?"),
                options = listOf("Look down.", "Please find the attached file.", "File here."),
                correctIndex = 1,
                explanation = "'Please find the attached file.' is clean and standard in business English."
            )
        )
    ),
    Lesson(
        lessonId = "job_interviews",
        unit = LessonUnit.WORK_AND_TRAVEL,
        level = ProficiencyLevel.INTERMEDIATE,
        durationMinutes = 5,
        xpReward = 75,
        premiumOnly = true,
        title = mapOf(
            EN to "Job Interview Confidence",
            HI to "जॉब इंटरव्यू आत्मविश्वास",
            TE to "ఉద్యోగ ఇంటర్వ్యూ ఆత్మవిశ్వాసం",
            TA to "நேர்காணல் தன்னம்பிக்கை",
            KN to "ಉದ್ಯೋಗ ಸಂದರ್ಶನ ಆತ್ಮವಿಶ್ವಾಸ",
            ML to "ഇന്റർവ്യൂ ആത്മവിശ്വാസം",
            BN to "চাকরির ইন্টারভিউ আত্মবিশ্বাস",
            MR to "मुलाखतीचा आत्मविश्वास",
            GU to "ઇન્ટરવ્યૂ આત્મવિશ્વાસ",
            PA to "ਇੰਟਰਵਿਊ ਆਤਮਵਿਸ਼ਵਾਸ"
        ),
        subtitle = mapOf(
            EN to "Answer common HR questions clearly and naturally.",
            HI to "HR के सामान्य सवालों का आत्मविश्वास से जवाब दें।",
            TE to "HR ప్రశ్నలకు స్పష్టంగా మరియు ధైర్యంగా సమాధానం ఇవ్వండి.",
            TA to "HR கேள்விகளுக்குத் தெளிவாகப் பதிலளியுங்கள்.",
            KN to "HR ಪ್ರಶ್ನೆಗಳಿಗೆ ಸ್ಪಷ್ಟವಾಗಿ ಉತ್ತರಿಸಿ.",
            ML to "HR ചോദ്യങ്ങൾക്ക് ആത്മവിശ്വാസത്തോടെ മറുപടി നൽകൂ.",
            BN to "HR-এর সাধারণ প্রশ্নের স্পষ্ট উত্তর দিন।",
            MR to "HR प्रश्नांची स्पष्ट उत्तरे द्या.",
            GU to "HR ના પ્રશ્નોના સ્પષ્ટ જવાબ આપો.",
            PA to "HR ਦੇ ਸਵਾਲਾਂ ਦੇ ਸਪੱਸ਼ਟ ਜਵਾਬ ਦਿਓ।"
        ),
        phrases = listOf(
            LessonPhrase(
                phraseId = "int_01",
                englishText = "I enjoy solving real customer problems.",
                phonetic = "ai en-joy sol-ving reel kus-to-mer prob-lems",
                exampleSentence = "In my last role, I enjoyed solving real customer problems quickly.",
                grammarTip = "Highlight impact and curiosity rather than reading a list of degrees.",
                translations = mapOf(
                    EN to "Strong answer highlighting practical problem-solving.",
                    HI to "मुझे ग्राहकों की वास्तविक समस्याएँ सुलझाना पसंद है।",
                    TE to "కస్టమర్ల నిజమైన సమస్యలను పరిష్కరించడం నాకు ఇష్టం.",
                    TA to "வாடிக்கையாளர்களின் உண்மையான பிரச்சனைகளைத் தீர்ப்பது எனக்குப் பிடிக்கும்.",
                    KN to "ಗ್ರಾಹಕರ ನಿಜವಾದ ಸಮಸ್ಯೆಗಳನ್ನು ಬಗೆಹರಿಸುವುದು ನನಗೆ ಇಷ್ಟ.",
                    ML to "ഉപഭോക്താക്കളുടെ യഥാർത്ഥ പ്രശ്നങ്ങൾ പരിഹരിക്കാൻ എനിക്ക് ഇഷ്ടമാണ്.",
                    BN to "গ্রাহকদের বাস্তব সমস্যা সমাধান করতে আমি ভালোবাসি।",
                    MR to "मला ग्राहकांच्या खऱ्या समस्या सोडवायला आवडतात.",
                    GU to "મને ગ્રાહકોની સાચી સમસ્યાઓ ઉકેલવી ગમે છે.",
                    PA to "ਮੈਨੂੰ ਗਾਹਕਾਂ ਦੀਆਂ ਅਸਲੀ ਸਮੱਸਿਆਵਾਂ ਹੱਲ ਕਰਨਾ ਪਸੰਦ ਹੈ।"
                )
            ),
            LessonPhrase(
                phraseId = "int_02",
                englishText = "I am eager to learn new skills quickly.",
                phonetic = "ai am ee-ger too lern nyoo skilz kwik-lee",
                exampleSentence = "Even in a fast team, I am eager to learn new skills quickly.",
                grammarTip = "'Eager to learn' communicates positive energy to interviewers.",
                translations = mapOf(
                    EN to "Showing adaptability and readiness to grow.",
                    HI to "मैं नए कौशल जल्दी सीखने के लिए उत्सुक हूँ।",
                    TE to "కొత్త నైపుణ్యాలను త్వరగా నేర్చుకోవడానికి నేను ఆసక్తిగా ఉన్నాను.",
                    TA to "புதிய திறன்களை விரைவாகக் கற்றுக்கொள்ள ஆர்வமாக உள்ளேன்.",
                    KN to "ಹೊಸ ಕೌಶಲ್ಯಗಳನ್ನು ವೇಗವಾಗಿ ಕಲಿಯಲು ನಾನು ಉತ್ಸುಕನಾಗಿದ್ದೇನೆ.",
                    ML to "പുതിയ കഴിവുകൾ വേഗത്തിൽ പഠിക്കാൻ ഞാൻ തയ്യാറാണ്.",
                    BN to "আমি দ্রুত নতুন দক্ষতা শিখতে আগ্রহী।",
                    MR to "मी नवीन कौशल्ये पटकन शिकण्यास उत्सुक आहे.",
                    GU to "હું નવી કુશળતા ઝડપથી શીખવા આતુર છું.",
                    PA to "ਮੈਂ ਨਵੇਂ ਹੁਨਰ ਜਲਦੀ ਸਿੱਖਣ ਲਈ ਉਤਸੁਕ ਹਾਂ।"
                )
            ),
            LessonPhrase(
                phraseId = "int_03",
                englishText = "Thank you for this opportunity.",
                phonetic = "thank yoo for this o-per-tyoo-ni-tee",
                exampleSentence = "Thank you for this opportunity. I look forward to hearing from you.",
                grammarTip = "Always close interviews by thanking the panel warmly.",
                translations = mapOf(
                    EN to "Polite closing line at the end of an interview.",
                    HI to "इस अवसर के लिए आपका धन्यवाद।",
                    TE to "ఈ అవకాశానికి ధన్యవాదాలు.",
                    TA to "இந்த வாய்ப்புக்கு நன்றி.",
                    KN to "ಈ ಅವಕಾಶಕ್ಕಾಗಿ ಧನ್ಯವಾದಗಳು.",
                    ML to "ഈ അവസരത്തിന് നന്ദി.",
                    BN to "এই সুযোগের জন্য আপনাকে ধন্যবাদ।",
                    MR to "या संधीबद्दल धन्यवाद.",
                    GU to "આ તક બદલ તમારો આભાર.",
                    PA to "ਇਸ ਮੌਕੇ ਲਈ ਤੁਹਾਡਾ ਧੰਨਵਾਦ।"
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                questionId = "iq_1",
                promptEnglish = "Best phrase to show readiness to grow in a role?",
                promptNative = mapOf(HI to "सीखने की तत्परता दिखाने का सही वाक्य:"),
                options = listOf("I know everything.", "I am eager to learn new skills quickly.", "I don't change."),
                correctIndex = 1,
                explanation = "Employers value curiosity and fast learning."
            ),
            QuizQuestion(
                questionId = "iq_2",
                promptEnglish = "How should you end an interview?",
                promptNative = mapOf(HI to "इंटरव्यू के अंत में क्या कहना चाहिए?"),
                options = listOf("Okay bye.", "Thank you for this opportunity.", "When is salary?"),
                correctIndex = 1,
                explanation = "Appreciating the opportunity makes a strong final impression."
            ),
            QuizQuestion(
                questionId = "iq_3",
                promptEnglish = "What does 'eager' mean?",
                promptNative = mapOf(HI to "'eager' का अर्थ क्या है?"),
                options = listOf("Tired", "Excited and ready", "Confused"),
                correctIndex = 1,
                explanation = "'Eager' describes enthusiastic readiness."
            )
        )
    ),
    Lesson(
        lessonId = "travel_directions",
        unit = LessonUnit.WORK_AND_TRAVEL,
        level = ProficiencyLevel.ELEMENTARY,
        durationMinutes = 5,
        xpReward = 65,
        premiumOnly = true,
        title = mapOf(
            EN to "Travel, Metro & Directions",
            HI to "यात्रा, मेट्रो और दिशाएँ",
            TE to "ప్రయాణం, మెట్రో & దారులు",
            TA to "பயணம் மற்றும் வழிகள்",
            KN to "ಪ್ರಯಾಣ, ಮೆಟ್ರೋ ಮತ್ತು ದಾರಿ",
            ML to "യാത്രയും മെട്രോയും വഴികളും",
            BN to "ভ্রমণ, মেট্রো ও দিকনির্দেশ",
            MR to "प्रवास, मेट्रो आणि दिशा",
            GU to "મુસાફરી, મેટ્રો અને દિશાઓ",
            PA to "ਯਾਤਰਾ, ਮੈਟਰੋ ਅਤੇ ਦਿਸ਼ਾਵਾਂ"
        ),
        subtitle = mapOf(
            EN to "Navigate stations, airports, cabs, and hotels easily.",
            HI to "स्टेशन, एयरपोर्ट, कैब और होटल में आसानी से बात करें।",
            TE to "స్టేషన్, ఎయిర్‌పోర్ట్, క్యాబ్‌లలో సులభంగా మాట్లాడండి.",
            TA to "ரயில் நிலையம், விமான நிலையத்தில் எளிதாகப் பேசுங்கள்.",
            KN to "ನಿಲ್ದಾಣ, ವಿಮಾನ ನಿಲ್ದಾಣದಲ್ಲಿ ಸುಲಭವಾಗಿ ಮಾತನಾಡಿ.",
            ML to "സ്റ്റേഷനിലും എയർപോർട്ടിലും എളുപ്പത്തിൽ സംസാരിക്കൂ.",
            BN to "স্টেশন, বিমানবন্দর ও ক্যাবে সহজে কথা বলুন।",
            MR to "स्टेशन, विमानतळ आणि कॅबमध्ये सहज बोला.",
            GU to "સ્ટેશન, એરપોર્ટ અને કેબમાં સરળતાથી બોલો.",
            PA to "ਸਟੇਸ਼ਨ, ਏਅਰਪੋਰਟ ਅਤੇ ਕੈਬ ਵਿੱਚ ਸੌਖ ਨਾਲ ਗੱਲ ਕਰੋ।"
        ),
        phrases = listOf(
            LessonPhrase(
                phraseId = "trv_01",
                englishText = "Which platform does the metro leave from?",
                phonetic = "wich plat-form duz the met-ro leev from",
                exampleSentence = "Excuse me, which platform does the metro leave from?",
                grammarTip = "Works for metro, local trains, and express trains.",
                translations = mapOf(
                    EN to "Finding the departure platform.",
                    HI to "मेट्रो किस प्लेटफ़ॉर्म से निकलती है?",
                    TE to "మెట్రో ఏ ప్లాట్‌ఫారమ్ నుండి బయలుదేరుతుంది?",
                    TA to "மெட்ரோ எந்த நடைமேடையிலிருந்து புறப்படும்?",
                    KN to "ಮೆಟ್ರೋ ಯಾವ ಪ್ಲಾಟ್‌ಫಾರ್ಮ್‌ನಿಂದ ಹೊರಡುತ್ತದೆ?",
                    ML to "മെട്രോ ഏത് പ്ലാറ്റ്‌ഫോമിൽ നിന്നാണ് പുറപ്പെടുന്നത്?",
                    BN to "মেট্রো কোন প্ল্যাটফর্ম থেকে ছাড়ে?",
                    MR to "मेट्रो कोणत्या प्लॅटफॉर्मवरून सुटते?",
                    GU to "મેટ્રો કયા પ્લેટફોર્મ પરથી ઉપડે છે?",
                    PA to "ਮੈਟਰੋ ਕਿਸ ਪਲੇਟਫਾਰਮ ਤੋਂ ਚੱਲਦੀ ਹੈ?"
                )
            ),
            LessonPhrase(
                phraseId = "trv_02",
                englishText = "How far is the airport from here?",
                phonetic = "how far iz thee air-port from heer",
                exampleSentence = "Should we leave early? How far is the airport from here?",
                grammarTip = "Use 'How far' for distance and 'How long' for travel time.",
                translations = mapOf(
                    EN to "Asking the distance to a destination.",
                    HI to "यहाँ से एयरपोर्ट कितनी दूर है?",
                    TE to "ఇక్కడి నుండి ఎయిర్‌పోర్ట్ ఎంత దూరం?",
                    TA to "இங்கிருந்து விமான நிலையம் எவ்வளவு தூரம்?",
                    KN to "ಇಲ್ಲಿಂದ ವಿಮಾನ ನಿಲ್ದಾಣ ಎಷ್ಟು ದೂರ?",
                    ML to "ഇവിടെ നിന്ന് എയർപോർട്ട് എത്ര ദൂരമാണ്?",
                    BN to "এখান থেকে বিমানবন্দর কত দূরে?",
                    MR to "येथून विमानतळ किती दूर आहे?",
                    GU to "અહીંથી એરપોર્ટ કેટલું દૂર છે?",
                    PA to "ਇੱਥੋਂ ਏਅਰਪੋਰਟ ਕਿੰਨੀ ਦੂਰ ਹੈ?"
                )
            ),
            LessonPhrase(
                phraseId = "trv_03",
                englishText = "Please drop me near the main gate.",
                phonetic = "pleez drop mee neer the mayn gayt",
                exampleSentence = "Go straight and please drop me near the main gate.",
                grammarTip = "Clear, polite direction for cab and auto drivers.",
                translations = mapOf(
                    EN to "Telling a driver where to stop.",
                    HI to "कृपया मुझे मुख्य गेट के पास उतार दीजिए।",
                    TE to "దయచేసి నన్ను మెయిన్ గేట్ దగ్గర దింపండి.",
                    TA to "தயவுசெய்து மெயின் கேட் அருகே இறக்கிவிடுங்கள்.",
                    KN to "ದಯವಿಟ್ಟು ಮುಖ್ಯ ಗೇಟ್ ಬಳಿ ಇಳಿಸಿ.",
                    ML to "ദയവായി എന്നെ മെയിൻ ഗേറ്റിനടുത്ത് ഇറക്കൂ.",
                    BN to "দয়া করে আমাকে মেইন গেটের কাছে নামিয়ে দিন।",
                    MR to "कृपया मला मुख्य गेटजवळ सोडा.",
                    GU to "કૃપા કરીને મને મેઇન ગેટ પાસે ઉતારો.",
                    PA to "ਕਿਰਪਾ ਕਰਕੇ ਮੈਨੂੰ ਮੇਨ ਗੇਟ ਨੇੜੇ ਉਤਾਰ ਦਿਓ।"
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                questionId = "tq_1",
                promptEnglish = "Use ___ to ask about distance:",
                promptNative = mapOf(HI to "दूरी पूछने के लिए क्या इस्तेमाल करें?"),
                options = listOf("How far", "How many", "How much tall"),
                correctIndex = 0,
                explanation = "'How far' asks about distance; 'How long' asks about time."
            ),
            QuizQuestion(
                questionId = "tq_2",
                promptEnglish = "Which tells a cab driver where to stop politely?",
                promptNative = mapOf(HI to "कैब ड्राइवर से विनम्रता से क्या कहेंगे?"),
                options = listOf("Stop here fast.", "Please drop me near the main gate.", "Gate go."),
                correctIndex = 1,
                explanation = "'Please drop me near...' is clear and polite."
            ),
            QuizQuestion(
                questionId = "tq_3",
                promptEnglish = "Complete: 'Which platform does the train leave ___?'",
                promptNative = mapOf(HI to "पूरा करें: 'Which platform does the train leave ___?'"),
                options = listOf("from", "to", "in"),
                correctIndex = 0,
                explanation = "Trains leave 'from' a platform."
            )
        )
    ),
    Lesson(
        lessonId = "phone_calls",
        unit = LessonUnit.SOCIAL_FLUENCY,
        level = ProficiencyLevel.ELEMENTARY,
        durationMinutes = 5,
        xpReward = 70,
        premiumOnly = true,
        title = mapOf(
            EN to "Clear Phone Conversations",
            HI to "स्पष्ट फ़ोन बातचीत",
            TE to "స్పష్టమైన ఫోన్ సంభాషణ",
            TA to "தெளிவான தொலைபேசி உரையாடல்",
            KN to "ಸ್ಪಷ್ಟ ಫೋನ್ ಸಂಭಾಷಣೆ",
            ML to "വ്യക്തമായ ഫോൺ സംഭാഷണം",
            BN to "স্পষ্ট ফোন কথোপকথন",
            MR to "स्पष्ट फोन संवाद",
            GU to "સ્પષ્ટ ફોન વાતચીત",
            PA to "ਸਪੱਸ਼ਟ ਫ਼ੋਨ ਗੱਲਬਾਤ"
        ),
        subtitle = mapOf(
            EN to "Handle poor signal, callbacks, and voice checks smoothly.",
            HI to "ख़राब नेटवर्क, कॉलबैक और आवाज़ की दिक्कत आसानी से संभालें।",
            TE to "సిగ్నల్ సమస్య, కాల్‌బ్యాక్ సులభంగా మాట్లాడండి.",
            TA to "சிக்னல் பிரச்சனை மற்றும் கால்பேக் உரையாடலைக் கையாளுங்கள்.",
            KN to "ನೆಟ್‌ವರ್ಕ್ ಸಮಸ್ಯೆ ಮತ್ತು ಕಾಲ್‌ಬ್ಯಾಕ್ ಸುಲಭವಾಗಿ ನಿಭಾಯಿಸಿ.",
            ML to "നെറ്റ്‌വർക്ക് പ്രശ്നങ്ങളും കോൾബാക്കും എളുപ്പത്തിൽ കൈകാര്യം ചെയ്യൂ.",
            BN to "নেটওয়ার্ক সমস্যা ও কলব্যাক সহজে সামলান।",
            MR to "नेटवर्क अडचण आणि कॉलबॅक सहज हाताळा.",
            GU to "નેટવર્ક સમસ્યા અને કોલબેક સરળતાથી સંભાળો.",
            PA to "ਨੈੱਟਵਰਕ ਸਮੱਸਿਆ ਅਤੇ ਕਾਲਬੈਕ ਸੌਖ ਨਾਲ ਸੰਭਾਲੋ।"
        ),
        phrases = listOf(
            LessonPhrase(
                phraseId = "phn_01",
                englishText = "Your voice is breaking up slightly.",
                phonetic = "yor vois iz bray-king up slait-lee",
                exampleSentence = "Sorry, your voice is breaking up slightly. Could you repeat that?",
                grammarTip = "More natural than saying 'voice cutting!'",
                translations = mapOf(
                    EN to "Polite way to report a choppy phone connection.",
                    HI to "आपकी आवाज़ थोड़ी कट रही है।",
                    TE to "మీ గొంతు కొంచెం విరిగిపోతోంది.",
                    TA to "உங்கள் குரல் சற்று விட்டு விட்டு கேட்கிறது.",
                    KN to "ನಿಮ್ಮ ಧ್ವನಿ ಸ್ವಲ್ಪ ಕಟ್ ಆಗುತ್ತಿದೆ.",
                    ML to "നിങ്ങളുടെ ശബ്ദം അല്പം മുറിയുന്നുണ്ട്.",
                    BN to "আপনার আওয়াজ একটু কেটে আসছে।",
                    MR to "तुमचा आवाज थोडा कट होत आहे.",
                    GU to "તમારો અવાજ થોડો કપાઈ રહ્યો છે.",
                    PA to "ਤੁਹਾਡੀ ਆਵਾਜ਼ ਥੋੜ੍ਹੀ ਕੱਟ ਰਹੀ ਹੈ।"
                )
            ),
            LessonPhrase(
                phraseId = "phn_02",
                englishText = "Could I call you back in ten minutes?",
                phonetic = "kud ai kawl yoo bak in ten mi-nits",
                exampleSentence = "I am entering a meeting. Could I call you back in ten minutes?",
                grammarTip = "Always give a clear time window when promising a callback.",
                translations = mapOf(
                    EN to "Asking to return a phone call soon.",
                    HI to "क्या मैं आपको दस मिनट में वापस कॉल कर सकता हूँ?",
                    TE to "నేను పది నిమిషాల్లో మళ్లీ కాల్ చేయవచ్చా?",
                    TA to "பத்து நிமிடங்களில் திரும்ப அழைக்கலாமா?",
                    KN to "ನಾನು ಹತ್ತು ನಿಮಿಷಗಳಲ್ಲಿ ವಾಪಸ್ ಕರೆ ಮಾಡಬಹುದೇ?",
                    ML to "പത്ത് മിനിറ്റിനുള്ളിൽ ഞാൻ തിരിച്ചു വിളിക്കട്ടേ?",
                    BN to "আমি কি দশ মিনিট পরে আপনাকে আবার কল করতে পারি?",
                    MR to "मी तुम्हाला दहा मिनिटांनी पुन्हा कॉल करू शकतो का?",
                    GU to "શું હું તમને દસ મિનિટમાં પાછો કોલ કરું?",
                    PA to "ਕੀ ਮੈਂ ਤੁਹਾਨੂੰ ਦਸ ਮਿੰਟਾਂ ਵਿੱਚ ਵਾਪਸ ਕਾਲ ਕਰ ਸਕਦਾ ਹਾਂ?"
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                questionId = "phq_1",
                promptEnglish = "Most natural phrase for bad phone signal:",
                promptNative = mapOf(HI to "ख़राब नेटवर्क के लिए सबसे स्वाभाविक वाक्य:"),
                options = listOf("Your voice is breaking up slightly.", "Network dead talk.", "Voice go."),
                correctIndex = 0,
                explanation = "'Breaking up' is the standard natural English phrase for choppy audio."
            ),
            QuizQuestion(
                questionId = "phq_2",
                promptEnglish = "How do you promise a quick return call?",
                promptNative = mapOf(HI to "जल्दी वापस कॉल करने के लिए सही वाक्य:"),
                options = listOf("Wait forever.", "Could I call you back in ten minutes?", "Cut call."),
                correctIndex = 1,
                explanation = "Giving a clear time builds trust and clarity."
            ),
            QuizQuestion(
                questionId = "phq_3",
                promptEnglish = "Fill in: 'Could I call you ___ later?'",
                promptNative = mapOf(HI to "खाली स्थान भरें: 'Could I call you ___ later?'"),
                options = listOf("back", "front", "side"),
                correctIndex = 0,
                explanation = "'Call back' is the phrasal verb for returning a call."
            )
        )
    ),
    Lesson(
        lessonId = "small_talk",
        unit = LessonUnit.SOCIAL_FLUENCY,
        level = ProficiencyLevel.INTERMEDIATE,
        durationMinutes = 5,
        xpReward = 75,
        premiumOnly = true,
        title = mapOf(
            EN to "Natural Small Talk & Opinions",
            HI to "सहज बातचीत और विचार",
            TE to "సహజ సంభాషణ & అభిప్రాయాలు",
            TA to "இயல்பான உரையாடல்",
            KN to "ಸಹಜ ಮಾತುಕತೆ ಮತ್ತು ಅಭಿಪ್ರಾಯ",
            ML to "സ്വാഭാവിക സംഭാഷണവും അഭിപ്രായങ്ങളും",
            BN to "স্বাভাবিক আড্ডা ও মতামত",
            MR to "सहज गप्पा आणि मते",
            GU to "સહજ વાતચીત અને મંતવ્યો",
            PA to "ਸੁਭਾਵਿਕ ਗੱਲਬਾਤ ਅਤੇ ਵਿਚਾਰ"
        ),
        subtitle = mapOf(
            EN to "Sound warm, relaxed, and fluent with friends and colleagues.",
            HI to "दोस्तों और सहकर्मियों से सहज और स्वाभाविक अंग्रेज़ी में बात करें।",
            TE to "స్నేహితులు, సహోద్యోగులతో సులభంగా మాట్లాడండి.",
            TA to "நண்பர்கள் மற்றும் சக ஊழியர்களுடன் இயல்பாகப் பேசுங்கள்.",
            KN to "ಸ್ನೇಹಿತರು ಮತ್ತು ಸಹೋದ್ಯೋಗಿಗಳೊಂದಿಗೆ ಸರಾಗವಾಗಿ ಮಾತನಾಡಿ.",
            ML to "സുഹൃത്തുക്കളോടും സഹപ്രവർത്തകരോടും അനായാസം സംസാരിക്കൂ.",
            BN to "বন্ধু ও সহকর্মীদের সাথে সাবলীলভাবে কথা বলুন।",
            MR to "मित्र आणि सहकाऱ्यांशी मोकळेपणाने बोला.",
            GU to "મિત્રો અને સહકર્મીઓ સાથે સરળતાથી વાત કરો.",
            PA to "ਦੋਸਤਾਂ ਅਤੇ ਸਹਿਕਰਮੀਆਂ ਨਾਲ ਬੇਝਿਜਕ ਗੱਲ ਕਰੋ।"
        ),
        phrases = listOf(
            LessonPhrase(
                phraseId = "sm_01",
                englishText = "That makes complete sense!",
                phonetic = "that mayks kom-pleet sens",
                exampleSentence = "Oh, now I understand why we shifted the launch. That makes complete sense!",
                grammarTip = "Shows active listening and agreement during discussions.",
                translations = mapOf(
                    EN to "Agreeing warmly when something sounds logical.",
                    HI to "यह बिल्कुल सही और तार्किक लगता है!",
                    TE to "అది పూర్తిగా అర్థవంతంగా ఉంది!",
                    TA to "அது முழுமையாகப் பொருந்துகிறது!",
                    KN to "ಅದು ಸಂಪೂರ್ಣವಾಗಿ ಅರ್ಥಪೂರ್ಣವಾಗಿದೆ!",
                    ML to "അത് തികച്ചും യുക്തിസഹമാണ്!",
                    BN to "এটা একদম যুক্তিসংগত মনে হচ্ছে!",
                    MR to "ते पूर्णपणे योग्य वाटते!",
                    GU to "તે બિલકુલ યોગ્ય લાગે છે!",
                    PA to "ਇਹ ਬਿਲਕੁਲ ਠੀਕ ਲੱਗਦਾ ਹੈ!"
                )
            ),
            LessonPhrase(
                phraseId = "sm_02",
                englishText = "How was your weekend?",
                phonetic = "how wuz yor week-end",
                exampleSentence = "Good morning! How was your weekend? Did you visit family?",
                grammarTip = "Friendly Monday morning conversation starter.",
                translations = mapOf(
                    EN to "Friendly question about someone's days off.",
                    HI to "आपका वीकेंड कैसा रहा?",
                    TE to "మీ వీకెండ్ ఎలా గడిచింది?",
                    TA to "உங்கள் வார இறுதி எப்படி இருந்தது?",
                    KN to "ನಿಮ್ಮ ವೀಕೆಂಡ್ ಹೇಗಿತ್ತು?",
                    ML to "നിങ്ങളുടെ വാരാന്ത്യം എങ്ങനെയായിരുന്നു?",
                    BN to "আপনার উইকেন্ড কেমন কাটল?",
                    MR to "तुमचा वीकेंड कसा गेला?",
                    GU to "તમારું વીકેન્ડ કેવું રહ્યું?",
                    PA to "ਤੁਹਾਡਾ ਵੀਕਐਂਡ ਕਿਵੇਂ ਰਿਹਾ?"
                )
            )
        ),
        quiz = listOf(
            QuizQuestion(
                questionId = "smq_1",
                promptEnglish = "Good way to show someone's point is logical:",
                promptNative = mapOf(HI to "किसी की बात से सहमत होने का अच्छा वाक्य:"),
                options = listOf("That makes complete sense!", "Whatever.", "Not listen."),
                correctIndex = 0,
                explanation = "Encouraging phrases keep conversations friendly and open."
            ),
            QuizQuestion(
                questionId = "smq_2",
                promptEnglish = "Best Monday morning greeting at work:",
                promptNative = mapOf(HI to "सोमवार सुबह का अच्छा प्रश्न:"),
                options = listOf("How was your weekend?", "Why late?", "No talk."),
                correctIndex = 0,
                explanation = "Warm small talk builds rapport with colleagues."
            ),
            QuizQuestion(
                questionId = "smq_3",
                promptEnglish = "Fill in: 'How ___ your weekend?'",
                promptNative = mapOf(HI to "खाली स्थान भरें: 'How ___ your weekend?'"),
                options = listOf("was", "were", "are"),
                correctIndex = 0,
                explanation = "'Weekend' is singular and past tense, so use 'was'."
            )
        )
    )
)
