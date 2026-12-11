package N0;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2515S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ e f2516T;

    public /* synthetic */ b(e eVar, int i5) {
        this.f2515S = i5;
        this.f2516T = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2515S) {
            case 0:
                this.f2516T.f();
                break;
            default:
                this.f2516T.k();
                break;
        }
    }
}
