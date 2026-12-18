package com.example.recyclerviewk25

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.DiffUtil

internal class ColorAdapter(private val inflater: LayoutInflater) :
    ListAdapter<Int, ColorViewHolder>(DIFF_CALLBACK) {

    var onItemClick: ((Int) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ColorViewHolder {
        val row: View = inflater.inflate(R.layout.item, parent, false)
        return ColorViewHolder(row)
    }

    override fun onBindViewHolder(holder: ColorViewHolder, position: Int) {
        val color = getItem(position)
        holder.bindTo(color)

        holder.itemView.setOnClickListener {
            onItemClick?.invoke(color)
        }
    }

    companion object {
        private val DIFF_CALLBACK: DiffUtil.ItemCallback<Int> =
            object : DiffUtil.ItemCallback<Int>() {
                override fun areItemsTheSame(oldColor: Int, newColor: Int): Boolean {
                    return oldColor == newColor
                }

                override fun areContentsTheSame(oldColor: Int, newColor: Int): Boolean {
                    return areItemsTheSame(oldColor, newColor)
                }
            }
    }
}