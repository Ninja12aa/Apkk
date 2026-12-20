package W1;

import N1.C;
import androidx.annotation.NonNull;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: StartWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f8769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N1.u f8770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WorkerParameters.a f8771c;

    public p(@NonNull C c10, @NonNull N1.u uVar, WorkerParameters.a aVar) {
        this.f8769a = c10;
        this.f8770b = uVar;
        this.f8771c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8769a.f4886f.h(this.f8770b, this.f8771c);
    }
}
