package dev.kevin.kevrebus.domain.text

import dev.kevin.kevrebus.domain.session.Reading
import dev.kevin.kit.i18n.AppLanguage

/** L'indice dans les onze langues du jeu (les sons cités restent français). */
object HintVoices {
    fun of(language: AppLanguage): HintVoice =
        when (language) {
            AppLanguage.FRENCH -> FRENCH
            AppLanguage.ENGLISH -> ENGLISH
            AppLanguage.MANDARIN -> MANDARIN
            AppLanguage.HINDI -> HINDI
            AppLanguage.SPANISH -> SPANISH
            AppLanguage.ARABIC -> ARABIC
            AppLanguage.BENGALI -> BENGALI
            AppLanguage.PORTUGUESE -> PORTUGUESE
            AppLanguage.RUSSIAN -> RUSSIAN
            AppLanguage.URDU -> URDU
            AppLanguage.INDONESIAN -> INDONESIAN
        }

    private fun readings(
        sounds: String,
        sayFast: String,
        picture: String,
    ): Map<Reading, String> = mapOf(Reading.SOUNDS to sounds, Reading.SAY_FAST to sayFast, Reading.PICTURE to picture)

    private val FRENCH =
        HintVoice(
            drawing = { it },
            letter = { c, s -> "la lettre $c (« $s »)" },
            number = { n, s -> "le nombre $n (« $s »)" },
            then = " puis ",
            colon = " : ",
            readings =
                readings(
                    "lis à voix haute et garde le son, pas l'orthographe.",
                    "dis-le vite, tu entends le mot caché, écrit autrement.",
                    "le mot caché, c'est ce que montre le dessin.",
                ),
        )

    private val ENGLISH =
        HintVoice(
            drawing = { "“$it”" },
            letter = { c, s -> "the letter $c (said “$s” in French)" },
            number = { n, s -> "the number $n (“$s” in French)" },
            then = " then ",
            colon = ": ",
            readings =
                readings(
                    "read them aloud in French and keep the sound, not the spelling.",
                    "say it quickly in French and you'll hear the hidden word, spelled differently.",
                    "the hidden word is what the drawing shows, in French.",
                ),
        )

    private val MANDARIN =
        HintVoice(
            drawing = { "“$it”" },
            letter = { c, s -> "字母 $c（法语读作“$s”）" },
            number = { n, s -> "数字 $n（法语读作“$s”）" },
            then = "，然后是",
            colon = "：",
            readings =
                readings(
                    "用法语大声读出来，记住读音，而不是拼写。",
                    "用法语快速念出来，你会听到藏起来的词，只是写法不同。",
                    "藏起来的词就是图画所画的东西，用法语说。",
                ),
        )

    private val HINDI =
        HintVoice(
            drawing = { "“$it”" },
            letter = { c, s -> "अक्षर $c (फ़्रेंच में “$s”)" },
            number = { n, s -> "संख्या $n (फ़्रेंच में “$s”)" },
            then = ", फिर ",
            colon = ": ",
            readings =
                readings(
                    "इन्हें फ़्रेंच में ज़ोर से पढ़ें और आवाज़ पर ध्यान दें, वर्तनी पर नहीं।",
                    "इसे फ़्रेंच में जल्दी-जल्दी बोलें: छिपा शब्द सुनाई देगा, बस उसकी वर्तनी अलग है।",
                    "छिपा शब्द वही है जो चित्र दिखाता है, फ़्रेंच में।",
                ),
        )

    private val SPANISH =
        HintVoice(
            drawing = { "«$it»" },
            letter = { c, s -> "la letra $c («$s» en francés)" },
            number = { n, s -> "el número $n («$s» en francés)" },
            then = " y luego ",
            colon = ": ",
            readings =
                readings(
                    "léelo en voz alta en francés y quédate con el sonido, no con la ortografía.",
                    "dilo rápido en francés: oirás la palabra escondida, escrita de otra forma.",
                    "la palabra escondida es lo que muestra el dibujo, en francés.",
                ),
        )

