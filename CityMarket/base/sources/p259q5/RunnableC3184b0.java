package p259q5;

import java.util.Objects;

/* JADX INFO: renamed from: q5.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3184b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3190e0 f35067b;

    public RunnableC3184b0(C3190e0 c3190e0, int i10) {
        this.f35066a = i10;
        Objects.requireNonNull(c3190e0);
        this.f35067b = c3190e0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35067b.b(this.f35066a);
    }
}
