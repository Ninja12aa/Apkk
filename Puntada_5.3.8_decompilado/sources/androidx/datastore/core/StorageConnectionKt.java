package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: classes.dex */
public final class StorageConnectionKt {
    @Nullable
    public static final <T> Object readData(@NotNull StorageConnection<T> storageConnection, @NotNull Continuation<? super T> continuation) {
        return storageConnection.readScope(new StorageConnectionKt$readData$2(null), continuation);
    }

    @Nullable
    public static final <T> Object writeData(@NotNull StorageConnection<T> storageConnection, T t, @NotNull Continuation<? super Unit> continuation) {
        Object writeScope = storageConnection.writeScope(new StorageConnectionKt$writeData$2(t, null), continuation);
        return writeScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? writeScope : Unit.INSTANCE;
    }
}
