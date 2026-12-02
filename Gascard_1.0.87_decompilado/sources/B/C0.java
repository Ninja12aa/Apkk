package B;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class C0 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f97H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ H0 f98L;

    public /* synthetic */ C0(H0 h0, int i6) {
        this.f97H = i6;
        this.f98L = h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f97H) {
            case 0:
                this.f98L.f130e.cancel(true);
                return;
            default:
                this.f98L.b();
                return;
        }
    }
}
