package com.google.firebase.installations;

import B.l;
import L7.g;
import O7.e;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.SequentialExecutor;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p155jc.h;
import p183l7.f;
import p261q7.b;
import p261q7.i;
import p261q7.s;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static e lambda$getComponents$0(b bVar) {
        return new a((f) bVar.get(f.class), bVar.b(g.class), (ExecutorService) bVar.f(new s(p245p7.a.class, ExecutorService.class)), new SequentialExecutor((Executor) bVar.f(new s(p245p7.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<p261q7.a<?>> getComponents() {
        q7.a.b bVarA = p261q7.a.a(e.class);
        bVarA.f35212a = LIBRARY_NAME;
        bVarA.a(i.e(f.class));
        bVarA.a(i.c(g.class));
        bVarA.a(i.f(new s(p245p7.a.class, ExecutorService.class)));
        bVarA.a(i.f(new s(p245p7.b.class, Executor.class)));
        bVarA.f35217f = new l(6);
        p261q7.a aVarB = bVarA.b();
        L7.f fVar = new L7.f();
        q7.a.b bVarA2 = p261q7.a.a(L7.e.class);
        bVarA2.f35216e = 1;
        bVarA2.f35217f = new h(fVar, 5);
        return Arrays.asList(aVarB, bVarA2.b(), W7.f.a(LIBRARY_NAME, "20.0.0"));
    }
}
