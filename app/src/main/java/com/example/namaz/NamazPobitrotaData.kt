package com.example.namaz

internal object NamazPobitrotaData {

  val category1Pobitrota = NamazCategory(
    id = "cat_pobitrota",
    numberBadge = "01",
    title = NamazLocalizedText(
      en = "1. Pobitrota (Purity)",
      bn = "১. পবিত্রতা",
      ar = "١. الطهارة"
    ),
    subtitle = NamazLocalizedText(
      en = "Wudhu, Dua & Preparation",
      bn = "অজু, দোয়া ও প্রস্তুতি",
      ar = "الوضوء والدعاء والاستعداد"
    ),
    iconEmoji = "💧",
    accentColorHex = 0xFF0284C7L,
    subSections = listOf(
      NamazSubSection(
        id = "pobitrota_wudhu",
        categoryId = "cat_pobitrota",
        title = NamazLocalizedText(
          en = "Niyat, Dua, Preparation & 7-Step Wudhu",
          bn = "নিয়ত, দোয়া, প্রস্তুতি ও ৭ ধাপে অজু",
          ar = "النية والدعاء والاستعداد والوضوء العملي"
        ),
        subtitle = NamazLocalizedText(
          en = "Hanafi guide distinguishing Farz (mandatory) & Sunnah (recommended) acts",
          bn = "হানাফি ফিকহ অনুযায়ী ফরজ ও সুন্নাতের সুস্পষ্ট পার্থক্যসহ পূর্ণাঙ্গ গাইড",
          ar = "دليل فقهي حنفي يميز بين فرائض الوضوء وسننه"
        ),
        iconEmoji = "🚿",
        badge = null,
        summary = NamazLocalizedText(
          en = "Purification (Pobitrota) requires both physical cleanliness of body, clothes, and prayer mat and inner sincerity (Niyat). Start with Bismillah, follow the 7 practical steps calmly distinguishing Farz from Sunnah, and conclude with the Kalima Shahadah.",
          bn = "পবিত্রতা (তাহারাত) নামাজ কবুলের পূর্বশর্ত। শরীর, পোশাক ও জায়নামাজ পবিত্র রাখার পাশাপাশি অন্তরের দৃঢ় নিয়ত জরুরি। 'বিসমিল্লাহ' বলে ৭টি ধাপ শান্তভাবে অনুসরণ করুন (যেখানে ৪টি কাজ ফরজ এবং বাকিগুলো সুন্নাত) এবং শেষে শাহাদাতের সাক্ষ্য দিয়ে অজু সমাপ্ত করুন।",
          ar = "الطهارة شرط لصحة الصلاة، وتجمع بين نظافة البدن والثوب والمكان والنية القلبية الصادقة ثم إسباغ الوضوء في سبع خطوات."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText(
              "Preparation & Inner Intention (Niyat)",
              "প্রস্তুতি ও নিয়ত (অন্তরের সংকল্প)",
              "الاستعداد والنية القلبية"
            ),
            detail = NamazLocalizedText(
              en = "• Ensure physical cleanliness of body, garments, and prayer spot/mat (free from impurities).\n• Spiritual readiness: leave worldly distractions and attain humility.\n• Niyat is a firm inner intention in the heart; pronouncing words aloud is NOT required.",
              bn = "• বাহ্যিক পবিত্রতা: নামাজের আগে শরীর, পরনের কাপড় এবং নামাজের স্থান/জায়নামাজ সকল নাপাকি থেকে পবিত্র নিশ্চিত করুন এবং নখ বা ত্বকে পানি প্রতিরোধক আবরণ সরিয়ে নিন।\n• আত্মিক প্রস্তুতি: আল্লাহর দরবারে দাঁড়ানোর মানসিক প্রশান্তি ও একাগ্রতা তৈরি করুন।\n• নিয়ত: কেবল পবিত্রতার উদ্দেশ্যে অন্তরের দৃঢ় সংকল্প করাই নিয়ত; মুখে উচ্চস্বরে উচ্চারণ করা জরুরি নয়।",
              ar = "• التأكد من طهارة البدن والثوب ومكان الصلاة.\n• النية محلها القلب ولا يُشترط التلفظ بها."
            ),
            isHighlight = true,
            badge = NamazLocalizedText("Prep & Niyat", "প্রস্তুতি ও নিয়ত", "الاستعداد والنية")
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "Pre-Wudhu Prayer & Sunnah Opening",
              "অজুর শুরুর দোয়া ও সুন্নাত আমল",
              "دعاء بدء الوضوء وسننه"
            ),
            detail = NamazLocalizedText(
              en = "Begin with 'Bismillahir Rahmanir Rahim', use Miswak if available, face Qiblah on an elevated clean spot without wasting water, and perform Sunnah acts like washing wrists and gargling.",
              bn = "অজুর শুরুতে 'বিসমিল্লাহির রাহমানির রাহীম' (بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ) পাঠ করা সুন্নাত। মিসওয়াক ব্যবহার করা, কিবলামুখী হয়ে পবিত্র ও উঁচু স্থানে বসা এবং পানি অপচয় না করে কবজি ধোয়া ও কুলি করার মতো সুন্নাত আদায় করুন।",
              ar = "التسمية بقول (بسم الله الرحمن الرحيم) واستخدام السواك وتجنب الإسراف في الماء."
            ),
            badge = NamazLocalizedText("Sunnah", "সুন্নাত", "سنة")
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "Step 1: Washing Wrists & Khilal of Fingers",
              "ধাপ ১: দুই হাতের কবজি পর্যন্ত ধোয়া ও আঙুল খিলাল",
              "الخطوة ١: غسل الكفين مع تخليل الأصابع"
            ),
            detail = NamazLocalizedText(
              en = "Wash both hands up to the wrists 3 times, interlacing (khilal) the fingers thoroughly so no area remains dry.",
              bn = "প্রথমে ডান ও বাম হাতের কবজি পর্যন্ত ৩ বার ধৌত করুন এবং এক হাতের আঙুল অপর হাতের আঙুলের ফাঁকে ঢুকিয়ে ভালোভাবে খিলাল করুন।",
              ar = "غسل الكفين إلى الرسغين ثلاث مرات مع تخليل ما بين الأصابع."
            ),
            badge = NamazLocalizedText("Sunnah", "সুন্নাত", "سنة")
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "Step 2: Rinsing the Mouth (Gargling)",
              "ধাপ ২: ৩ বার কুলি করা (রোজা না থাকলে গড়গড়া)",
              "الخطوة ٢: المضمضة ثلاثاً"
            ),
            detail = NamazLocalizedText(
              en = "Take fresh water with the right palm and rinse the mouth thoroughly 3 times; gargle gently if you are NOT fasting.",
              bn = "ডান হাতে নতুন পানি নিয়ে ৩ বার ভালোভাবে কুলি করুন। রোজাদার না হলে গলার কাছাকাছি পর্যন্ত গড়গড়া করে কুলি করা সুন্নাত।",
              ar = "المضمضة باليد اليمنى ثلاث مرات والمبالغة فيها لغير الصائم."
            ),
            badge = NamazLocalizedText("Sunnah", "সুন্নাত", "سنة")
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "Step 3: Sniffing Water & Cleaning Nose",
              "ধাপ ৩: নাকে পানি দেওয়া ও বাম হাতের কনিষ্ঠা দিয়ে পরিষ্কার",
              "الخطوة ٣: الاستنشاق والاستنثار ثلاثاً"
            ),
            detail = NamazLocalizedText(
              en = "Draw water gently into the nostrils 3 times with the right hand (avoid deep inhalation while fasting) and clean with the left pinky finger.",
              bn = "ডান হাতে পানি নিয়ে ৩ বার নাকের নরম জায়গা পর্যন্ত টেনে নিন (রোজায় সাবধান থাকুন) এবং বাম হাতের কনিষ্ঠা আঙুল দিয়ে নাক ভালোভাবে পরিষ্কার করুন।",
              ar = "الاستنشاق باليد اليمنى ثلاثاً والاستنثار بخنصر اليد اليسرى."
            ),
            badge = NamazLocalizedText("Sunnah", "সুন্নাত", "سنة")
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "Step 4: Washing Entire Face (1st Farz)",
              "ধাপ ৪: সম্পূর্ণ মুখমণ্ডল ধৌত করা (অজুর ১ম ফরজ)",
              "الخطوة ٤: غسل الوجه كاملاً (الفرض الأول)"
            ),
            detail = NamazLocalizedText(
              en = "Mandatory (Farz): Wash the entire face 3 times from the normal forehead hairline down to below the chin, and horizontally from earlobe to earlobe without leaving a dry hair's breadth (faceless outline alignment).",
              bn = "অবশ্য পালনীয় (ফরজ): কপালের চুলের গোড়া থেকে থুতনির নিচ পর্যন্ত এবং এক কানের লতি থেকে অপর কানের লতি পর্যন্ত সম্পূর্ণ মুখমণ্ডল ৩ বার ধৌত করুন যেন চুল পরিমাণও শুকনো না থাকে (ঘন দাড়ি আঙুল দিয়ে খিলাল করুন)। [চেহারাবিহীন পরিচ্ছন্ন অঙ্গ-বিন্যাস]",
              ar = "فرض واجب: غسل الوجه ثلاثاً من منابت الشعر المعتاد إلى أسفل الذقن ومن شحمة الأذن إلى الأخرى."
            ),
            isHighlight = true,
            badge = NamazLocalizedText("Farz", "ফরজ", "فرض")
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "Step 5: Washing Arms up to Elbows (2nd Farz)",
              "ধাপ ৫: কনুইসহ উভয় হাত ধৌত করা (অজুর ২য় ফরজ)",
              "الخطوة ٥: غسل اليدين مع المرفقين (الفرض الثاني)"
            ),
            detail = NamazLocalizedText(
              en = "Mandatory (Farz): Wash both arms completely up to and including the elbows 3 times, starting with the right arm then the left arm.",
              bn = "অবশ্য পালনীয় (ফরজ): প্রথমে ডান হাত এবং পরে বাম হাত আঙুলের ডগা থেকে কনুইসহ (কনুইয়ের সামান্য ওপর পর্যন্ত) ৩ বার ভালোভাবে ধৌত করুন।",
              ar = "فرض واجب: غسل اليد اليمنى ثم اليسرى من أطراف الأصابع إلى ما بعد المرفقين ثلاث مرات."
            ),
            isHighlight = true,
            badge = NamazLocalizedText("Farz", "ফরজ", "فرض")
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "Step 6: Masah of Head (Farz 1/4) & Ears (Sunnah)",
              "ধাপ ৬: মাথা মাসেহ (১/৪ অংশ ফরজ) ও কান মাসেহ (সুন্নাত)",
              "الخطوة ٦: مسح الرأس (الفرض الثالث) والأذنين"
            ),
            detail = NamazLocalizedText(
              en = "Mandatory (Farz): Wet fresh hands and wipe at least 1/4th of the head once. Sunnah: Wipe the entire head front-to-back and back-to-front, then wipe inner/outer ears with index fingers & thumbs and neck with backs of hands.",
              bn = "ফরজ ও সুন্নাতের সমন্বয়: ভিজা হাতে অন্তত মাথার চার ভাগের এক ভাগ (১/৪) একবার মাসেহ করা ফরজ। সম্পূর্ণ মাথা (সামনে থেকে পেছনে ও ফিরে সামনে), কানের ভেতর-বাইরে ও ঘাড় মাসেহ করা সুন্নাত।",
              ar = "مسح ربع الرأس على الأقل فرض، ومسح الرأس كله والأذنين سنة مؤكدة."
            ),
            isHighlight = true,
            badge = NamazLocalizedText("Farz + Sunnah", "ফরজ + সুন্নাত", "فرض وسنة")
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "Step 7: Washing Feet up to Ankles & Toe Khilal (4th Farz)",
              "ধাপ ৭: টাখনুসহ উভয় পা ধোয়া ও আঙুল খিলাল (অজুর ৪র্থ ফরজ)",
              "الخطوة ٧: غسل الرجلين مع الكعبين (الفرض الرابع)"
            ),
            detail = NamazLocalizedText(
              en = "Mandatory (Farz): Wash both feet up to and including the ankle bones 3 times starting with the right foot then the left foot, performing khilal between toes (using the left pinky finger, Sunnah).",
              bn = "অবশ্য পালনীয় (ফরজ): প্রথমে ডান পা এবং পরে বাম পা টাখনু (গোড়ালির উঁচু হাড়) সহ ৩ বার ধৌত করুন। পায়ের আঙুলের ফাঁকগুলো বাম হাতের কনিষ্ঠা দিয়ে খিলাল করা সুন্নাত।",
              ar = "فرض واجب: غسل الرجل اليمنى ثم اليسرى مع الكعبين ثلاثاً مع تخليل الأصابع بخنصر اليسرى."
            ),
            isHighlight = true,
            badge = NamazLocalizedText("Farz", "ফরজ", "فرض")
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Pre-Wudhu Dua (Opening)", "অজুর শুরুর দোয়া (সুন্নাত)", "دعاء بدء الوضوء"),
            arabicText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
            pronunciationBn = "বিসমিল্লাহির রাহমানির রাহীম",
            meaningBn = "পরম করুণাময় অসীম দয়ালু আল্লাহর নামে শুরু করছি।",
            meaningEn = "In the name of Allah, the Most Gracious, the Most Merciful.",
            meaningAr = "أبدأ باسم الله الرحمن الرحيم طلباً للبركة والطهارة."
          ),
          NamazArabicBlock(
            label = NamazLocalizedText("Post-Wudhu Dua (Testimony of Faith)", "অজুর শেষের দোয়া (কালিমায়ে শাহাদাত)", "دعاء الفراغ من الوضوء (الشهادتان)"),
            arabicText = "أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
            pronunciationBn = "আশহাদু আল লা ইলাহা ইল্লাল্লাহু ওয়াহদাহু লা শারিকা লাহু, ওয়া আশহাদু আন্না মুহাম্মাদান আবদুহু ওয়া রাসুলুহ।",
            meaningBn = "আমি সাক্ষ্য দিচ্ছি যে, আল্লাহ ব্যতীত আর কোনো উপাস্য নেই, তিনি এক ও অদ্বিতীয়, তাঁর কোনো শরিক নেই; এবং আমি আরও সাক্ষ্য দিচ্ছি যে, হযরত মুহাম্মদ (সা.) তাঁর বান্দা ও রাসূল। (বাহ্যিক পবিত্রতার পর তাওহীদ ও রিসালাতের এ সাক্ষ্য অন্তরের ঈমানকে নবায়ন করে এবং জান্নাতের ৮টি দরজা উন্মুক্ত হওয়ার সুসংবাদ বয়ে আনে)।",
            meaningEn = "I bear witness that there is no deity worthy of worship except Allah alone, without any partner, and I bear witness that Muhammad is His servant and Messenger. Reciting this testimony after physical purification renews Tawhid & Risalah and opens the eight gates of Paradise.",
            meaningAr = "تجديد التوحيد والإيمان بالرسالة عقب الطهارة البدنية؛ من قالها بعد إسباغ الوضوء فُتحت له أبواب الجنة الثمانية."
          )
        )
      ),
      NamazSubSection(
        id = "pobitrota_ghusl_tayammum",
        categoryId = "cat_pobitrota",
        title = NamazLocalizedText(
          en = "Ghusl (Bath) & Tayammum (Dry Ablution)",
          bn = "ফরজ গোসল ও তায়াম্মুমের নিয়ম",
          ar = "أحكام الغسل والتيمم عند العذر"
        ),
        subtitle = NamazLocalizedText(
          en = "3 Farz of Ghusl and valid cases for Tayammum",
          bn = "গোসলের ৩ ফরজ ও পানির অভাবে/অসুস্থতায় তায়াম্মুম",
          ar = "فرائض الغسل الثلاثة وصفة التيمم"
        ),
        iconEmoji = "🌿",
        summary = NamazLocalizedText(
          en = "Ghusl requires 3 Farz acts: rinsing mouth thoroughly, cleaning inner nose, and pouring water over the entire body without leaving a hair's breadth dry. When water is unavailable or harmful, perform Tayammum.",
          bn = "বড় অপবিত্রতা থেকে পবিত্র হতে ফরজ গোসল আবশ্যক। আর শরিয়তসম্মত ওজরে পানি না পাওয়া গেলে বা পানি ব্যবহারে রোগ বৃদ্ধির আশঙ্কা থাকলে পবিত্র মাটি বা ধূলাবালিযুক্ত বস্তু দিয়ে তায়াম্মুম করে নামাজ আদায় করা যায়।",
          ar = "يجب الغسل من الحدث الأكبر بثلاثة فرائض: المضمضة والاستنشاق وتعميم البدن بالماء، ويُشرع التيمم عند فقد الماء أو الضرر."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("3 Farz Acts of Ghusl", "গোসলের ৩টি ফরজ", "فرائض الغسل الثلاثة"),
            detail = NamazLocalizedText(
              en = "1. Rinse the mouth thoroughly (Madmadah) • 2. Rinse the nostrils up to the soft bone (Istinshaq) • 3. Pour water over the entire body from crown to soles so not a hair's space remains dry.",
              bn = "১. গড়গড়াসহ ভালোভাবে কুলি করা • ২. নাকের নরম হাড় পর্যন্ত পানি পৌঁছানো • ৩. মাথার তালু থেকে পায়ের তলা পর্যন্ত সমস্ত শরীর এমনভাবে ধৌত করা যেন চুল পরিমাণ জায়গাও শুকনো না থাকে।",
              ar = "١. المضمضة ٢. الاستنشاق ٣. تعميم سائر البدن بالماء من غير حائل."
            ),
            isHighlight = true,
            badge = NamazLocalizedText("3 Farz", "৩ ফরজ", "٣ فرائض")
          ),
          NamazRulePoint(
            title = NamazLocalizedText("Valid Conditions & 3 Farz of Tayammum", "তায়াম্মুম আদায়ের নিয়ম (৩ ফরজ)", "كيفية التيمم وفرائضه الثلاثة"),
            detail = NamazLocalizedText(
              en = "Valid only when clean water is unavailable (beyond ~1.6 km) or water harms health:\n1. Make heart Niyyah for purification.\n2. Strike both palms lightly on clean earth/sand/stone/clay, shake off excess, and wipe the entire face once.\n3. Strike palms again and wipe right arm then left arm up to and including the elbows.",
              bn = "শরিয়তসম্মত ওজরে পানি না পাওয়া গেলে বা পানি ব্যবহারে রোগ বৃদ্ধির আশঙ্কা থাকলে:\n১. পবিত্রতার নিয়ত করা।\n২. পবিত্র মাটি, বালি, পাথর বা চুন-ইটের ওপর দু'হাত মেরে অতিরিক্ত ধূলা ঝেড়ে পুরো মুখ একবার মাসেহ করা।\n৩. আবার দু'হাত মেরে প্রথমে ডান হাত ও পরে বাম হাত কনুইসহ ভালোভাবে মাসেহ করা।",
              ar = "يُشرع عند فقد الماء أو الضرر: ١. النية ٢. ضرب الصعيد الطاهر ومسح الوجه مرة ٣. الضرب ثانية ومسح اليدين إلى المرفقين."
            ),
            isHighlight = true,
            badge = NamazLocalizedText("3 Farz", "৩ ফরজ", "٣ فرائض")
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Intention (Niyyah) for Farz Ghusl", "ফরজ গোসলের নিয়ত", "نية الغسل الواجب"),
            arabicText = "بِسْمِ اللَّهِ • نَوَيْتُ الْغُسْلَ لِرَفْعِ الْحَدَثِ الْأَكْبَرِ",
            pronunciationBn = "বিসমিল্লাহ • নাওয়াইতুল গুসলা লিরাফইল হাদাসিল আকবার।",
            meaningBn = "আল্লাহর নামে বড় অপবিত্রতা দূর করে পবিত্রতা অর্জনের জন্য ফরজ গোসলের নিয়ত করছি।",
            meaningEn = "In the name of Allah; I intend ritual bath (Ghusl) to remove major impurity.",
            meaningAr = "بسم الله نويت الغسل لرفع الحدث الأكبر."
          ),
          NamazArabicBlock(
            label = NamazLocalizedText("Intention (Niyyah) for Tayammum", "তায়াম্মুমের নিয়ত", "نية التيمم"),
            arabicText = "بِسْمِ اللَّهِ • نَوَيْتُ التَّيَمُّمَ لِاسْتِبَاحَةِ الصَّلَاةِ",
            pronunciationBn = "বিসমিল্লাহ • নাওয়াইতুত তায়াম্মুমা লিস্তিবাহাতিস সালাহ।",
            meaningBn = "আল্লাহর নামে নামাজ আদায় বৈধ করার উদ্দেশ্যে তায়াম্মুমের নিয়ত করছি।",
            meaningEn = "In the name of Allah; I intend Tayammum to purify myself for Salah.",
            meaningAr = "بسم الله نويت التيمم لأداء الصلاة."
          )
        )
      )
    )
  )

  val fourRakatFarzBeginnerSubSection = NamazSubSection(
    id = "beginner_four_rakat",
    categoryId = "cat_beginner",
    title = NamazLocalizedText(
      en = "4-Rakat Farz Step-by-Step & Alternatives",
      bn = "৪ রাকাত ফরজের পূর্ণ বিবরণ ও সহজ বিকল্প",
      ar = "صفة صلاة الفرض الرباعية خطوة بخطوة"
    ),
    subtitle = NamazLocalizedText(
      en = "Preparation, Tahreema, Rakats 1–4, Final Sitting, Taslim & easy alternatives",
      bn = "প্রস্তুতি, তাহরীমা, ১ম–৪র্থ রাকাত, শেষ বৈঠক, সালাম ও সহজ বিকল্প",
      ar = "الاستعداد والتكبير والركعات الأربع والتشهد والتسليم مع البدائل الميسرة"
    ),
    iconEmoji = "📘",
    badge = null,
    showStepByStepLink = false,
    showRakatTableLink = false,
    summary = NamazLocalizedText(
      en = "Complete beginner walkthrough for a 4-rakat Farz prayer (Dhuhr, Asr, Isha) from Preparation and Takbir-e-Tahrima through all four Rakats, Jalsah dua, Final Sitting, and Taslim — plus easy alternatives while memorizing Arabic verses.",
      bn = "নতুনদের জন্য যোহর, আসর ও ইশার ৪ রাকাত ফরজ নামাজের সম্পূর্ণ ধারাবাহিক নির্দেশিকা: প্রস্তুতি ও নিয়ত থেকে শুরু করে তাকবীরে তাহরীমা, ১ম থেকে ৪র্থ রাকাত (রুকু, সিজদা ও মাঝের জলসার দোয়াসহ), শেষ বৈঠক ও সালাম — সাথে মুখস্থ না হওয়া পর্যন্ত সহজ বিকল্প পদ্ধতি।",
      ar = "دليل تفصيلي للمبتدئين لصلاة الفرض الرباعية من النية والتكبير إلى الركعات الأربع فالقعدة الأخيرة والتسليم، مع بدائل ميسرة."
    ),
    rulePoints = listOf(
      NamazRulePoint(
        title = NamazLocalizedText(
          "1. Preparation & Inner Niyyah",
          "১. প্রস্তুতি ও নিয়ত",
          "١. الاستعداد والنية"
        ),
        detail = NamazLocalizedText(
          en = "• Purity: Perform proper Wudu (or Ghusl if needed) and ensure clothes and prayer mat are clean.\n• Qibla Direction: Stand facing the Qiblah calmly.\n• Niyyah: Make a firm inner resolve in the heart for the 4-rakat Farz prayer (no loud verbal recitation required).",
          bn = "• পবিত্রতা: অজু (বা প্রয়োজনে গোসল) সম্পন্ন করে পবিত্র পোশাক ও জায়নামাজে দাঁড়ান।\n• কিবলামুখী হওয়া: কিবলার (কাবা শরীফের) দিকে মুখ করে স্থির হন।\n• নিয়ত: মুখে উচ্চস্বরে উচ্চারণ না করে অন্তরে দৃঢ় সংকল্প করুন যে আপনি নির্দিষ্ট ওয়াক্তের ৪ রাকাত ফরজ নামাজ আল্লাহর সন্তুষ্টির জন্য আদায় করছেন।",
          ar = "• الطهارة (الوضوء/الغسل وطهارة الثوب) • استقبال القبلة • النية القلبية الجازمة دون اشتراط التلفظ."
        ),
        isHighlight = true,
        badge = NamazLocalizedText("Preparation", "প্রস্তুতি", "الاستعداد")
      ),
      NamazRulePoint(
        title = NamazLocalizedText(
          "2. Opening, Takbir-e-Tahrima & Sana",
          "২. তাকবীরে তাহরীমা, হাত বাঁধা, ছানা ও তাসমিয়া",
          "٢. تكبيرة الإحرام والاستفتاح"
        ),
        detail = NamazLocalizedText(
          en = "• Takbir: Raise both hands up to earlobes (men) or shoulders (women) saying 'Allahu Akbar'.\n• Hand Placement: Fold right hand over left (below the navel for men, on the chest for women).\n• Sana: Recite 'Subhanaka Allahumma wa bihamdika...' silently.\n• Ta'awudh & Tasmiya: Recite 'A'udhu billahi minash-shaitanir rajim' and 'Bismillahir Rahmanir Rahim'.",
          bn = "• তাকবীরে তাহরীমা: 'আল্লাহু আকবার' বলে দুই হাত কান পর্যন্ত (মহিলারা কাঁধ পর্যন্ত) উঠান।\n• হাত বাঁধা: ডান হাত বাম হাতের ওপর রেখে নাভির নিচে (মহিলারা বুকের ওপর) বাঁধুন।\n• ছানা: চুপে চুপে 'সুবহানাকাল্লাহুম্মা ওয়া বিহামদিকা...' পাঠ করুন।\n• তাআউয ও তাসমিয়া: 'আউজু বিল্লাহি মিনাশ শাইতানির রাজীম' ও 'বিসমিল্লাহির রাহমানির রাহীম' পড়ুন।",
          ar = "• التكبير ورفع اليدين • وضع اليمنى على اليسرى تحت السرة (وللنساء على الصدر) • دعاء الاستفتاح ثم التعوذ والبسملة."
        ),
        badge = NamazLocalizedText("Opening", "শুরু", "الافتتاح")
      ),
      NamazRulePoint(
        title = NamazLocalizedText(
          "3. 1st Rakat (Fatiha, Al-Ikhlas, Ruku, Jalsah & 2 Sujood)",
          "৩. ১ম রাকাত: ফাতিহা, সূরা ইখলাস, রুকু ও দুই সিজদা",
          "٣. الركعة الأولى كاملة"
        ),
        detail = NamazLocalizedText(
          en = "• Surah Al-Fatiha ('Alhamdulillahi Rabbil alamin...') + Short Surah Al-Ikhlas ('Bismillahir Rahmanir Rahim. Qul huwallahu ahad...').\n• Ruku: Say 'Allahu Akbar' and bow down with flat back; say 'Subhana Rabbiyal Azim' (at least 3x).\n• Rising (Qawmah): Rise straight saying 'Sami'allahu liman hamidah', then 'Rabbana lakal hamd'.\n• Sujood 1: Say 'Allahu Akbar' and prostrate (knees, hands, nose, forehead on mat, faceless posture aligned); say 'Subhana Rabbiyal A'la' (at least 3x).\n• Jalsah (Between Sujood): Sit straight briefly and say 'Allahummaghfir li, warhamni, wa afini, wahdini, wajburni, warzuqni'.\n• Sujood 2: Perform the second prostration saying 'Subhana Rabbiyal A'la' (at least 3x).",
          bn = "• কেরাত: সূরা ফাতিহা ('আলহামদু লিল্লাহি রাব্বিল আলামীন...') ও একটি ছোট সূরা যেমন সূরা ইখলাস ('বিসমিল্লাহ... কুল হুওয়াল্লাহু আহাদ...') পড়ুন।\n• রুকু: 'আল্লাহু আকবার' বলে ঝুঁকে পিঠ সোজা রেখে হাঁটু ধরে 'সুবহানা রাব্বিয়াল আজীম' (কমপক্ষে ৩ বার) পড়ুন।\n• রুকু থেকে ওঠা: 'সামিআল্লাহু লিমান হামিদাহ' বলে সোজা দাঁড়িয়ে 'রাব্বানা লাকাল হামদ' বলুন।\n• ১ম সিজদা: 'আল্লাহু আকবার' বলে (হাঁটু, দুই হাত, নাক ও কপাল মাটিতে রেখে) 'সুবহানা রাব্বিয়াল আ'লা' (কমপক্ষে ৩ বার) পড়ুন।\n• দুই সিজদার মাঝের বৈঠক (জলসা): সোজা হয়ে বসে পড়ুন—'আল্লাহুম্মাগফির লী ওয়ারহামনী ওয়া আফিনী ওয়াহদিনী ওয়াজবুরনী ওয়ারযুক্বনী'।\n• ২য় সিজদা: পুনরায় 'সুবহানা রাব্বিয়াল আ'লা' (কমপক্ষে ৩ বার) বলে দ্বিতীয় সিজদা করুন।",
          ar = "• الفاتحة وسورة الإخلاص • الركوع (سبحان ربي العظيم ٣ مرات) • الرفع (سمع الله لمن حمده، ربنا لك الحمد) • السجود الأول (سبحان ربي الأعلى ٣ مرات) • الجلسة بين السجدتين (اللهم اغفر لي وارحمني وعافني واهدني واجبرني وارزقني) • السجود الثاني."
        ),
        isHighlight = true,
        badge = NamazLocalizedText("Rakat 1", "১ম রাকাত", "الركعة ١")
      ),
      NamazRulePoint(
        title = NamazLocalizedText(
          "4. 2nd Rakat (Al-Kawthar) & First Tashahhud Sitting",
          "৪. ২য় রাকাত: ফাতিহা, সূরা কাউসার ও প্রথম বৈঠক",
          "٤. الركعة الثانية والتشهد الأول"
        ),
        detail = NamazLocalizedText(
          en = "• Stand up saying 'Allahu Akbar', recite Ta'awudh/Bismillah silently, Surah Al-Fatiha, and Short Surah Al-Kawthar ('Bismillahir Rahmanir Rahim. Inna a'tainaka al-kawthar...').\n• Ruku & Sujood: Perform Ruku, rising (Qawmah), 1st Sujood, Jalsah with dua, and 2nd Sujood identically to Rakat 1.\n• First Tashahhud Sitting: Sit calmly on the left foot with the right foot upright facing Qibla, and recite At-Tahiyyat ('At-tahiyyatul lillahi was-salawatu wat-tayyibat...') ONLY.",
          bn = "• ২য় রাকাতের শুরু: 'আল্লাহু আকবার' বলে দাঁড়িয়ে আউজু-বিসমিল্লাহসহ সূরা ফাতিহা এবং সূরা কাউসার ('বিসমিল্লাহ... ইন্না আ'ত্বাইনাকাল কাউসার...') পড়ুন।\n• রুকু ও সিজদা: ১ম রাকাতের মতোই রুকু, সোজা হয়ে দাঁড়ানো, ১ম সিজদা, জলসার দোয়া এবং ২য় সিজদা পূর্ণ করুন।\n• প্রথম বৈঠক (তাশাহহুদ): বাম পায়ের ওপর বসে ডান পা খাড়া রেখে শুধু 'আত্তাহিয়্যাতু লিল্লাহি ওয়াস সালাওয়াতু ওয়াত ত্বায়্যিবাত...' পাঠ করুন।",
          ar = "• القيام للثانية وقراءة الفاتحة وسورة الكوثر • إتمام الركوع والسجدتين مع الجلسة بينهما كما في الأولى • الجلوس على القدم اليسرى ونصب اليمنى وقراءة التشهد الأول فقط."
        ),
        badge = NamazLocalizedText("Rakat 2", "২য় রাকাত", "الركعة ٢")
      ),
      NamazRulePoint(
        title = NamazLocalizedText(
          "5. 3rd Rakat (Fatiha Only, Ruku, Jalsah & 2 Sujood)",
          "৫. ৩য় রাকাত: শুধু সূরা ফাতিহা, রুকু ও দুই সিজদা",
          "٥. الركعة الثالثة (الفاتحة فقط)"
        ),
        detail = NamazLocalizedText(
          en = "• Stand up saying 'Allahu Akbar' after First Tashahhud.\n• Rule: In the 3rd rakat of a 4-rakat Farz prayer, recite Bismillah and ONLY Surah Al-Fatiha silently (NO short surah needed).\n• Ruku & Sujood: Perform Ruku ('Subhana Rabbiyal Azim' 3x), rising ('Sami'allahu liman hamidah / Rabbana lakal hamd'), 1st Sujood ('Subhana Rabbiyal A'la' 3x), Jalsah with dua ('Allahummaghfir li, warhamni...'), and 2nd Sujood ('Subhana Rabbiyal A'la' 3x).",
          bn = "• দাঁড়ানো: আত্তাহিয়্যাতু শেষে 'আল্লাহু আকবার' বলে ৩য় রাকাতের জন্য দাঁড়ান।\n• কেরাতের নিয়ম: ফরজের ৩য় রাকাতে বিসমিল্লাহর পর শুধু সূরা ফাতিহা পড়বেন (অন্য কোনো ছোট সূরা মেলাতে হবে না)।\n• রুকু ও সিজদা: একই নিয়মে রুকু, রুকু থেকে উঠে দাঁড়ানো, ১ম সিজদা, জলসার দোয়া ('আল্লাহুম্মাগফির লী...') ও ২য় সিজদা পরিপূর্ণভাবে আদায় করুন।",
          ar = "• القيام بعد التشهد • القاعدة: الفاتحة وحدها سراً بدون سورة • إتمام الركوع والرفع والسجدتين مع الدعاء في الجلسة بينهما."
        ),
        isHighlight = true,
        badge = NamazLocalizedText("Rakat 3", "৩য় রাকাত", "الركعة ٣")
      ),
      NamazRulePoint(
        title = NamazLocalizedText(
          "6. 4th Rakat (Fatiha Only, Ruku, Jalsah & 2 Sujood)",
          "৬. ৪র্থ রাকাত: শুধু সূরা ফাতিহা, রুকু ও দুই সিজদা",
          "٦. الركعة الرابعة (الفاتحة فقط)"
        ),
        detail = NamazLocalizedText(
          en = "• Stand up saying 'Allahu Akbar' for the 4th rakat.\n• Rule: Again recite Bismillah and ONLY Surah Al-Fatiha silently (NO short surah needed).\n• Ruku & Sujood: Perform full Ruku, rising, 1st Sujood, Jalsah with dua ('Allahummaghfir li, warhamni...'), and 2nd Sujood identically before sitting for the final Tashahhud.",
          bn = "• দাঁড়ানো: 'আল্লাহু আকবার' বলে ৪র্থ রাকাতের জন্য দাঁড়ান।\n• কেরাতের নিয়ম: এখানেও শুধু বিসমিল্লাহ ও সূরা ফাতিহা পড়বেন (অন্য ছোট সূরা মেলাতে হবে না)।\n• রুকু ও সিজদা: যথানিয়মে রুকু, সোজা হয়ে দাঁড়ানো, ১ম সিজদা, জলসার দোয়া ও ২য় সিজদা শেষ করে শেষ বৈঠকে বসুন।",
          ar = "• القيام للرابعة • الفاتحة فقط بدون سورة • إتمام الركوع والرفع والسجدتين مع الجلسة بينهما ثم القعدة الأخيرة."
        ),
        badge = NamazLocalizedText("Rakat 4", "৪র্থ রাকাত", "الركعة ٤")
      ),
      NamazRulePoint(
        title = NamazLocalizedText(
          "7. Final Sitting, Durood, Dua Masura & Taslim (Salam)",
          "৭. শেষ বৈঠক, তাশাহহুদ, দরূদ, দোয়া মাছুরা ও সালাম",
          "٧. القعدة الأخيرة والصلاة الإبراهيمية والدعاء والتسليم"
        ),
        detail = NamazLocalizedText(
          en = "After the 4th rakat's 2nd Sujood, sit calmly in Final Sitting (Qa'dah Akhirah):\n• Recite Tashahhud ('At-tahiyyatul lillahi...')\n• Recite Darood Ibrahim ('Allahumma salli ala Muhammadin...')\n• Recite Dua Masura ('Allahumma inni zalamtu nafsi...')\n• Taslim (Salam): Turn head to the right saying 'Assalamu alaykum wa rahmatullah', then turn head to the left saying 'Assalamu alaykum wa rahmatullah'.",
          bn = "৪র্থ রাকাতের ২য় সিজদা শেষে শেষ বৈঠকে বসে পরপর পাঠ করুন:\n• তাশাহহুদ: 'আত্তাহিয়্যাতু লিল্লাহি...'\n• দরূদে ইবরাহিম: 'আল্লাহুম্মা সাল্লি আলা মুহাম্মাদিওঁ ওয়া আলা আলি মুহাম্মাদিন...'\n• দোয়া মাছুরা: 'আল্লাহুম্মা ইন্নী জলামতু নাফসী...'\n• সালাম (তাসলীম): ডান দিকে ঘাড় ঘুরিয়ে 'আসসালামু আলাইকুম ওয়া রাহমাতুল্লাহ' এবং বাম দিকে ঘাড় ঘুরিয়ে 'আসসালামু আলাইকুম ওয়া রাহমাতুল্লাহ' বলে নামাজ শেষ করুন।",
          ar = "في القعدة الأخيرة تقرأ التحيات ثم الصلاة الإبراهيمية ثم الدعاء المأثور، ثم تسلم عن اليمين وعن الشمال (السلام عليكم ورحمة الله)."
        ),
        isHighlight = true,
        badge = NamazLocalizedText("Closing", "সমাপ্তি", "الختام")
      ),
      NamazRulePoint(
        title = NamazLocalizedText(
          "8. Easy Alternatives for Beginners Still Learning",
          "৮. বড় দোয়া মুখস্থ না থাকলে নতুনদের জন্য সহজ বিকল্প",
          "٨. بدائل ميسرة لمن لا يزال في مرحلة الحفظ"
        ),
        detail = NamazLocalizedText(
          en = "• Best option: Pray in congregation behind an Imam — listening quietly behind the Imam suffices while you continue memorizing.\n• Temporary solo alternative: While learning longer Surahs/Duas, recite 'Subhanallah, Alhamdulillah, La ilaha illallah, Allahu Akbar' 3x in place of longer recitations, say 'Subhana Rabbiyal Azim' / 'Subhana Rabbiyal A'la' (or 'Subhanallah' 3x if still new), and practice one verse or dua each week without ever pausing your daily prayers.",
          bn = "• সর্বোত্তম সহজ বিকল্প: মসজিদে ইমামের পেছনে জামাতে নামাজ আদায় করুন—হানাফি ফিকহে ইমামের কেরাতই মুক্তাদির জন্য যথেষ্ট।\n• একাকী পড়ার সাময়িক বিকল্প (যতদিন দীর্ঘ সূরা বা দোয়া মুখস্থ না হয়): দাঁড়িয়ে কেরাতের স্থানে 'সুবহানাল্লাহ, আলহামদুলিল্লাহ, লা ইলাহা ইল্লাল্লাহ, আল্লাহু আকবার' কয়েকবার পড়ুন, রুকু-সিজদায় সহজ তাসবীহ ('সুবহানাল্লাহ' ৩ বার) পড়ুন এবং ধীরে ধীরে সূরা ফাতিহা, তাশাহহুদ, দরূদ ও দোয়া মাছুরা মুখস্থ করে নিন—তবু নামাজ ছাড়বেন না।",
          ar = "• صلِّ في الجماعة خلف الإمام أو سبّح الله واحمده وهلله وكبره مؤقتاً أثناء التعلم التدريجي للسور والأدعية، وحافظ على الصلاة يومياً."
        ),
        badge = NamazLocalizedText("Easy Option", "সহজ বিকল্প", "بديل ميسر")
      )
    ),
    arabicBlocks = listOf(
      NamazArabicBlock(
        label = NamazLocalizedText("Sana, Ta'awudh & Tasmiya (Opening)", "ছানা, তাআউয ও তাসমিয়া (১ম রাকাতের শুরুতে)", "دعاء الاستفتاح والتعوذ والبسملة"),
        arabicText = "سُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، وَتَبَارَكَ اسْمُكَ، وَتَعَالَى جَدُّكَ، وَلَا إِلَهَ غَيْرُكَ • أَعُوذُ بِاللَّهِ مِنَ الشَّيْطَانِ الرَّجِيمِ • بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
        pronunciationBn = "সুবহানাকাল্লাহুম্মা ওয়া বিহামদিকা, ওয়া তাবারাকাসমুকা, ওয়া তাআলা জাদ্দুকা, ওয়া লা ইলাহা গাইরুক • আউজু বিল্লাহি মিনাশ শাইতানির রাজীম • বিসমিল্লাহির রাহমানির রাহীম।",
        meaningBn = "হে আল্লাহ! আপনার প্রশংসাসহ পবিত্রতা ঘোষণা করছি... আমি বিতাড়িত শয়তান থেকে আল্লাহর আশ্রয় চাই এবং পরম করুণাময় আল্লাহর নামে শুরু করছি।",
        meaningEn = "Glory and praise be to You, O Allah; blessed is Your name, exalted is Your majesty, and there is no deity beside You • I seek refuge in Allah from Satan • In the name of Allah, Most Gracious, Most Merciful.",
        meaningAr = "استفتاح الصلاة بالتسبيح والتعوذ والبسملة."
      ),
      NamazArabicBlock(
        label = NamazLocalizedText("Surah Al-Kawthar (2nd Rakat Short Surah)", "সূরা আল-কাউসার (২য় রাকাতে সহজ ছোট সূরা)", "سورة الكوثر (في الركعة الثانية)"),
        arabicText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ ۝ إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ ۝ فَصَلِّ لِرَبِّكَ وَانْحَرْ ۝ إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ",
        pronunciationBn = "বিসমিল্লাহির রাহমানির রাহীম। ইন্না আ'ত্বাইনাকাল কাউসার। ফাসাল্লি লিরাব্বিকা ওয়ানহার। ইন্না শানিআকা হুওয়াল আবতার।",
        meaningBn = "হে নবী! নিশ্চয়ই আমি আপনাকে কাউসার (অসংখ্য কল্যাণ ও জান্নাতের ঝরনা) দান করেছি। অতএব আপনার প্রতিপালকের উদ্দেশ্যে নামাজ পড়ুন এবং কুরবানি করুন। নিশ্চয়ই আপনার বিদ্বেষকারীই নির্বংশ।",
        meaningEn = "In the name of Allah, Most Gracious, Most Merciful. Indeed, We have granted you Al-Kawthar. So pray to your Lord and sacrifice. Indeed, your enemy is the one cut off.",
        meaningAr = "سورة قصيرة مباركة تُقرأ في الركعة الثانية بعد الفاتحة."
      ),
      NamazArabicBlock(
        label = NamazLocalizedText("Ruku, Qawmah, Sujood & Jalsah Dua", "রুকু, কওমা, সিজদা ও জলসার (দুই সিজদার মাঝের) দোয়া", "أذكار الركوع والرفع والسجود والجلسة بينهما"),
        arabicText = "سُبْحَانَ رَبِّيَ الْعَظِيمِ • سَمِعَ اللَّهُ لِمَنْ حَمِدَهُ، رَبَّنَا لَكَ الْحَمْدُ • سُبْحَانَ رَبِّيَ الْأَعْلَى • اللَّهُمَّ اغْفِرْ لِي، وَارْحَمْنِي، وَعَافِنِي، وَاهْدِنِي، وَاجْبُرْنِي، وَارْزُقْنِي",
        pronunciationBn = "রুকু: সুবহানা রাব্বিয়াল আজীম (৩ বার) • কওমা: সামিআল্লাহু লিমান হামিদাহ, রাব্বানা লাকাল হামদ • সিজদা: সুবহানা রাব্বিয়াল আ'লা (৩ বার) • জলসা: আল্লাহুম্মাগফির লী, ওয়ারহামনী, ওয়া আফিনী, ওয়াহদিনী, ওয়াজবুরনী, ওয়ারযুক্বনী।",
        meaningBn = "আমার মহান প্রতিপালক পবিত্র • আল্লাহ প্রশংসাকারীর কথা শুনেন, হে আমাদের রব সমস্ত প্রশংসা আপনারই • আমার সর্বোচ্চ প্রতিপালক পবিত্র • হে আল্লাহ! আমাকে ক্ষমা করুন, দয়া করুন, নিরাপত্তা দিন, হিদায়াত দিন, ক্ষতি পুষিয়ে দিন ও রিজিক দান করুন।",
        meaningEn = "Glory to my Lord the Most Great • Allah hears who praises Him, Our Lord to You is praise • Glory to my Lord the Most High • O Allah, forgive me, have mercy on me, grant me well-being, guide me, mend me, and provide for me.",
        meaningAr = "تسبيح الركوع والسجود والتحميد ودعاء الجلسة بين السجدتين."
      ),
      NamazArabicBlock(
        label = NamazLocalizedText("At-Tahiyyat (1st & Final Sitting Tashahhud)", "আত্তাহিয়্যাতু / তাশাহহুদ (২য় রাকাত ও শেষ বৈঠক)", "التشهد (التحيات في الجلوس الأول والأخير)"),
        arabicText = "التَّحِيَّاتُ لِلَّهِ وَالصَّلَوَاتُ وَالطَّيِّبَاتُ، السَّلَامُ عَلَيْكَ أَيُّهَا النَّبِيُّ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ، السَّلَامُ عَلَيْنَا وَعَلَى عِبَادِ اللَّهِ الصَّالِحِينَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
        pronunciationBn = "আত্তাহিয়্যাতু লিল্লাহি ওয়াস সালাওয়াতু ওয়াত ত্বায়্যিবাতু, আসসালামু আলাইকা আইয়্যুহান নাবিয়্যু ওয়া রাহমাতুল্লাহি ওয়া বারাকাতুহ, আসসালামু আলাইনা ওয়া আলা ইবাদিল্লাহিস সালিহীন, আশহাদু আল্লা ইলাহা ইল্লাল্লাহু ওয়া আশহাদু আন্না মুহাম্মাদান আবদুহু ওয়া রাসূলুহ।",
        meaningBn = "সকল মৌখিক, শারীরিক ও আর্থিক ইবাদত আল্লাহর জন্য। হে নবী! আপনার ওপর শান্তি, আল্লাহর রহমত ও বরকত বর্ষিত হোক। আমাদের ও নেক বান্দাদের ওপর শান্তি বর্ষিত হোক। আমি সাক্ষ্য দিচ্ছি আল্লাহ ছাড়া উপাস্য নেই এবং মুহাম্মদ (সা.) তাঁর বান্দা ও রাসূল।",
        meaningEn = "All greetings, prayers and pure words belong to Allah. Peace be upon you, O Prophet, and Allah's mercy and blessings. Peace be upon us and righteous servants. I bear witness there is no deity except Allah and Muhammad is His servant and Messenger.",
        meaningAr = "التشهد المبارك في القعدة الأولى والأخيرة."
      ),
      NamazArabicBlock(
        label = NamazLocalizedText("Durood Ibrahim, Dua Masura & Taslim", "দরূদে ইবরাহিম, দোয়া মাছুরা ও সালাম (শেষ বৈঠক)", "الصلاة الإبراهيمية والدعاء المأثور والتسليم"),
        arabicText = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ كَمَا صَلَّيْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ إِنَّكَ حَمِيدٌ مَجِيدٌ • اللَّهُمَّ إِنِّي ظَلَمْتُ نَفْسِي ظُلْمًا كَثِيرًا وَلَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ فَاغْفِرْ لِي مَغْفِرَةً مِنْ عِنْدِكَ وَارْحَمْنِي • السَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللَّهِ",
        pronunciationBn = "আল্লাহুম্মা সাল্লি আলা মুহাম্মাদিওঁ ওয়া আলা আলি মুহাম্মাদিন কামা সাল্লাইতা আলা ইবরাহীমা... (অতঃপর বারিক অংশ)। দোয়া মাছুরা: আল্লাহুম্মা ইন্নী জলামতু নাফসী জুলমান কাছীরান ওয়ালা ইয়াগফিরুয যুনূবা ইল্লা আনতা, ফাগফিরলী মাগফিরাতাম মিন ইনদিকা ওয়ারহামনী, ইন্নাকা আনতাল গাফূরুর রাহীম। সালাম (ডানে ও বামে): আসসালামু আলাইকুম ওয়া রাহমাতুল্লাহ।",
        meaningBn = "হে আল্লাহ! মুহাম্মদ (সা.) ও তাঁর বংশধরের ওপর রহমত বর্ষণ করুন... হে আল্লাহ! আমি নিজের ওপর অনেক জুলুম করেছি, আপনি ছাড়া ক্ষমা করার কেউ নেই; আমাকে ক্ষমা করুন ও দয়া করুন। • আপনাদের ওপর আল্লাহর শান্তি ও রহমত বর্ষিত হোক।",
        meaningEn = "O Allah, send blessings upon Muhammad and his family... O Allah, I have wronged myself greatly and none forgives sins except You, so forgive and have mercy on me. • Peace and mercy of Allah be upon you (right & left).",
        meaningAr = "الصلاة الإبراهيمية والدعاء ثم التسليم يميناً ويساراً للخروج من الصلاة."
      ),
      NamazArabicBlock(
        label = NamazLocalizedText("Beginner Temporary Dhikr Alternative", "বড় দোয়া মুখস্থ না থাকলে সহজ বিকল্প জিকির", "الذكر البديل مؤقتاً للمبتدئ"),
        arabicText = "سُبْحَانَ اللَّهِ، وَالْحَمْدُ لِلَّهِ، وَلَا إِلَهَ إِلَّا اللَّهُ، وَاللَّهُ أَكْبَرُ",
        pronunciationBn = "সুবহানাল্লাহি ওয়ালহামদু লিল্লাহি ওয়া লা ইলাহা ইল্লাল্লাহু ওয়াল্লাহু আকবার",
        meaningBn = "আল্লাহ পবিত্র, সমস্ত প্রশংসা আল্লাহর, আল্লাহ ছাড়া কোনো মাবুদ নেই, আল্লাহ সর্বশ্রেষ্ঠ। (মুখস্থ না হওয়া পর্যন্ত সাময়িক বিকল্প জিকির)",
        meaningEn = "Glory be to Allah, all praise is due to Allah, there is no deity except Allah, and Allah is the Greatest.",
        meaningAr = "تسبيح وتحميد وتهليل وتكبير يُجزئ مؤقتاً للمبتدئ العاجز عن القراءة."
      )
    )
  )
}
