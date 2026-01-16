package com.alquran.assudais.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.alquran.assudais.R
import com.alquran.assudais.Utilities.CommonUtilities
import com.alquran.assudais.interfaces.SelectSurahListener
import com.alquran.assudais.models.SurahName

class SurahListRAdapter(
    var context: Context?,
    var selectSurahListener: SelectSurahListener,
    var allSurahList: ArrayList<SurahName?>
) : RecyclerView.Adapter<SurahListRAdapter.ViewHolder?>() {
    override fun onCreateViewHolder(viewGroup: ViewGroup, i: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.surah_lyt, viewGroup, false)
        val viewHolder = ViewHolder(view)
        return viewHolder
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, i: Int) {
        viewHolder.txtSnum.text = "(" + CommonUtilities.getSurahNumber(i) + ")"
        viewHolder.txtRomanName.text = CommonUtilities.getSurahRomanTitles(i)
        viewHolder.txtEngName.text = CommonUtilities.getSurahEnglishTitles(i)
        viewHolder.txtArabicName.text = CommonUtilities.getSurahArabicTitles(i)
        viewHolder.itemView.setOnClickListener {
            selectSurahListener.SurahSelected(
                allSurahList,
                i
            )
        }
    }

    fun setSurahNumber(isSelected: Boolean?, pos: Int) {
        allSurahList[pos]!!.selected = isSelected
        notifyItemChanged(pos)
    }

    override fun getItemCount(): Int {
        return 114
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var txtArabicName: TextView = itemView.findViewById<TextView>(R.id.txt_arabicName)
        var txtRomanName: TextView = itemView.findViewById<TextView>(R.id.txt_romanName)
        var txtEngName: TextView = itemView.findViewById<TextView>(R.id.txt_engName)
        var txtSnum: TextView = itemView.findViewById<TextView>(R.id.txt_snum)
    }
}
