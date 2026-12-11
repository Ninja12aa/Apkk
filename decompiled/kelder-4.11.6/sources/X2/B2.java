package X2;

import c5.AbstractC0747a;

/* loaded from: classes.dex */
public abstract class B2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static I4.f a(R4.p pVar, AbstractC0747a abstractC0747a, AbstractC0747a abstractC0747a2) {
        kotlin.jvm.internal.l.f(pVar, "<this>");
        if (pVar instanceof K4.a) {
            return ((K4.a) pVar).create(abstractC0747a, abstractC0747a2);
        }
        I4.l lVar = I4.l.f2130S;
        I4.k kVar = abstractC0747a2.f6588U;
        return kVar == lVar ? new J4.b(pVar, abstractC0747a2, abstractC0747a) : new J4.c(abstractC0747a2, kVar, pVar, abstractC0747a);
    }

    public static I4.f b(I4.f fVar) {
        I4.f intercepted;
        kotlin.jvm.internal.l.f(fVar, "<this>");
        K4.c cVar = fVar instanceof K4.c ? (K4.c) fVar : null;
        return (cVar == null || (intercepted = cVar.intercepted()) == null) ? fVar : intercepted;
    }

    public static Object c(R4.p pVar, Object obj, I4.f fVar) {
        kotlin.jvm.internal.l.f(pVar, "<this>");
        I4.k context = fVar.getContext();
        Object dVar = context == I4.l.f2130S ? new J4.d(fVar) : new J4.e(fVar, context);
        kotlin.jvm.internal.y.b(2, pVar);
        return pVar.invoke(obj, dVar);
    }
}
