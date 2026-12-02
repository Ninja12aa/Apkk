package T5;

import G5.t;
import P2.AbstractC0468h;
import kotlin.jvm.functions.Function2;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final U3.f f4281a = new U3.f("NULL", 2);

    public static S5.d a(S5.c cVar, Q5.c cVar2, int i6, R5.a aVar, int i7) {
        v5.j jVar = cVar2;
        if ((i7 & 1) != 0) {
            jVar = v5.k.f13850H;
        }
        if ((i7 & 2) != 0) {
            i6 = -3;
        }
        if ((i7 & 4) != 0) {
            aVar = R5.a.SUSPEND;
        }
        R5.a aVar2 = cVar.f4276M;
        int i8 = cVar.f4275L;
        v5.j jVar2 = cVar.f4274H;
        v5.j H6 = jVar.H(jVar2);
        if (aVar == R5.a.SUSPEND) {
            if (i8 != -3) {
                if (i6 != -3) {
                    if (i8 != -2) {
                        if (i6 != -2) {
                            i6 += i8;
                            if (i6 < 0) {
                                i6 = Integer.MAX_VALUE;
                            }
                        }
                    }
                }
                i6 = i8;
            }
            aVar = aVar2;
        }
        if (G5.i.a(H6, jVar2) && i6 == i8 && aVar == aVar2) {
            return cVar;
        }
        return new S5.c(cVar.f4089X, H6, i6, aVar);
    }

    public static final Object b(v5.j jVar, Object obj, Object obj2, Function2 function2, v5.e eVar) {
        Object invoke;
        Object m6 = U5.b.m(jVar, obj2);
        try {
            o oVar = new o(eVar, jVar);
            if (function2 == null) {
                invoke = AbstractC0468h.b(function2, obj, oVar);
            } else {
                t.b(2, function2);
                invoke = function2.invoke(obj, oVar);
            }
            U5.b.g(jVar, m6);
            if (invoke == EnumC1877a.COROUTINE_SUSPENDED) {
                G5.i.f("frame", eVar);
            }
            return invoke;
        } catch (Throwable th) {
            U5.b.g(jVar, m6);
            throw th;
        }
    }
}
