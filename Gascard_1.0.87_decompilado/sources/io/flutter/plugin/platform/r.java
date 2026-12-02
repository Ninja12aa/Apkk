package io.flutter.plugin.platform;

import android.view.SurfaceControl;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class r {
    public static /* synthetic */ SurfaceControl.Transaction a() {
        return new SurfaceControl.Transaction();
    }

    public static /* synthetic */ WindowInsets.Builder b() {
        return new WindowInsets.Builder();
    }

    public static /* synthetic */ WindowInsets.Builder c(WindowInsets windowInsets) {
        return new WindowInsets.Builder(windowInsets);
    }
}
