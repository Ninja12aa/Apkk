package j$.util.stream;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;

/* loaded from: classes2.dex */
public abstract class i3 implements j$.util.i1 {

    /* renamed from: a, reason: collision with root package name */
    public e2 f12652a;

    /* renamed from: b, reason: collision with root package name */
    public int f12653b;

    /* renamed from: c, reason: collision with root package name */
    public j$.util.i1 f12654c;

    /* renamed from: d, reason: collision with root package name */
    public j$.util.i1 f12655d;

    /* renamed from: e, reason: collision with root package name */
    public Deque f12656e;

    @Override // j$.util.i1
    public final int characteristics() {
        return 64;
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return j$.util.c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public i3(e2 e2Var) {
        this.f12652a = e2Var;
    }

    public final Deque b() {
        ArrayDeque arrayDeque = new ArrayDeque(8);
        int o6 = this.f12652a.o();
        while (true) {
            o6--;
            if (o6 < this.f12653b) {
                return arrayDeque;
            }
            arrayDeque.addFirst(this.f12652a.a(o6));
        }
    }

    public static e2 a(Deque deque) {
        while (true) {
            ArrayDeque arrayDeque = (ArrayDeque) deque;
            e2 e2Var = (e2) arrayDeque.pollFirst();
            if (e2Var == null) {
                return null;
            }
            if (e2Var.o() != 0) {
                for (int o6 = e2Var.o() - 1; o6 >= 0; o6--) {
                    arrayDeque.addFirst(e2Var.a(o6));
                }
            } else if (e2Var.count() > 0) {
                return e2Var;
            }
        }
    }

    public final boolean c() {
        if (this.f12652a == null) {
            return false;
        }
        if (this.f12655d != null) {
            return true;
        }
        j$.util.i1 i1Var = this.f12654c;
        if (i1Var == null) {
            Deque b7 = b();
            this.f12656e = b7;
            e2 a7 = a(b7);
            if (a7 != null) {
                this.f12655d = a7.spliterator();
                return true;
            }
            this.f12652a = null;
            return false;
        }
        this.f12655d = i1Var;
        return true;
    }

    @Override // j$.util.i1
    public final j$.util.i1 trySplit() {
        e2 e2Var = this.f12652a;
        if (e2Var == null || this.f12655d != null) {
            return null;
        }
        j$.util.i1 i1Var = this.f12654c;
        if (i1Var != null) {
            return i1Var.trySplit();
        }
        if (this.f12653b < e2Var.o() - 1) {
            e2 e2Var2 = this.f12652a;
            int i6 = this.f12653b;
            this.f12653b = i6 + 1;
            return e2Var2.a(i6).spliterator();
        }
        e2 a7 = this.f12652a.a(this.f12653b);
        this.f12652a = a7;
        if (a7.o() == 0) {
            j$.util.i1 spliterator = this.f12652a.spliterator();
            this.f12654c = spliterator;
            return spliterator.trySplit();
        }
        e2 e2Var3 = this.f12652a;
        this.f12653b = 1;
        return e2Var3.a(0).spliterator();
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        long j6 = 0;
        if (this.f12652a == null) {
            return 0L;
        }
        j$.util.i1 i1Var = this.f12654c;
        if (i1Var != null) {
            return i1Var.estimateSize();
        }
        for (int i6 = this.f12653b; i6 < this.f12652a.o(); i6++) {
            j6 += this.f12652a.a(i6).count();
        }
        return j6;
    }

    @Override // j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.f1 trySplit() {
        return (j$.util.f1) trySplit();
    }

    @Override // j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.z0 trySplit() {
        return (j$.util.z0) trySplit();
    }

    @Override // j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.c1 trySplit() {
        return (j$.util.c1) trySplit();
    }

    @Override // j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.w0 trySplit() {
        return (j$.util.w0) trySplit();
    }
}
