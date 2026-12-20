package p316te;

import J5.w5;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Timeout.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class V0 {
    public static final <U, T extends U> Object a(T0<U, ? super T> t10, Function2<? super G, ? super b<? super T>, ? extends Object> function2) {
        J.f(t10, true, new C3270b0(P.b(t10.f38126d.getF36282c()).w(t10.f36269e, t10, t10.f36282c)));
        return w5.f(t10, false, t10, function2);
    }

    @Nullable
    public static final Object b(long j10, @NotNull Function2 function2, @NotNull c frame) {
        if (j10 <= 0) {
            throw new S0("Timed out immediately");
        }
        Object objA = a(new T0(j10, frame), function2);
        if (objA == CoroutineSingletons.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, te.T0] */
    @Nullable
    public static final Object c(long j10, @NotNull Function2 function2, @NotNull c cVar) {
        U0 frame;
        I i10;
        if (cVar instanceof U0) {
            frame = (U0) cVar;
            int i11 = frame.f36274d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                frame.f36274d = i11 - Integer.MIN_VALUE;
            } else {
                frame = new U0(cVar);
            }
        } else {
            frame = new U0(cVar);
        }
        Object obj = frame.f36273c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = frame.f36274d;
        if (i12 == 0) {
            q.b(obj);
            if (j10 <= 0) {
                return null;
            }
            I i13 = new I();
            try {
                frame.f36271a = function2;
                frame.f36272b = i13;
                frame.f36274d = 1;
                ?? t10 = new T0(j10, frame);
                i13.f31220a = t10;
                Object objA = a(t10, function2);
                if (objA == coroutineSingletons) {
                    try {
                        Intrinsics.checkNotNullParameter(frame, "frame");
                    } catch (S0 e10) {
                        e = e10;
                        i10 = i13;
                        if (e.f36267a == i10.f31220a) {
                            return null;
                        }
                        throw e;
                    }
                }
                return objA == coroutineSingletons ? coroutineSingletons : objA;
            } catch (S0 e11) {
                e = e11;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = frame.f36272b;
            try {
                q.b(obj);
                return obj;
            } catch (S0 e12) {
                e = e12;
            }
        }
        if (e.f36267a == i10.f31220a) {
            return null;
        }
        throw e;
    }
}
