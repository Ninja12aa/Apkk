package j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final /* synthetic */ class p0 implements r0, a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PrimitiveIterator.OfLong f12522a;

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfLong ofLong = this.f12522a;
        if (obj instanceof p0) {
            obj = ((p0) obj).f12522a;
        }
        return ofLong.equals(obj);
    }

    @Override // j$.util.s0
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f12522a.forEachRemaining((PrimitiveIterator.OfLong) obj);
    }

    @Override // j$.util.r0, java.util.Iterator, j$.util.a0
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f12522a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // j$.util.r0
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f12522a.forEachRemaining(longConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f12522a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f12522a.hashCode();
    }

    @Override // j$.util.r0, java.util.Iterator
    public final /* synthetic */ Long next() {
        return this.f12522a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f12522a.next();
    }

    @Override // j$.util.r0
    public final /* synthetic */ long nextLong() {
        return this.f12522a.nextLong();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f12522a.remove();
    }
}
