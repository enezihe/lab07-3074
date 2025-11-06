package com.example.lab07_3074.data;

import android.content.Context;

import com.example.lab07_3074.model.Book;

import java.util.List;

// Thin wrapper around DAO (keeps Activity code cleaner)
public class BookRepository {
    private final BookDao dao;

    public BookRepository(Context context) {
        this.dao = new BookDao(context);
    }

    public List<Book> getAll() { return dao.getAll(); }
    public Book getById(long id) { return dao.getById(id); }
    public long add(Book b) { return dao.insert(b); }
    public int update(Book b) { return dao.update(b); }
    public int delete(long id) { return dao.delete(id); }
}
