package com.google.firebase.auth;

import C4.k;
import Q4.i;
import S4.c;
import S4.d;
import Y4.C0328f;
import Y4.InterfaceC0323a;
import Z4.a;
import Z4.b;
import Z4.h;
import Z4.p;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import z5.C1563d;
import z5.InterfaceC1564e;

@Keep
/* loaded from: classes.dex */
public class FirebaseAuthRegistrar implements ComponentRegistrar {
    public static FirebaseAuth lambda$getComponents$0(p pVar, p pVar2, p pVar3, p pVar4, p pVar5, b bVar) {
        i iVar = (i) bVar.a(i.class);
        B5.b d4 = bVar.d(W4.b.class);
        B5.b d7 = bVar.d(InterfaceC1564e.class);
        return new C0328f(iVar, d4, d7, (Executor) bVar.f(pVar2), (Executor) bVar.f(pVar3), (ScheduledExecutorService) bVar.f(pVar4), (Executor) bVar.f(pVar5));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<a> getComponents() {
        p pVar = new p(S4.a.class, Executor.class);
        p pVar2 = new p(S4.b.class, Executor.class);
        p pVar3 = new p(c.class, Executor.class);
        p pVar4 = new p(c.class, ScheduledExecutorService.class);
        p pVar5 = new p(d.class, Executor.class);
        D6.i iVar = new D6.i(FirebaseAuth.class, new Class[]{InterfaceC0323a.class});
        iVar.d(h.b(i.class));
        iVar.d(new h(1, 1, InterfaceC1564e.class));
        iVar.d(new h(pVar, 1, 0));
        iVar.d(new h(pVar2, 1, 0));
        iVar.d(new h(pVar3, 1, 0));
        iVar.d(new h(pVar4, 1, 0));
        iVar.d(new h(pVar5, 1, 0));
        iVar.d(h.a(W4.b.class));
        k kVar = new k();
        kVar.f1096a = pVar;
        kVar.f1097b = pVar2;
        kVar.f1098c = pVar3;
        kVar.f1099d = pVar4;
        kVar.f1100e = pVar5;
        iVar.f1556d = kVar;
        a e9 = iVar.e();
        C1563d c1563d = new C1563d(0);
        D6.i b9 = a.b(C1563d.class);
        b9.f1554b = 1;
        b9.f1556d = new D0.d(c1563d);
        return Arrays.asList(e9, b9.e(), P7.i.f("fire-auth", "23.2.1"));
    }
}
