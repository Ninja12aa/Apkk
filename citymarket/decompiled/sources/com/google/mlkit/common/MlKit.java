package com.google.mlkit.common;

import android.content.Context;
import androidx.annotation.RecentlyNonNull;
import com.google.mlkit.common.sdkinternal.MlKitContext;

/* loaded from: classes2.dex */
public class MlKit {
    private MlKit() {
    }

    public static void initialize(@RecentlyNonNull Context context) {
        MlKitContext.zza(context);
    }
}
