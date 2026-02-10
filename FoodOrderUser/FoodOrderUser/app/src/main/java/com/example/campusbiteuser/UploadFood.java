package com.example.campusbiteuser;

import androidx.annotation.NonNull;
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

import com.example.campusbiteuser.Models.UserData;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;

public class UploadFood extends AppCompatActivity {

    ImageView recipeImage;
    Uri uri;
    EditText foodname,fooddescription,foodprice;
    TextView adminid,adminphone,adminshop,adminname;
    Spinner categoryspin;
    Button selectimage, uploadfood;
    String imageUrl, category;

    String a_shopname, a_phone, a_name;

    FirebaseAuth firebaseAuth;
    FirebaseDatabase database;
    FirebaseDatabase firebaseDatabase;
    DatabaseReference myRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_food);

        recipeImage = (ImageView)findViewById(R.id.iv_foodImage);
        foodname=(EditText)findViewById(R.id.txt_recipe_name);
        fooddescription=(EditText)findViewById(R.id.txt_description);
        foodprice=(EditText)findViewById(R.id.txt_price);
        categoryspin=(Spinner) findViewById(R.id.food_cat);
        selectimage=(Button)findViewById(R.id.seleceImage);
        uploadfood=(Button)findViewById(R.id.uploadFood);
        adminid = (TextView)findViewById(R.id.adminid);
        adminid.setVisibility(View.INVISIBLE);
        adminname = (TextView)findViewById(R.id.adminname);
        adminshop = (TextView)findViewById(R.id.adminshop);
        adminphone = (TextView)findViewById(R.id.adminphone);

        database= FirebaseDatabase.getInstance();
        myRef=database.getReference();

        firebaseAuth= FirebaseAuth.getInstance();
        firebaseDatabase= FirebaseDatabase.getInstance();

        DatabaseReference databaseReference=firebaseDatabase.getReference().child("Admin").child(firebaseAuth.getCurrentUser().getUid()).child("Profile");
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                UserData member = dataSnapshot.getValue(UserData.class);
                adminname.setText(member.getName());
                adminphone.setText(member.getMno());
            }

            @Override
            public void onCancelled( DatabaseError databaseError) {

                Toast.makeText(getApplicationContext(), "Retrieve Failed !", Toast.LENGTH_SHORT).show();


            }
        });


        categoryspin.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Object value = parent.getItemAtPosition(position);
                category = value.toString().trim();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        selectimage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent photoPicker = new Intent(Intent.ACTION_PICK);
                photoPicker.setType("image/*");
                startActivityForResult(photoPicker,1);
            }
        });

        uploadfood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Toast.makeText(UploadFood.this, "save btn clicked", Toast.LENGTH_SHORT).show();
                uploadImage();
            }
        });

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(resultCode==RESULT_OK){

            uri=data.getData();
            recipeImage.setImageURI(uri);

        }
        else Toast.makeText(this, "You have not picked a image", Toast.LENGTH_SHORT).show();

    }

    public void uploadImage(){

        final ProgressDialog progressDialog = new ProgressDialog(UploadFood.this);
        progressDialog.setMessage("Uploading Reciepe Info...");
        progressDialog.show();
        StorageReference storageRefrence = FirebaseStorage.getInstance().getReference().child("ProjectImages").child(uri.getLastPathSegment());
        storageRefrence.putFile(uri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
            @Override
            public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {

                Task<Uri> uriTask= taskSnapshot.getStorage().getDownloadUrl();
                while (!uriTask.isComplete());
                Uri uriImage = uriTask.getResult();
                imageUrl= uriImage.toString();
                Toast.makeText(UploadFood.this, "Image uploaded", Toast.LENGTH_SHORT).show();
                uploadRecipeData();

            }
        });
    }

    public void uploadRecipeData(){

        final ProgressDialog progressDialog = new ProgressDialog(UploadFood.this);
        //progressDialog.setMessage("Uploading Reciepe Info...");
        //progressDialog.show();

        String userid = FirebaseAuth.getInstance().getCurrentUser().getUid();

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


        //String myCurrentDateTime = DateFormat.getDateTimeInstance().format(Calendar.getInstance().getTime());


        myRef.child("Admin").child(userid).child("Categories").child(category).child(foodname.getText().toString())
                .setValue(foodData).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {

                if (task.isSuccessful()){

                    myRef.child("Categories").child(category).child(foodname.getText().toString())
                            .setValue(foodData).addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()){
                                Toast.makeText(UploadFood.this, "Recipe Uploaded Successfully", Toast.LENGTH_SHORT).show();
                                progressDialog.dismiss();
                                //finish();
                                Intent intent = new Intent(UploadFood.this, MainActivity.class);
                                startActivity(intent);
                                Toast.makeText(UploadFood.this, "Recipe Uploaded", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });


                }

            }
        }).addOnFailureListener(new OnFailureListener() {
            @Override
            public void onFailure(@NonNull Exception e) {
                Toast.makeText(UploadFood.this,"Failed To Upload..", Toast.LENGTH_SHORT).show();
                progressDialog.dismiss();

            }
        });

    }




}