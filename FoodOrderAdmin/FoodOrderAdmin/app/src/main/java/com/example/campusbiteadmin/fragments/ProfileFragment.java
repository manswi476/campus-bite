package com.example.campusbiteadmin.fragments;

import android.app.ProgressDialog;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.example.campusbiteadmin.Models.AdminData;
import com.example.campusbiteadmin.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileFragment extends Fragment {

    private View v;
    private TextView aemail, aname, amobile, acollege, ashopname, ashopaddress;
    private FirebaseAuth firebaseAuth;
    private CircleImageView profileimgview;
    private ProgressDialog progressDialog;
    private FirebaseDatabase firebaseDatabase;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        v = inflater.inflate(R.layout.fragment_profile, container, false);

        // Initializing Views
        aemail = v.findViewById(R.id.txtaemail);
        aname = v.findViewById(R.id.txtaname);
        amobile = v.findViewById(R.id.txt_amobileno);
        acollege = v.findViewById(R.id.txt_college_name); // Added College Name
        ashopname = v.findViewById(R.id.txt_ashopname);
        ashopaddress = v.findViewById(R.id.txt_ashopaddress);
        profileimgview = v.findViewById(R.id.profile_imageview);

        progressDialog = new ProgressDialog(getContext());
        progressDialog.setMessage("LOADING ...");

        firebaseAuth = FirebaseAuth.getInstance();
        firebaseDatabase = FirebaseDatabase.getInstance();

        fetchAdminProfileData();

        return v;
    }

    private void fetchAdminProfileData() {
        progressDialog.show();
        DatabaseReference databaseReference = firebaseDatabase.getReference().child("Admin")
                .child(firebaseAuth.getCurrentUser().getUid()).child("Profile");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    AdminData member = dataSnapshot.getValue(AdminData.class);
                    if (member != null) {
                        aname.setText(member.getName() != null ? member.getName() : "N/A");
                        aemail.setText(member.getEmail() != null ? member.getEmail() : "N/A");
                        amobile.setText(member.getMno() != null ? member.getMno() : "N/A");
                        acollege.setText(member.getCollegeName() != null ? member.getCollegeName() : "N/A");
                        ashopname.setText(member.getRestaurantName() != null ? member.getRestaurantName() : "N/A");
                        ashopaddress.setText(member.getRestaurantAddress() != null ? member.getRestaurantAddress() : "N/A");

                        // Uncomment if an image URL is available
                        /*
                        Glide.with(getContext())
                                .load(member.getImgurl())
                                .into(profileimgview);
                        */
                    }
                } else {
                    Toast.makeText(getContext(), "No Profile Data Found!", Toast.LENGTH_SHORT).show();
                }
                progressDialog.dismiss();
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Toast.makeText(getContext(), "Retrieve Failed! " + databaseError.getMessage(), Toast.LENGTH_SHORT).show();
                progressDialog.dismiss();
            }
        });
    }
}
