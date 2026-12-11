package H;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1751S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.k f1752T;

    public /* synthetic */ i(int i5, androidx.concurrent.futures.k kVar) {
        this.f1751S = i5;
        this.f1752T = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1751S) {
            case 0:
                this.f1752T.b(null);
                break;
            default:
                this.f1752T.d(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
                break;
        }
    }
}
