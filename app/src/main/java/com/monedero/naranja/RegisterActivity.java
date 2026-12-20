package com.monedero.naranja;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

public class RegisterActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        ApiClient.init(this);
        setContentView(R.layout.activity_register);

        final EditText email = findViewById(R.id.email), pass = findViewById(R.id.pass), pass2 = findViewById(R.id.pass2);
        final TextView err = findViewById(R.id.error);
        final Button btn = findViewById(R.id.btnRegister);
        final ProgressBar pb = findViewById(R.id.progress);

        findViewById(R.id.goLogin).setOnClickListener(v -> finish());

        btn.setOnClickListener(v -> {
            String e = email.getText().toString().trim(), p = pass.getText().toString(), p2 = pass2.getText().toString();
            String msg = null;
            if (!Patterns.EMAIL_ADDRESS.matcher(e).matches()) msg = "Escribe un correo válido";
            else if (p.length() < 6) msg = "La contraseña debe tener al menos 6 caracteres";
            else if (!p.equals(p2)) msg = "Las contraseñas no coinciden";
            if (msg != null) { err.setText(msg); err.setVisibility(View.VISIBLE); return; }

            err.setVisibility(View.GONE);
            btn.setEnabled(false); btn.setText(""); pb.setVisibility(View.VISIBLE);
            ApiClient.registrar(e, p, new ApiClient.Callback<String>() {
                @Override public void ok(String token) {
                    Session.save(RegisterActivity.this, token);
                    Intent i = new Intent(RegisterActivity.this, MainActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                }
                @Override public void error(String m, boolean unauthorized) {
                    btn.setEnabled(true); btn.setText("Crear cuenta"); pb.setVisibility(View.GONE);
                    err.setText(m); err.setVisibility(View.VISIBLE);
                }
            });
        });
    }
}
