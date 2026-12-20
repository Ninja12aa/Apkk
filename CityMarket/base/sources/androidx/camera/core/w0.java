package androidx.camera.core;

import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.impl.CameraInternal;
import java.io.Closeable;

/* JADX INFO: compiled from: SurfaceOutput.java */
/* JADX INFO: loaded from: classes.dex */
public interface w0 extends Closeable {

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class a {
        public abstract CameraInternal a();

        public abstract Rect b();

        public abstract Size c();

        public abstract boolean d();

        public abstract int e();
    }

    /* JADX INFO: compiled from: SurfaceOutput.java */
    public static abstract class b {
        public abstract int a();

        public abstract w0 b();
    }

    default void B(float[] fArr, float[] fArr2, boolean z10) {
    }

    void C(float[] fArr, float[] fArr2);

    Surface J(androidx.camera.core.impl.utils.executor.c cVar, D0.a aVar);

    Size g();

    default int getFormat() {
        return 34;
    }
}
