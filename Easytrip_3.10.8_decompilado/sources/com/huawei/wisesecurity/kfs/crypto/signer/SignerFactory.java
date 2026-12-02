package com.huawei.wisesecurity.kfs.crypto.signer;

import com.huawei.wisesecurity.kfs.crypto.key.KeyStoreProvider;
import com.huawei.wisesecurity.kfs.crypto.signer.ec.ECSigner;
import com.huawei.wisesecurity.kfs.crypto.signer.hmac.HmacSigner;
import com.huawei.wisesecurity.kfs.crypto.signer.rsa.RSASigner;
import com.huawei.wisesecurity.kfs.exception.CryptoException;
import com.huawei.wisesecurity.ucs_credential.f;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: classes5.dex */
public class SignerFactory {

    /* renamed from: com.huawei.wisesecurity.kfs.crypto.signer.SignerFactory$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$huawei$wisesecurity$kfs$crypto$signer$SignAlg;

        static {
            int[] iArr = new int[SignAlg.values().length];
            $SwitchMap$com$huawei$wisesecurity$kfs$crypto$signer$SignAlg = iArr;
            try {
                iArr[SignAlg.RSA_SHA256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$huawei$wisesecurity$kfs$crypto$signer$SignAlg[SignAlg.RSA_SHA256_PSS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$huawei$wisesecurity$kfs$crypto$signer$SignAlg[SignAlg.ECDSA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$huawei$wisesecurity$kfs$crypto$signer$SignAlg[SignAlg.HMAC_SHA256.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private SignerFactory() {
    }

    public static KfsSigner getSigner(KeyStoreProvider keyStoreProvider, SignAlg signAlg, Key key, AlgorithmParameterSpec algorithmParameterSpec) throws CryptoException {
        int i = AnonymousClass1.$SwitchMap$com$huawei$wisesecurity$kfs$crypto$signer$SignAlg[signAlg.ordinal()];
        if (i == 1 || i == 2) {
            return (KfsSigner) new RSASigner.Builder(keyStoreProvider).withAlg(signAlg).withKey(key).withParameterSpec(algorithmParameterSpec).build();
        }
        if (i == 3) {
            return (KfsSigner) new ECSigner.Builder(keyStoreProvider).withAlg(signAlg).withKey(key).build();
        }
        if (i == 4) {
            return new HmacSigner.Builder(keyStoreProvider).withAlg(signAlg).withKey(key).build();
        }
        StringBuilder a = f.a("unsupported alg : ");
        a.append(signAlg.getTransformation());
        throw new CryptoException(a.toString());
    }

    public static KfsSigner getSigner(SignAlg signAlg, Key key, AlgorithmParameterSpec algorithmParameterSpec) throws CryptoException {
        return getSigner(KeyStoreProvider.ANDROID_KEYSTORE, signAlg, key, algorithmParameterSpec);
    }
}
