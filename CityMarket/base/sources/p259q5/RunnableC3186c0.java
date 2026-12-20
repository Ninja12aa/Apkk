package p259q5;

import java.util.Objects;

/* JADX INFO: renamed from: q5.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3186c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3188d0 f35076a;

    public RunnableC3186c0(C3188d0 c3188d0) {
        Objects.requireNonNull(c3188d0);
        this.f35076a = c3188d0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3190e0 c3190e0 = this.f35076a.f35080a;
        c3190e0.f35084f.d(c3190e0.f35084f.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
