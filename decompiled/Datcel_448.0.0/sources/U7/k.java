package U7;

import V7.v;
import a.AbstractC0345a;
import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public static final v f6868a = new v("NULL", 0);

    public static /* synthetic */ T7.d a(i iVar, R7.e eVar, int i9, S7.a aVar, int i10) {
        z7.k kVar = eVar;
        if ((i10 & 1) != 0) {
            kVar = z7.l.f18074a;
        }
        if ((i10 & 2) != 0) {
            i9 = -3;
        }
        if ((i10 & 4) != 0) {
            aVar = S7.a.f6302a;
        }
        return iVar.C(kVar, i9, aVar);
    }

    public static final Object b(z7.k kVar, Object obj, Object obj2, I7.p pVar, InterfaceC1572f frame) {
        Object invoke;
        Object l = V7.a.l(kVar, obj2);
        try {
            r rVar = new r(frame, kVar);
            if (pVar == null) {
                invoke = AbstractC0345a.x(pVar, obj, rVar);
            } else {
                kotlin.jvm.internal.v.b(2, pVar);
                invoke = pVar.invoke(obj, rVar);
            }
            V7.a.f(kVar, l);
            if (invoke == A7.a.f168a) {
                kotlin.jvm.internal.k.f(frame, "frame");
            }
            return invoke;
        } catch (Throwable th) {
            V7.a.f(kVar, l);
            throw th;
        }
    }
}
