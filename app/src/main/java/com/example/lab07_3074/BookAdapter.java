package com.example.lab07_3074;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.lab07_3074.model.Book;

import java.util.List;

// Custom ArrayAdapter to render title + author/genre/year
public class BookAdapter extends ArrayAdapter<Book> {

    public BookAdapter(Context context, List<Book> data) {
        super(context, 0, data);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Inflate row if needed
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.row_book, parent, false);
        }
        // Bind views
        TextView tvTitle = convertView.findViewById(R.id.tvTitle);
        TextView tvSubtitle = convertView.findViewById(R.id.tvSubtitle);

        // Get item
        Book b = getItem(position);
        if (b != null) {
            tvTitle.setText(b.getTitle()); // main title
            // Build subtitle like: "George Orwell — Dystopia (1949)"
            String author = (b.getAuthor() == null) ? "" : b.getAuthor();
            String genre  = (b.getGenre()  == null) ? "" : b.getGenre();
            String yearStr = (b.getYear() > 0) ? " (" + b.getYear() + ")" : "";
            String middle = (!author.isEmpty() && !genre.isEmpty())
                    ? author + " — " + genre
                    : (author.isEmpty() ? genre : author);
            tvSubtitle.setText(middle + yearStr);
        }
        return convertView;
        // Note: Simple, no ViewHolder for brevity (OK for lab scale)
    }
}
