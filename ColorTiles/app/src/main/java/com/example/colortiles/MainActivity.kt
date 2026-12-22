package com.example.colortiles

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.random.Random

data class Coord(val row: Int, val column: Int)

class MainActivity : AppCompatActivity() {

    private lateinit var tiles: Array<Array<View>>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tiles = arrayOf(
            arrayOf(
                findViewById(R.id.t00),
                findViewById(R.id.t01),
                findViewById(R.id.t02),
                findViewById(R.id.t03)
            ),
            arrayOf(
                findViewById(R.id.t10),
                findViewById(R.id.t11),
                findViewById(R.id.t12),
                findViewById(R.id.t13)
            ),
            arrayOf(
                findViewById(R.id.t20),
                findViewById(R.id.t21),
                findViewById(R.id.t22),
                findViewById(R.id.t23)
            ),
            arrayOf(
                findViewById(R.id.t30),
                findViewById(R.id.t31),
                findViewById(R.id.t32),
                findViewById(R.id.t33)
            )
        )

        initField()
    }

    private fun getCoordFromString(value: String): Coord {
        return Coord(value[0].digitToInt(), value[1].digitToInt())
    }

    private fun changeColor(view: View) {
        val brightColor = getColor(R.color.bright)
        val darkColor = getColor(R.color.dark)
        val drawable = view.background as ColorDrawable
        view.setBackgroundColor(if (drawable.color == brightColor) darkColor else brightColor)
    }

    fun onClick(v: View) {
        val coord = getCoordFromString(v.tag.toString())

        for (i in 0..3) {
            changeColor(tiles[coord.row][i])
        }
        for (i in 0..3) {
            if (i != coord.row) {
                changeColor(tiles[i][coord.column])
            }
        }

        checkVictory()
    }

    private fun isUniform(): Boolean {
        val firstColor = (tiles[0][0].background as ColorDrawable).color
        return tiles.all { row ->
            row.all { tile ->
                (tile.background as ColorDrawable).color == firstColor
            }
        }
    }

    private fun checkVictory() {
        if (isUniform()) {
            Toast.makeText(this, R.string.win_message, Toast.LENGTH_LONG).show()
        }
    }

    private fun initField() {
        val brightColor = getColor(R.color.bright)
        val darkColor = getColor(R.color.dark)

        do {
            tiles.forEach { row ->
                row.forEach { tile ->
                    tile.setBackgroundColor(
                        if (Random.nextBoolean()) brightColor else darkColor
                    )
                }
            }
        } while (isUniform())
    }
}
