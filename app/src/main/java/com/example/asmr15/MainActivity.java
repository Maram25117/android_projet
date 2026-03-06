package com.example.asmr15;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.database.sqlite.SQLiteDatabase;

public class MainActivity extends AppCompatActivity {

    private Button enterButton;
    private Button registerButton;
    private EditText editTextEmail;
    private EditText editTextPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        enterButton = findViewById(R.id.button);
        registerButton = findViewById(R.id.button1);
        editTextEmail = findViewById(R.id.editTextText); // Récupérer l'EditText pour l'email
        editTextPassword = findViewById(R.id.editTextPassword); // Récupérer l'EditText pour le mot de passe

        enterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Récupérer les valeurs saisies par l'utilisateur
                String email = editTextEmail.getText().toString().trim();
                String password = editTextPassword.getText().toString().trim();

                // Vérifier les informations d'identification dans la base de données
                if (checkUserCredentials(email, password)) {
                    // Démarrer MainActivity1 si les informations d'identification sont valides
                    Intent loginIntent = new Intent(MainActivity.this, MainActivity1.class);
                    startActivity(loginIntent);
                } else {
                    // Afficher un message demandant à l'utilisateur de créer un compte
                    Toast.makeText(MainActivity.this, "Vous devez créer un compte.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Démarrer RegisterActivity lorsque l'utilisateur clique sur le bouton d'inscription
                Intent registrationIntent = new Intent(MainActivity.this, RegisterActivity.class);
                startActivity(registrationIntent);
            }
        });
    }

    // Méthode pour vérifier les informations d'identification dans la base de données
    // Méthode pour vérifier les informations d'identification dans la base de données
    private boolean checkUserCredentials(String email, String password) {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        boolean userExists = dbHelper.checkUser(email, password);
        db.close();
        return userExists;
    }

}
