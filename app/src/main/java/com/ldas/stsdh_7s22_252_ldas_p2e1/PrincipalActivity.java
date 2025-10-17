package com.ldas.stsdh_7s22_252_ldas_p2e1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PrincipalActivity extends AppCompatActivity {

    private Button botonEvaluar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_principal);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets barrasSistema = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(barrasSistema.left, barrasSistema.top, barrasSistema.right, barrasSistema.bottom);
            return insets;
        });

        botonEvaluar = findViewById(R.id.btnEvaluar);
    }

    public void evaluarCuestionario(View v) {
        int puntuacion = 0;

        RadioGroup pregunta1 = findViewById(R.id.rg_p1);
        if (pregunta1.getCheckedRadioButtonId() == R.id.rb_p1_op2) {
            puntuacion++;
        }

        RadioGroup pregunta2 = findViewById(R.id.rg_p2);
        if (pregunta2.getCheckedRadioButtonId() == R.id.rb_p2_op1) {
            puntuacion++;
        }

        RadioGroup pregunta3 = findViewById(R.id.rg_p3);
        if (pregunta3.getCheckedRadioButtonId() == R.id.rb_p3_op3) {
            puntuacion++;
        }

        RadioGroup pregunta4 = findViewById(R.id.rg_p4);
        if (pregunta4.getCheckedRadioButtonId() == R.id.rb_p4_op1) {
            puntuacion++;
        }

        RadioGroup pregunta5 = findViewById(R.id.rg_p5);
        if (pregunta5.getCheckedRadioButtonId() == R.id.rb_p5_op2) {
            puntuacion++;
        }

        RadioGroup pregunta6 = findViewById(R.id.rg_p6);
        if (pregunta6.getCheckedRadioButtonId() == R.id.rb_p6_op2) {
            puntuacion++;
        }

        RadioGroup pregunta7 = findViewById(R.id.rg_p7);
        if (pregunta7.getCheckedRadioButtonId() == R.id.rb_p7_op2) {
            puntuacion++;
        }

        RadioGroup pregunta8 = findViewById(R.id.rg_p8);
        if (pregunta8.getCheckedRadioButtonId() == R.id.rb_p8_op3) {
            puntuacion++;
        }

        RadioGroup pregunta9 = findViewById(R.id.rg_p9);
        if (pregunta9.getCheckedRadioButtonId() == R.id.rb_p9_op2) {
            puntuacion++;
        }

        RadioGroup pregunta10 = findViewById(R.id.rg_p10);
        if (pregunta10.getCheckedRadioButtonId() == R.id.rb_p10_op2) {
            puntuacion++;
        }

        RadioGroup pregunta11 = findViewById(R.id.rg_p11);
        if (pregunta11.getCheckedRadioButtonId() == R.id.rb_p11_op3) {
            puntuacion++;
        }

        RadioGroup pregunta12 = findViewById(R.id.rg_p12);
        if (pregunta12.getCheckedRadioButtonId() == R.id.rb_p12_op3) {
            puntuacion++;
        }

        RadioGroup pregunta13 = findViewById(R.id.rg_p13);
        if (pregunta13.getCheckedRadioButtonId() == R.id.rb_p13_op2) {
            puntuacion++;
        }

        RadioGroup pregunta14 = findViewById(R.id.rg_p14);
        if (pregunta14.getCheckedRadioButtonId() == R.id.rb_p14_op2) {
            puntuacion++;
        }

        RadioGroup pregunta15 = findViewById(R.id.rg_p15);
        if (pregunta15.getCheckedRadioButtonId() == R.id.rb_p15_op2) {
            puntuacion++;
        }

        String mensajeResultado = getString(R.string.result_message_success, puntuacion);
        Toast.makeText(this, mensajeResultado, Toast.LENGTH_LONG).show();

        botonEvaluar.setEnabled(false);
        botonEvaluar.setText("EVALUADO");
    }
}