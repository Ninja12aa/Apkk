package p316te;

import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p045cd.b;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p395ye.C3395h;
import p395ye.E;

/* JADX INFO: compiled from: DispatchedTask.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class V {
    public static final boolean a(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final void b(@NotNull C3289l c3289l, @NotNull b bVar, boolean z10) {
        Object objF;
        Object obj = C3289l.f36325g.get(c3289l);
        Throwable thE = c3289l.e(obj);
        if (thE != null) {
            Result.a aVar = Result.f10350b;
            objF = q.a(thE);
        } else {
            Result.a aVar2 = Result.f10350b;
            objF = c3289l.f(obj);
        }
        if (!z10) {
            bVar.resumeWith(objF);
            return;
        }
        Intrinsics.d(bVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C3395h c3395h = (C3395h) bVar;
        b<T> bVar2 = c3395h.f38090e;
        CoroutineContext f36282c = bVar2.getF37585b();
        Object objC = E.c(f36282c, c3395h.f38092g);
        X0<?> x0C = objC != E.f38071a ? B.c(bVar2, f36282c, objC) : null;
        try {
            bVar2.resumeWith(objF);
            Unit unit = Unit.f31176a;
        } finally {
            if (x0C == null || x0C.u0()) {
                E.a(f36282c, objC);
            }
        }
    }
}
