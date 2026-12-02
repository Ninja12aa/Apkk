package com.huawei.wisesecurity.ucs.credential.nativelib;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import com.huawei.wisesecurity.ucs.common.exception.UcsException;
import com.huawei.wisesecurity.ucs.common.log.LogUcs;
import com.huawei.wisesecurity.ucs.credential.entity.EcKeyPair;
import com.huawei.wisesecurity.ucs_credential.f;
import com.huawei.wisesecurity.ucs_credential.h;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class UcsLib {
    private static final String LIB_NAME = "ucs-credential";
    private static final long NATIVE_VERIFY_SIGNATURE_FAIL = 60000;
    private static final String TAG = "UcsLib";
    private static volatile boolean flag = false;
    private static volatile boolean updateRootKeyFlag = false;
    private static final Charset UTF_8 = StandardCharsets.UTF_8;
    private static final Object CA_LOCK = new Object();

    /* loaded from: classes5.dex */
    public static class OutputParam {
        public byte[] bytes = null;
        public byte[] secondBytes = null;
        public byte[] thirdBytes = null;
    }

    public static void checkNativeLibrary() throws UcsException {
        if (flag) {
            return;
        }
        String loadLibrary = loadLibrary();
        if (flag) {
            return;
        }
        throw new UcsException(UcsErrorCode.LOAD_LIBRARY_ERROR, "UCS load library error : " + loadLibrary);
    }

    public static boolean checkPkgNameCertFP(Context context, String str, String str2, StringBuilder sb) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            str3 = "appPkgName is null.";
        } else {
            if (!TextUtils.isEmpty(str2)) {
                OutputParam newOutputParam = newOutputParam();
                long nativeCheckPkgNameCertFP = nativeCheckPkgNameCertFP(context, str.getBytes(StandardCharsets.UTF_8), str2.getBytes(StandardCharsets.UTF_8), newOutputParam);
                if (nativeCheckPkgNameCertFP != 0) {
                    sb.append(getErrorMessage(newOutputParam, ""));
                }
                return nativeCheckPkgNameCertFP == 0;
            }
            str3 = "appCertFP is null.";
        }
        sb.append(str3);
        return false;
    }

    public static byte[] decryptKek(byte[] bArr, int i) throws UcsException {
        OutputParam newOutputParam = newOutputParam();
        long nativeDecryptKek = nativeDecryptKek(bArr, i, newOutputParam);
        if (nativeDecryptKek == 0) {
            return newOutputParam.bytes;
        }
        String errorMessage = getErrorMessage(newOutputParam, "Fail to decryptKek");
        throw h.a(TAG, errorMessage, new Object[0], nativeDecryptKek, errorMessage);
    }

    public static byte[] decryptKekWithEc(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws UcsException {
        OutputParam newOutputParam = newOutputParam();
        long nativeDecryptKekWithEc = nativeDecryptKekWithEc(bArr, i, bArr2, bArr3, bArr4, newOutputParam);
        if (nativeDecryptKekWithEc == 0) {
            return newOutputParam.bytes;
        }
        String errorMessage = getErrorMessage(newOutputParam, "Fail to decryptKekWithEc");
        throw h.a(TAG, errorMessage, new Object[0], nativeDecryptKekWithEc, errorMessage);
    }

    public static byte[] genReqJws(Context context, String str, String str2, int i, int i2) throws UcsException {
        String str3 = str == null ? "" : str;
        if (context == null) {
            throw new UcsException(UcsErrorCode.PARAM_ILLEGAL, "context cannot empty..");
        }
        if (TextUtils.isEmpty(str2)) {
            throw new UcsException(UcsErrorCode.PARAM_ILLEGAL, "packageName cannot empty..");
        }
        String valueOf = String.valueOf(i2);
        OutputParam newOutputParam = newOutputParam();
        long nativeGenReqJws = nativeGenReqJws(context, str3.getBytes(StandardCharsets.UTF_8), str2.getBytes(StandardCharsets.UTF_8), i, valueOf.getBytes(StandardCharsets.UTF_8), newOutputParam);
        if (nativeGenReqJws == 0) {
            return newOutputParam.bytes;
        }
        String errorMessage = getErrorMessage(newOutputParam, "Fail to genReqJws");
        throw h.a(TAG, errorMessage, new Object[0], nativeGenReqJws, errorMessage);
    }

    public static EcKeyPair generateEcKeyPair(Context context) throws UcsException {
        OutputParam newOutputParam = newOutputParam();
        long nativeGenerateEcKeyPair = nativeGenerateEcKeyPair(context, newOutputParam);
        if (nativeGenerateEcKeyPair == 0) {
            return EcKeyPair.newBuilder().publicKey(newOutputParam.bytes).privateKey(newOutputParam.secondBytes).build();
        }
        String errorMessage = getErrorMessage(newOutputParam, "Fail to nativeGenerateEcKeyPair");
        throw h.a(TAG, errorMessage, new Object[0], nativeGenerateEcKeyPair, errorMessage);
    }

    private static String getErrorMessage(OutputParam outputParam, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(", ");
        byte[] bArr = outputParam.thirdBytes;
        sb.append(bArr != null ? new String(bArr, StandardCharsets.UTF_8) : "errorLog is null.");
        return sb.toString();
    }

    public static List<String> getPkgNameCertFP(Context context) throws UcsException {
        ArrayList arrayList = new ArrayList();
        OutputParam newOutputParam = newOutputParam();
        long nativeGetPkgNameCertFP = nativeGetPkgNameCertFP(context, newOutputParam);
        if (nativeGetPkgNameCertFP != 0) {
            String errorMessage = getErrorMessage(newOutputParam, "Fail to getPkgNameCertFP");
            throw h.a(TAG, errorMessage, new Object[0], nativeGetPkgNameCertFP, errorMessage);
        }
        arrayList.add(new String(newOutputParam.bytes, StandardCharsets.UTF_8));
        arrayList.add(new String(newOutputParam.secondBytes, StandardCharsets.UTF_8));
        return arrayList;
    }

    private static native long getSoVersion();

    public static boolean isRootKeyUpdated() {
        return updateRootKeyFlag;
    }

    public static synchronized String loadLibrary() {
        String str;
        synchronized (UcsLib.class) {
            str = "";
            if (!flag) {
                try {
                    System.loadLibrary(LIB_NAME);
                    LogUcs.i(TAG, "load lib {0} success", LIB_NAME);
                    flag = true;
                } catch (Throwable th) {
                    StringBuilder a = f.a("load lib ucs-credential error : ");
                    a.append(th.getMessage());
                    str = a.toString();
                    LogUcs.e(TAG, str, new Object[0]);
                }
            }
        }
        return str;
    }

    private static native long nativeCheckPkgNameCertFP(Context context, byte[] bArr, byte[] bArr2, OutputParam outputParam);

    private static native long nativeDecryptKek(byte[] bArr, int i, OutputParam outputParam);

    private static native long nativeDecryptKekWithEc(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4, OutputParam outputParam);

    private static native long nativeGenReqJws(Context context, byte[] bArr, byte[] bArr2, long j, byte[] bArr3, OutputParam outputParam);

    private static native long nativeGenerateEcKeyPair(Context context, OutputParam outputParam);

    private static native long nativeGetPkgNameCertFP(Context context, OutputParam outputParam);

    public static OutputParam newOutputParam() {
        return new OutputParam();
    }

    public static long ucsGetSoVersion() {
        return getSoVersion();
    }

    public static void ucsUpdateRootKey(byte[] bArr, int i) throws UcsException {
        synchronized (CA_LOCK) {
            OutputParam newOutputParam = newOutputParam();
            long updateRootKey = updateRootKey(bArr, i, newOutputParam);
            updateRootKeyFlag = updateRootKey == 0;
            if (updateRootKey != 0) {
                String errorMessage = getErrorMessage(newOutputParam, "Fail to updateRootKey");
                LogUcs.e(TAG, errorMessage, new Object[0]);
                throw new UcsException(UcsErrorCode.LOAD_KEY_COMPONENT_ERROR, errorMessage);
            }
        }
    }

    private static native long updateRootKey(byte[] bArr, int i, OutputParam outputParam);
}
