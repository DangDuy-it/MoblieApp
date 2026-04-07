package com.example.trandangduy_n22dccn016.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.example.trandangduy_n22dccn016.R;
import com.example.trandangduy_n22dccn016.adapters.CartListAdapter;
import com.example.trandangduy_n22dccn016.models.Book;
/**
 * A simple {@link Fragment} subclass.
 * Use the {@link CartFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
import java.util.ArrayList;
import java.util.List;

public class CartFragment extends Fragment {
    private ListView listView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cart, container, false);
        listView = view.findViewById(R.id.cart_list);

        List<Book> cart = new ArrayList<>();
        cart.add(new Book("The Secret Garden", "Fantasy", "$12.99", R.drawable.book1));
        cart.add(new Book("1984", "Dystoplan", "$11.99", R.drawable.book3));
        cart.add(new Book("Harry Potter", "Fantasy", "$15.99", R.drawable.book6));
        cart.add(new Book("The Hobbit", "Fantasy", "$13.99", R.drawable.book5));


        CartListAdapter adapter = new CartListAdapter(getContext(), cart);
        listView.setAdapter(adapter);
        return view;
    }
}