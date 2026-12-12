package com.example.seminar04;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.example.seminar02.Fabrica;

@Database(entities = {Fabrica.class}, version=1)
public abstract class FabricaDatabase extends RoomDatabase {
    public abstract FabricaDAO fabricaDAO();
}
