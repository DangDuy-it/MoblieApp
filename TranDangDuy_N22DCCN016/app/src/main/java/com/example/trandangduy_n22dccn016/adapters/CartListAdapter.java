package com.example.trandangduy_n22dccn016.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.trandangduy_n22dccn016.R;
import com.example.trandangduy_n22dccn016.models.Book;

import java.util.List;

public class CartListAdapter extends BaseAdapter {
    private Context context;
    private List<Book> cartList;
    private boolean[] checkedItems;

    public CartListAdapter(Context context, List<Book> cartList) {
        this.context = context;
        this.cartList = cartList;
        this.checkedItems = new boolean[cartList.size()];
    }

    @Override
    public int getCount() { return cartList.size(); }
    @Override
    public Object getItem(int position) { return cartList.get(position); }
    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.cell_cart, parent, false);
        }

        ImageView img = convertView.findViewById(R.id.cart_image);
        TextView tvTitle = convertView.findViewById(R.id.cart_title);
        TextView tvAuthor = convertView.findViewById(R.id.cart_author);
        TextView tvPrice = convertView.findViewById(R.id.cart_price);
        CheckBox cb = convertView.findViewById(R.id.cart_checkbox);

        Book book = cartList.get(position);
        img.setImageResource(book.getImageRes());
        tvTitle.setText(book.getTitle());
        tvAuthor.setText(book.getAuthor());
        tvPrice.setText(book.getPrice());
        cb.setChecked(checkedItems[position]);

        cb.setOnCheckedChangeListener((buttonView, isChecked) -> checkedItems[position] = isChecked);

        return convertView;
    }
}