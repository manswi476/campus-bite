package com.example.campusbiteuser;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.campusbiteuser.Models.OrderData;
import com.example.campusbiteuser.Models.UserData;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.DateFormat;
import java.util.Calendar;

public class OrderActivity extends AppCompatActivity {

    TextView Ashopname, Adminame, Amno, Akey;
    TextView oname, oprice, ocategory, okey;
    TextView cname, cphone, ckey, orderdate, orderqty, ordermembership;
    RadioGroup paymentGroup;
    RadioButton radioCOD, radioOnline;
    ImageView imageView, qrCodeImage;
    EditText custaddress, referenceId;
    String imglink, deliverystatus = "", paymentMode = "", qrCodeUrl = "https://your-qr-code-url.com";

    FirebaseAuth firebaseAuth;
    FirebaseDatabase firebaseDatabase;
    FirebaseDatabase database;
    DatabaseReference myRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        // Initialize Views
        Ashopname = findViewById(R.id.adminshopname);
        Adminame = findViewById(R.id.adminname);
        Amno = findViewById(R.id.adminmobile);
        Akey = findViewById(R.id.adminkey);
        oname = findViewById(R.id.foodname);
        oprice = findViewById(R.id.foodprice);
        ocategory = findViewById(R.id.foodcategory);
        okey = findViewById(R.id.orderkey);
        cname = findViewById(R.id.custname);
        cphone = findViewById(R.id.custphone);
        ckey = findViewById(R.id.custkey);
        custaddress = findViewById(R.id.custaddress);
        orderdate = findViewById(R.id.ordertime);
        imageView = findViewById(R.id.foodimage);
        orderqty = findViewById(R.id.foodquantity);
        ordermembership = findViewById(R.id.foodmembership);

        paymentGroup = findViewById(R.id.payment_radio_group);
        radioCOD = findViewById(R.id.cod_radio_btn);
        radioOnline = findViewById(R.id.online_radio_btn);
        qrCodeImage = findViewById(R.id.qr_code_image);
        referenceId = findViewById(R.id.reference_id);

        // Firebase Initialization
        database = FirebaseDatabase.getInstance();
        myRef = database.getReference("OrderDetails");
        firebaseAuth = FirebaseAuth.getInstance();
        firebaseDatabase = FirebaseDatabase.getInstance();

        // Hide QR Code and Reference ID initially
        qrCodeImage.setVisibility(View.GONE);
        referenceId.setVisibility(View.GONE);

        // Handle Payment Selection
        paymentGroup.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.online_radio_btn) {
                qrCodeImage.setVisibility(View.VISIBLE);
                referenceId.setVisibility(View.VISIBLE);
                paymentMode = "Online Payment";
            } else {
                qrCodeImage.setVisibility(View.GONE);
                referenceId.setVisibility(View.GONE);
                paymentMode = "Cash on Delivery";
            }
        });

        // Fetch user details
        DatabaseReference databaseReference = firebaseDatabase.getReference()
                .child("User").child(firebaseAuth.getCurrentUser().getUid()).child("Profile");

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                UserData member = dataSnapshot.getValue(UserData.class);
                if (member != null) {
                    cname.setText(member.getName());
                    cphone.setText(member.getMno());
                    ckey.setText(member.getUserKey());
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Toast.makeText(getApplicationContext(), "Retrieve Failed!", Toast.LENGTH_SHORT).show();
            }
        });

        // Get Data from Intent
        Bundle mBundle = getIntent().getExtras();
        if (mBundle != null) {
            oname.setText(mBundle.getString("foodName"));
            oprice.setText(mBundle.getString("foodPrice"));
            ocategory.setText(mBundle.getString("foodCategory"));
            Akey.setText(mBundle.getString("aKey"));
            Ashopname.setText(mBundle.getString("aShopname"));
            Adminame.setText(mBundle.getString("aName"));
            Amno.setText(mBundle.getString("aMno"));
            imglink = mBundle.getString("fImage");
            orderqty.setText(mBundle.getString("fqty"));
            ordermembership.setText(mBundle.getString("MembershipStatus"));

            Glide.with(this)
                    .load(mBundle.getString("fImage"))
                    .into(imageView);
        }
    }

    public void confirmOrder(View view) {
        // Validate Reference ID if Online Payment is selected
        if (paymentMode.equals("Online Payment") && referenceId.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Please enter Reference ID for Online Payment", Toast.LENGTH_SHORT).show();
            return;
        }

        String key = myRef.push().getKey();
        String myCurrentDateTime = DateFormat.getDateTimeInstance().format(Calendar.getInstance().getTime());

        OrderData orderData = new OrderData();
        orderData.setAkey(Akey.getText().toString());
        orderData.setAname(Adminame.getText().toString());
        orderData.setAshop(Ashopname.getText().toString());
        orderData.setAphone(Amno.getText().toString());
        orderData.setCaddress(custaddress.getText().toString().trim());
        orderData.setCkey(ckey.getText().toString());
        orderData.setCname(cname.getText().toString());
        orderData.setCphone(cphone.getText().toString());
        orderData.setFimage(imglink);
        orderData.setFoodname(oname.getText().toString());
        orderData.setFoodcategory(ocategory.getText().toString());
        orderData.setFoodprice(oprice.getText().toString());
        orderData.setOrderkey(key);
        orderData.setOrderdate(myCurrentDateTime);
        orderData.setStatus("Pending");
        orderData.setFqt(orderqty.getText().toString());
        orderData.setFmembership(ordermembership.getText().toString());
        orderData.setFdeliverymode(paymentMode);
        orderData.setPaymentMode(paymentMode);
        orderData.setReferenceId(referenceId.getText().toString().trim());
        orderData.setQrCodeUrl(qrCodeUrl);

        myRef.child(key).setValue(orderData);
        Toast.makeText(this, "Order Placed Successfully", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(getApplicationContext(), MainActivity.class));
    }
}
