package p174kotlin.reflect.jvm.internal.impl.storage;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.reflect.jvm.internal.impl.types.C3051i;
import p174kotlin.reflect.jvm.internal.impl.types.C3052j;
import p174kotlin.reflect.jvm.internal.impl.types.C3053k;
import p378xd.k;

/* JADX INFO: compiled from: StorageManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface n {
    Object a(@NotNull k kVar);

    @NotNull
    LockBasedStorageManager.c b();

    @NotNull
    e c(@NotNull Function0 function0, @NotNull EmptyList emptyList);

    @NotNull
    LockBasedStorageManager.b d();

    @NotNull
    LockBasedStorageManager.h e(@NotNull Function0 function0);

    @NotNull
    f f(@NotNull C3051i c3051i, @Nullable C3052j c3052j, @NotNull C3053k c3053k);

    @NotNull
    LockBasedStorageManager.f g(@NotNull Function0 function0);

    @NotNull
    LockBasedStorageManager.k h(@NotNull Function1 function1);

    @NotNull
    LockBasedStorageManager.j i(@NotNull Function1 function1);
}
