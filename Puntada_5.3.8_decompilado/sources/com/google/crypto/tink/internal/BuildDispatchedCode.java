package com.google.crypto.tink.internal;

import android.os.Build;

/* loaded from: classes2.dex */
abstract class BuildDispatchedCode {
    public static Integer getApiLevel() {
        return Integer.valueOf(Build.VERSION.SDK_INT);
    }
}
