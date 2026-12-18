package x5;

import kotlin.coroutines.CoroutineContext;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class y extends RuntimeException {

    /* renamed from: b, reason: collision with root package name */
    private final CoroutineContext f15505b;

    public y(CoroutineContext coroutineContext) {
        this.f15505b = coroutineContext;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f15505b.toString();
    }
}
