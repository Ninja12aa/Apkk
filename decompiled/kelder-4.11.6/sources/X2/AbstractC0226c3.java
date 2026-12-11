package X2;

import B.C0036y;
import android.content.Context;
import q.InterfaceC1685a;

/* renamed from: X2.c3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0226c3 {
    public static H.b a(Context context) {
        androidx.concurrent.futures.n nVar;
        kotlin.jvm.internal.l.f(context, "context");
        U.h hVar = U.h.f3123h;
        synchronized (hVar.f3124a) {
            nVar = hVar.f3126c;
            if (nVar == null) {
                nVar = K3.a(new A.f(10, hVar, new C0036y(context, hVar.f3125b)));
                hVar.f3126c = nVar;
            }
        }
        final U.e eVar = new U.e(context, 0);
        InterfaceC1685a interfaceC1685a = new InterfaceC1685a() { // from class: U.d
            @Override // q.InterfaceC1685a
            public final Object apply(Object obj) {
                return (h) e.this.invoke(obj);
            }
        };
        return H.l.j(nVar, new J3.c(18, interfaceC1685a), AbstractC0329u.a());
    }
}
