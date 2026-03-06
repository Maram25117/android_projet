package com.example.asmr15;


import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;

public class DatabaseHelper2 extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "books_db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_NAME = "books";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_AUTHOR = "author";

    private static final String CREATE_TABLE_QUERY =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_TITLE + " TEXT, " +
                    COLUMN_AUTHOR + " TEXT)";

    public DatabaseHelper2(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_QUERY);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    // Méthode pour vérifier si un livre existe déjà dans la base de données
    public boolean checkIfBookExists(String title) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        boolean exists = false;

        try {
            // Requête pour vérifier si le livre existe déjà dans la base de données
            String[] projection = {COLUMN_TITLE};
            String selection = COLUMN_TITLE + " = ?";
            String[] selectionArgs = {title};
            cursor = db.query(TABLE_NAME, projection, selection, selectionArgs, null, null, null);

            // Vérifie si le curseur contient des lignes
            if (cursor != null && cursor.getCount() > 0) {
                exists = true;
            }
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }

        // Ajoutez une déclaration de retour pour tous les cas possibles
        return exists;
    }





}
