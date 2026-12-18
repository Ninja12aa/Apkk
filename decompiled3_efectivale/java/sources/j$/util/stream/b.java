package j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public abstract class b extends d {

    /* renamed from: h, reason: collision with root package name */
    public final AtomicReference f12549h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f12550i;

    public abstract Object h();

    public b(u3 u3Var, j$.util.i1 i1Var) {
        super(u3Var, i1Var);
        this.f12549h = new AtomicReference(null);
    }

    public b(b bVar, j$.util.i1 i1Var) {
        super(bVar, i1Var);
        this.f12549h = bVar.f12549h;
    }

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter
    public final void compute() {
        Object obj;
        j$.util.i1 trySplit;
        j$.util.i1 i1Var = this.f12588b;
        long estimateSize = i1Var.estimateSize();
        long j6 = this.f12589c;
        if (j6 == 0) {
            j6 = d.e(estimateSize);
            this.f12589c = j6;
        }
        AtomicReference atomicReference = this.f12549h;
        boolean z6 = false;
        b bVar = this;
        while (true) {
            obj = atomicReference.get();
            if (obj != null) {
                break;
            }
            boolean z7 = bVar.f12550i;
            if (!z7) {
                CountedCompleter<?> completer = bVar.getCompleter();
                while (true) {
                    b bVar2 = (b) ((d) completer);
                    if (z7 || bVar2 == null) {
                        break;
                    }
                    z7 = bVar2.f12550i;
                    completer = bVar2.getCompleter();
                }
            }
            if (z7) {
                obj = bVar.h();
                break;
            }
            if (estimateSize <= j6 || (trySplit = i1Var.trySplit()) == null) {
                break;
            }
            b bVar3 = (b) bVar.c(trySplit);
            bVar.f12590d = bVar3;
            b bVar4 = (b) bVar.c(i1Var);
            bVar.f12591e = bVar4;
            bVar.setPendingCount(1);
            if (z6) {
                i1Var = trySplit;
                bVar = bVar3;
                bVar3 = bVar4;
            } else {
                bVar = bVar4;
            }
            z6 = !z6;
            bVar3.fork();
            estimateSize = i1Var.estimateSize();
        }
        obj = bVar.a();
        bVar.d(obj);
        bVar.tryComplete();
    }

    @Override // j$.util.stream.d
    public final void d(Object obj) {
        if (!b()) {
            this.f12592f = obj;
        } else if (obj != null) {
            AtomicReference atomicReference = this.f12549h;
            while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
            }
        }
    }

    @Override // j$.util.stream.d, java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final Object getRawResult() {
        return i();
    }

    public final Object i() {
        if (b()) {
            Object obj = this.f12549h.get();
            return obj == null ? h() : obj;
        }
        return this.f12592f;
    }

    public void f() {
        this.f12550i = true;
    }

    public final void g() {
        b bVar = this;
        for (b bVar2 = (b) ((d) getCompleter()); bVar2 != null; bVar2 = (b) ((d) bVar2.getCompleter())) {
            if (bVar2.f12590d == bVar) {
                b bVar3 = (b) bVar2.f12591e;
                if (!bVar3.f12550i) {
                    bVar3.f();
                }
            }
            bVar = bVar2;
        }
    }
}
