package com.example.demolistviewcoban;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String>  arrayMonhoc;
    ArrayAdapter adapter;
    ListView lsView;
    Button btnThem, btnCapNhat;
    EditText edText;
    int p;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        lsView = findViewById(R.id.lsView);
        btnThem = findViewById(R.id.btnThem);
        btnCapNhat= findViewById(R.id.btnCapnhat);
        edText = findViewById(R.id.edText);

        arrayMonhoc = new ArrayList<>();
        arrayMonhoc.add("Android");
        arrayMonhoc.add("Java");
        arrayMonhoc.add("Python");
        arrayMonhoc.add("C++");
        arrayMonhoc.add("Ruby");
        arrayMonhoc.add("Rails");

        adapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, arrayMonhoc);
        lsView.setAdapter(adapter);

        btnThem.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
                arrayMonhoc.add(edText.getText().toString());
                adapter.notifyDataSetChanged();
                edText.setText("");
           }
        });
        btnCapNhat.setOnClickListener(v->{

            if(p != -1){
                arrayMonhoc.set(p, edText.getText().toString());
                adapter.notifyDataSetChanged();
            }
            p =-1;
            edText.setText("");

        });
        lsView.setOnItemClickListener((parent, view, position, id) -> {
            p = position;
            edText.setText(arrayMonhoc.get(position));
        });

        lsView.setOnItemLongClickListener((parent, view, position, id) -> {
            arrayMonhoc.remove(position);
            adapter.notifyDataSetChanged();
            return false;
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}