package r3;

/* loaded from: classes.dex */
public final class V extends AbstractC1707k implements Runnable {

    /* renamed from: Z, reason: collision with root package name */
    public final Runnable f11640Z;

    public V(Runnable runnable) {
        runnable.getClass();
        this.f11640Z = runnable;
    }

    @Override // r3.r
    public final String k() {
        return "task=[" + this.f11640Z + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f11640Z.run();
        } catch (Throwable th) {
            n(th);
            throw th;
        }
    }
}
