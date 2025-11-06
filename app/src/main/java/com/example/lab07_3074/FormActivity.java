package com.example.lab07_3074;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab07_3074.data.BookDao;
import com.example.lab07_3074.model.Book;

// Screen 2: Form to add or edit a book
public class FormActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor, etGenre, etYear;
    private Button btnSave, btnDelete;
    private BookDao dao;
    private long editingId = -1L; // -1 means "create mode"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        // Init DAO
        dao = new BookDao(this);

        // Bind views
        etTitle = findViewById(R.id.etTitle);
        etAuthor = findViewById(R.id.etAuthor);
        etGenre = findViewById(R.id.etGenre);
        etYear = findViewById(R.id.etYear);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        // Check if we are editing an existing book
        if (getIntent() != null && getIntent().hasExtra("book_id")) {
            editingId = getIntent().getLongExtra("book_id", -1L);
            if (editingId != -1L) {
                Book b = dao.getById(editingId);
                if (b != null) {
                    // Populate fields with existing values
                    etTitle.setText(b.getTitle());
                    etAuthor.setText(b.getAuthor());
                    etGenre.setText(b.getGenre());
                    etYear.setText(String.valueOf(b.getYear()));
                }
            }
        }

        // Save handler (create or update)
        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String author = etAuthor.getText().toString().trim();
            String genre = etGenre.getText().toString().trim();
            String yearStr = etYear.getText().toString().trim();

            if (title.isEmpty()) {
                Toast.makeText(this, "Title is required", Toast.LENGTH_SHORT).show();
                return;
            }

            int year = 0;
            try { if (!yearStr.isEmpty()) year = Integer.parseInt(yearStr); }
            catch (NumberFormatException e) { year = 0; }

            if (editingId == -1L) {
                // Create mode
                dao.insert(new Book(title, author, genre, year));
                Toast.makeText(this, "Book added", Toast.LENGTH_SHORT).show();
            } else {
                // Edit mode
                Book b = new Book(editingId, title, author, genre, year);
                dao.update(b);
                Toast.makeText(this, "Book updated", Toast.LENGTH_SHORT).show();
            }
            finish(); // return to list
        });

        // Delete handler (only visible/usable in edit mode)
        btnDelete.setOnClickListener(v -> {
            if (editingId != -1L) {
                dao.delete(editingId);
                Toast.makeText(this, "Book deleted", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                // In create mode, just clear fields
                etTitle.setText("");
                etAuthor.setText("");
                etGenre.setText("");
                etYear.setText("");
            }
        });

        // Hide delete in create mode (optional small UX)
        if (editingId == -1L) btnDelete.setEnabled(false);
    }
}
