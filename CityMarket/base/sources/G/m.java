package G;

import kotlin.Result;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p395ye.C3391d;

/* JADX INFO: compiled from: Mutexes.kt */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    public static final CoroutineSingletons a(Ce.d dVar, p077ed.i frame) {
        Object objC = p061dd.a.c(k.f2346a, dVar, frame);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objC != coroutineSingletons) {
            p045cd.b bVarB = p061dd.a.b(frame);
            Unit unit = Unit.f31176a;
            Result.a aVar = Result.f10350b;
            bVarB.resumeWith(unit);
        }
        Intrinsics.checkNotNullParameter(frame, "frame");
        return coroutineSingletons;
    }

    @NotNull
    public static final void b(@NotNull C0627e c0627e, @NotNull C3391d scope, @NotNull Function2 block) {
        Intrinsics.checkNotNullParameter(c0627e, "<this>");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(block, "block");
        C3279g.e(scope, null, CoroutineStart.UNDISPATCHED, new l(c0627e, block, null), 1);
    }
}
