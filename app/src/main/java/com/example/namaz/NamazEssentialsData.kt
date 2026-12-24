package com.example.namaz

internal object NamazEssentialsData {

  val category2Beginner = NamazCategory(
    id = "cat_beginner",
    numberBadge = "02",
    title = NamazLocalizedText(
      en = "2. Beginner's Salah Guide",
      bn = "২. নতুনদের জন্য নামাজের নিয়ম",
      ar = "٢. دليل المبتدئين للصلاة"
    ),
    subtitle = NamazLocalizedText(
      en = "Minimum essentials & 4-rakat Farz",
      bn = "ন্যূনতম জ্ঞান ও ৪ রাকাত ফরজ",
      ar = "الأساسيات وصفة الأربع ركعات"
    ),
    iconEmoji = "🌱",
    accentColorHex = 0xFF047857L,
    subSections = listOf(
      NamazSubSection(
        id = "beginner_essentials",
        categoryId = "cat_beginner",
        title = NamazLocalizedText(
          en = "Minimum Knowledge to Start Praying",
          bn = "নামাজ শুরুর ন্যূনতম আবশ্যক শিক্ষা",
          ar = "الأساسيات اللازمة للبدء في الصلاة"
        ),
        subtitle = NamazLocalizedText(
          en = "Purity & clothes, Qiblah direction, Surah Al-Fatihah + short Surah & 4 postures",
          bn = "পবিত্রতা ও পোশাক, কিবলার ধারণা, সূরা ফাতিহা-ছোট সূরা ও ৪ মূল ভঙ্গি",
          ar = "الطهارة واللباس والقبلة والفاتحة وسورة قصيرة وهيئات الصلاة الأربع"
        ),
        iconEmoji = "🕌",
        badge = null,
        showStepByStepLink = false,
        showRakatTableLink = false,
        summary = NamazLocalizedText(
          en = "Starting daily Salah requires just four essentials: being physically pure with clean modest clothing, facing the Qiblah, learning Surah Al-Fatihah alongside one short Surah, and recognizing the four basic postures of prayer.",
          bn = "নতুন অবস্থায় নামাজ শুরু করার জন্য কেবল চারটি মৌলিক বিষয়ে ধারণা থাকাই যথেষ্ট: শরীর-পোশাকের পবিত্রতা, কিবলার দিক চেনা, সূরা ফাতিহা ও অন্তত একটি ছোট সূরা শেখা এবং দাঁড়ানো, রুকু, সিজদা ও বৈঠকের সাধারণ ভঙ্গি জানা।",
          ar = "لبدء الصلاة للمبتدئ أربع ركائز أساسية: طهارة البدن والثوب، استقبال القبلة، تعلم الفاتحة وسورة قصيرة، ومعرفة هيئات القيام والركوع والسجود والجلوس."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText(
              "1. Basic Purification & Clothing Rules",
              "১. পবিত্রতা ও পোশাকের ন্যূনতম নিয়ম",
              "١. أساسيات الطهارة واللباس"
            ),
            detail = NamazLocalizedText(
              en = "Perform proper Wudu before praying and ensure body, clothes, and the prayer mat are clean from impurities. Cover Awrah respectfully (men: navel to below knees with shoulders covered; women: entire body except face, hands & feet).",
              bn = "নামাজের আগে পরিপূর্ণ অজু করুন এবং শরীর, পোশাক ও জায়নামাজ সকল নাপাকি থেকে পবিত্র রাখুন। সতর ঢেকে শালীন পোশাক পরুন (পুরুষের নাভি থেকে হাঁটুর নিচসহ কাঁধ ঢাকা এবং মহিলাদের মুখমণ্ডল, হাতের কবজি ও পায়ের পাতা ছাড়া সম্পূর্ণ শরীর ঢাকা)।",
              ar = "توضأ قبل الصلاة وتأكد من نظافة البدن والثوب ومكان الصلاة، مع ستر العورة الشرعية بلباس محتشم نظيف."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "2. Qiblah Direction Concept",
              "২. কিবলার দিক (কাবামুখী হওয়া)",
              "٢. مفهوم استقبال القبلة"
            ),
            detail = NamazLocalizedText(
              en = "Muslims everywhere face the Holy Ka'bah in Makkah (the Qiblah) during Salah. You can verify the exact Qiblah bearing before starting using the built-in Qiblah Compass in the app or a trusted mosque/local bearing.",
              bn = "পৃথিবীর যেকোনো প্রান্ত থেকেই মক্কা শরীফের পবিত্র কাবার দিকে মুখ করে নামাজ আদায় করতে হয়—একে কিবলা বলে। নামাজের আগে অ্যাপের কিবলা কম্পাস বা স্থানীয় মসজিদের দিক দেখে নিশ্চিত হোন।",
              ar = "يتوجه المسلم في صلاته نحو الكعبة المشرفة بمكة المكرمة (القبلة)، ويمكن تحديدها بدقة عبر بوصلة القبلة في التطبيق."
            )
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "3. Memorizing Surah Al-Fatihah & One Short Surah",
              "৩. সূরা ফাতিহা ও একটি ছোট সূরা শিক্ষা",
              "٣. تعلم الفاتحة وسورة قصيرة"
            ),
            detail = NamazLocalizedText(
              en = "Begin by gradually memorizing Surah Al-Fatihah and a short, easy Surah such as Surah Al-Ikhlas (below) with clear pronunciation and meaning.",
              bn = "শুরুতেই ধীরে ধীরে সূরা আল-ফাতিহা এবং সহজ ছোট একটি সূরা—যেমন সূরা আল-ইখলাস—বিশুদ্ধ উচ্চারণ ও অর্থসহ মুখস্থ করে নিন।",
              ar = "ابدأ بحفظ سورة الفاتحة ثم سورة قصيرة سهلة مثل سورة الإخلاص بنطق سليم وتدبر لمعانيها."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText(
              "4. Brief Overview of the 4 Core Postures",
              "৪. দাঁড়ানো, রুকু, সিজদা ও বৈঠকের সংক্ষিপ্ত পরিচিতি",
              "٤. لمحة موجزة عن الهيئات الأربع"
            ),
            detail = NamazLocalizedText(
              en = "• Standing (Qiyam): Stand upright facing Qiblah calmly with eyes toward the prostration spot.\n• Bowing (Ruku): Bend at the waist with back flat and hands resting firmly on the knees.\n• Prostrating (Sajdah): Place forehead, nose, palms, knees, and toes gently onto the mat (faceless alignment).\n• Sitting (Qadah): Sit calmly resting back on the left foot while keeping the right foot upright.",
              bn = "• দাঁড়ানো (কিয়াম): কিবলামুখী হয়ে স্থিরভাবে দাঁড়িয়ে সিজদার স্থানে দৃষ্টি রাখা।\n• ঝুঁকে রুকু করা: কোমর থেকে ঝুঁকে পিঠ সোজা রেখে দুই হাতে হাঁটু ধরা।\n• সিজদা করা: কপাল, নাক, দুই হাতের তালু, দুই হাঁটু ও পায়ের আঙুল জমিনে স্থাপন করা [চেহারাবিহীন পরিচ্ছন্ন ভঙ্গি]।\n• বৈঠক (কাদাহ): বাম পা বিছিয়ে তার ওপর বসে ডান পা খাড়া রেখে প্রশান্তি অবলম্বন করা।",
              ar = "• القيام: الوقوف باعتدال نحو القبلة • الركوع: الانحناء باستواء الظهر • السجود: وضع الجبهة والأنف والكفين والركبتين والقدمين • الجلوس: الاطمئنان بين السجدتين وفي التشهد."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Surah Al-Fatihah (Essential Opening Chapter)", "সূরা আল-ফাতিহা (প্রতি রাকাতে পাঠ্য)", "سورة الفاتحة"),
            arabicText = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ ۝ الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ ۝ الرَّحْمَٰنِ الرَّحِيمِ ۝ مَالِكِ يَوْمِ الدِّينِ ۝ إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ ۝ اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ ۝ صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ",
            pronunciationBn = "বিসমিল্লাহির রাহমানির রাহীম। আলহামদু লিল্লাহি রাব্বিল আলামীন। আর-রাহমানির রাহীম। মালিকি ইয়াওমিদ্দীন। ইয়্যাকা নাবুদু ওয়া ইয়্যাকা নাসতাঈন। ইহদিনাস সিরাতাল মুস্তাকীম। সিরাতাল্লাযীনা আনআমতা আলাইহিম, গাইরিল মাগদূবি আলাইহিম ওয়ালাদ-দ্বাল্লীন। (আমীন)",
            meaningBn = "পরম করুণাময় অসীম দয়ালু আল্লাহর নামে। সমস্ত প্রশংসা জগতসমূহের প্রতিপালক আল্লাহর জন্য; যিনি পরম দয়ালু ও বিচার দিনের মালিক। আমরা কেবল আপনারই ইবাদত করি এবং আপনারই সাহায্য চাই। আমাদের সরল সঠিক পথ দেখান—তাদের পথ যাদের আপনি অনুগ্রহ করেছেন; অভিশপ্ত বা পথভ্রষ্টদের পথ নয়।",
            meaningEn = "In the name of Allah, the Most Gracious, the Most Merciful. All praise is due to Allah, Lord of all worlds, the Entirely Merciful, Sovereign of the Day of Recompense. You alone we worship and You alone we ask for help. Guide us to the straight path.",
            meaningAr = "أم القرآن وأعظم سورة فيه، تُفتتح بها القراءة في كل ركعة."
          ),
          NamazArabicBlock(
            label = NamazLocalizedText("Surah Al-Ikhlas (Easy Short Surah)", "সূরা আল-ইখলাস (সহজ ছোট সূরা)", "سورة الإخلاص (سورة قصيرة ميسرة)"),
            arabicText = "قُلْ هُوَ اللَّهُ أَحَدٌ ۝ اللَّهُ الصَّمَدُ ۝ لَمْ يَلِدْ وَلَمْ يُولَدْ ۝ وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ",
            pronunciationBn = "কুল হুওয়াল্লাহু আহাদ। আল্লাহুস সামাদ। লাম ইয়ালিদ ওয়া লাম ইউলাদ। ওয়া লাম ইয়াকুল্লাহু কুফুওয়ান আহাদ।",
            meaningBn = "বলুন, তিনি আল্লাহ, এক ও অদ্বিতীয়। আল্লাহ অমুখাপেক্ষী। তিনি কাউকে জন্ম দেননি এবং তাঁকেও জন্ম দেওয়া হয়নি। আর তাঁর সমকক্ষ কেউ নেই।",
            meaningEn = "Say, He is Allah, the One. Allah, the Eternal Refuge. He neither begets nor is born, nor is there to Him any equivalent.",
            meaningAr = "إثبات وحدانية الله وتنزيهه عن الولد والشريك والمثيل."
          )
        )
      ),
      NamazPobitrotaData.fourRakatFarzBeginnerSubSection
    )
  )

