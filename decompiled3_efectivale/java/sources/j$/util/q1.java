package j$.util;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class q1 extends c implements z0 {
    @Override // j$.util.i1
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        c.b(this, consumer);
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
        return c.i(this, consumer);
    }

    @Override // j$.util.c, j$.util.f1, j$.util.i1
    public final /* bridge */ /* synthetic */ f1 trySplit() {
        return null;
    }

    @Override // j$.util.c, j$.util.f1, j$.util.i1
    public final /* bridge */ /* synthetic */ z0 trySplit() {
        return null;
    }

    @Override // j$.util.i1
    public final java.util.Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // j$.util.z0
    public final boolean tryAdvance(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        return false;
    }

    @Override // j$.util.z0
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
    }
}
