package j$.util;

import java.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class d1 implements f1 {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfPrimitive f12450a;

    public /* synthetic */ d1(Spliterator.OfPrimitive ofPrimitive) {
        this.f12450a = ofPrimitive;
    }

    public static /* synthetic */ f1 a(Spliterator.OfPrimitive ofPrimitive) {
        if (ofPrimitive == null) {
            return null;
        }
        return ofPrimitive instanceof e1 ? ((e1) ofPrimitive).f12456a : ofPrimitive instanceof Spliterator.OfDouble ? u0.a((Spliterator.OfDouble) ofPrimitive) : ofPrimitive instanceof Spliterator.OfInt ? x0.a((Spliterator.OfInt) ofPrimitive) : ofPrimitive instanceof Spliterator.OfLong ? a1.a((Spliterator.OfLong) ofPrimitive) : new d1(ofPrimitive);
    }

    @Override // j$.util.i1
    public final /* synthetic */ int characteristics() {
        return this.f12450a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfPrimitive ofPrimitive = this.f12450a;
        if (obj instanceof d1) {
            obj = ((d1) obj).f12450a;
        }
        return ofPrimitive.equals(obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long estimateSize() {
        return this.f12450a.estimateSize();
    }

    @Override // j$.util.f1
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f12450a.forEachRemaining((Spliterator.OfPrimitive) obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12450a.forEachRemaining(consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f12450a.getComparator();
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f12450a.getExactSizeIfKnown();
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f12450a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12450a.hashCode();
    }

    @Override // j$.util.f1
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f12450a.tryAdvance((Spliterator.OfPrimitive) obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f12450a.tryAdvance(consumer);
    }

    @Override // j$.util.f1, j$.util.i1
    public final /* synthetic */ f1 trySplit() {
        return a(this.f12450a.trySplit());
    }

    @Override // j$.util.i1
    public final /* synthetic */ i1 trySplit() {
        return g1.a(this.f12450a.trySplit());
    }
}