  val category6FarzWajib = NamazCategory(
    id = "cat_farz_wajib",
    numberBadge = "06",
    title = NamazLocalizedText(
      en = "6. Farz & Wajib of Salah",
      bn = "৬. নামাজের ফরজ ও ওয়াজিব",
      ar = "٦. فرائض الصلاة وواجباتها"
    ),
    subtitle = NamazLocalizedText(
      en = "14 Farz, Wajib & Sujood as-Sahw",
      bn = "১৪ ফরজ, ওয়াজিব ও সাহু সিজদা",
      ar = "١٤ فرضاً والواجبات وسجود السهو"
    ),
    iconEmoji = "⚖️",
    accentColorHex = 0xFF0F766EL,
    subSections = listOf(
      NamazSubSection(
        id = "pillars_farz",
        categoryId = "cat_farz_wajib",
        title = NamazLocalizedText("Farz (Shurut & Arkan)", "নামাজের ফরজসমূহ (আহকাম ও আরকান)", "شروط الصلاة وأركانها"),
        subtitle = NamazLocalizedText("7 external conditions & 7 internal pillars", "বাইরের ৭ আহকাম ও ভেতরের ৭ আরকান", "٧ شروط قبلها و٧ أركان داخلها"),
        iconEmoji = "🏛️",
        summary = NamazLocalizedText(
          en = "Missing any Farz condition (Ahkam) or internal pillar (Arkan) deliberately or forgetfully renders Salah invalid and requires repeating the prayer.",
          bn = "নামাজের ফরজ দুটি অংশে বিভক্ত: বাইরের ৭টি (আহকাম) এবং ভেতরের ৭টি (আরকান)। কোনো একটি ফরজ ছুটে গেলে নামাজ আদায় হয় না, পুনরায় পড়তে হয়।",
          ar = "تنقسم فرائض الصلاة إلى شروط خارجها وأركان داخلها؛ وترك أي ركن عمداً أو سهواً يبطل الصلاة إن لم يُستدرك."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("7 Preconditions (Ahkam / Shurut)", "নামাজের বাইরের ৭ ফরজ (আহকাম)", "الشروط السبعة لصحة الصلاة"),
            detail = NamazLocalizedText(
              en = "1. Clean body • 2. Clean clothes • 3. Clean place • 4. Covering Awrah • 5. Facing Qiblah • 6. Valid prayer time • 7. Sincere intention (Niyyah).",
              bn = "১. শরীর পাক • ২. কাপড় পাক • ৩. নামাজের জায়গা পাক • ৪. সতর ঢাকা • ৫. কিবলামুখী হওয়া • ৬. ওয়াক্ত মতো পড়া • ৭. নামাজের নিয়ত করা।",
              ar = "١. طهارة البدن • ٢. طهارة الثوب • ٣. طهارة المكان • ٤. ستر العورة • ٥. استقبال القبلة • ٦. دخول الوقت • ٧. النية."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("7 Internal Pillars (Arkan)", "নামাজের ভেতরের ৭ ফরজ (আরকান)", "الأركان السبعة داخل الصلاة"),
            detail = NamazLocalizedText(
              en = "1. Takbeer Tahrimah • 2. Qiyam (standing if able) • 3. Qira'at (Quran recitation) • 4. Ruku • 5. Both Sujood • 6. Final sitting (Qa'dah Akhirah) • 7. Exiting by one's action (Salam).",
              bn = "১. তাকবীরে তাহরীমা বলা • ২. দাঁড়িয়ে নামাজ পড়া (সক্ষম হলে) • ৩. কেরাত পড়া • ৪. রুকু করা • ৫. দুই সিজদা করা • ৬. শেষ বৈঠকে বসা • ৭. সালাম বা নিজ ইচ্ছায় নামাজ থেকে বের হওয়া।",
              ar = "١. تكبيرة الإحرام • ٢. القيام للقادر • ٣. القراءة • ٤. الركوع • ٥. السجود • ٦. القعدة الأخيرة • ٧. الخروج بصنعه (التسليم)."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Subhana Rabbiyal Azeem (Ruku)", "রুকুর তাসবীহ", "تسبيح الركوع"),
            arabicText = "سُبْحَانَ رَبِّيَ الْعَظِيمِ",
            pronunciationBn = "সুবহানা রাব্বিয়াল আজীম",
            meaningBn = "আমি আমার মহান প্রতিপালকের পবিত্রতা ঘোষণা করছি।",
            meaningEn = "Glory be to my Lord, the Most Great.",
            meaningAr = "تنزيه الله العظيم عن كل نقص."
          ),
          NamazArabicBlock(
            label = NamazLocalizedText("Subhana Rabbiyal A'la (Sujood)", "সিজদার তাসবীহ", "تسبيح السجود"),
            arabicText = "سُبْحَانَ رَبِّيَ الْأَعْلَى",
            pronunciationBn = "সুবহানা রাব্বিয়াল আ'লা",
            meaningBn = "আমি আমার সর্বোচ্চ প্রতিপালকের পবিত্রতা বর্ণনা করছি।",
            meaningEn = "Glory be to my Lord, the Most High.",
            meaningAr = "تنزيه الله الأعلى سبحانه."
          )
        )
      ),
      NamazSubSection(
        id = "pillars_wajib",
        categoryId = "cat_farz_wajib",
        title = NamazLocalizedText("Wajibs & Sujood as-Sahw", "ওয়াজিবসমূহ ও সাহু সিজদা", "الواجبات وسجود السهو"),
        subtitle = NamazLocalizedText("Required acts compensated by Sahw if missed", "ভুলে ছুটে গেলে সাহু সিজদা দ্বারা আদায় হয়", "ما يُجبر بسجود السهو عند النسيان"),
        iconEmoji = "📜",
        summary = NamazLocalizedText(
          en = "Omitting a Wajib intentionally is sinful and invalidates acceptance, whereas omitting it forgetfully is rectified by Sujood as-Sahw at the end.",
          bn = "ইচ্ছাকৃতভাবে ওয়াজিব ছাড়লে নামাজ দোহরানো ওয়াজিব হয়; আর ভুলবশত ছুটে গেলে শেষ বৈঠকে সাহু সিজদা দিলে নামাজ শুদ্ধ হয়ে যায়।",
          ar = "ترك الواجب عمداً يوجب إعادة الصلاة، أما تركه سهواً فيُجبر بسجدتي السهو في آخر الصلاة."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("Key Wajib Acts in Salah", "প্রধান ওয়াজিবসমূহ", "أهم واجبات الصلاة"),
            detail = NamazLocalizedText(
              en = "Reciting Surah Al-Fatihah, joining a surah/3 verses in first two rakats, maintaining sequence, Qawmah & Jalsah calmness, 1st sitting, Tashahhud, Dua Qunoot in Witr, 6 extra Takbeers in Eid.",
              bn = "সূরা ফাতিহা পাঠ, ফরজের প্রথম ২ রাকাতে সূরা মিলানো, রুকু-সিজদায় ধারাবাহিকতা ও ধীরস্থিরতা, প্রথম বৈঠক, উভয় বৈঠকে তাশাহহুদ (আত্তাহিয়্যাতু), বিতরে দোয়া কুনূত ও দুই ঈদে ৬ অতিরিক্ত তাকবীর।",
              ar = "قراءة الفاتحة وضم سورة في الأوليين، والطمأنينة، والترتيب، والقعدة الأولى، والتشهد، والقنوت في الوتر، وتكبيرات العيدين."
            )
          ),
          NamazRulePoint(
            title = NamazLocalizedText("How to Perform Sujood as-Sahw", "সাহু সিজদা আদায়ের নিয়ম", "كيفية أداء سجود السهو"),
            detail = NamazLocalizedText(
              en = "In the final sitting recite At-Tahiyyat, give one Salam to the right, perform 2 extra Sujood, then recite Tashahhud, Durood & Dua Masura and finish with Salam to both sides.",
              bn = "শেষ বৈঠকে আত্তাহিয়্যাতু পড়ে ডান দিকে এক সালাম ফিরিয়ে ২টি সিজদা করুন; অতঃপর পুনরায় আত্তাহিয়্যাতু, দরূদ ও দোয়া মাছুরা পড়ে উভয় দিকে সালাম ফিরান।",
              ar = "في القعدة الأخيرة تقرأ التشهد ثم تسلم تسليمة عن اليمين وتسجد سجدتين، ثم تعيد التشهد والصلاة الإبراهيمية والدعاء وتسلم."
            ),
            isHighlight = true
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Tashahhud (At-Tahiyyat)", "তাশাহহুদ (আত্তাহিয়্যাতু)", "التشهد (التحيات)"),
            arabicText = "التَّحِيَّاتُ لِلَّهِ وَالصَّلَوَاتُ وَالطَّيِّبَاتُ، السَّلَامُ عَلَيْكَ أَيُّهَا النَّبِيُّ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ، السَّلَامُ عَلَيْنَا وَعَلَى عِبَادِ اللَّهِ الصَّالِحِينَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
            pronunciationBn = "আত্তাহিয়্যাতু লিল্লাহি ওয়াস সালাওয়াতু ওয়াত ত্বায়্যিবাতু, আসসালামু আলাইকা আইয়্যুহান নাবিয়্যু ওয়া রাহমাতুল্লাহি ওয়া বারাকাতুহ, আসসালামু আলাইনা ওয়া আলা ইবাদিল্লাহিস সালিহীন, আশহাদু আল্লা ইলাহা ইল্লাল্লাহু ওয়া আশহাদু আন্না মুহাম্মাদান আবদুহু ওয়া রাসূলুহ।",
            meaningBn = "সকল মৌখিক, শারীরিক ও আর্থিক ইবাদত আল্লাহর জন্য। হে নবী! আপনার প্রতি সালাম, আল্লাহর রহমত ও বরকত বর্ষিত হোক। আমাদের ও আল্লাহর নেক বান্দাদের প্রতি শান্তি বর্ষিত হোক। আমি সাক্ষ্য দিচ্ছি আল্লাহ ব্যতীত কোনো উপাস্য নেই এবং মুহাম্মদ (সা.) তাঁর বান্দা ও রাসূল।",
            meaningEn = "All greetings, prayers and pure words belong to Allah. Peace be upon you, O Prophet, and the mercy and blessings of Allah. Peace be upon us and upon the righteous servants of Allah. I bear witness there is no deity worthy of worship except Allah and Muhammad is His servant and Messenger.",
            meaningAr = "الثناء التام لله والسلام على النبي ﷺ وعلى عباد الله الصالحين مع الشهادتين."
          )
        )
      )
    )
  )

