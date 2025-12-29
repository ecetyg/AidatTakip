package com.adsoyad.aidattakip;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class AidatAdapter extends RecyclerView.Adapter<AidatAdapter.DaireViewHolder> {

    Context context;
    ArrayList<String> daireler;

    public AidatAdapter(Context context, ArrayList<String> daireler) {
        this.context = context;
        this.daireler = daireler;
    }

    @NonNull
    @Override
    public DaireViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.row_aidat, parent, false);
        return new DaireViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DaireViewHolder holder, int position) {
        String daireIsmi = daireler.get(position);


        holder.txtDaireNo.setText(daireIsmi);

        if (position == 0) {
            holder.txtKisi.setText("Ali Kaya");
            holder.txtBorc.setText("Borç: 500 TL");
            holder.txtBorc.setTextColor(android.graphics.Color.RED); // Borçlu kırmızı
        } else if (position == 1) {
            holder.txtKisi.setText("Ayşe Demir");
            holder.txtBorc.setText("Borç Yok");
            holder.txtBorc.setTextColor(android.graphics.Color.parseColor("#4CAF50"));
        } else {
            holder.txtKisi.setText("- Boş -");
            holder.txtBorc.setText("0 TL");
            holder.txtBorc.setTextColor(android.graphics.Color.GRAY);
        }


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, daireIsmi + " detayları açılıyor...", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return daireler.size();
    }

    public class DaireViewHolder extends RecyclerView.ViewHolder {
        TextView txtDaireNo, txtKisi, txtBorc;

        public DaireViewHolder(@NonNull View itemView) {
            super(itemView);
            txtDaireNo = itemView.findViewById(R.id.txtDaireNo);
            txtKisi = itemView.findViewById(R.id.txtKisi);
            txtBorc = itemView.findViewById(R.id.txtBorc);
        }
    }
}