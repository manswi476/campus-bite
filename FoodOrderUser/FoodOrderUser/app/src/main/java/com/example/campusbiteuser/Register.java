package com.example.campusbiteuser;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.campusbiteuser.Models.UserData;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Register extends AppCompatActivity {

    private RelativeLayout rlayout;
    private Animation animation;
    EditText name, email, pass, repass, emno; // Declaration
    Spinner spinnerCollege; // Spinner for College
    Button save;
    UserData userData;

    String selectedCollege; // Variable to store selected college

    // Firebase
    FirebaseAuth firebaseAuth;
    FirebaseDatabase database;
    DatabaseReference myRef;

    // Progress Dialog
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        Toolbar toolbar = findViewById(R.id.bgHeader);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        rlayout = findViewById(R.id.rlayout);
        animation = AnimationUtils.loadAnimation(this, R.anim.uptodowndiagonal);
        rlayout.setAnimation(animation);

        firebaseAuth = FirebaseAuth.getInstance();

        storedata();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void storedata() {

        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("REGISTERING ...");

        // Profile Details
        name = findViewById(R.id.ename);
        email = findViewById(R.id.eemail);
        pass = findViewById(R.id.epassword);
        repass = findViewById(R.id.erepassword);
        emno = findViewById(R.id.emn);
        spinnerCollege = findViewById(R.id.spinner_college); // Initialize Spinner
        save = findViewById(R.id.submit);

        // Class Object
        userData = new UserData();

        // Firebase Database Reference
        database = FirebaseDatabase.getInstance();
        myRef = database.getReference();

        // Spinner Setup
        String[] collegeList = {"PRMCEM - Prof Ram Meghe College of Engineering & Management"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, collegeList);
        spinnerCollege.setAdapter(adapter);

        spinnerCollege.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                selectedCollege = collegeList[position]; // Get selected value
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                selectedCollege = ""; // Default to empty if nothing is selected
            }
        });

        // Save Button Functionality
        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                progressDialog.show();

                // Store user input values
                String password = pass.getText().toString().trim();
                String repassword = repass.getText().toString().trim();

                userData.setName(name.getText().toString());
                userData.setEmail(email.getText().toString());
                userData.setMno(emno.getText().toString());
                userData.setCollegeName(selectedCollege); // Store College Name

                // Validation

                if (TextUtils.isEmpty(userData.getName())) {
                    Toast.makeText(Register.this, "Please Enter Full Name", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();
                    return;
                }

                if (TextUtils.isEmpty(userData.getEmail())) {
                    Toast.makeText(Register.this, "Please Enter Email", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();
                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    Toast.makeText(Register.this, "Please Enter Password", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();
                    return;
                }

                if (TextUtils.isEmpty(repassword)) {
                    Toast.makeText(Register.this, "Please Enter RePassword", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();
                    return;
                }

                if (password.length() < 6) {
                    Toast.makeText(Register.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();
                    return;
                }

                if (TextUtils.isEmpty(userData.getMno())) {
                    Toast.makeText(Register.this, "Please Enter Mobile Number", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();
                    return;
                }

                if (userData.getMno().length() != 10) {
                    Toast.makeText(Register.this, "Mobile number must be exactly 10 digits", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();
                    return;
                }

                if (TextUtils.isEmpty(selectedCollege)) {
                    Toast.makeText(Register.this, "Please Select College", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();
                    return;
                }

                // Register User in Firebase
                if (password.equals(repassword)) {
                    firebaseAuth.createUserWithEmailAndPassword(userData.getEmail(), password)
                            .addOnCompleteListener(Register.this, new OnCompleteListener<AuthResult>() {
                                @Override
                                public void onComplete(Task<AuthResult> task) {
                                    if (task.isSuccessful()) {
                                        String key = firebaseAuth.getCurrentUser().getUid();
                                        userData.setUserKey(key);
                                        myRef.child("User").child(key).child("Profile").setValue(userData);
                                        progressDialog.dismiss();
                                        Toast.makeText(Register.this, "Registration Done", Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(Register.this, Login.class));
                                        finish();
                                    } else {
                                        String msg = task.getException().toString();
                                        Toast.makeText(Register.this, "Error: " + msg, Toast.LENGTH_SHORT).show();
                                        progressDialog.dismiss();
                                    }
                                }
                            });
                } else {
                    Toast.makeText(Register.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();
                }
            }
        });
    }
}
