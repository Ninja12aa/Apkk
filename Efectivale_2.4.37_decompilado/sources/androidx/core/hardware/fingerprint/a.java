package androidx.core.hardware.fingerprint;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresPermission;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f2777a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.core.hardware.fingerprint.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0023a extends FingerprintManager.AuthenticationCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f2778a;

        C0023a(c cVar) {
            this.f2778a = cVar;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i6, CharSequence charSequence) {
            this.f2778a.a(i6, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.f2778a.b();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i6, CharSequence charSequence) {
            this.f2778a.c(i6, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.f2778a.d(new d(a.f(b.b(authenticationResult))));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {
        @RequiresPermission
        @DoNotInline
        static void a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i6, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i6, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        @DoNotInline
        static FingerprintManager.CryptoObject b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        @DoNotInline
        public static FingerprintManager c(Context context) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 == 23) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            if (i6 > 23 && context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            return null;
        }

        @RequiresPermission
        @DoNotInline
        static boolean d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        @RequiresPermission
        @DoNotInline
        static boolean e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        @DoNotInline
        public static e f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new e(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new e(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() == null) {
                return null;
            }
            return new e(cryptoObject.getMac());
        }

        @DoNotInline
        public static FingerprintManager.CryptoObject g(e eVar) {
            if (eVar == null) {
                return null;
            }
            if (eVar.a() != null) {
                return new FingerprintManager.CryptoObject(eVar.a());
            }
            if (eVar.c() != null) {
                return new FingerprintManager.CryptoObject(eVar.c());
            }
            if (eVar.b() == null) {
                return null;
            }
            return new FingerprintManager.CryptoObject(eVar.b());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class c {
        public abstract void a(int i6, CharSequence charSequence);

        public abstract void b();

        public abstract void c(int i6, CharSequence charSequence);

        public abstract void d(d dVar);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        private final e f2779a;

        public d(e eVar) {
            this.f2779a = eVar;
        }

        public e a() {
            return this.f2779a;
        }
    }

    private a(Context context) {
        this.f2777a = context;
    }

    public static a b(Context context) {
        return new a(context);
    }

    private static FingerprintManager c(Context context) {
        return b.c(context);
    }

    static e f(FingerprintManager.CryptoObject cryptoObject) {
        return b.f(cryptoObject);
    }

    private static FingerprintManager.AuthenticationCallback g(c cVar) {
        return new C0023a(cVar);
    }

    private static FingerprintManager.CryptoObject h(e eVar) {
        return b.g(eVar);
    }

    public void a(e eVar, int i6, androidx.core.os.CancellationSignal cancellationSignal, c cVar, Handler handler) {
        CancellationSignal cancellationSignal2;
        FingerprintManager c7 = c(this.f2777a);
        if (c7 != null) {
            if (cancellationSignal != null) {
                cancellationSignal2 = (CancellationSignal) cancellationSignal.b();
            } else {
                cancellationSignal2 = null;
            }
            b.a(c7, h(eVar), cancellationSignal2, i6, g(cVar), handler);
        }
    }

    public boolean d() {
        FingerprintManager c7 = c(this.f2777a);
        if (c7 != null && b.d(c7)) {
            return true;
        }
        return false;
    }

    public boolean e() {
        FingerprintManager c7 = c(this.f2777a);
        if (c7 != null && b.e(c7)) {
            return true;
        }
        return false;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        private final Signature f2780a;

        /* renamed from: b, reason: collision with root package name */
        private final Cipher f2781b;

        /* renamed from: c, reason: collision with root package name */
        private final Mac f2782c;

        public e(Signature signature) {
            this.f2780a = signature;
            this.f2781b = null;
            this.f2782c = null;
        }

        public Cipher a() {
            return this.f2781b;
        }

        public Mac b() {
            return this.f2782c;
        }

        public Signature c() {
            return this.f2780a;
        }

        public e(Cipher cipher) {
            this.f2781b = cipher;
            this.f2780a = null;
            this.f2782c = null;
        }

        public e(Mac mac) {
            this.f2782c = mac;
            this.f2781b = null;
            this.f2780a = null;
        }
    }
}
