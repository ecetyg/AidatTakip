package com.adsoyad.aidattakip;

import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class DaireAdapter extends RecyclerView.Adapter<DaireAdapter.MyViewHolder> {

    Context context;
    List<DaireModel> daireListesi;

    public DaireAdapter(Context context, List<DaireModel> daireListesi) {
        this.context = context;
        this.daireListesi = daireListesi;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_daire_karti, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        DaireModel daire = daireListesi.get(position);
        holder.txtDaireNo.setText("DAİRE " + daire.getDaireNo());


        if (daire.getBorcMiktari() > 0) {
            if (holder.animator == null) {
                holder.animator = ObjectAnimator.ofObject(holder.cardView, "cardBackgroundColor", new ArgbEvaluator(), Color.WHITE, Color.parseColor("#FFCDD2"));
                holder.animator.setDuration(1000);
                holder.animator.setRepeatCount(ValueAnimator.INFINITE);
                holder.animator.setRepeatMode(ValueAnimator.REVERSE);
            }
            if (!holder.animator.isRunning()) holder.animator.start();
        } else {
            if (holder.animator != null) {
                holder.animator.cancel();
                holder.animator = null;
            }
            holder.cardView.setCardBackgroundColor(Color.WHITE);
        }


        holder.itemView.setOnClickListener(v -> {
            String icerik = (daire.getBorcMiktari() > 0) ? daire.getBorcDetayi() : "🎉 Borç bulunmamaktadır.";
            String mesaj = "👤 Ad Soyad: " + daire.getAdSoyad() + "\n\n📄 HESAP HAREKETLERİ:\n----------\n" + icerik + "\n----------\n💰 GÜNCEL BORÇ: " + daire.getBorcMiktari() + " TL";
            new AlertDialog.Builder(context).setTitle("Daire " + daire.getDaireNo()).setMessage(mesaj).setPositiveButton("KAPAT", null).show();
        });


        holder.imgMenu.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(context, holder.imgMenu);
            popup.getMenu().add("✏️ Düzenle");
            popup.getMenu().add("➕ Borç Ekle");
            popup.getMenu().add("➖ Borç Sil");
            popup.getMenu().add("🔄 Borcu Sıfırla");

            popup.setOnMenuItemClickListener(item -> {
                String title = item.getTitle().toString();


                if (title.contains("Düzenle")) {
                    dialogAc(daire, position, "isim");
                } else if (title.contains("Ekle")) {
                    dialogAc(daire, position, "ekle");
                } else if (title.contains("Sil")) {
                    dialogAc(daire, position, "dus");
                } else if (title.contains("Sıfırla")) {
                    daire.setBorcMiktari(0);
                    daire.setBorcDetayi("");
                    notifyItemChanged(position);
                }
                return true;
            });
            popup.show();
        });
    }


    private void dialogAc(DaireModel daire, int pos, String tur) {
        AlertDialog.Builder b = new AlertDialog.Builder(context);
        final EditText input = new EditText(context);

        if (tur.equals("isim")) {
            b.setTitle("👤 Karakteri Düzenle");
            input.setText(daire.getAdSoyad());
        } else {
            b.setTitle(tur.equals("ekle") ? "➕ Borç Ekle " : "➖ Borçtan Düş");
            input.setInputType(InputType.TYPE_CLASS_NUMBER);
            input.setHint("Tutar giriniz...");
        }

        b.setView(input);
        b.setPositiveButton("TAMAM", (d, w) -> {
            String val = input.getText().toString();
            if (tur.equals("isim")) {
                daire.setAdSoyad(val);
            } else if(!val.isEmpty()){
                int tutar = Integer.parseInt(val);
                if (tur.equals("ekle")) {
                    daire.setBorcMiktari(daire.getBorcMiktari() + tutar);
                    daire.setBorcDetayi(daire.getBorcDetayi() + "\n🔸 Eklenen: " + tutar + " TL");
                } else {
                    daire.setBorcMiktari(Math.max(0, daire.getBorcMiktari() - tutar));
                    daire.setBorcDetayi(daire.getBorcDetayi() + "\n🔹 Ödeme: -" + tutar + " TL");
                }
            }
            notifyItemChanged(pos); // Görünümü güncelle ve animasyonu kontrol et
        });
        b.setNegativeButton("İPTAL", null);
        b.show();
    }

    @Override
    public int getItemCount() { return daireListesi.size(); }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView txtDaireNo; CardView cardView; ImageView imgMenu;
        ObjectAnimator animator;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            txtDaireNo = itemView.findViewById(R.id.txtDaireNo);
            cardView = itemView.findViewById(R.id.cardViewDaire);
            imgMenu = itemView.findViewById(R.id.imgMenu);
        }
    }
}