package S5;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I3 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U3 f6913a;

    public I3(U3 u10, C c10, String str) {
        Objects.requireNonNull(u10);
        this.f6913a = u10;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        U3 u10 = this.f6913a;
        u10.f7108e.W();
        X4 x10 = u10.f7108e.f7512h;
        p6.V(x10);
        x10.g();
        throw new IllegalStateException("Unexpected call on client side");
    }
}
