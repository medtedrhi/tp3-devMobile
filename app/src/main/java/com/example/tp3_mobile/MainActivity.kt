package com.example.tp3_mobile // line 1

import android.content.Intent // line 2
import android.os.Bundle // line 3
import android.widget.Button // line 4
import android.widget.EditText // line 5
import android.widget.Toast // line 6
import androidx.appcompat.app.AppCompatActivity // line 7

class MainActivity : AppCompatActivity() { // line 8

    // 1) Declare references to the input fields and the button. // line 9
    // These will be initialized in the onCreate method. // line 10
    private lateinit var nom: EditText // line 11
    private lateinit var email: EditText // line 12
    private lateinit var phone: EditText // line 13
    private lateinit var adresse: EditText // line 14
    private lateinit var ville: EditText // line 15
    private lateinit var btnEnvoyer: Button // line 16

    override fun onCreate(savedInstanceState: Bundle?) { // line 17
        // 3) The onCreate method is part of the activity lifecycle and is called when the activity is first created. // line 18
        super.onCreate(savedInstanceState) // line 19
        // 4) This line links the Kotlin code to the XML layout file (activity_main.xml). // line 20
        setContentView(R.layout.activity_main) // line 21

        // 5) Initialize the views by finding them in the layout using their unique IDs. // line 22
        nom = findViewById(R.id.nom) // line 23
        email = findViewById(R.id.email) // line 24
        phone = findViewById(R.id.phone) // line 25
        adresse = findViewById(R.id.adresse) // line 26
        ville = findViewById(R.id.ville) // line 27
        btnEnvoyer = findViewById(R.id.btnEnvoyer) // line 28

        // 6) Set a click listener on the 'Envoyer' (Submit) button. // line 29
        // This block of code will be executed when the user clicks the button. // line 30
        btnEnvoyer.setOnClickListener {  // line 31
            // 6.1) Read the text from each input field. // line 32
            // .text.toString() gets the content, and .trim() removes any leading or trailing whitespace. // line 33
            val sNom = nom.text.toString().trim() // line 34
            val sEmail = email.text.toString().trim() // line 35
            val sPhone = phone.text.toString().trim() // line 36
            val sAdresse = adresse.text.toString().trim() // line 37
            val sVille = ville.text.toString().trim() // line 38

            // 6.2) Perform a simple validation to ensure that the most critical fields are not empty. // line 39
            if (sNom.isEmpty() || sEmail.isEmpty()) { // line 40
                // If validation fails, show a short message (a 'Toast') to the user. // line 41
                Toast.makeText(this, "Nom et Email sont obligatoires.", Toast.LENGTH_SHORT).show() // line 42
                return@setOnClickListener // Stop further execution if validation fails. // line 43
            } // line 44

            // 6.3) Create an 'Intent' to start a new activity (Screen2Activity). // line 45
            // An Intent is an object that provides runtime binding between separate components, such as two activities. // line 46
            val i = Intent(this@MainActivity, Screen2Activity::class.java) // line 47

            // 6.4) Add the user's data to the Intent as 'extras'. // line 48
            // These are key-value pairs that the next activity can retrieve. // line 49
            i.putExtra("nom", sNom) // line 50
            i.putExtra("email", sEmail) // line 51
            i.putExtra("phone", sPhone) // line 52
            i.putExtra("adresse", sAdresse) // line 53
            i.putExtra("ville", sVille) // line 54

            // 6.5) Start the new activity. // line 55
            // The Android system will create an instance of Screen2Activity and bring it to the foreground. // line 56
            startActivity(i) // line 57
        } // line 58
    } // line 59
} // line 60
