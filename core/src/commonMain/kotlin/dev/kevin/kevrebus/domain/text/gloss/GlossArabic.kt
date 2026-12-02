package dev.kevin.kevrebus.domain.text.gloss

/** Sens et origine des proverbes en arabic (le proverbe lui-même reste en français). Clé : le proverbe, puis l'origine, en français. */
internal val ARABIC =
    Gloss(
        meanings =
            mapOf(
                "Après la pluie, le beau temps." to
                    "الأوقات الصعبة تمضي في النهاية: تعود السعادة بعد الحزن.",
                "La nuit, tous les chats sont gris." to
                    "في الظلام لا نعود نرى الفروق بين الأشياء ولا بين الناس.",
                "Petit à petit, l'oiseau fait son nid." to
                    "بالصبر وبقليل من الجهد كل يوم ننجز في النهاية أشياء عظيمة.",
                "Quand le chat n'est pas là, les souris dansent." to
                    "حين يغيب الرئيس يستغل من يطيعونه الفرصة ويفعلون ما يشاؤون.",
                "Qui vole un œuf vole un bœuf." to
                    "من يسرق شيئًا صغيرًا سينتهي به الأمر إلى سرقة أشياء كبيرة.",
                "Le chien aboie, la caravane passe." to
                    "دع المنتقدين يتكلمون: لن يمنعوك من المضي قدمًا.",
                "Une hirondelle ne fait pas le printemps." to
                    "علامة واحدة لا تكفي لاستخلاص حكم عام.",
                "Loin des yeux, loin du cœur." to
                    "حين لا نرى شخصًا مدة طويلة نفكر فيه أقل فأقل.",
                "Quand on parle du loup, on en voit la queue." to
                    "يقال حين يظهر الشخص نفسه الذي كنا نتحدث عنه.",
                "Il n'y a pas de rose sans épines." to
                    "لكل شيء جميل أيضًا عيوبه الصغيرة أو صعوباته.",
                "Tout ce qui brille n'est pas or." to
                    "لا تثق بالمظاهر: ليس كل ما يبدو ثمينًا ثمينًا حقًا.",
                "Les chiens ne font pas des chats." to
                    "كثيرًا ما يشبه الأبناء آباءهم في الطباع والأذواق.",
                "À bon chat, bon rat." to
                    "من يهاجم يجد من يستطيع الدفاع عن نفسه بالقدر نفسه.",
                "Petit poisson deviendra grand." to
                    "ما هو صغير اليوم قد يكبر مع الوقت: يجب أن نمنحه الوقت.",
                "Le chameau ne voit pas sa bosse." to
                    "من السهل أن نرى عيوب الآخرين، لا عيوبنا.",
                "Quand les éléphants se battent, c'est l'herbe qui souffre." to
                    "حين يتقاتل الأقوياء يدفع البسطاء الثمن.",
                "La chèvre broute là où elle est attachée." to
                    "كل واحد يستفيد من مكانه أو عمله أو منصبه.",
                "Le soleil luit pour tout le monde." to
                    "بعض الخيرات ملك للجميع، ولكل واحد حقه في نصيب من السعادة.",
                "Il faut battre le fer pendant qu'il est chaud." to
                    "تصرّف في اللحظة المناسبة حين تأتي الفرصة، قبل أن تفلت منك.",
                "Comme on fait son lit, on se couche." to
                    "ما يحدث لك يتوقف على ما أعددته: تعيش مع نتائج اختياراتك.",
                "Le temps, c'est de l'argent." to
                    "الوقت ثمين: إضاعته خسارة لما كان يمكنك كسبه.",
                "La pluie ne tombe pas sur un seul toit." to
                    "المصيبة تصيب الجميع يومًا ما: لست وحدك من لديه هموم.",
                "Il ne faut pas mettre tous ses œufs dans le même panier." to
                    "لا تراهن بكل شيء على أمر واحد: إن فشل خسرت كل شيء.",
                "Œil pour œil, dent pour dent." to
                    "قانون القصاص القديم: ردّ الأذى بمثله تمامًا.",
                "Les paroles s'envolent, les écrits restent." to
                    "الوعد الشفهي يُنسى، أما المكتوب فيبقى دليلًا.",
                "Quand la musique change, la danse change aussi." to
                    "حين تتغير الأمور من حولك يجب أن تعرف كيف تتأقلم.",
                "Il faut tout un village pour élever un enfant." to
                    "يكبر الطفل بفضل كل من حوله، لا بفضل والديه وحدهما.",
                "En Afrique, quand un vieillard meurt, c'est une bibliothèque qui brûle." to
                    "يحمل الكبار معرفة تناقلتها الألسن: تختفي باختفائهم.",
                "Ce que le vieillard voit assis, le jeune ne le voit pas debout." to
                    "خبرة الكبار تجعلهم يرون بعيدًا، أبعد مما تراه قوة الشباب.",
                "Le mensonge donne des fleurs mais pas de fruits." to
                    "قد يبدو أن الكذبة تنجح لبعض الوقت، لكنها لا تجلب شيئًا دائمًا.",
                "L'homme est le remède de l'homme." to
                    "الناس يحتاج بعضهم إلى بعض: التعاون هو ما يشفي.",
                "Tous les chemins mènent à Rome." to
                    "هناك طرق كثيرة للوصول إلى الهدف نفسه.",
                "À cheval donné, on ne regarde pas les dents." to
                    "لا نعيب الهدية: نقبلها بامتنان.",
                "Ce n'est pas à un vieux singe qu'on apprend à faire la grimace." to
                    "لا نعلّم شخصًا متمرسًا جدًا كيف يؤدي عمله.",
                "Les loups ne se mangent pas entre eux." to
                    "الفاسدون من الجماعة نفسها يحمي بعضهم بعضًا.",
                "La faim fait sortir le loup du bois." to
                    "الحاجة تدفعنا إلى فعل ما لم نكن لنفعله أبدًا لولاها.",
                "Il y a loin de la coupe aux lèvres." to
                    "بين الخطة ونجاحها قد يحدث الكثير بعد.",
                "La vérité sort de la bouche des enfants." to
                    "يقول الأطفال الأشياء بصراحة ودون مواربة، وغالبًا ما يصيبون.",
                "Les yeux sont le miroir de l'âme." to
                    "نظرة الإنسان تكشف ما يشعر به حقًا.",
                "Le fruit ne tombe jamais loin de l'arbre." to
                    "الأبناء يشبهون آباءهم.",
                "Aide-toi, le ciel t'aidera." to
                    "افعل أولًا كل ما تستطيعه بنفسك قبل أن تنتظر المساعدة.",
                "Il n'y a pas de fumée sans feu." to
                    "كثيرًا ما تحمل الإشاعة شيئًا من الحقيقة: فهي لا تأتي من العدم.",
                "Pierre qui roule n'amasse pas mousse." to
                    "من يغيّر مكانه أو عمله باستمرار لا يغتني أبدًا.",
                "Il ne faut pas vendre la peau de l'ours avant de l'avoir tué." to
                    "لا تعتمد على مكسب قبل أن يصبح فعلًا بين يديك.",
                "Qui sème le vent récolte la tempête." to
                    "من يثير الخصومات يعرّض نفسه لمتاعب أسوأ بكثير.",
                "Les murs ont des oreilles." to
                    "انتبه لما تقول: قد يكون هناك دائمًا من يسمع.",
                "Plus on est de fous, plus on rit." to
                    "كلما كثر الناس زادت المتعة.",
                "Rira bien qui rira le dernier." to
                    "لا تسخر مبكرًا: الفائز في النهاية ليس دائمًا من نظن.",
                "Qui aime bien châtie bien." to
                    "حين نحب شخصًا نجرؤ أيضًا على تقويمه لنساعده على النمو.",
                "Vingt fois sur le métier remettez votre ouvrage." to
                    "لإتقان عمل ما يجب أن نعود إليه مرة بعد مرة.",
                "Il faut tourner sept fois sa langue dans sa bouche avant de parler." to
                    "فكّر جيدًا قبل أن تتكلم كي لا تقول شيئًا أحمق.",
                "Un tiens vaut mieux que deux tu l'auras." to
                    "شيء تملكه حقًا خير من شيئين ترجوهما فقط.",
                "Rome ne s'est pas faite en un jour." to
                    "الأمور العظيمة تحتاج إلى الوقت والصبر.",
                "La raison du plus fort est toujours la meilleure." to
                    "كثيرًا ما يفرض الأقوى قانونه وإن كان مخطئًا. والحكاية تدين ذلك.",
                "Il ne faut pas manger son pain blanc le premier." to
                    "لا تستمتع بكل الأشياء الجيدة في البداية: احتفظ ببعض القوة لما بعد.",
                "Tant va la cruche à l'eau qu'à la fin elle se casse." to
                    "إن كررت المخاطرة نفسها فستدفع الثمن في النهاية.",
                "Le bois a beau séjourner dans l'eau, il ne deviendra jamais crocodile." to
                    "قد تعيش في مكان طويلًا دون أن تتغير طبيعتك.",
                "Il ne faut pas courir deux lièvres à la fois." to
                    "إن حاولت فعل شيئين معًا فلن تنجح في أيٍّ منهما.",
                "Chacun voit midi à sa porte." to
                    "كل واحد يحكم على الأمور بحسب مصلحته.",
                "Il ne faut pas réveiller le chat qui dort." to
                    "لا تُثِر خصومة قديمة أو خطرًا هدأ.",
                "En avril, ne te découvre pas d'un fil." to
                    "قد يبقى البرد في الربيع: لا تخبّئ ملابسك الدافئة مبكرًا.",
                "C'est en forgeant qu'on devient forgeron." to
                    "بالممارسة الكثيرة نتعلم الصنعة.",
                "Chien qui aboie ne mord pas." to
                    "من يهدد بأعلى صوت نادرًا ما يكون الأخطر.",
                "Les cordonniers sont toujours les plus mal chaussés." to
                    "كثيرًا ما نهمل لأنفسنا ما نتقنه للآخرين.",
                "C'est au bout de l'ancienne corde qu'on tisse la nouvelle." to
                    "الجديد يُبنى مما تركه الأقدمون.",
                "Qui veut voyager loin ménage sa monture." to
                    "لتذهب بعيدًا يجب أن تقتصد في قوتك ولا تُرهق نفسك في البداية.",
                "Mains froides, cœur chaud." to
                    "من يبدو باردًا قد يخفي قلبًا كريمًا.",
                "L'eau va à la rivière." to
                    "المال يميل إلى الذهاب إلى من يملكه أصلًا.",
                "Les petits ruisseaux font les grandes rivières." to
                    "المدخرات الصغيرة إذا اجتمعت صنعت ثروة.",
                "L'union fait la force." to
                    "معًا نحن أقوى منا فرادى.",
                "L'argent n'a pas d'odeur." to
                    "لا يهم من أين يأتي المال: قيمته تبقى نفسها.",
                "Qui dort dîne." to
                    "النوم يُنسي الجوع.",
                "Il ne faut pas mettre la charrue avant les bœufs." to
                    "افعل الأشياء بالترتيب: لكل خطوة وقتها.",
                "Patience et longueur de temps font plus que force ni que rage." to
                    "ينجح الصبر حيث تفشل القوة والغضب.",
                "Il n'est pire eau que l'eau qui dort." to
                    "احذر الهادئين الصامتين: فقد يخفون نواياهم جيدًا أحيانًا.",
                "Il faut manger pour vivre, et non pas vivre pour manger." to
                    "الطعام لإبقائنا أحياء، ولا ينبغي أن يصبح غاية الحياة.",
                "Rien ne sert de courir ; il faut partir à point." to
                    "الانطلاق في الوقت والتقدم بثبات خير من العجلة في اللحظة الأخيرة.",
                "On ne fait pas d'omelette sans casser des œufs." to
                    "لا نصل إلى شيء دون قبول بعض الخسائر أو التضحيات.",
                "La parole est d'argent, mais le silence est d'or." to
                    "حسن الكلام ثمين، لكن معرفة متى نصمت أثمن.",
                "Tant que les lions n'auront pas leurs propres historiens, les histoires de chasse glorifieront toujours le chasseur." to
                    "التاريخ يرويه المنتصرون: يجب أن نسمع الطرف الآخر أيضًا.",
            ),
        origins =
            mapOf(
                "Proverbe français." to
                    "مثل فرنسي.",
                "Proverbe d'origine arabe, repris dans tout le monde francophone." to
                    "مثل عربي الأصل، متداول في كل العالم الناطق بالفرنسية.",
                "L'idée vient d'Aristote, dans l'Éthique à Nicomaque (IVe siècle avant notre ère)." to
                    "الفكرة مأخوذة من أرسطو في «الأخلاق النيقوماخية» (القرن الرابع قبل الميلاد).",
                "Proverbe très ancien : l'idée se trouve déjà en latin au Moyen Âge." to
                    "مثل قديم جدًا: الفكرة موجودة باللاتينية منذ العصور الوسطى.",
                "Jean de La Fontaine, fable « Le Petit Poisson et le Pêcheur » (1668)." to
                    "جان دو لا فونتين، حكاية «السمكة الصغيرة والصياد» (1668).",
                "Proverbe que l'on dit arabe, connu du Maghreb jusqu'au Sahel." to
                    "مثل يُقال إنه عربي، معروف من شمال أفريقيا إلى الساحل.",
                "Proverbe swahili, d'Afrique de l'Est." to
                    "مثل سواحيلي من شرق أفريقيا.",
                "Proverbe d'Afrique centrale, très cité au Cameroun." to
                    "مثل من وسط أفريقيا، كثيرًا ما يُستشهد به في الكاميرون.",
                "Proverbe français, né à la forge : le fer se travaille quand il est rouge." to
                    "مثل فرنسي وُلد في دكان الحداد: يُطرق الحديد وهو أحمر من شدة الحرارة.",
                "Benjamin Franklin, « Advice to a Young Tradesman » (1748) : « Time is money »." to
                    "بنجامين فرانكلين، «نصيحة لتاجر شاب» (1748): «الوقت مال».",
                "Proverbe africain, souvent dit camerounais." to
                    "مثل أفريقي، كثيرًا ما يُنسب إلى الكاميرون.",
                "La Bible, livre de l'Exode (21, 24)." to
                    "الكتاب المقدس، سفر الخروج (21:24).",
                "Traduction du latin « Verba volant, scripta manent »." to
                    "مترجم عن العبارة اللاتينية «Verba volant, scripta manent».",
                "Proverbe attribué aux Haoussas (Niger, Nigeria)." to
                    "مثل يُنسب إلى شعب الهوسا (النيجر، نيجيريا).",
                "Proverbe africain ; on ne sait pas exactement de quel peuple il vient." to
                    "مثل أفريقي، لا يُعرف بالضبط إلى أي شعب ينتمي.",
                "Amadou Hampâté Bâ, écrivain malien, devant l'UNESCO en 1960." to
                    "أمادو هامباتي با، الكاتب المالي، في اليونسكو عام 1960.",
                "Proverbe d'Afrique de l'Ouest." to
                    "مثل من غرب أفريقيا.",
                "Proverbe africain, d'origine incertaine." to
                    "مثل أفريقي غير مؤكد الأصل.",
                "Proverbe wolof (Sénégal) : « Nit nitay garabam »." to
                    "مثل من الولوف (السنغال): «Nit nitay garabam».",
                "Proverbe né au Moyen Âge, quand Rome était le centre du monde chrétien." to
                    "مثل وُلد في العصور الوسطى، حين كانت روما مركز العالم المسيحي.",
                "Déjà chez saint Jérôme, en latin, au IVe siècle." to
                    "نجده عند القديس جيروم باللاتينية في القرن الرابع.",
                "Proverbe français, venu d'un vieux dicton grec." to
                    "مثل فرنسي مأخوذ من قول يوناني قديم.",
                "Proverbe qu'on retrouve dans de nombreuses langues, en Afrique comme en Europe." to
                    "مثل نجده في لغات كثيرة، في أفريقيا كما في أوروبا.",
                "Jean de La Fontaine, fable « Le Chartier embourbé » (1668)." to
                    "جان دو لا فونتين، حكاية «سائق العربة العالق في الوحل» (1668).",
                "Proverbe très ancien, déjà connu en latin." to
                    "مثل قديم جدًا، معروف منذ اللاتينية.",
                "Proverbe rendu célèbre par Jean de La Fontaine, « L'Ours et les Deux Compagnons » (1668)." to
                    "مثل اشتهر بفضل جان دو لا فونتين، «الدب والرفيقان» (1668).",
                "La Bible, livre d'Osée (8, 7)." to
                    "الكتاب المقدس، سفر هوشع (8:7).",
                "Proverbe français, inspiré du livre biblique des Proverbes." to
                    "مثل فرنسي مستوحى من سفر الأمثال في الكتاب المقدس.",
                "Nicolas Boileau, « L'Art poétique » (1674)." to
                    "نيكولا بوالو، «فن الشعر» (1674).",
                "Proverbe repris par Jean de La Fontaine dans « Le Petit Poisson et le Pêcheur » (1668)." to
                    "مثل استعاده جان دو لا فونتين في «السمكة الصغيرة والصياد» (1668).",
                "Proverbe né au Moyen Âge." to
                    "مثل وُلد في العصور الوسطى.",
                "Jean de La Fontaine, fable « Le Loup et l'Agneau » (1668)." to
                    "جان دو لا فونتين، حكاية «الذئب والحمل» (1668).",
                "Proverbe d'Afrique de l'Ouest, souvent dit bambara (Mali)." to
                    "مثل من غرب أفريقيا، كثيرًا ما يُنسب إلى البامبارا (مالي).",
                "Dicton français." to
                    "قول فرنسي مأثور.",
                "Jean Racine, « Les Plaideurs » (1668)." to
                    "جان راسين، «المتقاضون» (1668).",
                "Devise de la Belgique et d'Haïti." to
                    "شعار بلجيكا وهايتي.",
                "Attribué par l'historien Suétone à l'empereur Vespasien : « Pecunia non olet »." to
                    "نسبه المؤرخ سويتونيوس إلى الإمبراطور فسبازيان: «Pecunia non olet».",
                "Jean de La Fontaine, fable « Le Lion et le Rat » (1668)." to
                    "جان دو لا فونتين، حكاية «الأسد والفأر» (1668).",
                "Molière, « L'Avare » (1668), d'après une idée prêtée à Socrate." to
                    "موليير، «البخيل» (1668)، عن فكرة تُنسب إلى سقراط.",
                "Jean de La Fontaine, fable « Le Lièvre et la Tortue » (1668)." to
                    "جان دو لا فونتين، حكاية «الأرنب والسلحفاة» (1668).",
                "Proverbe ancien, devenu célèbre au XIXe siècle." to
                    "مثل قديم اشتهر في القرن التاسع عشر.",
                "Proverbe africain, rendu célèbre par l'écrivain nigérian Chinua Achebe." to
                    "مثل أفريقي، اشتهر بفضل الكاتب النيجيري تشينوا أتشيبي.",
            ),
    )
