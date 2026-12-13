package e5;

/* loaded from: classes.dex */
public final class w implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11661a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b5.m f11662b;

    public /* synthetic */ w(b5.m mVar, int i9) {
        this.f11661a = i9;
        this.f11662b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11661a) {
            case 0:
                b5.m mVar = this.f11662b;
                ((x) mVar.f9452c).f11671h.cancel(false);
                x xVar = (x) mVar.f9452c;
                xVar.f11665b = true;
                if (xVar.f11673j.N()) {
                    ((x) mVar.f9452c).f11673j.t("websocket opened", null, new Object[0]);
                }
                ((x) mVar.f9452c).e();
                break;
            default:
                b5.m mVar2 = this.f11662b;
                if (((x) mVar2.f9452c).f11673j.N()) {
                    ((x) mVar2.f9452c).f11673j.t("closed", null, new Object[0]);
                }
                x.a((x) mVar2.f9452c);
                break;
        }
    }
}
