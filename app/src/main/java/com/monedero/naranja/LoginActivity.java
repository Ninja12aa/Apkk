package com.monedero.naranja;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

public class LoginActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        ApiClient.init(this);
        if (Session.isLogged(this)) { goHome(); return; }
        setContentView(R.layout.activity_login);

        final EditText user = findViewById(R.id.user);
        final EditText pass = findViewById(R.id.pass);
        final TextView err = findViewById(R.id.error);
        final Button btn = findViewById(R.id.btnLogin);
        final ProgressBar pb = findViewById(R.id.progress);

        findViewById(R.id.goRegister).setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
        btn.setOnClickListener(v -> {
            String u = user.getText().toString().trim(), p = pass.getText().toString();
            if (u.isEmpty() || p.isEmpty()) { err.setText("Escribe tu usuario y contraseña"); err.setVisibility(View.VISIBLE); return; }
            err.setVisibility(View.GONE);
            btn.setEnabled(false); btn.setText(""); pb.setVisibility(View.VISIBLE);
            ApiClient.login(u, p, new ApiClient.Callback<String>() {
                @Override public void ok(String token) { Session.save(LoginActivity.this, token); goHome(); }
                @Override public void error(String m, boolean unauthorized) {
                    btn.setEnabled(true); btn.setText("Iniciar sesión"); pb.setVisibility(View.GONE);
                    err.setText(unauthorized ? "Usuario o contraseña incorrectos" : m); err.setVisibility(View.VISIBLE);
                }
            });
        });
    }

    private void goHome() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
