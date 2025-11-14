package com.example.crudcitodb;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {
    EditText etcodigo, etdescripcion, etprecio;
    Button botoncitoa, botoncitob, botoncitoc, botoncitoco;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etcodigo = findViewById(R.id.ecodigo);
        etdescripcion = findViewById(R.id.edescripcion);
        etprecio = findViewById(R.id.eprecio);

        botoncitoa = findViewById(R.id.altas);
        botoncitob = findViewById(R.id.bajas);
        botoncitoc = findViewById(R.id.cambios);
        botoncitoco = findViewById(R.id.consultas);

        botoncitoa.setOnClickListener(this);
        botoncitob.setOnClickListener(this);
        botoncitoc.setOnClickListener(this);
        botoncitoco.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        String cadenita = ((Button)v).getText().toString();

        if(cadenita.equals("altas")) {
            etcodigo.setEnabled(true);
            etdescripcion.setEnabled(true);
            etprecio.setEnabled(true);

            botoncitob.setEnabled(false);
            botoncitoc.setEnabled(false);
            botoncitoco.setEnabled(false);

            botoncitoa.setText("agregar");
        }
        else if(cadenita.equals("agregar")) {

            Base admin = new Base(this, "administracion", null, 1);
            SQLiteDatabase basesita = admin.getWritableDatabase();

            int llavesita = Integer.parseInt(etcodigo.getText().toString());
            String titulito = etdescripcion.getText().toString();
            int costito = Integer.parseInt(etprecio.getText().toString());

            ContentValues registro = new ContentValues();
            registro.put("clave", llavesita);
            registro.put("descripcion", titulito);
            registro.put("precio", costito);

            basesita.insert("basesita", null, registro);
            basesita.close();

            etcodigo.setText("");
            etdescripcion.setText("");
            etprecio.setText("");

            etcodigo.setEnabled(false);
            etdescripcion.setEnabled(false);
            etprecio.setEnabled(false);

            botoncitob.setEnabled(true);
            botoncitoc.setEnabled(true);
            botoncitoco.setEnabled(true);

            botoncitoa.setText("altas");

            Toast.makeText(this, "agregado", Toast.LENGTH_SHORT).show();
        }

        // CONSULTAS
        else if(cadenita.equals("consultas")) {

            etcodigo.setEnabled(true);
            etdescripcion.setEnabled(false);
            etprecio.setEnabled(false);

            botoncitoa.setEnabled(false);
            botoncitob.setEnabled(false);
            botoncitoc.setEnabled(false);

            botoncitoco.setText("buscar");
        }
        else if(cadenita.equals("buscar")) {

            Base admin = new Base(this, "administracion", null, 1);
            SQLiteDatabase basesita = admin.getWritableDatabase();
            String claveBuscar = etcodigo.getText().toString();
            var fila = basesita.rawQuery(
                    "SELECT descripcion, precio FROM basesita WHERE clave=" + claveBuscar, null);
            if(fila.moveToFirst()) {
                etdescripcion.setText(fila.getString(0));
                etprecio.setText(fila.getString(1));
                Toast.makeText(this, "Encontrado", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No existe esa clave", Toast.LENGTH_SHORT).show();
                etdescripcion.setText("");
                etprecio.setText("");
            }
            fila.close();
            basesita.close();

            botoncitoco.setText("consultas");
            botoncitoa.setEnabled(true);
            botoncitob.setEnabled(true);
            botoncitoc.setEnabled(true);
            etcodigo.setEnabled(false);
        }
    }
}
