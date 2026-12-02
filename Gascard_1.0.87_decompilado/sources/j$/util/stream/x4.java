package j$.util.stream;

import j$.util.InterfaceC1352v;
import j$.util.Spliterator;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public abstract class x4 implements Spliterator {

    /* renamed from: a, reason: collision with root package name */
    public final Spliterator f11329a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11330b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f11331c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11332d;

    /* renamed from: e, reason: collision with root package name */
    public int f11333e;

    public abstract Spliterator b(Spliterator spliterator);

    @Override // j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return -1L;
    }

    public x4(Spliterator spliterator, boolean z3) {
        this.f11332d = true;
        this.f11329a = spliterator;
        this.f11330b = z3;
        this.f11331c = new AtomicBoolean();
    }

    public x4(Spliterator spliterator, x4 x4Var) {
        this.f11332d = true;
        this.f11329a = spliterator;
        this.f11330b = x4Var.f11330b;
        this.f11331c = x4Var.f11331c;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f11329a.estimateSize();
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f11329a.characteristics() & (-16449);
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        return this.f11329a.getComparator();
    }

    @Override // j$.util.Spliterator
    public Spliterator trySplit() {
        Spliterator trySplit = this.f11330b ? null : this.f11329a.trySplit();
        if (trySplit != null) {
            return b(trySplit);
        }
        return null;
    }

    public final boolean a() {
        return (this.f11333e == 0 && this.f11331c.get()) ? false : true;
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.y trySplit() {
        return (j$.util.y) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.B trySplit() {
        return (j$.util.B) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ j$.util.E trySplit() {
        return (j$.util.E) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC1352v trySplit() {
        return (InterfaceC1352v) trySplit();
    }
}
