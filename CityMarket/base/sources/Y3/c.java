package Y3;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventServiceInternal.kt */
/* JADX INFO: loaded from: classes.dex */
public interface c {
    void b(@NotNull String str, @Nullable Map<String, String> map, @Nullable p304t2.a aVar);

    default void d(@NotNull String eventName, @Nullable Map map, @Nullable Long l9) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        b(eventName, map, null);
    }

    @Nullable
    String e(@NotNull String str, @Nullable Map<String, String> map, @Nullable p304t2.a aVar);

    void g(@NotNull String str, @Nullable Map<String, String> map, @Nullable p304t2.a aVar);

    @Nullable
    String h(@NotNull String str, @Nullable Map<String, String> map, @Nullable p304t2.a aVar);
}
