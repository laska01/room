package com.example.room;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {
    PrzepisyDateBase przepisyDateBase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        przepisyDateBase = PrzepisyDateBase.zwrocInstacjeBazyDanych(MainActivity.this);
//        przepisyDateBase.zwrocWypiekiDao().WstawWypiekDoBazy(new wypiek("ser, zmieniaki,cukier,jaja", "wiedenski",120, 180));
//        przepisyDateBase.zwrocWypiekiDao().WstawWypiekDoBazy(new wypiek("kapusta,  kielbasa, sos pomidorowy", "bigos",60, 85));
//        przepisyDateBase.zwrocWypiekiDao().WstawWypiekDoBazy(new wypiek("jablka,maslo, puder, cukier, jajka", "jablecznik",100, 180));
        Button button = findViewById(R.id.button2);
        EditText editText = findViewById(R.id.editTextText);
        EditText editText1 = findViewById(R.id.editTextText4);
        EditText editText2 = findViewById(R.id.editTextText5);
        ListView listview = findViewById(R.id.listview);
        List<wypiek> wszystkieWypiekiList = przepisyDateBase
                .zwrocWypiekiDao()
                .zwrocWszystkieWypiekiZBazy();
        ArrayAdapter<wypiek> arrayAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                wszystkieWypiekiList

        );
//        ListView.setAdapter(arrayAdapter);
        listview.setAdapter(arrayAdapter);
        listview.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        przepisyDateBase.zwrocWypiekiDao().usunZbazy(wszystkieWypiekiList.get(i));
                        wszystkieWypiekiList.remove(i);
                        arrayAdapter.notifyDataSetChanged();
                    }
                }
        );
            button.setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            String nazwa = editText.getText().toString();
                            wszystkieWypiekiList.add(nazwa);
                        }
                    }
            );
        }

    }


