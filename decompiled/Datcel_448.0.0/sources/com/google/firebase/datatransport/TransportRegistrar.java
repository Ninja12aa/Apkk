package com.google.firebase.datatransport;

import D6.i;
import V2.e;
import W2.a;
import Y2.p;
import Z4.b;
import Z4.h;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import q2.r;
import r5.InterfaceC1210a;

@Keep
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e lambda$getComponents$0(b bVar) {
        p.b((Context) bVar.a(Context.class));
        return p.a().c(a.f7258f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e lambda$getComponents$1(b bVar) {
        p.b((Context) bVar.a(Context.class));
        return p.a().c(a.f7258f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e lambda$getComponents$2(b bVar) {
        p.b((Context) bVar.a(Context.class));
        return p.a().c(a.f7257e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Z4.a> getComponents() {
        i b9 = Z4.a.b(e.class);
        b9.f1555c = LIBRARY_NAME;
        b9.d(h.b(Context.class));
        b9.f1556d = new r(21);
        Z4.a e9 = b9.e();
        i a2 = Z4.a.a(new Z4.p(InterfaceC1210a.class, e.class));
        a2.d(h.b(Context.class));
        a2.f1556d = new r(22);
        Z4.a e10 = a2.e();
        i a4 = Z4.a.a(new Z4.p(r5.b.class, e.class));
        a4.d(h.b(Context.class));
        a4.f1556d = new r(23);
        return Arrays.asList(e9, e10, a4.e(), P7.i.f(LIBRARY_NAME, "18.2.0"));
    }
}
