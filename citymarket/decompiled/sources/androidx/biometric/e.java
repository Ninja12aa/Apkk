package androidx.biometric;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final d f2096a;

    /* renamed from: b, reason: collision with root package name */
    private final BiometricManager f2097b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.core.hardware.fingerprint.a f2098c;

    private static class a {
        static int a(BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        static BiometricManager b(Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        static Method c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    private static class b {
        static int a(BiometricManager biometricManager, int i10) {
            return biometricManager.canAuthenticate(i10);
        }
    }

    private static class c implements d {

        /* renamed from: a, reason: collision with root package name */
        private final Context f2099a;

        c(Context context) {
            this.f2099a = context.getApplicationContext();
        }

        @Override // androidx.biometric.e.d
        public BiometricManager a() {
            return a.b(this.f2099a);
        }

        @Override // androidx.biometric.e.d
        public boolean b() {
            return l.a(this.f2099a) != null;
        }

        @Override // androidx.biometric.e.d
        public boolean c() {
            return m.a(this.f2099a);
        }

        @Override // androidx.biometric.e.d
        public boolean d() {
            return l.b(this.f2099a);
        }

        @Override // androidx.biometric.e.d
        public boolean e() {
            return i.a(this.f2099a, Build.MODEL);
        }

        @Override // androidx.biometric.e.d
        public androidx.core.hardware.fingerprint.a f() {
            return androidx.core.hardware.fingerprint.a.b(this.f2099a);
        }
    }

    interface d {
        BiometricManager a();

        boolean b();

        boolean c();

        boolean d();

        boolean e();

        androidx.core.hardware.fingerprint.a f();
    }

    e(d dVar) {
        this.f2096a = dVar;
        int i10 = Build.VERSION.SDK_INT;
        this.f2097b = i10 >= 29 ? dVar.a() : null;
        this.f2098c = i10 <= 29 ? dVar.f() : null;
    }

    private int b(int i10) {
        if (!androidx.biometric.b.e(i10)) {
            return -2;
        }
        if (i10 == 0 || !this.f2096a.b()) {
            return 12;
        }
        if (androidx.biometric.b.c(i10)) {
            return this.f2096a.d() ? 0 : 11;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 29) {
            return androidx.biometric.b.f(i10) ? f() : e();
        }
        if (i11 != 28) {
            return c();
        }
        if (this.f2096a.c()) {
            return d();
        }
        return 12;
    }

    private int c() {
        androidx.core.hardware.fingerprint.a aVar = this.f2098c;
        if (aVar == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        if (aVar.e()) {
            return !this.f2098c.d() ? 11 : 0;
        }
        return 12;
    }

    private int d() {
        return !this.f2096a.d() ? c() : c() == 0 ? 0 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int e() {
        int f10;
        BiometricPrompt.CryptoObject d10;
        Method c10 = a.c();
        if (c10 != null && (d10 = h.d(h.a())) != null) {
            try {
                Object invoke = c10.invoke(this.f2097b, d10);
                if (invoke instanceof Integer) {
                    return ((Integer) invoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException e10) {
                e = e10;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                f10 = f();
                return this.f2096a.e() ? f10 : f10;
            } catch (IllegalArgumentException e11) {
                e = e11;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                f10 = f();
                if (this.f2096a.e()) {
                }
            } catch (InvocationTargetException e12) {
                e = e12;
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e);
                f10 = f();
                if (this.f2096a.e()) {
                }
            }
        }
        f10 = f();
        if (this.f2096a.e() && f10 == 0) {
            return d();
        }
    }

    private int f() {
        BiometricManager biometricManager = this.f2097b;
        if (biometricManager != null) {
            return a.a(biometricManager);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }

    public static e g(Context context) {
        return new e(new c(context));
    }

    public int a(int i10) {
        if (Build.VERSION.SDK_INT < 30) {
            return b(i10);
        }
        BiometricManager biometricManager = this.f2097b;
        if (biometricManager != null) {
            return b.a(biometricManager, i10);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }
}
