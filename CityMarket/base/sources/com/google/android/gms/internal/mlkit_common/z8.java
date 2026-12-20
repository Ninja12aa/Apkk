package com.google.android.gms.internal.mlkit_common;

import Ed.C0610f;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import com.huawei.hms.support.log.HMSLog;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.LinkedHashMap;
import java.util.Set;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes.dex */
public final class z8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static y8 f19125a;

    public static String a(String str, byte[] bArr) {
        String str2;
        if (bArr == null || bArr.length == 0) {
            I8.W.f("hmsSdk", "encrypt: content is empty or null");
            return "";
        }
        try {
            return S8.c.a(e(bArr, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)))));
        } catch (NoSuchAlgorithmException unused) {
            str2 = "encrypt(): getInstance - No such algorithm,transformation";
            I8.W.f("hmsSdk", str2);
            return "";
        } catch (InvalidKeySpecException unused2) {
            str2 = "encrypt(): Invalid key specification";
            I8.W.f("hmsSdk", str2);
            return "";
        }
    }

    public static LinkedHashMap b(B8.d dVar) {
        LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
        Exception exc = dVar.f541m;
        if (exc != null) {
            linkedHashMapPack.put("error_code", ExceptionCode.getErrorCodeFromException(exc));
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, exc.getClass().getSimpleName());
            linkedHashMapPack.put("message", StringUtils.anonymizeMessage(exc.getMessage()));
        } else {
            linkedHashMapPack.put("error_code", dVar.f531c);
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, dVar.f537i);
        }
        try {
            linkedHashMapPack.put("domain", new URL(dVar.f542n).getHost());
        } catch (MalformedURLException e10) {
            Logger.w("HaReportHelper", "report host MalformedURLException", e10);
        }
        linkedHashMapPack.put("req_start_time", dVar.f533e);
        linkedHashMapPack.put("req_end_time", dVar.f534f);
        linkedHashMapPack.put("req_total_time", dVar.f532d);
        return linkedHashMapPack.getAll();
    }

    public static boolean c(String... strArr) {
        for (String str : strArr) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
        }
        return true;
    }

    public static byte[] d(Bundle bundle, String str) {
        try {
            byte[] byteArray = bundle.getByteArray(str);
            return byteArray == null ? new byte[0] : byteArray;
        } catch (Exception e10) {
            HMSLog.i(BundleUtil.TAG, "getByteArray exception" + e10.getMessage());
            return new byte[0];
        }
    }

    public static byte[] e(byte[] bArr, PublicKey publicKey) {
        String str;
        try {
            if (publicKey == null) {
                throw new UnsupportedEncodingException("The loaded public key is null");
            }
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
            cipher.init(1, publicKey);
            return cipher.doFinal(bArr);
        } catch (UnsupportedEncodingException unused) {
            str = "rsaEncrypt(): getBytes - Unsupported coding format!";
            I8.W.f("hmsSdk", str);
            return new byte[0];
        } catch (InvalidKeyException unused2) {
            str = "rsaEncrypt(): init - Invalid key!";
            I8.W.f("hmsSdk", str);
            return new byte[0];
        } catch (NoSuchAlgorithmException unused3) {
            str = "rsaEncrypt(): getInstance - No such algorithm,transformation";
            I8.W.f("hmsSdk", str);
            return new byte[0];
        } catch (BadPaddingException unused4) {
            str = "rsaEncrypt():False filling parameters!";
            I8.W.f("hmsSdk", str);
            return new byte[0];
        } catch (IllegalBlockSizeException unused5) {
            str = "rsaEncrypt(): doFinal - The provided block is not filled with";
            I8.W.f("hmsSdk", str);
            return new byte[0];
        } catch (NoSuchPaddingException unused6) {
            str = "rsaEncrypt():  No such filling parameters ";
            I8.W.f("hmsSdk", str);
            return new byte[0];
        }
    }

    public static final String f(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        sb2.append(C2978n.B(parameterTypes, "", "(", ")", p174kotlin.reflect.jvm.internal.e1.f31450a, 24));
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        sb2.append(C0610f.b(returnType));
        return sb2.toString();
    }

    public static String g(Bundle bundle, String str) {
        try {
            String string = bundle.getString(str);
            return string == null ? "" : string;
        } catch (Exception e10) {
            HMSLog.i(BundleUtil.TAG, "getString exception" + e10.getMessage());
            return "";
        }
    }

    public static final Object h(Set set, Enum r10, Enum r11, Enum r12, boolean z10) {
        Set setL0;
        Enum r13;
        if (!z10) {
            if (r12 != null && (setL0 = CollectionsKt.l0(p174kotlin.collections.O.g(set, r12))) != null) {
                set = setL0;
            }
            return CollectionsKt.a0(set);
        }
        if (set.contains(r10)) {
            r13 = r10;
        } else {
            r13 = set.contains(r11) ? r11 : null;
        }
        if (Intrinsics.a(r13, r10) && Intrinsics.a(r12, r11)) {
            return null;
        }
        return r12 == null ? r13 : r12;
    }

    public static int i(int i10) {
        int[] iArr = {1, 2, 3};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 1;
    }

    public static void j(int i10, int i11) {
        String strZ;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                strZ = B8.h.z("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(Dc.a.k(i11, "negative size: "));
                }
                strZ = B8.h.z("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(strZ);
        }
    }

    public static void k(int i10, Object[] objArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(Dc.a.k(i11, "at index "));
            }
        }
    }

    public static synchronized o8 l() {
        o8 o8Var;
        Z7 z10 = new Z7();
        z10.f18756a = "common";
        z10.f18757b = true;
        byte b10 = (byte) (z10.f18759d | 1);
        z10.f18758c = 1;
        z10.f18759d = (byte) (b10 | 2);
        C2008b8 c2008b8A = z10.a();
        synchronized (z8.class) {
            try {
                if (f19125a == null) {
                    f19125a = new y8(null);
                }
                o8Var = (o8) f19125a.get(c2008b8A);
            } catch (Throwable th) {
                throw th;
            }
        }
        return o8Var;
        return o8Var;
    }

    public static void m(int i10, int i11, int i12) {
        String strN;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strN = n(i10, i12, "start index");
            } else {
                strN = (i11 < 0 || i11 > i12) ? n(i11, i12, "end index") : B8.h.z("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strN);
        }
    }

    public static String n(int i10, int i11, String str) {
        if (i10 < 0) {
            return B8.h.z("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return B8.h.z("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(Dc.a.k(i11, "negative size: "));
    }
}
