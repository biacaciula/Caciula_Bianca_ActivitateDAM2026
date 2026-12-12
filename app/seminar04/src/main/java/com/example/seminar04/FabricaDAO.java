package com.example.seminar04;

import static android.icu.text.MessagePattern.ArgType.SELECT;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.seminar02.Fabrica;

import java.util.List;

@Dao
public interface FabricaDAO {

    @Insert
    long insertFabrica(Fabrica fabrica);

    @Query("SELECT * FROM Fabrica")
    List<Fabrica> getAllFabrici();

    @Update
    void update(Fabrica fabrica);

    @Delete
    void delete(Fabrica fabrica);
}
