package com.example.icarly;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {

    TextView tvNombre;
    Button btnVerVideos, btnVolver2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        tvNombre    = findViewById(R.id.tvNombre);
        btnVerVideos = findViewById(R.id.btnVerVideos);
        btnVolver2   = findViewById(R.id.btnVolver2);

        String nombre = getIntent().getStringExtra("NOMBRE");

        if (nombre != null && !nombre.isEmpty()) {
            tvNombre.setText("¡Hola, " + nombre + "!");
        }

        btnVerVideos.setOnClickListener(v -> {
            Intent intent = new Intent(this, Biblioteca.class);
            startActivity(intent);
        });

        btnVolver2.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}