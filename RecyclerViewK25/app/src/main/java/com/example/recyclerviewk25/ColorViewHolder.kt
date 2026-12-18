package com.example.recyclerviewk25

import android.graphics.Color          // <-- этот импорт был потерян
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ColorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    val tv: TextView = itemView.findViewById(R.id.color)

    init {
        itemView.isClickable = true
        itemView.isFocusable = true
    }

    fun bindTo(color: Int) {
        tv.setBackgroundColor(color)
        val text: String = itemView.context.getString(R.string.template, color)
        tv.text = text
        tv.setTextColor(if (isColorDark(color)) Color.WHITE else Color.BLACK)
    }

    private fun isColorDark(color: Int): Boolean {
        val darkness = 1 - (0.299 * Color.red(color) +
                0.587 * Color.green(color) +
                0.114 * Color.blue(color)) / 255
        return darkness >= 0.5
    }
}