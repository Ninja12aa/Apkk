package i7;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;

/* renamed from: i7.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0826i extends AbstractC0832o {

    /* renamed from: d, reason: collision with root package name */
    public final Context f12624d;

    /* renamed from: e, reason: collision with root package name */
    public final PowerManager.WakeLock f12625e;

    /* renamed from: f, reason: collision with root package name */
    public final PowerManager.WakeLock f12626f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f12627g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f12628h;

    public C0826i(Context context, ComponentName componentName) {
        super(componentName);
        this.f12624d = context.getApplicationContext();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f12625e = newWakeLock;
        newWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock newWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f12626f = newWakeLock2;
        newWakeLock2.setReferenceCounted(false);
    }

    @Override // i7.AbstractC0832o
    public final void a(Intent intent) {
        Intent intent2 = new Intent(intent);
        intent2.setComponent(this.f12639a);
        if (this.f12624d.startService(intent2) != null) {
            synchronized (this) {
                try {
                    if (!this.f12627g) {
                        this.f12627g = true;
                        if (!this.f12628h) {
                            this.f12625e.acquire(60000L);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // i7.AbstractC0832o
    public final void c() {
        synchronized (this) {
            try {
                if (this.f12628h) {
                    if (this.f12627g) {
                        this.f12625e.acquire(60000L);
                    }
                    this.f12628h = false;
                    this.f12626f.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i7.AbstractC0832o
    public final void d() {
        synchronized (this) {
            try {
                if (!this.f12628h) {
                    this.f12628h = true;
                    this.f12626f.acquire(600000L);
                    this.f12625e.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // i7.AbstractC0832o
    public final void e() {
        synchronized (this) {
            this.f12627g = false;
        }
    }
}
