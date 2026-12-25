package com.example.peoplelistk

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(), AdapterView.OnItemClickListener {

    private lateinit var people: MutableList<String>
    private lateinit var adapter: PersonAdapter
    private lateinit var peopleList: ListView
    private lateinit var nameInput: EditText
    private lateinit var firstNames: Array<String>
    private lateinit var lastNames: Array<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        applyWindowInsets()

        firstNames = resources.getStringArray(R.array.first_names)
        lastNames = resources.getStringArray(R.array.last_names)

        people = mutableListOf()
        repeat(INITIAL_PEOPLE_COUNT) {
            people.add(generateUniqueRandomPerson())
        }

        adapter = PersonAdapter(this, people)
        peopleList = findViewById(R.id.peopleList)
        peopleList.adapter = adapter
        peopleList.onItemClickListener = this

        nameInput = findViewById(R.id.nameInput)
        findViewById<Button>(R.id.addButton).setOnClickListener { addPerson() }
    }

    override fun onItemClick(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
        adapter.select(position)
    }

    private fun addPerson() {
        val enteredName = nameInput.text.toString().trim()
        val person = enteredName.ifEmpty { generateUniqueRandomPerson() }

        people.add(person)
        adapter.notifyDataSetChanged()
        peopleList.smoothScrollToPosition(people.lastIndex)
        nameInput.text.clear()
    }

    private fun generateRandomPerson(): String =
        "${firstNames.random()} ${lastNames.random()}"

    private fun generateUniqueRandomPerson(): String {
        var person = generateRandomPerson()
        while (person in people) {
            person = generateRandomPerson()
        }
        return person
    }

    private fun applyWindowInsets() {
        val root = findViewById<View>(R.id.main)
        val basePadding = resources.getDimensionPixelSize(R.dimen.screen_padding)

        ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or
                    WindowInsetsCompat.Type.displayCutout()
            )
            val ime = insets.getInsets(WindowInsetsCompat.Type.ime())

            view.setPadding(
                basePadding + bars.left,
                basePadding + bars.top,
                basePadding + bars.right,
                basePadding + maxOf(bars.bottom, ime.bottom)
            )
            insets
        }
    }

    private companion object {
        const val INITIAL_PEOPLE_COUNT = 18
    }
}
