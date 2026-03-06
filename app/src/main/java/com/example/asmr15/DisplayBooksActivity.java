package com.example.asmr15;

import android.widget.TextView;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.Toast;

// Supprimez cet import inutilisé


import java.util.ArrayList;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import android.widget.TableLayout;
import android.widget.TableRow;

public class DisplayBooksActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_books);

        Intent intent = getIntent();
        if (intent != null) {
            ArrayList<Book> books = getIntent().getParcelableArrayListExtra("books");


            if (books != null) {
                displayBooks(books);
            } else {
                TextView textViewBooks = findViewById(R.id.textViewBooks);
                textViewBooks.setText(R.string.no_books_found);
            }
        }
    }

    /*fonction contient un controle*/
    private void displayBooks(List<Book> books) {
        TableLayout tableLayout = findViewById(R.id.tableLayoutBooks);
        tableLayout.removeAllViews(); // Effacer les vues précédentes si nécessaire

        // Créer les en-têtes du tableau
        TableRow headerRow = new TableRow(this);
        TextView idHeader = new TextView(this);
        idHeader.setText("ID");
        idHeader.setTextColor(getResources().getColor(R.color.green)); // Couleur violette
        idHeader.setTextSize(20); // Taille de police 20
        idHeader.setTypeface(null, Typeface.BOLD); // Texte en gras
        headerRow.addView(idHeader);

        TextView titleHeader = new TextView(this);
        titleHeader.setText("Titre");
        titleHeader.setTextColor(getResources().getColor(R.color.green)); // Couleur violette
        titleHeader.setTextSize(20); // Taille de police 20
        titleHeader.setTypeface(null, Typeface.BOLD); // Texte en gras
        headerRow.addView(titleHeader);

        TextView authorHeader = new TextView(this);
        authorHeader.setText("Auteur");
        authorHeader.setTextColor(getResources().getColor(R.color.green)); // Couleur violette
        authorHeader.setTextSize(20); // Taille de police 20
        authorHeader.setTypeface(null, Typeface.BOLD); // Texte en gras
        headerRow.addView(authorHeader);

        tableLayout.addView(headerRow);

        // Ajouter chaque livre comme une nouvelle ligne dans le tableau
        for (Book book : books) {
            if (isValidBook(book)) { // Vérifier si le livre est valide avant de l'ajouter
                TableRow row = new TableRow(this);
                TextView idText = new TextView(this);
                idText.setText(String.valueOf(book.getId()));
                idText.setTypeface(null, Typeface.BOLD); // Texte en gras
                row.addView(idText);

                TextView titleText = new TextView(this);
                titleText.setText(book.getTitle());
                titleText.setTypeface(null, Typeface.BOLD); // Texte en gras
                row.addView(titleText);

                TextView authorText = new TextView(this);
                authorText.setText(book.getAuthor());
                authorText.setTypeface(null, Typeface.BOLD); // Texte en gras
                row.addView(authorText);

                // Appliquer la couleur noire aux lignes du tableau
                for (int i = 0; i < row.getChildCount(); i++) {
                    TextView textView = (TextView) row.getChildAt(i);
                    textView.setTextColor(Color.BLACK);
                }

                tableLayout.addView(row);
            }
        }
    }

    // Méthode pour vérifier si un livre est valide
    private boolean isValidBook(Book book) {
        String title = book.getTitle();
        String author = book.getAuthor();

        // Vérifiez si le titre ou l'auteur est vide
        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(author)) {
            // Affichez un message approprié
            TextView textViewBooks = findViewById(R.id.textViewBooks);
            return false; // Le livre n'est pas valide car les champs sont vides
        } else {
            return true; // Le livre est valide car les champs sont remplis
        }
    }









}

