package com.example.demoapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.text.InputType;
import android.view.MotionEvent;

public class MainActivity extends AppCompatActivity {

    private TextView textViewMessage;
    private TextView textViewEmailDisplay;
    private EditText editTextMail;
    private EditText editTextMdp;
    private Button buttonAction;
    private Button buttonClear;
    private boolean showPassword = false;
    private int tentative = 0;
    private static final int MAX_TENTATIVES = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewMessage = findViewById(R.id.textViewMessage);
        textViewEmailDisplay = findViewById(R.id.textViewEmailDisplay);
        editTextMail = findViewById(R.id.editTextmail);
        editTextMdp = findViewById(R.id.editTextmdp);
        buttonAction = findViewById(R.id.buttonAction);
        buttonClear = findViewById(R.id.buttonClear);

        editTextMail.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                textViewEmailDisplay.setText("Email saisi : " + s.toString());
                updateButtonColor();
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });

        editTextMdp.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateButtonColor();
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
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
        
        updateButtonColor();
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
}
