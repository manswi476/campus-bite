package com.example.campusbiteadmin;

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
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.example.campusbiteadmin.Models.AdminData;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Register extends AppCompatActivity {

    private RelativeLayout rlayout;
    private Animation animation;
    private EditText name, email, pass, repass, emno, restName, restAdd;
    private Spinner collegeSpinner;
    private Button save;
    private AdminData adminData;

    // Firebase
    private FirebaseAuth firebaseAuth;
    private FirebaseDatabase database;
    private DatabaseReference myRef;

    // Progress Dialog
    private ProgressDialog progressDialog;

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

        initializeUI();
        storeData();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void initializeUI() {
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("REGISTERING ...");

        name = findViewById(R.id.ename);
        email = findViewById(R.id.eemail);
        pass = findViewById(R.id.epassword);
        repass = findViewById(R.id.erepassword);
        emno = findViewById(R.id.emn);
        restName = findViewById(R.id.erestname);
        restAdd = findViewById(R.id.erestaddress);
        collegeSpinner = findViewById(R.id.spinner_college);
        save = findViewById(R.id.submit);

        // Set up spinner with only one college
        String[] collegeArray = {"PRMCEM - Prof Ram Meghe College of Engineering & Management"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, collegeArray);
        collegeSpinner.setAdapter(adapter);

        adminData = new AdminData();
        database = FirebaseDatabase.getInstance();
        myRef = database.getReference();
    }

    private void storeData() {
        save.setOnClickListener(view -> {
            progressDialog.show();

            String password = pass.getText().toString().trim();
            String repassword = repass.getText().toString().trim();
            String selectedCollege = collegeSpinner.getSelectedItem().toString();

            // Store profile data
            adminData.setName(name.getText().toString().trim());
            adminData.setEmail(email.getText().toString().trim());
            adminData.setMno(emno.getText().toString().trim());
            adminData.setCollegeName(selectedCollege);
            adminData.setRestaurantName(restName.getText().toString().trim());
            adminData.setRestaurantAddress(restAdd.getText().toString().trim());

            // Validate Data
            if (TextUtils.isEmpty(adminData.getName())) {
                showToast("Please Enter Full Name");
                return;
            }
            if (TextUtils.isEmpty(adminData.getEmail())) {
                showToast("Please Enter Email");
                return;
            }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(adminData.getEmail()).matches()) {
                showToast("Please Enter a Valid Email");
                return;
            }
            if (TextUtils.isEmpty(password) || password.length() < 6) {
                showToast("Password must be at least 6 characters");
                return;
            }
            if (!password.equals(repassword)) {
                showToast("Passwords do not match");
                return;
            }
            if (TextUtils.isEmpty(adminData.getMno()) || adminData.getMno().length() != 10) {
                showToast("Please Enter a Valid 10-digit Mobile Number");
                return;
            }
            if (TextUtils.isEmpty(adminData.getRestaurantName())) {
                showToast("Please Enter Restaurant Name");
                return;
            }
            if (TextUtils.isEmpty(adminData.getRestaurantAddress())) {
                showToast("Please Enter Restaurant Address");
                return;
            }

            // Firebase Registration
            firebaseAuth.createUserWithEmailAndPassword(adminData.getEmail(), password)
                    .addOnCompleteListener(Register.this, task -> {
                        if (task.isSuccessful()) {
                            String key = firebaseAuth.getCurrentUser().getUid();
                            adminData.setAdminKey(key);
                            myRef.child("Admin").child(key).child("Profile").setValue(adminData);

                            progressDialog.dismiss();
                            Toast.makeText(Register.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(Register.this, Login.class));
                            finish();
                        } else {
                            progressDialog.dismiss();
                            showToast("Error: " + task.getException().getMessage());
                        }
                    });
        });
    }

    private void showToast(String message) {
        Toast.makeText(Register.this, message, Toast.LENGTH_SHORT).show();
        progressDialog.dismiss();
    }
}
