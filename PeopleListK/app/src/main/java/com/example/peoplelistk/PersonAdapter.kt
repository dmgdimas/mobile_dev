package com.example.peoplelistk

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class PersonAdapter(
    context: Context,
    people: MutableList<String>
) : ArrayAdapter<String>(context, R.layout.item_person, people) {

    var selectedPosition: Int = NO_SELECTION
        private set

    fun select(position: Int) {
        if (position !in 0 until count || position == selectedPosition) return
        selectedPosition = position
        notifyDataSetChanged()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = super.getView(position, convertView, parent) as TextView

        // Фон задаётся для каждой строки заново, чтобы после переиспользования
        // View при прокрутке выделение не «переезжало» на другие элементы.
        val backgroundRes = if (position == selectedPosition) {
            R.drawable.bg_person_selected
        } else {
            R.drawable.bg_person_item
        }
        view.setBackgroundResource(backgroundRes)

        return view
    }

    companion object {
        const val NO_SELECTION = -1
    }
}
