package com.huawei.wisesecurity.ucs_credential;

import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import com.huawei.wisesecurity.ucs.common.exception.UcsException;
import com.huawei.wisesecurity.ucs.common.utils.StringUtil;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;

/* loaded from: classes5.dex */
public class c0 {
    public static boolean a(Certificate[] certificateArr) throws UcsException {
        String str;
        if (certificateArr == null || certificateArr.length <= 0) {
            throw new UcsException(1022L, "isRootCertSupport params certificates is null!");
        }
        Certificate certificate = certificateArr[certificateArr.length - 1];
        if (certificate == null) {
            throw new UcsException(1022L, "params certificate is null!");
        }
        try {
            int i = 0;
            String[] split = g.a(StringUtil.base64EncodeToString(certificate.getEncoded(), 0)).getSubjectDN().getName().split(LogWriteConstants.SPLIT);
            int length = split.length;
            while (true) {
                if (i >= length) {
                    str = null;
                    break;
                }
                String str2 = split[i];
                if (str2.startsWith("CN=")) {
                    str = str2.substring("CN=".length());
                    break;
                }
                i++;
            }
            return "Android Keystore Software Attestation Root".equals(str);
        } catch (CertificateEncodingException e) {
            StringBuilder a = f.a("get certificate param fail: ");
            a.append(e.getMessage());
            throw new UcsException(1022L, a.toString());
        }
    }
}
