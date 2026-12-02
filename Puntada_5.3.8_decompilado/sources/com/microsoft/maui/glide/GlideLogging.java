package com.microsoft.maui.glide;

import android.util.Log;

/* loaded from: classes2.dex */
public abstract class GlideLogging {
    private static final boolean IS_VERBOSE_LOGGABLE = Log.isLoggable("Glide", 2);

    public static boolean isVerboseLoggable() {
        return IS_VERBOSE_LOGGABLE;
    }
}
