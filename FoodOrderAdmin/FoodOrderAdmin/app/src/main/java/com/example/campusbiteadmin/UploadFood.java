package com.example.campusbiteadmin;


import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.example.campusbiteadmin.Models.AdminData;

import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;


public class UploadFood extends AppCompatActivity {

    ImageView recipeImage;
    Uri uri;
    EditText foodname, fooddescription, foodprice;
    TextView adminid, adminphone, adminshop, adminname;
    Spinner categoryspin;
    Button selectimage, uploadfood;
    String imageUrl, category;

    FirebaseAuth firebaseAuth;
    FirebaseDatabase primaryDatabase;
    DatabaseReference myRef;
    FirebaseStorage secondaryStorage;
    StorageReference storageRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_food);

        // UI Initialization
        recipeImage = findViewById(R.id.iv_foodImage);
        foodname = findViewById(R.id.txt_recipe_name);
        fooddescription = findViewById(R.id.txt_description);
        foodprice = findViewById(R.id.txt_price);
        categoryspin = findViewById(R.id.food_cat);
        selectimage = findViewById(R.id.seleceImage);
        uploadfood = findViewById(R.id.uploadFood);
        adminid = findViewById(R.id.adminid);
        adminid.setVisibility(View.INVISIBLE);
        adminname = findViewById(R.id.adminname);
        adminshop = findViewById(R.id.adminshop);
        adminphone = findViewById(R.id.adminphone);

        // Primary Firebase (Main Database)
        primaryDatabase = FirebaseDatabase.getInstance();
        myRef = primaryDatabase.getReference();

        firebaseAuth = FirebaseAuth.getInstance();

        // Initialize Secondary Firebase Storage
        FirebaseApp.initializeApp(this);
        secondaryStorage = FirebaseStorage.getInstance("gs://cloud-burst-predication-app.appspot.com");
        storageRef = secondaryStorage.getReference().child("CampusBiteImages");

        fetchAdminProfile();

        categoryspin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                category = parent.getItemAtPosition(position).toString().trim();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        selectimage.setOnClickListener(v -> {
            Intent photoPicker = new Intent(Intent.ACTION_PICK);
            photoPicker.setType("image/*");
            startActivityForResult(photoPicker, 1);
        });

        uploadfood.setOnClickListener(v -> uploadImage());
    }

    private void fetchAdminProfile() {
        DatabaseReference databaseReference = primaryDatabase.getReference()
                .child("Admin").child(firebaseAuth.getCurrentUser().getUid()).child("Profile");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                AdminData member = dataSnapshot.getValue(AdminData.class);
                if (member != null) {
                    adminname.setText(member.getName());
                    adminphone.setText(member.getMno());
                    adminshop.setText(member.getRestaurantName());
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Toast.makeText(getApplicationContext(), "Retrieve Failed!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK && data != null) {
            uri = data.getData();
            recipeImage.setImageURI(uri);
        } else {
            Toast.makeText(this, "You have not picked an image", Toast.LENGTH_SHORT).show();
        }
    }

    private void uploadImage() {
        if (uri == null) {
            Toast.makeText(this, "Please select an image first", Toast.LENGTH_SHORT).show();
            return;
        }

        final ProgressDialog progressDialog = new ProgressDialog(UploadFood.this);
        progressDialog.setMessage("Uploading Food Image...");
        progressDialog.show();

        StorageReference imageRef = storageRef.child(uri.getLastPathSegment());
        imageRef.putFile(uri).addOnSuccessListener(taskSnapshot -> {
            taskSnapshot.getStorage().getDownloadUrl().addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    imageUrl = task.getResult().toString();
                    Toast.makeText(UploadFood.this, "Image uploaded", Toast.LENGTH_SHORT).show();
                    uploadRecipeData();
                }
                progressDialog.dismiss();
            });
        }).addOnFailureListener(e -> {
            Toast.makeText(UploadFood.this, "Image Upload Failed!", Toast.LENGTH_SHORT).show();
            progressDialog.dismiss();
        });
    }

    private void uploadRecipeData() {
        final ProgressDialog progressDialog = new ProgressDialog(UploadFood.this);
        progressDialog.setMessage("Uploading Food Details...");
        progressDialog.show();

        String userid = firebaseAuth.getCurrentUser().getUid();
        adminid.setText(userid);

        FoodData foodData = new FoodData();
        foodData.setAdminname(adminname.getText().toString());
        foodData.setAdminshopname(adminshop.getText().toString());
        foodData.setAdminphoneno(adminphone.getText().toString());
        foodData.setAdminID(adminid.getText().toString());
        foodData.setFoodcategory(category);
        foodData.setFoodname(foodname.getText().toString());
        foodData.setFooddescription(fooddescription.getText().toString());
        foodData.setFoodprice(foodprice.getText().toString());
        foodData.setFoodimage(imageUrl);

        DatabaseReference adminRef = myRef.child("Admin").child(userid).child("Categories").child(category).child(foodname.getText().toString());
        DatabaseReference globalRef = myRef.child("Categories").child(category).child(foodname.getText().toString());

        adminRef.setValue(foodData).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                globalRef.setValue(foodData).addOnCompleteListener(task1 -> {
                    if (task1.isSuccessful()) {
                        Toast.makeText(UploadFood.this, "Food Uploaded Successfully", Toast.LENGTH_SHORT).show();
                        progressDialog.dismiss();
                        startActivity(new Intent(UploadFood.this, MainActivity.class));
                    }
                });
            }
        }).addOnFailureListener(e -> {
            Toast.makeText(UploadFood.this, "Failed To Upload..", Toast.LENGTH_SHORT).show();
            progressDialog.dismiss();
        });
    }
}
