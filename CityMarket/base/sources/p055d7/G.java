package p055d7;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: compiled from: Random.java */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26506a = new a();

    /* JADX INFO: compiled from: Random.java */
    public class a extends ThreadLocal<SecureRandom> {
        /* JADX WARN: Code duplicated, block: B:12:0x002a  */
        /* JADX WARN: Code duplicated, block: B:22:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.ThreadLocal
        public final SecureRandom initialValue() {
            SecureRandom secureRandom;
            Provider provider;
            a aVar = G.f26506a;
            Provider providerA = C2679a.a();
            if (providerA != null) {
                try {
                    secureRandom = SecureRandom.getInstance("SHA1PRNG", providerA);
                } catch (GeneralSecurityException unused) {
                    provider = null;
                    try {
                        provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                    } catch (Throwable unused2) {
                    }
                    if (provider != null) {
                        try {
                            secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                        } catch (GeneralSecurityException unused3) {
                            secureRandom = new SecureRandom();
                        }
                    } else {
                        secureRandom = new SecureRandom();
                    }
                }
            } else {
                provider = null;
                provider = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                if (provider != null) {
                    secureRandom = SecureRandom.getInstance("SHA1PRNG", provider);
                } else {
                    secureRandom = new SecureRandom();
                }
            }
            secureRandom.nextLong();
            return secureRandom;
        }
    }

    private G() {
    }

    public static byte[] a(int i10) {
        byte[] bArr = new byte[i10];
        f26506a.get().nextBytes(bArr);
        return bArr;
    }
}
