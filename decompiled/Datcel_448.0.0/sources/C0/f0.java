package C0;

import android.util.Pair;

/* loaded from: classes.dex */
public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f866a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f867b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pair f868c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ P0.g f869d;

    public /* synthetic */ f0(j0 j0Var, Pair pair, P0.g gVar, int i9) {
        this.f866a = i9;
        this.f867b = j0Var;
        this.f868c = pair;
        this.f869d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f866a) {
            case 0:
                D0.f fVar = (D0.f) this.f867b.f922b.f957i;
                Pair pair = this.f868c;
                int intValue = ((Integer) pair.first).intValue();
                S0.J j9 = (S0.J) pair.second;
                j9.getClass();
                fVar.v(intValue, j9, this.f869d);
                break;
            default:
                D0.f fVar2 = (D0.f) this.f867b.f922b.f957i;
                Pair pair2 = this.f868c;
                fVar2.u(((Integer) pair2.first).intValue(), (S0.J) pair2.second, this.f869d);
                break;
        }
    }
}
