package j$.util.stream;

/* loaded from: classes2.dex */
public final class a4 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f11110a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f11111b;

    public a4(Runnable runnable, Runnable runnable2) {
        this.f11110a = runnable;
        this.f11111b = runnable2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f11110a.run();
            this.f11111b.run();
        } catch (Throwable th) {
            try {
                this.f11111b.run();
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
