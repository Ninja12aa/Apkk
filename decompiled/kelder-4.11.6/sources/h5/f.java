package h5;

/* loaded from: classes.dex */
public final class f extends RuntimeException {

    /* renamed from: S, reason: collision with root package name */
    public final transient I4.k f9922S;

    public f(I4.k kVar) {
        this.f9922S = kVar;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return String.valueOf(this.f9922S);
    }
}
