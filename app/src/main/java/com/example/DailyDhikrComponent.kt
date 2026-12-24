package com.example

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.theme.RoyalEmerald
import java.util.Calendar

enum class DhikrSourceType {
  QURANIC,
  MASNOON
}

data class DailyDhikrEntry(
  val id: String,
  val sourceType: DhikrSourceType,
  val titleEn: String,
  val titleBn: String,
  val titleAr: String,
  val referenceEn: String,
  val referenceBn: String,
  val referenceAr: String,
  val arabicText: String,
  val transliterationEn: String,
  val pronunciationBn: String,
  val translationEn: String,
  val translationBn: String,
  val translationAr: String
)

object DailyDhikrRepository {
  val entries: List<DailyDhikrEntry> = listOf(
    DailyDhikrEntry(
      id = "dd_1",
      sourceType = DhikrSourceType.QURANIC,
      titleEn = "Goodness in Both Worlds",
      titleBn = "দুনিয়া ও আখিরাতের কল্যাণের দোয়া",
      titleAr = "دعاء خير الدنيا والآخرة",
      referenceEn = "Quranic • Surah Al-Baqarah 2:201",
      referenceBn = "কুরআনিক • সূরা বাকারা ২:২০১",
      referenceAr = "قرآني • سورة البقرة ٢:٢٠١",
      arabicText = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ",
      transliterationEn = "Rabbana atina fid-dunya hasanatan wa fil-akhirati hasanatan wa qina azaban-nar.",
      pronunciationBn = "রাব্বানা আতিনা ফিদ্দুনইয়া হাসানাতাওঁ ওয়া ফিল আখিরাতি হাসানাতাওঁ ওয়া ক্বিনা আজাবান নার।",
      translationEn = "Our Lord, grant us good in this world and good in the Hereafter, and protect us from the torment of the Fire.",
      translationBn = "হে আমাদের প্রতিপালক! আমাদেরকে দুনিয়াতে কল্যাণ দান করুন এবং আখিরাতেও কল্যাণ দান করুন, আর আমাদেরকে জাহান্নামের শাস্তি থেকে রক্ষা করুন।",
      translationAr = "ربنا أعطنا في الدنيا عافية ورزقاً وفي الآخرة جنة ونعيمًا واحفظنا من النار."
    ),
    DailyDhikrEntry(
      id = "dd_2",
      sourceType = DhikrSourceType.MASNOON,
      titleEn = "Beloved & Heavy on the Scale",
      titleBn = "মিজানের পাল্লায় ভারী তাসবীহ",
      titleAr = "كلمتان ثقيلتان في الميزان",
      referenceEn = "Masnoon • Sahih al-Bukhari 6406",
      referenceBn = "মাসনূন • সহিহ বুখারি ৬৪০৬",
      referenceAr = "مأثور • صحيح البخاري ٦٤٠٦",
      arabicText = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، سُبْحَانَ اللَّهِ الْعَظِيمِ",
      transliterationEn = "Subhanallahi wa bihamdihi, Subhanallahil Adheem.",
      pronunciationBn = "সুবহানাল্লাহি ওয়া বিহামদিহি, সুবহানাল্লাহিল আজীম।",
      translationEn = "Glory be to Allah and praise Him; Glory be to Allah, the Almighty.",
      translationBn = "আল্লাহর পবিত্রতা ও প্রশংসা ঘোষণা করছি, মহান আল্লাহর পবিত্রতা বর্ণনা করছি।",
      translationAr = "تنزيه الله وحمده؛ كلمتان خفيفتان على اللسان حبيبتان إلى الرحمن."
    ),
    DailyDhikrEntry(
      id = "dd_3",
      sourceType = DhikrSourceType.QURANIC,
      titleEn = "Increase in Knowledge",
      titleBn = "ইলম ও প্রজ্ঞা বৃদ্ধির দোয়া",
      titleAr = "دعاء طلب العلم والهداية",
      referenceEn = "Quranic • Surah Ta-Ha 20:114",
      referenceBn = "কুরআনিক • সূরা ত্ব-হা ২০:১১৪",
      referenceAr = "قرآني • سورة طه ٢٠:١١٤",
      arabicText = "رَّبِّ زِدْنِي عِلْمًا",
      transliterationEn = "Rabbi zidni ilma.",
      pronunciationBn = "রাব্বি জিদনী ইলমা।",
      translationEn = "My Lord, increase me in knowledge.",
      translationBn = "হে আমার প্রতিপালক! আমার জ্ঞান বৃদ্ধি করে দিন।",
      translationAr = "رب زدني علماً نافعاً وفهماً سديداً."
    ),
    DailyDhikrEntry(
      id = "dd_4",
      sourceType = DhikrSourceType.MASNOON,
      titleEn = "Help in Remembrance & Worship",
      titleBn = "জিকির, শুকরিয়া ও সুন্দর ইবাদতের দোয়া",
      titleAr = "دعاء الإعانة على الذكر والشكر",
      referenceEn = "Masnoon • Sunan Abi Dawud 1522",
      referenceBn = "মাসনূন • সুনানে আবু দাউদ ১৫২২",
      referenceAr = "مأثور • سنن أبي داود ١٥٢٢",
      arabicText = "اللَّهُمَّ أَعِنِّي عَلَى ذِكْرِكَ وَشُكْرِكَ وَحُسْنِ عِبَادَتِكَ",
      transliterationEn = "Allahumma a'inni ala dhikrika wa shukrika wa husni ibadatik.",
      pronunciationBn = "আল্লাহুম্মা আ-ইন্নী আলা জিকরিকা ওয়া শুকরিকা ওয়া হুসনি ইবাদাতিক।",
      translationEn = "O Allah, help me to remember You, thank You, and worship You in the best manner.",
      translationBn = "হে আল্লাহ! আপনার জিকির করতে, আপনার কৃতজ্ঞতা আদায় করতে ও সুন্দরভাবে আপনার ইবাদত করতে আমাকে সাহায্য করুন।",
      translationAr = "يا الله أعنّي ووفقني لذكرك وشكرك وإتقان عبادتك."
    ),
    DailyDhikrEntry(
      id = "dd_5",
      sourceType = DhikrSourceType.QURANIC,
      titleEn = "Mercy for Parents",
      titleBn = "পিতা-মাতার জন্য কুরআনিক দোয়া",
      titleAr = "الدعاء للوالدين بالرحمة",
      referenceEn = "Quranic • Surah Al-Isra 17:24",
      referenceBn = "কুরআনিক • সূরা বনি ইসরাঈল ১৭:২৪",
      referenceAr = "قرآني • سورة الإسراء ١٧:٢٤",
      arabicText = "رَّبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
      transliterationEn = "Rabbir hamhuma kama rabbayani saghira.",
      pronunciationBn = "রাব্বির হামহুমা কামা রাব্বায়ানী সাগীরা।",
      translationEn = "My Lord, have mercy upon them as they raised me when I was small.",
      translationBn = "হে আমার রব! তাঁদের উভয়ের ওপর দয়া করুন, যেমন তাঁরা আমাকে শৈশবে লালন-পালন করেছেন।",
      translationAr = "رب اغفر لوالديّ وارحمهما كما تعبا في تربيتي صغيراً."
    ),
    DailyDhikrEntry(
      id = "dd_6",
      sourceType = DhikrSourceType.MASNOON,
      titleEn = "Steadfastness of the Heart",
      titleBn = "দ্বীনের ওপর অন্তরের দৃঢ়তার দোয়া",
      titleAr = "دعاء الثبات على الدين",
      referenceEn = "Masnoon • Jami at-Tirmidhi 2140",
      referenceBn = "মাসনূন • তিরমিযী ২১৪০",
      referenceAr = "مأثور • جامع الترمذي ٢١٤٠",
      arabicText = "يَا مُقَلِّبَ الْقُلُوبِ ثَبِّتْ قَلْبِي عَلَى دِينِكَ",
      transliterationEn = "Ya Muqallibal-qulub, thabbit qalbi ala dinik.",
      pronunciationBn = "ইয়া মুক্বাল্লিবাল ক্বুলূব, সাব্বিত ক্বালবী আলা দীনিক।",
      translationEn = "O Turner of hearts, keep my heart firm upon Your religion.",
      translationBn = "হে অন্তরসমূহের পরিবর্তনকারী! আমার অন্তরকে আপনার দ্বীনের ওপর অবিচল রাখুন।",
      translationAr = "يا مصرف القلوب ثبت قلبي على الإسلام والإيمان."
    ),
    DailyDhikrEntry(
      id = "dd_7",
      sourceType = DhikrSourceType.QURANIC,
      titleEn = "Ease in Speech & Work",
      titleBn = "কাজ ও কথা সহজ হওয়ার দোয়া",
      titleAr = "دعاء تيسير الأمر وانشراح الصدر",
      referenceEn = "Quranic • Surah Ta-Ha 20:25-28",
      referenceBn = "কুরআনিক • সূরা ত্ব-হা ২০:২৫-২৮",
      referenceAr = "قرآني • سورة طه ٢٠:٢٥-٢٨",
      arabicText = "رَبِّ اشْرَحْ لِي صَدْرِي وَيَسِّرْ لِي أَمْرِي",
      transliterationEn = "Rabbish rahli sadri wa yassir li amri.",
      pronunciationBn = "রাব্বিশ রাহলী সাদরী ওয়া ইয়াসসির লী আমরী।",
      translationEn = "My Lord, expand for me my chest and ease my task for me.",
      translationBn = "হে আমার রব! আমার বক্ষ প্রশস্ত করে দিন এবং আমার কাজ সহজ করে দিন।",
      translationAr = "رب وسّع صدري ويسّر أمري وبارك في عملي."
    ),
    DailyDhikrEntry(
      id = "dd_8",
      sourceType = DhikrSourceType.MASNOON,
      titleEn = "Forgiveness & Wellbeing",
      titleBn = "পাপমুক্তি, হেদায়েত ও সুস্থতার দোয়া",
      titleAr = "دعاء المغفرة والرحمة والرزق",
      referenceEn = "Masnoon • Sahih Muslim 2697",
      referenceBn = "মাসনূন • সহিহ মুসলিম ২৬৯৭",
      referenceAr = "مأثور • صحيح مسلم ٢٦٩٧",
      arabicText = "اللَّهُمَّ اغْفِرْ لِي وَارْحَمْنِي وَاهْدِنِي وَعَافِنِي وَارْزُقْنِي",
      transliterationEn = "Allahummaghfir li warhamni wahdini wa'afini warzuqni.",
      pronunciationBn = "আল্লাহুম্মাগফির লী ওয়ারহামনী ওয়াহদিনী ওয়া-আফিনী ওয়ারজুক্বনী।",
      translationEn = "O Allah, forgive me, have mercy on me, guide me, grant me health, and provide for me.",
      translationBn = "হে আল্লাহ! আমাকে ক্ষমা করুন, দয়া করুন, সঠিক পথ দেখান, সুস্থতা ও হালাল রিজিক দান করুন।",
      translationAr = "دعاء جامع لخيري الدنيا والآخرة بالمغفرة والهداية والعافية."
    ),
    DailyDhikrEntry(
      id = "dd_9",
      sourceType = DhikrSourceType.QURANIC,
      titleEn = "Relief from Distress (Dua Yunus)",
      titleBn = "বিপদ থেকে মুক্তির দোয়া (দোয়ায়ে ইউনুস)",
      titleAr = "دعاء الكرب (لا إله إلا أنت سبحانك)",
      referenceEn = "Quranic • Surah Al-Anbiya 21:87",
      referenceBn = "কুরআনিক • সূরা আম্বিয়া ২১:৮৭",
      referenceAr = "قرآني • سورة الأنبياء ٢١:٨٧",
      arabicText = "لَا إِلَهَ إِلَّا أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ",
      transliterationEn = "La ilaha illa Anta subhanaka inni kuntu minaz-zalimin.",
      pronunciationBn = "লা ইলাহা ইল্লা আনতা সুবহানাকা ইন্নী কুনতু মিনাজ জ্বালিমীন।",
      translationEn = "There is no deity except You; exalted are You. Indeed, I have been of the wrongdoers.",
      translationBn = "আপনি ছাড়া কোনো উপাস্য নেই, আপনি পবিত্র ও মহান; নিশ্চয়ই আমি অন্যায়কারীদের অন্তর্ভুক্ত ছিলাম।",
      translationAr = "اعتراف بالتقصير وتنزيه الله وتوحيده عند الشدائد."
    ),
    DailyDhikrEntry(
      id = "dd_10",
      sourceType = DhikrSourceType.MASNOON,
      titleEn = "Protection & Peaceful Morning",
      titleBn = "পূর্ণ সুরক্ষার সকাল-সন্ধ্যার জিকির",
      titleAr = "أذكار الحفظ في الصباح والمساء",
      referenceEn = "Masnoon • Sunan Abi Dawud 5088",
      referenceBn = "মাসনূন • সুনানে আবু দাউদ ৫০৮৮",
      referenceAr = "مأثور • سنن أبي داود ٥٠٨٨",
      arabicText = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
      transliterationEn = "Bismillahil-ladhi la yadurru ma'asmihi shay'un fil-ardi wa la fis-sama'i wa Huwas-Sami'ul-Alim.",
      pronunciationBn = "বিসমিল্লাহিল্লাযী লা ইয়াদুররু মাআসমিহী শাইউন ফিল আরদি ওয়া লা ফিস সামায়ি ওয়া হুওয়াস সামীউল আলীম।",
      translationEn = "In the name of Allah, with whose name nothing on earth or in heaven can harm, and He is All-Hearing, All-Knowing.",
      translationBn = "সেই আল্লাহর নামে শুরু করছি, যাঁর নামের বরকতে আসমান ও জমিনের কোনো কিছুই ক্ষতি করতে পারে না; তিনি সর্বশ্রোতা ও সর্বজ্ঞ।",
      translationAr = "تحصين نبوي عظيم يحفظ القارئ من كل سوء بإذن الله."
    )
  )

