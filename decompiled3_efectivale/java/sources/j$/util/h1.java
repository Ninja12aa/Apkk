package j$.util;

import java.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class h1 implements Spliterator {

    /* renamed from: a */
    public final /* synthetic */ i1 f12479a;

    public /* synthetic */ h1(i1 i1Var) {
        this.f12479a = i1Var;
    }

    public static /* synthetic */ Spliterator a(i1 i1Var) {
        if (i1Var == null) {
            return null;
        }
        return i1Var instanceof g1 ? ((g1) i1Var).f12477a : i1Var instanceof f1 ? e1.a((f1) i1Var) : new h1(i1Var);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f12479a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        i1 i1Var = this.f12479a;
        if (obj instanceof h1) {
            obj = ((h1) obj).f12479a;
        }
        return i1Var.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f12479a.estimateSize();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12479a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f12479a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f12479a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f12479a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12479a.hashCode();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f12479a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return a(this.f12479a.trySplit());
    }
}
