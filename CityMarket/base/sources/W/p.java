package W;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f8670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8672c;

    public /* synthetic */ p(s sVar, int i10, int i11) {
        this.f8670a = sVar;
        this.f8671b = i10;
        this.f8672c = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        s sVar = this.f8670a;
        int i10 = sVar.f8688i;
        int i11 = this.f8671b;
        boolean z11 = true;
        if (i10 != i11) {
            sVar.f8688i = i11;
            z10 = true;
        } else {
            z10 = false;
        }
        int i12 = sVar.f8687h;
        int i13 = this.f8672c;
        if (i12 != i13) {
            sVar.f8687h = i13;
        } else {
            z11 = z10;
        }
        if (z11) {
            sVar.f();
        }
    }
}
