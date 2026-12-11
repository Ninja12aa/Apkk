package M;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2415S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ m f2416T;

    public /* synthetic */ j(m mVar, int i5) {
        this.f2415S = i5;
        this.f2416T = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2415S) {
            case 0:
                this.f2416T.a();
                break;
            case 1:
                this.f2416T.b();
                break;
            default:
                m mVar = this.f2416T;
                o oVar = mVar.f2428r;
                if (oVar != null) {
                    oVar.d();
                }
                if (mVar.f2427q == null) {
                    mVar.f2426p.c();
                    break;
                }
                break;
        }
    }
}
