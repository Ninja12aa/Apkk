package j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.t */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1350t implements InterfaceC1352v {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfDouble f11345a;

    public /* synthetic */ C1350t(Spliterator.OfDouble ofDouble) {
        this.f11345a = ofDouble;
    }

    public static /* synthetic */ InterfaceC1352v a(Spliterator.OfDouble ofDouble) {
        if (ofDouble == null) {
            return null;
        }
        return ofDouble instanceof C1351u ? ((C1351u) ofDouble).f11346a : new C1350t(ofDouble);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f11345a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfDouble ofDouble = this.f11345a;
        if (obj instanceof C1350t) {
            obj = ((C1350t) obj).f11345a;
        }
        return ofDouble.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f11345a.estimateSize();
    }

    @Override // j$.util.InterfaceC1352v, j$.util.E
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f11345a.forEachRemaining((Spliterator.OfDouble) obj);
    }

    @Override // j$.util.InterfaceC1352v, j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f11345a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // j$.util.InterfaceC1352v
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f11345a.forEachRemaining(doubleConsumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f11345a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f11345a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f11345a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f11345a.hashCode();
    }

    @Override // j$.util.E
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f11345a.tryAdvance((Spliterator.OfDouble) obj);
    }

    @Override // j$.util.InterfaceC1352v, j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f11345a.tryAdvance((Consumer<? super Double>) consumer);
    }

    @Override // j$.util.InterfaceC1352v
    public final /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return this.f11345a.tryAdvance(doubleConsumer);
    }

    @Override // j$.util.E, j$.util.Spliterator
    public final /* synthetic */ E trySplit() {
        return C.a(this.f11345a.trySplit());
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return F.a(this.f11345a.trySplit());
    }

    @Override // j$.util.InterfaceC1352v, j$.util.E, j$.util.Spliterator
    public final /* synthetic */ InterfaceC1352v trySplit() {
        return a(this.f11345a.trySplit());
    }
}
