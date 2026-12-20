package S5;

import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: S5.v4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1200v4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f7785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ R4 f7786b;

    public RunnableC1200v4(R4 r10, AtomicReference atomicReference) {
        this.f7785a = atomicReference;
        Objects.requireNonNull(r10);
        this.f7786b = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f7785a;
        synchronized (atomicReference) {
            try {
                try {
                    C1178s3 c1178s3 = this.f7786b.f7124a;
                    C1133m c1133m = c1178s3.f7578d;
                    String strM = c1178s3.s().m();
                    C1191u2 c1191u2 = C1198v2.f7748l0;
                    c1133m.getClass();
                    atomicReference.set(TextUtils.isEmpty(strM) ? (String) c1191u2.a(null) : (String) c1191u2.a(c1133m.f7439d.a(strM, c1191u2.f7642a)));
                    this.f7785a.notify();
                } catch (Throwable th) {
                    this.f7785a.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
