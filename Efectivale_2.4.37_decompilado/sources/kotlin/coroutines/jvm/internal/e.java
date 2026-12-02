package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
