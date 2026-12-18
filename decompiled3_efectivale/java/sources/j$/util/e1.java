package j$.util;

import java.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class e1 implements Spliterator.OfPrimitive {

    /* renamed from: a */
    public final /* synthetic */ f1 f12453a;

    public /* synthetic */ e1(f1 f1Var) {
        this.f12453a = f1Var;
    }

    public static /* synthetic */ Spliterator.OfPrimitive a(f1 f1Var) {
        if (f1Var == null) {
            return null;
        }
        return f1Var instanceof d1 ? ((d1) f1Var).f12447a : f1Var instanceof w0 ? v0.a((w0) f1Var) : f1Var instanceof z0 ? y0.a((z0) f1Var) : f1Var instanceof c1 ? b1.a((c1) f1Var) : new e1(f1Var);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f12453a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        f1 f1Var = this.f12453a;
        if (obj instanceof e1) {
            obj = ((e1) obj).f12453a;
        }
        return f1Var.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f12453a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f12453a.forEachRemaining(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12453a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f12453a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f12453a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f12453a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12453a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f12453a.tryAdvance(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f12453a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return a(this.f12453a.trySplit());
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return h1.a(this.f12453a.trySplit());
    }
}
