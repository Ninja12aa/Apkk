package com.google.firebase.messaging;

import A5.a;
import C5.f;
import J5.t;
import Q4.i;
import V2.e;
import Z4.b;
import Z4.h;
import Z4.p;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import y5.c;
import z5.InterfaceC1565f;

@Keep
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(p pVar, b bVar) {
        i iVar = (i) bVar.a(i.class);
        if (bVar.a(a.class) == null) {
            return new FirebaseMessaging(iVar, bVar.d(L5.b.class), bVar.d(InterfaceC1565f.class), (f) bVar.a(f.class), bVar.c(pVar), (c) bVar.a(c.class));
        }
        throw new ClassCastException();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<Z4.a> getComponents() {
        p pVar = new p(r5.b.class, e.class);
        D6.i b9 = Z4.a.b(FirebaseMessaging.class);
        b9.f1555c = LIBRARY_NAME;
        b9.d(h.b(i.class));
        b9.d(new h(0, 0, a.class));
        b9.d(h.a(L5.b.class));
        b9.d(h.a(InterfaceC1565f.class));
        b9.d(h.b(f.class));
        b9.d(new h(pVar, 0, 1));
        b9.d(h.b(c.class));
        b9.f1556d = new t(pVar, 0);
        if (b9.f1553a != 0) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        b9.f1553a = 1;
        return Arrays.asList(b9.e(), P7.i.f(LIBRARY_NAME, "24.1.2"));
    }
}
