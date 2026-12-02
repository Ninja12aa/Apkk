package j$.util;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.u */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1351u implements Spliterator.OfDouble {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC1352v f11346a;

    public /* synthetic */ C1351u(InterfaceC1352v interfaceC1352v) {
        this.f11346a = interfaceC1352v;
    }

    public static /* synthetic */ Spliterator.OfDouble a(InterfaceC1352v interfaceC1352v) {
        if (interfaceC1352v == null) {
            return null;
        }
        return interfaceC1352v instanceof C1350t ? ((C1350t) interfaceC1352v).f11345a : new C1351u(interfaceC1352v);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f11346a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC1352v interfaceC1352v = this.f11346a;
        if (obj instanceof C1351u) {
            obj = ((C1351u) obj).f11346a;
        }
        return interfaceC1352v.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f11346a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f11346a.forEachRemaining((Object) doubleConsumer);
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f11346a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator.OfDouble
    /* renamed from: forEachRemaining */
    public final /* synthetic */ void forEachRemaining2(DoubleConsumer doubleConsumer) {
        this.f11346a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f11346a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f11346a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f11346a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f11346a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return this.f11346a.tryAdvance((Object) doubleConsumer);
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f11346a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfDouble
    /* renamed from: tryAdvance */
    public final /* synthetic */ boolean tryAdvance2(DoubleConsumer doubleConsumer) {
        return this.f11346a.tryAdvance(doubleConsumer);
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfDouble trySplit() {
        return a(this.f11346a.trySplit());
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return D.a(this.f11346a.trySplit());
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ java.util.Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f11346a.trySplit());
    }
}
