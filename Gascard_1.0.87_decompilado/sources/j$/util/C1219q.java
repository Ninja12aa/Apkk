package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.q, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1219q implements InterfaceC1220s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrimitiveIterator.OfLong f10900a;

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfLong ofLong = this.f10900a;
        if (obj instanceof C1219q) {
            obj = ((C1219q) obj).f10900a;
        }
        return ofLong.equals(obj);
    }

    @Override // j$.util.InterfaceC1220s
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f10900a.forEachRemaining((PrimitiveIterator.OfLong) obj);
    }

    @Override // j$.util.InterfaceC1220s, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f10900a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // j$.util.InterfaceC1220s
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f10900a.forEachRemaining(longConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f10900a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f10900a.hashCode();
    }

    @Override // j$.util.InterfaceC1220s, java.util.Iterator
    public final /* synthetic */ Long next() {
        return this.f10900a.next();
    }

    @Override // j$.util.InterfaceC1220s, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f10900a.next();
    }

    @Override // j$.util.InterfaceC1220s
    public final /* synthetic */ long nextLong() {
        return this.f10900a.nextLong();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f10900a.remove();
    }
}
