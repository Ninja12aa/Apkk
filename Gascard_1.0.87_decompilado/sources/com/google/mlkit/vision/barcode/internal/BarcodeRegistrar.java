package com.google.mlkit.vision.barcode.internal;

import M4.i;
import O2.AbstractC0270l5;
import O2.E;
import O2.G;
import O2.K;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import o4.C1503d;
import o4.f;
import p4.C1546a;
import u4.b;
import u4.d;
import w3.C1870a;
import w3.h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class BarcodeRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        i a6 = C1870a.a(d.class);
        a6.d(h.a(f.class));
        a6.f2149f = new C1546a(17);
        C1870a e5 = a6.e();
        i a7 = C1870a.a(b.class);
        a7.d(h.a(d.class));
        a7.d(h.a(C1503d.class));
        a7.d(h.a(f.class));
        a7.f2149f = new F3.f(18);
        C1870a e6 = a7.e();
        E e7 = G.f2389L;
        Object[] objArr = {e5, e6};
        AbstractC0270l5.a(2, objArr);
        return new K(2, objArr);
    }
}
