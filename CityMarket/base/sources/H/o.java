package H;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GraphProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
public interface o {
    void close();

    boolean q(@NotNull List<androidx.camera.camera2.pipe.t> list);

    void r(@Nullable androidx.camera.camera2.pipe.t tVar);

    @Nullable
    androidx.camera.camera2.pipe.t s();

    void t(@NotNull LinkedHashMap linkedHashMap);

    boolean u(@NotNull Map<?, ? extends Object> map);
}
