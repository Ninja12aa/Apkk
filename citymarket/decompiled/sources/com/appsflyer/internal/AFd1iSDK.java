package com.appsflyer.internal;

import android.os.Process;
import android.text.TextUtils;
import android.view.ViewConfiguration;

/* loaded from: classes.dex */
public final class AFd1iSDK {
    private static int AFInAppEventParameterName = 0;
    private static int valueOf = 0;
    private static int values = 1;

    static {
        AFKeystoreWrapper();
        TextUtils.getOffsetAfter("", 0);
        ViewConfiguration.getLongPressTimeout();
        ViewConfiguration.getZoomControlsTimeout();
        int i10 = values + 125;
        AFInAppEventParameterName = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    private static AFb1kSDK AFInAppEventType(AFb1oSDK aFb1oSDK, String str, String str2, String str3) {
        String str4;
        if (str == null) {
            return new AFb1kSDK(aFb1oSDK.AFKeystoreWrapper == AFe1jSDK.DEFAULT, AFe1gSDK.NA);
        }
        Object[] objArr = new Object[1];
        AFKeystoreWrapper("\u0002\u0004�\uffff\uffff��\u0001\uffff\u0000�\u0004\uffff\u0003\uffff\ufffb\uffff\u000f\u0001\ufffe\u0000￼\u0001\u0001\u0000\uffff\u0001\f\u0000\u0002\u0001\u0010\u0000\f\u0002￼\ufffe\uffff\u0002\uffff\ufffe\u0002\u0002\u0002�￼\u0002\f�\u0000\uffff\ufffe�\f\ufffe\ufffe\u0002\ufffe\ufffe\u0001\u0002\u0001\ufffe\u0004", (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 54, (Process.myTid() >> 22) + 89, ((Process.getThreadPriority(0) + 20) >> 6) + 64, false, objArr);
        String intern = ((String) objArr[0]).intern();
        if (aFb1oSDK.AFKeystoreWrapper == AFe1jSDK.CUSTOM) {
            str4 = new StringBuilder(str2).reverse().toString();
        } else {
            str4 = "";
            str3 = intern;
        }
        boolean equals = AFKeystoreWrapper(new StringBuilder(str3).reverse().toString(), aFb1oSDK.AFInAppEventType, "android", "v1", str4).equals(str);
        return new AFb1kSDK(equals, equals ? AFe1gSDK.SUCCESS : AFe1gSDK.FAILURE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004f, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0051, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r6.length() < 12) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x002e, code lost:
    
        if (r6.length() < 120) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0056, code lost:
    
        return r6.substring(0, 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0043, code lost:
    
        r7 = com.appsflyer.internal.AFd1iSDK.values + 101;
        com.appsflyer.internal.AFd1iSDK.AFInAppEventParameterName = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004d, code lost:
    
        if ((r7 % 2) != 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String AFKeystoreWrapper(String str, String str2, String str3, String str4, String str5) {
        String AFInAppEventType;
        int i10 = AFInAppEventParameterName + 71;
        values = i10 % 128;
        if (i10 % 2 == 0) {
            String[] strArr = new String[4];
            strArr[1] = str2;
            strArr[0] = str3;
            strArr[4] = str4;
            strArr[3] = str5;
            strArr[4] = "";
            AFInAppEventType = AFb1vSDK.AFInAppEventType(AFb1vSDK.AFInAppEventType(strArr), str);
        } else {
            AFInAppEventType = AFb1vSDK.AFInAppEventType(AFb1vSDK.AFInAppEventType(str2, str3, str4, str5, ""), str);
        }
    }

    public final AFb1kSDK valueOf(AFb1oSDK aFb1oSDK, String str, String str2, String str3) {
        if (aFb1oSDK != null && str2 != null) {
            int i10 = values;
            int i11 = i10 + 1;
            AFInAppEventParameterName = i11 % 128;
            int i12 = i11 % 2;
            if (str3 != null) {
                int i13 = i10 + 31;
                AFInAppEventParameterName = i13 % 128;
                if (i13 % 2 == 0) {
                    return AFInAppEventType(aFb1oSDK, str, str2, str3);
                }
            }
        }
        return new AFb1kSDK(false, AFe1gSDK.INTERNAL_ERROR);
    }

    static void AFKeystoreWrapper() {
        valueOf = 36;
    }

    private static void AFKeystoreWrapper(String str, int i10, int i11, int i12, boolean z10, Object[] objArr) {
        String str2;
        char[] cArr = str;
        if (str != null) {
            cArr = str.toCharArray();
        }
        char[] cArr2 = cArr;
        synchronized (AFf1oSDK.AFKeystoreWrapper) {
            try {
                char[] cArr3 = new char[i12];
                AFf1oSDK.values = 0;
                while (true) {
                    int i13 = AFf1oSDK.values;
                    if (i13 >= i12) {
                        break;
                    }
                    AFf1oSDK.valueOf = cArr2[i13];
                    cArr3[AFf1oSDK.values] = (char) (AFf1oSDK.valueOf + i11);
                    int i14 = AFf1oSDK.values;
                    cArr3[i14] = (char) (cArr3[i14] - valueOf);
                    AFf1oSDK.values = i14 + 1;
                }
                if (i10 > 0) {
                    AFf1oSDK.AFInAppEventParameterName = i10;
                    char[] cArr4 = new char[i12];
                    System.arraycopy(cArr3, 0, cArr4, 0, i12);
                    int i15 = AFf1oSDK.AFInAppEventParameterName;
                    System.arraycopy(cArr4, 0, cArr3, i12 - i15, i15);
                    int i16 = AFf1oSDK.AFInAppEventParameterName;
                    System.arraycopy(cArr4, i16, cArr3, 0, i12 - i16);
                }
                if (z10) {
                    char[] cArr5 = new char[i12];
                    AFf1oSDK.values = 0;
                    while (true) {
                        int i17 = AFf1oSDK.values;
                        if (i17 >= i12) {
                            break;
                        }
                        cArr5[i17] = cArr3[(i12 - i17) - 1];
                        AFf1oSDK.values = i17 + 1;
                    }
                    cArr3 = cArr5;
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        objArr[0] = str2;
    }
}
