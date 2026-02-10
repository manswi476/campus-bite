package com.example.campusbiteadmin;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.os.Bundle;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class SnacksList extends AppCompatActivity {

    RecyclerView mRecyclerView;
    List<FoodData> foodData;

    ProgressDialog progressDialog;

    private ValueEventListener eventListener;

    FirebaseDatabase database;
    DatabaseReference myRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_snacks_list);


            mRecyclerView = (RecyclerView)findViewById(R.id.icerecyclerView);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(this,1);
            mRecyclerView.setLayoutManager(gridLayoutManager);

            progressDialog = new ProgressDialog(SnacksList.this);
            progressDialog.setMessage("LOADING ..");
            progressDialog.setCanceledOnTouchOutside(false);

            String userid = FirebaseAuth.getInstance().getCurrentUser().getUid();
            database= FirebaseDatabase.getInstance();
            myRef=database.getReference("Admin").child(userid).child("Categories").child("Snacks");

            foodData=new ArrayList<>();

            final MyAdapteIcecream icecreamAdapter = new MyAdapteIcecream(SnacksList.this,foodData);
            mRecyclerView.setAdapter(icecreamAdapter);

            progressDialog.show();

            eventListener = myRef.addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {

                    foodData.clear();

                    for (DataSnapshot itemSnapshot : snapshot.getChildren()) {

                        FoodData foodData1 = itemSnapshot.getValue(FoodData.class);
                        foodData.add(foodData1);

                    }

                    icecreamAdapter.notifyDataSetChanged();
                    progressDialog.dismiss();

                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                    progressDialog.dismiss();

                }
            });


    }

}