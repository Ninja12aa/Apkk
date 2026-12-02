package B;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class A0 implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f78H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ A.h f79L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ C0024m f80M;

    public /* synthetic */ A0(A.h hVar, C0024m c0024m, int i6) {
        this.f78H = i6;
        this.f79L = hVar;
        this.f80M = c0024m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f78H) {
            case 0:
                this.f79L.k(this.f80M);
                return;
            default:
                this.f79L.k(this.f80M);
                return;
        }
    }
}
