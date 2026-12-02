package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;

/* renamed from: j$.util.stream.a0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1222a0 extends CountedCompleter {

    /* renamed from: a, reason: collision with root package name */
    public Spliterator f11101a;

    /* renamed from: b, reason: collision with root package name */
    public final D2 f11102b;

    /* renamed from: c, reason: collision with root package name */
    public final N1 f11103c;

    /* renamed from: d, reason: collision with root package name */
    public long f11104d;

    public C1222a0(N1 n12, Spliterator spliterator, D2 d22) {
        super(null);
        this.f11102b = d22;
        this.f11103c = n12;
        this.f11101a = spliterator;
        this.f11104d = 0L;
    }

    public C1222a0(C1222a0 c1222a0, Spliterator spliterator) {
        super(c1222a0);
        this.f11101a = spliterator;
        this.f11102b = c1222a0.f11102b;
        this.f11104d = c1222a0.f11104d;
        this.f11103c = c1222a0.f11103c;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.f11101a;
        long estimateSize = spliterator.estimateSize();
        long j = this.f11104d;
        if (j == 0) {
            j = AbstractC1246f.e(estimateSize);
            this.f11104d = j;
        }
        boolean I4 = EnumC1324u3.SHORT_CIRCUIT.I(((AbstractC1231c) this.f11103c).f11123m);
        D2 d22 = this.f11102b;
        boolean z3 = false;
        C1222a0 c1222a0 = this;
        while (true) {
            if (I4 && d22.h()) {
                break;
            }
            if (estimateSize <= j || (trySplit = spliterator.trySplit()) == null) {
                break;
            }
            C1222a0 c1222a02 = new C1222a0(c1222a0, trySplit);
            c1222a0.addToPendingCount(1);
            if (z3) {
                spliterator = trySplit;
            } else {
                C1222a0 c1222a03 = c1222a0;
                c1222a0 = c1222a02;
                c1222a02 = c1222a03;
            }
            z3 = !z3;
            c1222a0.fork();
            c1222a0 = c1222a02;
            estimateSize = spliterator.estimateSize();
        }
        c1222a0.f11103c.o(spliterator, d22);
        c1222a0.f11101a = null;
        c1222a0.propagateCompletion();
    }
}
