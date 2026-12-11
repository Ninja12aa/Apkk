package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import r3.C1714s;
import r3.C1715t;

/* renamed from: com.google.android.gms.internal.measurement.q7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0937q7 {

    /* renamed from: a, reason: collision with root package name */
    public final String f7517a;

    /* renamed from: b, reason: collision with root package name */
    public final C1714s f7518b;

    /* renamed from: c, reason: collision with root package name */
    public final C0981v7 f7519c;

    /* renamed from: d, reason: collision with root package name */
    public final n2.g f7520d;

    /* renamed from: e, reason: collision with root package name */
    public final u.o0 f7521e;

    /* renamed from: f, reason: collision with root package name */
    public final u.o0 f7522f = new u.o0(new G2(this));

    /* renamed from: g, reason: collision with root package name */
    public final Object f7523g;

    /* renamed from: h, reason: collision with root package name */
    public final C0833g0 f7524h;

    /* renamed from: i, reason: collision with root package name */
    public List f7525i;

    public C0937q7(C0981v7 c0981v7, C1714s c1714s) {
        Object obj = new Object();
        this.f7523g = obj;
        this.f7525i = new ArrayList();
        this.f7519c = c0981v7;
        this.f7518b = c1714s;
        this.f7517a = c0981v7.f7615a;
        this.f7521e = new u.o0(new C0963t7(c0981v7, 1));
        this.f7520d = new n2.g();
        this.f7524h = new C0833g0(19);
        C0918o6 c0918o6 = new C0918o6(4, this);
        synchronized (obj) {
            this.f7525i.add(c0918o6);
        }
    }

    public final C1715t a(C0944r6 c0944r6, r3.S s6) {
        C0918o6 c0918o6 = new C0918o6(3, c0944r6);
        int i5 = X7.f7196a;
        B6 b6 = new B6(4, I7.a(), c0918o6);
        Y7 y7 = Z7.f7230a;
        X2.E4.f(y7, "ticker");
        switch (y7.f7219a) {
            case 0:
                SystemClock.elapsedRealtimeNanos();
                break;
            default:
                SystemClock.elapsedRealtime();
                break;
        }
        String concat = "Update ".concat(String.valueOf(this.f7517a));
        this.f7524h.getClass();
        P7 d4 = C0833g0.d(concat);
        try {
            r3.r j = this.f7522f.j();
            n2.g gVar = this.f7520d;
            P2 p22 = new P2(19, j);
            r3.C c6 = r3.C.f11609S;
            gVar.u(p22, c6);
            try {
                ListenableFuture u3 = gVar.u(X7.a(new G3(this, j, b6, s6, 3)), c6);
                r3.K.propagateCancellation(u3, j);
                r3.K.e(this.f7518b);
                C1715t f6 = r3.K.f(u3, new m3.e(), c6);
                d4.a(f6);
                d4.close();
                return f6;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                try {
                    d4.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
