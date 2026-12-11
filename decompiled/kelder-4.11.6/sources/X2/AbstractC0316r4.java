package X2;

import c5.AbstractC0767v;
import c5.C0762p;

/* renamed from: X2.r4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0316r4 {
    public static final Object a(h5.r rVar, h5.r rVar2, R4.p pVar) {
        Object c0762p;
        Object I5;
        try {
            kotlin.jvm.internal.y.b(2, pVar);
            c0762p = pVar.invoke(rVar2, rVar);
        } catch (c5.A e6) {
            Throwable th = e6.f6559S;
            rVar.H(new C0762p(th, false));
            throw th;
        } catch (Throwable th2) {
            c0762p = new C0762p(th2, false);
        }
        J4.a aVar = J4.a.f2168S;
        if (c0762p == aVar || (I5 = rVar.I(c0762p)) == AbstractC0767v.f6644e) {
            return aVar;
        }
        rVar.W();
        if (I5 instanceof C0762p) {
            throw ((C0762p) I5).f6631a;
        }
        return AbstractC0767v.q(I5);
    }
}
