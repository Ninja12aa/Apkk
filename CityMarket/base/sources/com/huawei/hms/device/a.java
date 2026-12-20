package com.huawei.hms.device;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.support.log.common.Base64;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.IOUtils;
import java.io.ByteArrayInputStream;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: X509CertUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static X509Certificate a(Context context) {
        byte[] assetsFile = IOUtils.readAssetsFile(context.getAssets(), "base_hms_app_root.cer");
        if (assetsFile != null && assetsFile.length != 0) {
            return a(assetsFile);
        }
        HMSLog.e("X509CertUtil", "Get root cert is invalid.");
        HMSPackageManager.getInstance(context).setUseOldCertificate(true);
        return null;
    }

    public static X509Certificate a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return a(Base64.decode(str));
        } catch (IllegalArgumentException e10) {
            HMSLog.e("X509CertUtil", "getCert failed : " + e10.getMessage());
            return null;
        }
    }

    public static X509Certificate a(byte[] bArr) {
        if (bArr == null) {
            HMSLog.e("X509CertUtil", "Failed to get cert, params is invalid.");
            return null;
        }
        try {
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(bArr));
            if (certificateGenerateCertificate instanceof X509Certificate) {
                return (X509Certificate) certificateGenerateCertificate;
            }
            HMSLog.e("X509CertUtil", "Failed to get cert, certificate is invalid.");
            return null;
        } catch (CertificateException e10) {
            HMSLog.e("X509CertUtil", "Failed to get cert: " + e10.getMessage());
        }
    }

    public static boolean a(X509Certificate x509Certificate) {
        if (x509Certificate == null || x509Certificate.getBasicConstraints() == -1) {
            return false;
        }
        boolean[] keyUsage = x509Certificate.getKeyUsage();
        if (5 < keyUsage.length) {
            return keyUsage[5];
        }
        return false;
    }

    public static boolean a(X509Certificate x509Certificate, String str) {
        return b(x509Certificate, "CN", str);
    }

    public static boolean a(X509Certificate x509Certificate, String str, String str2) {
        try {
            return a(x509Certificate, str.getBytes("UTF-8"), Base64.decode(str2));
        } catch (UnsupportedEncodingException | IllegalArgumentException e10) {
            p246p8.a.k(e10, new StringBuilder(" plainText exception: "), "X509CertUtil");
            return false;
        }
    }

    public static boolean a(X509Certificate x509Certificate, List<X509Certificate> list) {
        if (list == null || list.size() == 0) {
            HMSLog.e("X509CertUtil", "certChain is null,verify failed ");
            return false;
        }
        if (x509Certificate == null) {
            HMSLog.e("X509CertUtil", "rootCert is null,verify failed ");
            return false;
        }
        PublicKey publicKey = x509Certificate.getPublicKey();
        for (X509Certificate x509Certificate2 : list) {
            if (x509Certificate2 != null) {
                try {
                    x509Certificate2.checkValidity();
                    x509Certificate2.verify(publicKey);
                    publicKey = x509Certificate2.getPublicKey();
                } catch (InvalidKeyException | NoSuchAlgorithmException | NoSuchProviderException | SignatureException | CertificateException e10) {
                    HMSLog.e("X509CertUtil", "verify failed " + e10.getMessage());
                }
            }
            return false;
        }
        return a(list);
    }

    public static boolean a(X509Certificate x509Certificate, byte[] bArr, byte[] bArr2) {
        try {
            Signature signature = Signature.getInstance(x509Certificate.getSigAlgName());
            signature.initVerify(x509Certificate.getPublicKey());
            signature.update(bArr);
            return signature.verify(bArr2);
        } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException e10) {
            HMSLog.e("X509CertUtil", "failed checkSignature : " + e10.getMessage());
            return false;
        }
    }

    public static boolean a(List<X509Certificate> list) {
        for (int i10 = 0; i10 < list.size() - 1; i10++) {
            if (!a(list.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static List<X509Certificate> b(String str) {
        List listEmptyList;
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 1) {
                listEmptyList = Collections.emptyList();
            } else {
                int length = jSONArray.length();
                if (jSONArray.length() > 3) {
                    length = 3;
                }
                ArrayList arrayList = new ArrayList(length);
                for (int i10 = 0; i10 < length; i10++) {
                    arrayList.add(jSONArray.getString(i10));
                }
                listEmptyList = arrayList;
            }
        } catch (JSONException e10) {
            HMSLog.e("X509CertUtil", "Failed to getCertChain: " + e10.getMessage());
            listEmptyList = Collections.emptyList();
        }
        return b((List<String>) listEmptyList);
    }

    public static List<X509Certificate> b(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            X509Certificate x509CertificateA = a(it.next());
            if (x509CertificateA != null) {
                arrayList.add(x509CertificateA);
            }
        }
        return arrayList;
    }

    public static boolean b(X509Certificate x509Certificate, String str) {
        return b(x509Certificate, "OU", str);
    }

    public static boolean b(X509Certificate x509Certificate, String str, String str2) {
        String strSubstring;
        if (x509Certificate == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        String name = x509Certificate.getSubjectDN().getName();
        int iIndexOf = name.toUpperCase(Locale.getDefault()).indexOf(str + ContainerUtils.KEY_VALUE_DELIMITER);
        if (iIndexOf == -1) {
            strSubstring = null;
        } else {
            int iIndexOf2 = name.indexOf(",", iIndexOf);
            strSubstring = iIndexOf2 != -1 ? name.substring(str.length() + iIndexOf + 1, iIndexOf2) : name.substring(str.length() + iIndexOf + 1);
        }
        return str2.equals(strSubstring);
    }
}
