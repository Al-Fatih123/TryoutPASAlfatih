package com.example.tryoutpasalfatih;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class adapterlistbangun extends RecyclerView.Adapter<adapterlistbangun.ViewHolder> {

    private List<bangundatarmodel> listbangun;


    // constructor
    public adapterlistbangun(ArrayList<bangundatarmodel> listbangun) {
        this.listbangun = listbangun;
    }

    // ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvnama;
        TextView tvrumus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvnama = itemView.findViewById(R.id.tvnama);
            tvrumus = itemView.findViewById(R.id.tvrumus);
        }
    }

    @NonNull
    @Override
    public adapterlistbangun.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_bangun, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull adapterlistbangun.ViewHolder holder, int position) {
        String nama = listbangun.get(position).getNama();
        String rumus = listbangun.get(position).getRumus();
        holder.tvnama.setText(nama);
        holder.tvrumus.setText(rumus);
    }

    @Override
    public int getItemCount() {
        return listbangun.size();
    }
}
