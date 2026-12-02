package j$.util;

import java.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class g1 implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Spliterator f12480a;

    public /* synthetic */ g1(Spliterator spliterator) {
        this.f12480a = spliterator;
    }

    public static /* synthetic */ i1 a(Spliterator spliterator) {
        if (spliterator == null) {
            return null;
        }
        return spliterator instanceof h1 ? ((h1) spliterator).f12482a : spliterator instanceof Spliterator.OfPrimitive ? d1.a((Spliterator.OfPrimitive) spliterator) : new g1(spliterator);
    }

    @Override // j$.util.i1
    public final /* synthetic */ int characteristics() {
        return this.f12480a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator spliterator = this.f12480a;
        if (obj instanceof g1) {
            obj = ((g1) obj).f12480a;
        }
        return spliterator.equals(obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long estimateSize() {
        return this.f12480a.estimateSize();
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12480a.forEachRemaining(consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f12480a.getComparator();
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f12480a.getExactSizeIfKnown();
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f12480a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12480a.hashCode();
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f12480a.tryAdvance(consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ i1 trySplit() {
        return a(this.f12480a.trySplit());
    }
}
