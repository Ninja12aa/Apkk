package com.huawei.wisesecurity.ucs_credential;

import android.content.Context;
import com.facebook.internal.security.CertificateUtil;
import com.huawei.wisesecurity.ucs.common.exception.UcsException;
import com.huawei.wisesecurity.ucs.common.log.LogUcs;
import com.huawei.wisesecurity.ucs.common.utils.SpUtil;
import com.huawei.wisesecurity.ucs.common.utils.StringUtil;
import com.huawei.wisesecurity.ucs.credential.Credential;
import com.huawei.wisesecurity.ucs.credential.entity.EcKeyPair;
import com.huawei.wisesecurity.ucs.credential.nativelib.UcsLib;

/* loaded from: classes5.dex */
public class y extends l {
    @Override // com.huawei.wisesecurity.ucs_credential.l
    public byte[] a(Credential credential, Context context) throws UcsException {
        try {
            String[] split = credential.getKekString().split(CertificateUtil.DELIMITER);
            if (split.length < 3) {
                LogUcs.e("KeyStoreECIESParseHandler", "EC kek doDecrypt failure. kek string invalid", new Object[0]);
                throw new UcsException(1020L, "EC kek doDecrypt failure. kek string invalid");
            }
            byte[] base64Decode = StringUtil.base64Decode(split[0], 0);
            byte[] base64Decode2 = StringUtil.base64Decode(split[1], 0);
            byte[] base64Decode3 = StringUtil.base64Decode(split[2], 0);
            EcKeyPair b = n.b(context);
            byte[] decryptKekWithEc = UcsLib.decryptKekWithEc(base64Decode3, 1, base64Decode, base64Decode2, b.getPrivateKey());
            if (decryptKekWithEc == null || decryptKekWithEc.length == 0) {
                LogUcs.e("KeyStoreECIESParseHandler", "KeyStore doDecrypt failure.", new Object[0]);
                throw new UcsException(1020L, "KeyStore doDecrypt failure.");
            }
            n.a(b);
            return decryptKekWithEc;
        } catch (UcsException e) {
            if (credential.getKekVersion() == 6) {
                d0.a(context);
            } else {
                SpUtil.putInt("ucs_ec_huks_sp_key_t", 0, context);
            }
            StringBuilder a = f.a("decrypt kek get exception : ");
            a.append(e.getMessage());
            String sb = a.toString();
            throw h.a("KeyStoreECIESParseHandler", sb, new Object[0], 1020L, sb);
        }
    }
}
