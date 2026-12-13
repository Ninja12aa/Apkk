package com.google.firebase.installations;

import C0.C0025s;
import C5.e;
import C5.f;
import D0.d;
import Q4.i;
import S4.a;
import Z4.b;
import Z4.h;
import Z4.p;
import a5.k;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import z5.C1563d;
import z5.InterfaceC1564e;

@Keep
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static f lambda$getComponents$0(b bVar) {
        return new e((i) bVar.a(i.class), bVar.d(InterfaceC1564e.class), (ExecutorService) bVar.f(new p(a.class, ExecutorService.class)), new k((Executor) bVar.f(new p(S4.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Z4.a> getComponents() {
        D6.i b9 = Z4.a.b(f.class);
        b9.f1555c = LIBRARY_NAME;
        b9.d(h.b(i.class));
        b9.d(h.a(InterfaceC1564e.class));
        b9.d(new h(new p(a.class, ExecutorService.class), 1, 0));
        b9.d(new h(new p(S4.b.class, Executor.class), 1, 0));
        b9.f1556d = new C0025s(3);
        Z4.a e9 = b9.e();
        C1563d c1563d = new C1563d(0);
        D6.i b10 = Z4.a.b(C1563d.class);
        b10.f1554b = 1;
        b10.f1556d = new d(c1563d);
        return Arrays.asList(e9, b10.e(), P7.i.f(LIBRARY_NAME, "18.0.0"));
    }
}
