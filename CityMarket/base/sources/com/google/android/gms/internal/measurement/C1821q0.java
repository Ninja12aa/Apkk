package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Log;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1821q0 extends AbstractC1669h0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f18256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f18257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f18258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicReference f18259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicLong f18260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f18261h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile F f18262b;

    static {
        String str = Build.FINGERPRINT;
        f18256c = str == null || "robolectric".equals(str);
        String str2 = Build.HARDWARE;
        f18257d = "goldfish".equals(str2) || "ranchu".equals(str2);
        String str3 = Build.TYPE;
        f18258e = "eng".equals(str3) || "userdebug".equals(str3);
        f18259f = new AtomicReference();
        f18260g = new AtomicLong();
        f18261h = new ConcurrentLinkedQueue();
    }

    private C1821q0(String str) {
        super(str);
        if (f18256c || f18257d) {
            this.f18262b = new C1686i0().a(this.f18035a);
        } else if (f18258e) {
            this.f18262b = C1888u0.f18398h.b().a(this.f18035a);
        } else {
            this.f18262b = null;
        }
    }

    public static F e() {
        AtomicReference atomicReference = f18259f;
        String strReplace = "Phlogger";
        if (atomicReference.get() != null) {
            return ((InterfaceC1702j0) atomicReference.get()).a("Phlogger");
        }
        for (int i10 = 7; i10 >= 0; i10--) {
            char cCharAt = "Phlogger".charAt(i10);
            if (cCharAt == '$') {
                strReplace = "Phlogger".replace('$', '.');
                break;
            }
            if (cCharAt == '.') {
                break;
            }
        }
        C1821q0 c1821q0 = new C1821q0(strReplace);
        ConcurrentLinkedQueue concurrentLinkedQueue = C1787o0.f18194a;
        concurrentLinkedQueue.offer(c1821q0);
        if (atomicReference.get() != null) {
            while (true) {
                C1821q0 c1821q1 = (C1821q0) concurrentLinkedQueue.poll();
                if (c1821q1 == null) {
                    break;
                }
                c1821q1.f18262b = ((InterfaceC1702j0) atomicReference.get()).a(c1821q1.f18035a);
            }
            f();
        }
        return c1821q0;
    }

    public static void f() {
        while (true) {
            C1804p0 c1804p0 = (C1804p0) f18261h.poll();
            if (c1804p0 == null) {
                return;
            }
            f18260g.getAndDecrement();
            E e10 = c1804p0.f18219b;
            zg zgVar = ((AbstractC1583c) e10).f17923c;
            boolean z10 = zgVar != null && Boolean.TRUE.equals(zgVar.d(yg.f18514g));
            F f10 = c1804p0.f18218a;
            if (z10 || f10.b(((AbstractC1583c) e10).f17921a)) {
                f10.c(e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.F
    public final boolean b(Level level) {
        return this.f18262b == null || this.f18262b.b(level);
    }

    @Override // com.google.android.gms.internal.measurement.F
    @SuppressLint({"LongLogTag"})
    public final void c(E e10) {
        if (this.f18262b != null) {
            this.f18262b.c(e10);
            return;
        }
        if (f18260g.incrementAndGet() > 20) {
            f18261h.poll();
            Log.w("ProxyAndroidLoggerBackend", "Too many Flogger logs received before configuration. Dropping old logs.");
        }
        f18261h.offer(new C1804p0(this, e10));
        if (this.f18262b != null) {
            f();
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1669h0, com.google.android.gms.internal.measurement.F
    public final void d(RuntimeException runtimeException, AbstractC1583c abstractC1583c) {
        if (this.f18262b != null) {
            this.f18262b.d(runtimeException, abstractC1583c);
        } else {
            Log.e("ProxyAndroidLoggerBackend", "Internal logging error before configuration", runtimeException);
        }
    }
}
