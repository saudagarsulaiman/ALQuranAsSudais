package com.alquran.assudais.activities

import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alquran.assudais.R
import com.alquran.assudais.adapters.SimilarAppListAdapter
import com.alquran.assudais.databinding.ActivitySimilarAppsListBinding
import com.alquran.assudais.models.SimilarAppsList

class SimilarAppsListActivity : AppCompatActivity() {

    lateinit var binding: ActivitySimilarAppsListBinding
    var linearLayoutManager: LinearLayoutManager? = null
    var paraListRAdapter: SimilarAppListAdapter? = null
    var allAppsList: java.util.ArrayList<SimilarAppsList>? = null

    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySimilarAppsListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.includeToolbar.txtTlbrTitle.text = getResources().getString(R.string.similar_apps)

        setAppList()

        binding.includeToolbar.imgTlbrBack.setOnClickListener { onBackPressedDispatcher.onBackPressed() }

        linearLayoutManager =
            LinearLayoutManager(this@SimilarAppsListActivity, RecyclerView.VERTICAL, false)
        binding.rviewSimilarApps.setLayoutManager(linearLayoutManager)
    }

    private fun setAppList() {
        allAppsList = ArrayList()
        //        allAppsList.add(new SimilarAppsList("Al Qur'an - Offline By Different Reciters", getResources().getString(R.string.al_quran_reciters), R.drawable.drive));
        allAppsList!!.add(
            SimilarAppsList(
                "Al Quran - Read or Listen Qur'an Offline",
                "https://play.google.com/store/apps/details?id=com.islam.alquran",
                R.drawable.alquran_read_listen_offline
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "Islam 360 - Prayer Times, Quran , Azan & Qibla",
                "https://play.google.com/store/apps/details?id=com.islam360&hl=en_IN",
                R.drawable.islam360
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "Al Quran MP3 - Quran Reading",
                "https://play.google.com/store/apps/details?id=com.QuranReading.qurannow",
                R.drawable.alquranmp3
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "iQuran Lite",
                "https://play.google.com/store/apps/details?id=com.guidedways.iQuran",
                R.drawable.iquranlite
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "Quran for Android",
                "https://play.google.com/store/apps/details?id=com.quran.labs.androidquran",
                R.drawable.quranforandroid
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "Surah Yasin",
                "https://play.google.com/store/apps/details?id=com.QuranReading.SurahYaseen",
                R.drawable.surahyasin
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "Hadith Collection - Sahih Bukhari , Muslim & More",
                "https://play.google.com/store/apps/details?id=com.quarterpi.hadithcollection",
                R.drawable.hadithcollection
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "Al Sudais Full Quran Offline",
                "https://play.google.com/store/apps/details?id=com.andromo.dev391844.app455786",
                R.drawable.assudais
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "Life of Prophet Muhammad PBUH",
                "https://play.google.com/store/apps/details?id=com.quranreading.lifeofprophet",
                R.drawable.lifeofprophet
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "Athan: Ramadan 2020, Prayer Times, Azan & Al Quran",
                "https://play.google.com/store/apps/details?id=com.athan",
                R.drawable.athan
            )
        )
        allAppsList!!.add(
            SimilarAppsList(
                "Haramain",
                "https://play.google.com/store/apps/details?id=com.quranicaudio.haramain",
                R.drawable.haramain
            )
        )
        paraListRAdapter =
            SimilarAppListAdapter(this@SimilarAppsListActivity, allAppsList ?: arrayListOf())
        binding.rviewSimilarApps.setAdapter(paraListRAdapter)
    }
}