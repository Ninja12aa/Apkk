package v6;

/* loaded from: classes.dex */
public final class j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f17189b;

    public /* synthetic */ j(k kVar, int i9) {
        this.f17188a = i9;
        this.f17189b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17188a) {
            case 0:
                ((m) this.f17189b.f17191b).u();
                break;
            default:
                ((m) this.f17189b.f17191b).f17209y.t();
                break;
        }
    }
}
