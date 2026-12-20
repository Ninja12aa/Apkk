package com.appsflyer.internal;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.google.common.primitives.UnsignedBytes;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class AFb1vSDK {
    private static int AFInAppEventParameterName = 1;
    private static int[] AFKeystoreWrapper = {-1815311285, 446915435, 585259301, 377628692, 2141222969, 646207091, -1010794107, 1985613877, -778309031, 759454190, 466306802, -6450245, -1383058120, 647939426, -1443936831, -1510045815, 1737841876, -1679230969};
    private static int valueOf;

    public static String AFInAppEventParameterName(String str) {
        int i10 = valueOf + 49;
        AFInAppEventParameterName = i10 % 128;
        int i11 = i10 % 2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            messageDigest.update(str.getBytes());
            String values = values(messageDigest.digest());
            int i12 = valueOf + 81;
            AFInAppEventParameterName = i12 % 128;
            int i13 = i12 % 2;
            return values;
        } catch (Exception e10) {
            StringBuilder sb2 = new StringBuilder("Error turning ");
            sb2.append(str.substring(0, 6));
            sb2.append(".. to SHA-256");
            AFLogger.afErrorLog(sb2.toString(), e10);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String AFInAppEventType(String str) {
        String str2;
        int i10;
        int i11 = valueOf + 79;
        AFInAppEventParameterName = i11 % 128;
        String str3 = null;
        try {
        } catch (Exception e10) {
            e = e10;
        }
        if (i11 % 2 != 0) {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            str2 = valueOf(messageDigest.digest());
            i10 = valueOf + 13;
            AFInAppEventParameterName = i10 % 128;
            if (i10 % 2 == 0) {
                int i12 = 88 / 0;
            }
            return str2;
        }
        MessageDigest messageDigest2 = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_1);
        messageDigest2.reset();
        messageDigest2.update(str.getBytes("UTF-8"));
        String valueOf2 = valueOf(messageDigest2.digest());
        try {
            throw null;
        } catch (Exception e11) {
            str3 = valueOf2;
            e = e11;
            StringBuilder sb2 = new StringBuilder("Error turning ");
            sb2.append(str.substring(0, 6));
            sb2.append(".. to SHA1");
            AFLogger.afErrorLog(sb2.toString(), e);
            str2 = str3;
            i10 = valueOf + 13;
            AFInAppEventParameterName = i10 % 128;
            if (i10 % 2 == 0) {
            }
            return str2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String AFKeystoreWrapper(String str) {
        String str2;
        int i10;
        int i11 = AFInAppEventParameterName + 61;
        valueOf = i11 % 128;
        try {
            if (i11 % 2 != 0) {
                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                messageDigest.reset();
                messageDigest.update(str.getBytes("UTF-8"));
                str2 = valueOf(messageDigest.digest());
                try {
                    int i12 = 2 / 0;
                } catch (Exception e10) {
                    e = e10;
                    StringBuilder sb2 = new StringBuilder("Error turning ");
                    sb2.append(str.substring(0, 6));
                    sb2.append(".. to MD5");
                    AFLogger.afErrorLog(sb2.toString(), e);
                    i10 = AFInAppEventParameterName + 25;
                    valueOf = i10 % 128;
                    if (i10 % 2 != 0) {
                    }
                }
            } else {
                MessageDigest messageDigest2 = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                messageDigest2.reset();
                messageDigest2.update(str.getBytes("UTF-8"));
                str2 = valueOf(messageDigest2.digest());
            }
        } catch (Exception e11) {
            e = e11;
            str2 = null;
        }
        i10 = AFInAppEventParameterName + 25;
        valueOf = i10 % 128;
        if (i10 % 2 != 0) {
            return str2;
        }
        throw null;
    }

    private static String valueOf(byte[] bArr) {
        Formatter formatter = new Formatter();
        int i10 = AFInAppEventParameterName + 35;
        valueOf = i10 % 128;
        int i11 = i10 % 2;
        for (byte b10 : bArr) {
            formatter.format("%02x", Byte.valueOf(b10));
        }
        String obj = formatter.toString();
        formatter.close();
        int i12 = valueOf + 119;
        AFInAppEventParameterName = i12 % 128;
        int i13 = i12 % 2;
        return obj;
    }

    public static String values(Map<String, Object> map) {
        String str = (String) map.get("appsflyerKey");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        Object[] objArr = new Object[1];
        AFInAppEventParameterName(new int[]{1240096675, 2109534793, 88957417, 1409083108, 1826530872, -447563235}, 13 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr);
        sb2.append(map.get(((String) objArr[0]).intern()));
        String obj = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(obj);
        sb3.append(map.get("uid"));
        String obj2 = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(obj2);
        sb4.append(map.get("installDate"));
        String obj3 = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(obj3);
        sb5.append(map.get("counter"));
        String obj4 = sb5.toString();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(obj4);
        sb6.append(map.get("iaecounter"));
        String AFInAppEventType = AFInAppEventType(AFKeystoreWrapper(sb6.toString()));
        int i10 = AFInAppEventParameterName + 99;
        valueOf = i10 % 128;
        int i11 = i10 % 2;
        return AFInAppEventType;
    }

    private static void AFInAppEventParameterName(int[] iArr, int i10, Object[] objArr) {
        String str;
        synchronized (AFf1lSDK.AFInAppEventParameterName) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) AFKeystoreWrapper.clone();
                AFf1lSDK.AFInAppEventType = 0;
                while (true) {
                    int i11 = AFf1lSDK.AFInAppEventType;
                    if (i11 < iArr.length) {
                        int i12 = iArr[i11];
                        char c10 = (char) (i12 >> 16);
                        cArr[0] = c10;
                        char c11 = (char) i12;
                        cArr[1] = c11;
                        char c12 = (char) (iArr[i11 + 1] >> 16);
                        cArr[2] = c12;
                        char c13 = (char) iArr[i11 + 1];
                        cArr[3] = c13;
                        AFf1lSDK.values = (c10 << 16) + c11;
                        AFf1lSDK.AFKeystoreWrapper = (c12 << 16) + c13;
                        AFf1lSDK.values(iArr2);
                        for (int i13 = 0; i13 < 16; i13++) {
                            int i14 = AFf1lSDK.values ^ iArr2[i13];
                            AFf1lSDK.values = i14;
                            AFf1lSDK.AFKeystoreWrapper = AFf1lSDK.AFInAppEventParameterName(i14) ^ AFf1lSDK.AFKeystoreWrapper;
                            int i15 = AFf1lSDK.values;
                            AFf1lSDK.values = AFf1lSDK.AFKeystoreWrapper;
                            AFf1lSDK.AFKeystoreWrapper = i15;
                        }
                        int i16 = AFf1lSDK.values;
                        AFf1lSDK.values = AFf1lSDK.AFKeystoreWrapper;
                        AFf1lSDK.AFKeystoreWrapper = i16;
                        AFf1lSDK.AFKeystoreWrapper = i16 ^ iArr2[16];
                        AFf1lSDK.values ^= iArr2[17];
                        int i17 = AFf1lSDK.AFInAppEventType;
                        int i18 = AFf1lSDK.values;
                        cArr[0] = (char) (i18 >>> 16);
                        cArr[1] = (char) i18;
                        int i19 = AFf1lSDK.AFKeystoreWrapper;
                        cArr[2] = (char) (i19 >>> 16);
                        cArr[3] = (char) i19;
                        AFf1lSDK.values(iArr2);
                        int i20 = AFf1lSDK.AFInAppEventType;
                        cArr2[i20 << 1] = cArr[0];
                        cArr2[(i20 << 1) + 1] = cArr[1];
                        cArr2[(i20 << 1) + 2] = cArr[2];
                        cArr2[(i20 << 1) + 3] = cArr[3];
                        AFf1lSDK.AFInAppEventType = i20 + 2;
                    } else {
                        str = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        objArr[0] = str;
    }

    public static String AFInAppEventType(String str, String str2) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str2.getBytes(), "HmacSHA256"));
            String lowerCase = values(mac.doFinal(str.getBytes())).toLowerCase();
            int i10 = valueOf + 71;
            AFInAppEventParameterName = i10 % 128;
            if (i10 % 2 != 0) {
                return lowerCase;
            }
            throw null;
        } catch (InvalidKeyException | NoSuchAlgorithmException e10) {
            AFLogger.afErrorLog(e10.getMessage(), e10, true);
            return e10.getMessage();
        }
    }

    private static String values(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        int i10 = AFInAppEventParameterName + 7;
        valueOf = i10 % 128;
        int i11 = i10 % 2;
        for (byte b10 : bArr) {
            int i12 = valueOf + 31;
            AFInAppEventParameterName = i12 % 128;
            int i13 = i12 % 2;
            sb2.append(Integer.toString((b10 & UnsignedBytes.MAX_VALUE) + 256, 16).substring(1));
        }
        return sb2.toString();
    }

    public static boolean AFInAppEventParameterName(Map<String, Object> map, String[] strArr, AFc1ySDK aFc1ySDK) {
        if (map == null || map.isEmpty()) {
            return false;
        }
        for (String str : strArr) {
            if (!map.containsKey(str)) {
                int i10 = valueOf;
                int i11 = i10 + 91;
                AFInAppEventParameterName = i11 % 128;
                int i12 = i11 % 2;
                int i13 = i10 + 41;
                AFInAppEventParameterName = i13 % 128;
                if (i13 % 2 != 0) {
                    return false;
                }
                throw null;
            }
        }
        String str2 = (String) map.remove("sig");
        if (str2 == null) {
            int i14 = AFInAppEventParameterName + 7;
            valueOf = i14 % 128;
            return i14 % 2 != 0;
        }
        String AFKeystoreWrapper2 = AFc1ySDK.AFKeystoreWrapper();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new JSONObject(map));
        sb2.append(AFKeystoreWrapper2);
        return AFInAppEventType(sb2.toString(), AFb1sSDK.AFInAppEventType((WeakReference<Context>) new WeakReference(aFc1ySDK.AFInAppEventParameterName.valueOf))).equals(str2);
    }

    public static String AFInAppEventType(Map<String, Object> map) {
        String str = (String) map.get("appsflyerKey");
        Object[] objArr = new Object[1];
        AFInAppEventParameterName(new int[]{1240096675, 2109534793, 88957417, 1409083108, 1826530872, -447563235}, TextUtils.getOffsetBefore("", 0) + 12, objArr);
        String str2 = (String) map.get(((String) objArr[0]).intern());
        String str3 = (String) map.get("uid");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str.substring(0, 7));
        sb2.append(str3.substring(0, 7));
        sb2.append(str2.substring(str2.length() - 7));
        String AFInAppEventType = AFInAppEventType(sb2.toString());
        int i10 = valueOf + 41;
        AFInAppEventParameterName = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 49 / 0;
        }
        return AFInAppEventType;
    }

    public static String AFInAppEventType(String... strArr) {
        int i10 = valueOf + 83;
        AFInAppEventParameterName = i10 % 128;
        if (i10 % 2 == 0) {
            TextUtils.join("\u2063", strArr);
            throw null;
        }
        String join = TextUtils.join("\u2063", strArr);
        int i11 = AFInAppEventParameterName + 87;
        valueOf = i11 % 128;
        int i12 = i11 % 2;
        return join;
    }
}
