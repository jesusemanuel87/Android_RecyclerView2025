package com.example.android_recyclerview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.android_recyclerview.model.Inmueble;

import java.util.List;

public class InmuebleAdapter extends RecyclerView.Adapter<InmuebleAdapter.InmuebleViewHolder> {
    private List<Inmueble> listado;
    private Context context;
    private LayoutInflater inflater;
    public InmuebleAdapter(List<Inmueble> listado, Context context, LayoutInflater inflater) {
        this.listado = listado;
        this.context = context;
        this.inflater = inflater;
    }

    @NonNull
    @Override
    public InmuebleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(R.layout.item, parent, false);
        return new InmuebleViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull InmuebleViewHolder holder, int position) {
        Inmueble inmueble = listado.get(position);
        holder.tvDireccion.setText("Dirección: " + inmueble.getDireccion());
        holder.tvSuperficie.setText("Superficie: " + String.valueOf(inmueble.getSuperficie()));
        holder.tvPrecio.setText("Precio: $" + String.valueOf(inmueble.getPrecio()));
        holder.foto.setImageResource(inmueble.getFoto());
    }

    @Override
    public int getItemCount() {
        return listado.size();
    }

    public class InmuebleViewHolder extends RecyclerView.ViewHolder {
        public TextView tvDireccion;
        public TextView tvSuperficie;
        public TextView tvPrecio;
        public ImageView foto;

        public InmuebleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDireccion = itemView.findViewById(R.id.tvDireccion);
            tvSuperficie = itemView.findViewById(R.id.tvSuperficie);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
            foto = itemView.findViewById(R.id.foto);

        }
    }

}
