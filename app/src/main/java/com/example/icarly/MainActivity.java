package com.example.icarly;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etUsuario, etContrasena;
    Button btnLogin, btnIrRegistro;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsuario     = findViewById(R.id.etUsuario);
        etContrasena  = findViewById(R.id.etContrasena);
        btnLogin      = findViewById(R.id.btnLogin);
        btnIrRegistro = findViewById(R.id.btnIrRegistro);

        btnLogin.setOnClickListener(v -> {
            String usuarioIngresado = etUsuario.getText().toString().trim();
            String passIngresada    = etContrasena.getText().toString().trim();

            if (usuarioIngresado.isEmpty() || passIngresada.isEmpty()) {
                Toast.makeText(this, "Completá todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("datos_usuario", MODE_PRIVATE);
            String usuarioGuardado  = prefs.getString("USUARIO", "");
            String passGuardada     = prefs.getString("PASSWORD", "");
            String nombreGuardado   = prefs.getString("NOMBRE", "");

            if (usuarioIngresado.equals(usuarioGuardado) && passIngresada.equals(passGuardada)) {
                Intent intent = new Intent(this, Home.class);
                intent.putExtra("NOMBRE", nombreGuardado); // mandamos el nombre al Home
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
            }
        });

        btnIrRegistro.setOnClickListener(v -> {
            Intent intent = new Intent(this, Registro.class);
            startActivity(intent);
        });
    }
}