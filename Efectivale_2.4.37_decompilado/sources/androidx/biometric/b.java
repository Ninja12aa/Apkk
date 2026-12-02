package androidx.biometric;

import android.os.Build;
import androidx.biometric.BiometricPrompt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(int i6) {
        if (i6 != 15) {
            if (i6 != 255) {
                if (i6 != 32768) {
                    if (i6 != 32783) {
                        if (i6 != 33023) {
                            return String.valueOf(i6);
                        }
                        return "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
                    }
                    return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
                }
                return "DEVICE_CREDENTIAL";
            }
            return "BIOMETRIC_WEAK";
        }
        return "BIOMETRIC_STRONG";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(BiometricPrompt.d dVar, BiometricPrompt.c cVar) {
        int i6;
        if (dVar.a() != 0) {
            return dVar.a();
        }
        if (cVar != null) {
            i6 = 15;
        } else {
            i6 = 255;
        }
        if (dVar.g()) {
            return 32768 | i6;
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(int i6) {
        if ((i6 & 32768) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(int i6) {
        if ((i6 & 32767) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(int i6) {
        if (i6 != 15 && i6 != 255) {
            if (i6 != 32768) {
                if (i6 != 32783) {
                    if (i6 == 33023 || i6 == 0) {
                        return true;
                    }
                    return false;
                }
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 28 || i7 > 29) {
                    return true;
                }
                return false;
            }
            if (Build.VERSION.SDK_INT >= 30) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean f(int i6) {
        if ((i6 & 255) == 255) {
            return true;
        }
        return false;
    }
}
