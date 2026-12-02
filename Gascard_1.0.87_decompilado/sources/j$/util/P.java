package j$.util;

import java.util.Objects;
import java.util.function.Consumer;

/* loaded from: classes2.dex */
public final class P extends j$.com.android.tools.r8.a implements Spliterator {
    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        return false;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
    }
}
