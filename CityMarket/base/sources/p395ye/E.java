package p395ye;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.a;
import p045cd.c;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.A;
import p316te.O0;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C f38071a = new C("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f38072b = new a(3);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final c f38073c = new c(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final A f38074d = new A(1);

    public static final void a(@NotNull CoroutineContext coroutineContext, @Nullable Object obj) {
        if (obj == f38071a) {
            return;
        }
        if (!(obj instanceof H)) {
            Object objQ0 = coroutineContext.q0(null, f38073c);
            Intrinsics.d(objQ0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((O0) objQ0).i0(obj);
            return;
        }
        H h10 = (H) obj;
        O0<Object>[] o0Arr = h10.f38079c;
        int length = o0Arr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            O0<Object> o10 = o0Arr[length];
            Intrinsics.c(o10);
            o10.i0(h10.f38078b[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }

    @NotNull
    public static final Object b(@NotNull CoroutineContext coroutineContext) {
        Object objQ0 = coroutineContext.q0(0, f38072b);
        Intrinsics.c(objQ0);
        return objQ0;
    }

    @Nullable
    public static final Object c(@NotNull CoroutineContext coroutineContext, @Nullable Object obj) {
        if (obj == null) {
            obj = b(coroutineContext);
        }
        if (obj == 0) {
            return f38071a;
        }
        return obj instanceof Integer ? coroutineContext.q0(new H(coroutineContext, ((Number) obj).intValue()), f38074d) : ((O0) obj).G0(coroutineContext);
    }
}
