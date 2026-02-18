package com.example.tp3_mobile // line 1

import android.content.Intent // line 2
import android.os.Bundle // line 3
import android.widget.Button // line 4
import android.widget.TextView // line 5
import androidx.appcompat.app.AppCompatActivity // line 6

class Screen2Activity : AppCompatActivity() { // line 7

    // Declare references for the TextView and Button. // line 8
    private lateinit var recap: TextView // line 9
    private lateinit var btnRetour: Button // line 10

    override fun onCreate(savedInstanceState: Bundle?) { // line 11
        super.onCreate(savedInstanceState) // line 12
        // Link to the layout file for this screen. // line 13
        setContentView(R.layout.activity_screen2) // line 14

        // Initialize the views. // line 15
        recap = findViewById(R.id.recap) // line 16
        btnRetour = findViewById(R.id.btnRetour) // line 17

        // 1) Get the Intent that started this activity. // line 18
        val intent = intent // line 19

        // 2) Extract the data sent from MainActivity using the same keys. // line 20
        val nom = intent.getStringExtra("nom") // line 21
        val email = intent.getStringExtra("email") // line 22
        val phone = intent.getStringExtra("phone") // line 23
        val adresse = intent.getStringExtra("adresse") // line 24
        val ville = intent.getStringExtra("ville") // line 25

        // 3) Build a formatted string to display the summary. // line 26
        // The safe() function is used to handle cases where data might be missing. // line 27
        val resume = "Nom : ${safe(nom)}\n" + // line 28
                     "Email : ${safe(email)}\n" + // line 29
                     "Phone : ${safe(phone)}\n" + // line 30
                     "Adresse : ${safe(adresse)}\n" + // line 31
                     "Ville : ${safe(ville)}" // line 32

        // 4) Set the formatted summary text to the TextView. // line 33
        recap.text = resume // line 34

        // 5) Set a click listener for the 'Retour' (Back) button. // line 35
        // finish() closes the current activity and returns the user to the previous one (MainActivity). // line 36
        btnRetour.setOnClickListener { finish() } // line 37
    } // line 38

    // A helper function to ensure that if a string is null or empty, it displays a dash (—) instead. // line 39
    // This makes the summary look cleaner. // line 40
    private fun safe(s: String?): String { // line 41
        return if (s.isNullOrEmpty()) "—" else s.trim() // line 42
    } // line 43
} // line 44
