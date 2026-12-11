package B;

/* loaded from: classes.dex */
public final /* synthetic */ class w0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f294S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ D0 f295T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ C0026n f296U;

    public /* synthetic */ w0(D0 d02, C0026n c0026n, int i5) {
        this.f294S = i5;
        this.f295T = d02;
        this.f296U = c0026n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f294S) {
            case 0:
                this.f295T.c(this.f296U);
                break;
            default:
                this.f295T.c(this.f296U);
                break;
        }
    }
}
