package p039c7;

import V6.i;
import androidx.camera.camera2.pipe.internal.j;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import p055d7.G;
import p150j7.p;

/* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f16532b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16533a;

    /* JADX INFO: compiled from: AndroidKeystoreKmsClient.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f16534a = null;
    }

    public d() {
        this(new a());
    }

    private d(a aVar) {
        this.f16533a = aVar.f16534a;
    }

    @Deprecated
    public d(String str) {
        a aVar = new a();
        if (str == null || !str.toLowerCase(Locale.US).startsWith("android-keystore://")) {
            throw new IllegalArgumentException("val must start with android-keystore://");
        }
        aVar.f16534a = str;
        this(aVar);
    }

    public static boolean c(String str) {
        synchronized (f16532b) {
            try {
                String strB = p.b(str);
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    keyStore.load(null);
                    if (keyStore.containsAlias(strB)) {
                        return false;
                    }
                    b.a(strB);
                    return true;
                } catch (IOException e10) {
                    throw new GeneralSecurityException(e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // V6.i
    public final boolean a(String str) {
        String str2 = this.f16533a;
        if (str2 == null || !str2.equals(str)) {
            return str2 == null && str.toLowerCase(Locale.US).startsWith("android-keystore://");
        }
        return true;
    }

    @Override // V6.i
    public final c b(String str) throws GeneralSecurityException {
        c cVar;
        String str2 = this.f16533a;
        if (str2 != null && !str2.equals(str)) {
            throw new GeneralSecurityException(j.m("this client is bound to ", this.f16533a, ", cannot load keys bound to ", str));
        }
        try {
            synchronized (f16532b) {
                try {
                    cVar = new c(p.b(str));
                    byte[] bArrA = G.a(10);
                    byte[] bArr = new byte[0];
                    if (!Arrays.equals(bArrA, cVar.b(cVar.a(bArrA, bArr), bArr))) {
                        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return cVar;
        } catch (IOException e10) {
            throw new GeneralSecurityException(e10);
        }
    }
}
