package W;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f8674b;

    public /* synthetic */ q(s sVar, int i10) {
        this.f8673a = i10;
        this.f8674b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8673a) {
            case 0:
                s sVar = this.f8674b;
                sVar.getClass();
                androidx.camera.core.impl.utils.executor.a.d().execute(new q(sVar, 1));
                break;
            default:
                s sVar2 = this.f8674b;
                if (!sVar2.f8693n) {
                    sVar2.e();
                }
                break;
        }
    }
}
