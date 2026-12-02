package j$.util;

import java.util.Objects;
import java.util.function.LongConsumer;

/* loaded from: classes2.dex */
public final class O extends j$.com.android.tools.r8.a implements B {
    @Override // j$.com.android.tools.r8.a, j$.util.E, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ B trySplit() {
        return null;
    }

    @Override // j$.com.android.tools.r8.a, j$.util.E, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ E trySplit() {
        return null;
    }

    @Override // j$.util.B
    public final boolean tryAdvance(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        return false;
    }

    @Override // j$.util.B
    public final void forEachRemaining(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
    }
}
