package com.example.campusbiteadmin.fragments;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.campusbiteadmin.CakeList;
import com.example.campusbiteadmin.IcecreamList;
import com.example.campusbiteadmin.R;
import com.example.campusbiteadmin.SnacksList;
import com.example.campusbiteadmin.SouthList;
import com.example.campusbiteadmin.UploadFood;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class HomeFragment extends Fragment {

    FloatingActionButton fb;
    Button Cake, Icecream, Snacks, Southfood;

    FirebaseAuth firebaseAuth;
    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_home, container, false);

        fb = root.findViewById(R.id.btnadd);
        Cake = root.findViewById(R.id.buttonCake);
        Icecream = root.findViewById(R.id.buttonIcecream);
        Snacks = root.findViewById(R.id.buttonSnacks);
        Southfood = root.findViewById(R.id.buttonsouthIndian);

        firebaseAuth = FirebaseAuth.getInstance();
        firebaseDatabase = FirebaseDatabase.getInstance();
        databaseReference = firebaseDatabase.getReference();

        Cake.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(getContext(), CakeList.class);
                getContext().startActivity(intent);
            }
        });

        Icecream.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), IcecreamList.class);
                getContext().startActivity(intent);
            }
        });

        Snacks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), SnacksList.class);
                getContext().startActivity(intent);
            }
        });

        Southfood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), SouthList.class);
                getContext().startActivity(intent);
            }
        });

        fb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(getContext(), UploadFood.class);
                startActivity(intent);
            }
        });

        return root;
    }
}