package com.monedero.naranja;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

public class ProfileActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_profile);
        final EditText id = findViewById(R.id.idUser), card = findViewById(R.id.card);
        final TextView msg = findViewById(R.id.msg);
        id.setText(Session.idUser(this));
        card.setText(Session.card(this));

        findViewById(R.id.back).setOnClickListener(v -> finish());
        findViewById(R.id.btnSave).setOnClickListener(v -> {
            String i = id.getText().toString().trim(), c = card.getText().toString().trim();
            if (i.isEmpty() || c.isEmpty()) {
                msg.setTextColor(0xFFD32F2F); msg.setText("Completa el ID de usuario y el número de tarjeta");
                msg.setVisibility(View.VISIBLE); return;
            }
            Session.saveProfile(this, i, c);
            finish(); // MainActivity recarga balance y QR al volver
        });
        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            Session.clear(this);
            Intent in = new Intent(this, LoginActivity.class);
            in.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(in);
        });
    }
}
