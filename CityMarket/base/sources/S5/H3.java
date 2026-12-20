package S5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f6894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U3 f6896c;

    public H3(U3 u10, C c10, String str) {
        this.f6894a = c10;
        this.f6895b = str;
        Objects.requireNonNull(u10);
        this.f6896c = u10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        U3 u10 = this.f6896c;
        u10.f7108e.W();
        u10.f7108e.h(this.f6894a, this.f6895b);
    }
}
