package j$.util.stream;

/* loaded from: classes2.dex */
public final class e8 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f12613a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f12614b;

    public e8(Runnable runnable, Runnable runnable2) {
        this.f12613a = runnable;
        this.f12614b = runnable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f12613a.run();
            this.f12614b.run();
        } catch (Throwable th) {
            try {
                this.f12614b.run();
            } catch (Throwable th2) {
                try {
                    th.addSuppressed(th2);
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}
