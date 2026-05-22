package com.example.kutira_kone.browse;

import android.app.AlertDialog;
import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.kutira_kone.R;
import com.example.kutira_kone.models.FabricScrap;
import com.example.kutira_kone.models.SwapRequest;
import java.util.List;

public class ScrapAdapter extends RecyclerView.Adapter<ScrapAdapter.ViewHolder> {

    List<FabricScrap> list;
    Context context;

    public ScrapAdapter(List<FabricScrap> list, Context context) {
        this.list    = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_scrap, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FabricScrap scrap = list.get(position);

        holder.tvMaterial.setText(scrap.getMaterialType());
        holder.tvSize.setText(scrap.getSizeMeters() + " meters");
        holder.tvColor.setText(scrap.getColor());
        holder.tvShop.setText(scrap.getShopName() + " · " + scrap.getVillage());
        holder.tvType.setText(scrap.getListingType().toUpperCase());

        if (scrap.getListingType().equals("sell")) {
            holder.tvPrice.setText("₹" + (int) scrap.getPrice());
            holder.tvPrice.setVisibility(View.VISIBLE);
        } else {
            holder.tvPrice.setVisibility(View.GONE);
        }

        Glide.with(context).load(scrap.getImageUrl())
                .placeholder(R.mipmap.ic_launcher)
                .into(holder.ivScrap);

        holder.btnAction.setText(scrap.getListingType().equals("sell") ? "Buy" : "Swap");
        holder.btnAction.setOnClickListener(v -> showSwapDialog(scrap));
    }

    private void showSwapDialog(FabricScrap scrap) {
        EditText input = new EditText(context);
        input.setHint("Describe what you're offering in return...");

        new AlertDialog.Builder(context)
                .setTitle("Request " + scrap.getListingType() + " — " + scrap.getMaterialType())
                .setView(input)
                .setPositiveButton("Send Request", (dialog, which) -> {
                    String offer = input.getText().toString().trim();
                    if (offer.isEmpty()) return;

                    String uid  = FirebaseAuth.getInstance().getCurrentUser().getUid();
                    SwapRequest req = new SwapRequest();
                    req.setRequesterId(uid);
                    req.setScrapId(scrap.getId());
                    req.setScrapOwnerId(scrap.getOwnerId());
                    req.setOfferDescription(offer);
                    req.setStatus("pending");
                    req.setTimestamp(System.currentTimeMillis());

                    FirebaseFirestore.getInstance()
                            .collection("swap_requests").add(req)
                            .addOnSuccessListener(r ->
                                    Toast.makeText(context, "Request sent!", Toast.LENGTH_SHORT).show());
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivScrap;
        TextView tvMaterial, tvSize, tvColor, tvShop, tvType, tvPrice;
        Button btnAction;

        ViewHolder(View itemView) {
            super(itemView);
            ivScrap      = itemView.findViewById(R.id.iv_scrap);
            tvMaterial   = itemView.findViewById(R.id.tv_material);
            tvSize       = itemView.findViewById(R.id.tv_size);
            tvColor      = itemView.findViewById(R.id.tv_color);
            tvShop       = itemView.findViewById(R.id.tv_shop);
            tvType       = itemView.findViewById(R.id.tv_type);
            tvPrice      = itemView.findViewById(R.id.tv_price);
            btnAction    = itemView.findViewById(R.id.btn_action);
        }
    }
}