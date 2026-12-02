package com.huawei.wisesecurity.ucs_credential;

import android.text.TextUtils;
import com.huawei.wisesecurity.kfs.crypto.key.ECKeyStoreKeyManager;
import com.huawei.wisesecurity.kfs.crypto.key.KeyGenerateParam;
import com.huawei.wisesecurity.kfs.crypto.key.KeyStoreKeyManager;
import com.huawei.wisesecurity.kfs.crypto.key.KeyStoreProvider;
import com.huawei.wisesecurity.kfs.crypto.key.KfsKeyPurpose;
import com.huawei.wisesecurity.kfs.crypto.signer.KfsSigner;
import com.huawei.wisesecurity.kfs.crypto.signer.SignAlg;
import com.huawei.wisesecurity.kfs.crypto.signer.ec.ECSigner;
import com.huawei.wisesecurity.kfs.exception.KfsException;
import com.huawei.wisesecurity.ucs.common.exception.UcsKeyStoreException;
import com.huawei.wisesecurity.ucs.common.log.LogUcs;
import com.huawei.wisesecurity.ucs.credential.entity.UcsKeyStoreProvider;
import java.security.cert.Certificate;

/* loaded from: classes5.dex */
public class n0 implements o0 {
    public static KeyStoreKeyManager a;
    public static final o0 b = new n0();
    public static final Object c = new Object();

    public void a(String str) throws UcsKeyStoreException {
        try {
            if (a.hasAlias(str)) {
                LogUcs.i("KeyStoreManager", "the alias exists", new Object[0]);
                return;
            }
            try {
                a.generate(new KeyGenerateParam.Builder().alias(str).purpose(KfsKeyPurpose.PURPOSE_SIGN).keyLen(256).build());
            } catch (KfsException e) {
                LogUcs.e("KeyStoreManager", l0.a(e, f.a("generateKeyPair failed, ")), new Object[0]);
                throw new UcsKeyStoreException(l0.a(e, f.a("generateKeyPair failed , exception ")));
            }
        } catch (KfsException e2) {
            LogUcs.e("KeyStoreManager", l0.a(e2, f.a("containsAlias failed, ")), new Object[0]);
            throw new UcsKeyStoreException(l0.a(e2, f.a("containsAlias failed , exception ")));
        }
    }

    @Override // com.huawei.wisesecurity.ucs_credential.o0
    public byte[] a(String str, String str2) throws UcsKeyStoreException {
        byte[] sign;
        synchronized (c) {
            try {
                try {
                    sign = ((KfsSigner) new ECSigner.Builder(a.getProvider()).withAlg(SignAlg.ECDSA).withKeyStoreAlias(str).build()).getSignHandler().from(str2).sign();
                } catch (KfsException e) {
                    LogUcs.e("KeyStoreManager", "doSign failed, " + e.getMessage(), new Object[0]);
                    throw new UcsKeyStoreException("doSign failed , exception " + e.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sign;
    }

    public void b(UcsKeyStoreProvider ucsKeyStoreProvider) throws UcsKeyStoreException {
        String name = ucsKeyStoreProvider.getName();
        KeyStoreProvider keyStoreProvider = KeyStoreProvider.ANDROID_KEYSTORE;
        if (!TextUtils.equals(name, keyStoreProvider.getName())) {
            keyStoreProvider = KeyStoreProvider.HUAWEI_KEYSTORE;
        }
        a = new ECKeyStoreKeyManager(keyStoreProvider);
    }

    public Certificate[] b(String str) throws UcsKeyStoreException {
        try {
            return a.getCertificateChain(str);
        } catch (KfsException e) {
            LogUcs.e("KeyStoreManager", l0.a(e, f.a("getCertificateChain failed, ")), new Object[0]);
            throw new UcsKeyStoreException(l0.a(e, f.a("getCertificateChain failed , exception ")));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
    
        if (r0 != r2) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o0 a(UcsKeyStoreProvider ucsKeyStoreProvider) throws UcsKeyStoreException {
        KeyStoreKeyManager keyStoreKeyManager = a;
        if (keyStoreKeyManager != null) {
            KeyStoreProvider provider = keyStoreKeyManager.getProvider();
            String name = ucsKeyStoreProvider.getName();
            KeyStoreProvider keyStoreProvider = KeyStoreProvider.ANDROID_KEYSTORE;
            if (!TextUtils.equals(name, keyStoreProvider.getName())) {
                keyStoreProvider = KeyStoreProvider.HUAWEI_KEYSTORE;
            }
        }
        ((n0) b).b(ucsKeyStoreProvider);
        return b;
    }
}
