package com.google.android.gms.internal.measurement;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1877t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A4 f18387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P6 f18388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P6 f18389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1761m8 f18390d;

    public C1877t6() {
        A4 a10 = new A4();
        this.f18387a = a10;
        P6 p10 = new P6(null, a10);
        this.f18389c = p10;
        this.f18388b = p10.c();
        C1761m8 c1761m8 = new C1761m8();
        this.f18390d = c1761m8;
        p10.e("require", new De(c1761m8));
        c1761m8.f18159a.put("internal.platform", new Callable() { // from class: com.google.android.gms.internal.measurement.Y5
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new Bf();
            }
        });
        p10.e("runtime.counter", new C1839r2(Double.valueOf(0.0d)));
    }

    public final InterfaceC1858s4 a(P6 p10, C1813p9... c1813p9Arr) {
        InterfaceC1858s4 interfaceC1858s4B = InterfaceC1858s4.f18327X2;
        for (C1813p9 c1813p9 : c1813p9Arr) {
            interfaceC1858s4B = N7.b(c1813p9);
            C1828q7.k(this.f18389c);
            if ((interfaceC1858s4B instanceof C1875t4) || (interfaceC1858s4B instanceof C1841r4)) {
                interfaceC1858s4B = this.f18387a.b(p10, interfaceC1858s4B);
            }
        }
        return interfaceC1858s4B;
    }
}
