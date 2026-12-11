package M;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ n f2417S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f2418T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ int f2419U;

    public /* synthetic */ k(n nVar, int i5, int i6) {
        this.f2417S = nVar;
        this.f2418T = i5;
        this.f2419U = i6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        n nVar = this.f2417S;
        int i5 = nVar.f2437i;
        int i6 = this.f2418T;
        boolean z6 = true;
        if (i5 != i6) {
            nVar.f2437i = i6;
            z2 = true;
        } else {
            z2 = false;
        }
        int i7 = nVar.f2436h;
        int i8 = this.f2419U;
        if (i7 != i8) {
            nVar.f2436h = i8;
        } else {
            z6 = z2;
        }
        if (z6) {
            nVar.f();
        }
    }
}
