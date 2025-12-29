package com.adsoyad.aidattakip;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class DuyuruActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Hazırladığımız tasarımı yüklüyoruz
        setContentView(R.layout.activity_duyuru);

        // Butonu bulup tıklama olayını ekliyoruz
        Button btnTamam = findViewById(R.id.btnDuyuruTamam);
        if (btnTamam != null) {
            btnTamam.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Sayfayı kapat ve ana ekrana dön
                    finish();
                }
            });
        }
    }
}