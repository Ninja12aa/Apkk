package io.sentry.android.core;

import android.app.Activity;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import io.sentry.ILogger;
import io.sentry.SentryLevel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A0 implements SensorEventListener {

    /* renamed from: a, reason: collision with root package name */
    public SensorManager f8812a;

    /* renamed from: b, reason: collision with root package name */
    public Sensor f8813b;

    /* renamed from: c, reason: collision with root package name */
    public HandlerThread f8814c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f8815d;

    /* renamed from: e, reason: collision with root package name */
    public volatile y0 f8816e;

    /* renamed from: f, reason: collision with root package name */
    public ILogger f8817f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f8818g;

    /* renamed from: h, reason: collision with root package name */
    public final O3.s f8819h;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, O3.s] */
    public A0(ILogger iLogger) {
        ?? obj = new Object();
        obj.f3259c = new Object();
        this.f8819h = obj;
        this.f8817f = iLogger;
    }

    public final synchronized void a() {
        this.f8818g = true;
        d();
        HandlerThread handlerThread = this.f8814c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f8814c = null;
            this.f8815d = null;
        }
    }

    public final synchronized void b(Context context) {
        try {
            if (this.f8818g) {
                return;
            }
            if (this.f8812a == null) {
                this.f8812a = (SensorManager) context.getSystemService("sensor");
            }
            SensorManager sensorManager = this.f8812a;
            if (sensorManager != null && this.f8813b == null) {
                this.f8813b = sensorManager.getDefaultSensor(1, false);
            }
            if (this.f8813b != null && this.f8814c == null) {
                HandlerThread handlerThread = new HandlerThread("sentry-shake");
                this.f8814c = handlerThread;
                handlerThread.start();
                this.f8815d = new Handler(this.f8814c.getLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c(Activity activity, y0 y0Var) {
        if (this.f8818g) {
            return;
        }
        this.f8816e = y0Var;
        b(activity);
        SensorManager sensorManager = this.f8812a;
        if (sensorManager == null) {
            this.f8817f.r(SentryLevel.WARNING, "SensorManager is not available. Shake detection disabled.", new Object[0]);
            return;
        }
        Sensor sensor = this.f8813b;
        if (sensor == null) {
            this.f8817f.r(SentryLevel.WARNING, "Accelerometer sensor not available. Shake detection disabled.", new Object[0]);
        } else {
            sensorManager.registerListener(this, sensor, 3, this.f8815d);
        }
    }

    public final synchronized void d() {
        try {
            this.f8816e = null;
            SensorManager sensorManager = this.f8812a;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
            Handler handler = this.f8815d;
            if (handler != null) {
                handler.post(new androidx.lifecycle.G(16, this));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        boolean z3;
        int i6;
        int i7;
        z0 z0Var;
        z0 z0Var2;
        int i8;
        z0 z0Var3;
        int i9 = 1;
        if (sensorEvent.sensor.getType() == 1) {
            float[] fArr = sensorEvent.values;
            float f2 = fArr[0];
            float f6 = fArr[1];
            float f7 = fArr[2];
            if (Math.sqrt((f7 * f7) + (f6 * f6) + (f2 * f2)) > 13.0d) {
                z3 = true;
            } else {
                z3 = false;
            }
            O3.s sVar = this.f8819h;
            long j = sensorEvent.timestamp;
            Q q6 = (Q) sVar.f3259c;
            long j6 = j - 500000000;
            while (true) {
                i6 = sVar.f3257a;
                if (i6 >= 4 && (z0Var3 = (z0) sVar.f3260d) != null) {
                    i7 = i9;
                    if (j6 - z0Var3.f9462a <= 0) {
                        break;
                    }
                    if (z0Var3.f9463b) {
                        sVar.f3258b -= i7;
                    }
                    sVar.f3257a = i6 - 1;
                    z0 z0Var4 = z0Var3.f9464c;
                    sVar.f3260d = z0Var4;
                    if (z0Var4 == null) {
                        sVar.f3261e = null;
                    }
                    z0Var3.f9464c = (z0) q6.f8967a;
                    q6.f8967a = z0Var3;
                    i9 = i7;
                } else {
                    break;
                }
            }
            i7 = i9;
            z0 z0Var5 = (z0) q6.f8967a;
            if (z0Var5 == null) {
                z0Var = new Object();
            } else {
                q6.f8967a = z0Var5.f9464c;
                z0Var = z0Var5;
            }
            z0Var.f9462a = j;
            z0Var.f9463b = z3;
            z0Var.f9464c = null;
            z0 z0Var6 = (z0) sVar.f3261e;
            if (z0Var6 != null) {
                z0Var6.f9464c = z0Var;
            }
            sVar.f3261e = z0Var;
            if (((z0) sVar.f3260d) == null) {
                sVar.f3260d = z0Var;
            }
            sVar.f3257a = i6 + i7;
            if (z3) {
                sVar.f3258b += i7;
            }
            O3.s sVar2 = this.f8819h;
            z0 z0Var7 = (z0) sVar2.f3261e;
            if (z0Var7 != null && (z0Var2 = (z0) sVar2.f3260d) != null && (i8 = sVar2.f3257a) >= 4 && z0Var7.f9462a - z0Var2.f9462a >= 250000000 && sVar2.f3258b >= (i8 >> 1) + (i8 >> 2)) {
                while (true) {
                    z0 z0Var8 = (z0) sVar2.f3260d;
                    if (z0Var8 == null) {
                        break;
                    }
                    sVar2.f3260d = z0Var8.f9464c;
                    Q q7 = (Q) sVar2.f3259c;
                    z0Var8.f9464c = (z0) q7.f8967a;
                    q7.f8967a = z0Var8;
                }
                sVar2.f3261e = null;
                sVar2.f3257a = 0;
                sVar2.f3258b = 0;
                y0 y0Var = this.f8816e;
                if (y0Var != null) {
                    y0Var.a();
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i6) {
    }
}
