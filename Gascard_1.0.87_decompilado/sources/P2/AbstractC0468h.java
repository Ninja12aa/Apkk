package P2;

import kotlin.jvm.functions.Function2;
import x5.AbstractC1901a;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0468h {
    public static v5.e a(v5.e eVar) {
        AbstractC1903c abstractC1903c;
        v5.e eVar2;
        G5.i.f("<this>", eVar);
        if (eVar instanceof AbstractC1903c) {
            abstractC1903c = (AbstractC1903c) eVar;
        } else {
            abstractC1903c = null;
        }
        if (abstractC1903c != null && (eVar = abstractC1903c.f14083M) == null) {
            v5.g gVar = (v5.g) abstractC1903c.getContext().c(v5.f.f13849H);
            if (gVar != null) {
                eVar2 = new U5.g((P5.r) gVar, abstractC1903c);
            } else {
                eVar2 = abstractC1903c;
            }
            abstractC1903c.f14083M = eVar2;
            return eVar2;
        }
        return eVar;
    }

    public static Object b(Function2 function2, Object obj, v5.e eVar) {
        AbstractC1901a abstractC1903c;
        G5.i.f("<this>", function2);
        v5.j context = eVar.getContext();
        if (context == v5.k.f13850H) {
            abstractC1903c = new AbstractC1901a(eVar);
            if (eVar.getContext() != v5.k.f13850H) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
            }
        } else {
            abstractC1903c = new AbstractC1903c(eVar, context);
        }
        G5.t.b(2, function2);
        return function2.invoke(obj, abstractC1903c);
    }
}
