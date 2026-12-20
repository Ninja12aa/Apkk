package p316te;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p061dd.a;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.d;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class P {
    @Nullable
    public static final Object a(long j10, @NotNull b<? super Unit> frame) throws Throwable {
        if (j10 <= 0) {
            return Unit.f31176a;
        }
        C3289l c3289l = new C3289l(a.b(frame), 1);
        c3289l.t();
        if (j10 < Long.MAX_VALUE) {
            b(c3289l.f36328e).P0(j10, c3289l);
        }
        Object objR = c3289l.r();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objR == coroutineSingletons) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objR == coroutineSingletons ? objR : Unit.f31176a;
    }

    @NotNull
    public static final O b(@NotNull CoroutineContext coroutineContext) {
        CoroutineContext.Element elementJ = coroutineContext.j(d.f31213f3);
        O o10 = elementJ instanceof O ? (O) elementJ : null;
        return o10 == null ? L.f36259a : o10;
    }
}
