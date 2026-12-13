package com.google.firebase.appcheck;

import D6.i;
import R2.u;
import S4.a;
import S4.b;
import S4.c;
import S4.d;
import Z4.h;
import Z4.p;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import z5.C1563d;
import z5.InterfaceC1564e;

/* loaded from: classes.dex */
public class FirebaseAppCheckRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        p pVar = new p(d.class, Executor.class);
        p pVar2 = new p(c.class, Executor.class);
        p pVar3 = new p(a.class, Executor.class);
        p pVar4 = new p(b.class, ScheduledExecutorService.class);
        i iVar = new i(U4.c.class, new Class[]{W4.b.class});
        iVar.f1555c = "fire-app-check";
        iVar.d(h.b(Q4.i.class));
        iVar.d(new h(pVar, 1, 0));
        iVar.d(new h(pVar2, 1, 0));
        iVar.d(new h(pVar3, 1, 0));
        iVar.d(new h(pVar4, 1, 0));
        iVar.d(h.a(InterfaceC1564e.class));
        iVar.f1556d = new u(pVar, pVar2, pVar3, pVar4);
        if (iVar.f1553a != 0) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        iVar.f1553a = 1;
        Z4.a e9 = iVar.e();
        C1563d c1563d = new C1563d(0);
        i b9 = Z4.a.b(C1563d.class);
        b9.f1554b = 1;
        b9.f1556d = new D0.d(c1563d);
        return Arrays.asList(e9, b9.e(), P7.i.f("fire-app-check", "18.0.0"));
    }
}