    private val ARABIC =
        HintVoice(
            drawing = { "«$it»" },
            letter = { c, s -> "الحرف $c (يُنطق «$s» بالفرنسية)" },
            number = { n, s -> "العدد $n («$s» بالفرنسية)" },
            then = "، ثم ",
            colon = ": ",
            readings =
                readings(
                    "اقرأها بصوت عالٍ بالفرنسية واحتفظ بالصوت لا بالإملاء.",
                    "قلها بسرعة بالفرنسية فتسمع الكلمة المخفية، مكتوبة بشكل آخر.",
                    "الكلمة المخفية هي ما يُظهره الرسم، بالفرنسية.",
                ),
        )

    private val BENGALI =
        HintVoice(
            drawing = { "“$it”" },
            letter = { c, s -> "অক্ষর $c (ফরাসিতে “$s”)" },
            number = { n, s -> "সংখ্যা $n (ফরাসিতে “$s”)" },
            then = ", তারপর ",
            colon = ": ",
            readings =
                readings(
                    "ফরাসিতে জোরে পড়ুন আর বানান নয়, উচ্চারণটা মনে রাখুন।",
                    "ফরাসিতে তাড়াতাড়ি বলুন: লুকোনো শব্দটা শুনতে পাবেন, শুধু বানান আলাদা।",
                    "লুকোনো শব্দটা হলো ছবিতে যা দেখা যাচ্ছে, ফরাসিতে।",
                ),
        )

    private val PORTUGUESE =
        HintVoice(
            drawing = { "«$it»" },
            letter = { c, s -> "a letra $c («$s» em francês)" },
            number = { n, s -> "o número $n («$s» em francês)" },
            then = " e depois ",
            colon = ": ",
            readings =
                readings(
                    "lê em voz alta em francês e fica com o som, não com a ortografia.",
                    "di-o depressa em francês: ouves a palavra escondida, escrita de outra maneira.",
                    "a palavra escondida é o que o desenho mostra, em francês.",
                ),
        )

    private val RUSSIAN =
        HintVoice(
            drawing = { "«$it»" },
            letter = { c, s -> "буква $c («$s» по-французски)" },
            number = { n, s -> "число $n («$s» по-французски)" },
            then = ", затем ",
            colon = ": ",
            readings =
                readings(
                    "прочитай вслух по-французски и держись звука, а не написания.",
                    "скажи это быстро по-французски — услышишь спрятанное слово, только написанное иначе.",
                    "спрятанное слово — это то, что на рисунке, по-французски.",
                ),
        )

    private val URDU =
        HintVoice(
            drawing = { "“$it”" },
            letter = { c, s -> "حرف $c (فرانسیسی میں “$s”)" },
            number = { n, s -> "عدد $n (فرانسیسی میں “$s”)" },
            then = "، پھر ",
            colon = ": ",
            readings =
                readings(
                    "انہیں فرانسیسی میں بلند آواز سے پڑھیں اور آواز پر دھیان دیں، ہجّوں پر نہیں۔",
                    "اسے فرانسیسی میں جلدی جلدی بولیں: چھپا لفظ سنائی دے گا، بس اس کے ہجّے الگ ہیں۔",
                    "چھپا لفظ وہی ہے جو تصویر دکھاتی ہے، فرانسیسی میں۔",
                ),
        )

    private val INDONESIAN =
        HintVoice(
            drawing = { "“$it”" },
            letter = { c, s -> "huruf $c (dibaca “$s” dalam bahasa Prancis)" },
            number = { n, s -> "angka $n (“$s” dalam bahasa Prancis)" },
            then = ", lalu ",
            colon = ": ",
            readings =
                readings(
                    "bacalah keras-keras dalam bahasa Prancis dan pegang bunyinya, bukan ejaannya.",
                    "ucapkan cepat dalam bahasa Prancis: kamu akan mendengar kata tersembunyi, dengan ejaan lain.",
                    "kata tersembunyi adalah apa yang ditunjukkan gambar, dalam bahasa Prancis.",
                ),
        )
}
