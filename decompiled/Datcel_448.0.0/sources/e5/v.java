package e5;

/* loaded from: classes.dex */
public final class v implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11659a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f11660b;

    public /* synthetic */ v(x xVar, int i9) {
        this.f11659a = i9;
        this.f11660b = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11659a) {
            case 0:
                x xVar = this.f11660b;
                if (!xVar.f11665b && !xVar.f11666c) {
                    s3.k kVar = xVar.f11673j;
                    if (kVar.N()) {
                        kVar.t("timed out on connect", null, new Object[0]);
                    }
                    ((p5.c) xVar.f11664a.f9451b).a();
                    break;
                }
                break;
            default:
                x xVar2 = this.f11660b;
                b5.m mVar = xVar2.f11664a;
                if (mVar != null) {
                    mVar.b0("0");
                    xVar2.e();
                    break;
                }
                break;
        }
    }
}
