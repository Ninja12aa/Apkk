package j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class C implements E {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfPrimitive f10766a;

    public /* synthetic */ C(Spliterator.OfPrimitive ofPrimitive) {
        this.f10766a = ofPrimitive;
    }

    public static /* synthetic */ E a(Spliterator.OfPrimitive ofPrimitive) {
        if (ofPrimitive == null) {
            return null;
        }
        return ofPrimitive instanceof D ? ((D) ofPrimitive).f10767a : ofPrimitive instanceof Spliterator.OfDouble ? C1350t.a((Spliterator.OfDouble) ofPrimitive) : ofPrimitive instanceof Spliterator.OfInt ? w.a((Spliterator.OfInt) ofPrimitive) : ofPrimitive instanceof Spliterator.OfLong ? z.a((Spliterator.OfLong) ofPrimitive) : new C(ofPrimitive);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f10766a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfPrimitive ofPrimitive = this.f10766a;
        if (obj instanceof C) {
            obj = ((C) obj).f10766a;
        }
        return ofPrimitive.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f10766a.estimateSize();
    }

    @Override // j$.util.E
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f10766a.forEachRemaining((Spliterator.OfPrimitive) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f10766a.forEachRemaining(consumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f10766a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f10766a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f10766a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f10766a.hashCode();
    }

    @Override // j$.util.E
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f10766a.tryAdvance((Spliterator.OfPrimitive) obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f10766a.tryAdvance(consumer);
    }

    @Override // j$.util.E, j$.util.Spliterator
    public final /* synthetic */ E trySplit() {
        return a(this.f10766a.trySplit());
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return F.a(this.f10766a.trySplit());
    }
}
