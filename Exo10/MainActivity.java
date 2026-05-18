package com.example.demoapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.InputType;
import android.view.MotionEvent;

import java.util.regex.Pattern;
import java.util.regex.Matcher;
import android.content.SharedPreferences;
import android.widget.CheckBox;

// MainActivity est l'ecran principal de l'application.
// C'est ici que l'on charge le fichier activity_main.xml.
public class MainActivity extends AppCompatActivity {

    private TextView textViewMessage;
    private EditText editTextMail;
    private EditText editTextMdp;
    private Button buttonAction;
    private Button buttonClear;
    private TextView textViewEmailDisplay;
    private CheckBox checkBoxRemember;
    private boolean showPassword = false;
    private int tentative = 0;
    private static final int MAX_TENTATIVES = 3;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Active l'affichage jusqu'aux bords de l'ecran.
        EdgeToEdge.enable(this);

        // Charge le design de l'ecran depuis res/layout/activity_main.xml.
        setContentView(R.layout.activity_main);

        textViewMessage = findViewById(R.id.textViewMessage);
        editTextMail = findViewById(R.id.editTextmail);
        editTextMdp = findViewById(R.id.editTextmdp);
        buttonAction = findViewById(R.id.buttonAction);
        buttonClear = findViewById(R.id.buttonClear);
        textViewEmailDisplay = findViewById(R.id.textViewEmailDisplay);
        checkBoxRemember = findViewById(R.id.checkBoxRemember);
        
        // Initialiser SharedPreferences
        sharedPreferences = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        
        // Charger l'email sauvegardé
        loadSavedEmail();
        
        // Gris par défaut
        updateButtonColor();

        // Affichage dynamique du mail
        editTextMail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                textViewEmailDisplay.setText("Email saisi : " + s.toString());
                updateButtonColor();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        editTextMdp.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateButtonColor();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        buttonClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editTextMail.setText("");
                editTextMdp.setText("");
                textViewEmailDisplay.setText("Email saisi : ");
                editTextMail.requestFocus();
                showPassword = false;
                editTextMdp.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }
        });

        editTextMdp.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                final int DRAWABLE_RIGHT = 2;
                if (event.getAction() == MotionEvent.ACTION_UP) {
                    if (event.getRawX() >= (editTextMdp.getRight() - editTextMdp.getCompoundDrawables()[DRAWABLE_RIGHT].getBounds().width())) {
                        showPassword = !showPassword;
                        if (showPassword) {
                            editTextMdp.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                        } else {
                            editTextMdp.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                        }
                        editTextMdp.setSelection(editTextMdp.getText().length());
                        return true;
                    }
                }
                return false;
            }
        });

        buttonAction.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tentative >= MAX_TENTATIVES) {
                    Toast.makeText(MainActivity.this, "Trop de tentatives échouées. Bouton désactivé.", Toast.LENGTH_LONG).show();
                    return;
                }

                String mailOriginal = editTextMail.getText().toString().trim();
                String mail = mailOriginal.toLowerCase();
                String mdp = editTextMdp.getText().toString().trim();

                StringBuilder errors = new StringBuilder();

                if (mail.isEmpty()) {
                    errors.append("Mail requis\n");
                }
                if (mdp.isEmpty()) {
                    errors.append("Mot de passe requis\n");
                }
                if (!mail.isEmpty()) {
                    // Vérifier si l'email contient des majuscules
                    if (!mailOriginal.equals(mail)) {
                        errors.append("Email doit être en minuscule\n");
                    }
                    // Validation email avec regex standard
                    String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
                    Pattern pattern = Pattern.compile(emailRegex);
                    Matcher matcher = pattern.matcher(mail);
                    if (!matcher.matches()) {
                        errors.append("Email invalide : format incorrect\n");
                    }
                }

                if (errors.length() == 0) {
                    textViewMessage.setText("Connexion reussie");
                    tentative = 0; // Réinitialiser après succès
                    
                    // Sauvegarder l'email si la case est cochée
                    if (checkBoxRemember.isChecked()) {
                        SharedPreferences.Editor editor = sharedPreferences.edit();
                        editor.putString("saved_email", mail);
                        editor.apply();
                    }
                    
                    // Naviguer vers AccueilActivity
                    Intent intent = new Intent(MainActivity.this, AccueilActivity.class);
                    intent.putExtra("email", mail);
                    startActivity(intent);
                } else {
                    tentative++;
                    textViewMessage.setText(errors.toString().trim() + "\nTentative " + tentative + "/" + MAX_TENTATIVES);
                    Toast.makeText(MainActivity.this, errors.toString().trim(), Toast.LENGTH_LONG).show();
                    
                    if (tentative >= MAX_TENTATIVES) {
                        buttonAction.setEnabled(false);
                        buttonAction.setAlpha(0.5f);
                        textViewMessage.setText("Compte bloqué après " + MAX_TENTATIVES + " tentatives échouées.");
                        Toast.makeText(MainActivity.this, "Compte bloqué. Trop de tentatives échouées.", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });

        // Ajuste automatiquement les marges pour eviter que le contenu passe
        // sous la barre de statut ou la barre de navigation du telephone.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void updateButtonColor() {
        String mail = editTextMail.getText().toString().trim();
        String mdp = editTextMdp.getText().toString().trim();
        
        if (!mail.isEmpty() && !mdp.isEmpty()) {
            buttonAction.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#388E3C"))); // vert
        } else {
            buttonAction.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#BDBDBD"))); // gris
        }
    }
    
    private void loadSavedEmail() {
        String savedEmail = sharedPreferences.getString("saved_email", "");
        if (!savedEmail.isEmpty()) {
            editTextMail.setText(savedEmail);
            checkBoxRemember.setChecked(true);
        }
    }
}
