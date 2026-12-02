package j$.util;

import java.util.Objects;
import java.util.function.DoubleConsumer;

/* loaded from: classes2.dex */
public final class M extends j$.com.android.tools.r8.a implements InterfaceC1352v {
    @Override // j$.com.android.tools.r8.a, j$.util.E, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ E trySplit() {
        return null;
    }

    @Override // j$.com.android.tools.r8.a, j$.util.E, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ InterfaceC1352v trySplit() {
        return null;
    }

    @Override // j$.util.InterfaceC1352v
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        return false;
    }

    @Override // j$.util.InterfaceC1352v
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
    }
}
