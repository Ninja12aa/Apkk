package Rc;

/* JADX INFO: compiled from: ScheduledDirectPeriodicTask.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends a implements Runnable {
    public h(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f6542b = Thread.currentThread();
        try {
            this.f6541a.run();
            this.f6542b = null;
        } catch (Throwable th) {
            this.f6542b = null;
            lazySet(a.f6539c);
            Vc.a.b(th);
        }
    }
}
