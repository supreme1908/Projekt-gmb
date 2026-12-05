
package com.example.losowaniekostek;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    EditText editTextLiczbaKostek;
    Button buttonLosuj, buttonRosnaco, buttonMalejaco;
    GridLayout gridKostki;
    TextView textViewWyniki;

    ArrayList<Integer> wyniki = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextLiczbaKostek = findViewById(R.id.editTextLiczbaKostek);
        buttonLosuj = findViewById(R.id.buttonLosuj);
        buttonRosnaco = findViewById(R.id.buttonRosnaco);
        buttonMalejaco = findViewById(R.id.buttonMalejaco);
        gridKostki = findViewById(R.id.gridKostki);
        textViewWyniki = findViewById(R.id.textViewWyniki);

        buttonLosuj.setOnClickListener(v -> losujKostki());

        buttonRosnaco.setOnClickListener(v -> {
            if (wyniki.isEmpty()) {
                Toast.makeText(this, "Najpierw wylosuj kostki!", Toast.LENGTH_SHORT).show();
            } else {
                Collections.sort(wyniki);
                wyswietlWyniki();
            }
        });

        buttonMalejaco.setOnClickListener(v -> {
            if (wyniki.isEmpty()) {
                Toast.makeText(this, "Najpierw wylosuj kostki!", Toast.LENGTH_SHORT).show();
            } else {
                Collections.sort(wyniki, Collections.reverseOrder());
                wyswietlWyniki();
            }
        });
    }

    private void losujKostki() {

        String liczba = editTextLiczbaKostek.getText().toString();

        if (liczba.isEmpty()) {
            Toast.makeText(this, "Podaj liczbę kostek!", Toast.LENGTH_SHORT).show();
            return;
        }

        int ileKostek = Integer.parseInt(liczba);

        if (ileKostek < 1 || ileKostek > 100) {
            Toast.makeText(this, "Podaj liczbę od 1 do 100!", Toast.LENGTH_SHORT).show();
            return;
        }

        wyniki.clear();
        gridKostki.removeAllViews();

        Random random = new Random();

        for (int i = 0; i < ileKostek; i++) {

            int wynik = random.nextInt(6) + 1;
            wyniki.add(wynik);

            TextView kostka = new TextView(this);
            kostka.setText(String.valueOf(wynik));
            kostka.setTextSize(30);
            kostka.setTextColor(0xFF000000);
            kostka.setGravity(Gravity.CENTER);
            kostka.setBackgroundColor(0xFFE0E0E0);
            kostka.setWidth(100);
            kostka.setHeight(100);

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.setMargins(10, 10, 10, 10);

            kostka.setLayoutParams(params);

            gridKostki.addView(kostka);
        }

        wyswietlWyniki();
    }

    private void wyswietlWyniki() {

        String tekst = "";

        for (int i = 0; i < wyniki.size(); i++) {
            tekst += wyniki.get(i) + " ";
        }

        textViewWyniki.setText(tekst);
    }
}
