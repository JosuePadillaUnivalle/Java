package com.example.tuapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        Button btnIngresar = findViewById(R.id.btnIngresar);
        Button btnRegistrarse = findViewById(R.id.btnRegistrarse);

        btnIngresar.setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class))
        );

        btnRegistrarse.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class))
        );
    }
}
