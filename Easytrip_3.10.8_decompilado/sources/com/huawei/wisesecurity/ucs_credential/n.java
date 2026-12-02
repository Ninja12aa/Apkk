package com.huawei.wisesecurity.ucs_credential;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.internal.security.CertificateUtil;
import com.huawei.wisesecurity.kfs.crypto.cipher.CipherAlg;
import com.huawei.wisesecurity.kfs.crypto.key.AESKeyStoreKeyManager;
import com.huawei.wisesecurity.kfs.util.RandomUtil;
import com.huawei.wisesecurity.ucs.common.exception.UcsException;
import com.huawei.wisesecurity.ucs.common.utils.SpUtil;
import com.huawei.wisesecurity.ucs.common.utils.StringUtil;
import com.huawei.wisesecurity.ucs.credential.entity.EcKeyPair;
import com.huawei.wisesecurity.ucs.credential.nativelib.UcsLib;

/* loaded from: classes5.dex */
public class n {
    public static EcKeyPair a(Context context) throws UcsException {
        try {
            return b(context);
        } catch (UcsException unused) {
            EcKeyPair generateEcKeyPair = UcsLib.generateEcKeyPair(context);
            if (generateEcKeyPair == null) {
                throw new UcsException(1022L, "key is null");
            }
            if (m0.d == null) {
                m0.d = new AESKeyStoreKeyManager();
            }
            m0 m0Var = (m0) m0.b;
            m0Var.a("ucs_aes_alias_rootKey");
            byte[] generateRandomBytes = RandomUtil.generateRandomBytes(CipherAlg.AES_GCM.getIvLen());
            m0Var.a = generateRandomBytes;
            SpUtil.putString("ucs_ec_credential_enc_sp_key", StringUtil.base64EncodeToString(generateRandomBytes, 2) + CertificateUtil.DELIMITER + StringUtil.base64EncodeToString(m0Var.b("ucs_aes_alias_rootKey", generateEcKeyPair.getPublicKey()), 10) + CertificateUtil.DELIMITER + StringUtil.base64EncodeToString(m0Var.b("ucs_aes_alias_rootKey", generateEcKeyPair.getPrivateKey()), 10), context);
            return generateEcKeyPair;
        }
    }

    public static void a(EcKeyPair ecKeyPair) {
        byte[] privateKey = ecKeyPair.getPrivateKey();
        if (privateKey == null) {
            return;
        }
        int length = privateKey.length;
        for (int i = 0; i < length; i++) {
            privateKey[i] = 0;
        }
    }

    public static EcKeyPair b(Context context) throws UcsException {
        EcKeyPair.Builder newBuilder = EcKeyPair.newBuilder();
        String string = SpUtil.getString("ucs_ec_credential_enc_sp_key", "", context);
        if (TextUtils.isEmpty(string)) {
            throw new UcsException(1022L, "no cache key");
        }
        String[] split = string.split(CertificateUtil.DELIMITER);
        if (split.length != 3) {
            throw new UcsException(1022L, "invalid cache key");
        }
        if (m0.d == null) {
            m0.d = new AESKeyStoreKeyManager();
        }
        m0 m0Var = (m0) m0.b;
        m0Var.a("ucs_aes_alias_rootKey");
        m0Var.a = StringUtil.base64Decode(split[0], 2);
        byte[] a = m0Var.a("ucs_aes_alias_rootKey", StringUtil.base64Decode(split[1], 10));
        byte[] a2 = m0Var.a("ucs_aes_alias_rootKey", StringUtil.base64Decode(split[2], 10));
        newBuilder.publicKey(a);
        newBuilder.privateKey(a2);
        return newBuilder.build();
    }
}
