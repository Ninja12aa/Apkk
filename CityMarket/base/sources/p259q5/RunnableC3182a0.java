package p259q5;

import java.util.Objects;

/* JADX INFO: renamed from: q5.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3182a0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3190e0 f35059a;

    public RunnableC3182a0(C3190e0 c3190e0) {
        Objects.requireNonNull(c3190e0);
        this.f35059a = c3190e0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35059a.a();
    }
}
