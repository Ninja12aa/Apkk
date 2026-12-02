package j$.util;

import java.util.Objects;
import java.util.function.IntConsumer;

/* loaded from: classes2.dex */
public final class N extends j$.com.android.tools.r8.a implements y {
    @Override // j$.com.android.tools.r8.a, j$.util.E, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ E trySplit() {
        return null;
    }

    @Override // j$.com.android.tools.r8.a, j$.util.E, j$.util.Spliterator
    public final /* bridge */ /* synthetic */ y trySplit() {
        return null;
    }

    @Override // j$.util.y
    public final boolean tryAdvance(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        return false;
    }

    @Override // j$.util.y
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
    }
}
