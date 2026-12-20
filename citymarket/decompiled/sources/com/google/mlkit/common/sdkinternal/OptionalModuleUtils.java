package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes2.dex */
public class OptionalModuleUtils {

    @RecentlyNonNull
    @KeepForSdk
    public static final String BARCODE = "barcode";

    @RecentlyNonNull
    @KeepForSdk
    public static final String DEPRECATED_DYNAMITE_MODULE_ID = "com.google.android.gms.vision.dynamite";

    @RecentlyNonNull
    @KeepForSdk
    public static final String FACE = "face";

    @RecentlyNonNull
    @KeepForSdk
    public static final String ICA = "ica";

    @RecentlyNonNull
    @KeepForSdk
    public static final String OCR = "ocr";

    private OptionalModuleUtils() {
    }

    @KeepForSdk
    public static void requestDownload(@RecentlyNonNull Context context, @RecentlyNonNull String str) {
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", str);
        context.sendBroadcast(intent);
    }
}
