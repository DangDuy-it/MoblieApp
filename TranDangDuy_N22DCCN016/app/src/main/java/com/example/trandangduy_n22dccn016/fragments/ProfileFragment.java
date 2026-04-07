package com.example.trandangduy_n22dccn016.fragments;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.trandangduy_n22dccn016.R;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ProfileFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ProfileFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        ImageView avatar = view.findViewById(R.id.profile_avatar);
        TextView tvUsername = view.findViewById(R.id.et_username);
        TextView tvEmail = view.findViewById(R.id.et_email);


        avatar.setImageResource(R.drawable.profile_avatar);

        tvUsername.setText("bookworm99");
        tvEmail.setText("bookworm99@gmail.com");

        return view;
    }
}