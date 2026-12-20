package com.onesignal;

import android.os.Build;

/* loaded from: classes3.dex */
abstract class m {
    static k a() {
        return Build.VERSION.SDK_INT >= 22 ? new o() : new l();
    }
}
