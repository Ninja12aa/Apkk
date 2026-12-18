package j$.util;

import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class u0 implements w0 {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfDouble f12933a;

    public /* synthetic */ u0(Spliterator.OfDouble ofDouble) {
        this.f12933a = ofDouble;
    }

    public static /* synthetic */ w0 a(Spliterator.OfDouble ofDouble) {
        if (ofDouble == null) {
            return null;
        }
        return ofDouble instanceof v0 ? ((v0) ofDouble).f12943a : new u0(ofDouble);
    }

    @Override // j$.util.i1
    public final /* synthetic */ int characteristics() {
        return this.f12933a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfDouble ofDouble = this.f12933a;
        if (obj instanceof u0) {
            obj = ((u0) obj).f12933a;
        }
        return ofDouble.equals(obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long estimateSize() {
        return this.f12933a.estimateSize();
    }

    @Override // j$.util.f1
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f12933a.forEachRemaining((Spliterator.OfDouble) obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12933a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // j$.util.w0
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f12933a.forEachRemaining(doubleConsumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f12933a.getComparator();
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f12933a.getExactSizeIfKnown();
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f12933a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12933a.hashCode();
    }

    @Override // j$.util.f1
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f12933a.tryAdvance((Spliterator.OfDouble) obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f12933a.tryAdvance((Consumer<? super Double>) consumer);
    }

    @Override // j$.util.w0
    public final /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return this.f12933a.tryAdvance(doubleConsumer);
    }

    @Override // j$.util.f1, j$.util.i1
    public final /* synthetic */ f1 trySplit() {
        return d1.a(this.f12933a.trySplit());
    }

    @Override // j$.util.i1
    public final /* synthetic */ i1 trySplit() {
        return g1.a(this.f12933a.trySplit());
    }

    @Override // j$.util.w0, j$.util.f1, j$.util.i1
    public final /* synthetic */ w0 trySplit() {
        return a(this.f12933a.trySplit());
    }
}
