package com.example.evaluacion_semana_10;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.google.android.gms.location.*;
import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;

public class MapActivity extends AppCompatActivity implements OnMapReadyCallback {
    private GoogleMap mapa;
    private FusedLocationProviderClient clienteUbicacion;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_map);

        clienteUbicacion = LocationServices.getFusedLocationProviderClient(this);
        ((SupportMapFragment) getSupportFragmentManager().findFragmentById(R.id.mapFragment)).getMapAsync(this);
        /*
        El siguiente codigo se encarga de verificar si el permiso de ubicacion precisa ha sido
        efectivamente concedido por el usuario. Sino, se solicita en tiempo de ejecucion
        esto corresponde con una de las buenas practicas que se indican en "best_practices":
        4. Verificación de permisos en tiempo de ejecución.
        */
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        }
    }
    @Override
    public void onMapReady(GoogleMap g) {
        mapa = g;
        // se vuelve a verificar el permiso antes de activar la ubicacion
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) return;
        // se activa la ubicacion en el mapa
        mapa.setMyLocationEnabled(true);

        // se obtiene la ultima ubicacion conocida del usuario
        clienteUbicacion.getLastLocation().addOnSuccessListener(l -> {
            if (l != null) {
                LatLng p = new LatLng(l.getLatitude(), l.getLongitude());
                // se mueve la camara a la ubicacion actual
                mapa.moveCamera(CameraUpdateFactory.newLatLngZoom(p, 15));
                // se agrega un marcador en la ubicacion actual
                mapa.addMarker(new MarkerOptions().position(p).title("Tu ubicación"));
            }
        });
        // se permite agregar marcadores personalizados con click largo
        mapa.setOnMapLongClickListener(p ->
                mapa.addMarker(new MarkerOptions().position(p).title("Marcador personalizado")));
    }
}