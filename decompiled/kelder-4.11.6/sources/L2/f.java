package L2;

import android.os.Build;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f2345a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f2346b;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f2347c;

    /* renamed from: d, reason: collision with root package name */
    public static final Method f2348d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f2349e;

    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Class cls = Integer.TYPE;
        Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f2345a = method;
        try {
            method2 = WorkSource.class.getMethod("add", cls, String.class);
        } catch (Exception unused2) {
            method2 = null;
        }
        f2346b = method2;
        try {
            method3 = WorkSource.class.getMethod("size", new Class[0]);
        } catch (Exception unused3) {
            method3 = null;
        }
        f2347c = method3;
        try {
            WorkSource.class.getMethod("get", cls);
        } catch (Exception unused4) {
        }
        try {
            WorkSource.class.getMethod("getName", cls);
        } catch (Exception unused5) {
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                WorkSource.class.getMethod("createWorkChain", new Class[0]);
            } catch (Exception e6) {
                Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e6);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
            } catch (Exception e7) {
                Log.w("WorkSourceUtil", "Missing WorkChain class", e7);
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                method4 = WorkSource.class.getMethod("isEmpty", new Class[0]);
                try {
                    method4.setAccessible(true);
                } catch (Exception unused6) {
                }
            } catch (Exception unused7) {
            }
            f2348d = method4;
            f2349e = null;
        }
        method4 = null;
        f2348d = method4;
        f2349e = null;
    }

    public static void a(WorkSource workSource, int i5, String str) {
        Method method = f2346b;
        if (method != null) {
            if (str == null) {
                str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            try {
                method.invoke(workSource, Integer.valueOf(i5), str);
                return;
            } catch (Exception e6) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e6);
                return;
            }
        }
        Method method2 = f2345a;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i5));
            } catch (Exception e7) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(android.os.WorkSource r4) {
        /*
            java.lang.String r0 = "WorkSourceUtil"
            r1 = 0
            java.lang.reflect.Method r2 = L2.f.f2348d
            if (r2 == 0) goto L1d
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L17
            java.lang.Object r2 = r2.invoke(r4, r3)     // Catch: java.lang.Exception -> L17
            F2.C.h(r2)     // Catch: java.lang.Exception -> L17
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Exception -> L17
            boolean r4 = r2.booleanValue()     // Catch: java.lang.Exception -> L17
            return r4
        L17:
            r2 = move-exception
            java.lang.String r3 = "Unable to check WorkSource emptiness"
            android.util.Log.e(r0, r3, r2)
        L1d:
            java.lang.reflect.Method r2 = L2.f.f2347c
            if (r2 == 0) goto L37
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L31
            java.lang.Object r4 = r2.invoke(r4, r3)     // Catch: java.lang.Exception -> L31
            F2.C.h(r4)     // Catch: java.lang.Exception -> L31
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Exception -> L31
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L31
            goto L38
        L31:
            r4 = move-exception
            java.lang.String r2 = "Unable to assign blame through WorkSource"
            android.util.Log.wtf(r0, r2, r4)
        L37:
            r4 = r1
        L38:
            if (r4 != 0) goto L3c
            r4 = 1
            return r4
        L3c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: L2.f.b(android.os.WorkSource):boolean");
    }
}
