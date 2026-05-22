package com.example.kutira_kone.swap;

import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.kutira_kone.R;
import com.example.kutira_kone.models.SwapRequest;
import java.util.List;

public class SwapAdapter extends RecyclerView.Adapter<SwapAdapter.ViewHolder> {

    List<SwapRequest> list;
    Context context;

    public SwapAdapter(List<SwapRequest> list, Context context) {
        this.list    = list;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_swap, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SwapRequest req = list.get(position);
        holder.tvRequester.setText("From: " + req.getRequesterName());
        holder.tvOffer.setText(req.getOfferDescription());
        holder.tvStatus.setText(req.getStatus().toUpperCase());

        holder.btnAccept.setOnClickListener(v -> updateStatus(req.getId(), "accepted"));
        holder.btnReject.setOnClickListener(v -> updateStatus(req.getId(), "rejected"));

        if (!req.getStatus().equals("pending")) {
            holder.btnAccept.setEnabled(false);
            holder.btnReject.setEnabled(false);
        }
    }

    private void updateStatus(String id, String status) {
        FirebaseFirestore.getInstance()
                .collection("swap_requests")
                .document(id)
                .update("status", status)
                .addOnSuccessListener(unused ->
                        Toast.makeText(context, "Request " + status, Toast.LENGTH_SHORT).show());
    }

    @Override
    public int getItemCount() { return list.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRequester, tvOffer, tvStatus;
        Button btnAccept, btnReject;

        ViewHolder(View itemView) {
            super(itemView);
            tvRequester = itemView.findViewById(R.id.tv_requester);
            tvOffer     = itemView.findViewById(R.id.tv_offer);
            tvStatus    = itemView.findViewById(R.id.tv_status);
            btnAccept   = itemView.findViewById(R.id.btn_accept);
            btnReject   = itemView.findViewById(R.id.btn_reject);
        }
    }
}
