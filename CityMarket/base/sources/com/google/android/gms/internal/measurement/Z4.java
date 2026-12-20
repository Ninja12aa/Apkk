package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1877t6 f17856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public P6 f17857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f17858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ag f17859d;

    public Z4() {
        C1877t6 c1877t6 = new C1877t6();
        this.f17856a = c1877t6;
        this.f17857b = c1877t6.f18388b.c();
        this.f17858c = new B();
        this.f17859d = new ag();
        Callable callable = new Callable() { // from class: com.google.android.gms.internal.measurement.E4
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new C1632ee(this.f17377a.f17859d);
            }
        };
        C1761m8 c1761m8 = c1877t6.f18390d;
        c1761m8.f18159a.put("internal.registerCallback", callable);
        c1761m8.f18159a.put("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new L8(this.f17870a.f17858c);
            }
        });
    }

    public final boolean a(C1566b c1566b) throws C1944x5 {
        B b10 = this.f17858c;
        try {
            b10.f17283a = c1566b;
            b10.f17284b = c1566b.clone();
            b10.f17285c.clear();
            this.f17856a.f18389c.e("runtime.counter", new C1839r2(Double.valueOf(0.0d)));
            this.f17859d.a(this.f17857b.c(), b10);
            return (b10.f17284b.equals(b10.f17283a) && b10.f17285c.isEmpty()) ? false : true;
        } catch (Throwable th) {
            throw new C1944x5(th);
        }
    }

    public final void b(C1762m9 c1762m9) {
        S2 s10;
        try {
            C1877t6 c1877t6 = this.f17856a;
            this.f17857b = c1877t6.f18388b.c();
            if (c1877t6.a(this.f17857b, (C1813p9[]) c1762m9.y().toArray(new C1813p9[0])) instanceof R1) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C1728k9 c1728k9 : c1762m9.z().y()) {
                List listZ = c1728k9.z();
                String strY = c1728k9.y();
                Iterator it = listZ.iterator();
                while (it.hasNext()) {
                    InterfaceC1858s4 interfaceC1858s4A = c1877t6.a(this.f17857b, (C1813p9) it.next());
                    if (!(interfaceC1858s4A instanceof C1808p4)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    P6 p10 = this.f17857b;
                    com.google.common.collect.A a10 = C1828q7.f18269a;
                    if (p10.d(strY)) {
                        InterfaceC1858s4 interfaceC1858s4G = p10.g(strY);
                        if (!(interfaceC1858s4G instanceof S2)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strY)));
                        }
                        s10 = (S2) interfaceC1858s4G;
                    } else {
                        s10 = null;
                    }
                    if (s10 == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strY)));
                    }
                    s10.a(this.f17857b, Collections.singletonList(interfaceC1858s4A));
                }
            }
        } catch (Throwable th) {
            throw new C1944x5(th);
        }
    }
}
