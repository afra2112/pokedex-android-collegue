package com.example.pokedextarea;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;


public class VentanaFormulario extends AppCompatActivity {

    // Referencias a los componentes del formulario
    private EditText   etNombre;
    private EditText   etEdad;
    private EditText   etCiudad;
    private RadioGroup rgRegion;
    private CheckBox   cbPokedex;
    private CheckBox   cbTerminos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ventana_formulario);

        etNombre   = findViewById(R.id.etNombre);
        etEdad     = findViewById(R.id.etEdad);
        etCiudad   = findViewById(R.id.etCiudad);
        rgRegion   = findViewById(R.id.rgRegion);
        cbPokedex  = findViewById(R.id.cbPokedex);
        cbTerminos = findViewById(R.id.cbTerminos);

        Button btnRegistrarse = findViewById(R.id.btnRegistrarse);

        btnRegistrarse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrar();
            }
        });
    }

    private void registrar() {


        String nombre = etNombre.getText().toString().trim();
        String edad   = etEdad.getText().toString().trim();
        String ciudad = etCiudad.getText().toString().trim();

        if (nombre.isEmpty()) {
            Toast.makeText(this, "Ingresa tu nombre", Toast.LENGTH_SHORT).show();
            return;
        }
        if (edad.isEmpty()) {
            Toast.makeText(this, "Ingresa tu edad", Toast.LENGTH_SHORT).show();
            return;
        }
        if (ciudad.isEmpty()) {
            Toast.makeText(this, "Ingresa tu ciudad de origen", Toast.LENGTH_SHORT).show();
            return;
        }
        if (rgRegion.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Selecciona tu region Pokemon", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!cbTerminos.isChecked()) {
            Toast.makeText(this, "Debes aceptar los terminos", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton rbSeleccionado = findViewById(rgRegion.getCheckedRadioButtonId());
        String region = rbSeleccionado.getText().toString();

        boolean tienePokedex = cbPokedex.isChecked();

        Intent intent = new Intent(VentanaFormulario.this, VentanaConfirmacion.class);
        intent.putExtra("nombre",       nombre);
        intent.putExtra("edad",         edad);
        intent.putExtra("ciudad",       ciudad);
        intent.putExtra("region",       region);
        intent.putExtra("tienePokedex", tienePokedex);

        startActivity(intent);
    }
}
