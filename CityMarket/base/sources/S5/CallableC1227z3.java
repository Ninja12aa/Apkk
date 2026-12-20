package S5;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: S5.z3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC1227z3 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f7844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U3 f7845d;

    public CallableC1227z3(U3 u10, String str, String str2, String str3) {
        this.f7842a = str;
        this.f7843b = str2;
        this.f7844c = str3;
        Objects.requireNonNull(u10);
        this.f7845d = u10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        U3 u10 = this.f7845d;
        u10.f7108e.W();
        com.google.android.gms.internal.measurement.G6 g10 = u10.f7108e.f7507c;
        p6.V(g10);
        return g10.h0(this.f7842a, this.f7843b, this.f7844c);
    }
}
