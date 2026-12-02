package com.google.firebase.datatransport;

import M4.i;
import O2.AbstractC0409z5;
import Y1.f;
import Z1.a;
import android.content.Context;
import b2.q;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import u1.C1777l;
import w3.C1870a;
import w3.b;
import w3.h;
import w3.r;
import y3.InterfaceC1925a;
import y3.InterfaceC1926b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ f lambda$getComponents$0(b bVar) {
        q.b((Context) bVar.a(Context.class));
        return q.a().c(a.f5323f);
    }

    public static /* synthetic */ f lambda$getComponents$1(b bVar) {
        q.b((Context) bVar.a(Context.class));
        return q.a().c(a.f5323f);
    }

    public static /* synthetic */ f lambda$getComponents$2(b bVar) {
        q.b((Context) bVar.a(Context.class));
        return q.a().c(a.f5322e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C1870a> getComponents() {
        i a6 = C1870a.a(f.class);
        a6.f2144a = LIBRARY_NAME;
        a6.d(h.a(Context.class));
        a6.f2149f = new C1777l(27);
        C1870a e5 = a6.e();
        i b6 = C1870a.b(new r(InterfaceC1925a.class, f.class));
        b6.d(h.a(Context.class));
        b6.f2149f = new C1777l(28);
        C1870a e6 = b6.e();
        i b7 = C1870a.b(new r(InterfaceC1926b.class, f.class));
        b7.d(h.a(Context.class));
        b7.f2149f = new C1777l(29);
        return Arrays.asList(e5, e6, b7.e(), AbstractC0409z5.a(LIBRARY_NAME, "18.2.0"));
    }
}
