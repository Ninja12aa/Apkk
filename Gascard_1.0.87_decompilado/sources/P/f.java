package P;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3351H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ k f3352L;

    public /* synthetic */ f(k kVar, int i6) {
        this.f3351H = i6;
        this.f3352L = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3351H) {
            case 0:
                this.f3352L.a();
                return;
            case 1:
                this.f3352L.b();
                return;
            default:
                k kVar = this.f3352L;
                m mVar = kVar.f3368r;
                if (mVar != null) {
                    mVar.c();
                }
                if (kVar.f3367q == null) {
                    a0.i iVar = kVar.f3366p;
                    iVar.f5387d = true;
                    a0.m mVar2 = iVar.f5385b;
                    if (mVar2 != null && mVar2.f5390L.cancel(true)) {
                        iVar.f5384a = null;
                        iVar.f5385b = null;
                        iVar.f5386c = null;
                    }
                }
                kVar.f3367q = null;
                return;
        }
    }
}