  fun getDailyIndex(calendar: Calendar = Calendar.getInstance()): Int {
    val seed = calendar.get(Calendar.YEAR) * 366 + calendar.get(Calendar.DAY_OF_YEAR)
    return (seed % entries.size).let { if (it < 0) it + entries.size else it }
  }

  fun getDailyEntry(calendar: Calendar = Calendar.getInstance()): DailyDhikrEntry =
    entries[getDailyIndex(calendar)]
}

@Composable
fun DailyDhikrCard(
  selectedLang: String,
  soundManager: SoundManager,
  modifier: Modifier = Modifier
) {
  val initialDailyIndex = remember { DailyDhikrRepository.getDailyIndex() }
  var currentIndex by remember { mutableIntStateOf(initialDailyIndex) }
  var activeAudioLang by remember { mutableStateOf<String?>(null) }

  val isAudioPlaying by soundManager.isPlayingStateFlow.collectAsStateWithLifecycle()
  val effectivePlayingLang = if (isAudioPlaying) activeAudioLang else null

  val entry = DailyDhikrRepository.entries[currentIndex]

  val cardTitle = when (selectedLang) {
    "EN" -> "Daily Dhikr"
    "AR" -> "الذكر اليومي"
    else -> "দৈনিক যিকির"
  }

  val sourceLabel = when (entry.sourceType) {
    DhikrSourceType.QURANIC -> when (selectedLang) {
      "EN" -> "Quranic Dua"
      "AR" -> "دعاء قرآني"
      else -> "কুরআনিক দোয়া"
    }
    DhikrSourceType.MASNOON -> when (selectedLang) {
      "EN" -> "Masnoon Dua"
      "AR" -> "دعاء مأثور"
      else -> "মাসনূন দোয়া"
    }
  }

  val duaTitle = when (selectedLang) {
    "EN" -> entry.titleEn
    "AR" -> entry.titleAr
    else -> entry.titleBn
  }

  val duaReference = when (selectedLang) {
    "EN" -> entry.referenceEn
    "AR" -> entry.referenceAr
    else -> entry.referenceBn
  }

  Card(
    shape = RoundedCornerShape(22.dp),
    colors = CardDefaults.cardColors(containerColor = Color.White),
    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
    border = BorderStroke(1.dp, Color(0xFFA7F3D0)),
    modifier = modifier
      .fillMaxWidth()
      .testTag("daily_dhikr_card")
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      // Emerald Gradient Header Strip
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .background(
            Brush.horizontalGradient(
              listOf(Color(0xFF065F46), Color(0xFF047857), Color(0xFF059669))
            )
          )
          .padding(horizontal = 16.dp, vertical = 11.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          modifier = Modifier.weight(1f)
        ) {
          Surface(
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.18f),
            modifier = Modifier.size(34.dp)
          ) {
            Box(contentAlignment = Alignment.Center) {
              Text(text = "📿", fontSize = 16.sp)
            }
          }
          Spacer(modifier = Modifier.width(10.dp))
          Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
              Text(
                text = cardTitle,
                style = TextStyle(
                  fontSize = 15.5.sp,
                  fontWeight = FontWeight.Bold,
                  color = Color.White
                ),
                maxLines = 1,
                softWrap = false
              )
              Spacer(modifier = Modifier.width(8.dp))
              Surface(
                shape = RoundedCornerShape(6.dp),
                color = Color(0xFFFDE68A).copy(alpha = 0.24f),
                border = BorderStroke(0.7.dp, Color(0xFFFDE68A).copy(alpha = 0.65f))
              ) {
                Text(
                  text = sourceLabel,
                  style = TextStyle(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFEF3C7)
                  ),
                  modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                  maxLines = 1,
                  softWrap = false
                )
              }
            }
            Text(
              text = duaReference,
              style = TextStyle(fontSize = 11.sp, color = Color.White.copy(alpha = 0.85f)),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
        }

        IconButton(
          onClick = {
            soundManager.stopAudio()
            activeAudioLang = null
            currentIndex = (currentIndex + 1) % DailyDhikrRepository.entries.size
          },
          modifier = Modifier
            .size(48.dp)
            .testTag("btn_daily_dhikr_next")
        ) {
          Icon(
            imageVector = Icons.Default.Refresh,
            contentDescription = when (selectedLang) {
              "EN" -> "Next Daily Dhikr"
              "AR" -> "الذكر التالي"
              else -> "পরবর্তী দোয়া"
            },
            tint = Color.White
          )
        }
      }

      // Dua Body Content
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 16.dp, vertical = 14.dp)
      ) {
        Text(
          text = duaTitle,
          style = TextStyle(
            fontSize = 14.5.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF064E3B)
          )
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Arabic Verse / Masnoon Phrase Card
        Surface(
          shape = RoundedCornerShape(14.dp),
          color = Color(0xFFF0FDF4),
          border = BorderStroke(1.dp, Color(0xFFBBF7D0)),
          modifier = Modifier.fillMaxWidth()
        ) {
          Text(
            text = entry.arabicText,
            style = TextStyle(
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = RoyalEmerald,
              fontFamily = FontFamily.Serif,
              lineHeight = 31.sp,
              textAlign = TextAlign.Center
            ),
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 14.dp, vertical = 12.dp)
              .testTag("daily_dhikr_arabic")
          )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Pronunciation & Meaning according to active language
        Text(
          text = when (selectedLang) {
            "EN" -> entry.transliterationEn
            "AR" -> entry.translationAr
            else -> entry.pronunciationBn
          },
          style = TextStyle(
            fontSize = 12.5.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1E3A8A),
            lineHeight = 18.sp
          )
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
          text = when (selectedLang) {
            "EN" -> entry.translationEn
            "AR" -> entry.pronunciationBn
            else -> entry.translationBn
          },
          style = TextStyle(
            fontSize = 12.5.sp,
            color = Color(0xFF334155),
            lineHeight = 18.sp
          )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Audio Pronunciation Label
        Text(
          text = when (selectedLang) {
            "EN" -> "Audio Pronunciation"
            "AR" -> "النطق الصوتي"
            else -> "অডিও উচ্চারণ শুনুন"
          },
          style = TextStyle(
            fontSize = 11.5.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF475569)
          )
        )

        Spacer(modifier = Modifier.height(6.dp))

        // 3 Language Audio Pronunciation Buttons (English, Bengali, Arabic)
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
          DhikrAudioChip(
            label = "العربية",
            langCode = "AR",
            isPlaying = effectivePlayingLang == "AR",
            contentDescription = when (selectedLang) {
              "EN" -> "Play Arabic pronunciation"
              "AR" -> "تشغيل النطق العربي"
              else -> "আরবি উচ্চারণ শুনুন"
            },
            onClick = {
              if (effectivePlayingLang == "AR") {
                soundManager.stopAudio()
                activeAudioLang = null
              } else {
                activeAudioLang = "AR"
                soundManager.playLocalizedPronunciation(
                  text = entry.arabicText,
                  langCode = "AR",
                  onComplete = { activeAudioLang = null }
                )
              }
            },
            modifier = Modifier
              .weight(1f)
              .testTag("btn_dhikr_audio_ar")
          )

          DhikrAudioChip(
            label = "বাংলা",
            langCode = "BN",
            isPlaying = effectivePlayingLang == "BN",
            contentDescription = when (selectedLang) {
              "EN" -> "Play Bengali pronunciation"
              "AR" -> "تشغيل النطق البنغالي"
              else -> "বাংলা উচ্চারণ শুনুন"
            },
            onClick = {
              if (effectivePlayingLang == "BN") {
                soundManager.stopAudio()
                activeAudioLang = null
              } else {
                activeAudioLang = "BN"
                soundManager.playLocalizedPronunciation(
                  text = entry.pronunciationBn,
                  langCode = "BN",
                  fallbackEnglishText = entry.transliterationEn,
                  onComplete = { activeAudioLang = null }
                )
              }
            },
            modifier = Modifier
              .weight(1f)
              .testTag("btn_dhikr_audio_bn")
          )

          DhikrAudioChip(
            label = "English",
            langCode = "EN",
            isPlaying = effectivePlayingLang == "EN",
            contentDescription = when (selectedLang) {
              "EN" -> "Play English pronunciation"
              "AR" -> "تشغيل النطق الإنجليزي"
              else -> "ইংরেজি উচ্চারণ শুনুন"
            },
            onClick = {
              if (effectivePlayingLang == "EN") {
                soundManager.stopAudio()
                activeAudioLang = null
              } else {
                activeAudioLang = "EN"
                soundManager.playLocalizedPronunciation(
                  text = "${entry.transliterationEn} ${entry.translationEn}",
                  langCode = "EN",
                  onComplete = { activeAudioLang = null }
                )
              }
            },
            modifier = Modifier
              .weight(1f)
              .testTag("btn_dhikr_audio_en")
          )
        }
      }
    }
  }
}

