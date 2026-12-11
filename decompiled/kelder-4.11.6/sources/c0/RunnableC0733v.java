package c0;

/* renamed from: c0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0733v implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6472S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0724m f6473T;

    public /* synthetic */ RunnableC0733v(InterfaceC0724m interfaceC0724m, int i5) {
        this.f6472S = i5;
        this.f6473T = interfaceC0724m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6472S) {
            case 0:
                this.f6473T.k();
                break;
            default:
                this.f6473T.getClass();
                break;
        }
    }
}
