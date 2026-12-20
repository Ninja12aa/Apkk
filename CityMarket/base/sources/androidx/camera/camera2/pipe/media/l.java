package androidx.camera.camera2.pipe.media;

import E.H;
import E.U;
import android.view.Surface;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImageReaderWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
public interface l extends U, AutoCloseable {

    /* JADX INFO: compiled from: ImageReaderWrapper.kt */
    public interface a {
        void a(long j10, @NotNull Set<H> set);
    }

    /* JADX INFO: compiled from: ImageReaderWrapper.kt */
    public interface b {
        void a(int i10, int i11, @NotNull androidx.camera.camera2.pipe.media.a aVar);
    }

    void N0(@Nullable j jVar);

    void flush();

    @NotNull
    Surface getSurface();

    void h0(@Nullable ImageReaderImageSource.a aVar);
}
