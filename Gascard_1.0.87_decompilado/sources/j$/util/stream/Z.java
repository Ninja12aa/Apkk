package j$.util.stream;

import j$.util.Spliterator;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountedCompleter;

/* loaded from: classes2.dex */
public final class Z extends CountedCompleter {

    /* renamed from: a, reason: collision with root package name */
    public final N1 f11085a;

    /* renamed from: b, reason: collision with root package name */
    public Spliterator f11086b;

    /* renamed from: c, reason: collision with root package name */
    public final long f11087c;

    /* renamed from: d, reason: collision with root package name */
    public final ConcurrentHashMap f11088d;

    /* renamed from: e, reason: collision with root package name */
    public final Y f11089e;

    /* renamed from: f, reason: collision with root package name */
    public final Z f11090f;

    /* renamed from: g, reason: collision with root package name */
    public W0 f11091g;

    public Z(N1 n12, Spliterator spliterator, Y y2) {
        super(null);
        this.f11085a = n12;
        this.f11086b = spliterator;
        this.f11087c = AbstractC1246f.e(spliterator.estimateSize());
        this.f11088d = new ConcurrentHashMap(Math.max(16, AbstractC1246f.f11159g << 1), 0.75f, 1);
        this.f11089e = y2;
        this.f11090f = null;
    }

    public Z(Z z3, Spliterator spliterator, Z z4) {
        super(z3);
        this.f11085a = z3.f11085a;
        this.f11086b = spliterator;
        this.f11087c = z3.f11087c;
        this.f11088d = z3.f11088d;
        this.f11089e = z3.f11089e;
        this.f11090f = z4;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.f11086b;
        long j = this.f11087c;
        boolean z3 = false;
        Z z4 = this;
        while (spliterator.estimateSize() > j && (trySplit = spliterator.trySplit()) != null) {
            Z z6 = new Z(z4, trySplit, z4.f11090f);
            Z z7 = new Z(z4, spliterator, z6);
            z4.addToPendingCount(1);
            z7.addToPendingCount(1);
            z4.f11088d.put(z6, z7);
            if (z4.f11090f != null) {
                z6.addToPendingCount(1);
                if (z4.f11088d.replace(z4.f11090f, z4, z6)) {
                    z4.addToPendingCount(-1);
                } else {
                    z6.addToPendingCount(-1);
                }
            }
            if (z3) {
                spliterator = trySplit;
                z4 = z6;
                z6 = z7;
            } else {
                z4 = z7;
            }
            z3 = !z3;
            z6.fork();
        }
        if (z4.getPendingCount() > 0) {
            C1226b c1226b = new C1226b(2);
            N1 n12 = z4.f11085a;
            O0 I4 = n12.I(n12.t(spliterator), c1226b);
            z4.f11085a.M(spliterator, I4);
            z4.f11091g = I4.build();
            z4.f11086b = null;
        }
        z4.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        W0 w02 = this.f11091g;
        if (w02 != null) {
            w02.forEach(this.f11089e);
            this.f11091g = null;
        } else {
            Spliterator spliterator = this.f11086b;
            if (spliterator != null) {
                this.f11085a.M(spliterator, this.f11089e);
                this.f11086b = null;
            }
        }
        Z z3 = (Z) this.f11088d.remove(this);
        if (z3 != null) {
            z3.tryComplete();
        }
    }
}
