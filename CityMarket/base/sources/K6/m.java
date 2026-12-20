package K6;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements P6.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P6.l f4218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P6.l f4219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P6.l f4220c;

    public m(P6.l lVar, P6.l lVar2, P6.l lVar3, P6.l lVar4) {
        this.f4218a = lVar;
        this.f4219b = lVar2;
        this.f4220c = lVar3;
    }

    @Override // P6.l
    public final Object a() {
        Object objA = this.f4218a.a();
        P6.u uVar = (P6.u) this.f4219b.a();
        s sVar = (s) this.f4220c;
        return new k((Context) objA, uVar, new r(sVar.f4224a, sVar.f4225b), new t());
    }
}
