package com.example.listadecompras;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private CheckBox checkArroz, checkLeite, checkCarne, checkFeijao, checkCoca;
    private Button btnCalcPrice;
    private TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        checkArroz = findViewById(R.id.checkArroz);
        checkLeite = findViewById(R.id.checkLeite);
        checkCarne = findViewById(R.id.checkCarne);
        checkFeijao = findViewById(R.id.checkFeijao);
        checkCoca = findViewById(R.id.checkCoca);
        btnCalcPrice = findViewById(R.id.buttonPrice);
        resultado = findViewById(R.id.textTotal);

        btnCalcPrice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularTotal();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void calcularTotal() {
        double total = 0.0;

        if (checkArroz.isChecked()) {
            total += 20.00;
        }
        if (checkLeite.isChecked()) {
            total += 5.00;
        }
        if (checkFeijao.isChecked()) {
            total += 6.30;
        }
        if (checkCarne.isChecked()) {
            total += 50.00;
        }
        if (checkCoca.isChecked()) {
            total += 11.00;
        }

        resultado.setText(String.format("Total: R$ %.2f", total));
        resultado.setVisibility(View.VISIBLE);
    }
}