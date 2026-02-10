package com.example.campusbiteuser;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.firebase.database.DatabaseReference;

public class DetailPage extends AppCompatActivity {

    TextView Ashopname, Adminame, Amno, fname, fdesc, fprice, fcategory, fkey, totalprice;
    Spinner qtySpinner; // Replaced EditText with Spinner for quantity
    TextView couponcode;
    ImageView FimageView;
    Button b1, b2, b3;
    String Imagelink;
    String Coupon = "NEW2025";
    String membershipstatus = "";
    RadioButton radioYes, radioNo;
    int price, qt, cal;
    DatabaseReference databaseReference;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_page);

        fname = findViewById(R.id.foodname);
        fdesc = findViewById(R.id.fooddesc);
        fprice = findViewById(R.id.foodprice);
        FimageView = findViewById(R.id.foodimage);
        fcategory = findViewById(R.id.foodcategory);
        fkey = findViewById(R.id.adminkey);
        Ashopname = findViewById(R.id.adminshopname);
        Adminame = findViewById(R.id.adminname);
        Amno = findViewById(R.id.adminmobile);

        radioYes = findViewById(R.id.male_radio_btn);
        radioNo = findViewById(R.id.female_radio_btn);

        qtySpinner = findViewById(R.id.foodqty_spinner); // Spinner for quantity
        couponcode = findViewById(R.id.edcouponcode);
        totalprice = findViewById(R.id.totalcost);

        b1 = findViewById(R.id.applycopon);
        b2 = findViewById(R.id.btnconfirmorder);
        b3 = findViewById(R.id.caltotal);

        progressDialog = new ProgressDialog(DetailPage.this);
        progressDialog.setMessage("Creating Post ...");

        // Populate Spinner with values 1 to 15
        String[] qtyArray = new String[15];
        for (int i = 0; i < 15; i++) {
            qtyArray[i] = String.valueOf(i + 1);
        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, qtyArray);
        qtySpinner.setAdapter(adapter);

        // Get selected quantity from spinner
        qtySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                qt = Integer.parseInt(qtyArray[position]);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                qt = 1; // Default quantity
            }
        });

        Bundle mBundle = getIntent().getExtras();
        if (mBundle != null) {
            fname.setText(mBundle.getString("FoodName"));
            fdesc.setText("Desc: " + mBundle.getString("FoodDescription"));
            fprice.setText(mBundle.getString("FoodPrice"));
            fcategory.setText(mBundle.getString("FoodCategory"));
            fkey.setText(mBundle.getString("FoodPublisherid"));
            Ashopname.setText(mBundle.getString("FoodAdminShopName"));
            Adminame.setText(mBundle.getString("FoodAdminName"));
            Amno.setText(mBundle.getString("FoodAdminPhone"));
            Imagelink = mBundle.getString("FoodImage");

            Glide.with(this)
                    .load(mBundle.getString("FoodImage"))
                    .into(FimageView);
        }

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (couponcode.getText().toString().equals(Coupon)) {
                    price = Integer.parseInt(fprice.getText().toString());
                    cal = price * qt;
                    int discount = (20 * cal) / 100;
                    int tot = cal - discount;
                    totalprice.setText("Total: " + tot + " Rs/-");
                    b3.setVisibility(View.GONE);
                    Toast.makeText(DetailPage.this, "Coupon Code Applied", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(DetailPage.this, "Coupon Code not Valid!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        b3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                price = Integer.parseInt(fprice.getText().toString());
                cal = price * qt;
                totalprice.setText("Total: " + cal + " Rs/-");
            }
        });

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                membershipstatus = radioYes.isChecked() ? "Yes" : "No";

                startActivity(new Intent(getApplicationContext(), OrderActivity.class)
                        .putExtra("foodName", fname.getText().toString())
                        .putExtra("foodCategory", fcategory.getText().toString())
                        .putExtra("foodPrice", totalprice.getText().toString())
                        .putExtra("aKey", fkey.getText().toString())
                        .putExtra("aShopname", Ashopname.getText().toString())
                        .putExtra("aName", Adminame.getText().toString())
                        .putExtra("aMno", Amno.getText().toString())
                        .putExtra("fImage", Imagelink)
                        .putExtra("fqty", String.valueOf(qt)) // Send selected quantity
                        .putExtra("MembershipStatus", membershipstatus)
                );

                finish();
            }
        });
    }
}
