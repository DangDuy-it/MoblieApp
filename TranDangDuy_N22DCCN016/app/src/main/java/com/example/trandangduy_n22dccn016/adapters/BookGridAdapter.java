package com.example.trandangduy_n22dccn016.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.trandangduy_n22dccn016.R;
import com.example.trandangduy_n22dccn016.models.Book;

import java.util.List;

public class BookGridAdapter extends BaseAdapter {
    private Context context;
    private List<Book> bookList;

    public BookGridAdapter(Context context, List<Book> bookList) {
        this.context = context;
        this.bookList = bookList;
    }

    @Override
    public int getCount() { return bookList.size(); }

    @Override
    public Object getItem(int position) { return bookList.get(position); }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.cell_book, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.book_image);
        TextView tvTitle = convertView.findViewById(R.id.book_title);
        TextView tvAuthor = convertView.findViewById(R.id.book_author);
        TextView tvPrice = convertView.findViewById(R.id.book_price);

        Book book = bookList.get(position);
        img.setImageResource(book.getImageRes());
        tvTitle.setText(book.getTitle());
        tvAuthor.setText(book.getAuthor());
        tvPrice.setText(book.getPrice());

        return convertView;
    }
}