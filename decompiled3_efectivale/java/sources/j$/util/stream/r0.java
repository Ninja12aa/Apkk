package j$.util.stream;

import java.util.concurrent.CountedCompleter;

/* loaded from: classes2.dex */
public final class r0 extends CountedCompleter {

    /* renamed from: a, reason: collision with root package name */
    public j$.util.i1 f12781a;

    /* renamed from: b, reason: collision with root package name */
    public final k5 f12782b;

    /* renamed from: c, reason: collision with root package name */
    public final u3 f12783c;

    /* renamed from: d, reason: collision with root package name */
    public long f12784d;

    public r0(u3 u3Var, j$.util.i1 i1Var, k5 k5Var) {
        super(null);
        this.f12782b = k5Var;
        this.f12783c = u3Var;
        this.f12781a = i1Var;
        this.f12784d = 0L;
    }

    public r0(r0 r0Var, j$.util.i1 i1Var) {
        super(r0Var);
        this.f12781a = i1Var;
        this.f12782b = r0Var.f12782b;
        this.f12784d = r0Var.f12784d;
        this.f12783c = r0Var.f12783c;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        j$.util.i1 trySplit;
        j$.util.i1 i1Var = this.f12781a;
        long estimateSize = i1Var.estimateSize();
        long j6 = this.f12784d;
        if (j6 == 0) {
            j6 = d.e(estimateSize);
            this.f12784d = j6;
        }
        boolean k6 = z6.SHORT_CIRCUIT.k(((a) this.f12783c).f12532m);
        k5 k5Var = this.f12782b;
        boolean z6 = false;
        r0 r0Var = this;
        while (true) {
            if (k6 && k5Var.e()) {
                break;
            }
            if (estimateSize <= j6 || (trySplit = i1Var.trySplit()) == null) {
                break;
            }
            r0 r0Var2 = new r0(r0Var, trySplit);
            r0Var.addToPendingCount(1);
            if (z6) {
                i1Var = trySplit;
            } else {
                r0 r0Var3 = r0Var;
                r0Var = r0Var2;
                r0Var2 = r0Var3;
            }
            z6 = !z6;
            r0Var.fork();
            r0Var = r0Var2;
            estimateSize = i1Var.estimateSize();
        }
        r0Var.f12783c.g0(i1Var, k5Var);
        r0Var.f12781a = null;
        r0Var.propagateCompletion();
    }
}
