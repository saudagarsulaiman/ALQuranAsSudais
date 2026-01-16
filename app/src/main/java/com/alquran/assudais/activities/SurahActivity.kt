package com.alquran.assudais.activities

import android.media.MediaPlayer
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.alquran.assudais.R
import com.alquran.assudais.Utilities.CommonUtilities
import com.alquran.assudais.adapters.SurahListRAdapter
import com.alquran.assudais.databinding.ActivitySurahBinding
import com.alquran.assudais.interfaces.SelectSurahListener
import com.alquran.assudais.models.SurahName
import java.util.concurrent.TimeUnit

class SurahActivity : AppCompatActivity() {

    lateinit var binding: ActivitySurahBinding
    var linearLayoutManager: LinearLayoutManager? = null
    var surahListRAdapter: SurahListRAdapter? = null
    lateinit var selectSurahListener: SelectSurahListener
    var allSurahList: ArrayList<SurahName?> = ArrayList()
    var selectedSurahName: String = "s1"
    var selectedSurahNum: Int = 0
    private var startTime = 0.0
    private var finalTime = 0.0
    private val myHandler = Handler()
    private val forwardTime = 5000
    private val backwardTime = 5000
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySurahBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBackPress()
            }
        }

        onBackPressedDispatcher.addCallback(this, callback)

        binding.includeToolbar.imgTlbrBack.setOnClickListener { onBackPress() }

        binding.includeToolbar.txtTlbrTitle.text = getResources().getText(R.string.listen_quran)

        if (CommonUtilities.mediaPlayer == null) {
            CommonUtilities.mediaPlayer = MediaPlayer.create(this, R.raw.s1)
        }
        allSurahList = ArrayList()

        for (i in 0..113) {
            val surahName = SurahName()
            surahName.setSurahName("s" + CommonUtilities.getSurahNumber(i))
            surahName.setSurahNum(CommonUtilities.getSurahNumber(i))
            allSurahList.add(surahName)
        }
        linearLayoutManager =
            LinearLayoutManager(this@SurahActivity, LinearLayoutManager.VERTICAL, false)
        binding.rviewSurah.setLayoutManager(linearLayoutManager)
        selectSurahListener = SelectSurahListener { allSurahList, pos ->
            var i = 0
            for (surahName in allSurahList) {
                if (surahName.selected != null) if (surahName.selected) {
                    surahName.selected = false
                    surahListRAdapter?.notifyDataSetChanged()
                }
                i++
            }
            surahListRAdapter?.setSurahNumber(!allSurahList[pos].selected, pos)
            if (allSurahList[pos].selected) {
                selectedSurahNum = pos
                selectedSurahName = allSurahList[pos].getSurahName()
                Toast.makeText(
                    this@SurahActivity,
                    getResources().getText(R.string.playing)
                        .toString() + " : " + CommonUtilities.getSurahArabicTitles(
                        selectedSurahNum
                    ),
                    Toast.LENGTH_SHORT
                ).show()
                if (CommonUtilities.mediaPlayer.isPlaying) CommonUtilities.mediaPlayer.stop()
                CommonUtilities.mediaPlayer =
                    CommonUtilities.getSurah(this@SurahActivity, selectedSurahName)
                binding.lnrPlayerInfo.visibility = View.VISIBLE
                media()
            }
            CommonUtilities.mediaPlayer.setOnCompletionListener {
                binding.btnPause.isEnabled = false
                binding.btnPlay.isEnabled = true
                binding.btnPause.setBackgroundResource(R.drawable.rec_green_grey_c10)
                binding.btnPlay.setBackgroundResource(R.drawable.rec_green_white_c10)
            }
        }
        surahListRAdapter = SurahListRAdapter(this@SurahActivity, selectSurahListener, allSurahList)
        binding.rviewSurah.setAdapter(surahListRAdapter)
        //        DEMO
        binding.txtSurahName.text =
            "(" + CommonUtilities.getSurahArabicTitles(selectedSurahNum) + ")-\t(" + CommonUtilities.getSurahRomanTitles(
                selectedSurahNum
            ) + ")-\t(" + CommonUtilities.getSurahEnglishTitles(selectedSurahNum) + ")"
        //        CommonUtilities.mediaPlayer = MediaPlayer.create(this, R.raw.s1);
        binding.seekbar.isClickable = false
        binding.btnPause.isEnabled = false
        binding.btnPause.setBackgroundResource(R.drawable.rec_green_grey_c10)
        binding.btnPlay.setOnClickListener {
            if (CommonUtilities.mediaPlayer.isPlaying) CommonUtilities.mediaPlayer.stop()
            media()
        }
        binding.btnPause.setOnClickListener { //                Toast.makeText(getApplicationContext(), getResources().getText(R.string.paused), Toast.LENGTH_SHORT).show();
            CommonUtilities.mediaPlayer.pause()
            binding.btnPause.isEnabled = false
            binding.btnPlay.isEnabled = true
            binding.btnPause.setBackgroundResource(R.drawable.rec_green_grey_c10)
            binding.btnPlay.setBackgroundResource(R.drawable.rec_green_white_c10)
        }
        binding.btnNext.setOnClickListener {
            val temp = startTime.toInt()

            if ((temp + forwardTime) <= finalTime) {
                startTime += forwardTime
                CommonUtilities.mediaPlayer.seekTo(startTime.toInt())
                //                    Toast.makeText(getApplicationContext(), getResources().getText(R.string.frwd5sec), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(
                    applicationContext,
                    getResources().getText(R.string.cant_frwd5sec),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        binding.btnPrevious.setOnClickListener {
            val temp = startTime.toInt()

            if ((temp - backwardTime) > 0) {
                startTime -= backwardTime
                CommonUtilities.mediaPlayer.seekTo(startTime.toInt())
                //                    Toast.makeText(getApplicationContext(), getResources().getText(R.string.bkwd5sec), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(
                    applicationContext,
                    getResources().getText(R.string.cant_bkwd5sec),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun media() {
        binding.txtSurahName.text =
            "(" + CommonUtilities.getSurahArabicTitles(selectedSurahNum) + ")-\t(" + CommonUtilities.getSurahRomanTitles(
                selectedSurahNum
            ) + ")-\t(" + CommonUtilities.getSurahEnglishTitles(selectedSurahNum) + ")"
        CommonUtilities.mediaPlayer.start()
        finalTime = CommonUtilities.mediaPlayer.duration.toDouble()
        startTime = CommonUtilities.mediaPlayer.currentPosition.toDouble()
        binding.seekbar.max = finalTime.toInt()
        binding.txtTotalTime.text = String.format(
            "%d:%d",
            TimeUnit.MILLISECONDS.toMinutes(finalTime.toLong()),
            TimeUnit.MILLISECONDS.toSeconds(finalTime.toLong()) -
                    TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(finalTime.toLong()))
        )
        binding.txtCurTime.text = String.format(
            "%d:%d",
            TimeUnit.MILLISECONDS.toMinutes(startTime.toLong()),
            TimeUnit.MILLISECONDS.toSeconds(startTime.toLong()) -
                    TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(startTime.toLong()))
        )
        binding.seekbar.progress = startTime.toInt()
        myHandler.postDelayed(updateSongTime, 100)
        binding.btnPause.isEnabled = true
        binding.btnPlay.isEnabled = false
        binding.btnPause.setBackgroundResource(R.drawable.rec_green_white_c10)
        binding.btnPlay.setBackgroundResource(R.drawable.rec_green_grey_c10)
    }

    private val updateSongTime: Runnable = object : Runnable {
        override fun run() {
            startTime = CommonUtilities.mediaPlayer.currentPosition.toDouble()
            finalTime = CommonUtilities.mediaPlayer.duration.toDouble()
            binding.txtCurTime.text = String.format(
                "%d:%d",
                TimeUnit.MILLISECONDS.toMinutes(startTime.toLong()),
                TimeUnit.MILLISECONDS.toSeconds(startTime.toLong()) -
                        TimeUnit.MINUTES.toSeconds(
                            TimeUnit.MILLISECONDS.toMinutes
                                (startTime.toLong())
                        )
            )
            binding.seekbar.progress = startTime.toInt()
            myHandler.postDelayed(this, 100)
        }
    }

    private fun onBackPress() {
        if (CommonUtilities.mediaPlayer.isPlaying)  /*{*/
            CommonUtilities.mediaPlayer.stop()
        finish()
    }

}
