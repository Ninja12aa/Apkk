package j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class z implements B {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfLong f11349a;

    public /* synthetic */ z(Spliterator.OfLong ofLong) {
        this.f11349a = ofLong;
    }

    public static /* synthetic */ B a(Spliterator.OfLong ofLong) {
        if (ofLong == null) {
            return null;
        }
        return ofLong instanceof A ? ((A) ofLong).f10765a : new z(ofLong);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f11349a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfLong ofLong = this.f11349a;
        if (obj instanceof z) {
            obj = ((z) obj).f11349a;
        }
        return ofLong.equals(obj);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f11349a.estimateSize();
    }

    @Override // j$.util.B, j$.util.E
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f11349a.forEachRemaining((Spliterator.OfLong) obj);
    }

    @Override // j$.util.B, j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f11349a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // j$.util.B
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f11349a.forEachRemaining(longConsumer);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f11349a.getComparator();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f11349a.getExactSizeIfKnown();
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f11349a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f11349a.hashCode();
    }

    @Override // j$.util.E
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f11349a.tryAdvance((Spliterator.OfLong) obj);
    }

    @Override // j$.util.B, j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f11349a.tryAdvance((Consumer<? super Long>) consumer);
    }

    @Override // j$.util.B
    public final /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return this.f11349a.tryAdvance(longConsumer);
    }

    @Override // j$.util.B, j$.util.E, j$.util.Spliterator
    public final /* synthetic */ B trySplit() {
        return a(this.f11349a.trySplit());
    }

    @Override // j$.util.E, j$.util.Spliterator
    public final /* synthetic */ E trySplit() {
        return C.a(this.f11349a.trySplit());
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return F.a(this.f11349a.trySplit());
    }
}
