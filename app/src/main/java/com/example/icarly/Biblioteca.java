package com.example.icarly; // ← cambiá por tu paquete real

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.appcompat.app.AppCompatActivity;

public class Biblioteca extends AppCompatActivity {

    ConstraintLayout constraintLayout2, constraintLayout7, constraintLayout6,
            constraintLayout3, constraintLayout4;
    Button btnVolver;

    String url1 = "https://youtu.be/u6EDxG1dvTA?si=YBgv8NW_wfXC1Jv2";
    String url2 = "https://youtu.be/CBDQw_0myUg?si=DNKRp58g5uZ1ALnX";
    String url3 = "https://youtu.be/x3Z6X_jqcPE?si=zqlAtP2qLcrYii45";
    String url4 = "https://youtu.be/hgm02_Xuoks?si=IgVVFOXgnUYzjW0R";
    String url5 = "https://youtu.be/gReRd61wjxQ?si=6wR-ZNEe8UPsG4j4";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_biblioteca);


        constraintLayout2 = findViewById(R.id.constraintLayout2);
        constraintLayout7 = findViewById(R.id.constraintLayout7);
        constraintLayout6 = findViewById(R.id.constraintLayout6);
        constraintLayout3 = findViewById(R.id.constraintLayout3);
        constraintLayout4 = findViewById(R.id.constraintLayout4);
        btnVolver         = findViewById(R.id.btnVolver);


        constraintLayout2.setOnClickListener(v -> abrirYouTube(url1));
        constraintLayout7.setOnClickListener(v -> abrirYouTube(url2));
        constraintLayout6.setOnClickListener(v -> abrirYouTube(url3));
        constraintLayout3.setOnClickListener(v -> abrirYouTube(url4));
        constraintLayout4.setOnClickListener(v -> abrirYouTube(url5));

        btnVolver.setOnClickListener(v -> {
            finish();
        });
    }

    private void abrirYouTube(String url) {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        startActivity(intent);
    }
}