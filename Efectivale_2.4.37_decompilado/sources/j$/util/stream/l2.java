package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.function.BinaryOperator;
import java.util.function.LongFunction;

/* loaded from: classes2.dex */
public class l2 extends d {

    /* renamed from: h, reason: collision with root package name */
    public final u3 f12704h;

    /* renamed from: i, reason: collision with root package name */
    public final LongFunction f12705i;

    /* renamed from: j, reason: collision with root package name */
    public final BinaryOperator f12706j;

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        d dVar = this.f12593d;
        if (dVar != null) {
            this.f12595f = (e2) this.f12706j.apply((e2) ((l2) dVar).f12595f, (e2) ((l2) this.f12594e).f12595f);
        }
        super.onCompletion(countedCompleter);
    }

    public l2(u3 u3Var, j$.util.i1 i1Var, LongFunction longFunction, BinaryOperator binaryOperator) {
        super(u3Var, i1Var);
        this.f12704h = u3Var;
        this.f12705i = longFunction;
        this.f12706j = binaryOperator;
    }

    public l2(l2 l2Var, j$.util.i1 i1Var) {
        super(l2Var, i1Var);
        this.f12704h = l2Var.f12704h;
        this.f12705i = l2Var.f12705i;
        this.f12706j = l2Var.f12706j;
    }

    @Override // j$.util.stream.d
    public d c(j$.util.i1 i1Var) {
        return new l2(this, i1Var);
    }

    @Override // j$.util.stream.d
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final e2 a() {
        w1 w1Var = (w1) this.f12705i.apply(this.f12704h.l0(this.f12591b));
        this.f12704h.E0(this.f12591b, w1Var);
        return w1Var.build();
    }
}
