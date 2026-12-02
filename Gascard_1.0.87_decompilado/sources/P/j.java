package P;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ l f3362H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ int f3363L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ int f3364M;

    public /* synthetic */ j(l lVar, int i6, int i7) {
        this.f3362H = lVar;
        this.f3363L = i6;
        this.f3364M = i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        l lVar = this.f3362H;
        int i6 = lVar.f3377i;
        int i7 = this.f3363L;
        boolean z4 = true;
        if (i6 != i7) {
            lVar.f3377i = i7;
            z3 = true;
        } else {
            z3 = false;
        }
        int i8 = lVar.f3376h;
        int i9 = this.f3364M;
        if (i8 != i9) {
            lVar.f3376h = i9;
        } else {
            z4 = z3;
        }
        if (z4) {
            lVar.e();
        }
    }
}
