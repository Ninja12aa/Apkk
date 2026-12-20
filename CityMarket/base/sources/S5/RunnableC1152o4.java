package S5;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: S5.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1152o4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f7477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f7478b;

    public RunnableC1152o4(R4 r10, AtomicReference atomicReference) {
        this.f7477a = atomicReference;
        Objects.requireNonNull(r10);
        this.f7478b = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f7477a;
        synchronized (atomicReference) {
            try {
                try {
                    C1178s3 c1178s3 = this.f7478b.f7124a;
                    atomicReference.set(Boolean.valueOf(c1178s3.f7578d.q(c1178s3.s().m(), C1198v2.f7745k0)));
                    this.f7477a.notify();
                } catch (Throwable th) {
                    this.f7477a.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
