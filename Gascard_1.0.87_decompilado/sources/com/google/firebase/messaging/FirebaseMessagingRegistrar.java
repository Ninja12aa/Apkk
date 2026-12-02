package com.google.firebase.messaging;

import E3.c;
import F3.i;
import G3.a;
import O2.AbstractC0409z5;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import t3.f;
import w3.C1870a;
import w3.b;
import w3.h;
import w3.r;
import y3.InterfaceC1926b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(r rVar, b bVar) {
        f fVar = (f) bVar.a(f.class);
        if (bVar.a(a.class) == null) {
            return new FirebaseMessaging(fVar, bVar.d(Q3.b.class), bVar.d(i.class), (I3.f) bVar.a(I3.f.class), bVar.g(rVar), (c) bVar.a(c.class));
        }
        throw new ClassCastException();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1870a> getComponents() {
        r rVar = new r(InterfaceC1926b.class, Y1.f.class);
        M4.i a6 = C1870a.a(FirebaseMessaging.class);
        a6.f2144a = LIBRARY_NAME;
        a6.d(h.a(f.class));
        boolean z3 = false;
        a6.d(new h(0, 0, a.class));
        a6.d(new h(0, 1, Q3.b.class));
        a6.d(new h(0, 1, i.class));
        a6.d(h.a(I3.f.class));
        a6.d(new h(rVar, 0, 1));
        a6.d(h.a(c.class));
        a6.f2149f = new F3.b(rVar, 1);
        if (a6.f2147d == 0) {
            z3 = true;
        }
        if (z3) {
            a6.f2147d = 1;
            return Arrays.asList(a6.e(), AbstractC0409z5.a(LIBRARY_NAME, "24.1.2"));
        }
        throw new IllegalStateException("Instantiation type has already been set.");
    }
}
