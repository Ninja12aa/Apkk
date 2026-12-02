package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.ForkJoinPool;

/* loaded from: classes2.dex */
public abstract class d extends CountedCompleter {

    /* renamed from: g, reason: collision with root package name */
    public static final int f12589g = ForkJoinPool.getCommonPoolParallelism() << 2;

    /* renamed from: a, reason: collision with root package name */
    public final u3 f12590a;

    /* renamed from: b, reason: collision with root package name */
    public j$.util.i1 f12591b;

    /* renamed from: c, reason: collision with root package name */
    public long f12592c;

    /* renamed from: d, reason: collision with root package name */
    public d f12593d;

    /* renamed from: e, reason: collision with root package name */
    public d f12594e;

    /* renamed from: f, reason: collision with root package name */
    public Object f12595f;

    public abstract Object a();

    public abstract d c(j$.util.i1 i1Var);

    public d(u3 u3Var, j$.util.i1 i1Var) {
        super(null);
        this.f12590a = u3Var;
        this.f12591b = i1Var;
        this.f12592c = 0L;
    }

    public d(d dVar, j$.util.i1 i1Var) {
        super(dVar);
        this.f12591b = i1Var;
        this.f12590a = dVar.f12590a;
        this.f12592c = dVar.f12592c;
    }

    public static long e(long j6) {
        long j7 = j6 / f12589g;
        if (j7 > 0) {
            return j7;
        }
        return 1L;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public Object getRawResult() {
        return this.f12595f;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final void setRawResult(Object obj) {
        if (obj != null) {
            throw new IllegalStateException();
        }
    }

    public void d(Object obj) {
        this.f12595f = obj;
    }

    public final boolean b() {
        return ((d) getCompleter()) == null;
    }

    @Override // java.util.concurrent.CountedCompleter
    public void compute() {
        j$.util.i1 trySplit;
        j$.util.i1 i1Var = this.f12591b;
        long estimateSize = i1Var.estimateSize();
        long j6 = this.f12592c;
        if (j6 == 0) {
            j6 = e(estimateSize);
            this.f12592c = j6;
        }
        boolean z6 = false;
        d dVar = this;
        while (estimateSize > j6 && (trySplit = i1Var.trySplit()) != null) {
            d c7 = dVar.c(trySplit);
            dVar.f12593d = c7;
            d c8 = dVar.c(i1Var);
            dVar.f12594e = c8;
            dVar.setPendingCount(1);
            if (z6) {
                i1Var = trySplit;
                dVar = c7;
                c7 = c8;
            } else {
                dVar = c8;
            }
            z6 = !z6;
            c7.fork();
            estimateSize = i1Var.estimateSize();
        }
        dVar.d(dVar.a());
        dVar.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public void onCompletion(CountedCompleter countedCompleter) {
        this.f12591b = null;
        this.f12594e = null;
        this.f12593d = null;
    }
}
