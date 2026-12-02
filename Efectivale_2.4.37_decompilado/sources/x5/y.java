package x5;

import kotlin.coroutines.CoroutineContext;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class y extends RuntimeException {

    /* renamed from: b, reason: collision with root package name */
    private final CoroutineContext f15519b;

    public y(CoroutineContext coroutineContext) {
        this.f15519b = coroutineContext;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f15519b.toString();
    }
}
