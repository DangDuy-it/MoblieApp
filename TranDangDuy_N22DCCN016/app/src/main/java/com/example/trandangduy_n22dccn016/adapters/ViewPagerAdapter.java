package com.example.trandangduy_n22dccn016.adapters;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.example.trandangduy_n22dccn016.fragments.BookGridFragment;
import com.example.trandangduy_n22dccn016.fragments.CartFragment;
import com.example.trandangduy_n22dccn016.fragments.ProfileFragment;

public class ViewPagerAdapter extends FragmentPagerAdapter {
    public ViewPagerAdapter(FragmentManager fm) {
        super(fm);
    }

    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0: return new BookGridFragment();
            case 1: return new CartFragment();
            case 2: return new ProfileFragment();
            default: return null;
        }
    }

    @Override
    public int getCount() { return 3; }
}