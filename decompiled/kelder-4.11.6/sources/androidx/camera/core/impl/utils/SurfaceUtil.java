package androidx.camera.core.impl.utils;

import K3.b;
import android.view.Surface;

/* loaded from: classes.dex */
public abstract class SurfaceUtil {
    static {
        System.loadLibrary("surface_util_jni");
    }

    public static b a(Surface surface) {
        int[] nativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        b bVar = new b(3);
        int i5 = nativeGetSurfaceInfo[0];
        int i6 = nativeGetSurfaceInfo[1];
        int i7 = nativeGetSurfaceInfo[2];
        return bVar;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}
