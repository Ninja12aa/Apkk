package Gc;

/* JADX INFO: compiled from: RunnableDisposable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends c<Runnable> {
    public d(Runnable runnable) {
        super(runnable);
    }

    @Override // Gc.c
    public final void a(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RunnableDisposable(disposed=");
        sb2.append(get() == null);
        sb2.append(", ");
        sb2.append(get());
        sb2.append(")");
        return sb2.toString();
    }
}
