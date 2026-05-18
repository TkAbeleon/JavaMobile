package com.example.demoapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AccueilActivity extends AppCompatActivity {

    private TextView textViewWelcome;
    private Button buttonBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accueil);

        textViewWelcome = findViewById(R.id.textViewWelcome);
        buttonBack = findViewById(R.id.buttonBack);

        // Récupérer l'email depuis l'intent
        String email = getIntent().getStringExtra("email");
        if (email != null && !email.isEmpty()) {
            textViewWelcome.setText("Bienvenue " + email + " !");
        } else {
            textViewWelcome.setText("Bienvenue !");
        }

        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Retour à l'activité précédente
            }
        });
    }
}
