package com.example.room;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {wypiek.class},version = 1)
public abstract class PrzepisyDateBase extends RoomDatabase {
    public abstract WypiekiDao zwrocWypiekiDao();

    private static PrzepisyDateBase instacja;

    public static PrzepisyDateBase zwrocInstacjeBazyDanych(Context context) {
        if (instacja == null) {
            instacja = Room.databaseBuilder(
                    context,
                    PrzepisyDateBase.class,
                    "przepisy_db"

            )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build();

        }
        return instacja;
    }
}
