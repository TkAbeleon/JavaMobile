package com.example.demoapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView textViewMessage;
    private EditText editTextMail;
    private EditText editTextMdp;
    private Button buttonAction;
    private int tentative = 0;
    private static final int MAX_TENTATIVES = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewMessage = findViewById(R.id.textViewMessage);
        editTextMail = findViewById(R.id.editTextmail);
        editTextMdp = findViewById(R.id.editTextmdp);
        buttonAction = findViewById(R.id.buttonAction);

        buttonAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tentative >= MAX_TENTATIVES) {
                    Toast.makeText(MainActivity.this, "Trop de tentatives échouées.", Toast.LENGTH_LONG).show();
                    return;
                }

                String mail = editTextMail.getText().toString().trim();
                String mdp = editTextMdp.getText().toString().trim();

                if (mail.isEmpty()) {
                    textViewMessage.setText("Mail requis");
                } else if (mdp.isEmpty()) {
                    textViewMessage.setText("Mot de passe requis");
                } else if (!mail.contains("@") || !mail.contains(".")) {
                    textViewMessage.setText("Email invalide");
                } else if (mail.indexOf("@") > mail.lastIndexOf(".")) {
                    textViewMessage.setText("Email invalide : point avant @");
                } else {
                    textViewMessage.setText("Connexion reussie");
                    tentative = 0;
                    return;
                }

                tentative++;
                Toast.makeText(MainActivity.this, "Tentative " + tentative + "/" + MAX_TENTATIVES, Toast.LENGTH_SHORT).show();
                
                if (tentative >= MAX_TENTATIVES) {
                    buttonAction.setEnabled(false);
                    textViewMessage.setText("Compte bloqué après " + MAX_TENTATIVES + " tentatives échouées.");
                }
            }
        });
    }
}
