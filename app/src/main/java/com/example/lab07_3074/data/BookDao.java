package com.example.lab07_3074.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.lab07_3074.model.Book;

import java.util.ArrayList;
import java.util.List;

// Low-level DAO using SQLiteOpenHelper for CRUD operations
public class BookDao {

    private final LibraryDbHelper helper;

    public BookDao(Context context) {
        this.helper = new LibraryDbHelper(context); // DB helper
    }

    // Create: insert a new book row and return new row id
    public long insert(Book book) {
        SQLiteDatabase db = helper.getWritableDatabase();
        try {
            ContentValues values = new ContentValues();
            values.put(LibraryDbHelper.COL_TITLE, book.getTitle());   // title
            values.put(LibraryDbHelper.COL_AUTHOR, book.getAuthor()); // author
            values.put(LibraryDbHelper.COL_GENRE, book.getGenre());   // genre
            values.put(LibraryDbHelper.COL_YEAR, book.getYear());     // year
            return db.insert(LibraryDbHelper.TABLE_BOOKS, null, values);
        } finally {
            db.close();
        }
    }

    // Read all: returns ordered list by title
    public List<Book> getAll() {
        List<Book> list = new ArrayList<>();
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = null;
        try {
            c = db.query(
                    LibraryDbHelper.TABLE_BOOKS,
                    null,
                    null, null, null, null,
                    LibraryDbHelper.COL_TITLE + " ASC"
            );
            while (c.moveToNext()) list.add(cursorToBook(c));
        } finally {
            if (c != null) c.close();
            db.close();
        }
        return list;
    }

    // Read one by id
    public Book getById(long id) {
        SQLiteDatabase db = helper.getReadableDatabase();
        Cursor c = null;
        try {
            c = db.query(
                    LibraryDbHelper.TABLE_BOOKS,
                    null,
                    LibraryDbHelper.COL_ID + "=?",
                    new String[]{String.valueOf(id)},
                    null, null, null
            );
            if (c.moveToFirst()) return cursorToBook(c);
            return null;
        } finally {
            if (c != null) c.close();
            db.close();
        }
    }

    // Update existing row by id
    public int update(Book book) {
        SQLiteDatabase db = helper.getWritableDatabase();
        try {
            ContentValues values = new ContentValues();
            values.put(LibraryDbHelper.COL_TITLE, book.getTitle());
            values.put(LibraryDbHelper.COL_AUTHOR, book.getAuthor());
            values.put(LibraryDbHelper.COL_GENRE, book.getGenre());
            values.put(LibraryDbHelper.COL_YEAR, book.getYear());
            return db.update(
                    LibraryDbHelper.TABLE_BOOKS,
                    values,
                    LibraryDbHelper.COL_ID + "=?",
                    new String[]{String.valueOf(book.getId())}
            );
        } finally {
            db.close();
        }
    }

    // Delete by id
    public int delete(long id) {
        SQLiteDatabase db = helper.getWritableDatabase();
        try {
            return db.delete(
                    LibraryDbHelper.TABLE_BOOKS,
                    LibraryDbHelper.COL_ID + "=?",
                    new String[]{String.valueOf(id)}
            );
        } finally {
            db.close();
        }
    }

    // Map cursor row -> Book model
    private Book cursorToBook(Cursor c) {
        long id = c.getLong(c.getColumnIndexOrThrow(LibraryDbHelper.COL_ID));         // PK
        String title = c.getString(c.getColumnIndexOrThrow(LibraryDbHelper.COL_TITLE)); // title
        String author = c.getString(c.getColumnIndexOrThrow(LibraryDbHelper.COL_AUTHOR)); // author
        String genre = c.getString(c.getColumnIndexOrThrow(LibraryDbHelper.COL_GENRE));   // genre
        int year = c.getInt(c.getColumnIndexOrThrow(LibraryDbHelper.COL_YEAR));          // year
        return new Book(id, title, author, genre, year);
    }
}
