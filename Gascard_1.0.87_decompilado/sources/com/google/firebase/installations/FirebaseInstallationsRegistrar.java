package com.google.firebase.installations;

import B1.a;
import F3.g;
import I3.e;
import I3.f;
import M4.i;
import O2.AbstractC0409z5;
import com.google.firebase.components.ComponentRegistrar;
import io.sentry.android.core.Z;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import v3.InterfaceC1849a;
import v3.InterfaceC1850b;
import w3.C1870a;
import w3.b;
import w3.h;
import w3.r;
import x3.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static f lambda$getComponents$0(b bVar) {
        return new e((t3.f) bVar.a(t3.f.class), bVar.d(g.class), (ExecutorService) bVar.f(new r(InterfaceC1849a.class, ExecutorService.class)), new j((Executor) bVar.f(new r(InterfaceC1850b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1870a> getComponents() {
        i a6 = C1870a.a(f.class);
        a6.f2144a = LIBRARY_NAME;
        a6.d(h.a(t3.f.class));
        a6.d(new h(0, 1, g.class));
        a6.d(new h(new r(InterfaceC1849a.class, ExecutorService.class), 1, 0));
        a6.d(new h(new r(InterfaceC1850b.class, Executor.class), 1, 0));
        a6.f2149f = new a(4);
        C1870a e5 = a6.e();
        F3.f fVar = new F3.f(0);
        i a7 = C1870a.a(F3.f.class);
        a7.f2148e = 1;
        a7.f2149f = new Z(27, fVar);
        return Arrays.asList(e5, a7.e(), AbstractC0409z5.a(LIBRARY_NAME, "18.0.0"));
    }
}
