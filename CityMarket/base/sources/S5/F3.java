package S5;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class F3 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E6 f6871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U3 f6872b;

    public F3(U3 u10, E6 e10) {
        this.f6871a = e10;
        Objects.requireNonNull(u10);
        this.f6872b = u10;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        U3 u10 = this.f6872b;
        u10.f7108e.W();
        return new C1140n(u10.f7108e.q0(this.f6871a.f6838a));
    }
}
