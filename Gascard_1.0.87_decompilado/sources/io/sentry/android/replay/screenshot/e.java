package io.sentry.android.replay.screenshot;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9653H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ k f9654L;

    public /* synthetic */ e(k kVar, int i6) {
        this.f9653H = i6;
        this.f9654L = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9653H) {
            case 0:
                k kVar = this.f9654L;
                if (!kVar.f9687h.isRecycled()) {
                    synchronized (kVar.f9687h) {
                        if (!kVar.f9687h.isRecycled()) {
                            kVar.f9687h.recycle();
                        }
                    }
                }
                kVar.f9689k.close();
                return;
            default:
                k kVar2 = this.f9654L;
                try {
                    kVar2.f9680a.onScreenshotRecorded(kVar2.f9687h);
                    return;
                } finally {
                    kVar2.h();
                }
        }
    }
}
