package com.google.android.gms.internal.measurement;

import B.AbstractC0020i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import r3.C1714s;
import r3.InterfaceC1720y;
import r3.InterfaceC1721z;

/* loaded from: classes.dex */
public final class G3 implements InterfaceC1720y {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6846S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f6847T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f6848U;

    /* renamed from: V, reason: collision with root package name */
    public final Object f6849V;

    /* renamed from: W, reason: collision with root package name */
    public final Object f6850W;

    public /* synthetic */ G3(Object obj, ListenableFuture listenableFuture, B6 b6, Executor executor, int i5) {
        this.f6846S = i5;
        this.f6848U = obj;
        this.f6847T = listenableFuture;
        this.f6849V = b6;
        this.f6850W = executor;
    }

    public A2 a(A2 a22) {
        return ((G2) this.f6848U).e(this, a22);
    }

    public A2 b(G3 g32, T4... t4Arr) {
        A2 a22 = A2.f6728I;
        for (T4 t42 : t4Arr) {
            a22 = AbstractC0842h.g(t42);
            AbstractC0801c8.o((G3) this.f6849V);
            if ((a22 instanceof B2) || (a22 instanceof C1012z2)) {
                a22 = ((G2) this.f6848U).e(g32, a22);
            }
        }
        return a22;
    }

    public A2 c(C0903n0 c0903n0) {
        A2 a22 = A2.f6728I;
        Iterator r6 = c0903n0.r();
        while (r6.hasNext()) {
            a22 = ((G2) this.f6848U).e(this, c0903n0.t(((Integer) r6.next()).intValue()));
            if (a22 instanceof S0) {
                break;
            }
        }
        return a22;
    }

    @Override // r3.InterfaceC1720y
    public ListenableFuture call() {
        final int i5 = 0;
        Object obj = this.f6847T;
        r3.C c6 = r3.C.f11609S;
        int i6 = 4;
        Object obj2 = this.f6848U;
        Object obj3 = this.f6850W;
        Object obj4 = this.f6849V;
        switch (this.f6846S) {
            case 2:
                final C0981v7 c0981v7 = (C0981v7) obj2;
                final C1714s g2 = r3.K.g((ListenableFuture) obj, new C0954s7(c0981v7, i5), c6);
                final C1714s g6 = r3.K.g(g2, (B6) obj4, (Executor) obj3);
                InterfaceC1721z interfaceC1721z = new InterfaceC1721z() { // from class: com.google.android.gms.internal.measurement.u7
                    @Override // r3.InterfaceC1721z
                    public final ListenableFuture apply(Object obj5) {
                        switch (i5) {
                            case 0:
                                C0981v7 c0981v72 = (C0981v7) c0981v7;
                                C1714s c1714s = (C1714s) g2;
                                C1714s c1714s2 = (C1714s) g6;
                                c0981v72.getClass();
                                if (r3.K.b(c1714s).equals(r3.K.b(c1714s2))) {
                                    return r3.K.d(obj5);
                                }
                                B6 b6 = new B6(2, c0981v72, c1714s2);
                                int i7 = X7.f7196a;
                                C1714s g7 = r3.K.g(c1714s2, new B6(4, I7.a(), b6), (r3.X) c0981v72.f7619e);
                                synchronized (c0981v72.f7623i) {
                                }
                                return g7;
                            default:
                                return ((C0937q7) c0981v7).f7519c.c((B6) g2, (r3.S) g6);
                        }
                    }
                };
                int i7 = X7.f7196a;
                return r3.K.g(g6, new B6(i6, I7.a(), interfaceC1721z), c6);
            default:
                final B6 b6 = (B6) obj4;
                final r3.S s6 = (r3.S) obj3;
                final C0937q7 c0937q7 = (C0937q7) obj2;
                final int i8 = 1;
                InterfaceC1721z interfaceC1721z2 = new InterfaceC1721z() { // from class: com.google.android.gms.internal.measurement.u7
                    @Override // r3.InterfaceC1721z
                    public final ListenableFuture apply(Object obj5) {
                        switch (i8) {
                            case 0:
                                C0981v7 c0981v72 = (C0981v7) c0937q7;
                                C1714s c1714s = (C1714s) b6;
                                C1714s c1714s2 = (C1714s) s6;
                                c0981v72.getClass();
                                if (r3.K.b(c1714s).equals(r3.K.b(c1714s2))) {
                                    return r3.K.d(obj5);
                                }
                                B6 b62 = new B6(2, c0981v72, c1714s2);
                                int i72 = X7.f7196a;
                                C1714s g7 = r3.K.g(c1714s2, new B6(4, I7.a(), b62), (r3.X) c0981v72.f7619e);
                                synchronized (c0981v72.f7623i) {
                                }
                                return g7;
                            default:
                                return ((C0937q7) c0937q7).f7519c.c((B6) b6, (r3.S) s6);
                        }
                    }
                };
                int i9 = X7.f7196a;
                return r3.K.g((r3.r) obj, new B6(i6, I7.a(), interfaceC1721z2), c6);
        }
    }

    public G3 d() {
        return new G3(this, (G2) this.f6848U);
    }

    public boolean e(String str) {
        if (((HashMap) this.f6849V).containsKey(str)) {
            return true;
        }
        G3 g32 = (G3) this.f6847T;
        if (g32 != null) {
            return g32.e(str);
        }
        return false;
    }

    public void f(String str, A2 a22) {
        G3 g32;
        HashMap hashMap = (HashMap) this.f6849V;
        if (!hashMap.containsKey(str) && (g32 = (G3) this.f6847T) != null && g32.e(str)) {
            g32.f(str, a22);
        } else {
            if (((HashMap) this.f6850W).containsKey(str)) {
                return;
            }
            if (a22 == null) {
                hashMap.remove(str);
            } else {
                hashMap.put(str, a22);
            }
        }
    }

    public void g(String str, A2 a22) {
        if (((HashMap) this.f6850W).containsKey(str)) {
            return;
        }
        HashMap hashMap = (HashMap) this.f6849V;
        if (a22 == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, a22);
        }
    }

    public A2 h(String str) {
        HashMap hashMap = (HashMap) this.f6849V;
        if (hashMap.containsKey(str)) {
            return (A2) hashMap.get(str);
        }
        G3 g32 = (G3) this.f6847T;
        if (g32 != null) {
            return g32.h(str);
        }
        throw new IllegalArgumentException(AbstractC0020i.i(str, " is not defined"));
    }

    public G3() {
        this.f6846S = 0;
        G2 g2 = new G2(0);
        this.f6848U = g2;
        G3 g32 = new G3(null, g2);
        this.f6849V = g32;
        this.f6847T = g32.d();
        P2 p22 = new P2(5);
        this.f6850W = p22;
        g32.f("require", new K7(p22));
        ((HashMap) p22.f7075T).put("internal.platform", CallableC0968u3.f7591b);
        g32.f("runtime.counter", new C0904n1(Double.valueOf(0.0d)));
    }

    public G3(G3 g32, G2 g2) {
        this.f6846S = 1;
        this.f6849V = new HashMap();
        this.f6850W = new HashMap();
        this.f6847T = g32;
        this.f6848U = g2;
    }
}
