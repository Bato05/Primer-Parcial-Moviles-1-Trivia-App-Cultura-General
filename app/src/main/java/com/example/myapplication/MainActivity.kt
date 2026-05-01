package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.appcompat.widget.AppCompatEditText
import androidx.appcompat.widget.AppCompatSpinner

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        /**
         * We obtain all the interactive components
         * of the Sing In activity
         */

        val etName = findViewById<EditText>(R.id.etName)
        val spinnerCategory = findViewById<Spinner>(R.id.spinnerCategories)
        val btnSingIn = findViewById<Button>(R.id.btnSingIn)

        /**
         * First, we configure the spinner...
         * Adapter -> a class that allows us to pass it a list that we want to display
         */

        // createFromResource -> Method provided for creating
        val adapterSpinner = ArrayAdapter.createFromResource(
            this, // Current context in which we -> need to access a screen
            R.array.categories, // We pass the array of strings
            android.R.layout.simple_spinner_item
            // Icon to represent the selection spinner
        )

        //Clicking to open the categories menu
        adapterSpinner.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)
        // We assign that selection to the component we created
        spinnerCategory.adapter = adapterSpinner

        btnSingIn.setOnClickListener {
            // Create the intent
            val intent = Intent(this, GameActivity::class.java)

            // We obtain the values by the user
            val name = etName.text.toString()
            val selectedPosition = spinnerCategory.selectedItemPosition

            if (name.isEmpty() && selectedPosition == 0) {
                Toast.makeText(this, "Complete all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (name.isEmpty()) {
                // exception message that prevents the program from continuing to run
                Toast.makeText(this, "Enter your name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            } else if (selectedPosition == 0) {
                Toast.makeText(this, "Select a category", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // we obtain the element/text of the position selected
            val category = spinnerCategory.selectedItem.toString()

            // We pass the user values to the new activity
            intent.putExtra("USER_NAME", name)
            intent.putExtra("USER_CATEGORY", category)

            // We start the activity Game
            startActivity(intent)
        }
    }
}