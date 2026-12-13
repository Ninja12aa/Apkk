package io.flutter.plugin.platform;

import android.view.Surface;

/* loaded from: classes.dex */
public interface g {
    void a(int i9, int i10);

    long d();

    int getHeight();

    Surface getSurface();

    int getWidth();

    void release();

    default void scheduleFrame() {
    }
}
