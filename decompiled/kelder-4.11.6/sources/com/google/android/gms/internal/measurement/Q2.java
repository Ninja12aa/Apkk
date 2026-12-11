package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Q2 {

    /* renamed from: a, reason: collision with root package name */
    public final G3 f7089a;

    /* renamed from: b, reason: collision with root package name */
    public G3 f7090b;

    /* renamed from: c, reason: collision with root package name */
    public final B.B0 f7091c;

    /* renamed from: d, reason: collision with root package name */
    public final G2 f7092d;

    public Q2() {
        G3 g32 = new G3();
        this.f7089a = g32;
        this.f7090b = ((G3) g32.f6847T).d();
        this.f7091c = new B.B0(20);
        this.f7092d = new G2(10);
        CallableC0772a callableC0772a = new CallableC0772a(1, this);
        P2 p22 = (P2) g32.f6850W;
        ((HashMap) p22.f7075T).put("internal.registerCallback", callableC0772a);
        ((HashMap) p22.f7075T).put("internal.eventLogger", new CallableC0772a(0, this));
    }

    public final boolean a(C0782b c0782b) {
        B.B0 b02 = this.f7091c;
        try {
            b02.f63T = c0782b;
            b02.f64U = c0782b.clone();
            ((ArrayList) b02.f65V).clear();
            ((G3) this.f7089a.f6849V).f("runtime.counter", new C0904n1(Double.valueOf(0.0d)));
            this.f7092d.h(this.f7090b.d(), b02);
            if (((C0782b) b02.f64U).equals((C0782b) b02.f63T)) {
                return !((ArrayList) b02.f65V).isEmpty();
            }
            return true;
        } catch (Throwable th) {
            throw new C0826f3(th);
        }
    }

    public final void b(S4 s42) {
        O1 o12;
        try {
            G3 g32 = this.f7089a;
            this.f7090b = ((G3) g32.f6847T).d();
            if (g32.b(this.f7090b, (T4[]) s42.t().toArray(new T4[0])) instanceof S0) {
                throw new IllegalStateException("Program loading failed");
            }
            for (R4 r42 : s42.u().t()) {
                List u3 = r42.u();
                String t3 = r42.t();
                Iterator it = u3.iterator();
                while (it.hasNext()) {
                    A2 b2 = g32.b(this.f7090b, (T4) it.next());
                    if (!(b2 instanceof C0994x2)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    G3 g33 = this.f7090b;
                    if (g33.e(t3)) {
                        A2 h6 = g33.h(t3);
                        if (!(h6 instanceof O1)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(t3)));
                        }
                        o12 = (O1) h6;
                    } else {
                        o12 = null;
                    }
                    if (o12 == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(t3)));
                    }
                    o12.d(this.f7090b, Collections.singletonList(b2));
                }
            }
        } catch (Throwable th) {
            throw new C0826f3(th);
        }
    }
}
