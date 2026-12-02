package io.sentry.android.core;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1125m implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9323H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ G f9324L;

    public /* synthetic */ RunnableC1125m(G g6, int i6) {
        this.f9323H = i6;
        this.f9324L = g6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9323H) {
            case 0:
                ((C1126n) this.f9324L).flush(5000L);
                return;
            default:
                ((C1128p) this.f9324L).flush(5000L);
                return;
        }
    }
}
