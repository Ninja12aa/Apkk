package j$.util;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class D implements Spliterator.OfPrimitive {

    /* renamed from: a */
    public final /* synthetic */ E f10767a;

    public /* synthetic */ D(E e5) {
        this.f10767a = e5;
    }

    public static /* synthetic */ Spliterator.OfPrimitive a(E e5) {
        if (e5 == null) {
            return null;
        }
        return e5 instanceof C ? ((C) e5).f10766a : e5 instanceof InterfaceC1352v ? C1351u.a((InterfaceC1352v) e5) : e5 instanceof y ? x.a((y) e5) : e5 instanceof B ? A.a((B) e5) : new D(e5);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f10767a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        E e5 = this.f10767a;
        if (obj instanceof D) {
            obj = ((D) obj).f10767a;
        }
        return e5.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f10767a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f10767a.forEachRemaining(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f10767a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f10767a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f10767a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return this.f10767a.hasCharacteristics(i6);
    }

    public final /* synthetic */ int hashCode() {
        return this.f10767a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f10767a.tryAdvance(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f10767a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return a(this.f10767a.trySplit());
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ java.util.Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f10767a.trySplit());
    }
}
