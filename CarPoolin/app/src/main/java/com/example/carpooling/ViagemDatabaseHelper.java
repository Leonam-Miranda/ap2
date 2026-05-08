package com.example.carpooling;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class ViagemDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "CarPooling.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_VIAGENS = "Viagens";
    private static final String COL_ID = "id";
    private static final String COL_ORIGIN = "origin";
    private static final String COL_DESTINATION = "destination";
    private static final String COL_DATE = "date";
    private static final String COL_PASSENGERS = "passengers";

    public ViagemDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_VIAGENS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_ORIGIN + " TEXT NOT NULL, " +
                COL_DESTINATION + " TEXT NOT NULL, " +
                COL_DATE + " TEXT NOT NULL, " +
                COL_PASSENGERS + " TEXT NOT NULL)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_VIAGENS);
        onCreate(db);
    }

    public long insertViagem(String origin, String destination, String date, String passengers) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ORIGIN, origin);
        values.put(COL_DESTINATION, destination);
        values.put(COL_DATE, date);
        values.put(COL_PASSENGERS, passengers);
        long result = db.insert(TABLE_VIAGENS, null, values);
        db.close();
        return result;
    }

    public List<String[]> getAllViagens() {
        List<String[]> viagens = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_VIAGENS, null);
        if (cursor.moveToFirst()) {
            do {
                String[] viagem = new String[]{
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_ORIGIN)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DESTINATION)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_PASSENGERS))
                };
                viagens.add(viagem);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return viagens;
    }

    public int updateViagem(int id, String origin, String destination, String date, String passengers) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ORIGIN, origin);
        values.put(COL_DESTINATION, destination);
        values.put(COL_DATE, date);
        values.put(COL_PASSENGERS, passengers);
        int rows = db.update(TABLE_VIAGENS, values, COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public int deleteViagem(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete(TABLE_VIAGENS, COL_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }
}