@Composable
private fun DhikrAudioChip(
  label: String,
  langCode: String,
  isPlaying: Boolean,
  contentDescription: String,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    shape = RoundedCornerShape(12.dp),
    color = if (isPlaying) RoyalEmerald else Color(0xFFF8FAFC),
    border = BorderStroke(
      width = 1.dp,
      color = if (isPlaying) RoyalEmerald else Color(0xFFCBD5E1)
    ),
    modifier = modifier
      .defaultMinSize(minHeight = 48.dp)
      .clip(RoundedCornerShape(12.dp))
      .clickable(onClick = onClick)
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 8.dp, vertical = 10.dp),
      horizontalArrangement = Arrangement.Center,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Icon(
        imageVector = if (isPlaying) Icons.Default.Stop else Icons.AutoMirrored.Filled.VolumeUp,
        contentDescription = contentDescription,
        tint = if (isPlaying) Color.White else RoyalEmerald,
        modifier = Modifier.size(16.dp)
      )
      Spacer(modifier = Modifier.width(5.dp))
      Text(
        text = label,
        style = TextStyle(
          fontSize = 12.5.sp,
          fontWeight = FontWeight.Bold,
          color = if (isPlaying) Color.White else Color(0xFF1E293B)
        ),
        maxLines = 1,
        softWrap = false,
        overflow = TextOverflow.Ellipsis
      )
    }
  }
}
