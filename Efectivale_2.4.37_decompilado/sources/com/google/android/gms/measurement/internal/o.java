package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.internal.measurement.zzby;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: d, reason: collision with root package name */
    private static volatile Handler f8503d;

    /* renamed from: a, reason: collision with root package name */
    private final zzgt f8504a;

    /* renamed from: b, reason: collision with root package name */
    private final Runnable f8505b;

    /* renamed from: c, reason: collision with root package name */
    private volatile long f8506c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(zzgt zzgtVar) {
        t1.e.m(zzgtVar);
        this.f8504a = zzgtVar;
        this.f8505b = new n(this, zzgtVar);
    }

    private final Handler f() {
        Handler handler;
        if (f8503d != null) {
            return f8503d;
        }
        synchronized (o.class) {
            try {
                if (f8503d == null) {
                    f8503d = new zzby(this.f8504a.f().getMainLooper());
                }
                handler = f8503d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void b() {
        this.f8506c = 0L;
        f().removeCallbacks(this.f8505b);
    }

    public abstract void c();

    public final void d(long j6) {
        b();
        if (j6 >= 0) {
            this.f8506c = this.f8504a.c().a();
            if (!f().postDelayed(this.f8505b, j6)) {
                this.f8504a.b().r().b("Failed to schedule delayed post. time", Long.valueOf(j6));
            }
        }
    }

    public final boolean e() {
        if (this.f8506c != 0) {
            return true;
        }
        return false;
    }
}
