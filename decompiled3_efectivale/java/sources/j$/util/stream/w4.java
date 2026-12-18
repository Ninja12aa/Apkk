package j$.util.stream;

import java.util.concurrent.CountedCompleter;

/* loaded from: classes2.dex */
public final class w4 extends d {

    /* renamed from: h, reason: collision with root package name */
    public final u3 f12867h;

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        d dVar = this.f12590d;
        if (dVar != null) {
            p4 p4Var = (p4) ((w4) dVar).f12592f;
            p4Var.i((p4) ((w4) this.f12591e).f12592f);
            this.f12592f = p4Var;
        }
        super.onCompletion(countedCompleter);
    }

    public w4(u3 u3Var, u3 u3Var2, j$.util.i1 i1Var) {
        super(u3Var2, i1Var);
        this.f12867h = u3Var;
    }

    public w4(w4 w4Var, j$.util.i1 i1Var) {
        super(w4Var, i1Var);
        this.f12867h = w4Var.f12867h;
    }

    @Override // j$.util.stream.d
    public final d c(j$.util.i1 i1Var) {
        return new w4(this, i1Var);
    }

    @Override // j$.util.stream.d
    public final Object a() {
        u3 u3Var = this.f12587a;
        p4 D0 = this.f12867h.D0();
        u3Var.E0(this.f12588b, D0);
        return D0;
    }
}
