package com.example.pokedex;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonAdapter.PokemonViewHolder> {

    private List<Pokemon> listaPokemon;

    public PokemonAdapter(List<Pokemon> listaPokemons) {
        this.listaPokemon = listaPokemons;
    }

    @NonNull
    @Override
    public PokemonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.pokemon_item, parent, false);
        return new PokemonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PokemonViewHolder holder, int position) {
        Pokemon pokemon = listaPokemon.get(position);
        holder.ivId.setText(String.valueOf(pokemon.getId()));
        holder.ivNombre.setText(pokemon.getNombre());
        holder.ivPeso.setText(String.valueOf(pokemon.getPeso()));
        holder.ivAltura.setText(String.valueOf(pokemon.getAltura()));
        holder.ivNota.setText(pokemon.getNota());
    }

    @Override
    public int getItemCount() {
        return listaPokemon.size();
    }

    public static class PokemonViewHolder extends RecyclerView.ViewHolder {
        TextView ivId, ivNombre, ivPeso, ivAltura, ivNota;

        public PokemonViewHolder(@NonNull View itemView) {
            super(itemView);
            ivId = itemView.findViewById(R.id.pokemonId);
            ivNombre = itemView.findViewById(R.id.pokemonName);
            ivPeso = itemView.findViewById(R.id.pokemonWeight);
            ivAltura = itemView.findViewById(R.id.pokemonHeight);
            ivNota = itemView.findViewById(R.id.pokemonNote);
        }
    }
}
