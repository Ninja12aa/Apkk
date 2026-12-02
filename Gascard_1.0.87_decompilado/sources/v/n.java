package v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13669H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ o f13670L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ String f13671M;

    public /* synthetic */ n(o oVar, String str, int i6) {
        this.f13669H = i6;
        this.f13670L = oVar;
        this.f13671M = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13669H) {
            case 0:
                this.f13670L.f13673b.onCameraAvailable(this.f13671M);
                return;
            default:
                this.f13670L.f13673b.onCameraUnavailable(this.f13671M);
                return;
        }
    }
}
