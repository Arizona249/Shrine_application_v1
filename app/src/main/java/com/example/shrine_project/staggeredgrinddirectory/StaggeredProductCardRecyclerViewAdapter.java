package com.example.shrine_project.staggeredgrinddirectory;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.shrine_project.R;
import com.example.shrine_project.network.ImageRequester;
import com.example.shrine_project.network.ProductEntry;

import java.util.List;

public class StaggeredProductCardRecyclerViewAdapter extends RecyclerView.Adapter<StaggeredProductCardViewHolder> {


    private List<ProductEntry> productList;

    private ImageRequester imageRequester;

    public StaggeredProductCardRecyclerViewAdapter(List<ProductEntry> productList) {
        this.productList = productList;
        imageRequester = ImageRequester.getInstance();
    }

    @Override
    public int getItemViewType(int position) {
        return position % 3;
    }

    @NonNull
    @Override
    public StaggeredProductCardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Log.d("hello", "onCreateViewHolder: "+viewType);
        int layoutId;
        if (viewType == 1) {
            layoutId = R.layout.staggered_product_card_second;
        } else if (viewType == 2) {
            layoutId = R.layout.staggered_product_card_third;
        }
        layoutId = R.layout.staggered_product_card_first;

        View layoutView = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new StaggeredProductCardViewHolder(layoutView);
    }

    @Override
    public void onBindViewHolder(@NonNull StaggeredProductCardViewHolder holder, int position) {
        if (productList != null && position < productList.size()) {
            ProductEntry product = productList.get(position);
            Log.d("hello", "onBindViewHolder: "+holder.productTitle);
            holder.productTitle.setText(product.title);
            holder.productPrice.setText(product.price);
            imageRequester.setImageFromUrl(holder.productImage, product.url);
        }
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }
}
