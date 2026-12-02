package j$.util;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class p1 extends c implements w0 {
    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        c.a(this, consumer);
    }

    @Override // j$.util.i1
    public final /* synthetic */ long getExactSizeIfKnown() {
        return c.d(this);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean hasCharacteristics(int i6) {
        return c.e(this, i6);
    }

    @Override // j$.util.i1
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return c.h(this, consumer);
    }

    @Override // j$.util.c, j$.util.f1, j$.util.i1
    public final /* bridge */ /* synthetic */ f1 trySplit() {
        return null;
    }

    @Override // j$.util.c, j$.util.f1, j$.util.i1
    public final /* bridge */ /* synthetic */ w0 trySplit() {
        return null;
    }

    @Override // j$.util.i1
    public final java.util.Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // j$.util.w0
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        return false;
    }

    @Override // j$.util.w0
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
    }
}
