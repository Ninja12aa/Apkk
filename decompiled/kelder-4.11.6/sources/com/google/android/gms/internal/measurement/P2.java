package com.google.android.gms.internal.measurement;

import Y2.AbstractC0492o0;
import android.os.Parcel;
import com.google.common.util.concurrent.ListenableFuture;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import k3.AbstractC1497j;
import k3.C1498k;
import k3.C1504q;
import k3.InterfaceC1491d;
import r3.AbstractRunnableC1699c;
import r3.C1697a;
import r3.C1698b;
import r3.C1715t;
import r3.InterfaceC1720y;

/* loaded from: classes.dex */
public final class P2 implements D0, E2.h, E2.i, InterfaceC1720y, InterfaceC1491d, m3.j {

    /* renamed from: U, reason: collision with root package name */
    public static volatile P2 f7071U;

    /* renamed from: V, reason: collision with root package name */
    public static final C0833g0 f7072V = new C0833g0(7);

    /* renamed from: W, reason: collision with root package name */
    public static final C0841g8 f7073W = new C0841g8();

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7074S;

    /* renamed from: T, reason: collision with root package name */
    public final Object f7075T;

    public /* synthetic */ P2(int i5, Object obj) {
        this.f7074S = i5;
        this.f7075T = obj;
    }

