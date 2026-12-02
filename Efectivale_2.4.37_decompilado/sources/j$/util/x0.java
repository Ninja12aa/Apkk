package j$.util;

import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class x0 implements z0 {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfInt f12955a;

    public /* synthetic */ x0(Spliterator.OfInt ofInt) {
        this.f12955a = ofInt;
    }

    public static /* synthetic */ z0 a(Spliterator.OfInt ofInt) {
        if (ofInt == null) {
            return null;
        }
        return ofInt instanceof y0 ? ((y0) ofInt).f12959a : new x0(ofInt);
    }

    @Override // j$.util.i1
    public final /* synthetic */ int characteristics() {
        return this.f12955a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfInt ofInt = this.f12955a;
        if (obj instanceof x0) {
            obj = ((x0) obj).f12955a;
        }
        return ofInt.equals(obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long estimateSize() {
        return this.f12955a.estimateSize();
    }

    @Override // j$.util.f1
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f12955a.forEachRemaining((Spliterator.OfInt) obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12955a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // j$.util.z0
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f12955a.forEachRemaining(intConsumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f12955a.getComparator();
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f12955a.getExactSizeIfKnown();
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f12955a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12955a.hashCode();
    }

    @Override // j$.util.f1
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f12955a.tryAdvance((Spliterator.OfInt) obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f12955a.tryAdvance((Consumer<? super Integer>) consumer);
    }

    @Override // j$.util.z0
    public final /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return this.f12955a.tryAdvance(intConsumer);
    }

    @Override // j$.util.f1, j$.util.i1
    public final /* synthetic */ f1 trySplit() {
        return d1.a(this.f12955a.trySplit());
    }

    @Override // j$.util.i1
    public final /* synthetic */ i1 trySplit() {
        return g1.a(this.f12955a.trySplit());
    }

    @Override // j$.util.z0, j$.util.f1, j$.util.i1
    public final /* synthetic */ z0 trySplit() {
        return a(this.f12955a.trySplit());
    }
}
