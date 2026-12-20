package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.huawei.hms.api.ConnectionResult;
import io.flutter.Build;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y2 implements InterfaceC2292m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y2 f19214a = new Y2();

    private Y2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2292m1
    public final boolean a(int i10) {
        switch (i10) {
            case 17:
            case 18:
            case 21:
            case Build.API_LEVELS.API_22 /* 22 */:
            case Build.API_LEVELS.API_23 /* 23 */:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
                return true;
            case ConnectionResult.SERVICE_MISSING_PERMISSION /* 19 */:
            case 20:
            default:
                return false;
        }
    }
}
