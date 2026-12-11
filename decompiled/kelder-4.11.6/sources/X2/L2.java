package X2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.File;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class L2 {
    public static final P1.c a(String str, String str2) {
        P1.c cVar = new P1.c();
        cVar.f2849b = P1.a.f2842U;
        Context a3 = H1.w.a();
        String str3 = null;
        try {
            PackageInfo packageInfo = a3.getPackageManager().getPackageInfo(a3.getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        cVar.f2851d = str3;
        cVar.f2852e = str;
        cVar.f2853f = str2;
        Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        cVar.f2854g = valueOf;
        StringBuffer stringBuffer = new StringBuffer("anr_log_");
        stringBuffer.append(String.valueOf(valueOf));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        kotlin.jvm.internal.l.e(stringBuffer2, "StringBuffer()\n         …)\n            .toString()");
        cVar.f2848a = stringBuffer2;
        return cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[LOOP:1: B:13:0x004a->B:14:0x004c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final P1.c b(java.lang.Throwable r7, P1.a r8) {
        /*
            P1.c r0 = new P1.c
            r0.<init>()
            r0.f2849b = r8
            android.content.Context r1 = H1.w.a()
            java.lang.String r2 = r1.getPackageName()
            r3 = 0
            r4 = 0
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
            if (r1 != 0) goto L1d
        L1b:
            r1 = r4
            goto L1f
        L1d:
            java.lang.String r1 = r1.versionName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L1b
        L1f:
            r0.f2851d = r1
            java.lang.Throwable r1 = r7.getCause()
            if (r1 != 0) goto L2c
            java.lang.String r1 = r7.toString()
            goto L34
        L2c:
            java.lang.Throwable r1 = r7.getCause()
            java.lang.String r1 = java.lang.String.valueOf(r1)
        L34:
            r0.f2852e = r1
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
        L3b:
            if (r7 == 0) goto L5f
            if (r7 == r4) goto L5f
            java.lang.StackTraceElement[] r2 = r7.getStackTrace()
            java.lang.String r4 = "t.stackTrace"
            kotlin.jvm.internal.l.e(r2, r4)
            int r4 = r2.length
            r5 = r3
        L4a:
            if (r5 >= r4) goto L58
            r6 = r2[r5]
            java.lang.String r6 = r6.toString()
            r1.put(r6)
            int r5 = r5 + 1
            goto L4a
        L58:
            java.lang.Throwable r2 = r7.getCause()
            r4 = r7
            r7 = r2
            goto L3b
        L5f:
            java.lang.String r7 = r1.toString()
            r0.f2853f = r7
            long r1 = java.lang.System.currentTimeMillis()
            r7 = 1000(0x3e8, float:1.401E-42)
            long r3 = (long) r7
            long r1 = r1 / r3
            java.lang.Long r7 = java.lang.Long.valueOf(r1)
            r0.f2854g = r7
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>()
            int r8 = r8.ordinal()
            r2 = 1
            if (r8 == r2) goto L9a
            r2 = 2
            if (r8 == r2) goto L97
            r2 = 3
            if (r8 == r2) goto L94
            r2 = 4
            if (r8 == r2) goto L91
            r2 = 5
            if (r8 == r2) goto L8e
            java.lang.String r8 = "Unknown"
            goto L9c
        L8e:
            java.lang.String r8 = "thread_check_log_"
            goto L9c
        L91:
            java.lang.String r8 = "shield_log_"
            goto L9c
        L94:
            java.lang.String r8 = "crash_log_"
            goto L9c
        L97:
            java.lang.String r8 = "anr_log_"
            goto L9c
        L9a:
            java.lang.String r8 = "analysis_log_"
        L9c:
            r1.append(r8)
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r1.append(r7)
            java.lang.String r7 = ".json"
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.String r8 = "StringBuffer().append(t.…ppend(\".json\").toString()"
            kotlin.jvm.internal.l.e(r7, r8)
            r0.f2848a = r7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X2.L2.b(java.lang.Throwable, P1.a):P1.c");
    }

    public static final P1.c c(File file) {
        kotlin.jvm.internal.l.f(file, "file");
        P1.c cVar = new P1.c();
        String name = file.getName();
        kotlin.jvm.internal.l.e(name, "file.name");
        cVar.f2848a = name;
        cVar.f2849b = a5.o.o(name, "crash_log_") ? P1.a.f2843V : a5.o.o(name, "shield_log_") ? P1.a.f2844W : a5.o.o(name, "thread_check_log_") ? P1.a.f2845X : a5.o.o(name, "analysis_log_") ? P1.a.f2841T : a5.o.o(name, "anr_log_") ? P1.a.f2842U : P1.a.f2840S;
        JSONObject e6 = M2.e(name);
        if (e6 != null) {
            cVar.f2854g = Long.valueOf(e6.optLong(Constants.TIMESTAMP, 0L));
            cVar.f2851d = e6.optString("app_version", null);
            cVar.f2852e = e6.optString(Constants.REASON, null);
            cVar.f2853f = e6.optString("callstack", null);
            cVar.f2850c = e6.optJSONArray("feature_names");
        }
        return cVar;
    }
}
