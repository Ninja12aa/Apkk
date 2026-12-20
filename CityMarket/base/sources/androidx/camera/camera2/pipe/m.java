package androidx.camera.camera2.pipe;

import androidx.camera.camera2.pipe.compat.C1360c0;
import androidx.camera.camera2.pipe.l;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Unit;

/* JADX INFO: compiled from: CaptureSequenceProcessor.kt */
/* JADX INFO: loaded from: classes.dex */
public interface m<TCaptureRequest, TCaptureSequence extends l<? extends TCaptureRequest>> {
    void i();

    @Nullable
    Integer j(@NotNull TCaptureSequence tcapturesequence);

    @Nullable
    C1360c0 k(boolean z10, @NotNull List list, @NotNull Map map, @NotNull Map map2, @NotNull Map map3, @NotNull H.q.b bVar, @NotNull List list2);

    @Nullable
    Unit shutdown();

    void stopRepeating();
}
