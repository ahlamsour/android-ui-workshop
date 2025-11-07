package com.example.contact

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ContactActivity : AppCompatActivity() {

    // 1. Déclaration des vues
    private lateinit var etFullName: EditText
    private lateinit var etPhone: EditText
    private lateinit var etEmail: EditText
    private lateinit var etAddress1: EditText
    private lateinit var etAddress2: EditText
    private lateinit var rgCategory: RadioGroup
    private lateinit var btnAdd: Button
    private lateinit var btnReset: Button
    private lateinit var tvContactDisplay: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        // 2. Liaison avec XML
        etFullName = findViewById(R.id.etFullName)
        etPhone = findViewById(R.id.etPhone)
        etEmail = findViewById(R.id.etEmail)
        etAddress1 = findViewById(R.id.etAddress1)
        etAddress2 = findViewById(R.id.etAddress2)
        rgCategory = findViewById(R.id.rgCategory)
        btnAdd = findViewById(R.id.btnAdd)
        btnReset = findViewById(R.id.btnReset)
        tvContactDisplay = findViewById(R.id.tvContactDisplay)

        // 3. Événements des boutons
        btnAdd.setOnClickListener { ajouterContact() }
        btnReset.setOnClickListener { reinitialiser() }
    }

    // 4. Fonction ajouterContact()
    private fun ajouterContact() {
        // Récupérer les valeurs
        val nom = etFullName.text.toString()
        val telephone = etPhone.text.toString()
        val email = etEmail.text.toString()
        val adresse1 = etAddress1.text.toString()
        val adresse2 = etAddress2.text.toString()

        // Validation
        if (nom.isEmpty()) {
            Toast.makeText(this, "Le nom est obligatoire", Toast.LENGTH_SHORT).show()
            return
        }
        if (telephone.isEmpty()) {
            Toast.makeText(this, "Le téléphone est obligatoire", Toast.LENGTH_SHORT).show()
            return
        }
        if (email.isEmpty()) {
            Toast.makeText(this, "L'email est obligatoire", Toast.LENGTH_SHORT).show()
            return
        }

        // Récupérer la catégorie
        val selectedId = rgCategory.checkedRadioButtonId
        if (selectedId == -1) {
            Toast.makeText(this, "Veuillez choisir une catégorie", Toast.LENGTH_SHORT).show()
            return
        }
        val radioButton = findViewById<RadioButton>(selectedId)
        val category = radioButton.text.toString()

        // Affichage formaté
        val contactInfo = """
            Contact ajouté:

            Nom: $nom
            Tél: $telephone
            Email: $email
             Adresse: $adresse1, $adresse2
            Catégorie: $category
        """.trimIndent()

        tvContactDisplay.text = contactInfo
        Toast.makeText(this, "Contact ajouté avec succès !", Toast.LENGTH_LONG).show()
    }

    // 5. Fonction reinitialiser()
    private fun reinitialiser() {
        etFullName.setText("")
        etPhone.setText("")
        etEmail.setText("")
        etAddress1.setText("")
        etAddress2.setText("")
        rgCategory.clearCheck()
        tvContactDisplay.text = "Aucun contact ajouté"
        Toast.makeText(this, "Formulaire réinitialisé", Toast.LENGTH_SHORT).show()
    }
}