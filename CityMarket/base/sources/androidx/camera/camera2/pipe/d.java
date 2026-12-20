package androidx.camera.camera2.pipe;

import H.y;
import android.view.Surface;
import androidx.camera.camera2.pipe.CameraGraph.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CameraGraph.kt */
/* JADX INFO: loaded from: classes.dex */
public interface d<TSession extends CameraGraph.e> extends AutoCloseable {
    @Nullable
    Object X0(@NotNull p077ed.c cVar);

    @NotNull
    /* JADX INFO: renamed from: f */
    y getF2513c();

    void p(boolean z10);

    void start();

    void v0(int i10, @Nullable Surface surface);
}
