package com.example.tryoutpasalfatih;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class listbangun extends AppCompatActivity {

    RecyclerView rvlistbangun;
    ArrayList<bangundatarmodel> listbangunmodel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_bangun);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        rvlistbangun = (RecyclerView) findViewById(R.id.rvlistbangun);
        listbangunmodel = new ArrayList<>();

        bangundatarmodel bangun1 = new bangundatarmodel("Persegi", "s*s", "Persegi adalah bangun datar yang memiliki 4 sisi yang sama panjang dan memiliki 4 sudut dengan 90 derajat.");
        listbangunmodel.add(bangun1);

        bangundatarmodel bangun2 = new bangundatarmodel("Persegipanjang", "p*l", "Persegi adalah bangun datar yang memiliki 4 sisi dan memiliki 4 sudut dengan 90 derajat. Bedanya denga persegi itu karena dia memiliki 2 sisi yang berbeda panjangnya.");
        listbangunmodel.add(bangun2);

        bangundatarmodel bangun3 = new bangundatarmodel("Segitiga", "0.5 * a * t", "Segitiga adalah bangun yang memiliki 3 sisi dan dan memilki 3 sudut.");
        listbangunmodel.add(bangun3);

        adapterlistbangun adapter = new adapterlistbangun(listbangunmodel);

        rvlistbangun.setLayoutManager(new LinearLayoutManager(this));
        rvlistbangun.setAdapter(adapter);

        rvlistbangun.addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener() {
            @Override
            public boolean onInterceptTouchEvent(@NonNull RecyclerView view, @NonNull MotionEvent event) {
                View child = view.findChildViewUnder(event.getX(), event.getY());
                if (child != null && event.getAction() == MotionEvent.ACTION_UP){
                    int position = view.getChildAdapterPosition(child);
                    String nama = listbangunmodel.get(position).getNama();
                    String rumus = listbangunmodel.get(position).getRumus();
                    String dekskripsilagu = listbangunmodel.get(position).getDekskripsi();
                    Intent intent = new Intent (listbangun.this, detailbangun.class);
                    intent.putExtra("namalist",nama);
                    intent.putExtra("rumuslist",rumus);
                    intent.putExtra("dekskripsilist",dekskripsilagu);
                    startActivity(intent);
                }
                return false;
            }


        });
    }
}