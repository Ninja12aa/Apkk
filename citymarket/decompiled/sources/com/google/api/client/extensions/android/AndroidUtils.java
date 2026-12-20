package com.google.api.client.extensions.android;

import android.os.Build;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;

@Beta
/* loaded from: classes2.dex */
public class AndroidUtils {
    private AndroidUtils() {
    }

    public static void checkMinimumSdkLevel(int i10) {
        Preconditions.checkArgument(isMinimumSdkLevel(i10), "running on Android SDK level %s but requires minimum %s", Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i10));
    }

    public static boolean isMinimumSdkLevel(int i10) {
        return Build.VERSION.SDK_INT >= i10;
    }
}
