package com.alquran.assudais.Utilities;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.widget.Toast;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.alquran.assudais.R;

public final class CommonUtilities {

    public static final String SALAAMSOUND = "SALAAMSOUND";
    public static MediaPlayer mediaPlayer;

    public static boolean isConnectionAvailable(Context ctx) {
        //boolean bConnection = false;
        ConnectivityManager connMgr = (ConnectivityManager) ctx.getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = connMgr.getActiveNetworkInfo();
        return networkInfo != null && networkInfo.isConnected();
    }

    public static void ShowToastMessage(Context mContext, String xMessage) {
        Toast mToast = Toast.makeText(mContext, xMessage, Toast.LENGTH_SHORT);
//        mToast.setGravity(Gravity.CENTER, 0, 0);
        mToast.show();
    }

    public static void onCall(String number, Activity thiss) {
        Intent callIntent = new Intent(Intent.ACTION_CALL); //use ACTION_CALL class
        callIntent.setData(Uri.parse("tel:" + number));    //this is the phone number calling
        //check permission
        //If the device is running Android 6.0 (API level 23) and the app's targetSdkVersion is 23 or higher,
        //the system asks the user to grant approval.
        if (ActivityCompat.checkSelfPermission(thiss, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
            //request permission from user if the app hasn't got the required permission
            ActivityCompat.requestPermissions(thiss,
                    new String[]{Manifest.permission.CALL_PHONE},   //request specific permission from user
                    10);
        } else {     //have got permission
            try {
                thiss.startActivity(callIntent);  //call activity and make phone call
            } catch (android.content.ActivityNotFoundException ex) {
                Toast.makeText(thiss, "yourActivity is not founded", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public static boolean checkPermissions(Context context) {
        return ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(this, Manifest.permission.RECEIVE_SMS) != PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(this, Manifest.permission.READ_SMS) != PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
                && ContextCompat.checkSelfPermission(context, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED;
    }

    public static void getPermissions(Context context, Activity activity) {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(context, Manifest.permission.RECEIVE_SMS) != PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(context, Manifest.permission.READ_SMS) != PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(context, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
//                || ContextCompat.checkSelfPermission(context, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED
                || ContextCompat.checkSelfPermission(context, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(activity,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION,
//                            Manifest.permission.READ_SMS,
//                            Manifest.permission.RECEIVE_SMS,
//                            Manifest.permission.CAMERA,
//                            Manifest.permission.WRITE_EXTERNAL_STORAGE,
//                            Manifest.permission.READ_EXTERNAL_STORAGE,
                            Manifest.permission.CALL_PHONE}, 456);
        }
    }

    public static MediaPlayer getSurah(Context context, String selectedSurahName) {
        MediaPlayer mPlayer2 = switch (selectedSurahName) {
            case "s1" -> MediaPlayer.create(context, R.raw.s1);
            case "s2" -> MediaPlayer.create(context, R.raw.s2);
            case "s3" -> MediaPlayer.create(context, R.raw.s3);
            case "s4" -> MediaPlayer.create(context, R.raw.s4);
            case "s5" -> MediaPlayer.create(context, R.raw.s5);
            case "s6" -> MediaPlayer.create(context, R.raw.s6);
            case "s7" -> MediaPlayer.create(context, R.raw.s7);
            case "s8" -> MediaPlayer.create(context, R.raw.s8);
            case "s9" -> MediaPlayer.create(context, R.raw.s9);
            case "s10" -> MediaPlayer.create(context, R.raw.s10);
            case "s11" -> MediaPlayer.create(context, R.raw.s11);
            case "s12" -> MediaPlayer.create(context, R.raw.s12);
            case "s13" -> MediaPlayer.create(context, R.raw.s13);
            case "s14" -> MediaPlayer.create(context, R.raw.s14);
            case "s15" -> MediaPlayer.create(context, R.raw.s15);
            case "s16" -> MediaPlayer.create(context, R.raw.s16);
            case "s17" -> MediaPlayer.create(context, R.raw.s17);
            case "s18" -> MediaPlayer.create(context, R.raw.s18);
            case "s19" -> MediaPlayer.create(context, R.raw.s19);
            case "s20" -> MediaPlayer.create(context, R.raw.s20);
            case "s21" -> MediaPlayer.create(context, R.raw.s21);
            case "s22" -> MediaPlayer.create(context, R.raw.s22);
            case "s23" -> MediaPlayer.create(context, R.raw.s23);
            case "s24" -> MediaPlayer.create(context, R.raw.s24);
            case "s25" -> MediaPlayer.create(context, R.raw.s25);
            case "s26" -> MediaPlayer.create(context, R.raw.s26);
            case "s27" -> MediaPlayer.create(context, R.raw.s27);
            case "s28" -> MediaPlayer.create(context, R.raw.s28);
            case "s29" -> MediaPlayer.create(context, R.raw.s29);
            case "s30" -> MediaPlayer.create(context, R.raw.s30);
            case "s31" -> MediaPlayer.create(context, R.raw.s31);
            case "s32" -> MediaPlayer.create(context, R.raw.s32);
            case "s33" -> MediaPlayer.create(context, R.raw.s33);
            case "s34" -> MediaPlayer.create(context, R.raw.s34);
            case "s35" -> MediaPlayer.create(context, R.raw.s35);
            case "s36" -> MediaPlayer.create(context, R.raw.s36);
            case "s37" -> MediaPlayer.create(context, R.raw.s37);
            case "s38" -> MediaPlayer.create(context, R.raw.s38);
            case "s39" -> MediaPlayer.create(context, R.raw.s39);
            case "s40" -> MediaPlayer.create(context, R.raw.s40);
            case "s41" -> MediaPlayer.create(context, R.raw.s41);
            case "s42" -> MediaPlayer.create(context, R.raw.s42);
            case "s43" -> MediaPlayer.create(context, R.raw.s43);
            case "s44" -> MediaPlayer.create(context, R.raw.s44);
            case "s45" -> MediaPlayer.create(context, R.raw.s45);
            case "s46" -> MediaPlayer.create(context, R.raw.s46);
            case "s47" -> MediaPlayer.create(context, R.raw.s47);
            case "s48" -> MediaPlayer.create(context, R.raw.s48);
            case "s49" -> MediaPlayer.create(context, R.raw.s49);
            case "s50" -> MediaPlayer.create(context, R.raw.s50);
            case "s51" -> MediaPlayer.create(context, R.raw.s51);
            case "s52" -> MediaPlayer.create(context, R.raw.s52);
            case "s53" -> MediaPlayer.create(context, R.raw.s53);
            case "s54" -> MediaPlayer.create(context, R.raw.s54);
            case "s55" -> MediaPlayer.create(context, R.raw.s55);
            case "s56" -> MediaPlayer.create(context, R.raw.s56);
            case "s57" -> MediaPlayer.create(context, R.raw.s57);
            case "s58" -> MediaPlayer.create(context, R.raw.s58);
            case "s59" -> MediaPlayer.create(context, R.raw.s59);
            case "s60" -> MediaPlayer.create(context, R.raw.s60);
            case "s61" -> MediaPlayer.create(context, R.raw.s61);
            case "s62" -> MediaPlayer.create(context, R.raw.s62);
            case "s63" -> MediaPlayer.create(context, R.raw.s63);
            case "s64" -> MediaPlayer.create(context, R.raw.s64);
            case "s65" -> MediaPlayer.create(context, R.raw.s65);
            case "s66" -> MediaPlayer.create(context, R.raw.s66);
            case "s67" -> MediaPlayer.create(context, R.raw.s67);
            case "s68" -> MediaPlayer.create(context, R.raw.s68);
            case "s69" -> MediaPlayer.create(context, R.raw.s69);
            case "s70" -> MediaPlayer.create(context, R.raw.s70);
            case "s71" -> MediaPlayer.create(context, R.raw.s71);
            case "s72" -> MediaPlayer.create(context, R.raw.s72);
            case "s73" -> MediaPlayer.create(context, R.raw.s73);
            case "s74" -> MediaPlayer.create(context, R.raw.s74);
            case "s75" -> MediaPlayer.create(context, R.raw.s75);
            case "s76" -> MediaPlayer.create(context, R.raw.s76);
            case "s77" -> MediaPlayer.create(context, R.raw.s77);
            case "s78" -> MediaPlayer.create(context, R.raw.s78);
            case "s79" -> MediaPlayer.create(context, R.raw.s79);
            case "s80" -> MediaPlayer.create(context, R.raw.s80);
            case "s81" -> MediaPlayer.create(context, R.raw.s81);
            case "s82" -> MediaPlayer.create(context, R.raw.s82);
            case "s83" -> MediaPlayer.create(context, R.raw.s83);
            case "s84" -> MediaPlayer.create(context, R.raw.s84);
            case "s85" -> MediaPlayer.create(context, R.raw.s85);
            case "s86" -> MediaPlayer.create(context, R.raw.s86);
            case "s87" -> MediaPlayer.create(context, R.raw.s87);
            case "s88" -> MediaPlayer.create(context, R.raw.s88);
            case "s89" -> MediaPlayer.create(context, R.raw.s89);
            case "s90" -> MediaPlayer.create(context, R.raw.s90);
            case "s91" -> MediaPlayer.create(context, R.raw.s91);
            case "s92" -> MediaPlayer.create(context, R.raw.s92);
            case "s93" -> MediaPlayer.create(context, R.raw.s93);
            case "s94" -> MediaPlayer.create(context, R.raw.s94);
            case "s95" -> MediaPlayer.create(context, R.raw.s95);
            case "s96" -> MediaPlayer.create(context, R.raw.s96);
            case "s97" -> MediaPlayer.create(context, R.raw.s97);
            case "s98" -> MediaPlayer.create(context, R.raw.s98);
            case "s99" -> MediaPlayer.create(context, R.raw.s99);
            case "s100" -> MediaPlayer.create(context, R.raw.s100);
            case "s101" -> MediaPlayer.create(context, R.raw.s101);
            case "s102" -> MediaPlayer.create(context, R.raw.s102);
            case "s103" -> MediaPlayer.create(context, R.raw.s103);
            case "s104" -> MediaPlayer.create(context, R.raw.s104);
            case "s105" -> MediaPlayer.create(context, R.raw.s105);
            case "s106" -> MediaPlayer.create(context, R.raw.s106);
            case "s107" -> MediaPlayer.create(context, R.raw.s107);
            case "s108" -> MediaPlayer.create(context, R.raw.s108);
            case "s109" -> MediaPlayer.create(context, R.raw.s109);
            case "s110" -> MediaPlayer.create(context, R.raw.s110);
            case "s111" -> MediaPlayer.create(context, R.raw.s111);
            case "s112" -> MediaPlayer.create(context, R.raw.s112);
            case "s113" -> MediaPlayer.create(context, R.raw.s113);
            case "s114" -> MediaPlayer.create(context, R.raw.s114);
            default -> MediaPlayer.create(context, R.raw.s1);
        };
        return mPlayer2;
    }

    public static String getSurahRomanTitles(int i) {
        String[] romanTitles = {"Al-Fatihah", "Al-Baqarah", "Al-'Imran", "An-Nisa'", "Al-Ma'idah", "Al-An'am", "Al-A'raf", "Al-Anfal",
                "Al-Bara'at / At-Taubah", "Yunus", "Hud", "Yusuf", "Ar-Ra'd", "Ibrahim", "Al-Hijr", "An-Nahl", "al-Isra'", "Al-Kahf",
                "Maryam", "Ta Ha", "Al-Anbiya'", "Al-Hajj", "Al-Mu'minun", "An-Nur", "Al-Furqan", "Ash-Shu'ara'", "An-Naml", "Al-Qasas", "Al-'Ankabut",
                "Ar-Rum", "Luqman", "As-Sajdah", "Al-Ahzab", "Al-Saba'", "Al-Fatir / Al-Mala'ikah", "Ya Sin", "As-Saffat", "Sad", "Az-Zumar",
                "Al-Ghafir / Al-Mu'min", "Ha Mim / Fussilat",
                "Ash-Shura", "Az-Zukhruf", "Ad-Dukhan", "Al-Jathiyah", "Al-Ahqaf", "Muhammad", "Al-Fath", "Al-Hujurat", "Qaf", "Ad-Dhariyat",
                "At-Tur", "An-Najm", "Al-Qamar", "Ar-Rahman", "Al-Waqi'ah", "Al-Hadid", "Al-Mujadilah", "Al-Hashr", "Al-Mumtahanah",
                "As-Saff", "Al-Jumu'ah", "Al-Munafiqun", "At-Taghabun", "At-Talaq", "At-Tahrim", "Al-Mulk", "Al-Qalam", "Al-Haqqah",
                "Al-Ma'arij", "Nuh", "Al-Jinn", "Al-Muzzammil", "Al-Muddaththir", "Al-Qiyamah", "Al-Insan / Ad-Dahr", "Al-Mursalat",
                "An-Naba'", "An-Nazi'at", "'Abasa", "At-Takwir", "Al-Infitar", "Al-Mutaffifin", "Al-Inshiqaq", "Al-Buruj", "At-Tariq",
                "Al-A'la", "Al-Ghashiyah", "Al-Fajr", "Al-Balad", "Ash-Shams", "Al-Lail", "Ad-Duha", "Al-Inshirah", "At-Tin", "Al-'Alaq", "Al-Qadr",
                "Al-Bayyinah", "Al-Zilzal", "Al-'Adiyat", "Al-Qari'ah", "At-Takathur", "Al-'Asr", "Al-Humazah", "Al-Fil", "Al-Quraish", "Al-Ma'un",
                "Al-Kauthar", "Al-Kafirun", "An-Nasr", "Al-Masad / Al-Lahab", "Al-Ikhlas / At-Tawhid", "Al-Falaq", "An-Nas"};
        return romanTitles[i];
    }

    public static String getSurahArabicTitles(int i) {
        String[] arabicTitles = {"الْفَاتِحَة", "البَقَرة", "آل عِمران", "النِّســاء", "المَـائِدة", "الأنْعـام", "الأعراف", "الأنْفـال", "التـَّوْبَة",
                "يُونُس", "هُود", "يُوسُف", "الرَّعد", "اِبراهيم", "الحِجْر", "النًّحل", "الاِسْرآء", "الكَهْف", "مَريَم", "طه", "الأنْبيآء", "الحَجّ",
                "المؤمِنون", "النّور", "الفُرقان", "الشُّـعَراء", "النَّـمْل", "القَصَص", "العَنْـكَبُوت", "الرُّوم", "لُقْمان", "السَّـجْدة", "الأحزاب",
                "ســَبَأ'", "فاطِر (المَلائِكة)", "يــس", "الصّــافّات", "ص", "الزُّمَر", "المُؤْمِن", "فُصِّلَت", "الشُّوری", "الزُّخْرُف", "الدُّخان",
                "الجاثِية", "الأحقاف", "مُحَمّد (ص)", "الفَتْح", "الحُجُرات", "ق", "الذ ّارِيات", "الطُّور", "النَّجْم", "القَمَر", "الرَّحمن", "الواقِعَة",
                "الحَديد", "المُجادَلة", "الحَشْر", "المُمتَحَنة", "الصَّف", "الجُّمُعة", "المُنافِقُون", "التَّغابُن", "الطَّلاق", "التَّحْريم", "المُلْك",
                "القَلـََم", "الحَاقّـَة", "المَعارِج", "نُوح", "الجِنّ", "المُزَّمّـِل", "المُدَّثــِّر", "القِيامَة", "الدَّهر (الإنسان)", "المُرسَلات", "النـَّبأ'",
                "النـّازِعات", "عَبَس", "التـَّكْوير", "الإنفِطار", "المُطـَفِّفين", "الإنشِقاق", "البُروج", "الطّارق", "الأعلی", "الغاشِيَة", "الفَجْر",
                "البَـلـَد", "الشــَّمْس", "اللـَّيل", "الضُّحی", "الإنشـِراح", "التـِّين", "العَلـَق", "القـَدر", "البَيِّنَة", "الزِّلزال", "العـَاديات",
                "القارِعَة", "التَكاثـُر", "العَصْر", "الهُمَزَة", "الفيل", "قـُرَيْش", "الماعُون", "الكـَوْثَر", "الكافِرون", "النـَّصر", "تَبَّت",
                "الإخـْلاص (التـَّوحيد)", "الفـَلَق", "النـَّاس"};
        return arabicTitles[i];
    }

    public static String getSurahEnglishTitles(int i) {
        String[] englishTitles = {
                "The Opening",
                "The Cow",
                "The Family of Imran",
                "The Women",
                "The Table",
                "The Cattle",
                "The Heights",
                "The Spoils of War",
                "The Repentance",
                "Yunus",
                "Hud",
                "Yusuf",
                "The Thunder",
                "Ibrahim",
                "The Rocky Tract",
                "The Bees",
                "The Night Journey",
                "The Cave",
                "Maryam",
                "Ta Ha",
                "The Prophets'",
                "The Pilgrimage",
                "The Believers",
                "The Light",
                "The Criterion",
                "The Poets",
                "The Ants",
                "The Stories",
                "The Spider",
                "The Romans",
                "Luqman",
                "The Prostration",
                "The Combined Forces",
                "The Sabeans",
                "The Originator / The Angels",
                "Ya Sin",
                "Those Ranges in Ranks",
                "Ṣād",
                "The Groups",
                "The Forgiver",
                "Distinguished",
                "The Consultation",
                "The Gold",
                "The Smoke",
                "The Kneeling",
                "The Winding Sand Tracks",
                "Muhammad",
                "The Victory",
                "The Dwellings",
                "Qaf",
                "The Scatterers",
                "The Mount",
                "The Star",
                "The Moon",
                "The Most Gracious",
                "The Event",
                "The Iron",
                "The Pleading",
                "The Gathering",
                "The Tested",
                "The Ranks",
                "Friday / The Day of Congregation",
                "The Hypocrites",
                "The Loss & Gain",
                "Divorce",
                "The Prohibition",
                "The Kingdom",
                "The Pen",
                "The Inevitable Truth",
                "The Elevated Passages",
                "Nuh",
                "The Jinn",
                "The Enwrapped One",
                "The Cloaked One",
                "Resurrection",
                "The Human/ The Time",
                "Those Sent Forth",
                "The Great News",
                "Those Who Pull Out",
                "He Frowned",
                "The Overthrowing",
                "The Cleaving",
                "Those Who Deal in Fraud",
                "The Splitting Asunder",
                "The Stars",
                "The Nightcomer",
                "The Most High",
                "The Overwhelming",
                "The Dawn",
                "The City",
                "The Sun",
                "The Night",
                "The Forenoon",
                "The Opening Forth",
                "The Fig",
                "The Clot",
                "The Night of Decree",
                "The Proof",
                "The Earthquake",
                "The Runners",
                "The Striking Hour",
                "The Piling Up",
                "The Time",
                "The Slanderer",
                "The Elephant",
                "Quraish",
                "The Assistance",
                "The River of Abundance",
                "The Disbelievers",
                "The Help",
                "The Palm Fiber",
                "The Sincerity",
                "The Daybreak",
                "Mankind"
        };
        return englishTitles[i];
    }

    public static int getSurahNumber(int i) {
        int[] Number = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20,
                21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40,
                41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60,
                61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80,
                81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100,
                101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114};
        return Number[i];
    }

    public static String getParaRomanTitles(int i) {
        String[] romanTitles = {"Alif Lam Meem", "Sayaqool", "Tilkal Rusull", "Lan Tana Loo", "Wal Mohsanat",
                "La Yuhibbullah", "Wa Iza Samiu", "Wa Lau Annana", "Qalal Malao", "Wa A'lamu",
                "Yatazeroon", "Wa Mamin Da'abat", "Wa Ma Ubrioo", "Rubama", "Subhanallazi",
                "Qal Alam", "Aqtarabo", "Qadd Aflaha", "Wa Qalallazina", "A'man Khalaq",
                "Utlu Ma Oohi", "Wa Manyaqnut", "Wa Mali", "Faman Azlam", "Elahe Yuruddo",
                "Ha'a Meem", "Qala Fama Khatbukum", "Qadd Sami Allah", "Tabarakallazi", "Amma Yatasa'aloon"};
        return romanTitles[i];
    }

    public static String getParaArabicTitles(int i) {
        String[] arabicTitles = {"الم", "سَيَقُولُ", "تِلْكَ الرُّسُل", "لَنْ تَنَالُوا", "وَالْمُحْصَنَاتُ",
                "لَا يُحِبُّ اللَّهُ", "وَإِذَا سَمِعُوا", "وَلَوْ أَنَّنَا", "قَالَ الْمَلَأُ", "وَاعْلَمُوا",
                "يَعْتَذِرُونَ", "وَمَا مِنْ دَابَّةٍ", "وَمَا أُبَرِّئُ", "رُبَمَا", "سُبْحَانَ الَّذِي",
                "قَالَ أَلَمْ", "اقْتَرَبَ", "قَدْ أَفْلَحَ", "وَقَالَ الَّذِينَ", "أَمَّنْ خَلَقَ",
                "اتْلُ مَا أُوحِيَ", "وَمَنْ يَقْنُتْ", "وَمَا لِيَ", "فَمَنْ أَظْلَمُ", "إِلَيْهِ يُرَدُّ",
                "حم", "قَالَ فَمَا خَطْبُكُمْ", "قَدْ سَمِعَ اللَّهُ", "تَبَارَكَ الَّذِي", "عَمَّ يَتَسَاءَلُونَ"};
        return arabicTitles[i];
    }

    public static String getParaNumber(int i) {
        String[] Number = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21",
                "22", "23", "24", "25", "26", "27", "28", "29", "30"};
        return Number[i];
    }

    public static void shareAddress(CharSequence str_data_address, Context context) {
        Intent sendIntent = new Intent();
        sendIntent.setAction(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, str_data_address);
        sendIntent.setType("text/plain");
        context.startActivity(sendIntent);
    }

}