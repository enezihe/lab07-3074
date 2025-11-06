package com.example.lab07_3074;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab07_3074.data.BookDao;
import com.example.lab07_3074.model.Book;

import java.util.List;

// Screen 1: Displays all books in a ListView
public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private TextView emptyView;
    private Button btnAdd;
    private BookDao dao;
    private ArrayAdapter<Book> adapter;
    private List<Book> books;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Init views
        listView  = findViewById(R.id.listViewBooks);
        emptyView = findViewById(R.id.emptyView);   // may be null if not added to XML
        btnAdd    = findViewById(R.id.btnAddBook);

        // Attach optional empty view if present
        if (emptyView != null) {
            listView.setEmptyView(emptyView);
        }

        // Init DAO
        dao = new BookDao(this);

        // Initial load
        loadBooks();

        // Add button → open empty form for creating a book
        btnAdd.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, FormActivity.class);
            startActivity(i);
        });

        // Tap on a row - open form for editing (pass id)
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Book selected = books.get(position);
            Intent i = new Intent(MainActivity.this, FormActivity.class);
            i.putExtra("book_id", selected.getId()); // pass existing id
            startActivity(i);
        });

        // Long press → delete and refresh
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Book b = books.get(position);
            dao.delete(b.getId());
            Toast.makeText(this, "Book deleted", Toast.LENGTH_SHORT).show(); // UX hint
            loadBooks(); // refresh list
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh list every time we return from the form
        loadBooks();
    }

    private void loadBooks() {
        // Read all from DB and bind to ListView
        books = dao.getAll();

        // Use custom adapter (row_book.xml + BookAdapter)
        adapter = new BookAdapter(this, books);
        listView.setAdapter(adapter);
    }
}
