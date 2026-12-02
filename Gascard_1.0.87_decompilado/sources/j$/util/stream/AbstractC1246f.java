package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.concurrent.ForkJoinPool;

/* renamed from: j$.util.stream.f, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1246f extends CountedCompleter {

    /* renamed from: g, reason: collision with root package name */
    public static final int f11159g = ForkJoinPool.getCommonPoolParallelism() << 2;

    /* renamed from: a, reason: collision with root package name */
    public final N1 f11160a;

    /* renamed from: b, reason: collision with root package name */
    public Spliterator f11161b;

    /* renamed from: c, reason: collision with root package name */
    public long f11162c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC1246f f11163d;

    /* renamed from: e, reason: collision with root package name */
    public AbstractC1246f f11164e;

    /* renamed from: f, reason: collision with root package name */
    public Object f11165f;

    public abstract Object a();

    public abstract AbstractC1246f c(Spliterator spliterator);

    public AbstractC1246f(N1 n12, Spliterator spliterator) {
        super(null);
        this.f11160a = n12;
        this.f11161b = spliterator;
        this.f11162c = 0L;
    }

    public AbstractC1246f(AbstractC1246f abstractC1246f, Spliterator spliterator) {
        super(abstractC1246f);
        this.f11161b = spliterator;
        this.f11160a = abstractC1246f.f11160a;
        this.f11162c = abstractC1246f.f11162c;
    }

    public static long e(long j) {
        long j6 = j / f11159g;
        if (j6 > 0) {
            return j6;
        }
        return 1L;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public Object getRawResult() {
        return this.f11165f;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final void setRawResult(Object obj) {
        if (obj != null) {
            throw new IllegalStateException();
        }
    }

    public void d(Object obj) {
        this.f11165f = obj;
    }

    public final boolean b() {
        return ((AbstractC1246f) getCompleter()) == null;
    }

    @Override // java.util.concurrent.CountedCompleter
    public void compute() {
        Spliterator trySplit;
        Spliterator spliterator = this.f11161b;
        long estimateSize = spliterator.estimateSize();
        long j = this.f11162c;
        if (j == 0) {
            j = e(estimateSize);
            this.f11162c = j;
        }
        boolean z3 = false;
        AbstractC1246f abstractC1246f = this;
        while (estimateSize > j && (trySplit = spliterator.trySplit()) != null) {
            AbstractC1246f c6 = abstractC1246f.c(trySplit);
            abstractC1246f.f11163d = c6;
            AbstractC1246f c7 = abstractC1246f.c(spliterator);
            abstractC1246f.f11164e = c7;
            abstractC1246f.setPendingCount(1);
            if (z3) {
                spliterator = trySplit;
                abstractC1246f = c6;
                c6 = c7;
            } else {
                abstractC1246f = c7;
            }
            z3 = !z3;
            c6.fork();
            estimateSize = spliterator.estimateSize();
        }
        abstractC1246f.d(abstractC1246f.a());
        abstractC1246f.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public void onCompletion(CountedCompleter countedCompleter) {
        this.f11161b = null;
        this.f11164e = null;
        this.f11163d = null;
    }
}