    public static void e(String str, C0831f8 c0831f8) {
        StringBuilder sb = new StringBuilder();
        sb.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(c0831f8.f7322b))));
        sb.append(": logging error [");
        AbstractC0901m8 abstractC0901m8 = c0831f8.f7324d;
        if (abstractC0901m8 == null) {
            throw new IllegalStateException("cannot request log site information prior to postProcess()");
        }
        AbstractC0801c8.e(1, abstractC0901m8, sb);
        sb.append("]: ");
        sb.append(str);
        System.err.println(sb);
        System.err.flush();
    }

    @Override // com.google.android.gms.internal.measurement.D0
    public boolean a(Class cls) {
        for (int i5 = 0; i5 < 2; i5++) {
            if (((D0[]) this.f7075T)[i5].a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // E2.h
    public void b(Object obj) {
        boolean z2;
        boolean z6;
        D6 d6 = (D6) obj;
        try {
            byte[] bArr = (byte[]) this.f7075T;
            C0783b0 c0783b0 = C0783b0.f7248a;
            int i5 = O.f7054a;
            C0971u6 u3 = C0971u6.u(bArr, C0783b0.f7249b);
            Iterator it = d6.f6789b.f6807f.iterator();
            boolean z7 = false;
            while (it.hasNext()) {
                C0936q6 c0936q6 = (C0936q6) it.next();
                List t3 = u3.t();
                c0936q6.getClass();
                P2 p22 = C0962t6.f7572i;
                p22.getClass();
                if (t3 == null || t3.isEmpty()) {
                    z2 = false;
                } else {
                    Iterator it2 = t3.iterator();
                    z2 = false;
                    while (it2.hasNext()) {
                        C0899m6 c0899m6 = (C0899m6) ((ConcurrentHashMap) p22.f7075T).get((String) it2.next());
                        if (c0899m6 != null) {
                            C0962t6 c0962t6 = c0899m6.f7453a;
                            if (c0962t6.f7577e) {
                                L6 l6 = c0962t6.f7573a;
                                if (l6 != null && (l6.f7023a || l6.f7027e.f5208b == 3 || c0962t6.f7580h.L())) {
                                    synchronized (c0962t6) {
                                        try {
                                            L6 l62 = c0962t6.f7573a;
                                            if (l62 != null) {
                                                if (!l62.f7023a) {
                                                    if (!(l62.f7027e.f5208b == 3)) {
                                                        if (c0962t6.f7580h.L()) {
                                                        }
                                                    }
                                                }
                                                c0962t6.f7573a = null;
                                                ((AtomicInteger) c0962t6.f7579g.f7075T).incrementAndGet();
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            z2 |= z6;
                        }
                    }
                }
                if (z2 && !z7) {
                    d6.f6788a.zza();
                    z7 = true;
                }
            }
        } catch (C0974v0 unused) {
            d6.getClass();
        }
    }

    @Override // com.google.android.gms.internal.measurement.D0
    public M0 c(Class cls) {
        for (int i5 = 0; i5 < 2; i5++) {
            D0 d02 = ((D0[]) this.f7075T)[i5];
            if (d02.a(cls)) {
                return d02.c(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // r3.InterfaceC1720y
    public ListenableFuture call() {
        switch (this.f7074S) {
            case 9:
                r3.C c6 = r3.C.f11609S;
                r3.a0 a0Var = new r3.a0((Callable) this.f7075T);
                c6.execute(a0Var);
                return a0Var;
            default:
                return (r3.r) this.f7075T;
        }
    }

    public C0819e6 d(String str, boolean z2) {
        return new C0819e6(str, (C2.k) this.f7075T, z2);
    }

    public void f(int i5, Object obj, N0 n02) {
        M m6 = (M) obj;
        AbstractC0773a0 abstractC0773a0 = (AbstractC0773a0) this.f7075T;
        abstractC0773a0.r(i5, 2);
        abstractC0773a0.F(m6.c(n02));
        n02.d(m6, this);
    }

    @Override // m3.j
    public Object get() {
        Object obj = this.f7075T;
        switch (this.f7074S) {
            case 11:
                Object obj2 = C0952s5.j;
                return new Y6((ArrayList) obj);
            case 12:
                Object obj3 = C0952s5.j;
                return (I6) ((m3.f) ((C0943r5) obj).get()).c();
            case 17:
                r3.S s6 = (r3.S) ((m3.j) obj).get();
                s6.getClass();
                CallableC0968u3 callableC0968u3 = CallableC0968u3.f7592c;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                r3.a0 a0Var = new r3.a0(callableC0968u3);
                return new r3.U(a0Var, ((r3.W) s6).f11642T.schedule(a0Var, 10000L, timeUnit));
            default:
                Q6 q6 = (Q6) obj;
                r3.S s7 = (r3.S) q6.f7099c.get();
                s7.getClass();
                I5 i5 = (I5) q6.f7098b.get();
                i5.getClass();
                C0818e5 c0818e5 = i5.f6890a;
                E2.j b2 = E2.j.b();
                b2.f1353d = new P2(8, c0818e5);
                b2.f1350a = new C2.d[]{AbstractC0842h.f7345c};
                b2.f1351b = false;
                C1697a b4 = I5.b(c0818e5.d(0, b2.a()));
                C0804d1 c0804d1 = C0804d1.f7292W;
                int i6 = AbstractRunnableC1699c.f11653d0;
                C1698b c1698b = new C1698b(b4, G5.class, c0804d1);
                b4.addListener(c1698b, AbstractC0492o0.a(s7, c1698b));
                C1715t f6 = r3.K.f(c1698b, new C0944r6(2, q6), s7);
                f6.addListener(new RunnableC1016z6(4, f6), s7);
                return f6;
        }
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        C0878k5 c0878k5 = (C0878k5) this.f7075T;
        if (((C1504q) abstractC1497j).f10517d) {
            c0878k5.cancel(false);
            return;
        }
        if (abstractC1497j.k()) {
            c0878k5.m(abstractC1497j.i());
            return;
        }
        Exception h6 = abstractC1497j.h();
        if (h6 == null) {
            throw new IllegalStateException();
        }
        c0878k5.n(h6);
    }

    @Override // E2.i
    public void v(Object obj, Object obj2) {
        Object obj3 = this.f7075T;
        C1498k c1498k = (C1498k) obj2;
        C0838g5 c0838g5 = (C0838g5) obj;
        switch (this.f7074S) {
            case 7:
                int i5 = C0818e5.f7311k;
                BinderC0798c5 binderC0798c5 = new BinderC0798c5(c1498k);
                C0828f5 c0828f5 = (C0828f5) c0838g5.n();
                byte[] a3 = ((B5) obj3).a();
                Parcel K5 = c0828f5.K();
                L2.c(K5, binderC0798c5);
                K5.writeByteArray(a3);
                c0828f5.M(K5, 31);
                break;
            default:
                C0828f5 c0828f52 = (C0828f5) c0838g5.n();
                BinderC0798c5 binderC0798c52 = new BinderC0798c5((C0818e5) obj3, c1498k);
                Parcel K6 = c0828f52.K();
                L2.c(K6, binderC0798c52);
                c0828f52.M(K6, 27);
                break;
        }
    }

    public P2(int i5) {
        this.f7074S = i5;
        switch (i5) {
            case 1:
                int i6 = O.f7054a;
                this.f7075T = new P2(4, new D0[]{C0833g0.f7331T, f7072V});
                break;
            case 5:
                this.f7075T = new HashMap();
                break;
            case 15:
                this.f7075T = new ConcurrentHashMap();
                break;
            case 16:
                this.f7075T = new AtomicInteger();
                break;
            default:
                this.f7075T = new CopyOnWriteArrayList();
                break;
        }
    }

    public P2(AbstractC0773a0 abstractC0773a0) {
        this.f7074S = 3;
        this.f7075T = abstractC0773a0;
        abstractC0773a0.f7234c = this;
    }

    public P2(BinderC0798c5 binderC0798c5, byte[] bArr) {
        this.f7074S = 6;
        this.f7075T = bArr;
        Objects.requireNonNull(binderC0798c5);
    }
}
