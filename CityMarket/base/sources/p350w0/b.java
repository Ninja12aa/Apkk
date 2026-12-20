package p350w0;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import p317u.C3318a;

/* JADX INFO: compiled from: FingerprintManagerCompat.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f36782a;

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static class a {
        private a() {
        }

        public static void a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i10, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i10, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        public static FingerprintManager.CryptoObject b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        public static FingerprintManager c(Context context) {
            if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            return null;
        }

        public static boolean d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        public static boolean e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        public static d f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new d(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new d(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new d(cryptoObject.getMac());
            }
            return null;
        }

        public static FingerprintManager.CryptoObject g(d dVar) {
            if (dVar == null) {
                return null;
            }
            Cipher cipher = dVar.f36785b;
            if (cipher != null) {
                return new FingerprintManager.CryptoObject(cipher);
            }
            Signature signature = dVar.f36784a;
            if (signature != null) {
                return new FingerprintManager.CryptoObject(signature);
            }
            Mac mac = dVar.f36786c;
            if (mac != null) {
                return new FingerprintManager.CryptoObject(mac);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: w0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static abstract class AbstractC0482b {
        public void a(int i10, @NonNull CharSequence charSequence) {
        }

        public void b() {
        }

        public void c(@NonNull CharSequence charSequence) {
        }

        public void d(@NonNull c cVar) {
        }
    }

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f36783a;

        public c(@NonNull d dVar) {
            this.f36783a = dVar;
        }
    }

    /* JADX INFO: compiled from: FingerprintManagerCompat.java */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Signature f36784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Cipher f36785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Mac f36786c;

        public d(@NonNull Signature signature) {
            this.f36784a = signature;
            this.f36785b = null;
            this.f36786c = null;
        }

        public d(@NonNull Cipher cipher) {
            this.f36785b = cipher;
            this.f36784a = null;
            this.f36786c = null;
        }

        public d(@NonNull Mac mac) {
            this.f36786c = mac;
            this.f36785b = null;
            this.f36784a = null;
        }
    }

    private b(Context context) {
        this.f36782a = context;
    }

    @NonNull
    public static b b(@NonNull Context context) {
        return new b(context);
    }

    @Deprecated
    public final void a(d dVar, A0.d dVar2, @NonNull C3318a c3318a) {
        CancellationSignal cancellationSignal;
        if (dVar2 != null) {
            synchronized (dVar2) {
                try {
                    if (dVar2.f70c == null) {
                        CancellationSignal cancellationSignal2 = new CancellationSignal();
                        dVar2.f70c = cancellationSignal2;
                        if (dVar2.f68a) {
                            cancellationSignal2.cancel();
                        }
                    }
                    cancellationSignal = dVar2.f70c;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            cancellationSignal = null;
        }
        CancellationSignal cancellationSignal3 = cancellationSignal;
        FingerprintManager fingerprintManagerC = a.c(this.f36782a);
        if (fingerprintManagerC != null) {
            a.a(fingerprintManagerC, a.g(dVar), cancellationSignal3, 0, new p350w0.a(c3318a), null);
        }
    }
}
