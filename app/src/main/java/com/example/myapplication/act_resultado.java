package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class act_resultado extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_act_resultado);

        TextView tvCedula = findViewById(R.id.tvResultCedula);
        TextView tvNombres = findViewById(R.id.tvResultNombres);
        TextView tvFecha = findViewById(R.id.tvResultFecha);
        TextView tvCiudad = findViewById(R.id.tvResultCiudad);
        TextView tvGenero = findViewById(R.id.tvResultGenero);
        TextView tvCorreo = findViewById(R.id.tvResultCorreo);
        TextView tvTelefono = findViewById(R.id.tvResultTelefono);
        Button btnBack = findViewById(R.id.btnBack);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            tvCedula.setText("Cédula: " + extras.getString("cedula"));
            tvNombres.setText("Nombres: " + extras.getString("nombres"));
            tvFecha.setText("Fecha: " + extras.getString("fecha"));
            tvCiudad.setText("Ciudad: " + extras.getString("ciudad"));
            tvGenero.setText("Género: " + extras.getString("genero"));
            tvCorreo.setText("Correo: " + extras.getString("correo"));
            tvTelefono.setText("Teléfono: " + extras.getString("telefono"));
        }

        btnBack.setOnClickListener(v -> finish());
    }
}
