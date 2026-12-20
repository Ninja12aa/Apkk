package com.monedero.naranja;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private final Handler h = new Handler(Looper.getMainLooper());
    private int secs = 25;
    private TextView timer;
    private boolean busy = false;

    private final Runnable tick = new Runnable() {
        @Override public void run() {
            secs = secs <= 0 ? 25 : secs - 1;
            timer.setText(String.format("00:%02d", secs));
            h.postDelayed(this, 1000);
        }
    };

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);
        timer = findViewById(R.id.timer);

        final View fb = findViewById(R.id.fb);
        ((ScrollView) findViewById(R.id.scroll)).setOnScrollChangeListener(
            (v, x, y, ox, oy) -> {
                fb.getLayoutParams().width = (int) (getResources().getDisplayMetrics().density * (y > 20 ? 44 : 120));
                fb.requestLayout();
            });

        final View btn = findViewById(R.id.btnUpd);
        final View ico = findViewById(R.id.icoUpd);
        final TextView txt = findViewById(R.id.txtUpd);
        btn.setOnClickListener(v -> {
            if (busy) return;
            busy = true;
            txt.setText("Actualizando...");
            RotateAnimation a = new RotateAnimation(0, 360, Animation.RELATIVE_TO_SELF, .5f, Animation.RELATIVE_TO_SELF, .5f);
            a.setDuration(800);
            a.setRepeatCount(Animation.INFINITE);
            a.setInterpolator(new LinearInterpolator());
            ico.startAnimation(a);
            h.postDelayed(() -> {
                ico.clearAnimation();
                txt.setText("Actualizar saldo");
                busy = false;
            }, 1500);
        });
    }

    @Override protected void onResume() { super.onResume(); h.postDelayed(tick, 1000); }
    @Override protected void onPause() { super.onPause(); h.removeCallbacks(tick); }
}
