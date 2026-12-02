package j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class w implements y {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfInt f11347a;

    public /* synthetic */ w(Spliterator.OfInt ofInt) {
        this.f11347a = ofInt;
    }

    public static /* synthetic */ y a(Spliterator.OfInt ofInt) {
        if (ofInt == null) {
            return null;
        }
        return ofInt instanceof x ? ((x) ofInt).f11348a : new w(ofInt);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f11347a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfInt ofInt = this.f11347a;
        if (obj instanceof w) {
            obj = ((w) obj).f11347a;
        }
        return ofInt.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f11347a.estimateSize();
    }

    @Override // j$.util.y, j$.util.E
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f11347a.forEachRemaining((Spliterator.OfInt) obj);
    }

    @Override // j$.util.y, j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f11347a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // j$.util.y
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f11347a.forEachRemaining(intConsumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f11347a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f11347a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f11347a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f11347a.hashCode();
    }

    @Override // j$.util.E
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f11347a.tryAdvance((Spliterator.OfInt) obj);
    }

    @Override // j$.util.y, j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f11347a.tryAdvance((Consumer<? super Integer>) consumer);
    }

    @Override // j$.util.y
    public final /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return this.f11347a.tryAdvance(intConsumer);
    }

    @Override // j$.util.E, j$.util.Spliterator
    public final /* synthetic */ E trySplit() {
        return C.a(this.f11347a.trySplit());
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return F.a(this.f11347a.trySplit());
    }

    @Override // j$.util.y, j$.util.E, j$.util.Spliterator
    public final /* synthetic */ y trySplit() {
        return a(this.f11347a.trySplit());
    }
}
