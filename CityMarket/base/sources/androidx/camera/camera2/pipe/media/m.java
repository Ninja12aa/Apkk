package androidx.camera.camera2.pipe.media;

import E.U;
import android.view.Surface;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImageSource.kt */
/* JADX INFO: loaded from: classes.dex */
public interface m extends U, AutoCloseable {
    void T0(@Nullable androidx.camera.camera2.pipe.internal.k.b bVar);

    @NotNull
    /* JADX INFO: renamed from: getSurface */
    Surface getF13299e();

    void r0(@Nullable androidx.camera.camera2.pipe.internal.i iVar);
}
