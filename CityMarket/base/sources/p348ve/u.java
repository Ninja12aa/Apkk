package p348ve;

import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p061dd.a;
import p077ed.c;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3289l;
import p316te.InterfaceC3301r0;

/* JADX INFO: compiled from: Produce.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object a(@NotNull w wVar, @NotNull Function0 function0, @NotNull c cVar) {
        s frame;
        if (cVar instanceof s) {
            frame = (s) cVar;
            int i10 = frame.f36778d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                frame.f36778d = i10 - Integer.MIN_VALUE;
            } else {
                frame = new s(cVar);
            }
        } else {
            frame = new s(cVar);
        }
        Object obj = frame.f36777c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = frame.f36778d;
        try {
            if (i11 == 0) {
                q.b(obj);
                if (frame.getF36282c().j(InterfaceC3301r0.f36340i3) != wVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                frame.f36775a = wVar;
                frame.f36776b = function0;
                frame.f36778d = 1;
                C3289l c3289l = new C3289l(a.b(frame), 1);
                c3289l.t();
                wVar.t(new t(c3289l));
                Object objR = c3289l.r();
                if (objR == coroutineSingletons) {
                    Intrinsics.checkNotNullParameter(frame, "frame");
                }
                if (objR == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function0 = frame.f36776b;
                q.b(obj);
            }
            function0.invoke();
            return Unit.f31176a;
        } catch (Throwable th) {
            function0.invoke();
            throw th;
        }
    }
}
