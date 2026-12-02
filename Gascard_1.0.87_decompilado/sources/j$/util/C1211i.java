package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.i, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1211i implements InterfaceC1213k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrimitiveIterator.OfDouble f10892a;

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfDouble ofDouble = this.f10892a;
        if (obj instanceof C1211i) {
            obj = ((C1211i) obj).f10892a;
        }
        return ofDouble.equals(obj);
    }

    @Override // j$.util.InterfaceC1213k
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f10892a.forEachRemaining((PrimitiveIterator.OfDouble) obj);
    }

    @Override // j$.util.InterfaceC1213k, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f10892a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // j$.util.InterfaceC1213k
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f10892a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f10892a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f10892a.hashCode();
    }

    @Override // j$.util.InterfaceC1213k, java.util.Iterator
    public final /* synthetic */ Double next() {
        return this.f10892a.next();
    }

    @Override // j$.util.InterfaceC1213k, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f10892a.next();
    }

    @Override // j$.util.InterfaceC1213k
    public final /* synthetic */ double nextDouble() {
        return this.f10892a.nextDouble();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f10892a.remove();
    }
}
