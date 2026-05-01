package com.example.myapplication

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.myapplication.dataClasses.Question

class GameActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game)

        /**
         * 1) We obtain the elements of our gaming profile activity
         */

        val tvName = findViewById<TextView>(R.id.tvName)
        val tvCategory = findViewById<TextView>(R.id.tvCategory)
        val questionText = findViewById<TextView>(R.id.questionText)
        val answerOptions = findViewById<RadioGroup>(R.id.answerOptions)
        val answer1 = findViewById<RadioButton>(R.id.answer1)
        val answer2 = findViewById<RadioButton>(R.id.answer2)
        val answer3 = findViewById<RadioButton>(R.id.answer3)
        val btnReply = findViewById<Button>(R.id.btnReply)

        /**
         * 2) We obtain all the values from the fields selected or entered by the user
         */

        // 1. Obtenemos el nombre de usuario
        val getName: String = intent.extras?.getString("USER_NAME").orEmpty()
        tvName.text = "${tvName.text} ${getName}"

        // 2. Obtenemos la categoría seleccionada en el Spinner
        val getCategory: String = intent.extras?.getString("USER_CATEGORY").orEmpty()
        tvCategory.text = "${tvCategory.text} ${getCategory}"

        // 3. Evaluamos la categoría. IMPORTANTE: Los strings aquí deben ser EXACTAMENTE
        // iguales a los definidos en tu <string-array name="categories"> en strings.xml
        val currentQuestion = when (getCategory) {
            "History" -> {
                applyThemeToUI(
                    R.color.bg_history,
                    R.color.btn_history,
                    R.color.text_history,
                    R.drawable.ic_history
                )
                Question(
                    "¿Quién fue el primer presidente de las Provincias Unidas del Río de la Plata?",
                    "Domingo Faustino Sarmiento",
                    "Bernardino Rivadavia",
                    "Julio Argentino Roca",
                    2 // Respuesta correcta: Bernardino Rivadavia (índice 2)
                )
            }
            "Programming" -> {
                applyThemeToUI(
                    R.color.bg_programming,
                    R.color.btn_programming,
                    R.color.text_programming,
                    R.drawable.ic_programming
                )
                Question(
                    "¿Qué paradigma utiliza principalmente Kotlin?",
                    "Orientado a Objetos",
                    "Estructurado",
                    "Lógico",
                    1 // Respuesta correcta: Orientado a Objetos (índice 1)
                )
            }
            "Cinema" -> {
                applyThemeToUI(
                    R.color.bg_cinema,
                    R.color.btn_cinema,
                    R.color.text_cinema,
                    R.drawable.ic_cinema // IMPORTANTE: Cambiado a ic_cinema (antes decia ic_history)
                )
                Question(
                    "¿Qué película ganó el Óscar a Mejor Película en 1994?",
                    "Forrest Gump",
                    "Pulp Fiction",
                    "Sueños de libertad",
                    1 // Respuesta correcta: Forrest Gump (índice 1)
                )
            }
            "Art" -> {
                applyThemeToUI(
                    R.color.bg_art,
                    R.color.btn_art,
                    R.color.text_art,
                    R.drawable.ic_art
                )
                Question(
                    "¿Quien pintó la Noche estrellada?",
                    "Vincent van Gogh",
                    "Pablo picaso",
                    "Leonardo da Vinci",
                    1 // Respuesta correcta: Vincent van Gogh (índice 1)
                )
            }
            "Sports" -> {
                applyThemeToUI(
                    R.color.bg_sports,
                    R.color.btn_sports,
                    R.color.text_sports,
                    R.drawable.ic_sports
                )
                Question(
                    "¿Que jugador levantó mas veces la copa del mundo?",
                    "ronaldinho",
                    "Pelé",
                    "Cafú",
                    2 // Respuesta correcta: Pelé (índice 2)
                )
            }
            else -> {
                // FALLBACK: Si por alguna razón la categoría no coincide, aplicamos un tema por defecto
                // Esto evitará que la pantalla quede "en blanco" si hay un error tipográfico.
                applyThemeToUI(
                    R.color.ligth_blue,
                    R.color.dark_blue,
                    R.color.text_art, // Ojo, he usado black asumiendo que lo tienes, si no, usa white
                    R.drawable.ic_user
                )
                Question(
                    "Error: Categoría no encontrada ($getCategory)",
                    "Opción A",
                    "Opción B",
                    "Opción C",
                    1
                )
            }
        }

        /**
         * If the user does not select any answer from the RadioButtons, they cannot send the answer.
         */

        questionText.text = currentQuestion.questionText
        answer1.text = currentQuestion.option1
        answer2.text = currentQuestion.option2
        answer3.text = currentQuestion.option3

        btnReply.setOnClickListener {
            // 1. Verificamos cuál RadioButton fue seleccionado en el RadioGroup
            val selectedId = answerOptions.checkedRadioButtonId

            // If the id is -1, There is nothing selected
            if (selectedId == -1) {
                Toast.makeText(this, "Please, selected an option", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2) We translate the selected ID to an index (1, 2 or 3)
            val selectedOptionIndex = when (selectedId) {
                R.id.answer1 -> 1
                R.id.answer2 -> 2
                R.id.answer3 -> 3
                else -> 0
            }

            // 3) We compare the selected option with the correct one from our Data Class
            if (selectedOptionIndex == currentQuestion.correctOptionIndex) {
                Toast.makeText(this, "¡Correct Answer!", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Incorrect Answer. Try again.", Toast.LENGTH_LONG).show()
            }
        }

    }

    fun applyThemeToUI(bgColorRes: Int, btnColorRes: Int, textColorRes: Int, imageRes: Int) {
        // 1) Obtain the colors from the resources
        val bgColor = ContextCompat.getColor(this, bgColorRes)
        val btnColor = ContextCompat.getColor(this, btnColorRes)
        val textColor = ContextCompat.getColor(this, textColorRes)

        // 2) Change the background color of the main layout
        val mainLayout = findViewById<View>(R.id.mainLayout)
        mainLayout.setBackgroundColor(bgColor)

        // 3) We obtain the texViews again for customization
        val tvName = findViewById<TextView>(R.id.tvName)
        val tvCategory = findViewById<TextView>(R.id.tvCategory)
        val questionText = findViewById<TextView>(R.id.questionText)

        // 4) Obtain the img and we set the new photo depending on its category
        val imageView = findViewById<android.widget.ImageView>(R.id.imgCategoryIcon)
        imageView.setImageResource(imageRes)

        // 5) Change text colors (Name, Category, Question)
        tvName.setTextColor(textColor)
        tvCategory.setTextColor(textColor)
        questionText.setTextColor(textColor)

        // 6) Change Button Color
        val btnReply = findViewById<Button>(R.id.btnReply)
        btnReply.backgroundTintList = ColorStateList.valueOf(btnColor)
        btnReply.setTextColor(textColor)

        // 7) Change the color of the text and the RadioButtons
        val answer1 = findViewById<RadioButton>(R.id.answer1)
        val answer2 = findViewById<RadioButton>(R.id.answer2)
        val answer3 = findViewById<RadioButton>(R.id.answer3)

        val colorStateList = ColorStateList.valueOf(textColor)

        val radioButtons = listOf(answer1, answer2, answer3)
        for (radio in radioButtons) {
            radio.setTextColor(textColor)
            radio.buttonTintList = colorStateList
            // This changes the color of the circle to match the text.
        }
    }
}