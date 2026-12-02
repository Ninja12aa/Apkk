package com.huawei.wisesecurity.kfs.crypto.cipher;

import com.huawei.wisesecurity.kfs.crypto.cipher.aes.AESCipher;
import com.huawei.wisesecurity.kfs.crypto.cipher.rsa.RSACipher;
import com.huawei.wisesecurity.kfs.crypto.key.KeyStoreProvider;
import com.huawei.wisesecurity.kfs.exception.CryptoException;
import com.huawei.wisesecurity.ucs_credential.f;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: classes5.dex */
public class CipherFactory {

    /* renamed from: com.huawei.wisesecurity.kfs.crypto.cipher.CipherFactory$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$huawei$wisesecurity$kfs$crypto$cipher$CipherAlg;

        static {
            int[] iArr = new int[CipherAlg.values().length];
            $SwitchMap$com$huawei$wisesecurity$kfs$crypto$cipher$CipherAlg = iArr;
            try {
                iArr[CipherAlg.AES_CBC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$huawei$wisesecurity$kfs$crypto$cipher$CipherAlg[CipherAlg.KEY_STORE_AES_CBC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$huawei$wisesecurity$kfs$crypto$cipher$CipherAlg[CipherAlg.AES_GCM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$huawei$wisesecurity$kfs$crypto$cipher$CipherAlg[CipherAlg.RSA_OAEP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private CipherFactory() {
    }

    public static KfsCipher getCipher(CipherAlg cipherAlg, Key key, byte[] bArr, AlgorithmParameterSpec algorithmParameterSpec) throws CryptoException {
        return getCipher(KeyStoreProvider.ANDROID_KEYSTORE, cipherAlg, key, bArr, algorithmParameterSpec);
    }

    public static KfsCipher getCipher(KeyStoreProvider keyStoreProvider, CipherAlg cipherAlg, Key key, byte[] bArr, AlgorithmParameterSpec algorithmParameterSpec) throws CryptoException {
        int i = AnonymousClass1.$SwitchMap$com$huawei$wisesecurity$kfs$crypto$cipher$CipherAlg[cipherAlg.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return new AESCipher.Builder(keyStoreProvider).withAlg(cipherAlg).withKey(key).withIv(bArr).build();
        }
        if (i == 4) {
            return new RSACipher.Builder(keyStoreProvider).withAlg(cipherAlg).withKey(key).withParameterSpec(algorithmParameterSpec).build();
        }
        StringBuilder a = f.a("unsupported alg : ");
        a.append(cipherAlg.getTransformation());
        throw new CryptoException(a.toString());
    }
}
