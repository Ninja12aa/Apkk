package androidx.security.crypto;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import androidx.datastore.preferences.protobuf.C1443e;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class MasterKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15964a;

    @Deprecated
    public enum KeyScheme {
        AES256_GCM
    }

    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15965a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public KeyGenParameterSpec f15966b;

        public a(Context context) {
            this(context, "_androidx_security_master_key_");
        }

        public a(Context context, String str) {
            context.getApplicationContext();
            this.f15965a = str;
        }

        public final MasterKey a() {
            if (this.f15966b == null) {
                throw new IllegalArgumentException("build() called before setKeyGenParameterSpec or setKeyScheme.");
            }
            if (KeyScheme.AES256_GCM == null) {
                this.f15966b = new KeyGenParameterSpec.Builder(this.f15965a, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build();
            }
            KeyGenParameterSpec keyGenParameterSpec = this.f15966b;
            if (keyGenParameterSpec == null) {
                throw new NullPointerException("KeyGenParameterSpec was null after build() check");
            }
            Object obj = androidx.security.crypto.a.f15967a;
            if (keyGenParameterSpec.getKeySize() != 256) {
                throw new IllegalArgumentException("invalid key size, want 256 bits got " + keyGenParameterSpec.getKeySize() + " bits");
            }
            if (!Arrays.equals(keyGenParameterSpec.getBlockModes(), new String[]{"GCM"})) {
                throw new IllegalArgumentException("invalid block mode, want GCM got " + Arrays.toString(keyGenParameterSpec.getBlockModes()));
            }
            if (keyGenParameterSpec.getPurposes() != 3) {
                throw new IllegalArgumentException("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got " + keyGenParameterSpec.getPurposes());
            }
            if (!Arrays.equals(keyGenParameterSpec.getEncryptionPaddings(), new String[]{"NoPadding"})) {
                throw new IllegalArgumentException("invalid padding mode, want NoPadding got " + Arrays.toString(keyGenParameterSpec.getEncryptionPaddings()));
            }
            if (keyGenParameterSpec.isUserAuthenticationRequired() && keyGenParameterSpec.getUserAuthenticationValidityDurationSeconds() < 1) {
                throw new IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
            }
            synchronized (androidx.security.crypto.a.f15967a) {
                String keystoreAlias = keyGenParameterSpec.getKeystoreAlias();
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                if (!keyStore.containsAlias(keystoreAlias)) {
                    try {
                        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                        keyGenerator.init(keyGenParameterSpec);
                        keyGenerator.generateKey();
                    } catch (ProviderException e10) {
                        throw new GeneralSecurityException(e10.getMessage(), e10);
                    }
                }
            }
            return new MasterKey(keyGenParameterSpec.getKeystoreAlias(), this.f15966b);
        }

        public final void b(KeyGenParameterSpec keyGenParameterSpec) {
            String keystoreAlias = keyGenParameterSpec.getKeystoreAlias();
            String str = this.f15965a;
            if (str.equals(keystoreAlias)) {
                this.f15966b = keyGenParameterSpec;
            } else {
                StringBuilder sbQ = C1443e.q("KeyGenParamSpec's key alias does not match provided alias (", str, " vs ");
                sbQ.append(keyGenParameterSpec.getKeystoreAlias());
                throw new IllegalArgumentException(sbQ.toString());
            }
        }
    }

    public MasterKey(String str, Object obj) {
        this.f15964a = str;
    }

    public final String toString() {
        boolean zContainsAlias;
        StringBuilder sb2 = new StringBuilder("MasterKey{keyAlias=");
        String str = this.f15964a;
        sb2.append(str);
        sb2.append(", isKeyStoreBacked=");
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            zContainsAlias = keyStore.containsAlias(str);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
            zContainsAlias = false;
        }
        sb2.append(zContainsAlias);
        sb2.append("}");
        return sb2.toString();
    }
}
