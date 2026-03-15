package com.example.pokedextarea;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class VentanaConfirmacion extends AppCompatActivity {

    private TextView tvNombre, tvEdad, tvCiudad, tvRegion, tvPokedex, tvTerminos;
    private TextView  tvPokemonNombre, tvPokemonTipo;
    private ImageView ivPokemon;

    private static final String POKE_URL = "https://pokeapi.co/api/v2/pokemon/3";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ventana_confirmacion);

        tvNombre        = findViewById(R.id.tvNombre);
        tvEdad          = findViewById(R.id.tvEdad);
        tvCiudad        = findViewById(R.id.tvCiudad);
        tvRegion        = findViewById(R.id.tvRegion);
        tvPokedex       = findViewById(R.id.tvPokedex);
        tvTerminos      = findViewById(R.id.tvTerminos);
        tvPokemonNombre = findViewById(R.id.tvPokemonNombre);
        tvPokemonTipo   = findViewById(R.id.tvPokemonTipo);
        ivPokemon       = findViewById(R.id.ivPokemon);
        Button btnSalir = findViewById(R.id.btnSalir);

        String  nombre       = getIntent().getStringExtra("nombre");
        String  edad         = getIntent().getStringExtra("edad");
        String  ciudad       = getIntent().getStringExtra("ciudad");
        String  region       = getIntent().getStringExtra("region");
        boolean tienePokedex = getIntent().getBooleanExtra("tienePokedex", false);


        tvNombre.setText("Nombre:   " + safe(nombre));
        tvEdad.setText("Edad:      " + safe(edad) + " anos");
        tvCiudad.setText("Ciudad:   " + safe(ciudad));
        tvRegion.setText("Region:   " + safe(region));
        tvPokedex.setText("Tiene Pokedex:   " + (tienePokedex ? "Si" : "No"));
        tvTerminos.setText("Terminos:   Aceptados");

        fetchPokemon();

        btnSalir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finishAffinity();
            }
        });
    }

    private void fetchPokemon() {
        final Handler ui = new Handler(Looper.getMainLooper());

        new Thread(new Runnable() {
            @Override
            public void run() {
                HttpURLConnection conn = null;
                try {

                    URL url = new URL(POKE_URL);
                    conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setConnectTimeout(15000);
                    conn.setReadTimeout(15000);
                    conn.connect();

                    if (conn.getResponseCode() != HttpURLConnection.HTTP_OK) {
                        mostrarError(ui, "Error HTTP " + conn.getResponseCode());
                        return;
                    }

                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(conn.getInputStream(), "UTF-8"));
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        sb.append(line);
                    }
                    reader.close();

                    JSONObject root = new JSONObject(sb.toString());

                    final String pokeName = root.getString("name").toUpperCase();

                    JSONArray typesArr = root.getJSONArray("types");
                    StringBuilder tiposBuilder = new StringBuilder();
                    for (int i = 0; i < typesArr.length(); i++) {
                        JSONObject typeObj = typesArr.getJSONObject(i);
                        String tipo = typeObj
                                .getJSONObject("type")
                                .getString("name")
                                .toUpperCase();
                        if (i > 0) tiposBuilder.append("  /  ");
                        tiposBuilder.append(tipo);
                    }
                    final String pokeTypes = tiposBuilder.toString();

                    String imgUrl;
                    try {
                        imgUrl = root
                            .getJSONObject("sprites")
                            .getJSONObject("other")
                            .getJSONObject("official-artwork")
                            .getString("front_default");
                    } catch (Exception e) {

                        imgUrl = root.getJSONObject("sprites").getString("front_default");
                    }
                    final String finalImg = imgUrl;


                    ui.post(new Runnable() {
                        @Override
                        public void run() {
                            tvPokemonNombre.setText(pokeName);
                            tvPokemonTipo.setText("Tipo: " + pokeTypes);

                            Glide.with(VentanaConfirmacion.this)
                                 .load(finalImg)
                                 .placeholder(android.R.drawable.sym_def_app_icon)
                                 .error(android.R.drawable.sym_def_app_icon)
                                 .into(ivPokemon);
                        }
                    });

                } catch (final Exception e) {
                    mostrarError(ui, "Sin conexion a internet");
                } finally {
                    if (conn != null) conn.disconnect();
                }
            }
        }).start();
    }

    private void mostrarError(Handler ui, final String msg) {
        ui.post(new Runnable() {
            @Override
            public void run() {
                tvPokemonNombre.setText("Error al cargar");
                tvPokemonTipo.setText(msg);
            }
        });
    }

    private String safe(String valor) {
        return (valor != null && !valor.isEmpty()) ? valor : "---";
    }
}
