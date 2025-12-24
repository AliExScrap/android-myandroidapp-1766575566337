package com.example.myapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int secret;
    private int essais = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText input = findViewById(R.id.inputNumber);
        Button button = findViewById(R.id.buttonGuess);
        TextView result = findViewById(R.id.textResult);

        secret = new Random().nextInt(100) + 1;

        result.setText("🎮 Devine un nombre entre 1 et 100");

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = input.getText().toString();

                if (text.isEmpty()) {
                    result.setText("⛔ Entre un nombre !");
                    return;
                }

                int choix = Integer.parseInt(text);
                essais++;

                if (choix < secret) {
                    result.setText("📉 Trop petit !");
                } else if (choix > secret) {
                    result.setText("📈 Trop grand !");
                } else {
                    result.setText("✅ Bravo ! Trouvé en " + essais + " essais.");
                    button.setEnabled(false);
                }
            }
        });
    }
}