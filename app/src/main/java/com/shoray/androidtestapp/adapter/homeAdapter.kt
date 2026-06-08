package com.shoray.androidtestapp.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.shoray.androidtestapp.R
import com.shoray.androidtestapp.model.UserDetails
import kotlin.toString


class homeAdapter(private val mList: List<UserDetails>) : RecyclerView.Adapter<homeAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_home_items, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val item = mList[position]

        holder.name.text = item.name
        holder.email.text = item.email
        holder.phoneNo.text = item.phone.toString()
        holder.className.text = item.className

    }

    override fun getItemCount(): Int {
        return mList.size
    }


    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = itemView.findViewById(R.id.tvHoldname)
        val email: TextView = itemView.findViewById(R.id.tvHoldemail)
        val phoneNo: TextView = itemView.findViewById(R.id.tvHoldPhone)
        val className: TextView = itemView.findViewById(R.id.tvHoldclass)
    }
}