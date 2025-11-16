package com.example.e11calculadorajeizermata;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText txtNum1, txtNum2;
    Button btnSuma, btnResta, btnDivision, btnMulti;
    Button btnLimpiar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Conectar XML con Java
        txtNum1 = findViewById(R.id.txtNum1);
        txtNum2 = findViewById(R.id.txtNum2);

        btnSuma = findViewById(R.id.btnSuma);
        btnResta = findViewById(R.id.btnResta);
        btnDivision = findViewById(R.id.btnDivision);
        btnMulti = findViewById(R.id.btnMulti);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        // Escuchadores de los botones
        btnSuma.setOnClickListener(v -> operar("suma"));
        btnResta.setOnClickListener(v -> operar("resta"));
        btnDivision.setOnClickListener(v -> operar("division"));
        btnMulti.setOnClickListener(v -> operar("multi"));

        btnLimpiar.setOnClickListener(v -> {
            txtNum1.setText("");
            txtNum2.setText("");
            txtNum1.requestFocus(); // poner cursor en el primer EditText
        });

    }

    private void operar(String tipo) {

        // Validar que no estén vacíos
        if (txtNum1.getText().toString().isEmpty() || txtNum2.getText().toString().isEmpty()) {
            Toast.makeText(this, "Ingrese ambos números", Toast.LENGTH_SHORT).show();
            return;
        }

        // Convertir texto a números
        double n1 = Double.parseDouble(txtNum1.getText().toString());
        double n2 = Double.parseDouble(txtNum2.getText().toString());

        // Crear objeto de operaciones
        Operaciones op = new Operaciones(n1, n2);
        double resultado = 0;

        // Saber qué operación usar
        switch (tipo) {
            case "suma":
                resultado = op.sumar();
                break;
            case "resta":
                resultado = op.restar();
                break;
            case "division":
                resultado = op.dividir();
                break;
            case "multi":
                resultado = op.multiplicar();
                break;
        }

        // Enviar resultado a la otra Activity
        Intent intent = new Intent(MainActivity.this, ResultadoActivity.class);
        intent.putExtra("resultado", resultado);
        startActivity(intent);
    }
}