  val category7Invalidators = NamazCategory(
    id = "cat_invalidators",
    numberBadge = "07",
    title = NamazLocalizedText(
      en = "7. Causes of Invalidating Salah",
      bn = "৭. নামাজ ভঙ্গের কারণসমূহ",
      ar = "٧. مبطلات الصلاة ومفسداتها"
    ),
    subtitle = NamazLocalizedText(
      en = "Actions that break Salah",
      bn = "যেসব কারণে নামাজ ভেঙে যায়",
      ar = "الأفعال التي تبطل الصلاة"
    ),
    iconEmoji = "🚫",
    accentColorHex = 0xFFDC2626L,
    subSections = listOf(
      NamazSubSection(
        id = "pillars_invalidators",
        categoryId = "cat_invalidators",
        title = NamazLocalizedText("Invalidators of Salah (Mufsidaat)", "নামাজ ভঙ্গের ১৯ ও প্রধান কারণসমূহ", "مبطلات الصلاة ومفسداتها"),
        subtitle = NamazLocalizedText("Actions that break prayer and require restarting", "যেসব কারণে নামাজ ভেঙে যায় ও পুনরায় পড়তে হয়", "الأفعال التي تقطع الصلاة وتوجب إعادتها"),
        iconEmoji = "🚫",
        badge = NamazLocalizedText("Alert", "সতর্কতা", "تنبيه"),
        summary = NamazLocalizedText(
          en = "Avoid worldly speech, eating, drinking, audible laughter, excessive unrelated movement, turning chest away from Qiblah, or losing Wudu during Salah.",
          bn = "নামাজের ভেতর অশুদ্ধ তিলাওয়াত, কথা বলা, হাসা, খাওয়া-পান করা, কিবলা থেকে বুক ঘুরে যাওয়া বা অজু ভেঙে গেলে নামাজ সম্পূর্ণ নষ্ট হয়ে যায়।",
          ar = "تبطل الصلاة بالكلام العمد أو الأكل والشرب أو الضحك المسموع أو الانحراف بالصدر عن القبلة أو انتقاض الوضوء."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("Speech, Coughing Without Need & Groaning", "১. কথা বলা, উহ-আহ করা বা বিনা ওজরে গলা খাকারি", "١. الكلام العمد والتأوه"),
            detail = NamazLocalizedText(
              en = "Speaking deliberately or accidentally breaks Salah; saying 'Yarhamukallah' to someone sneezing also breaks prayer.",
              bn = "নামাজে ইচ্ছায় বা অনিচ্ছায় কোনো কথা বলা, হাঁচির জবাবে 'ইয়ারহামুকাল্লাহ' বলা, সালাম দেওয়া বা সালামের উত্তর দেওয়া নামাজ ভেঙে দেয়।",
              ar = "الكلام مطلقاً أو تشميت العاطس أو رد السلام يبطل الصلاة."
            )
          ),
          NamazRulePoint(
            title = NamazLocalizedText("Audible Laughter, Eating & Excessive Motion", "২. শব্দ করে হাসা, খাওয়া-পান করা ও আমলে কাছীর", "٢. القهقهة والأكل والعمل الكثير"),
            detail = NamazLocalizedText(
              en = "Laughing audibly breaks both Salah & Wudu; eating/drinking anything or 3+ continuous unrelated hand motions (Amal-e-Katheer) invalidates prayer.",
              bn = "শব্দ করে হাসলে নামাজ ও অজু উভয়ই ভেঙে যায়। খাবার খাওয়া, পান করা বা অনর্থক বড় নড়াচড়া (আমলে কাছীর) করলে নামাজ নষ্ট হয়।",
              ar = "القهقهة تنقض الوضوء وتبطل الصلاة، والأكل والشرب والحركة الكثيرة المتوالية مبطلة."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("Qiblah Deviation, Uncovered Awrah & Wudu Break", "৩. কিবলা থেকে ঘুরে যাওয়া, সতর খোলা ও অজু ভঙ্গ", "٣. الانحراف عن القبلة وكشف العورة والحدث"),
            detail = NamazLocalizedText(
              en = "Turning chest away from Qiblah without excuse, uncovering 1/4 of an Awrah limb for 1 rukn duration, or passing wind/losing Wudu breaks Salah.",
              bn = "বিনা ওজরে কিবলা থেকে বুক ঘুরে যাওয়া, সতর তিন তাসবীহ পরিমাণ খোলা থাকা, নাজাসাত লাগা বা অজু ভেঙে গেলে নামাজ ভেঙে যায়।",
              ar = "انحراف الصدر عن القبلة بلا عذر أو انكشاف ربع عضو من العورة قدر ركن أو انتقاض الطهارة يبطل الصلاة."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Istighfar Upon Mistake / Renewal", "ভুল বা নামাজ ভঙ্গ হলে ইস্তিগফার ও পুনরায় নিয়ত", "الاستغفار عند الخطأ"),
            arabicText = "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ وَأَتُوبُ إِلَيْهِ",
            pronunciationBn = "আস্তাগফিরুল্লাহাল আজীমা ওয়া আতূবু ইলাইহি",
            meaningBn = "আমি মহান আল্লাহর কাছে ক্ষমা প্রার্থনা করছি এবং তাঁর দিকেই ফিরে আসছি।",
            meaningEn = "I seek forgiveness from Allah the Almighty and repent to Him.",
            meaningAr = "أطلب المغفرة من الله العظيم وأرجع إليه بالتوبة."
          )
        )
      )
    )
  )

  val category3Modes = NamazCategory(
    id = "cat_modes",
    numberBadge = "03",
    title = NamazLocalizedText(
      en = "3. Praying Modes",
      bn = "৩. নামাজ আদায়ের পদ্ধতি",
      ar = "٣. كيفيات أداء الصلاة"
    ),
    subtitle = NamazLocalizedText(
      en = "Alone, Congregation & Imamat",
      bn = "একাকী, জামাত ও ইমামতি",
      ar = "المنفرد والجماعة والإمامة"
    ),
    iconEmoji = "👥",
    accentColorHex = 0xFF0284C7L,
    subSections = listOf(
      NamazSubSection(
        id = "mode_alone",
        categoryId = "cat_modes",
        title = NamazLocalizedText("Praying Alone (Munfarid)", "একাকী নামাজ", "صلاة المنفرد"),
        subtitle = NamazLocalizedText("Individual Niyyah, recitation & Tasbeeh rules", "একাকী আদায়কারীর নিয়ত, কেরাত ও তাসবীহের নিয়ম", "أحكام المنفرد في النية والقراءة والتسبيح"),
        iconEmoji = "🧍",
        summary = NamazLocalizedText(
          en = "A person praying alone performs every recitation (Sana, Fatihah, Surah, Tashahhud) themselves; in loud prayers (Fajr, Maghrib, Isha) they may recite aloud or softly.",
          bn = "একাকী নামাজ আদায়কারী (মুনফারিদ) ছানা, ফাতিহা, সূরা ও সব তাসবীহ নিজেই পাঠ করবেন। ফজর, মাগরিব ও ইশায় আস্তে বা জোরে কেরাত পড়ার সুযোগ রয়েছে।",
          ar = "يقرأ المنفرد الفاتحة والسورة بنفسه، ويُخيّر في الصلوات الجهرية بين الجهر والإسرار مع التزام الطمأنينة."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("1. Silent vs Loud Qira'at Option", "১. একাকী কেরাত আস্তে বা জোরে পড়া", "١. الجهر والإسرار للمنفرد"),
            detail = NamazLocalizedText(
              en = "In Dhuhr & Asr, recite silently. In Fajr, Maghrib & Isha, reciting moderately aloud is better, though silent is valid.",
              bn = "যোহর ও আসরে অবশ্যই আস্তে পড়বেন। ফজর, মাগরিব ও ইশায় একাকী পড়লে মাঝারি আওয়াজে বা চুপে চুপে—উভয়ভাবেই পড়া বৈধ।",
              ar = "في الظهر والعصر يُسرّ وجوباً، وفي الفجر والمغرب والعشاء يُخيّر والجهر المعتدل أفضل."
            )
          ),
          NamazRulePoint(
            title = NamazLocalizedText("2. Reciting Sana, Tasmee & Tahmid", "২. কওমাতে তাসমী ও তাহমীদ উভয়টি বলা", "٢. الجمع بين التسميع والتحميد"),
            detail = NamazLocalizedText(
              en = "When rising from Ruku alone, say both 'Sami Allahu liman hamidah' and 'Rabbana lakal hamd'.",
              bn = "একাকী নামাজে রুকু থেকে ওঠার সময় 'সামিআল্লাহু লিমান হামিদাহ' এবং সোজা হয়ে 'রাব্বানা ওয়া লাকাল হামদ' উভয়টি বলবেন।",
              ar = "يقول المنفرد عند الرفع من الركوع: سمع الله لمن حمده، ربنا ولك الحمد."
            ),
            isHighlight = true
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Sana (Opening Supplication)", "ছানা (তাকবীরের পর পাঠ)", "دعاء الاستفتاح (الثناء)"),
            arabicText = "سُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، وَتَبَارَكَ اسْمُكَ، وَتَعَالَى جَدُّكَ، وَلَا إِلَهَ غَيْرُكَ",
            pronunciationBn = "সুবহানাকাল্লাহুম্মা ওয়া বিহামদিকা, ওয়া তাবারাকাসমুকা, ওয়া তাআলা জাদ্দুকা, ওয়া লা ইলাহা গাইরুক।",
            meaningBn = "হে আল্লাহ! আপনার প্রশংসার সাথে আপনার পবিত্রতা ঘোষণা করছি। আপনার নাম বরকতময়, আপনার মর্যাদা সুউচ্চ এবং আপনি ছাড়া কোনো উপাস্য নেই।",
            meaningEn = "Glory and praise be to You, O Allah; blessed is Your name, exalted is Your majesty, and there is no deity beside You.",
            meaningAr = "تنزيه الله وحمده وتمجيده عند افتتاح الصلاة."
          )
        )
      ),
      NamazSubSection(
        id = "mode_congregation",
        categoryId = "cat_modes",
        title = NamazLocalizedText("Behind an Imam (Congregation)", "জামাতে ইমামের পেছনে নামাজ", "صلاة المأموم خلف الإمام"),
        subtitle = NamazLocalizedText("Following Imam's Takbeer, silent listening & Masbooq", "ইমামের অনুসরণ, কেরাত শোনা ও মাসবুক হওয়ার নিয়ম", "الاقتداء بالإمام وأحكام المسبوق"),
        iconEmoji = "🕌",
        badge = NamazLocalizedText("27x Reward", "২৭ গুণ সওয়াব", "٢٧ درجة"),
        summary = NamazLocalizedText(
          en = "Standing in straight rows behind the Imam multiplies reward 27 times. Follow every movement right after the Imam without preceding him.",
          bn = "ইমামের পেছনে কাতার সোজা করে দাঁড়িয়ে জামাতে নামাজ আদায়ে ২৭ গুণ বেশি সওয়াব। মুক্তাদি ইমামের আগেই রুকু-সিজদায় যাবেন না, বরং ইমামের পরে অনুসরণ করবেন।",
          ar = "صلاة الجماعة تفضل صلاة الفذ بسبع وعشرين درجة؛ ويجب على المأموم متابعة الإمام دون مسابقته."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("1. Following Qira'at Behind Imam", "১. ইমামের পেছনে কেরাতের নিয়ম", "١. القراءة خلف الإمام"),
            detail = NamazLocalizedText(
              en = "After Sana in 1st rakat, remain silent and listen attentively to the Imam's recitation (Hanafi: Imam's Qira'at suffices for the follower).",
              bn = "প্রথম রাকাতে ছানা পড়ার পর মুক্তাদি চুপ থাকবেন ও ইমামের কেরাত মনোযোগ দিয়ে শুনবেন; হানাফি মাজহাবে ইমামের কেরাতই মুক্তাদির জন্য যথেষ্ট।",
              ar = "يقرأ المأموم دعاء الاستفتاح ثم ينصت لقراءة الإمام؛ فقراءة الإمام له قراءة في مذهب الجمهور/الحنفية."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("2. Tahmid in Qawmah", "২. রুকু থেকে উঠে তাহমীদ বলা", "٢. قول التحميد عند الرفع"),
            detail = NamazLocalizedText(
              en = "When the Imam says 'Sami Allahu liman hamidah', the follower quietly responds 'Rabbana lakal hamd'.",
              bn = "ইমাম 'সামিআল্লাহু লিমান হামিদাহ' বললে মুক্তাদি আস্তে বলবেন 'রাব্বানা ওয়া লাকাল হামদ'।",
              ar = "إذا قال الإمام سمع الله لمن حمده، يقول المأموم: ربنا ولك الحمد."
            )
          ),
          NamazRulePoint(
            title = NamazLocalizedText("3. Masbooq (Joining Late)", "৩. মাসবুক বা দেরিতে জামাতে শরিক হওয়ার নিয়ম", "٣. أحكام المسبوق إذا فاتته ركعة"),
            detail = NamazLocalizedText(
              en = "Join the Imam in whatever posture he is in. If you catch Ruku before Imam rises, that rakat counts. Do NOT say final Salam; stand up after Imam's second Salam to complete missed rakats.",
              bn = "ইমামকে যে অবস্থায় পাবেন তাকবীরে তাহরীমা বলে শরিক হোন। রুকু পেলে সেই রাকাত গণ্য হবে। ইমাম সালাম ফিরালে সালাম না ফিরিয়ে দাঁড়িয়ে ছুটে যাওয়া রাকাত পূর্ণ করুন।",
              ar = "يدخل المسبوق مع الإمام على أي حال، ومن أدرك الركوع أدرك الركعة، وإذا سلّم الإمام يقوم المسبوق لقضاء ما فاته."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Tasmee (Imam) & Tahmid (Follower)", "তাসমী (ইমাম) ও তাহমীদ (মুক্তাদি)", "التسميع والتحميد في الجماعة"),
            arabicText = "سَمِعَ اللَّهُ لِمَنْ حَمِدَهُ • رَبَّنَا وَلَكَ الْحَمْدُ",
            pronunciationBn = "সামিআল্লাহু লিমান হামিদাহ • রাব্বানা ওয়া লাকাল হামদ",
            meaningBn = "যে ব্যক্তি আল্লাহর প্রশংসা করে আল্লাহ তার কথা শুনেন • হে আমাদের প্রতিপালক! আপনারই জন্য সমস্ত প্রশংসা।",
            meaningEn = "Allah hears whoever praises Him • Our Lord, to You belongs all praise.",
            meaningAr = "يستجيب الله لمن يثني عليه؛ اللهم لك الحمد كله."
          )
        )
      ),
      NamazSubSection(
        id = "mode_imamat",
        categoryId = "cat_modes",
        title = NamazLocalizedText("Rules for Leading Prayer (Imamat)", "ইমামতির নিয়মাবলি", "أحكام الإمامة في الصلاة"),
        subtitle = NamazLocalizedText("Qualifications, row alignment, Qira'at volume & deputy", "ইমামের যোগ্যতা, কাতার সোজা করা, কেরাতের স্বর ও নায়েব নির্ধারণ", "شروط الإمام وتسوية الصفوف والنيابة"),
        iconEmoji = "👑",
        summary = NamazLocalizedText(
          en = "The Imam must have sound Tajweed and Fiqh knowledge, straighten rows before Takbeer, keep congregation ease in mind, and appoint a substitute if his Wudu breaks.",
          bn = "ইমাম হওয়ার জন্য সহিহ তিলাওয়াত ও মাসআলা জানা আবশ্যক। তাকবীরের আগে কাতার সোজা করা, মুসল্লিদের সামর্থ্যের দিকে খেয়াল রাখা ও অজু ভাঙলে খলিফা (নায়েব) নির্ধারণ ইমামের দায়িত্ব।",
          ar = "يُقدّم للإمامة الأقرأ لكتاب الله والأعلم بالسنة، ويعتني بتسوية الصفوف والتخفيف على المأمومين."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("1. Imam Priority & Niyyah", "১. ইমাম হওয়ার অগ্রাধিকার ও নিয়ত", "١. شروط التقديم للإمامة والنية"),
            detail = NamazLocalizedText(
              en = "Most knowledgeable in Fiqh of Salah and correct Quran recitation leads. Imam should intend leading the congregation (Niyyah of Imamat).",
              bn = "নামাজের মাসআলা সম্পর্কে অধিক জ্ঞানী ও বিশুদ্ধ কুরআন তিলাওয়াতকারী ইমাম হবেন এবং মনে মনে জামাতে ইমামতির নিয়ত করবেন।",
              ar = "يؤم القوم أقرؤهم لكتاب الله وأفقههم في أحكام الصلاة مع نية الإمامة."
            )
          ),
          NamazRulePoint(
            title = NamazLocalizedText("2. Loud (Jahri) vs Silent (Sirri) Prayers", "২. জোরে ও আস্তে কেরাতের নিয়ম", "٢. الجهر والإسرار للإمام"),
            detail = NamazLocalizedText(
              en = "Recite aloud in Fajr, first 2 rakats of Maghrib & Isha, Jummah, Eid, and Tarawih; silently in Dhuhr & Asr.",
              bn = "ফজর, মাগরিব ও ইশার প্রথম ২ রাকাত, জুমআ, ঈদ ও তারাবীহতে ইমাম জোরে কেরাত পড়বেন এবং যোহর ও আসরে আস্তে পড়বেন।",
              ar = "يجهر الإمام في الفجر وأوليي المغرب والعشاء والجمعة والعيدين والتراويح، ويُسرّ في الظهر والعصر."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("3. Checking Rows & Handling Mistakes", "৩. কাতার সোজা করা ও লোকমা/নায়েব নিয়ম", "٣. تسوية الصفوف والفتح والاستخلاف"),
            detail = NamazLocalizedText(
              en = "Remind followers to straighten rows before starting. If the Imam forgets an ayah, he accepts a follower's correction (Fath). If Imam loses Wudu, he signals a follower behind him to step forward and complete the Salah.",
              bn = "নামাজ শুরুর আগে কাতার সোজা করতে বলুন। কেরাতে ভুল হলে মুক্তাদির লোকমা গ্রহণ করবেন এবং অজু ভেঙে গেলে পেছনের যোগ্য একজনকে ইশারায় সামনে এগিয়ে দিয়ে বের হয়ে যাবেন।",
              ar = "يأمر الإمام بتسوية الصفوف قبل البدء، ويستخلف من يليه إذا انتقض وضوؤه."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Prophetic Command to Straighten Rows", "কাতার সোজা করার নির্দেশ (হাদিস)", "الأمر بتسوية الصفوف"),
            arabicText = "سَوُّوا صُفُوفَكُمْ، فَإِنَّ تَسْوِيَةَ الصُّفُوفِ مِنْ إِقَامَةِ الصَّلَاةِ",
            pronunciationBn = "সাউয়ূ সুফূফাকুম, ফা-ইন্না তাসউইয়াতাস সুফূফি মিন ইক্বামাতিস সালাহ",
            meaningBn = "তোমরা তোমাদের কাতারসমূহ সোজা করো, কেননা কাতার সোজা করা নামাজ প্রতিষ্ঠারই অংশ।",
            meaningEn = "Straighten your rows, for straightening the rows is part of establishing prayer.",
            meaningAr = "اعتدال الصفوف وتراصّها من تمام الصلاة وإقامتها."
          )
        )
      )
    )
  )
}
