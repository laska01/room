package com.example.room;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "wypieki_tabela")
public class wypiek {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String skladniki;

    private String nazwa;
    @ColumnInfo(name = "temperatura_pieczenia")
    private int temperaturaPieczenia;

    public wypiek(String skladniki, String nazwa, int czasPieczenia, int temperaturaPieczenia) {
        id = 0;
        this.skladniki = skladniki;
        this.nazwa = nazwa;
        this.czasPieczenia = czasPieczenia;
        this.temperaturaPieczenia = temperaturaPieczenia;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSkladniki() {
        return skladniki;
    }

    public void setSkladniki(String skladniki) {
        this.skladniki = skladniki;
    }

    public int getTemperaturaPieczenia() {
        return temperaturaPieczenia;
    }

    public void setTemperaturaPieczenia(int temperaturaPieczenia) {
        this.temperaturaPieczenia = temperaturaPieczenia;
    }

    public String getNazwa() {
        return nazwa;
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;
    }

    public int getCzasPieczenia() {
        return czasPieczenia;
    }

    public void setCzasPieczenia(int czasPieczenia) {
        this.czasPieczenia = czasPieczenia;
    }

    @ColumnInfo(name = "czas_pieczenia")
    private int czasPieczenia;
}
