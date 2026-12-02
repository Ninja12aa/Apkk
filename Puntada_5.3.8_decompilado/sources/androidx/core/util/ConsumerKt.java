package androidx.core.util;

import androidx.annotation.RequiresApi;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

@RequiresApi
/* loaded from: classes.dex */
public final class ConsumerKt {
    @RequiresApi
    @NotNull
    public static final <T> java.util.function.Consumer<T> asConsumer(@NotNull Continuation<? super T> continuation) {
        return ConsumerKt$$ExternalSyntheticApiModelOutline0.m(new ContinuationConsumer(continuation));
    }
}
