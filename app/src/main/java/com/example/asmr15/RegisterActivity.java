package com.example.asmr15;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;

/*public class RegisterActivity extends AppCompatActivity {

    private EditText editTextUsername;
    private EditText editTextPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        registerButton = findViewById(R.id.textView4);
        // Initialize EditText fields
        editTextUsername = findViewById(R.id.editTextText);
        editTextPassword = findViewById(R.id.editTextPassword);
    }

    // Method called when the register button is clicked
    public void onRegisterClick(View view) {
        String username = editTextUsername.getText().toString();
        String password = editTextPassword.getText().toString();

        // Check if username and password fields are not empty
        if (!username.isEmpty() && !password.isEmpty()) {
            // Perform your registration logic here
            // For example, you can save the credentials in a database

            // After successful registration, navigate to another activity (e.g., MainActivity)
            Intent intent = new Intent(RegisterActivity.this, MainActivity1.class);
            startActivity(intent);

            // Display a toast message indicating successful registration
            Toast.makeText(this, "Registration successful", Toast.LENGTH_SHORT).show();
        } else {
            // Display a toast message indicating that username and password fields are required
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
        }
    }
}*/
public class RegisterActivity extends AppCompatActivity {
    private EditText editTextEmail;
    private EditText editTextPassword;
    private Button buttonRegister;


    /*protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        editTextEmail = findViewById(R.id.editTextText);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonRegister = findViewById(R.id.textView4);

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editTextEmail.getText().toString().trim();
                String password = editTextPassword.getText().toString().trim();

                // Insérer l'utilisateur dans la base de données
                DatabaseHelper dbHelper = new DatabaseHelper(RegisterActivity.this);
                long rowId = dbHelper.addUser(email, password);

                // Si l'insertion est réussie, démarrer l'activité GestionDesLivresActivity
                if (rowId != -1) {
                    Intent intent = new Intent(RegisterActivity.this, MainActivity1.class);
                    startActivity(intent);
                    finish(); // Terminer cette activité pour éviter de revenir en arrière
                } else {
                    // Afficher un message d'erreur en cas d'échec de l'inscription
                    Toast.makeText(RegisterActivity.this, "Inscription échouée. Veuillez réessayer.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }*/

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialiser les éléments de l'interface utilisateur
        editTextEmail = findViewById(R.id.editTextText);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonRegister = findViewById(R.id.button);

        // Créer une instance de DatabaseHelper
        final DatabaseHelper dbHelper = new DatabaseHelper(RegisterActivity.this);

        // Définir le OnClickListener pour le bouton d'inscription
        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Récupérer les valeurs saisies par l'utilisateur
                String email = editTextEmail.getText().toString().trim();
                String password = editTextPassword.getText().toString().trim();

                // Vérifier si les champs sont vides
                if (email.isEmpty() || password.isEmpty()) {
                    // Afficher un message d'erreur si l'un des champs est vide
                    Toast.makeText(RegisterActivity.this, "Veuillez remplir tous les champs.", Toast.LENGTH_SHORT).show();
                } else {
                    // Vérifier si l'e-mail existe déjà dans la base de données
                    if (dbHelper.checkUserExists(email)) {
                        // Afficher un message si l'e-mail existe déjà
                        Toast.makeText(RegisterActivity.this, "Cet nom d'utilisateur existe déjà.", Toast.LENGTH_SHORT).show();
                    } else {
                        // Insérer l'utilisateur dans la base de données
                        long rowId = dbHelper.addUser(email, password);

                        // Si l'insertion est réussie, démarrer l'activité MainActivity1
                        if (rowId != -1) {
                            Intent intent = new Intent(RegisterActivity.this, MainActivity1.class);
                            startActivity(intent);
                            finish(); // Terminer cette activité pour éviter de revenir en arrière
                        } else {
                            // Afficher un message d'erreur en cas d'échec de l'inscription
                            Toast.makeText(RegisterActivity.this, "Inscription échouée. Veuillez réessayer.", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
            }
        });
    }
}