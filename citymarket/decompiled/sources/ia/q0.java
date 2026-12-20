package ia;

/* loaded from: classes3.dex */
final class q0 extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    private final r9.g f29419a;

    public q0(r9.g gVar) {
        this.f29419a = gVar;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.f29419a.toString();
    }
}
