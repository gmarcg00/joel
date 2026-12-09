package com.example.chucknorris_retrofit_sql;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ChistesAdapter extends RecyclerView.Adapter<ChistesAdapter.ChistesViewHolder> {

    private List<FraseChuck> listaChistes;

    public ChistesAdapter(List<FraseChuck> listaChistes) {
        this.listaChistes = listaChistes;
    }

    @NonNull
    @Override
    public ChistesViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.chiste_item, parent, false);
        return new ChistesViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ChistesViewHolder holder, int position) {
        FraseChuck frase = listaChistes.get(position);
        holder.ivChiste.setText(frase.getChiste());
        holder.ivId.setText(frase.getIdChiste());
        holder.ivFecha.setText(frase.getFechaCreacion());
    }

    @Override
    public int getItemCount() {
        return listaChistes.size();
    }

    public static class ChistesViewHolder extends RecyclerView.ViewHolder {
        TextView ivId, ivFecha, ivChiste;

        public ChistesViewHolder(@NonNull View itemView) {
            super(itemView);
            ivChiste = itemView.findViewById(R.id.txChiste);
            ivId = itemView.findViewById(R.id.txId);
            ivFecha = itemView.findViewById(R.id.txFecha);
        }
    }
}
