package P;

import H.Y;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3355H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Y f3356L;

    public /* synthetic */ h(Y y2, int i6) {
        this.f3355H = i6;
        this.f3356L = y2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3355H) {
            case 0:
                this.f3356L.a();
                return;
            default:
                this.f3356L.b();
                return;
        }
    }
}
