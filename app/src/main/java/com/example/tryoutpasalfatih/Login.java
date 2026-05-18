package com.example.tryoutpasalfatih;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {

    EditText edusername;
    EditText edpassword;
    Button btnlogin;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        edusername = findViewById(R.id.edusername);
        edpassword = findViewById(R.id.edpassword);
        btnlogin = findViewById(R.id.btnlogin);
        sharedPreferences =getSharedPreferences("LOGIN_PREF", MODE_PRIVATE);

        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edusername == null || edpassword == null) return;

                String username = edusername.getText().toString().trim();
                String password = edpassword.getText().toString().trim();

                if (username.equals("fatih") && password.equals("fatih")) {
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("username", username);
                    editor.apply();
                    Toast.makeText(Login.this, "Sukses login", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(Login.this, listbangun.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(Login.this, "Login gagal", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}