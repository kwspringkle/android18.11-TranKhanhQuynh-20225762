package com.example.googleplay

import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class AppAdapter(
    private val context: Activity,
    private val list: MutableList<AppItem>
) : ArrayAdapter<AppItem>(context, R.layout.item_app, list) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val row = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_app, parent, false)

        val tvAppName = row.findViewById<TextView>(R.id.tvAppName)
        val tvCategories = row.findViewById<TextView>(R.id.tvCategories)
        val tvRatingSize = row.findViewById<TextView>(R.id.tvRatingSize)

        val appItem = list[position]

        // Set data
        tvAppName.text = appItem.name
        tvCategories.text = appItem.categories.joinToString(" · ")
        tvRatingSize.text = "${appItem.rating} ★ ${appItem.size}"

        return row
    }
}