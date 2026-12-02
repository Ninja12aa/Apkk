package io.sentry.android.replay.util;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final String f9731H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Runnable f9732L;

    public i(Runnable runnable, String str) {
        G5.i.f("taskName", str);
        G5.i.f("delegate", runnable);
        this.f9731H = str;
        this.f9732L = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f9732L.run();
    }
}
