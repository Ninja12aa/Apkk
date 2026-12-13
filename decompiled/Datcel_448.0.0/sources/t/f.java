package t;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16084a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f16085b;

    public /* synthetic */ f(o oVar, int i9) {
        this.f16084a = i9;
        this.f16085b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16084a) {
            case 0:
                v vVar = this.f16085b.f16095l0;
                if (vVar.f16102c == null) {
                    vVar.f16102c = new s();
                }
                vVar.f16102c.getClass();
                break;
            case 1:
                this.f16085b.f16095l0.f16118u = false;
                break;
            default:
                v vVar2 = this.f16085b.f16095l0;
                if (vVar2.f16102c == null) {
                    vVar2.f16102c = new s();
                }
                vVar2.f16102c.S();
                break;
        }
    }

    public f(o oVar, r rVar) {
        this.f16084a = 2;
        this.f16085b = oVar;
    }
}
