package com.google.mlkit.common.internal;

import N2.b;
import N2.d;
import O2.Y0;
import com.google.firebase.components.ComponentRegistrar;
import io.sentry.hints.j;
import java.util.List;
import m4.C1402a;
import n4.C1487b;
import n4.C1488c;
import o4.C1500a;
import o4.C1501b;
import o4.C1503d;
import o4.f;
import o4.g;
import o4.i;
import p4.C1546a;
import w3.C1870a;
import w3.h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        C1870a c1870a = i.f12210b;
        M4.i a6 = C1870a.a(C1546a.class);
        a6.d(h.a(f.class));
        a6.f2149f = new j(12);
        C1870a e5 = a6.e();
        M4.i a7 = C1870a.a(g.class);
        a7.f2149f = new Object();
        C1870a e6 = a7.e();
        M4.i a8 = C1870a.a(C1488c.class);
        a8.d(new h(2, 0, C1487b.class));
        a8.f2149f = new Object();
        C1870a e7 = a8.e();
        M4.i a9 = C1870a.a(C1503d.class);
        a9.d(new h(1, 1, g.class));
        a9.f2149f = new n1.h(12);
        C1870a e8 = a9.e();
        M4.i a10 = C1870a.a(C1500a.class);
        a10.f2149f = new Object();
        C1870a e9 = a10.e();
        M4.i a11 = C1870a.a(C1501b.class);
        a11.d(h.a(C1500a.class));
        a11.f2149f = new C1546a(12);
        C1870a e10 = a11.e();
        M4.i a12 = C1870a.a(C1402a.class);
        a12.d(h.a(f.class));
        a12.f2149f = new F3.f(13);
        C1870a e11 = a12.e();
        M4.i a13 = C1870a.a(C1487b.class);
        a13.f2148e = 1;
        a13.d(new h(1, 1, C1402a.class));
        a13.f2149f = new Object();
        C1870a e12 = a13.e();
        b bVar = d.f2212L;
        Object[] objArr = {c1870a, e5, e6, e7, e8, e9, e10, e11, e12};
        Y0.a(9, objArr);
        return new N2.g(9, objArr);
    }
}
