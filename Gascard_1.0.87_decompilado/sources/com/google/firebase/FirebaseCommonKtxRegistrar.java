package com.google.firebase;

import M4.i;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import t3.C1720b;
import t5.AbstractC1728g;
import v3.InterfaceC1849a;
import v3.InterfaceC1850b;
import v3.InterfaceC1851c;
import v3.InterfaceC1852d;
import w3.C1870a;
import w3.h;
import w3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1870a> getComponents() {
        i b6 = C1870a.b(new r(InterfaceC1849a.class, P5.r.class));
        b6.d(new h(new r(InterfaceC1849a.class, Executor.class), 1, 0));
        b6.f2149f = C1720b.f13040L;
        C1870a e5 = b6.e();
        i b7 = C1870a.b(new r(InterfaceC1851c.class, P5.r.class));
        b7.d(new h(new r(InterfaceC1851c.class, Executor.class), 1, 0));
        b7.f2149f = C1720b.f13041M;
        C1870a e6 = b7.e();
        i b8 = C1870a.b(new r(InterfaceC1850b.class, P5.r.class));
        b8.d(new h(new r(InterfaceC1850b.class, Executor.class), 1, 0));
        b8.f2149f = C1720b.f13042Q;
        C1870a e7 = b8.e();
        i b9 = C1870a.b(new r(InterfaceC1852d.class, P5.r.class));
        b9.d(new h(new r(InterfaceC1852d.class, Executor.class), 1, 0));
        b9.f2149f = C1720b.f13043X;
        return AbstractC1728g.a(new C1870a[]{e5, e6, e7, b9.e()});
    }
}
