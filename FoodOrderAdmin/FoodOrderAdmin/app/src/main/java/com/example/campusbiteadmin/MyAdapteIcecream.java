package com.example.campusbiteadmin;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class MyAdapteIcecream extends RecyclerView.Adapter<IcecreamViewHolder>{

    private Context mContext;
    private List<FoodData> myFoodList;

    private int lastPosition=-1;

    public MyAdapteIcecream(Context mContext, List<FoodData> myFoodList) {
        this.mContext = mContext;
        this.myFoodList = myFoodList;
    }

    @NonNull
    @Override
    public com.example.campusbiteadmin.IcecreamViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        View view= LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.food_item_card_view,viewGroup,false);
        return new com.example.campusbiteadmin.IcecreamViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull final com.example.campusbiteadmin.IcecreamViewHolder icecreamViewHolder, int i) {

        icecreamViewHolder.food_name.setText(myFoodList.get(i).getFoodname());
        icecreamViewHolder.food_price.setText("Price: "+myFoodList.get(i).getFoodprice()+"/-Rs");
        icecreamViewHolder.food_desc.setText(myFoodList.get(i).getFooddescription());
        icecreamViewHolder.food_category.setText("Category: "+myFoodList.get(i).getFoodcategory());
        icecreamViewHolder.food_publishid.setText(myFoodList.get(i).getAdminID());
        icecreamViewHolder.admin_name.setText(myFoodList.get(i).getAdminname());
        icecreamViewHolder.admin_shopname.setText(myFoodList.get(i).getAdminshopname());
        icecreamViewHolder.admin_phone.setText(myFoodList.get(i).getAdminphoneno());
        Glide.with(mContext)
                .load(myFoodList.get(i).getFoodimage())
                .into(icecreamViewHolder.food_image);

       icecreamViewHolder.food_card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent=new Intent(mContext,DetailPage.class);
                intent.putExtra("FoodName",myFoodList.get(icecreamViewHolder.getAdapterPosition()).getFoodname());
                intent.putExtra("FoodDescription",myFoodList.get(icecreamViewHolder.getAdapterPosition()).getFooddescription());
                intent.putExtra("FoodPrice",myFoodList.get(icecreamViewHolder.getAdapterPosition()).getFoodprice());
                intent.putExtra("FoodCategory",myFoodList.get(icecreamViewHolder.getAdapterPosition()).getFoodcategory());
                intent.putExtra("FoodPublisherid",myFoodList.get(icecreamViewHolder.getAdapterPosition()).getAdminID());
                intent.putExtra("FoodAdminName",myFoodList.get(icecreamViewHolder.getAdapterPosition()).getAdminname());
                intent.putExtra("FoodAdminShopName",myFoodList.get(icecreamViewHolder.getAdapterPosition()).getAdminshopname());
                intent.putExtra("FoodAdminPhone",myFoodList.get(icecreamViewHolder.getAdapterPosition()).getAdminphoneno());
                intent.putExtra("FoodImage",myFoodList.get(icecreamViewHolder.getAdapterPosition()).getFoodimage());

                mContext.startActivity(intent);


            }
        });


        setAnimation(icecreamViewHolder.itemView,i);

    }

    private void setAnimation(View viewToAnimate, int position) {

        if (position>lastPosition){

            ScaleAnimation animation = new ScaleAnimation(0.0f,1.0f,0.0f,1.0f,
                    Animation.RELATIVE_TO_SELF,0.5f,
                    Animation.RELATIVE_TO_SELF,0.5f);
            animation.setDuration(1000);
            viewToAnimate.setAnimation(animation);
            lastPosition=position;
        }

    }

    @Override
    public int getItemCount() {
       return myFoodList.size();
    }
}

class IcecreamViewHolder extends RecyclerView.ViewHolder{

    CardView food_card;
    TextView food_name, food_price, food_desc, food_category, food_publishid, admin_name, admin_shopname, admin_phone;
    ImageView food_image;

    public IcecreamViewHolder (View itemView){

        super(itemView);

        // Card View

        food_card = itemView.findViewById(R.id.foodcard);
        food_image = itemView.findViewById(R.id.foodimage);
        food_name = itemView.findViewById(R.id.foodname);
        food_price = itemView.findViewById(R.id.foodprice);
        food_category = itemView.findViewById(R.id.foodcategory);
        food_desc = itemView.findViewById(R.id.fooddesc);
        food_publishid = itemView.findViewById(R.id.adminkey);
        admin_name = itemView.findViewById(R.id.adminname);
        admin_shopname = itemView.findViewById(R.id.adminshopname);
        admin_phone = itemView.findViewById(R.id.adminmobile);

    }

}
