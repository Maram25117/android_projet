package com.example.asmr15;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity1 extends AppCompatActivity {

    private EditText editTextTitle;
    private EditText editTextAuthor;
    private EditText editTextBookId;
    private SQLiteDatabase database;
    private DatabaseHelper2 dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main1);

        // Initialize EditTexts
        editTextTitle = findViewById(R.id.editTextTitle);
        editTextAuthor = findViewById(R.id.editTextAuthor);
        editTextBookId = findViewById(R.id.editTextBookId);

        // Initialize DatabaseHelper and Database
        dbHelper = new DatabaseHelper2(this);
        database = dbHelper.getWritableDatabase();
    }

    // Method to add a book
    public void addBook(View view) {
        String title = editTextTitle.getText().toString();
        String author = editTextAuthor.getText().toString();

        // Check if fields are empty
        if (TextUtils.isEmpty(title) || TextUtils.isEmpty(author)) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
        } else {
            // Check if book already exists
            if (dbHelper.checkIfBookExists(title)) {
                Toast.makeText(this, "Ce livre existe déjà ", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    ContentValues values = new ContentValues();
                    values.put(DatabaseHelper2.COLUMN_TITLE, title);
                    values.put(DatabaseHelper2.COLUMN_AUTHOR, author);
                    long newRowId = database.insert(DatabaseHelper2.TABLE_NAME, null, values);
                    if (newRowId != -1) {
                        Toast.makeText(this, "Livre ajouté avec succès", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Erreur lors de l'ajout du livre", Toast.LENGTH_SHORT).show();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    Toast.makeText(this, "Erreur lors de l'ajout du livre", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }

    // Method to display all books
    public void getAllBooks(View view) {
        List<Book> books = getAllBooksFromDB();
        if (!books.isEmpty()) {
            Intent intent = new Intent(MainActivity1.this, DisplayBooksActivity.class);
            ArrayList<Book> bookArrayList = new ArrayList<>(books);
            intent.putParcelableArrayListExtra("books", bookArrayList);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Aucun livre trouvé", Toast.LENGTH_SHORT).show();
        }
    }

    // Method to delete a book
    public void deleteBook(View view) {
        String bookIdStr = editTextBookId.getText().toString();
        if (!bookIdStr.isEmpty()) {
            int bookId = Integer.parseInt(bookIdStr);
            deleteBookFromDB(bookId);
            Toast.makeText(this, "Livre supprimé avec succès", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Veuillez entrer l'ID à supprimer", Toast.LENGTH_SHORT).show();
        }
    }

    // Method to delete a book from the database
    private void deleteBookFromDB(int id) {
        database.delete(DatabaseHelper2.TABLE_NAME, DatabaseHelper2.COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    // Method to get all books from the database
    private List<Book> getAllBooksFromDB() {
        List<Book> books = new ArrayList<>();
        Cursor cursor = database.query(
                DatabaseHelper2.TABLE_NAME,
                null,
                null,
                null,
                null,
                null,
                null
        );
        if (cursor != null) {
            try {
                while (cursor.moveToNext()) {
                    int idColumnIndex = cursor.getColumnIndex(DatabaseHelper2.COLUMN_ID);
                    int titleColumnIndex = cursor.getColumnIndex(DatabaseHelper2.COLUMN_TITLE);
                    int authorColumnIndex = cursor.getColumnIndex(DatabaseHelper2.COLUMN_AUTHOR);

                    // Check if column indexes are valid
                    if (idColumnIndex != -1 && titleColumnIndex != -1 && authorColumnIndex != -1) {
                        // Retrieve data from cursor
                        int id = cursor.getInt(idColumnIndex);
                        String title = cursor.getString(titleColumnIndex);
                        String author = cursor.getString(authorColumnIndex);

                        // Create a Book object with the retrieved data
                        Book book = new Book(id, title, author);
                        books.add(book);
                    } else {
                        // Handle case where one or more columns are not found in the cursor
                        // Display an error message or perform other appropriate action
                    }
                }
            } finally {
                cursor.close();
            }
        }
        return books;
    }

    @Override
    protected void onDestroy() {
        dbHelper.close();
        super.onDestroy();
    }
}
