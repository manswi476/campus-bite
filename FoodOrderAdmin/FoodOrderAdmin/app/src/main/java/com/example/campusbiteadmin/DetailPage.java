package com.example.campusbiteadmin;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class DetailPage extends AppCompatActivity {

    TextView Ashopname,Adminame,Amno,fname,fdesc,fprice,fcategory,fkey;
    ImageView FimageView;
    Button b1,b2;
    String Key;
    DatabaseReference databaseReference;
    ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_page);

        fname=(TextView) findViewById(R.id.foodname);
        fdesc=(TextView) findViewById(R.id.fooddesc);
        fprice=(TextView) findViewById(R.id.foodprice);
        FimageView=(ImageView)findViewById(R.id.foodimage);
        fcategory=(TextView) findViewById(R.id.foodcategory);
        fkey=(TextView) findViewById(R.id.adminkey);
        Ashopname=(TextView) findViewById(R.id.adminshopname);
        Adminame=(TextView)findViewById(R.id.adminname);
        Amno=(TextView) findViewById(R.id.adminmobile);

        b1=(Button)findViewById(R.id.btnupdate);
        b2=(Button)findViewById(R.id.btndelete);

        progressDialog = new ProgressDialog(DetailPage.this);
        progressDialog.setMessage("Creating Post ...");

        Bundle mBundle = getIntent().getExtras();
        if (mBundle != null){
            fname.setText(mBundle.getString("FoodName"));
            fdesc.setText("Desc: "+mBundle.getString("FoodDescription"));
            fprice.setText("Price: "+mBundle.getString("FoodPrice")+"/-Rs");
            fcategory.setText(mBundle.getString("FoodCategory"));
            fkey.setText(mBundle.getString("FoodPublisherid"));
            Ashopname.setText(mBundle.getString("FoodAdminShopName"));
            Adminame.setText(mBundle.getString("FoodAdminName"));
            Amno.setText(mBundle.getString("FoodAdminPhone"));


            Glide.with(this)
                    .load(mBundle.getString("FoodImage"))
                    .into(FimageView);

        }



        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final DatabaseReference reference= FirebaseDatabase.getInstance().getReference().child("Admin").child(fkey.getText().toString()).child("Categories").child(fcategory.getText().toString()).child(fname.getText().toString());
                //Toast.makeText(NotesDetailActivity.this, "Date:", Toast.LENGTH_SHORT).show();
                reference.removeValue();

                final DatabaseReference refer= FirebaseDatabase.getInstance().getReference().child("Categories").child(fcategory.getText().toString()).child(fname.getText().toString());
                //Toast.makeText(NotesDetailActivity.this, "Date:", Toast.LENGTH_SHORT).show();
                refer.removeValue();

                Toast.makeText(DetailPage.this, "Recipe Deleted Successfully", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),MainActivity.class));
                finish();

            }
        });

    }



}