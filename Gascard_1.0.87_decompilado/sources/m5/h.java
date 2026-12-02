package m5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h extends n {

    /* renamed from: d, reason: collision with root package name */
    public final Context f11780d;

    /* renamed from: e, reason: collision with root package name */
    public final PowerManager.WakeLock f11781e;

    /* renamed from: f, reason: collision with root package name */
    public final PowerManager.WakeLock f11782f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11783g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11784h;

    public h(Context context, ComponentName componentName) {
        super(componentName);
        this.f11780d = context.getApplicationContext();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f11781e = newWakeLock;
        newWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f11782f = newWakeLock2;
        newWakeLock2.setReferenceCounted(false);
    }

    @Override // m5.n
    public final void a(Intent intent) {
        Intent intent2 = new Intent(intent);
        intent2.setComponent(this.f11795a);
        if (this.f11780d.startService(intent2) != null) {
            synchronized (this) {
                try {
                    if (!this.f11783g) {
                        this.f11783g = true;
                        if (!this.f11784h) {
                            this.f11781e.acquire(60000L);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // m5.n
    public final void c() {
        synchronized (this) {
            try {
                if (this.f11784h) {
                    if (this.f11783g) {
                        this.f11781e.acquire(60000L);
                    }
                    this.f11784h = false;
                    this.f11782f.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // m5.n
    public final void d() {
        synchronized (this) {
            try {
                if (!this.f11784h) {
                    this.f11784h = true;
                    this.f11782f.acquire(600000L);
                    this.f11781e.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // m5.n
    public final void e() {
        synchronized (this) {
            this.f11783g = false;
        }
    }
}
