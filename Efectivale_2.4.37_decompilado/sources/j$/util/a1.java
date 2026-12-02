package j$.util;

import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class a1 implements c1 {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfLong f12370a;

    public /* synthetic */ a1(Spliterator.OfLong ofLong) {
        this.f12370a = ofLong;
    }

    public static /* synthetic */ c1 a(Spliterator.OfLong ofLong) {
        if (ofLong == null) {
            return null;
        }
        return ofLong instanceof b1 ? ((b1) ofLong).f12371a : new a1(ofLong);
    }

    @Override // j$.util.i1
    public final /* synthetic */ int characteristics() {
        return this.f12370a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfLong ofLong = this.f12370a;
        if (obj instanceof a1) {
            obj = ((a1) obj).f12370a;
        }
        return ofLong.equals(obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long estimateSize() {
        return this.f12370a.estimateSize();
    }

    @Override // j$.util.f1
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f12370a.forEachRemaining((Spliterator.OfLong) obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12370a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // j$.util.c1
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f12370a.forEachRemaining(longConsumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ java.util.Comparator getComparator() {
        return this.f12370a.getComparator();
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f12370a.getExactSizeIfKnown();
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f12370a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f12370a.hashCode();
    }

    @Override // j$.util.f1
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f12370a.tryAdvance((Spliterator.OfLong) obj);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f12370a.tryAdvance((Consumer<? super Long>) consumer);
    }

    @Override // j$.util.c1
    public final /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return this.f12370a.tryAdvance(longConsumer);
    }

    @Override // j$.util.c1, j$.util.f1, j$.util.i1
    public final /* synthetic */ c1 trySplit() {
        return a(this.f12370a.trySplit());
    }

    @Override // j$.util.f1, j$.util.i1
    public final /* synthetic */ f1 trySplit() {
        return d1.a(this.f12370a.trySplit());
    }

    @Override // j$.util.i1
    public final /* synthetic */ i1 trySplit() {
        return g1.a(this.f12370a.trySplit());
    }
}
