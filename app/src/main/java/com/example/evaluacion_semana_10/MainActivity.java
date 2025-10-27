package com.example.evaluacion_semana_10;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // se carga el layout principal

        // se obtiene el boton desde el layout "activity_main.xml"
        Button btnStart = findViewById(R.id.btnIniciar);

        // al hacer click en el boton se abre la actividad del mapa (activity_maps)
        btnStart.setOnClickListener(v -> {
            startActivity(new Intent(this, MapActivity.class));
        });
    }
}
