package com.example.campusbiteuser.fragments;

import android.app.ProgressDialog;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.campusbiteuser.Models.OrderData;
import com.example.campusbiteuser.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;


public class ApproveOrderFragment extends Fragment {

    FirebaseAuth firebaseAuth;
    DatabaseReference mainref;
    ListView lv1;
    myadapter myad;
    ArrayList<OrderData> al = new ArrayList<>();
    String key;
    ProgressDialog progressDialog;

    public ApproveOrderFragment() {
        // Required empty public constructor
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_approve_order, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        lv1=getActivity().findViewById(R.id.lvapprove);

        progressDialog = new ProgressDialog(getContext());
        progressDialog.setMessage("LOADING ..");
        progressDialog.setCanceledOnTouchOutside(false);

        myad = new myadapter();
        lv1.setAdapter(myad);

        firebaseAuth = FirebaseAuth.getInstance();
        key = firebaseAuth.getCurrentUser().getUid();

        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        mainref  = firebaseDatabase.getReference("OrderDetails");

        /*
        mainref.orderByChild("status").equalTo("Pending").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                Log.d("vmm_reject",dataSnapshot.toString());
                al.clear();
                for (DataSnapshot sin : dataSnapshot.getChildren()){
                    OrderData obj = sin.getValue(OrderData.class);
                    al.add(obj);

                }
                myad.notifyDataSetChanged();



            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {

            }
        });

         */

        progressDialog.show();

        mainref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                Log.d("mymsg", dataSnapshot.toString());
                if (dataSnapshot.exists()) {
                    al.clear();
                    for (DataSnapshot Doctor : dataSnapshot.getChildren()) {
                        OrderData obj = Doctor.getValue(OrderData.class);
                        // Log.d("mymsg", Doctorid + "..." + obj.getEmail() + "...." + pass + "..." + obj.getPassword());
                        //Toast.makeText(getContext(), "Key:"+key, Toast.LENGTH_SHORT).show();
                        if (key.equals(obj.getCkey()) )
                        {
                            if (obj.getStatus().equals("approve")) {

                                al.add(obj);
                            }
                            myad.notifyDataSetChanged();
                            progressDialog.dismiss();

                        }

                    }
                    //myad.notifyDataSetChanged();

                } else {
                    Toast.makeText(getContext(), "DB Not Exists", Toast.LENGTH_SHORT).show();
                    progressDialog.dismiss();

                }

            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {

            }
        });

    }

    class myadapter extends BaseAdapter
    {

        @Override
        public int getCount() {
            return al.size();
        }

        @Override
        public Object getItem(int position) {
            return al.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position*10;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            LayoutInflater inflater = LayoutInflater.from(parent.getContext());
            convertView = inflater.inflate(R.layout.ordercarddesign,parent,false);
            final OrderData dd = al.get(position);
            ImageView imv1;
            final TextView tv1,tv2,tv3,tv4,tv5,tv6,tv7,tv8,tv9;
            Button bt1;
            imv1= convertView.findViewById(R.id.imv111);
            tv1= convertView.findViewById(R.id.tv111);
            tv2= convertView.findViewById(R.id.tv222);
            tv3= convertView.findViewById(R.id.tv333);
            tv4= convertView.findViewById(R.id.tv444);
            tv5= convertView.findViewById(R.id.tv555);
            tv6= convertView.findViewById(R.id.tv666);
            tv7= convertView.findViewById(R.id.date);
            tv8= convertView.findViewById(R.id.tvmembership);
            tv9= convertView.findViewById(R.id.tvQTy);
            bt1=convertView.findViewById(R.id.bt1);
            bt1.setText("Cancel");
            bt1.setVisibility(View.GONE);

            //Picasso.get().load(dd.getFimage()).into(imv1);
            Glide.with(getContext())
                    .load(dd.getFimage())
                    .into(imv1);
            tv1.setText(dd.foodname);
            tv2.setText(dd.foodcategory);
            tv3.setText(dd.cname);
            tv4.setText(dd.cphone);
            tv5.setText(dd.caddress);
            tv6.setText(dd.foodprice);
            tv7.setText(dd.orderdate);
            tv8.setText("Membership: "+dd.fmembership);
            tv9.setText("Qty: "+dd.fqt);
            bt1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    mainref.child(dd.getOrderkey()).child("status").setValue("Pending");
                    Toast.makeText(getActivity(), "Order Cancel Successfully", Toast.LENGTH_SHORT).show();

                }
            });

            return convertView;

        }

    }


}