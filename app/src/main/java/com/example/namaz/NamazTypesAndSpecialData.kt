package com.example.namaz

internal object NamazTypesAndSpecialData {

  val category4CategoriesOfSalah = NamazCategory(
    id = "cat_categories",
    numberBadge = "04",
    title = NamazLocalizedText(
      en = "4. Categories of Salah",
      bn = "৪. নামাজের প্রকারভেদ ও নিয়ম",
      ar = "٤. أنواع الصلاة وأحكامها"
    ),
    subtitle = NamazLocalizedText(
      en = "Farz, Sunnah, Witr, Nafl & Tahajjud",
      bn = "ফরজ, সুন্নত, বিতর, নফল ও তাহাজ্জুদ",
      ar = "الفرض والسنة والوتر والنفل والتهجد"
    ),
    iconEmoji = "📚",
    accentColorHex = 0xFF7C3AEDL,
    subSections = listOf(
      NamazSubSection(
        id = "type_farz",
        categoryId = "cat_categories",
        title = NamazLocalizedText("Farz Prayers", "ফরজ নামাজ", "الصلوات المفروضة"),
        subtitle = NamazLocalizedText("Obligatory 5 daily & Jummah prayers", "দৈনিক ৫ ওয়াক্ত ও জুমআর আবশ্যিক ফরজ নামাজ", "الصلوات الخمس وصلاة الجمعة"),
        iconEmoji = "⭐",
        badge = NamazLocalizedText("Obligatory", "ফরজ", "فرض عين"),
        summary = NamazLocalizedText(
          en = "Farz prayers are strictly obligatory upon every sane adult Muslim. Deliberately omitting a Farz prayer is a major sin and missed Farz must be made up (Qaza).",
          bn = "প্রাপ্তবয়স্ক প্রত্যেক মুসলিমের ওপর দৈনিক ৫ ওয়াক্ত ফরজ নামাজ অবশ্য পালনীয়। ফরজ ছুটে গেলে কাজা আদায় করা আবশ্যক।",
          ar = "الصلوات المفروضة واجبة على كل مسلم بالغ عاقل ولا تسقط بحال ويجب قضاؤها إن فاتت."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("1. Rakats & Qira'at in 3rd / 4th Rakat", "১. ফরজের ৩য় ও ৪র্থ রাকাতে কেরাতের নিয়ম", "١. القراءة في الركعة الثالثة والرابعة"),
            detail = NamazLocalizedText(
              en = "In 3- or 4-rakat Farz prayers, recite Surah Al-Fatihah + another surah in the first 2 rakats, and ONLY Surah Al-Fatihah silently in the 3rd & 4th rakats.",
              bn = "৩ বা ৪ রাকাত ফরজের প্রথম দুই রাকাতে সূরা ফাতিহার সাথে অন্য সূরা মিলাতে হয়; কিন্তু ৩য় ও ৪র্থ রাকাতে শুধু সূরা ফাতিহা চুপে পড়তে হয়।",
              ar = "في الفرض الرباعي والثلاثي تُقرأ الفاتحة وسورة في الأوليين، وتُقرأ الفاتحة وحدها سراً في الثالثة والرابعة."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("2. Daily Farz Breakdown", "২. দৈনিক ফরজ রাকাতের হিসাব", "٢. عدد ركعات الفرائض"),
            detail = NamazLocalizedText(
              en = "Fajr (2), Dhuhr (4), Asr (4), Maghrib (3), Isha (4) — total 17 obligatory rakats daily (Jummah replaces Dhuhr with 2 Farz).",
              bn = "ফজর ২, যোহর ৪, আসর ৪, মাগরিব ৩ ও ইশা ৪ — প্রতিদিন মোট ১৭ রাকাত ফরজ। শুক্রবার যোহরের পরিবর্তে জুমআর ২ রাকাত ফরজ।",
              ar = "الفجر ٢، الظهر ٤، العصر ٤، المغرب ٣، العشاء ٤ (المجموع ١٧ ركعة يومياً)."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Farz Niyyah (Sample)", "ফরজ নামাজের নিয়ত (উদাহরণ: ফজর/যোহর)", "نية صلاة الفرض"),
            arabicText = "نَوَيْتُ أَنْ أُصَلِّيَ لِلَّهِ تَعَالَى رَكْعَتَيْ صَلَاةِ الْفَجْرِ فَرْضَ اللَّهِ تَعَالَى مُتَوَجِّهًا إِلَى جِهَةِ الْكَعْبَةِ الشَّرِيفَةِ اللَّهُ أَكْبَرُ",
            pronunciationBn = "নাওয়াইতু আন উসাল্লিয়া লিল্লাহি তাআলা রাকআতাই সালাতিল ফাজরি ফারদাল্লাহি তাআলা মুতাওয়াজ্জিহান ইলা জিহাতিল কাবাতিশ শারীফাতি আল্লাহু আকবার।",
            meaningBn = "আমি আল্লাহর সন্তুষ্টির উদ্দেশ্যে পবিত্র কাবা শরীফের দিকে মুখ করে ফজরের দুই রাকাত ফরজ নামাজ আদায় করার নিয়ত করছি, আল্লাহু আকবার।",
            meaningEn = "I intend to pray two rakats of Fajr Farz for the sake of Allah facing the Holy Ka'bah, Allahu Akbar.",
            meaningAr = "أخلص النية لله تعالى لأداء صلاة الفجر المفروضة مستقبلاً الكعبة."
          )
        )
      ),
      NamazSubSection(
        id = "type_sunnah",
        categoryId = "cat_categories",
        title = NamazLocalizedText("Sunnah Prayers", "সুন্নত নামাজ", "السنن الرواتب"),
        subtitle = NamazLocalizedText("Sunnah Mu'akkadah (12 daily) & Ghair Mu'akkadah", "সুন্নতে মুয়াক্কাদা (১২ রাকাত) ও গায়রে মুয়াক্কাদা", "السنن المؤكدة وغير المؤكدة"),
        iconEmoji = "🌿",
        summary = NamazLocalizedText(
          en = "Sunnah prayers guard our Farz prayers and follow the beloved practice of Prophet Muhammad (PBUH). Unlike Farz, a surah is joined with Al-Fatihah in ALL rakats of Sunnah.",
          bn = "নবীজি (সা.) যেসব সুন্নত নিয়মিত পড়তেন তা সুন্নতে মুয়াক্কাদা। সুন্নত নামাজের প্রতি রাকাতেই সূরা ফাতিহার সাথে অন্য সূরা মিলাতে হয়।",
          ar = "السنن الرواتب تجبر نقص الفريضة وتتبع هدي النبي ﷺ، وتُقرأ فيها الفاتحة وسورة في جميع الركعات."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("1. 12 Daily Sunnah Mu'akkadah", "১. ১২ রাকাত সুন্নতে মুয়াক্কাদা", "١. السنن المؤكدة الإثنتا عشرة"),
            detail = NamazLocalizedText(
              en = "2 before Fajr • 4 before + 2 after Dhuhr • 2 after Maghrib • 2 after Isha. Prophet (PBUH) promised a house in Jannah for keeping these 12 rakats.",
              bn = "ফজরের আগে ২ • যোহরের আগে ৪ ও পরে ২ • মাগরিবের পরে ২ • ইশার পরে ২ রাকাত। এ ১২ রাকাত নিয়মিত পড়লে জান্নাতে ঘর নির্মিত হওয়ার সুসংবাদ রয়েছে।",
              ar = "ركعتان قبل الفجر • أربع قبل الظهر وركعتان بعدها • ركعتان بعد المغرب • ركعتان بعد العشاء."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("2. Sunnah Ghair Mu'akkadah", "২. সুন্নতে গায়রে মুয়াক্কাদা", "٢. السنن غير المؤكدة"),
            detail = NamazLocalizedText(
              en = "4 before Asr and 4 before Isha; praying these brings immense reward and mercy without sin if omitted.",
              bn = "আসরের আগে ৪ রাকাত এবং ইশার আগে ৪ রাকাত সুন্নতে গায়রে মুয়াক্কাদা। আদায় করলে বিপুল সওয়াব হয়, অপারগতায় না পড়লে গুনাহ হয় না।",
              ar = "أربع قبل العصر وأربع قبل العشاء، وهي مستحبة عظيمة الأجر."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Sunnah Niyyah Example", "সুন্নত নামাজের নিয়ত", "نية صلاة السنة"),
            arabicText = "نَوَيْتُ أَنْ أُصَلِّيَ لِلَّهِ تَعَالَى سُنَّةَ رَسُولِ اللَّهِ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ",
            pronunciationBn = "নাওয়াইতু আন উসাল্লিয়া লিল্লাহি তাআলা সুন্নাতা রাসূলিল্লাহি সাল্লাল্লাহু আলাইহি ওয়া সাল্লাম...",
            meaningBn = "আমি আল্লাহর উদ্দেশ্যে রাসূলুল্লাহ (সা.)-এর সুন্নত নামাজ আদায় করার নিয়ত করছি।",
            meaningEn = "I intend to pray the Sunnah of the Messenger of Allah (PBUH) for the sake of Allah.",
            meaningAr = "أصلي لله تعالى اقتداءً بسنة رسول الله ﷺ."
          )
        )
      ),
      NamazSubSection(
        id = "type_witr",
        categoryId = "cat_categories",
        title = NamazLocalizedText("Witr / Wajib Prayer", "বিতর নামাজ (ওয়াজিব)", "صلاة الوتر"),
        subtitle = NamazLocalizedText("3 Wajib rakats after Isha with Dua Qunoot", "ইশার পর ৩ রাকাত ওয়াজিব নামাজ ও দোয়া কুনূত", "ثلاث ركعات واجبة بعد العشاء مع دعاء القنوت"),
        iconEmoji = "🌙",
        badge = NamazLocalizedText("Wajib", "ওয়াজিব", "واجب"),
        summary = NamazLocalizedText(
          en = "Performed after Isha before Fajr (3 rakats Wajib in Hanafi Fiqh). In the 3rd rakat after Qira'at, say Takbeer raising hands, fold again, and recite Dua Qunoot before Ruku.",
          bn = "ইশার পর থেকে ফজর পর্যন্ত ৩ রাকাত বিতর নামাজ ওয়াজিব। ৩য় রাকাতে কেরাত শেষে 'আল্লাহু আকবার' বলে কান পর্যন্ত হাত তুলে বেঁধে দোয়া কুনূত পড়তে হয়।",
          ar = "صلاة الوتر ثلاث ركعات بعد العشاء؛ في الثالثة بعد القراءة تكبر وترفع يديك ثم تقرأ دعاء القنوت قبل الركوع."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("3rd Rakat Takbeer & Qunoot Sequence", "৩য় রাকাতে কুনূতের ধারাবাহিক নিয়ম", "كيفية القنوت في الركعة الثالثة"),
            detail = NamazLocalizedText(
              en = "1. Recite Al-Fatihah + Surah • 2. Raise hands to ears saying 'Allahu Akbar' • 3. Fold hands and recite Dua Qunoot quietly • 4. Say 'Allahu Akbar' and go to Ruku.",
              bn = "১. সূরা ফাতিহা ও অন্য সূরা পড়ুন • ২. রুকুতে যাওয়ার আগে কান পর্যন্ত হাত তুলে 'আল্লাহু আকবার' বলুন • ৩. হাত বেঁধে দোয়া কুনূত পড়ুন • ৪. তাকবীর বলে রুকুতে যান।",
              ar = "١. اقرأ الفاتحة وسورة • ٢. كبر رافعاً يديك • ٣. اقرأ دعاء القنوت سراً • ٤. كبر واركع."
            ),
            isHighlight = true
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Complete Dua Qunoot", "সম্পূর্ণ দোয়া কুনূত", "دعاء القنوت الكامل"),
            arabicText = "اللَّهُمَّ إِنَّا نَسْتَعِينُكَ وَنَسْتَغْفِرُكَ وَنُؤْمِنُ بِكَ وَنَتَوَكَّلُ عَلَيْكَ وَنُثْنِي عَلَيْكَ الْخَيْرَ، وَنَشْكُرُكَ وَلَا نَكْفُرُكَ، وَنَخْلَعُ وَنَتْرُكُ مَنْ يَفْجُرُكَ، اللَّهُمَّ إِيَّاكَ نَعْبُدُ وَلَكَ نُصَلِّي وَنَسْجُدُ وَإِلَيْكَ نَسْعَى وَنَحْفِدُ، نَرْجُو رَحْمَتَكَ وَنَخْشَى عَذَابَكَ، إِنَّ عَذَابَكَ بِالْكُفَّارِ مُلْحِقٌ",
            pronunciationBn = "আল্লাহুম্মা ইন্না নাস্তাঈনুকা ওয়া নাস্তাগফিরুকা, ওয়া নু'মিনু বিকা ওয়া নাতাওয়াক্কালু আলাইকা, ওয়া নুছনী আলাইকাল খাইর। ওয়া নাশকুরুকা ওয়া লা নাকফুরুকা, ওয়া নাখলাউ ওয়া নাতরুকু মাইঁ-ইয়াফজুরুক। আল্লাহুম্মা ইয়্যাকা নাবুদু ওয়া লাকা নুসাল্লী ওয়া নাসজুদু, ওয়া ইলাইকা নাসআ ওয়া নাহফিদু, নারজু রাহমাতাকা ওয়া নাখশা আজাবাকা, ইন্না আজাবাকা বিল-কুফফারি মুলহিক্ব।",
            meaningBn = "হে আল্লাহ! আমরা আপনার সাহায্য ও ক্ষমা চাই, আপনার প্রতি ঈমান আনি ও ভরসা করি, আপনার উত্তম প্রশংসা ও কৃতজ্ঞতা জানাই এবং অকৃতজ্ঞ হই না। যে আপনার অবাধ্য হয় তাকে পরিত্যাগ করি। হে আল্লাহ! কেবল আপনারই ইবাদত করি, আপনারই জন্য নামাজ ও সিজদা করি, আপনার রহমতের আশা করি ও আপনার শাস্তিকে ভয় করি। নিশ্চয়ই আপনার শাস্তি কাফিরদের ওপর পতিত হবে।",
            meaningEn = "O Allah! We seek Your help and forgiveness, believe in You, rely upon You, praise and thank You, and disown whoever disobeys You. Only You we worship, pray to and prostrate to; we hope for Your mercy and fear Your punishment.",
            meaningAr = "دعاء التضرع والاستعانة بالله والتوكل عليه وإعلان العبودية الخالصة له."
          )
        )
      ),
      NamazSubSection(
        id = "type_nafl",
        categoryId = "cat_categories",
        title = NamazLocalizedText("General Nafl Prayers", "নফল নামাজ", "النوافل والتطوع"),
        subtitle = NamazLocalizedText("Ishraq, Chasht (Duha), Awwabin & Tahiyyatul Masjid", "ইশরাক, চাশত (দুহা), আউয়াবিন, তাহিয়্যাতুল ওজু ও মসজিদ", "صلاة الإشراق والضحى والأوابين وتحية المسجد"),
        iconEmoji = "🌸",
        summary = NamazLocalizedText(
          en = "General voluntary Nafl prayers bring spiritual closeness to Allah and mend gaps in obligatory deeds. Note: Tahajjud has its own dedicated section separately.",
          bn = "ফরজ-ওয়াজিবের বাইরে সাধারণ নফল নামাজ (ইশরাক, দুহা/চাশত, আউয়াবিন, তাহিয়্যাতুল মসজিদ ও অজু) আল্লাহর নৈকট্য লাভের উৎকৃষ্ট মাধ্যম। (তাহাজ্জুদ আলাদা পর্বে দেওয়া হয়েছে)।",
          ar = "النوافل العامة مثل الإشراق والضحى والأوابين وتحية المسجد تقرب العبد إلى الله وتجبر نقص الفرائض."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("1. Ishraq & Chasht (Salatul Duha)", "১. ইশরাক ও চাশত (সালাতুত দুহা)", "١. صلاة الإشراق والضحى"),
            detail = NamazLocalizedText(
              en = "Ishraq: 2–4 rakats ~20 minutes after sunrise. Duha (Chasht): 2–8 rakats mid-morning before Zawal; charity for every joint of the body.",
              bn = "সূর্যোদয়ের প্রায় ২০ মিনিট পর ২–৪ রাকাত ইশরাক, আর বেলা বাড়লে দুপুরের আগে ২–৮ রাকাত চাশত/দুহা পড়া অত্যন্ত ফজিলতপূর্ণ।",
              ar = "الإشراق بعد الشروق بعشرين دقيقة، والضحى من ارتفاع الشمس إلى قبيل الزوال ركعتان إلى ثمان."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("2. Awwabin, Tahiyyatul Wudu & Masjid", "২. আউয়াবিন, তাহিয়্যাতুল অজু ও তাহিয়্যাতুল মসজিদ", "٢. الأوابين وتحية الوضوء والمسجد"),
            detail = NamazLocalizedText(
              en = "Awwabin: 6 rakats after Maghrib. Tahiyyatul Wudu: 2 rakats after Wudu. Tahiyyatul Masjid: 2 rakats upon entering the mosque before sitting.",
              bn = "মাগরিবের পর ৬ রাকাত আউয়াবিন, অজুর পর ২ রাকাত তাহিয়্যাতুল অজু এবং মসজিদে ঢুকে বসার আগে ২ রাকাত তাহিয়্যাতুল মসজিদ পড়া সুন্নত/নফল।",
              ar = "الأوابين ست ركعات بعد المغرب، وتحية الوضوء ركعتان بعد الوضوء، وتحية المسجد ركعتان قبل الجلوس."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("General Nafl Niyyah & Tasbeeh", "নফল নামাজের নিয়ত", "نية صلاة النافلة"),
            arabicText = "نَوَيْتُ أَنْ أُصَلِّيَ لِلَّهِ تَعَالَى رَكْعَتَيْ صَلَاةِ النَّفْلِ مُتَوَجِّهًا إِلَى جِهَةِ الْكَعْبَةِ الشَّرِيفَةِ اللَّهُ أَكْبَرُ",
            pronunciationBn = "নাওয়াইতু আন উসাল্লিয়া লিল্লাহি তাআলা রাকআতাই সালাতিন নাফলি মুতাওয়াজ্জিহান ইলা জিহাতিল কাবাতিশ শারীফাতি আল্লাহু আকবার।",
            meaningBn = "আমি আল্লাহর সন্তুষ্টির উদ্দেশ্যে কিবলামুখী হয়ে দুই রাকাত নফল নামাজ আদায় করার নিয়ত করছি, আল্লাহু আকবার।",
            meaningEn = "I intend to pray two rakats of voluntary Nafl prayer for the sake of Allah facing the Qiblah, Allahu Akbar.",
            meaningAr = "أصلي ركعتي نافلة تقرباً إلى الله تعالى."
          )
        )
      ),
      NamazSubSection(
        id = "type_tahajjud",
        categoryId = "cat_categories",
        title = NamazLocalizedText("Tahajjud Prayer", "তাহাজ্জুদ নামাজ", "صلاة التهجد"),
        subtitle = NamazLocalizedText("Dedicated late-night prayer guide (post-Isha to Fajr)", "গভীর রাতের বিশেষ তাহাজ্জুদ নামাজের স্বতন্ত্র নির্দেশিকা", "قيام الليل في الثلث الأخير من الليل"),
        iconEmoji = "✨",
        badge = NamazLocalizedText("Last 3rd Night", "স্বতন্ত্র ইবাদত", "قيام الليل"),
        summary = NamazLocalizedText(
          en = "Tahajjud is the highest voluntary prayer after the five obligatory Salahs, performed in the quiet hours of the night (especially the last third before Fajr) in pairs of 2 rakats.",
          bn = "ফরজ নামাজের পর শ্রেষ্ঠতম নামাজ হলো তাহাজ্জুদ। ইশার পর ঘুমিয়ে রাতের শেষ তৃতীয়াংশে (ফজরের আগে) ২-২ রাকাত করে ৪ থেকে ১২ রাকাত পর্যন্ত তাহাজ্জুদ আদায় করা হয়।",
          ar = "أفضل الصلاة بعد الفريضة صلاة الليل (التهجد)، وتُصلى مثنى مثنى في الثلث الأخير من الليل قبل الفجر."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("1. Best Timing & Rakat Structure", "১. তাহাজ্জুদের উত্তম সময় ও রাকাত সংখ্যা", "١. أفضل وقت لصلاة التهجد وعددها"),
            detail = NamazLocalizedText(
              en = "Perform after Isha (ideally waking from sleep in the last third of the night before Fajr/Sahri ends). Pray 2 rakats at a time (commonly 4, 8, or 12 rakats), ending the night with Witr if not prayed earlier.",
              bn = "রাতের শেষ তৃতীয়াংশে (সুবহে সাদিকের আগে) আদায় করা সর্বশ্রেষ্ঠ। দুই-দুই রাকাত করে ২, ৪, ৮ বা ১২ রাকাত পড়া যায়। আগে বিতর না পড়ে থাকলে তাহাজ্জুদ শেষে বিতর পড়বেন।",
              ar = "تُصلى في الثلث الأخير من الليل ركعتين ركعتين (٤ أو ٨ ركعات)، ويُختم الليل بالوتر."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("2. Heartfelt Duas & Prolonged Sujood", "২. দীর্ঘ কেরাত ও সিজদায় দোয়া", "٢. تطويل القراءة والدعاء في السجود"),
            detail = NamazLocalizedText(
              en = "Allah descends in mercy in the last third of the night asking who calls upon Him. Prolong Ruku, Sujood, and sincere personal Duas.",
              bn = "রাতের শেষ প্রহরে আল্লাহ বান্দার দোয়া কবুলের আহ্বান জানান। তাই ধীরস্থিরভাবে কুরআন তিলাওয়াত ও সিজদায় দীর্ঘ দোয়া করুন।",
              ar = "يستحب تطويل القراءة والقيام والدعاء بصدق وخشوع في السجود."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Tahajjud Niyyah", "তাহাজ্জুদ নামাজের নিয়ত", "نية صلاة التهجد"),
            arabicText = "نَوَيْتُ أَنْ أُصَلِّيَ لِلَّهِ تَعَالَى رَكْعَتَيْ صَلَاةِ التَّهَجُّدِ مُتَوَجِّهًا إِلَى جِهَةِ الْكَعْبَةِ الشَّرِيفَةِ اللَّهُ أَكْبَرُ",
            pronunciationBn = "নাওয়াইতু আন উসাল্লিয়া লিল্লাহি তাআলা রাকআতাই সালাতিত তাহাজ্জুদি মুতাওয়াজ্জিহান ইলা জিহাতিল কাবাতিশ শারীফাতি আল্লাহু আকবার।",
            meaningBn = "আমি আল্লাহর সন্তুষ্টির উদ্দেশ্যে পবিত্র কাবা শরীফের দিকে মুখ করে দুই রাকাত তাহাজ্জুদ নামাজ আদায় করার নিয়ত করছি, আল্লাহু আকবার।",
            meaningEn = "I intend to pray two rakats of Tahajjud for the sake of Allah facing the Qiblah, Allahu Akbar.",
            meaningAr = "أصلي ركعتي تهجد خالصتين لله تعالى."
          ),
          NamazArabicBlock(
            label = NamazLocalizedText("Prophetic Dua When Waking for Tahajjud", "তাহাজ্জুদে জেগে নবীজির বিশেষ দোয়া", "دعاء النبي ﷺ في التهجد"),
            arabicText = "اللَّهُمَّ لَكَ الْحَمْدُ أَنْتَ قَيِّمُ السَّمَاوَاتِ وَالْأَرْضِ وَمَنْ فِيهِنَّ، وَلَكَ الْحَمْدُ أَنْتَ نُورُ السَّمَاوَاتِ وَالْأَرْضِ، أَنْتَ الْحَقُّ وَوَعْدُكَ الْحَقُّ",
            pronunciationBn = "আল্লাহুম্মা লাকাল হামদু আনতা ক্বাইয়্যিমুস সামাওয়াতি ওয়াল আরদি ওয়া মান ফীহিন্না, ওয়া লাকাল হামদু আনতা নূরুস সামাওয়াতি ওয়াল আরদি, আনতাল হাক্কু ওয়া ওয়াদুকাল হাক্ক।",
            meaningBn = "হে আল্লাহ! সমস্ত প্রশংসা আপনারই। আপনি আসমান-জমিন ও তন্মধ্যস্থ সবকিছুর ধারক ও নূর। আপনি চিরসত্য এবং আপনার প্রতিশ্রুতিও সত্য।",
            meaningEn = "O Allah, all praise is for You; You are the Sustainer and Light of the heavens and earth. You are the Truth and Your promise is true.",
            meaningAr = "ثناء نبوي عظيم عند قيام الليل للتهجد."
          )
        )
      )
    )
  )

  val category5SpecialPrayers = NamazCategory(
    id = "cat_special",
    numberBadge = "05",
    title = NamazLocalizedText(
      en = "5. Special & Exceptional Prayers",
      bn = "৫. বিশেষ ও ব্যতিক্রমধর্মী নামাজ",
      ar = "٥. الصلوات الخاصة والاستثنائية"
    ),
    subtitle = NamazLocalizedText(
      en = "Eid Prayer, Janaza & Others",
      bn = "ঈদের নামাজ, জানাজা ও অন্যান্য",
      ar = "صلاة العيد والجنازة وغيرها"
    ),
    iconEmoji = "🌟",
    accentColorHex = 0xFFD97706L,
    subSections = listOf(
      NamazSubSection(
        id = "special_eid",
        categoryId = "cat_special",
        title = NamazLocalizedText("Eid Prayer", "ঈদের নামাজ", "صلاة العيدين"),
        subtitle = NamazLocalizedText("2 Wajib rakats with 6 extra Takbeers & Takbeer Tashreeq", "৬ অতিরিক্ত তাকবীরসহ ২ রাকাত ওয়াজিব ঈদের নামাজ ও তাকবীরে তাশরীক", "ركعتان واجبتان بست تكبيرات زوائد"),
        iconEmoji = "🌙✨",
        badge = NamazLocalizedText("Featured Eid", "ঈদ বিশেষ", "مميز للعيد"),
        isFeatured = true,
        summary = NamazLocalizedText(
          en = "Eid-ul-Fitr & Eid-ul-Adha consist of 2 Wajib rakats in congregation without Azan or Iqamah, distinguished by 6 extra Wajib Takbeers (3 in 1st rakat before Qira'at, 3 in 2nd rakat after Qira'at before Ruku) followed by two Khutbahs.",
          bn = "ঈদুল ফিতর ও ঈদুল আজহার নামাজ আজান-ইকামত ছাড়া জামাতে ২ রাকাত ওয়াজিব। এতে ৬টি অতিরিক্ত তাকবীর রয়েছে—প্রথম রাকাতে কেরাতের আগে ৩টি এবং দ্বিতীয় রাকাতে কেরাতের পর রুকুর আগে ৩টি। নামাজ শেষে দুটি খুতবা শোনা সুন্নত।",
          ar = "صلاة العيدين ركعتان بلا أذان ولا إقامة، تشتمل على ست تكبيرات زوائد (ثلاث قبل القراءة في الأولى وثلاث بعد القراءة في الثانية) ثم خطبتين."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("1st Rakat: 3 Extra Takbeers Before Qira'at", "১ম রাকাত: ছানার পর কেরাতের আগে ৩ তাকবীর", "الركعة الأولى: ٣ تكبيرات قبل القراءة"),
            detail = NamazLocalizedText(
              en = "Say Takbeer Tahrimah, recite Sana, then raise hands and say 'Allahu Akbar' 3 times (dropping hands after first 2, folding after the 3rd), then Imam recites Al-Fatihah & Surah.",
              bn = "তাকবীরে তাহরীমা বলে হাত বেঁধে ছানা পড়ুন। এরপর পরপর ৩ বার হাত কান পর্যন্ত উঠিয়ে তাকবীর বলুন (প্রথম ২ বার হাত ছেড়ে দেবেন, ৩য় বার হাত বাঁধবেন)। অতঃপর ইমাম ফাতিহা ও সূরা পড়বেন।",
              ar = "بعد تكبيرة الإحرام ودعاء الاستفتاح، يُكبر ثلاثاً رافعاً يديه (يرسلهما في الأولى والثانية ويعقدهما في الثالثة) ثم يقرأ الإمام."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("2nd Rakat: 3 Extra Takbeers Before Ruku", "২য় রাকাত: কেরাতের পর রুকুর আগে ৩ তাকবীর", "الركعة الثانية: ٣ تكبيرات قبل الركوع"),
            detail = NamazLocalizedText(
              en = "After Imam finishes Al-Fatihah & Surah, raise hands and say 3 extra 'Allahu Akbar' (dropping hands each time), then say 4th 'Allahu Akbar' without raising hands to bow into Ruku.",
              bn = "দ্বিতীয় রাকাতে ইমামের কেরাত শেষ হলে রুকুতে যাওয়ার আগে ৩ বার হাত তুলে তাকবীর বলুন ও হাত ছেড়ে দিন। এরপর ৪র্থ তাকবীর বলে হাত না তুলেই রুকুতে যান।",
              ar = "بعد قراءة الفاتحة والسورة في الثانية، يُكبر ثلاثاً رافعاً يديه مع الإرسال، ثم يكبر للركوع."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("3. Etiquette & Eid Khutbah", "৩. ঈদগাহের সুন্নত ও খুতবা শোনা", "٣. سنن العيد والاستماع للخطبة"),
            detail = NamazLocalizedText(
              en = "Take Ghusl, wear clean clothes & Attar. Eat sweet dates before Eid-ul-Fitr prayer; fast until after Eid-ul-Adha prayer if sacrificing. Listen silently to both Khutbahs after Salam.",
              bn = "ঈদের দিন গোসল, উত্তম পোশাক ও সুগন্ধি ব্যবহার সুন্নত। ঈদুল ফিতরে নামাজের আগে মিষ্টি/খেজুর খাওয়া এবং ঈদুল আজহায় নামাজের পর খাওয়া সুন্নত। সালামের পর মনোযোগ দিয়ে খুতবা শুনুন।",
              ar = "يُسن الغسل والتطيب وتناول تمرات قبل الفطر وتأخيره للأضحى، والإنصات للخطبتين بعد الصلاة."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Eid Prayer Niyyah", "ঈদের নামাজের নিয়ত", "نية صلاة العيد"),
            arabicText = "نَوَيْتُ أَنْ أُصَلِّيَ لِلَّهِ تَعَالَى رَكْعَتَيْ صَلَاةِ الْعِيدِ وَاجِبَ اللَّهِ تَعَالَى مَعَ سِتِّ تَكْبِيرَاتٍ خَلْفَ هَذَا الْإِمَامِ اللَّهُ أَكْبَرُ",
            pronunciationBn = "নাওয়াইতু আন উসাল্লিয়া লিল্লাহি তাআলা রাকআতাই সালাতিল ঈদি ওয়াজিবাল্লাহি তাআলা মাআ সিত্তি তাকবীরাতি খালফা হাজাল ইমামি আল্লাহু আকবার।",
            meaningBn = "আমি আল্লাহর উদ্দেশ্যে ছয় তাকবীরের সাথে এই ইমামের পেছনে দুই রাকাত ঈদের ওয়াজিব নামাজ আদায়ের নিয়ত করছি, আল্লাহু আকবার।",
            meaningEn = "I intend to pray two Wajib rakats of Eid prayer with six extra Takbeers behind this Imam for Allah, Allahu Akbar.",
            meaningAr = "أصلي ركعتي العيد واجباً مع التكبيرات الست مأموماً خلف هذا الإمام."
          ),
          NamazArabicBlock(
            label = NamazLocalizedText("Takbeer of Eid & Tashreeq", "ঈদ ও তাশরীকের তাকবীর", "تكبيرات العيد والتشريق"),
            arabicText = "اللَّهُ أَكْبَرُ اللَّهُ أَكْبَرُ، لَا إِلَهَ إِلَّا اللَّهُ، وَاللَّهُ أَكْبَرُ اللَّهُ أَكْبَرُ، وَلِلَّهِ الْحَمْدُ",
            pronunciationBn = "আল্লাহু আকবার আল্লাহু আকবার, লা ইলাহা ইল্লাল্লাহু ওয়াল্লাহু আকবার, আল্লাহু আকবার ওয়া লিল্লাহিল হামদ।",
            meaningBn = "আল্লাহ মহান, আল্লাহ সর্বশ্রেষ্ঠ। আল্লাহ ছাড়া কোনো উপাস্য নেই। আল্লাহ সর্বশ্রেষ্ঠ এবং সমস্ত প্রশংসা কেবল আল্লাহরই।",
            meaningEn = "Allah is the Greatest, Allah is the Greatest. There is no deity except Allah. Allah is the Greatest, and all praise belongs to Allah.",
            meaningAr = "تعظيم الله وتوحيده وحمده في أيام العيد."
          )
        )
      ),
      NamazSubSection(
        id = "special_janaza",
        categoryId = "cat_special",
        title = NamazLocalizedText("Janaza (Funeral Prayer)", "জানাজার নামাজ", "صلاة الجنازة"),
        subtitle = NamazLocalizedText("4 Takbeers standing (NO Ruku or Sujood)", "রুকু-সিজদাহীন ৪ তাকবীরের জানাজা নামাজ ও দোয়া", "أربع تكبيرات قياماً بلا ركوع ولا سجود"),
        iconEmoji = "🤲",
        badge = NamazLocalizedText("Farz Kifayah", "ফরজে কিফায়া", "فرض كفاية"),
        summary = NamazLocalizedText(
          en = "Janaza is a communal obligation (Farz-e-Kifayah) performed entirely standing with 4 Takbeers — there is NO Ruku and NO Sujood.",
          bn = "জানাজার নামাজ ফরজে কিফায়া। এতে রুকু বা সিজদা নেই; পুরো নামাজ দাঁড়িয়ে ৪টি তাকবীরের মাধ্যমে আদায় করা হয়।",
          ar = "صلاة الجنازة فرض كفاية تُؤدى قياماً بأربع تكبيرات دون ركوع ولا سجود."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("Exact 4-Takbeer Structure", "জানাজার ৪ তাকবীরের ধারাবাহিক নিয়ম", "الخطوات الأربع لصلاة الجنازة"),
            detail = NamazLocalizedText(
              en = "• 1st Takbeer: Fold hands & recite Sana.\n• 2nd Takbeer: Recite Durood Ibrahim.\n• 3rd Takbeer: Recite Janaza Dua for deceased.\n• 4th Takbeer: Give Salam right & left.",
              bn = "• ১ম তাকবীর: হাত বেঁধে ছানা পাঠ (সুবহানাকা...)।\n• ২য় তাকবীর: দরূদে ইবরাহিম পাঠ।\n• ৩য় তাকবীর: মৃতের জন্য জানাজার দোয়া পাঠ।\n• ৪র্থ তাকবীর: হাত ছেড়ে দিয়ে ডানে ও বামে সালাম।",
              ar = "• التكبيرة ١: دعاء الاستفتاح • التكبيرة ٢: الصلاة الإبراهيمية • التكبيرة ٣: الدعاء للميت • التكبيرة ٤: السلام."
            ),
            isHighlight = true
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Janaza Dua (Adult)", "জানাজার দোয়া (প্রাপ্তবয়স্ক)", "دعاء الجنازة للبالغ"),
            arabicText = "اللَّهُمَّ اغْفِرْ لِحَيِّنَا وَمَيِّتِنَا وَشَاهِدِنَا وَغَائِبِنَا وَصَغِيرِنَا وَكَبِيرِنَا وَذَكَرِنَا وَأُنْثَانَا، اللَّهُمَّ مَنْ أَحْيَيْتَهُ مِنَّا فَأَحْيِهِ عَلَى الْإِسْلَامِ وَمَنْ تَوَفَّيْتَهُ مِنَّا فَتَوَفَّهُ عَلَى الْإِيمَانِ",
            pronunciationBn = "আল্লাহুম্মাগফির লি-হাইয়িনা ওয়া মাইয়িতিনা, ওয়া শাহিদিনা ওয়া গাইবিনা, ওয়া সাগীরিনা ওয়া কাবীরিনা, ওয়া জাকারিনা ওয়া উনসানা। আল্লাহুম্মা মান আহইয়াইতাহু মিন্না ফাআহইহি আলাল ইসলাম, ওয়া মান তাওয়াফফাইতাহু মিন্না ফাতাওয়াফফাহু আলাল ঈমান।",
            meaningBn = "হে আল্লাহ! আমাদের জীবিত ও মৃত, উপস্থিত ও অনুপস্থিত, ছোট ও বড় এবং নারী ও পুরুষ সকলকে ক্ষমা করুন। হে আল্লাহ! আমাদের যাঁকে জীবিত রাখেন তাঁকে ইসলামের ওপর জীবিত রাখুন এবং যাঁকে মৃত্যু দান করেন তাঁকে ঈমানের ওপর মৃত্যু দান করুন।",
            meaningEn = "O Allah, forgive our living and our dead, those present and absent, our young and old, our males and females. Keep those You keep alive upon Islam, and cause those You take away to die upon faith.",
            meaningAr = "طلب المغفرة لجميع المسلمين والثبات على الإسلام والإيمان."
          ),
          NamazArabicBlock(
            label = NamazLocalizedText("Janaza Dua (Child)", "জানাজার দোয়া (অপ্রাপ্তবয়স্ক শিশু)", "دعاء الجنازة للطفل"),
            arabicText = "اللَّهُمَّ اجْعَلْهُ لَنَا فَرَطًا وَاجْعَلْهُ لَنَا أَجْرًا وَذُخْرًا وَاجْعَلْهُ لَنَا شَافِعًا وَمُشَفَّعًا",
            pronunciationBn = "আল্লাহুম্মাজ আলহু লানা ফারাতাঁও ওয়াজ আলহু লানা আজরাওঁ ওয়া যুখরাওঁ ওয়াজ আলহু লানা শাফিআওঁ ওয়া মুশাফফাআ। (মেয়ে হলে 'হু'-এর স্থানে 'হা' পড়বেন)",
            meaningBn = "হে আল্লাহ! এ শিশুকে আমাদের জন্য অগ্রগামী, সওয়াব ও সঞ্চয়ের কারণ এবং আমাদের সুপারিশকারী ও যার সুপারিশ কবুল হয় এমন বানিয়ে দিন।",
            meaningEn = "O Allah, make this child a forerunner, a reward, a treasure, and an accepted intercessor for us.",
            meaningAr = "الدعاء بأن يكون الطفل فرطاً وشفيعاً لوالديه."
          )
        )
      ),
      NamazSubSection(
        id = "special_other",
        categoryId = "cat_special",
        title = NamazLocalizedText("Other Special Prayers", "অন্যান্য বিশেষ নামাজ", "صلوات خاصة أخرى"),
        subtitle = NamazLocalizedText("Tarawih, Salatul Istikhara & Salatul Tasbih", "তারাবীহ, ইস্তেখারা ও সালাতুত তাসবীহ নামাজের নিয়ম ও দোয়া", "التراويح والاستخارة وصلاة التسابيح"),
        iconEmoji = "📿",
        summary = NamazLocalizedText(
          en = "Master three treasured special prayers: Ramadan Tarawih (Sunnah Mu'akkadah), Salatul Istikhara for seeking Allah's best guidance, and Salatul Tasbih (300 Tasbeehs).",
          bn = "রমজানের ২০ রাকাত তারাবীহ, যেকোনো গুরুত্বপূর্ণ সিদ্ধান্তে কল্যাণ কামনায় ২ রাকাত ইস্তেখারা এবং ৪ রাকাত সালাতুত তাসবীহের পূর্ণাঙ্গ নিয়ম ও দোয়া এখানে দেওয়া হলো।",
          ar = "دليل شامل لصلاة التراويح في رمضان وصلاة الاستخارة لطلب الخيرة وصلاة التسابيح."
        ),
        rulePoints = listOf(
          NamazRulePoint(
            title = NamazLocalizedText("1. Tarawih Prayer (Ramadan)", "১. তারাবীহ নামাজ (রমজান)", "١. صلاة التراويح في رمضان"),
            detail = NamazLocalizedText(
              en = "20 rakats (or 8 minimum Sunnah practice) prayed 2-by-2 after Isha during Ramadan, pausing softly after every 4 rakats for Tasbeeh.",
              bn = "রমজানে ইশার পর ২-২ রাকাত করে মোট ২০ রাকাত তারাবীহ সুন্নতে মুয়াক্কাদা। প্রতি ৪ রাকাত পর সংক্ষিপ্ত বিশ্রাম নিয়ে তারাবীহের দোয়া পাঠ করা মুস্তাহাব।",
              ar = "تُصلى بعد العشاء في رمضان ركعتين ركعتين عشرين ركعة مع استراحة بعد كل أربع."
            ),
            isHighlight = true
          ),
          NamazRulePoint(
            title = NamazLocalizedText("2. Salatul Istikhara (Guidance)", "২. ইস্তেখারা নামাজ (সঠিক সিদ্ধান্ত)", "٢. صلاة الاستخارة"),
            detail = NamazLocalizedText(
              en = "Pray 2 Nafl rakats outside Makruh times, then praise Allah, send Durood, and recite Dua Al-Istikhara mentioning your decision.",
              bn = "যেকোনো বৈধ বড় সিদ্ধান্তের আগে ২ রাকাত নফল পড়ে সালাম ফিরিয়ে হামদ-দরূদসহ ইস্তেখারার দোয়া পড়ে আল্লাহর কাছে কল্যাণ কামনা করুন।",
              ar = "تُصلى ركعتان من غير الفريضة ثم يُدعى بدعاء الاستخارة المشهور طلباً للخير."
            )
          ),
          NamazRulePoint(
            title = NamazLocalizedText("3. Salatul Tasbih (300x Tasbeeh)", "৩. সালাতুত তাসবীহ (৩০০ বার তাসবীহ)", "٣. صلاة التسابيح (٣٠٠ تسبيحة)"),
            detail = NamazLocalizedText(
              en = "4 Nafl rakats reciting the 3rd Kalima Tamjeed 75 times per rakat: 15 after Qira'at, 10 in Ruku, 10 in Qawmah, 10 in 1st Sujood, 10 in Jalsah, 10 in 2nd Sujood, 10 sitting briefly before rising/Tashahhud.",
              bn = "৪ রাকাত নফলের প্রতি রাকাতে ৭৫ বার করে মোট ৩০০ বার 'তৃতীয় কালিমা' পড়তে হয়: কেরাতের পর দাঁড়িয়ে ১৫ বার, রুকুতে ১০, কওমায় ১০, ১ম সিজদায় ১০, জলসায় ১০, ২য় সিজদায় ১০ এবং সিজদা থেকে উঠে বসে ১০ বার।",
              ar = "أربع ركعات يُقال فيها التسبيح ٧٥ مرة في كل ركعة (المجموع ٣٠٠) في القيام والركوع والاعتدال والسجود والجلوس."
            )
          )
        ),
        arabicBlocks = listOf(
          NamazArabicBlock(
            label = NamazLocalizedText("Tarawih Tasbeeh (After every 4 Rakats)", "তারাবীহের দোয়া / তাসবীহ", "تسبيح التراويح"),
            arabicText = "سُبْحَانَ ذِي الْمُلْكِ وَالْمَلَكُوتِ، سُبْحَانَ ذِي الْعِزَّةِ وَالْعَظَمَةِ وَالْهَيْبَةِ وَالْقُدْرَةِ وَالْكِبْرِيَاءِ وَالْجَبَرُوتِ",
            pronunciationBn = "সুবহানা জিল মুলকি ওয়াল মালাকূত, সুবহানা জিল ইজ্জাতি ওয়াল আজামাতি ওয়াল হাইবাতি ওয়াল কুদরাতি ওয়াল কিবরিয়ায়ি ওয়াল জাবারূত...",
            meaningBn = "পবিত্রতা ঘোষণা করছি সেই আল্লাহর যিনি ইহকাল ও পরকালের মালিক; যিনি ইজ্জত, মহত্ত্ব, ক্ষমতা ও সর্বময় কর্তৃত্বের অধিকারী।",
            meaningEn = "Glory be to the Possessor of the Kingdom and Sovereignty, Honor, Greatness, Power, and Majesty.",
            meaningAr = "تنزيه الله مالك الملك والجبروت والعظمة."
          ),
          NamazArabicBlock(
            label = NamazLocalizedText("Dua Al-Istikhara (Core Portion)", "ইস্তেখারার দোয়া", "دعاء الاستخارة"),
            arabicText = "اللَّهُمَّ إِنِّي أَسْتَخِيرُكَ بِعِلْمِكَ وَأَسْتَقْدِرُكَ بِقُدْرَتِكَ وَأَسْأَلُكَ مِنْ فَضْلِكَ الْعَظِيمِ، فَإِنَّكَ تَقْدِرُ وَلَا أَقْدِرُ وَتَعْلَمُ وَلَا أَعْلَمُ وَأَنْتَ عَلَّامُ الْغُيُوبِ",
            pronunciationBn = "আল্লাহুম্মা ইন্নী আসতাখীরুকা বি-ইলমিকা ওয়া আসতাকদিরুকা বি-কুদরাতিকা ওয়া আসআলুকা মিন ফাদলিকাল আজীম, ফা-ইন্নাকা তাকদিরু ওয়া লা আকদিরু ওয়া তা'লামু ওয়া লা আ'লামু ওয়া আনতা আল্লামুল গুয়ূব।",
            meaningBn = "হে আল্লাহ! আমি আপনার জ্ঞানের মাধ্যমে কল্যাণ প্রার্থনা করছি ও আপনার শক্তির মাধ্যমে শক্তি চাইছি। নিশ্চয়ই আপনি সবকিছুর ক্ষমতা রাখেন ও সব জানেন; আমি জানি না। আপনিই অদৃশ্যের সর্বজ্ঞ।",
            meaningEn = "O Allah, I seek Your guidance by Your knowledge and strength by Your power; You have power and knowledge while I do not, and You are the Knower of the unseen.",
            meaningAr = "طلب الخيرة والتوفيق من الله العالم بكل غيب."
          ),
          NamazArabicBlock(
            label = NamazLocalizedText("Salatul Tasbih Core Tasbeeh (300x)", "সালাতুত তাসবীহের তাসবীহ", "تسبيح صلاة التسابيح"),
            arabicText = "سُبْحَانَ اللَّهِ وَالْحَمْدُ لِلَّهِ وَلَا إِلَهَ إِلَّا اللَّهُ وَاللَّهُ أَكْبَرُ",
            pronunciationBn = "সুবহানাল্লাহি ওয়ালহামদু লিল্লাহি ওয়া লা ইলাহা ইল্লাল্লাহু ওয়াল্লাহু আকবার।",
            meaningBn = "আল্লাহ পবিত্র, সমস্ত প্রশংসা আল্লাহর, আল্লাহ ছাড়া কোনো উপাস্য নেই এবং আল্লাহ সর্বশ্রেষ্ঠ।",
            meaningEn = "Glory be to Allah, all praise is for Allah, there is no god except Allah, and Allah is the Greatest.",
            meaningAr = "التسبيح والتحميد والتهليل والتكبير."
          )
        )
      )
    )
  )
}
