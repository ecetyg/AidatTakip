package com.adsoyad.aidattakip;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class databaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "ApartmanDB";
    private static final int DATABASE_VERSION = 1;

    public databaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabloyu oluşturuyoruz
        db.execSQL("CREATE TABLE daireler (id INTEGER PRIMARY KEY, ad_soyad TEXT, borc INTEGER, detay TEXT)");

        // İlk verileri (Daire 1-8) veritabanına ekliyoruz
        db.execSQL("INSERT INTO daireler VALUES (1, 'Ahmet Yılmaz', 0, 'Borç bulunmamaktadır.')");
        db.execSQL("INSERT INTO daireler VALUES (2, 'Ayşe Demir', 0, 'Borç bulunmamaktadır.')");
        db.execSQL("INSERT INTO daireler VALUES (3, 'Mehmet Kaya', 500, '🔸 Mart Ayı Aidatı (500 TL)')");
        db.execSQL("INSERT INTO daireler VALUES (4, 'Fatma Çelik', 0, 'Borç bulunmamaktadır.')");
        db.execSQL("INSERT INTO daireler VALUES (5, 'Ali Vural', 1000, '🔸 Ocak (500) + Şubat (500)')");
        db.execSQL("INSERT INTO daireler VALUES (6, 'Zeynep Şen', 0, 'Borç bulunmamaktadır.')");
        db.execSQL("INSERT INTO daireler VALUES (7, 'Mustafa Can', 0, 'Borç bulunmamaktadır.')");
        db.execSQL("INSERT INTO daireler VALUES (8, 'Elif Aksoy', 1500, '🔸 Mart Ayı Aidatı (500 TL)\n🔸 Nisan Ayı Aidatı (500 TL)\n🔸 Mayıs Ayı Aidatı (500 TL)')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS daireler");
        onCreate(db);
    }

    // Veritabanından tüm daireleri çeken fonksiyon
    public List<DaireModel> tumDaireleriGetir() {
        List<DaireModel> liste = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM daireler", null);

        if (cursor.moveToFirst()) {
            do {
                DaireModel daire = new DaireModel(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getInt(2));
                daire.setBorcDetayi(cursor.getString(3));
                liste.add(daire);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return liste;
    }
}