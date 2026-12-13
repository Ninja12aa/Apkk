package y0;

/* renamed from: y0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC1507b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17672a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D2.n f17673b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17674c;

    public /* synthetic */ RunnableC1507b(D2.n nVar, Object obj, int i9) {
        this.f17672a = i9;
        this.f17673b = nVar;
        this.f17674c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17672a) {
            case 0:
                D2.n nVar = this.f17673b;
                if (nVar.f1414a == 0) {
                    nVar.n(this.f17674c);
                    break;
                }
                break;
            default:
                D2.n nVar2 = this.f17673b;
                int i9 = nVar2.f1414a - 1;
                nVar2.f1414a = i9;
                if (i9 == 0) {
                    nVar2.n(this.f17674c);
                    break;
                }
                break;
        }
    }
}
