package p317u;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.medallia.digital.mobilesdk.C2606t1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: BiometricManager.java */
/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final d f36408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BiometricManager f36409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p350w0.b f36410c;

    /* JADX INFO: compiled from: BiometricManager.java */
    public static class a {
        private a() {
        }

        public static int a(@NonNull BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        public static BiometricManager b(@NonNull Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        public static Method c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    public static class b {
        private b() {
        }

        public static int a(@NonNull BiometricManager biometricManager, int i10) {
            return biometricManager.canAuthenticate(i10);
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    public static class c implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Context f36411a;

        public c(@NonNull Context context) {
            this.f36411a = context.getApplicationContext();
        }
    }

    /* JADX INFO: compiled from: BiometricManager.java */
    public interface d {
    }

    public p(@NonNull d dVar) {
        this.f36408a = dVar;
        int i10 = Build.VERSION.SDK_INT;
        this.f36409b = i10 >= 29 ? a.b(((c) dVar).f36411a) : null;
        this.f36410c = i10 <= 29 ? p350w0.b.b(((c) dVar).f36411a) : null;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x00fa  */
    public final int a(int i10) {
        int iA;
        BiometricPrompt.CryptoObject cryptoObjectB;
        int i11 = Build.VERSION.SDK_INT;
        int iA2 = 1;
        if (i11 >= 30) {
            BiometricManager biometricManager = this.f36409b;
            if (biometricManager != null) {
                return b.a(biometricManager, i10);
            }
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        if (!p317u.c.b(i10)) {
            return -2;
        }
        if (i10 != 0) {
            d dVar = this.f36408a;
            c cVar = (c) dVar;
            if (A.a(cVar.f36411a) != null) {
                boolean zA = p317u.c.a(i10);
                int i12 = 0;
                Context context = cVar.f36411a;
                if (zA) {
                    KeyguardManager keyguardManagerA = A.a(context);
                    if (!(keyguardManagerA == null ? false : A.b(keyguardManagerA))) {
                        return 11;
                    }
                } else if (i11 == 29) {
                    if ((i10 & C2606t1.f25309c) == 255) {
                        BiometricManager biometricManager2 = this.f36409b;
                        if (biometricManager2 == null) {
                            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                        } else {
                            iA2 = a.a(biometricManager2);
                        }
                        return iA2;
                    }
                    Method methodC = a.c();
                    if (methodC != null && (cryptoObjectB = u.b(u.a())) != null) {
                        try {
                            Object objInvoke = methodC.invoke(this.f36409b, cryptoObjectB);
                            if (objInvoke instanceof Integer) {
                                return ((Integer) objInvoke).intValue();
                            }
                            Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
                        } catch (IllegalAccessException e10) {
                            e = e10;
                            Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                        } catch (IllegalArgumentException e11) {
                            e = e11;
                            Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                        } catch (InvocationTargetException e12) {
                            e = e12;
                            Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                        }
                    }
                    BiometricManager biometricManager3 = this.f36409b;
                    if (biometricManager3 == null) {
                        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                        iA = 1;
                    } else {
                        iA = a.a(biometricManager3);
                    }
                    String str = Build.MODEL;
                    if (Build.VERSION.SDK_INT >= 30 || str == null) {
                        iA2 = 0;
                        break;
                    }
                    String[] stringArray = context.getResources().getStringArray(R.array.assume_strong_biometrics_models);
                    int length = stringArray.length;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length) {
                            iA2 = 0;
                            break;
                        }
                        if (str.equals(stringArray[i13])) {
                            break;
                        }
                        i13++;
                    }
                    if (iA2 != 0 || iA != 0) {
                        return iA;
                    }
                    KeyguardManager keyguardManagerA2 = A.a(((c) dVar).f36411a);
                    if (!(keyguardManagerA2 == null ? false : A.b(keyguardManagerA2))) {
                        return b();
                    }
                    if (b() != 0) {
                        i12 = -1;
                    }
                } else {
                    if (i11 != 28) {
                        return b();
                    }
                    if (((context == null || context.getPackageManager() == null || !B.a(context.getPackageManager())) ? 0 : 1) != 0) {
                        KeyguardManager keyguardManagerA3 = A.a(((c) dVar).f36411a);
                        if (!(keyguardManagerA3 == null ? false : A.b(keyguardManagerA3))) {
                            return b();
                        }
                        if (b() != 0) {
                            i12 = -1;
                        }
                    }
                }
                return i12;
            }
        }
        return 12;
    }

    public final int b() {
        p350w0.b bVar = this.f36410c;
        if (bVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        Context context = bVar.f36782a;
        FingerprintManager fingerprintManagerC = w0.b.a.c(context);
        if (fingerprintManagerC == null || !w0.b.a.e(fingerprintManagerC)) {
            return 12;
        }
        FingerprintManager fingerprintManagerC2 = w0.b.a.c(context);
        return (fingerprintManagerC2 == null || !w0.b.a.d(fingerprintManagerC2)) ? 11 : 0;
    }
}
