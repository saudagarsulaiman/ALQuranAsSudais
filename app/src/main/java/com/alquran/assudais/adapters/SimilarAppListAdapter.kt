package com.alquran.assudais.adapters

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.alquran.assudais.R
import com.alquran.assudais.Utilities.AutoScrollableTextView
import com.alquran.assudais.models.SimilarAppsList
import com.squareup.picasso.Picasso

class SimilarAppListAdapter(var context: Context, var allAppsList: ArrayList<SimilarAppsList>) :
    RecyclerView.Adapter<SimilarAppListAdapter.ViewHolder?>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.lyt_similar_apps, parent, false)
        val viewHolder = ViewHolder(view)
        return viewHolder
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Picasso.get().load(allAppsList[position].appIcon).into(holder.imgAppIcon)
        holder.txtAppName.text = allAppsList[position].appName

        holder.itemView.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(allAppsList[position].appLink)
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return allAppsList.size
    }


    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        var imgAppIcon: ImageView? = itemView.findViewById<ImageView?>(R.id.img_app_icon)
        var txtAppName: AutoScrollableTextView =
            itemView.findViewById<AutoScrollableTextView>(R.id.txt_app_name)
    }
}
