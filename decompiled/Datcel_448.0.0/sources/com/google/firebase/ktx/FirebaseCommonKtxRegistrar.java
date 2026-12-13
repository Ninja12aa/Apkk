package com.google.firebase.ktx;

import D6.i;
import Q7.A;
import S4.b;
import S4.c;
import S4.d;
import Z4.a;
import Z4.h;
import Z4.p;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;

@Keep
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<a> getComponents() {
        i a2 = a.a(new p(S4.a.class, A.class));
        a2.d(new h(new p(S4.a.class, Executor.class), 1, 0));
        a2.f1556d = I5.a.f3254b;
        a e9 = a2.e();
        i a4 = a.a(new p(c.class, A.class));
        a4.d(new h(new p(c.class, Executor.class), 1, 0));
        a4.f1556d = I5.a.f3255c;
        a e10 = a4.e();
        i a6 = a.a(new p(b.class, A.class));
        a6.d(new h(new p(b.class, Executor.class), 1, 0));
        a6.f1556d = I5.a.f3256d;
        a e11 = a6.e();
        i a9 = a.a(new p(d.class, A.class));
        a9.d(new h(new p(d.class, Executor.class), 1, 0));
        a9.f1556d = I5.a.f3257e;
        return y7.h.K(e9, e10, e11, a9.e());
    }
}
