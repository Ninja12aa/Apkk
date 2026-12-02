package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* renamed from: j$.util.m, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1215m implements InterfaceC1217o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrimitiveIterator.OfInt f10896a;

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfInt ofInt = this.f10896a;
        if (obj instanceof C1215m) {
            obj = ((C1215m) obj).f10896a;
        }
        return ofInt.equals(obj);
    }

    @Override // j$.util.InterfaceC1217o
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f10896a.forEachRemaining((PrimitiveIterator.OfInt) obj);
    }

    @Override // j$.util.InterfaceC1217o, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f10896a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // j$.util.InterfaceC1217o
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f10896a.forEachRemaining(intConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f10896a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f10896a.hashCode();
    }

    @Override // j$.util.InterfaceC1217o, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return this.f10896a.next();
    }

    @Override // j$.util.InterfaceC1217o, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f10896a.next();
    }

    @Override // j$.util.InterfaceC1217o
    public final /* synthetic */ int nextInt() {
        return this.f10896a.nextInt();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f10896a.remove();
    }
}
