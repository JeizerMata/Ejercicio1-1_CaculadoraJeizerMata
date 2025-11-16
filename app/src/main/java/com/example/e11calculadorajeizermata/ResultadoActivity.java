package com.example.e11calculadorajeizermata;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class ResultadoActivity extends AppCompatActivity {

    TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultado);

        // Conectar el TextView del XML
        txtResultado = findViewById(R.id.txtResultado);

        // Recibir el valor enviado desde MainActivity
        double resultado = getIntent().getDoubleExtra("resultado", 0.0);

        // Mostrar el resultado
        txtResultado.setText("Resultado: " + resultado);
    }
}
