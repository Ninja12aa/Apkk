package u2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* loaded from: classes.dex */
public final class l implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public D0.b f16527a;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i9) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(sensor, "sensor");
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(event, "event");
            D0.b bVar = this.f16527a;
            if (bVar != null) {
                float[] fArr = event.values;
                double d4 = fArr[0] / 9.80665f;
                double d7 = fArr[1] / 9.80665f;
                double d9 = fArr[2] / 9.80665f;
                if (Math.sqrt((d9 * d9) + (d7 * d7) + (d4 * d4)) > 2.3d) {
                    bVar.g();
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
