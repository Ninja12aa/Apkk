package W;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s.a f8669b;

    public /* synthetic */ o(s.a aVar, int i10) {
        this.f8668a = i10;
        this.f8669b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8668a) {
            case 0:
                this.f8669b.a();
                break;
            default:
                this.f8669b.b();
                break;
        }
    }
}
