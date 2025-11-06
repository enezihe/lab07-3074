package com.example.lab07_3074.data;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

// Basic SQLiteOpenHelper to create and upgrade the local DB
public class LibraryDbHelper extends SQLiteOpenHelper {

    // DB name & version
    private static final String DB_NAME = "library.db";
    private static final int DB_VERSION = 1;

    // Table & columns
    public static final String TABLE_BOOKS = "books";
    public static final String COL_ID     = "id";
    public static final String COL_TITLE  = "title";
    public static final String COL_AUTHOR = "author";
    public static final String COL_GENRE  = "genre";
    public static final String COL_YEAR   = "year";

    // Create table SQL
    private static final String SQL_CREATE_BOOKS =
            "CREATE TABLE " + TABLE_BOOKS + " (" +
                    COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " + // PK auto
                    COL_TITLE + " TEXT NOT NULL, " +                   // title required
                    COL_AUTHOR + " TEXT, " +                           // optional
                    COL_GENRE + " TEXT, " +                            // optional
                    COL_YEAR + " INTEGER" +                            // publish year
                    ");";

    // Optional seed data for quick testing
    private static final String SQL_SEED =
            "INSERT INTO " + TABLE_BOOKS + " (" +
                    COL_TITLE + ", " + COL_AUTHOR + ", " + COL_GENRE + ", " + COL_YEAR +
                    ") VALUES " +
                    "('Clean Code','Robert C. Martin','Software',2008)," +
                    "('The Pragmatic Programmer','Andrew Hunt','Software',1999)," +
                    "('1984','George Orwell','Dystopia',1949);";

    public LibraryDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION); // initialize helper
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create schema on first install
        db.execSQL(SQL_CREATE_BOOKS);
        db.execSQL(SQL_SEED); // comment out if you don't want sample rows
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Simple destructive migration for lab
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKS);
        onCreate(db);
    }
}
