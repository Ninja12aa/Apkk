package B;

/* loaded from: classes.dex */
public final /* synthetic */ class y0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f319S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ E0 f320T;

    public /* synthetic */ y0(E0 e02, int i5) {
        this.f319S = i5;
        this.f320T = e02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f319S) {
            case 0:
                this.f320T.f86g.cancel(true);
                break;
            default:
                this.f320T.d();
                break;
        }
    }
}
