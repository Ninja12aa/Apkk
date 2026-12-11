package M;

import X2.AbstractC0329u;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2413S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ n f2414T;

    public /* synthetic */ i(n nVar, int i5) {
        this.f2413S = i5;
        this.f2414T = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2413S) {
            case 0:
                n nVar = this.f2414T;
                nVar.getClass();
                AbstractC0329u.d().execute(new i(nVar, 1));
                break;
            default:
                n nVar2 = this.f2414T;
                if (!nVar2.f2441n) {
                    nVar2.e();
                    break;
                }
                break;
        }
    }
}
