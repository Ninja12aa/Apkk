package io.flutter.view;

import android.graphics.SurfaceTexture;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface TextureRegistry$SurfaceTextureEntry {
    /* synthetic */ long id();

    /* synthetic */ void release();

    SurfaceTexture surfaceTexture();

    default void setOnFrameConsumedListener(r rVar) {
    }

    default void setOnTrimMemoryListener(s sVar) {
    }
}
