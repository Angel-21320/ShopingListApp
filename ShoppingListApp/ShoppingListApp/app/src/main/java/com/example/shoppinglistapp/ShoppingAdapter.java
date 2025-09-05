package com.example.shoppinglistapp;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ShoppingAdapter extends RecyclerView.Adapter<ShoppingAdapter.VH> {
    private final List<ShoppingItem> items = new ArrayList<>();

    public void setData(List<ShoppingItem> data) {
        items.clear();
        items.addAll(data);
        notifyDataSetChanged();
    }

    public void add(ShoppingItem it) {
        items.add(it);
        notifyItemInserted(items.size() - 1);
    }

    public void removeAt(int pos) {
        if (pos >= 0 && pos < items.size()) {
            items.remove(pos);
            notifyItemRemoved(pos);
        }
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_shopping, parent, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH h, int pos) {
        ShoppingItem it = items.get(pos);
        h.tvItemName.setText(it.getName());
        h.tvQty.setText("Cantidad: " + it.getQty());
        h.cbDone.setOnCheckedChangeListener(null);
        h.cbDone.setChecked(it.isDone());

        h.tvItemName.setPaintFlags(it.isDone()
                ? h.tvItemName.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
                : h.tvItemName.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));

        h.cbDone.setOnCheckedChangeListener((buttonView, isChecked) -> {
            it.setDone(isChecked);
            notifyItemChanged(h.getAdapterPosition());
        });
    }

    @Override public int getItemCount() { return items.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvItemName, tvQty;
        CheckBox cbDone;
        VH(View v) {
            super(v);
            tvItemName = v.findViewById(R.id.tvItemName);
            tvQty = v.findViewById(R.id.tvQty);
            cbDone = v.findViewById(R.id.cbDone);
        }
    }
}
