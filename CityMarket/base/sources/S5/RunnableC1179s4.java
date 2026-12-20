package S5;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: S5.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1179s4 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f7601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7602b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7603c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f7604d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ R4 f7605e;

    public RunnableC1179s4(R4 r10, AtomicReference atomicReference, String str, String str2, String str3, boolean z10) {
        this.f7601a = atomicReference;
        this.f7602b = str2;
        this.f7603c = str3;
        this.f7604d = z10;
        Objects.requireNonNull(r10);
        this.f7605e = r10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        H5 h5Q = this.f7605e.f7124a.q();
        h5Q.g();
        h5Q.h();
        E6 e6X = h5Q.x(false);
        h5Q.v(new RunnableC1187t5(h5Q, this.f7601a, null, this.f7602b, this.f7603c, e6X, this.f7604d));
    }
}
