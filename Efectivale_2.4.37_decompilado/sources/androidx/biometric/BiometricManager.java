package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BiometricManager {

    /* renamed from: a, reason: collision with root package name */
    private final Injector f1688a;

    /* renamed from: b, reason: collision with root package name */
    private final android.hardware.biometrics.BiometricManager f1689b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.core.hardware.fingerprint.a f1690c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Authenticators {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public interface Injector {
        android.hardware.biometrics.BiometricManager a();

        boolean b();

        boolean c();

        boolean d();

        boolean e();

        androidx.core.hardware.fingerprint.a f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {
        static int a(@NonNull android.hardware.biometrics.BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        @Nullable
        static android.hardware.biometrics.BiometricManager b(@NonNull Context context) {
            return (android.hardware.biometrics.BiometricManager) context.getSystemService(android.hardware.biometrics.BiometricManager.class);
        }

        @Nullable
        static Method c() {
            try {
                return android.hardware.biometrics.BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {
        static int a(@NonNull android.hardware.biometrics.BiometricManager biometricManager, int i6) {
            return biometricManager.canAuthenticate(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c implements Injector {

        /* renamed from: a, reason: collision with root package name */
        private final Context f1691a;

        c(Context context) {
            this.f1691a = context.getApplicationContext();
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public android.hardware.biometrics.BiometricManager a() {
            return a.b(this.f1691a);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public boolean b() {
            if (j.a(this.f1691a) != null) {
                return true;
            }
            return false;
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public boolean c() {
            return k.a(this.f1691a);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public boolean d() {
            return j.b(this.f1691a);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public boolean e() {
            return g.a(this.f1691a, Build.MODEL);
        }

        @Override // androidx.biometric.BiometricManager.Injector
        public androidx.core.hardware.fingerprint.a f() {
            return androidx.core.hardware.fingerprint.a.b(this.f1691a);
        }
    }

    BiometricManager(Injector injector) {
        android.hardware.biometrics.BiometricManager biometricManager;
        this.f1688a = injector;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            biometricManager = injector.a();
        } else {
            biometricManager = null;
        }
        this.f1689b = biometricManager;
        this.f1690c = i6 <= 29 ? injector.f() : null;
    }

    private int b(int i6) {
        if (!androidx.biometric.b.e(i6)) {
            return -2;
        }
        if (i6 == 0 || !this.f1688a.b()) {
            return 12;
        }
        if (androidx.biometric.b.c(i6)) {
            if (this.f1688a.d()) {
                return 0;
            }
            return 11;
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 == 29) {
            if (androidx.biometric.b.f(i6)) {
                return f();
            }
            return e();
        }
        if (i7 == 28) {
            if (!this.f1688a.c()) {
                return 12;
            }
            return d();
        }
        return c();
    }

    private int c() {
        androidx.core.hardware.fingerprint.a aVar = this.f1690c;
        if (aVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        if (!aVar.e()) {
            return 12;
        }
        if (!this.f1690c.d()) {
            return 11;
        }
        return 0;
    }

    private int d() {
        if (!this.f1688a.d()) {
            return c();
        }
        if (c() == 0) {
            return 0;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int e() {
        int f6;
        BiometricPrompt.CryptoObject d6;
        Method c7 = a.c();
        if (c7 != null && (d6 = f.d(f.a())) != null) {
            try {
                Object invoke = c7.invoke(this.f1689b, d6);
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException e6) {
                e = e6;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                f6 = f();
                return this.f1688a.e() ? f6 : f6;
            } catch (IllegalArgumentException e7) {
                e = e7;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                f6 = f();
                if (this.f1688a.e()) {
                }
            } catch (InvocationTargetException e8) {
                e = e8;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                f6 = f();
                if (this.f1688a.e()) {
                }
            }
        }
        f6 = f();
        if (this.f1688a.e() && f6 == 0) {
            return d();
        }
    }

    private int f() {
        android.hardware.biometrics.BiometricManager biometricManager = this.f1689b;
        if (biometricManager == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
            return 1;
        }
        return a.a(biometricManager);
    }

    public static BiometricManager g(Context context) {
        return new BiometricManager(new c(context));
    }

    public int a(int i6) {
        if (Build.VERSION.SDK_INT >= 30) {
            android.hardware.biometrics.BiometricManager biometricManager = this.f1689b;
            if (biometricManager == null) {
                Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
                return 1;
            }
            return b.a(biometricManager, i6);
        }
        return b(i6);
    }
}
