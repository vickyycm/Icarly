package com.example.icarly;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Registro extends AppCompatActivity {

    EditText etNombre, etUsuario, etContrasena;
    Button btnCrearCuenta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        etNombre       = findViewById(R.id.etNombre);
        etUsuario      = findViewById(R.id.etUsuario);
        etContrasena   = findViewById(R.id.etContrasena);
        btnCrearCuenta = findViewById(R.id.btnCrearCuenta);

        btnCrearCuenta.setOnClickListener(v -> {
            String nombre  = etNombre.getText().toString().trim();
            String usuario = etUsuario.getText().toString().trim();
            String pass    = etContrasena.getText().toString().trim();

            if (nombre.isEmpty() || usuario.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Completá todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences prefs = getSharedPreferences("datos_usuario", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("NOMBRE", nombre);
            editor.putString("USUARIO", usuario);
            editor.putString("PASSWORD", pass);
            editor.apply(); // guarda los cambios

            Toast.makeText(this, "¡Cuenta creada! Ahora iniciá sesión", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}