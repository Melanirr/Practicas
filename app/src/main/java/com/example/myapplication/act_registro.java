package com.example.myapplication;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputFilter;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class act_registro extends AppCompatActivity {

    private EditText etCedula, etNombres, etFechaNacimiento, etCiudad, etCorreo, etTelefono;
    private RadioGroup rgGenero;
    private Button btnClear, btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_act_registro);

        etCedula = findViewById(R.id.etCedula);
        etNombres = findViewById(R.id.etNombres);
        etFechaNacimiento = findViewById(R.id.etFechaNacimiento);
        etCiudad = findViewById(R.id.etCiudad);
        etCorreo = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        rgGenero = findViewById(R.id.rgGenero);
        btnClear = findViewById(R.id.btnClear);
        btnSend = findViewById(R.id.btnSend);

        // Force all caps as per requirement
        etNombres.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(500)});
        etCiudad.setFilters(new InputFilter[]{new InputFilter.AllCaps(), new InputFilter.LengthFilter(200)});

        etFechaNacimiento.setOnClickListener(v -> showDatePickerDialog());

        btnClear.setOnClickListener(v -> clearForm());

        btnSend.setOnClickListener(v -> sendData());
    }

    private void showDatePickerDialog() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> etFechaNacimiento.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year1),
                year, month, day);
        datePickerDialog.show();
    }

    private void clearForm() {
        etCedula.setText("");
        etNombres.setText("");
        etFechaNacimiento.setText("");
        etCiudad.setText("");
        etCorreo.setText("");
        etTelefono.setText("");
        rgGenero.clearCheck();
    }

    private void sendData() {
        String cedula = etCedula.getText().toString().trim();
        String nombres = etNombres.getText().toString().trim();
        String fecha = etFechaNacimiento.getText().toString().trim();
        String ciudad = etCiudad.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();

        int selectedId = rgGenero.getCheckedRadioButtonId();
        if (cedula.isEmpty() || nombres.isEmpty() || fecha.isEmpty() || ciudad.isEmpty() || correo.isEmpty() || telefono.isEmpty() || selectedId == -1) {
            Toast.makeText(this, "Por favor complete todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Basic validations
        if (cedula.length() != 10) {
            etCedula.setError("La cédula debe tener 10 dígitos");
            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError("Correo no válido");
            return;
        }

        RadioButton rbSelected = findViewById(selectedId);
        String genero = rbSelected.getText().toString();

        Intent intent = new Intent(this, act_resultado.class);
        intent.putExtra("cedula", cedula);
        intent.putExtra("nombres", nombres);
        intent.putExtra("fecha", fecha);
        intent.putExtra("ciudad", ciudad);
        intent.putExtra("genero", genero);
        intent.putExtra("correo", correo);
        intent.putExtra("telefono", telefono);
        startActivity(intent);
    }
}
