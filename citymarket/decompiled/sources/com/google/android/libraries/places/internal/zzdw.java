package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.libraries.places.api.net.PlacesStatusCodes;

/* loaded from: classes2.dex */
public final class zzdw {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int zza(String str) {
        char c10;
        if (str == null) {
            return 13;
        }
        switch (str.hashCode()) {
            case -1698126997:
                if (str.equals("REQUEST_DENIED")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case -1125000185:
                if (str.equals("INVALID_REQUEST")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case -813482689:
                if (str.equals("ZERO_RESULTS")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 2524:
                if (str.equals("OK")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 1023286998:
                if (str.equals("NOT_FOUND")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 1831775833:
                if (str.equals("OVER_QUERY_LIMIT")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        if (c10 == 0 || c10 == 1) {
            return 0;
        }
        if (c10 == 2) {
            return PlacesStatusCodes.OVER_QUERY_LIMIT;
        }
        if (c10 == 3) {
            return PlacesStatusCodes.REQUEST_DENIED;
        }
        if (c10 == 4) {
            return PlacesStatusCodes.INVALID_REQUEST;
        }
        if (c10 != 5) {
            return 13;
        }
        return PlacesStatusCodes.NOT_FOUND;
    }

    public static String zzb(String str, String str2) {
        return TextUtils.isEmpty(str2) ? str : str2;
    }
}
