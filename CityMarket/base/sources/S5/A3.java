package S5;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A3 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ U3 f6746d;

    public A3(U3 u10, String str, String str2, String str3) {
        this.f6743a = str;
        this.f6744b = str2;
        this.f6745c = str3;
        Objects.requireNonNull(u10);
        this.f6746d = u10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        U3 u10 = this.f6746d;
        u10.f7108e.W();
        com.google.android.gms.internal.measurement.G6 g10 = u10.f7108e.f7507c;
        p6.V(g10);
        return g10.l0(this.f6743a, this.f6744b, this.f6745c);
    }
}
