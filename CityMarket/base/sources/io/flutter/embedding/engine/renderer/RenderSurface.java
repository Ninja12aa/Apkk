package io.flutter.embedding.engine.renderer;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public interface RenderSurface {
    void attachToRenderer(@NonNull FlutterRenderer flutterRenderer);

    void detachFromRenderer();

    FlutterRenderer getAttachedRenderer();

    void pause();

    void resume();
}
