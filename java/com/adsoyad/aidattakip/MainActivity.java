package com.adsoyad.aidattakip;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DaireAdapter adapter;
    List<DaireModel> daireListesi;
    FloatingActionButton btnKasaRaporu;
    Button btnSirala, btnDuyurular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // XML Bağlantıları
        recyclerView = findViewById(R.id.recyclerDaireler);
        btnKasaRaporu = findViewById(R.id.btnKasaRaporu);
        btnSirala = findViewById(R.id.btnSirala);
        btnDuyurular = findViewById(R.id.btnDuyuruGit);

        // Liste Hazırlığı
        daireListesi = new ArrayList<>();
        verileriYukle();

        // Adapter Bağlantısı
        adapter = new DaireAdapter(this, daireListesi);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        // DUYURULAR: Tam ekran sayfayı açar
        if (btnDuyurular != null) {
            btnDuyurular.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, DuyuruActivity.class);
                startActivity(intent);
            });
        }

        // SIRALAMA MENÜSÜ (Emojili)
        btnSirala.setOnClickListener(v -> {
            PopupMenu p = new PopupMenu(MainActivity.this, btnSirala);
            p.getMenu().add("🔢 Daire Numarasına Göre");
            p.getMenu().add("🔤 İsme Göre (A-Z)");
            p.getMenu().add("💰 Borca Göre (En Yüksek)");

            p.setOnMenuItemClickListener(item -> {
                String secim = item.getTitle().toString();
                if (secim.contains("İsme")) {
                    Collections.sort(daireListesi, (d1, d2) -> d1.getAdSoyad().compareToIgnoreCase(d2.getAdSoyad()));
                } else if (secim.contains("Borca")) {
                    Collections.sort(daireListesi, (d1, d2) -> Integer.compare(d2.getBorcMiktari(), d1.getBorcMiktari()));
                } else {
                    Collections.sort(daireListesi, (d1, d2) -> Integer.compare(d1.getDaireNo(), d2.getDaireNo()));
                }
                adapter.notifyDataSetChanged();
                return true;
            });
            p.show();
        });

        // KASA RAPORU
        btnKasaRaporu.setOnClickListener(v -> {
            int toplam = 0, borclu = 0;
            for (DaireModel d : daireListesi) {
                toplam += d.getBorcMiktari();
                if (d.getBorcMiktari() > 0) borclu++;
            }
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("📊 Kasa Raporu")
                    .setMessage("🏢 APARTMAN DURUMU\n\n💰 Toplam Alacak: " + toplam + " TL\n🏘️ Borçlu Daire: " + borclu)
                    .setPositiveButton("TAMAM", null).show();
        });
    }

    private void verileriYukle() {
        daireListesi.add(new DaireModel(1, "Ahmet Yılmaz", 0));
        daireListesi.add(new DaireModel(2, "Ayşe Demir", 0));

        // Daire 3 Borçlu yapıldı
        DaireModel d3 = new DaireModel(3, "Mehmet Can", 500);
        d3.setBorcDetayi("🔸 Ocak Aidatı (500 TL)");
        daireListesi.add(d3);

        daireListesi.add(new DaireModel(4, "Fatma Kaya", 0));

        DaireModel d5 = new DaireModel(5, "Ali Vural", 1000);
        d5.setBorcDetayi("🔸 Ocak (500 TL)\n🔸 Şubat (500 TL)");
        daireListesi.add(d5);

        daireListesi.add(new DaireModel(6, "Zeynep Aras", 0));
        daireListesi.add(new DaireModel(7, "Hüseyin Yıldız", 0));

        DaireModel d8 = new DaireModel(8, "Elif Aksoy", 1500);
        d8.setBorcDetayi("🔸 Mart (500 TL)\n🔸 Nisan (500 TL)\n🔸 Mayıs (500 TL)");
        daireListesi.add(d8);


    }
}