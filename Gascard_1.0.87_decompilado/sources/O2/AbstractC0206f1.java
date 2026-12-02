package O2;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0206f1 {
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, O1.e] */
    public static final O1.e a(String str, String str2) {
        ?? obj = new Object();
        obj.f2289b = O1.c.AnrReport;
        Context a6 = t1.s.a();
        String str3 = null;
        try {
            PackageInfo packageInfo = a6.getPackageManager().getPackageInfo(a6.getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        obj.f2291d = str3;
        obj.f2292e = str;
        obj.f2293f = str2;
        Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
        obj.f2294g = valueOf;
        StringBuffer stringBuffer = new StringBuffer("anr_log_");
        stringBuffer.append(String.valueOf(valueOf));
        stringBuffer.append(".json");
        String stringBuffer2 = stringBuffer.toString();
        G5.i.e("StringBuffer()\n         …)\n            .toString()", stringBuffer2);
        obj.f2288a = stringBuffer2;
        return obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0051 A[LOOP:1: B:13:0x004f->B:14:0x0051, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, O1.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final O1.e b(Throwable th, O1.c cVar) {
        String str;
        String valueOf;
        int i6;
        String str2;
        PackageInfo packageInfo;
        G5.i.f("t", cVar);
        ?? obj = new Object();
        obj.f2289b = cVar;
        Context a6 = t1.s.a();
        Throwable th2 = null;
        try {
            packageInfo = a6.getPackageManager().getPackageInfo(a6.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (packageInfo != null) {
            str = packageInfo.versionName;
            obj.f2291d = str;
            if (th.getCause() != null) {
                valueOf = th.toString();
            } else {
                valueOf = String.valueOf(th.getCause());
            }
            obj.f2292e = valueOf;
            JSONArray jSONArray = new JSONArray();
            while (th != null && th != th2) {
                StackTraceElement[] stackTrace = th.getStackTrace();
                G5.i.e("t.stackTrace", stackTrace);
                for (StackTraceElement stackTraceElement : stackTrace) {
                    jSONArray.put(stackTraceElement.toString());
                }
                th2 = th;
                th = th.getCause();
            }
            obj.f2293f = jSONArray.toString();
            Long valueOf2 = Long.valueOf(System.currentTimeMillis() / 1000);
            obj.f2294g = valueOf2;
            StringBuffer stringBuffer = new StringBuffer();
            i6 = O1.b.f2286a[cVar.ordinal()];
            if (i6 == 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        if (i6 != 4) {
                            if (i6 != 5) {
                                str2 = "Unknown";
                            } else {
                                str2 = "thread_check_log_";
                            }
                        } else {
                            str2 = "shield_log_";
                        }
                    } else {
                        str2 = "crash_log_";
                    }
                } else {
                    str2 = "anr_log_";
                }
            } else {
                str2 = "analysis_log_";
            }
            stringBuffer.append(str2);
            stringBuffer.append(String.valueOf(valueOf2));
            stringBuffer.append(".json");
            String stringBuffer2 = stringBuffer.toString();
            G5.i.e("StringBuffer().append(t.…ppend(\".json\").toString()", stringBuffer2);
            obj.f2288a = stringBuffer2;
            return obj;
        }
        str = null;
        obj.f2291d = str;
        if (th.getCause() != null) {
        }
        obj.f2292e = valueOf;
        JSONArray jSONArray2 = new JSONArray();
        while (th != null) {
            StackTraceElement[] stackTrace2 = th.getStackTrace();
            G5.i.e("t.stackTrace", stackTrace2);
            while (r5 < r4) {
            }
            th2 = th;
            th = th.getCause();
        }
        obj.f2293f = jSONArray2.toString();
        Long valueOf22 = Long.valueOf(System.currentTimeMillis() / 1000);
        obj.f2294g = valueOf22;
        StringBuffer stringBuffer3 = new StringBuffer();
        i6 = O1.b.f2286a[cVar.ordinal()];
        if (i6 == 1) {
        }
        stringBuffer3.append(str2);
        stringBuffer3.append(String.valueOf(valueOf22));
        stringBuffer3.append(".json");
        String stringBuffer22 = stringBuffer3.toString();
        G5.i.e("StringBuffer().append(t.…ppend(\".json\").toString()", stringBuffer22);
        obj.f2288a = stringBuffer22;
        return obj;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, O1.e] */
    public static final O1.e c(File file) {
        O1.c cVar;
        G5.i.f("file", file);
        ?? obj = new Object();
        String name = file.getName();
        G5.i.e("file.name", name);
        obj.f2288a = name;
        if (O5.p.g(name, "crash_log_")) {
            cVar = O1.c.CrashReport;
        } else if (O5.p.g(name, "shield_log_")) {
            cVar = O1.c.CrashShield;
        } else if (O5.p.g(name, "thread_check_log_")) {
            cVar = O1.c.ThreadCheck;
        } else if (O5.p.g(name, "analysis_log_")) {
            cVar = O1.c.Analysis;
        } else if (O5.p.g(name, "anr_log_")) {
            cVar = O1.c.AnrReport;
        } else {
            cVar = O1.c.Unknown;
        }
        obj.f2289b = cVar;
        JSONObject e5 = AbstractC0216g1.e(name);
        if (e5 != null) {
            obj.f2294g = Long.valueOf(e5.optLong("timestamp", 0L));
            obj.f2291d = e5.optString("app_version", null);
            obj.f2292e = e5.optString("reason", null);
            obj.f2293f = e5.optString("callstack", null);
            obj.f2290c = e5.optJSONArray("feature_names");
        }
        return obj;
    }
}
