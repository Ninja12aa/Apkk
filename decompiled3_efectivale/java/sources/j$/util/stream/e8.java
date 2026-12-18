package j$.util.stream;

/* loaded from: classes2.dex */
public final class e8 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f12610a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f12611b;

    public e8(Runnable runnable, Runnable runnable2) {
        this.f12610a = runnable;
        this.f12611b = runnable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f12610a.run();
            this.f12611b.run();
        } catch (Throwable th) {
            try {
                this.f12611b.run();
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
