package com.example.colorvalue.data.db;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.colorvalue.data.model.ColorEntity;

@Database(entities = {ColorEntity.class}, version = 1, exportSchema = false)
public abstract class ColorDatabase extends RoomDatabase {

    private static volatile ColorDatabase INSTANCE;

    public abstract ColorDao colorDao();

    public static ColorDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (ColorDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            ColorDatabase.class,
                            "color_database"
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}
