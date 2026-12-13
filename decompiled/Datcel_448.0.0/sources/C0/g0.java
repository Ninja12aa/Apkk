package C0;

import android.util.Pair;

/* loaded from: classes.dex */
public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f881a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j0 f882b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Pair f883c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ S0.B f884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ P0.g f885e;

    public /* synthetic */ g0(j0 j0Var, Pair pair, S0.B b9, P0.g gVar, int i9) {
        this.f881a = i9;
        this.f882b = j0Var;
        this.f883c = pair;
        this.f884d = b9;
        this.f885e = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f881a) {
            case 0:
                D0.f fVar = (D0.f) this.f882b.f922b.f957i;
                Pair pair = this.f883c;
                fVar.D(((Integer) pair.first).intValue(), (S0.J) pair.second, this.f884d, this.f885e);
                break;
            default:
                D0.f fVar2 = (D0.f) this.f882b.f922b.f957i;
                Pair pair2 = this.f883c;
                fVar2.d(((Integer) pair2.first).intValue(), (S0.J) pair2.second, this.f884d, this.f885e);
                break;
        }
    }
}
