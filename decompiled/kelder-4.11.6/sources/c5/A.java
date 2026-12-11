package c5;

/* loaded from: classes.dex */
public final class A extends Exception {

    /* renamed from: S, reason: collision with root package name */
    public final Throwable f6559S;

    public A(Throwable th, r rVar, I4.k kVar) {
        super("Coroutine dispatcher " + rVar + " threw an exception, context = " + kVar, th);
        this.f6559S = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f6559S;
    }
}
