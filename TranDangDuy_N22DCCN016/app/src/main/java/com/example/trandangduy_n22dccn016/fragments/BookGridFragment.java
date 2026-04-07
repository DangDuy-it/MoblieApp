package com.example.trandangduy_n22dccn016.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;

import com.example.trandangduy_n22dccn016.R;
import com.example.trandangduy_n22dccn016.adapters.BookGridAdapter;
import com.example.trandangduy_n22dccn016.models.Book;
/**
 * A simple {@link Fragment} subclass.
 * Use the {@link BookGridFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
import java.util.ArrayList;
import java.util.List;

public class BookGridFragment extends Fragment {
    private GridView gridView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_book_grid, container, false);
        gridView = view.findViewById(R.id.grid_books);

        List<Book> books = new ArrayList<>();
        books.add(new Book("The Secret Garden", "Frances Hodgson Burnett", "$12.99", R.drawable.book1));
        books.add(new Book("To Kill a Mockingbird", "Harper Lee", "$14.99", R.drawable.book2));
        books.add(new Book("1984", "George Orwell", "$11.99", R.drawable.book3));
        books.add(new Book("Pride and Prejudice", "Jane Austen", "$10.99", R.drawable.book4));
        books.add(new Book("The Hobbit", "J.R.R. Tolkien", "$13.99", R.drawable.book5));
        books.add(new Book("Harry Potter", "J.K. Rowling", "$15.99", R.drawable.book6));

        BookGridAdapter adapter = new BookGridAdapter(getContext(), books);
        gridView.setAdapter(adapter);
        return view;
    }
}