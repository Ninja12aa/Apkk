package com.monedero.naranja;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

public class ProfileActivity extends Activity {
    private String numeroMonedero = null;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        ApiClient.init(this);
        setContentView(R.layout.activity_profile);

        final EditText id = findViewById(R.id.idUser);
        final TextView msg = findViewById(R.id.msg);
        final View cardFound = findViewById(R.id.cardFound);
        final TextView cardNumber = findViewById(R.id.cardNumber);
        final Button btnBuscar = findViewById(R.id.btnBuscar);
        final Button btnSave = findViewById(R.id.btnSave);
        final ProgressBar pb = findViewById(R.id.progressBuscar);

        id.setText(Session.idUser(this));
        if (Session.hasProfile(this)) {
            numeroMonedero = Session.card(this);
            cardNumber.setText(numeroMonedero);
            cardFound.setVisibility(View.VISIBLE);
            setSaveEnabled(btnSave, true);
        }

        findViewById(R.id.back).setOnClickListener(v -> finish());

        // 1) Manda el ID -> obtiene el número de monedero
        btnBuscar.setOnClickListener(v -> {
            String i = id.getText().toString().trim();
            msg.setVisibility(View.GONE);
            if (i.isEmpty()) {
                msg.setTextColor(0xFFD32F2F); msg.setText("Escribe tu ID de usuario"); msg.setVisibility(View.VISIBLE);
                return;
            }
            numeroMonedero = null;
            cardFound.setVisibility(View.GONE);
            setSaveEnabled(btnSave, false);
            btnBuscar.setEnabled(false); btnBuscar.setText(""); pb.setVisibility(View.VISIBLE);
            ApiClient.consultaMonederos(i, new ApiClient.Callback<String>() {
                @Override public void ok(String numero) {
                    btnBuscar.setEnabled(true); btnBuscar.setText("Buscar monedero"); pb.setVisibility(View.GONE);
                    numeroMonedero = numero;
                    cardNumber.setText(numero);
                    cardFound.setVisibility(View.VISIBLE);
                    setSaveEnabled(btnSave, true);
                }
                @Override public void error(String m, boolean unauthorized) {
                    btnBuscar.setEnabled(true); btnBuscar.setText("Buscar monedero"); pb.setVisibility(View.GONE);
                    msg.setTextColor(0xFFD32F2F); msg.setText(m); msg.setVisibility(View.VISIBLE);
                }
            });
        });

        btnSave.setOnClickListener(v -> {
            String i = id.getText().toString().trim();
            if (i.isEmpty() || numeroMonedero == null) return;
            Session.saveProfile(this, i, numeroMonedero);
            finish(); // MainActivity recarga balance y QR al volver
        });

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            Session.clear(this);
            Intent in = new Intent(this, LoginActivity.class);
            in.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(in);
        });
    }

    private void setSaveEnabled(Button btn, boolean enabled) {
        btn.setEnabled(enabled);
        btn.setAlpha(enabled ? 1f : 0.5f);
    }
}
