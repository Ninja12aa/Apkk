package j$.util.stream;

import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public abstract class y8 implements j$.util.i1 {

    /* renamed from: a, reason: collision with root package name */
    public final j$.util.i1 f12891a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f12892b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12893c;

    /* renamed from: d, reason: collision with root package name */
    public int f12894d;

    public abstract j$.util.i1 b(j$.util.i1 i1Var);

    @Override // j$.util.i1
    public final long getExactSizeIfKnown() {
        return -1L;
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return j$.util.c.e(this, i6);
    }

    @Override // j$.util.i1
    public void forEachRemaining(Consumer consumer) {
        do {
        } while (tryAdvance(consumer));
    }

    public y8(j$.util.i1 i1Var) {
        this.f12893c = true;
        this.f12891a = i1Var;
        this.f12892b = new AtomicBoolean();
    }

    public y8(j$.util.i1 i1Var, y8 y8Var) {
        this.f12893c = true;
        this.f12891a = i1Var;
        y8Var.getClass();
        this.f12892b = y8Var.f12892b;
    }

    @Override // j$.util.i1
    public final long estimateSize() {
        return this.f12891a.estimateSize();
    }

    @Override // j$.util.i1
    public final int characteristics() {
        return this.f12891a.characteristics() & (-16449);
    }

    @Override // j$.util.i1
    public final Comparator getComparator() {
        return this.f12891a.getComparator();
    }

    @Override // j$.util.i1
    public j$.util.i1 trySplit() {
        j$.util.i1 trySplit = this.f12891a.trySplit();
        if (trySplit != null) {
            return b(trySplit);
        }
        return null;
    }

    public final boolean a() {
        return (this.f12894d == 0 && this.f12892b.get()) ? false : true;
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
    public /* bridge */ /* synthetic */ j$.util.f1 trySplit() {
        return (j$.util.f1) trySplit();
    }

    @Override // j$.util.i1
    public /* bridge */ /* synthetic */ j$.util.w0 trySplit() {
        return (j$.util.w0) trySplit();
    }
}
