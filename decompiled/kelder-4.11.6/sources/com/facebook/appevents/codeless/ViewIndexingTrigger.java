package com.facebook.appevents.codeless;

import S1.a;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class ViewIndexingTrigger implements SensorEventListener {
    public static final Companion Companion = new Companion(null);
    private static final double SHAKE_THRESHOLD_GRAVITY = 2.3d;
    private OnShakeListener onShakeListener;

    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public interface OnShakeListener {
        void onShake();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i5) {
        if (a.b(this)) {
            return;
        }
        try {
            l.f(sensor, "sensor");
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        if (a.b(this)) {
            return;
        }
        try {
            l.f(event, "event");
            OnShakeListener onShakeListener = this.onShakeListener;
            if (onShakeListener != null) {
                float[] fArr = event.values;
                double d4 = fArr[0] / 9.80665f;
                double d6 = fArr[1] / 9.80665f;
                double d7 = fArr[2] / 9.80665f;
                if (Math.sqrt((d7 * d7) + (d6 * d6) + (d4 * d4)) > SHAKE_THRESHOLD_GRAVITY) {
                    onShakeListener.onShake();
                }
            }
        } catch (Throwable th) {
            a.a(this, th);
        }
    }

    public final void setOnShakeListener(OnShakeListener onShakeListener) {
        if (a.b(this)) {
            return;
        }
        try {
            this.onShakeListener = onShakeListener;
        } catch (Throwable th) {
            a.a(this, th);
        }
    }
}
