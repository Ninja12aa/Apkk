package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class e {
    public static final Continuation a(Continuation continuation) {
        s5.h.f(continuation, "completion");
        return continuation;
    }

    public static final void b(Continuation continuation) {
        s5.h.f(continuation, "frame");
    }

    public static final void c(Continuation continuation) {
        s5.h.f(continuation, "frame");
    }
}
