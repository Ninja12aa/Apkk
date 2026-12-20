package S5;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class T2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U2 f7092a;

    public T2(U2 u10, boolean z10) {
        Objects.requireNonNull(u10);
        this.f7092a = u10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7092a.f7105a.O();
    }
}
