package C;

/* loaded from: classes.dex */
public final /* synthetic */ class s implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f471S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ t f472T;

    public /* synthetic */ s(t tVar, int i5) {
        this.f471S = i5;
        this.f472T = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f471S) {
            case 0:
                t tVar = this.f472T;
                tVar.f476V = null;
                tVar.c();
                break;
            default:
                this.f472T.c();
                break;
        }
    }
}
