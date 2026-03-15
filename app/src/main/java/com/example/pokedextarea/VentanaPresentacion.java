package com.example.pokedextarea;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.bumptech.glide.Glide;


public class VentanaPresentacion extends AppCompatActivity {

    private static final String PIKACHU_URL =
        "https://raw.githubusercontent.com/PokeAPI/sprites/master/"
        + "sprites/pokemon/other/official-artwork/25.png";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ventana_presentacion);

        ImageView ivPortada    = findViewById(R.id.ivPortada);
        Button    btnComenzar  = findViewById(R.id.btnComenzar);

        Glide.with(this)
             .load(PIKACHU_URL)
             .placeholder(android.R.drawable.sym_def_app_icon)
             .error(android.R.drawable.sym_def_app_icon)
             .into(ivPortada);

        btnComenzar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(
                    VentanaPresentacion.this,
                    VentanaFormulario.class
                );
                startActivity(intent);
            }
        });
    }
}
