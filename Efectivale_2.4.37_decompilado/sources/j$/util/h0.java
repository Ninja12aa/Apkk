package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class h0 implements j0, a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrimitiveIterator.OfDouble f12481a;

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfDouble ofDouble = this.f12481a;
        if (obj instanceof h0) {
            obj = ((h0) obj).f12481a;
        }
        return ofDouble.equals(obj);
    }

    @Override // j$.util.s0
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f12481a.forEachRemaining((PrimitiveIterator.OfDouble) obj);
    }

    @Override // j$.util.j0, java.util.Iterator, j$.util.a0
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12481a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // j$.util.j0
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f12481a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f12481a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f12481a.hashCode();
    }

    @Override // j$.util.j0, java.util.Iterator
    public final /* synthetic */ Double next() {
        return this.f12481a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f12481a.next();
    }

    @Override // j$.util.j0
    public final /* synthetic */ double nextDouble() {
        return this.f12481a.nextDouble();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f12481a.remove();
    }
}
