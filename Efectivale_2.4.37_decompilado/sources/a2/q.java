package a2;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import androidx.core.content.ContextCompat;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    private static final int f67a;

    /* renamed from: b, reason: collision with root package name */
    private static final Method f68b;

    /* renamed from: c, reason: collision with root package name */
    private static final Method f69c;

    /* renamed from: d, reason: collision with root package name */
    private static final Method f70d;

    /* renamed from: e, reason: collision with root package name */
    private static final Method f71e;

    /* renamed from: f, reason: collision with root package name */
    private static final Method f72f;

    /* renamed from: g, reason: collision with root package name */
    private static final Method f73g;

    /* renamed from: h, reason: collision with root package name */
    private static final Method f74h;

    /* renamed from: i, reason: collision with root package name */
    private static final Method f75i;

    /* renamed from: j, reason: collision with root package name */
    private static Boolean f76j;

    /* JADX WARN: Can't wrap try/catch for region: R(25:1|(2:2|3)|4|(22:54|55|7|8|9|10|11|12|13|(13:46|47|16|(10:41|42|19|(7:36|37|22|(6:28|29|30|31|25|26)|24|25|26)|21|22|(0)|24|25|26)|18|19|(0)|21|22|(0)|24|25|26)|15|16|(0)|18|19|(0)|21|22|(0)|24|25|26)|6|7|8|9|10|11|12|13|(0)|15|16|(0)|18|19|(0)|21|22|(0)|24|25|26) */
    /* JADX WARN: Can't wrap try/catch for region: R(26:1|2|3|4|(22:54|55|7|8|9|10|11|12|13|(13:46|47|16|(10:41|42|19|(7:36|37|22|(6:28|29|30|31|25|26)|24|25|26)|21|22|(0)|24|25|26)|18|19|(0)|21|22|(0)|24|25|26)|15|16|(0)|18|19|(0)|21|22|(0)|24|25|26)|6|7|8|9|10|11|12|13|(0)|15|16|(0)|18|19|(0)|21|22|(0)|24|25|26) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0047, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0039, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Class<?> cls = Integer.TYPE;
        f67a = Process.myUid();
        try {
            method = WorkSource.class.getMethod("add", cls);
        } catch (Exception unused) {
            method = null;
        }
        f68b = method;
        if (m.c()) {
            try {
                method2 = WorkSource.class.getMethod("add", cls, String.class);
            } catch (Exception unused2) {
            }
            f69c = method2;
            Method method7 = WorkSource.class.getMethod("size", null);
            f70d = method7;
            Method method8 = WorkSource.class.getMethod("get", cls);
            f71e = method8;
            if (m.c()) {
                try {
                    method3 = WorkSource.class.getMethod("getName", cls);
                } catch (Exception unused3) {
                }
                f72f = method3;
                if (m.i()) {
                    try {
                        method4 = WorkSource.class.getMethod("createWorkChain", null);
                    } catch (Exception e6) {
                        Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", e6);
                    }
                    f73g = method4;
                    if (m.i()) {
                        try {
                            method5 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", cls, String.class);
                        } catch (Exception e7) {
                            Log.w("WorkSourceUtil", "Missing WorkChain class", e7);
                        }
                        f74h = method5;
                        if (m.i()) {
                            try {
                                method6 = WorkSource.class.getMethod("isEmpty", null);
                                try {
                                    method6.setAccessible(true);
                                } catch (Exception unused4) {
                                }
                            } catch (Exception unused5) {
                            }
                            f75i = method6;
                            f76j = null;
                        }
                        method6 = null;
                        f75i = method6;
                        f76j = null;
                    }
                    method5 = null;
                    f74h = method5;
                    if (m.i()) {
                    }
                    method6 = null;
                    f75i = method6;
                    f76j = null;
                }
                method4 = null;
                f73g = method4;
                if (m.i()) {
                }
                method5 = null;
                f74h = method5;
                if (m.i()) {
                }
                method6 = null;
                f75i = method6;
                f76j = null;
            }
            method3 = null;
            f72f = method3;
            if (m.i()) {
            }
            method4 = null;
            f73g = method4;
            if (m.i()) {
            }
            method5 = null;
            f74h = method5;
            if (m.i()) {
            }
            method6 = null;
            f75i = method6;
            f76j = null;
        }
        method2 = null;
        f69c = method2;
        Method method72 = WorkSource.class.getMethod("size", null);
        f70d = method72;
        Method method82 = WorkSource.class.getMethod("get", cls);
        f71e = method82;
        if (m.c()) {
        }
        method3 = null;
        f72f = method3;
        if (m.i()) {
        }
        method4 = null;
        f73g = method4;
        if (m.i()) {
        }
        method5 = null;
        f74h = method5;
        if (m.i()) {
        }
        method6 = null;
        f75i = method6;
        f76j = null;
    }

    public static void a(WorkSource workSource, int i6, String str) {
        Method method = f69c;
        if (method != null) {
            if (str == null) {
                str = "";
            }
            try {
                method.invoke(workSource, Integer.valueOf(i6), str);
                return;
            } catch (Exception e6) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e6);
                return;
            }
        }
        Method method2 = f68b;
        if (method2 != null) {
            try {
                method2.invoke(workSource, Integer.valueOf(i6));
            } catch (Exception e7) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e7);
            }
        }
    }

    public static WorkSource b(Context context, String str) {
        if (context != null && context.getPackageManager() != null && str != null) {
            try {
                ApplicationInfo c7 = c2.c.a(context).c(str, 0);
                if (c7 == null) {
                    Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(str));
                    return null;
                }
                int i6 = c7.uid;
                WorkSource workSource = new WorkSource();
                a(workSource, i6, str);
                return workSource;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("WorkSourceUtil", "Could not find package: ".concat(str));
            }
        }
        return null;
    }

    public static synchronized boolean c(Context context) {
        synchronized (q.class) {
            Boolean bool = f76j;
            if (bool != null) {
                return bool.booleanValue();
            }
            boolean z6 = false;
            if (context == null) {
                return false;
            }
            if (ContextCompat.a(context, "android.permission.UPDATE_DEVICE_STATS") == 0) {
                z6 = true;
            }
            f76j = Boolean.valueOf(z6);
            return z6;
        }
    }

    public static boolean d(WorkSource workSource) {
        Method method = f75i;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, null);
                t1.e.m(invoke);
                return ((Boolean) invoke).booleanValue();
            } catch (Exception e6) {
                Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", e6);
            }
        }
        if (e(workSource) == 0) {
            return true;
        }
        return false;
    }

    public static int e(WorkSource workSource) {
        Method method = f70d;
        if (method != null) {
            try {
                Object invoke = method.invoke(workSource, null);
                t1.e.m(invoke);
                return ((Integer) invoke).intValue();
            } catch (Exception e6) {
                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e6);
                return 0;
            }
        }
        return 0;
    }
}
