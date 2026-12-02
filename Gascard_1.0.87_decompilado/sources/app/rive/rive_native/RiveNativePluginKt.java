package app.rive.rive_native;

import android.view.Surface;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class RiveNativePluginKt {
    public static final native long createRiveRenderer(Surface surface, int i6, int i7);

    public static final native void destroyRiveRenderer(long j);

    public static final native void markDestroyedRiveRenderer(long j);
}
