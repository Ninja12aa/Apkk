package io.flutter.plugin.platform;

import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.view.Surface;
import android.view.SurfaceControl;

/* loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static /* synthetic */ Typeface.CustomFallbackBuilder b(FontFamily fontFamily) {
        return new Typeface.CustomFallbackBuilder(fontFamily);
    }

    public static /* synthetic */ FontFamily.Builder f(Font font) {
        return new FontFamily.Builder(font);
    }

    public static /* synthetic */ Surface i(SurfaceControl surfaceControl) {
        return new Surface(surfaceControl);
    }

    public static /* synthetic */ SurfaceControl.Builder j() {
        return new SurfaceControl.Builder();
    }

    public static /* synthetic */ SurfaceControl.Transaction k() {
        return new SurfaceControl.Transaction();
    }

    public static /* synthetic */ void o() {
    }

    public static /* synthetic */ void y() {
    }
}
