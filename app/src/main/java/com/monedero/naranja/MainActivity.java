package com.monedero.naranja;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Locale;

public class MainActivity extends Activity {
    private final Handler h = new Handler(Looper.getMainLooper());
    private int secs = 25;
    private boolean busy = false, qrLoading = false;
    private TextView timer, saldo, timbres, tarjeta, txtUpd;
    private ImageView qr, icoUpd;

    private final Runnable tick = new Runnable() {
        @Override public void run() {
            if (noProfile) { h.postDelayed(this, 1000); return; }
            if (secs > 0) secs--;
            timer.setText(String.format(Locale.US, "00:%02d", secs));
            if (secs == 0) loadQr();
            h.postDelayed(this, 1000);
        }
    };

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        ApiClient.init(this);
        if (!Session.isLogged(this)) { logout(); return; }
        setContentView(R.layout.activity_main);
        timer = findViewById(R.id.timer);
        saldo = findViewById(R.id.saldo);
        timbres = findViewById(R.id.timbres);
        tarjeta = findViewById(R.id.tarjeta);
        qr = findViewById(R.id.qr);
        icoUpd = findViewById(R.id.icoUpd);
        txtUpd = findViewById(R.id.txtUpd);

        final View fb = findViewById(R.id.fb);
        ((ScrollView) findViewById(R.id.scroll)).setOnScrollChangeListener((v, x, y, ox, oy) -> {
            fb.getLayoutParams().width = (int) (getResources().getDisplayMetrics().density * (y > 20 ? 44 : 120));
            fb.requestLayout();
        });

        findViewById(R.id.btnUpd).setOnClickListener(v -> loadBalance(true));
        findViewById(R.id.menu).setOnClickListener(v -> {
            PopupMenu pm = new PopupMenu(this, v);
            pm.getMenu().add("Cerrar sesión");
            pm.setOnMenuItemClickListener(i -> { Session.clear(this); logout(); return true; });
            pm.show();
        });

        findViewById(R.id.navCuenta).setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        findViewById(R.id.navMonedero).setOnClickListener(v -> refresh());
    }

    /** Pide balance y QR al backend con los datos del perfil. */
    private void refresh() {
        if (!Session.hasProfile(this)) {
            tarjeta.setText("Configura tu monedero en Mi cuenta");
            saldo.setText("--"); timbres.setText("--");
            qr.setImageDrawable(null); timer.setText("--:--");
            secs = 0; noProfile = true;
            return;
        }
        noProfile = false;
        loadBalance(false);
        loadQr();
    }

    private boolean noProfile = false;
    private String loadedKey = null;

    private void loadBalance(final boolean userAction) {
        if (busy) return;
        if (!Session.hasProfile(this)) { refresh(); return; }
        busy = true;
        txtUpd.setText("Actualizando...");
        RotateAnimation a = new RotateAnimation(0, 360, Animation.RELATIVE_TO_SELF, .5f, Animation.RELATIVE_TO_SELF, .5f);
        a.setDuration(800); a.setRepeatCount(Animation.INFINITE); a.setInterpolator(new LinearInterpolator());
        icoUpd.startAnimation(a);
        ApiClient.balance(Session.idUser(this), Session.card(this), new ApiClient.Callback<ApiClient.Balance>() {
            @Override public void ok(ApiClient.Balance r) {
                saldo.setText(String.format(Locale.US, "$%.2f MXN", r.saldo));
                timbres.setText(String.valueOf(r.timbres));
                if (r.tarjeta != null && !r.tarjeta.isEmpty()) tarjeta.setText(r.tarjeta);
                done();
            }
            @Override public void error(String m, boolean unauthorized) {
                done();
                if (unauthorized) { Session.clear(MainActivity.this); logout(); }
                else Toast.makeText(MainActivity.this, m, Toast.LENGTH_SHORT).show();
            }
            private void done() { icoUpd.clearAnimation(); txtUpd.setText("Actualizar saldo"); busy = false; }
        });
    }

    private void loadQr() {
        if (qrLoading || !Session.hasProfile(this)) return;
        qrLoading = true;
        ApiClient.generarQr(Session.idUser(this), Session.card(this), new ApiClient.Callback<ApiClient.Qr>() {
            @Override public void ok(ApiClient.Qr r) {
                qrLoading = false;
                qr.setImageBitmap(QrUtil.make(r.texto, 512));
                secs = r.expiraEn;
                timer.setText(String.format(Locale.US, "00:%02d", secs));
            }
            @Override public void error(String m, boolean unauthorized) {
                qrLoading = false;
                if (unauthorized) { Session.clear(MainActivity.this); logout(); }
                else secs = 5; // reintenta en 5 s
            }
        });
    }

    private void logout() {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    @Override protected void onResume() {
        super.onResume();
        if (timer == null) return;
        h.postDelayed(tick, 1000);
        String key = Session.idUser(this) + "|" + Session.card(this);
        if (!key.equals(loadedKey)) { loadedKey = key; refresh(); }
    }
    @Override protected void onPause() { super.onPause(); h.removeCallbacks(tick); }
}
