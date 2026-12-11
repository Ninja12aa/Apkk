package com.google.android.gms.internal.measurement;

import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0892m extends X0 {

    /* renamed from: c, reason: collision with root package name */
    public static final boolean f7437c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f7438d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f7439e;

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicReference f7440f;

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicLong f7441g;

    /* renamed from: h, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f7442h;

    /* renamed from: b, reason: collision with root package name */
    public volatile X0 f7443b;

    static {
        String str = Build.FINGERPRINT;
        f7437c = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        f7438d = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        f7439e = "eng".equals(str3) || "userdebug".equals(str3);
        f7440f = new AtomicReference();
        f7441g = new AtomicLong();
        f7442h = new ConcurrentLinkedQueue();
    }

    public static void m() {
        while (true) {
            C0882l c0882l = (C0882l) f7442h.poll();
            if (c0882l == null) {
                return;
            }
            f7441g.getAndDecrement();
            C0831f8 c0831f8 = c0882l.f7423b;
            C0871j8 c0871j8 = c0831f8.f7323c;
            boolean z2 = c0871j8 != null && Boolean.TRUE.equals(c0871j8.j(AbstractC0861i8.f7386g));
            C0892m c0892m = c0882l.f7422a;
            if (z2 || c0892m.e(c0831f8.f7321a)) {
                c0892m.f(c0831f8);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final boolean e(Level level) {
        return this.f7443b == null || this.f7443b.e(level);
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final void f(C0831f8 c0831f8) {
        if (this.f7443b != null) {
            this.f7443b.f(c0831f8);
            return;
        }
        if (f7441g.incrementAndGet() > 20) {
            f7442h.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        f7442h.offer(new C0882l(this, c0831f8));
        if (this.f7443b != null) {
            m();
        }
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final void i(RuntimeException runtimeException, C0831f8 c0831f8) {
        if (this.f7443b != null) {
            this.f7443b.i(runtimeException, c0831f8);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }
}
