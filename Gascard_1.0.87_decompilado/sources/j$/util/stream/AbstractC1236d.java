package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: j$.util.stream.d, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC1236d extends AbstractC1246f {

    /* renamed from: h, reason: collision with root package name */
    public final AtomicReference f11135h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f11136i;

    public abstract Object h();

    public AbstractC1236d(N1 n12, Spliterator spliterator) {
        super(n12, spliterator);
        this.f11135h = new AtomicReference(null);
    }

    public AbstractC1236d(AbstractC1236d abstractC1236d, Spliterator spliterator) {
        super(abstractC1236d, spliterator);
        this.f11135h = abstractC1236d.f11135h;
    }

    @Override // j$.util.stream.AbstractC1246f, java.util.concurrent.CountedCompleter
    public final void compute() {
        Object obj;
        Spliterator trySplit;
        Spliterator spliterator = this.f11161b;
        long estimateSize = spliterator.estimateSize();
        long j = this.f11162c;
        if (j == 0) {
            j = AbstractC1246f.e(estimateSize);
            this.f11162c = j;
        }
        AtomicReference atomicReference = this.f11135h;
        boolean z3 = false;
        AbstractC1236d abstractC1236d = this;
        while (true) {
            obj = atomicReference.get();
            if (obj != null) {
                break;
            }
            boolean z4 = abstractC1236d.f11136i;
            if (!z4) {
                CountedCompleter<?> completer = abstractC1236d.getCompleter();
                while (true) {
                    AbstractC1236d abstractC1236d2 = (AbstractC1236d) ((AbstractC1246f) completer);
                    if (z4 || abstractC1236d2 == null) {
                        break;
                    }
                    z4 = abstractC1236d2.f11136i;
                    completer = abstractC1236d2.getCompleter();
                }
            }
            if (z4) {
                obj = abstractC1236d.h();
                break;
            }
            if (estimateSize <= j || (trySplit = spliterator.trySplit()) == null) {
                break;
            }
            AbstractC1236d abstractC1236d3 = (AbstractC1236d) abstractC1236d.c(trySplit);
            abstractC1236d.f11163d = abstractC1236d3;
            AbstractC1236d abstractC1236d4 = (AbstractC1236d) abstractC1236d.c(spliterator);
            abstractC1236d.f11164e = abstractC1236d4;
            abstractC1236d.setPendingCount(1);
            if (z3) {
                spliterator = trySplit;
                abstractC1236d = abstractC1236d3;
                abstractC1236d3 = abstractC1236d4;
            } else {
                abstractC1236d = abstractC1236d4;
            }
            z3 = !z3;
            abstractC1236d3.fork();
            estimateSize = spliterator.estimateSize();
        }
        obj = abstractC1236d.a();
        abstractC1236d.d(obj);
        abstractC1236d.tryComplete();
    }

    @Override // j$.util.stream.AbstractC1246f
    public final void d(Object obj) {
        if (!b()) {
            this.f11165f = obj;
        } else if (obj != null) {
            AtomicReference atomicReference = this.f11135h;
            while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
            }
        }
    }

    @Override // j$.util.stream.AbstractC1246f, java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final Object getRawResult() {
        return i();
    }

    public final Object i() {
        if (b()) {
            Object obj = this.f11135h.get();
            return obj == null ? h() : obj;
        }
        return this.f11165f;
    }

    public void f() {
        this.f11136i = true;
    }

    public final void g() {
        AbstractC1236d abstractC1236d = this;
        for (AbstractC1236d abstractC1236d2 = (AbstractC1236d) ((AbstractC1246f) getCompleter()); abstractC1236d2 != null; abstractC1236d2 = (AbstractC1236d) ((AbstractC1246f) abstractC1236d2.getCompleter())) {
            if (abstractC1236d2.f11163d == abstractC1236d) {
                AbstractC1236d abstractC1236d3 = (AbstractC1236d) abstractC1236d2.f11164e;
                if (!abstractC1236d3.f11136i) {
                    abstractC1236d3.f();
                }
            }
            abstractC1236d = abstractC1236d2;
        }
    }
}
