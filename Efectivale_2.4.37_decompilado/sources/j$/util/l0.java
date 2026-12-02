package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements n0, a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrimitiveIterator.OfInt f12500a;

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfInt ofInt = this.f12500a;
        if (obj instanceof l0) {
            obj = ((l0) obj).f12500a;
        }
        return ofInt.equals(obj);
    }

    @Override // j$.util.s0
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f12500a.forEachRemaining((PrimitiveIterator.OfInt) obj);
    }

    @Override // j$.util.n0, java.util.Iterator, j$.util.a0
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12500a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // j$.util.n0
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f12500a.forEachRemaining(intConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f12500a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f12500a.hashCode();
    }

    @Override // j$.util.n0, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return this.f12500a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f12500a.next();
    }

    @Override // j$.util.n0
    public final /* synthetic */ int nextInt() {
        return this.f12500a.nextInt();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f12500a.remove();
    }
}
