package com.alquran.assudais.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.alquran.assudais.R
import com.alquran.assudais.Utilities.AutoScrollableTextView
import com.alquran.assudais.Utilities.CommonUtilities
import com.alquran.assudais.Utilities.MyApplication
import com.alquran.assudais.databinding.ActivityDashboardBinding
import com.orhanobut.dialogplus.DialogPlus
import com.orhanobut.dialogplus.ViewHolder

class DashboardActivity : AppCompatActivity() {

    lateinit var binding: ActivityDashboardBinding

    var doubleBackToExitPressedOnce: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.cboxSound.isChecked = MyApplication.isSALAAMSOUND()

        val callback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBackPress()
            }
        }

        onBackPressedDispatcher.addCallback(this, callback)

        binding.lnrListenQuran.setOnClickListener {
            val intent = Intent(this@DashboardActivity, SurahActivity::class.java)
            startActivity(intent)
        }

        binding.lnrOtherApps.setOnClickListener {
            val intent = Intent(this@DashboardActivity, SimilarAppsListActivity::class.java)
            startActivity(intent)
        }


        binding.imgWhatsnew.setOnClickListener {
            whatsnewDialog()
        }

        binding.imgHelpingHands.setOnClickListener {
            try {
                if (CommonUtilities.isConnectionAvailable(this@DashboardActivity)) {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.data =
                        Uri.parse(getResources().getString(R.string.my_helping_hand_website))
                    startActivity(intent)
                } else {
                    CommonUtilities.ShowToastMessage(
                        this@DashboardActivity,
                        getResources().getString(R.string.internetconnection)
                    )
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@DashboardActivity,
                    getResources().getString(R.string.pls_try_again),
                    Toast.LENGTH_LONG
                ).show()
                e.printStackTrace()
            }
        }

        binding.imgShare.setOnClickListener {
            try {
                CommonUtilities.shareAddress(
                    getResources().getText(R.string.app_url),
                    this@DashboardActivity
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        binding.imgAppInfo.setOnClickListener { appInfoDialog() }
        binding.imgDua.setOnClickListener { duaDialog() }
        binding.imgDevInfo.setOnClickListener { devInfoDialog() }

        binding.cboxSound.setOnCheckedChangeListener { _, isChecked ->
            MyApplication.setSALAAMSOUND(
                isChecked
            )
        }

        binding.imgPrayerTiming.setOnClickListener {
            CommonUtilities.ShowToastMessage(
                this@DashboardActivity,
                "Coming Soon!"
            )
        }
    }

    private fun whatsnewDialog() {
        val viewHolder = ViewHolder(R.layout.dialog_whatsnew)
        val dialog = DialogPlus.newDialog(this@DashboardActivity)
            .setContentHolder(viewHolder)
            .setGravity(Gravity.CENTER)
            .setCancelable(true) //                .setInAnimation(R.anim.fade_in_center)
            //                .setOutAnimation(R.anim.fade_out_center)
            .setContentWidth(ViewGroup.LayoutParams.MATCH_PARENT)
            .setContentHeight(ViewGroup.LayoutParams.WRAP_CONTENT)
            .create()

        //                Initializing Widgets
        val view = dialog.holderView

        val btnClose = view.findViewById<Button>(R.id.btn_close)

        btnClose.setOnClickListener { dialog.dismiss() }
        //                Displaying DialogPlus
        dialog.show()
    }

    private fun duaDialog() {
        val viewHolder = ViewHolder(R.layout.dialog_dua)
        val dialog = DialogPlus.newDialog(this@DashboardActivity)
            .setContentHolder(viewHolder)
            .setGravity(Gravity.BOTTOM)
            .setCancelable(false) //                .setInAnimation(R.anim.slide_in_bottom)
            //                .setOutAnimation(R.anim.slide_out_bottom)
            .setContentWidth(ViewGroup.LayoutParams.MATCH_PARENT)
            .setContentHeight(ViewGroup.LayoutParams.WRAP_CONTENT)
            .create()

        //                Initializing Widgets
        val view = dialog.holderView

        val btnClose = view.findViewById<Button>(R.id.btn_close)

        btnClose.setOnClickListener { _: View? -> dialog.dismiss() }
        //                Displaying DialogPlus
        dialog.show()
    }

    private fun appInfoDialog() {
        val viewHolder = ViewHolder(R.layout.dialog_app_info)
        val dialog = DialogPlus.newDialog(this@DashboardActivity)
            .setContentHolder(viewHolder)
            .setGravity(Gravity.BOTTOM)
            .setCancelable(false) //                .setInAnimation(R.anim.slide_in_bottom)
            //                .setOutAnimation(R.anim.slide_out_bottom)
            .setContentWidth(ViewGroup.LayoutParams.MATCH_PARENT)
            .setContentHeight(ViewGroup.LayoutParams.WRAP_CONTENT)
            .create()

        //                Initializing Widgets
        val view = dialog.holderView

        val btnClose = view.findViewById<Button>(R.id.btn_close)
        val txtPrivacyPolicy = view.findViewById<TextView>(R.id.txt_privacy_policy)
        val txtWebsite = view.findViewById<TextView>(R.id.txt_website)


        btnClose.setOnClickListener { dialog.dismiss() }
        txtPrivacyPolicy.setOnClickListener {
            try {
                if (CommonUtilities.isConnectionAvailable(this@DashboardActivity)) {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.data = Uri.parse(getResources().getString(R.string.my_privacy_policy))
                    startActivity(intent)
                } else {
                    CommonUtilities.ShowToastMessage(
                        this@DashboardActivity,
                        getResources().getString(R.string.internetconnection)
                    )
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@DashboardActivity,
                    getResources().getString(R.string.pls_try_again),
                    Toast.LENGTH_LONG
                ).show()
                e.printStackTrace()
            }
        }
        txtWebsite.setOnClickListener {
            try {
                if (CommonUtilities.isConnectionAvailable(this@DashboardActivity)) {
                    val intent = Intent(Intent.ACTION_VIEW)
                    intent.data = Uri.parse(getResources().getString(R.string.my_website))
                    startActivity(intent)
                } else {
                    CommonUtilities.ShowToastMessage(
                        this@DashboardActivity,
                        getResources().getString(R.string.internetconnection)
                    )
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@DashboardActivity,
                    getResources().getString(R.string.pls_try_again),
                    Toast.LENGTH_LONG
                ).show()
                e.printStackTrace()
            }
        }
        //                Displaying DialogPlus
        dialog.show()
    }

    private fun devInfoDialog() {
        val viewHolder = ViewHolder(R.layout.dialog_dev_info)
        val dialog = DialogPlus.newDialog(this@DashboardActivity)
            .setContentHolder(viewHolder)
            .setGravity(Gravity.BOTTOM)
            .setCancelable(false) //                .setInAnimation(R.anim.slide_in_bottom)
            //                .setOutAnimation(R.anim.slide_out_bottom)
            .setContentWidth(ViewGroup.LayoutParams.MATCH_PARENT)
            .setContentHeight(ViewGroup.LayoutParams.WRAP_CONTENT)
            .create()

        //                Initializing Widgets
        val view = dialog.holderView

        val btnClose = view.findViewById<Button>(R.id.btn_close)
        val atxtSendMail = view.findViewById<AutoScrollableTextView>(R.id.atxt_send_mail)
        val imgCallDev = view.findViewById<ImageView>(R.id.img_call_dev)
        val imgMsgDev = view.findViewById<ImageView>(R.id.img_msg_dev)
        val imgWtsapDev = view.findViewById<ImageView>(R.id.img_wtsap_dev)


        btnClose.setOnClickListener { dialog.dismiss() }

        imgCallDev.setOnClickListener {
            try {
                CommonUtilities.onCall("+917207579969", this@DashboardActivity)
            } catch (e: Exception) {
                Toast.makeText(
                    this@DashboardActivity,
                    getResources().getString(R.string.pls_try_again),
                    Toast.LENGTH_LONG
                ).show()
                e.printStackTrace()
            }
        }

        imgMsgDev.setOnClickListener {
            try {
                val uri = Uri.parse("smsto:+917207579969")
                val intent = Intent(Intent.ACTION_SENDTO, uri)
                intent.putExtra(
                    "sms_body",
                    "ٱلسَّلَامُ عَلَيْكُمْ وَرَحْمَةُ ٱللَّٰهِ وَبَرَكَاتُه"
                )
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(
                    this@DashboardActivity,
                    getResources().getString(R.string.pls_try_again),
                    Toast.LENGTH_LONG
                ).show()
                e.printStackTrace()
            }
        }

        imgWtsapDev.setOnClickListener { _: View? ->
            try {
                val uri = Uri.parse("smsto:" + "+917207579969")
                val sendIntent = Intent(Intent.ACTION_SENDTO, uri)
                sendIntent.putExtra(
                    Intent.EXTRA_TEXT,  /*"sms_body"*/
                    "ٱلسَّلَامُ عَلَيْكُمْ وَرَحْمَةُ ٱللَّٰهِ وَبَرَكَاتُهُ"
                )
                sendIntent.setPackage("com.whatsapp")
                if (sendIntent.resolveActivity(packageManager) != null) {
                    startActivity(sendIntent)
                } else {
                    Toast.makeText(
                        this@DashboardActivity,
                        "Please install Whatsapp",
                        Toast.LENGTH_LONG
                    ).show()
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@DashboardActivity,
                    getResources().getString(R.string.pls_try_again),
                    Toast.LENGTH_LONG
                ).show()
                e.printStackTrace()
            }
        }

        atxtSendMail.setOnClickListener { _: View? ->
            try {
                val email = "saudagar.sulaiman@gmail.com"
                val emailIntent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email"))
                emailIntent.putExtra(Intent.EXTRA_SUBJECT, "AlQuran App Feedback")
                emailIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "ٱلسَّلَامُ عَلَيْكُمْ وَرَحْمَةُ ٱللَّٰهِ وَبَرَكَاتُه"
                )
                startActivity(Intent.createChooser(emailIntent, "Choose Title"))
            } catch (e: Exception) {
                Toast.makeText(
                    this@DashboardActivity,
                    getResources().getString(R.string.pls_try_again),
                    Toast.LENGTH_LONG
                ).show()
                e.printStackTrace()
            }
        }
        //                Displaying DialogPlus
        dialog.show()
    }

    fun onBackPress() {
        if (doubleBackToExitPressedOnce) {
            return
        }
        this.doubleBackToExitPressedOnce = true
        Toast.makeText(this, "Please click BACK again to exit", Toast.LENGTH_SHORT).show()
        Handler().postDelayed({ doubleBackToExitPressedOnce = false }, 2000)
    }
}
