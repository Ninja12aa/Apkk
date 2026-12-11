package com.google.firebase.perf.util;

import a5.o;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.firebase.perf.logging.AndroidLogger;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.C1346A;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import v5.c;
import v5.d;

/* loaded from: classes.dex */
public class Utils {
    private static Boolean isDebugLoggingEnabled;

    public static int bufferToInt(byte[] bArr) {
        int i5 = 0;
        for (int i6 = 0; i6 < 4 && i6 < bArr.length; i6++) {
            i5 |= (bArr[i6] & 255) << (i6 * 8);
        }
        return i5;
    }

    public static void checkArgument(boolean z2, String str) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static boolean isDebugLoggingEnabled(Context context) {
        Boolean bool = isDebugLoggingEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean valueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            isDebugLoggingEnabled = valueOf;
            return valueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e6) {
            AndroidLogger.getInstance().debug("No perf logcat meta data found " + e6.getMessage());
            return false;
        }
    }

    public static int saturatedIntCast(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static String stripSensitiveInfo(String str) {
        d dVar;
        String substring;
        String substring2;
        String substring3;
        String substring4;
        l.f(str, "<this>");
        try {
            dVar = C1346A.b(str);
        } catch (IllegalArgumentException unused) {
            dVar = null;
        }
        if (dVar == null) {
            return str;
        }
        c cVar = new c();
        String scheme = dVar.f12251a;
        cVar.f12242a = scheme;
        int length = dVar.f12252b.length();
        String str2 = dVar.f12258h;
        if (length == 0) {
            substring = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } else {
            int length2 = scheme.length() + 3;
            substring = str2.substring(length2, w5.a.a(length2, str2.length(), str2, ":@"));
            l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        cVar.f12243b = substring;
        if (dVar.f12253c.length() == 0) {
            substring2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } else {
            substring2 = str2.substring(o.f(str2, ':', scheme.length() + 3, 4) + 1, o.f(str2, '@', 0, 6));
            l.e(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        cVar.f12244c = substring2;
        cVar.f12245d = dVar.f12254d;
        l.f(scheme, "scheme");
        int i5 = scheme.equals("http") ? 80 : scheme.equals("https") ? 443 : -1;
        int i6 = dVar.f12255e;
        cVar.f12246e = i6 != i5 ? i6 : -1;
        ArrayList arrayList = cVar.f12247f;
        arrayList.clear();
        int f6 = o.f(str2, '/', scheme.length() + 3, 4);
        int a3 = w5.a.a(f6, str2.length(), str2, "?#");
        ArrayList arrayList2 = new ArrayList();
        while (f6 < a3) {
            int i7 = f6 + 1;
            int b2 = w5.a.b(str2, '/', i7, a3);
            String substring5 = str2.substring(i7, b2);
            l.e(substring5, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList2.add(substring5);
            f6 = b2;
        }
        arrayList.addAll(arrayList2);
        if (dVar.f12256f == null) {
            substring3 = null;
        } else {
            int f7 = o.f(str2, '?', 0, 6) + 1;
            substring3 = str2.substring(f7, w5.a.b(str2, '#', f7, str2.length()));
            l.e(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        cVar.f12248g = substring3 != null ? C1346A.f(C1346A.a(substring3, 0, 0, " \"'<>#", 211)) : null;
        if (dVar.f12257g == null) {
            substring4 = null;
        } else {
            substring4 = str2.substring(o.f(str2, '#', 0, 6) + 1);
            l.e(substring4, "this as java.lang.String).substring(startIndex)");
        }
        cVar.f12249h = substring4;
        cVar.f12243b = C1346A.a(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        cVar.f12244c = C1346A.a(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING, 0, 0, " \"':;<=>@[]^`{}|/\\?#", 251);
        cVar.f12248g = null;
        cVar.f12249h = null;
        return cVar.toString();
    }

    public static String truncateURL(String str, int i5) {
        d dVar;
        int lastIndexOf;
        if (str.length() <= i5) {
            return str;
        }
        if (str.charAt(i5) == '/') {
            return str.substring(0, i5);
        }
        try {
            dVar = C1346A.b(str);
        } catch (IllegalArgumentException unused) {
            dVar = null;
        }
        if (dVar == null) {
            return str.substring(0, i5);
        }
        int length = dVar.f12251a.length() + 3;
        String str2 = dVar.f12258h;
        int f6 = o.f(str2, '/', length, 4);
        String substring = str2.substring(f6, w5.a.a(f6, str2.length(), str2, "?#"));
        l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return (substring.lastIndexOf(47) < 0 || (lastIndexOf = str.lastIndexOf(47, i5 + (-1))) < 0) ? str.substring(0, i5) : str.substring(0, lastIndexOf);
    }
}
