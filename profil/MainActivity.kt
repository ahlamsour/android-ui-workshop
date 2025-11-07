package com.example.profile
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    // Déclaration des vues
    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var nom: EditText
    private lateinit var email: EditText
    private lateinit var phone: EditText
    private lateinit var btnSave: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)
        // Binding des vues
        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)
        nom = findViewById(R.id.nom)
        email = findViewById(R.id.email)
        phone = findViewById(R.id.phone)
        btnSave = findViewById(R.id.btnSave)
        // Pré-remplir les champs avec les données affichées
        nom.setText(tvName.text.toString())
        email.setText(tvEmail.text.toString())
        // Événement du bouton Enregistrer
        btnSave.setOnClickListener {
            enregistrerProfil()
        }
    }
    private fun enregistrerProfil() {
        // Récupérer les valeurs des champs
        val nomtext = nom.text.toString()
        val emailtext = email.text.toString()
        val teltext = phone.text.toString()
        // Validation simple
        if (nomtext.isEmpty()) {
            Toast.makeText(this, "Le nom est obligatoire",
                Toast.LENGTH_SHORT).show()
            return
        }
        if (emailtext.isEmpty()) {
            Toast.makeText(this, "L'email est obligatoire",
                Toast.LENGTH_SHORT).show()
            return
        }
        if (teltext.isEmpty()) {
            Toast.makeText(this, "Le téléphone est obligatoire",
                Toast.LENGTH_SHORT).show()
            return
        }
        // Mettre à jour l'affichage
        tvName.text = nomtext
        tvEmail.text = emailtext
        // Afficher un message de succès
        Toast.makeText(this, "Profil enregistré avec succès!",
            Toast.LENGTH_LONG).show()
    }
}