package P5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B extends Exception {

    /* renamed from: H, reason: collision with root package name */
    public final Throwable f3748H;

    public B(Throwable th, r rVar, v5.j jVar) {
        super("Coroutine dispatcher " + rVar + " threw an exception, context = " + jVar, th);
        this.f3748H = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f3748H;
    }
}
