package com.example.orbitallinkresuelto;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class MisionAdapter extends RecyclerView.Adapter<MisionAdapter.MisionViewHolder> {

    // Lista de datos que vamos a mostrar
    private List<Mision> listaMisiones;

    // Interfaz para gestionar los clics (Callback)
    private OnItemClickListener listener;

    // Interfaz que definimos nosotros para comunicar el clic al MainActivity
    public interface OnItemClickListener {
        void onItemClick(Mision mision);
    }

    // Constructor: Recibe los datos y el listener
    public MisionAdapter(List<Mision> listaMisiones, OnItemClickListener listener) {
        this.listaMisiones = listaMisiones;
        this.listener = listener;
    }

    @NonNull
    @Override
    public MisionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos el diseño XML de "item_mision.xml"
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mision, parent, false);
        return new MisionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MisionViewHolder holder, int position) {
        // Obtenemos la misión actual según la posición
        Mision misionActual = listaMisiones.get(position);

        // Pasamos los datos al ViewHolder para que pinte la pantalla
        holder.bind(misionActual, listener);
    }

    @Override
    public int getItemCount() {
        return listaMisiones.size();
    }

    // Clase interna ViewHolder: Mantiene las referencias a los elementos de la vista
    public static class MisionViewHolder extends RecyclerView.ViewHolder {

        private TextView tvNombre, tvAgencia, tvFecha;
        private ImageView ivIcon;

        public MisionViewHolder(@NonNull View itemView) {
            super(itemView);
            // Enlazamos con los IDs del archivo item_mision.xml
            tvNombre = itemView.findViewById(R.id.tvItemName);
            tvAgencia = itemView.findViewById(R.id.tvItemAgency);
            tvFecha = itemView.findViewById(R.id.tvItemDate);
            ivIcon = itemView.findViewById(R.id.ivItemIcon);
        }

        public void bind(final Mision mision, final OnItemClickListener listener) {
            tvNombre.setText(mision.getMision());
            tvAgencia.setText(mision.getAgencia());

            // Verificamos si la fecha viene nula o vacía por seguridad
            if (mision.getFecha() != null) {
                tvFecha.setText(mision.getFecha());
            } else {
                tvFecha.setText("Fecha pendiente");
            }

            // Usamos Glide para cargar la imagen
            // Se usa el contexto del itemView
            Glide.with(itemView.getContext())
                    .load(mision.getRocket_img()) //
                    .circleCrop() // Recorta la imagen en círculo
                    .placeholder(android.R.drawable.ic_menu_gallery) // Imagen mientras carga
                    .error(android.R.drawable.ic_dialog_alert) // Imagen si falla
                    .into(ivIcon);

            // Configurar el clic en todo el elemento
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    listener.onItemClick(mision);
                }
            });
        }
    }
}
