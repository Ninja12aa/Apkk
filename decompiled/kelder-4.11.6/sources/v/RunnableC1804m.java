package v;

/* renamed from: v.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1804m implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12227S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C1805n f12228T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ String f12229U;

    public /* synthetic */ RunnableC1804m(C1805n c1805n, String str, int i5) {
        this.f12227S = i5;
        this.f12228T = c1805n;
        this.f12229U = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12227S) {
            case 0:
                this.f12228T.f12231b.onCameraAvailable(this.f12229U);
                break;
            default:
                this.f12228T.f12231b.onCameraUnavailable(this.f12229U);
                break;
        }
    }
}
