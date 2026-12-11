package g5;

import H0.o;
import R4.p;
import X2.B2;
import f5.InterfaceC1329e;
import kotlin.jvm.internal.y;

/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final o f9848a = new o("NULL", 1);

    public static /* synthetic */ InterfaceC1329e a(f fVar, d5.d dVar, int i5, e5.a aVar, int i6) {
        I4.k kVar = dVar;
        if ((i6 & 1) != 0) {
            kVar = I4.l.f2130S;
        }
        if ((i6 & 2) != 0) {
            i5 = -3;
        }
        if ((i6 & 4) != 0) {
            aVar = e5.a.f8747S;
        }
        return fVar.a(kVar, i5, aVar);
    }

    public static final Object b(I4.k kVar, Object obj, Object obj2, p pVar, I4.f frame) {
        Object invoke;
        Object n4 = h5.b.n(kVar, obj2);
        try {
            m mVar = new m(frame, kVar);
            if (pVar == null) {
                invoke = B2.c(pVar, obj, mVar);
            } else {
                y.b(2, pVar);
                invoke = pVar.invoke(obj, mVar);
            }
            h5.b.g(kVar, n4);
            if (invoke == J4.a.f2168S) {
                kotlin.jvm.internal.l.f(frame, "frame");
            }
            return invoke;
        } catch (Throwable th) {
            h5.b.g(kVar, n4);
            throw th;
        }
    }
}
