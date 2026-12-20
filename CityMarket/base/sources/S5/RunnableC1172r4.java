package S5;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: S5.r4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1172r4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f7550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ R4 f7553d;

    public RunnableC1172r4(R4 r10, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f7550a = atomicReference;
        this.f7551b = str2;
        this.f7552c = str3;
        Objects.requireNonNull(r10);
        this.f7553d = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H5 h5Q = this.f7553d.f7124a.q();
        h5Q.g();
        h5Q.h();
        E6 e6X = h5Q.x(false);
        h5Q.v(new RunnableC1173r5(h5Q, this.f7550a, null, this.f7551b, this.f7552c, e6X));
    }
}
