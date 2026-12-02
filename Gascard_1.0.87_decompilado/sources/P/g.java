package P;

import O2.O0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3353H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ l f3354L;

    public /* synthetic */ g(l lVar, int i6) {
        this.f3353H = i6;
        this.f3354L = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3353H) {
            case 0:
                O0.d().execute(new g(this.f3354L, 1));
                return;
            default:
                l lVar = this.f3354L;
                if (!lVar.f3381n) {
                    lVar.d();
                    return;
                }
                return;
        }
    }
}
