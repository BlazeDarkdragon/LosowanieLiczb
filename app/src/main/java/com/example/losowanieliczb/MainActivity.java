package com.example.losowanieliczb;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.AbstractCollection;
import java.util.Random;

public class MainActivity extends AppCompatActivity {


    int szukana=50;
    int proby=0;
    int probyIlosc;
    private View Losuj;
    private String EditText;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        EditText text = findViewById(R.id.Edit);
        View Button1 = findViewById(R.id.Losowanie);
        View Button2 = findViewById(R.id.Resetowanie);
        TextView szanse = findViewById(R.id.Proby);
        View TextView = findViewById(R.id.Podpowiedz);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void Losowanie(View view){


        EditText tekst = findViewById(R.id.Edit);
        int liczba = Integer.parseInt(tekst.getText().toString());



        if (liczba == szukana)
        {
            Toast.makeText(this, "Zgadłeś odpowiednią liczbę!", Toast.LENGTH_LONG).show();
        }
        if (liczba>szukana) {
            Toast.makeText(this, "Liczba podana przez ciebie jest za duża od tej ktorej szukasz", Toast.LENGTH_LONG).show();
            proby++;
        }
        if (liczba<szukana) {
            Toast.makeText(this, "Liczba podana przez ciebie jest za mała od tej ktorej szukasz", Toast.LENGTH_LONG).show();
            proby++;
        }
        //TextView1.setText(""+proby);

        if (proby==10)
        {

            Toast.makeText(this, "Nie udało ci się! Poprawna odpowiedź to: ", Toast.LENGTH_LONG).show();
        }
    }

    public void Resetowanie(View view) {

        //probyIlosc = Integer.parseInt(probyIlosc.getText().toString());

        //szanse.setText(proby);

        //Próba połączenia z TextView o id "próby" by zmieniał tekst na taką wartość jaką wynosi liczba prób

        Random random = new Random();
        szukana = random.nextInt(100) + 1;
        proby=0;
        Toast.makeText(this, "Nowa gra rozpoczęta", Toast.LENGTH_LONG).show();






    }

}