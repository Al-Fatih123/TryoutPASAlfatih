package com.example.tryoutpasalfatih;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class detailbangun extends AppCompatActivity {

    TextView tvnamalist;
    TextView tvrumuslist;
    TextView tvdekskripsilist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detailbangun);

        tvnamalist = (TextView) findViewById(R.id.tvnamalist);
        tvrumuslist = (TextView) findViewById(R.id.tvrumuslist);
        tvdekskripsilist = (TextView) findViewById(R.id.tvdekskripsilist);

        String nama = getIntent().getStringExtra("namalist");
        String rumus = getIntent().getStringExtra("rumuslist");
        String dekskripsi = getIntent().getStringExtra("dekskripsilist");

        tvnamalist.setText(nama);
        tvrumuslist.setText(rumus);
        tvdekskripsilist.setText(dekskripsi);
    }
}