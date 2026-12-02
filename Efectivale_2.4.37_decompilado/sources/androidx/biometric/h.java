package androidx.biometric;

import android.content.Context;
import android.util.Log;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, int i6) {
        if (context == null) {
            return "";
        }
        if (i6 != 1) {
            if (i6 != 7) {
                switch (i6) {
                    case 9:
                        break;
                    case 10:
                        return context.getString(r.f1806h);
                    case 11:
                        return context.getString(r.f1805g);
                    case 12:
                        return context.getString(r.f1803e);
                    default:
                        Log.e("BiometricUtils", "Unknown error code: " + i6);
                        return context.getString(r.f1800b);
                }
            }
            return context.getString(r.f1804f);
        }
        return context.getString(r.f1802d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean b(int i6) {
        switch (i6) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 6:
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(int i6) {
        if (i6 != 7 && i6 != 9) {
            return false;
        }
        return true;
    }
}
