package com.huawei.wisesecurity.kfs.crypto.key;

import android.util.Log;
import com.huawei.wisesecurity.kfs.crypto.cipher.KfsCipher;
import com.huawei.wisesecurity.kfs.crypto.signer.KfsSigner;
import com.huawei.wisesecurity.kfs.exception.KfsException;
import com.huawei.wisesecurity.kfs.exception.KfsKeyStoreException;
import com.huawei.wisesecurity.kfs.exception.KfsValidationException;
import com.huawei.wisesecurity.kfs.util.HuksUtil;
import com.huawei.wisesecurity.kfs.util.RandomUtil;
import com.huawei.wisesecurity.kfs.validation.KfsValidator;
import com.huawei.wisesecurity.ucs_credential.e;
import com.huawei.wisesecurity.ucs_credential.f;
import java.io.IOException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Arrays;

/* loaded from: classes5.dex */
public abstract class KeyStoreKeyManager implements KfsKeyManager {
    private static final String TAG = "KeyStoreKeyManager";
    private KeyStore mKeyStore;
    private final KeyStoreProvider provider;

    public KeyStoreKeyManager() {
        this(KeyStoreProvider.ANDROID_KEYSTORE);
    }

    public KeyStoreKeyManager(KeyStoreProvider keyStoreProvider) {
        this.provider = keyStoreProvider;
    }

    private void clearKey(String str) throws KfsException {
        if (hasAlias(str)) {
            try {
                this.mKeyStore.deleteEntry(str);
                Log.i(TAG, "keyEntry: " + str + " removed");
            } catch (KeyStoreException e) {
                StringBuilder a = f.a("delete key entry failed, ");
                a.append(e.getMessage());
                throw new KfsException(a.toString());
            }
        }
    }

    @Override // com.huawei.wisesecurity.kfs.crypto.key.KfsKeyManager
    public void generate(KeyGenerateParam keyGenerateParam) throws KfsException {
        KfsValidator.validate(keyGenerateParam);
        validateParam(keyGenerateParam);
        generateKey(keyGenerateParam);
        try {
            validateKey(keyGenerateParam);
        } catch (KfsException e) {
            StringBuilder a = f.a("validate key failed, try to remove the key entry for alias:");
            a.append(keyGenerateParam.getAlias());
            Log.i(TAG, a.toString());
            clearKey(keyGenerateParam.getAlias());
            throw e;
        }
    }

    public abstract void generateKey(KeyGenerateParam keyGenerateParam) throws KfsException;

    @Override // com.huawei.wisesecurity.kfs.crypto.key.KfsKeyManager
    public Certificate[] getCertificateChain(String str) throws KfsException {
        initKeyStore();
        try {
            return this.mKeyStore.getCertificateChain(str);
        } catch (KeyStoreException e) {
            StringBuilder a = f.a("keystore get certificate chain failed, ");
            a.append(e.getMessage());
            throw new KfsException(a.toString());
        }
    }

    @Override // com.huawei.wisesecurity.kfs.crypto.key.KfsKeyManager
    public Key getKey(String str) throws KfsException {
        initKeyStore();
        try {
            return this.mKeyStore.getKey(str, null);
        } catch (KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException e) {
            StringBuilder a = f.a("keystore get key failed, ");
            a.append(e.getMessage());
            throw new KfsException(a.toString());
        }
    }

    @Override // com.huawei.wisesecurity.kfs.crypto.key.KfsKeyManager
    public PrivateKey getPrivateKey(String str) throws KfsException {
        initKeyStore();
        try {
            return (PrivateKey) this.mKeyStore.getKey(str, null);
        } catch (KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException e) {
            StringBuilder a = f.a("keystore get private key failed, ");
            a.append(e.getMessage());
            throw new KfsException(a.toString());
        }
    }

    public KeyStoreProvider getProvider() {
        return this.provider;
    }

    @Override // com.huawei.wisesecurity.kfs.crypto.key.KfsKeyManager
    public PublicKey getPublicKey(String str) throws KfsException {
        initKeyStore();
        try {
            return this.mKeyStore.getCertificate(str).getPublicKey();
        } catch (KeyStoreException e) {
            StringBuilder a = f.a("keystore get public key failed, ");
            a.append(e.getMessage());
            throw new KfsException(a.toString());
        }
    }

    @Override // com.huawei.wisesecurity.kfs.crypto.key.KfsKeyManager
    public boolean hasAlias(String str) throws KfsException {
        initKeyStore();
        try {
            return this.mKeyStore.containsAlias(str);
        } catch (KeyStoreException e) {
            StringBuilder a = f.a("keystore check alias failed, ");
            a.append(e.getMessage());
            throw new KfsException(a.toString());
        }
    }

    public void initKeyStore() throws KfsException {
        if (this.mKeyStore != null) {
            return;
        }
        if (getProvider() == KeyStoreProvider.HUAWEI_KEYSTORE) {
            HuksUtil.getInstance();
        }
        try {
            KeyStore keyStore = KeyStore.getInstance(this.provider.getName());
            this.mKeyStore = keyStore;
            keyStore.load(null);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            throw new KfsException(e.a(e, f.a("init keystore failed, ")));
        }
    }

    public void validateCrypto(KfsCipher kfsCipher) throws KfsException {
        byte[] generateRandomBytes = RandomUtil.generateRandomBytes(32);
        if (!Arrays.equals(generateRandomBytes, kfsCipher.getDecryptHandler().from(kfsCipher.getEncryptHandler().from(generateRandomBytes).to()).to())) {
            throw new KfsKeyStoreException("validate crypto key get bad result");
        }
    }

    public abstract void validateKey(KeyGenerateParam keyGenerateParam) throws KfsException;

    public abstract void validateParam(KeyGenerateParam keyGenerateParam) throws KfsValidationException;

    public void validateSign(KfsSigner kfsSigner) throws KfsException {
        byte[] generateRandomBytes = RandomUtil.generateRandomBytes(32);
        if (!kfsSigner.getVerifyHandler().fromData(generateRandomBytes).verify(kfsSigner.getSignHandler().from(generateRandomBytes).sign())) {
            throw new KfsKeyStoreException("validate sign key get bad result");
        }
    }
}
