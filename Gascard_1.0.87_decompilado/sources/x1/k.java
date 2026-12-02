package x1;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import u.m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public m0 f14041a;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i6) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            G5.i.f("sensor", sensor);
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (!R1.a.b(this)) {
            try {
                G5.i.f("event", sensorEvent);
                m0 m0Var = this.f14041a;
                if (m0Var != null) {
                    float[] fArr = sensorEvent.values;
                    double d6 = fArr[0] / 9.80665f;
                    double d7 = fArr[1] / 9.80665f;
                    double d8 = fArr[2] / 9.80665f;
                    if (Math.sqrt((d8 * d8) + (d7 * d7) + (d6 * d6)) > 2.3d) {
                        m0Var.a();
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
