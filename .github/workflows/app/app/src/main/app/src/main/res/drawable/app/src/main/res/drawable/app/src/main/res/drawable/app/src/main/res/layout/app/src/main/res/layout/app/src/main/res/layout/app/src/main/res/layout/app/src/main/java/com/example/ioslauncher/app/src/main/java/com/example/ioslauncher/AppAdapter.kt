package com.example.ioslauncher

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class AppAdapter(
    private val items: List<AppItem>,
    private val onClick: (AppItem) -> Unit
) : BaseAdapter() {

    override fun getCount(): Int = items.size
    override fun getItem(position: Int): Any = items[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(parent.context)
            .inflate(R.layout.item_app_icon, parent, false)

        val item = items[position]
        val iconView = view.findViewById<ImageView>(R.id.iv_app_icon)
        val nameView = view.findViewById<TextView>(R.id.tv_app_name)

        iconView.setImageDrawable(item.icon)
        nameView.text = item.name

        view.setOnClickListener { onClick(item) }
        return view
    }
}
