package androidx.camera.core.impl.utils;

import android.view.Surface;
import io.sentry.hints.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class SurfaceUtil {
    static {
        System.loadLibrary("surface_util_jni");
    }

    public static j a(Surface surface) {
        int[] nativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        j jVar = new j(4);
        int i6 = nativeGetSurfaceInfo[0];
        int i7 = nativeGetSurfaceInfo[1];
        int i8 = nativeGetSurfaceInfo[2];
        return jVar;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}
