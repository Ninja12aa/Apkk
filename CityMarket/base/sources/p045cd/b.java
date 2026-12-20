package p045cd;

import org.jetbrains.annotations.NotNull;
import p174kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Continuation.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface b<T> {
    @NotNull
    CoroutineContext getContext();

    void resumeWith(@NotNull Object obj);
}
