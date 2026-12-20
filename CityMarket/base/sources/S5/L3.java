package S5;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L3 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3 f6976b;

    public L3(U3 u10, String str) {
        this.f6975a = str;
        Objects.requireNonNull(u10);
        this.f6976b = u10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        U3 u10 = this.f6976b;
        u10.f7108e.W();
        com.google.android.gms.internal.measurement.G6 g10 = u10.f7108e.f7507c;
        p6.V(g10);
        return g10.g0(this.f6975a);
    }
}
