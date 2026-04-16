package com.example.tallersharedpreferences;
import androidx.appcompat.widget.AppCompatButton;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    public static final String dataUserCache = "datauser";
    public static final int mode_private = Context.MODE_PRIVATE;

    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    EditText edtCaja1, edtCaja2;
    Spinner spCategoria;
    androidx.appcompat.widget.AppCompatButton btnIngresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtCaja1 = findViewById(R.id.edtCaja1);
        edtCaja2 = findViewById(R.id.edtCaja2);
        spCategoria = findViewById(R.id.spCategoria);
        btnIngresar = findViewById(R.id.btnIngresar);

        sharedPreferences = getSharedPreferences(dataUserCache, mode_private);
        editor = sharedPreferences.edit();

        btnIngresar.setOnClickListener(v -> guardar());
    }

    private void guardar() {

        String nombre = edtCaja1.getText().toString().trim();
        String edad = edtCaja2.getText().toString().trim();
        String categoria = spCategoria.getSelectedItem().toString();

        if (nombre.isEmpty() || edad.isEmpty()) {
            Toast.makeText(this, "Llene todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (categoria.equals("Categorias")) {
            Toast.makeText(this, "Seleccione una categoría", Toast.LENGTH_SHORT).show();
            return;
        }

        editor.putString("nombre", nombre);
        editor.putString("edad", edad);
        editor.putString("categoria", categoria);
        editor.apply();

        Intent i;

        if (categoria.equals("Deportes")) {
            i = new Intent(this, Deportes.class);
        } else if (categoria.equals("Música")) {
            i = new Intent(this, Musica.class);
        } else {
            i = new Intent(this, Cine.class);
        }

        startActivity(i);
        finish();
    }
}