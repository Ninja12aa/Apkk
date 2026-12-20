package W5;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class L implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K f8917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Callable f8918b;

    public L(K k10, Callable callable) {
        this.f8917a = k10;
        this.f8918b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K k10 = this.f8917a;
        try {
            k10.n(this.f8918b.call());
        } catch (Exception e10) {
            k10.p(e10);
        } catch (Throwable th) {
            k10.p(new RuntimeException(th));
        }
    }
}
