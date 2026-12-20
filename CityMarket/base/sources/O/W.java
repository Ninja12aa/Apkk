package O;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Y f5312b;

    public /* synthetic */ W(Y y10, int i10) {
        this.f5311a = i10;
        this.f5312b = y10;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5311a) {
            case 0:
                Y y10 = this.f5312b;
                X x10 = y10.f5317c;
                if (x10 != null) {
                    y10.f5315a.i(x10);
                }
                break;
            default:
                Y y11 = this.f5312b;
                if (y11.f5317c == null) {
                    y11.f5317c = new X(y11, 0);
                }
                y11.f5315a.f(y11.f5317c);
                break;
        }
    }
}
