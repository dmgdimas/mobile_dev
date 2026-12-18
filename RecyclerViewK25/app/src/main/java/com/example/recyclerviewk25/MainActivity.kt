package com.example.recyclerviewk25

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val colorsList: MutableList<Int> by lazy { generateColorPalette() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rv: RecyclerView = findViewById(R.id.rview)

        val colorAdapter = ColorAdapter(LayoutInflater.from(this))
        colorAdapter.onItemClick = { color -> showColorToast(color) }
        colorAdapter.submitList(colorsList)

        rv.layoutManager = LinearLayoutManager(this)
        rv.addItemDecoration(DividerItemDecoration(this, LinearLayoutManager.VERTICAL))

        rv.adapter = colorAdapter
    }

    private fun generateColorPalette(): MutableList<Int> {
        val colorResources = listOf(
            R.color.red_500, R.color.red_300, R.color.red_700,
            R.color.pink_500, R.color.pink_300, R.color.pink_700,
            R.color.purple_500, R.color.purple_300, R.color.purple_700,
            R.color.deep_purple_500, R.color.deep_purple_300, R.color.deep_purple_700,
            R.color.indigo_500, R.color.indigo_300, R.color.indigo_700,
            R.color.blue_500, R.color.blue_300, R.color.blue_700,
            R.color.light_blue_500, R.color.light_blue_300, R.color.light_blue_700,
            R.color.cyan_500, R.color.cyan_300, R.color.cyan_700,
            R.color.teal_500, R.color.teal_300, R.color.teal_700,
            R.color.green_500, R.color.green_300, R.color.green_700,
            R.color.light_green_500, R.color.light_green_300, R.color.light_green_700,
            R.color.lime_500, R.color.lime_300, R.color.lime_700,
            R.color.yellow_500, R.color.yellow_300, R.color.yellow_700,
            R.color.amber_500, R.color.amber_300, R.color.amber_700,
            R.color.orange_500, R.color.orange_300, R.color.orange_700,
            R.color.deep_orange_500, R.color.deep_orange_300, R.color.deep_orange_700,
            R.color.brown_500, R.color.brown_300, R.color.brown_700,
            R.color.grey_500, R.color.grey_300, R.color.grey_700,
            R.color.blue_grey_500, R.color.blue_grey_300, R.color.blue_grey_700
        )
        return colorResources.map { resources.getColor(it, theme) }.toMutableList()
    }

    private fun showColorToast(color: Int) {
        val hex = String.format("#%08X", color)
        Toast.makeText(this, "Выбран цвет: $hex", Toast.LENGTH_SHORT).show()
    }
}