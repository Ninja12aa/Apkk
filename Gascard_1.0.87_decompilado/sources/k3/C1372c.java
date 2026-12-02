package k3;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import r3.q;
import r3.r;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: k3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1372c {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f11422b = new Object();

    /* renamed from: a, reason: collision with root package name */
    public KeyStore f11423a;

    public C1372c() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.f11423a = keyStore;
        } catch (IOException | GeneralSecurityException e5) {
            throw new IllegalStateException(e5);
        }
    }

    public static boolean a(String str) {
        C1372c c1372c = new C1372c();
        synchronized (f11422b) {
            try {
                if (!c1372c.d(str)) {
                    b(str);
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(String str) {
        String b6 = r.b(str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(b6, 3).setKeySize(RecognitionOptions.QR_CODE).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    public final synchronized C1371b c(String str) {
        C1371b c1371b;
        c1371b = new C1371b(r.b(str), this.f11423a);
        byte[] a6 = q.a(10);
        byte[] bArr = new byte[0];
        if (!Arrays.equals(a6, c1371b.b(c1371b.a(a6, bArr), bArr))) {
            throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
        }
        return c1371b;
    }

    public final synchronized boolean d(String str) {
        String b6;
        b6 = r.b(str);
        try {
        } catch (NullPointerException unused) {
            Log.w("c", "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.");
            try {
                try {
                    Thread.sleep((int) (Math.random() * 40.0d));
                } catch (InterruptedException unused2) {
                }
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f11423a = keyStore;
                keyStore.load(null);
                return this.f11423a.containsAlias(b6);
            } catch (IOException e5) {
                throw new GeneralSecurityException(e5);
            }
        }
        return this.f11423a.containsAlias(b6);
    }
}
