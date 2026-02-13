package com.example.room;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface WypiekiDao {
    @Insert
    public void WstawWypiekDoBazy(wypiek wypieczek);
    @Insert
    public void WstawKilkaWypiekow(wypiek ...wypieczek);

    @Delete
    public void usunZbazy(wypiek wypiecczek);

    @Update
    public void zaktualizuj(wypiek wypiek);

    @Query("Select * from wypieki_tabela")
    List<wypiek> zwrocWszystkieWypiekiZBazy();

    @Query("Select nazwa from wypieki_tabela where czas_pieczenia< :czas")
    List<String> zwrocNazwywypiekow(int czas);

    }
