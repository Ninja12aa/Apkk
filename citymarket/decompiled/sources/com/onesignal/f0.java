package com.onesignal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.onesignal.w3;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
abstract class f0 {

    /* renamed from: c, reason: collision with root package name */
    private static boolean f25051c;

    /* renamed from: e, reason: collision with root package name */
    private static c f25053e;

    /* renamed from: f, reason: collision with root package name */
    static Thread f25054f;

    /* renamed from: g, reason: collision with root package name */
    static Context f25055g;

    /* renamed from: h, reason: collision with root package name */
    static Location f25056h;

    /* renamed from: i, reason: collision with root package name */
    static String f25057i;

    /* renamed from: a, reason: collision with root package name */
    private static final List f25049a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap f25050b = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    static final Object f25052d = new a();

    class a {
        a() {
        }
    }

    interface b {
        void a(d dVar);

        f getType();
    }

    protected static class c extends HandlerThread {

        /* renamed from: a, reason: collision with root package name */
        Handler f25058a;

        c() {
            super("OSH_LocationHandlerThread");
            start();
            this.f25058a = new Handler(getLooper());
        }
    }

    static class d {

        /* renamed from: a, reason: collision with root package name */
        Double f25059a;

        /* renamed from: b, reason: collision with root package name */
        Double f25060b;

        /* renamed from: c, reason: collision with root package name */
        Float f25061c;

        /* renamed from: d, reason: collision with root package name */
        Integer f25062d;

        /* renamed from: e, reason: collision with root package name */
        Boolean f25063e;

        /* renamed from: f, reason: collision with root package name */
        Long f25064f;

        d() {
        }

        public String toString() {
            return "LocationPoint{lat=" + this.f25059a + ", log=" + this.f25060b + ", accuracy=" + this.f25061c + ", type=" + this.f25062d + ", bg=" + this.f25063e + ", timeStamp=" + this.f25064f + '}';
        }
    }

    static abstract class e implements b {
        e() {
        }

        void b(w3.c0 c0Var) {
        }
    }

    enum f {
        STARTUP,
        PROMPT_LOCATION,
        SYNC_SERVICE
    }

    private static void a(b bVar) {
        if (bVar instanceof e) {
            List list = f25049a;
            synchronized (list) {
                list.add((e) bVar);
            }
        }
    }

    private static void b(Context context, boolean z10, boolean z11) {
        try {
            if (Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions).contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                f25057i = "android.permission.ACCESS_BACKGROUND_LOCATION";
            }
            if (f25057i != null && z10) {
                g0.f25133a.d(z11, f25057i);
            } else {
                n(z10, w3.c0.PERMISSION_GRANTED);
                p();
            }
        } catch (PackageManager.NameNotFoundException e10) {
            n(z10, w3.c0.ERROR);
            e10.printStackTrace();
        }
    }

    private static void c(d dVar) {
        Thread thread;
        HashMap hashMap = new HashMap();
        synchronized (f0.class) {
            hashMap.putAll(f25050b);
            f25050b.clear();
            thread = f25054f;
        }
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            ((b) hashMap.get((f) it.next())).a(dVar);
        }
        if (thread != null && !Thread.currentThread().equals(thread)) {
            thread.interrupt();
        }
        if (thread == f25054f) {
            synchronized (f0.class) {
                try {
                    if (thread == f25054f) {
                        f25054f = null;
                    }
                } finally {
                }
            }
        }
        o(w3.z0().getCurrentTimeMillis());
    }

    protected static void d(Location location) {
        double longitude;
        w3.a(w3.w.DEBUG, "LocationController fireCompleteForLocation with location: " + location);
        d dVar = new d();
        dVar.f25061c = Float.valueOf(location.getAccuracy());
        dVar.f25063e = Boolean.valueOf(w3.R0() ^ true);
        dVar.f25062d = Integer.valueOf(!f25051c ? 1 : 0);
        dVar.f25064f = Long.valueOf(location.getTime());
        if (f25051c) {
            BigDecimal bigDecimal = new BigDecimal(location.getLatitude());
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            dVar.f25059a = Double.valueOf(bigDecimal.setScale(7, roundingMode).doubleValue());
            longitude = new BigDecimal(location.getLongitude()).setScale(7, roundingMode).doubleValue();
        } else {
            dVar.f25059a = Double.valueOf(location.getLatitude());
            longitude = location.getLongitude();
        }
        dVar.f25060b = Double.valueOf(longitude);
        c(dVar);
        m(f25055g);
    }

    static void e() {
        synchronized (f25052d) {
            try {
                if (j()) {
                    s.e();
                } else if (k()) {
                    z.e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c(null);
    }

    private static long f() {
        return h4.d(h4.f25168a, "OS_LAST_LOCATION_TIME", -600000L);
    }

    static void g(Context context, boolean z10, boolean z11, b bVar) {
        int i10;
        a(bVar);
        f25055g = context;
        f25050b.put(bVar.getType(), bVar);
        if (!w3.T0()) {
            n(z10, w3.c0.ERROR);
            e();
            return;
        }
        int a10 = h.a(context, "android.permission.ACCESS_FINE_LOCATION");
        if (a10 == -1) {
            i10 = h.a(context, "android.permission.ACCESS_COARSE_LOCATION");
            f25051c = true;
        } else {
            i10 = -1;
        }
        int i11 = Build.VERSION.SDK_INT;
        int a11 = i11 >= 29 ? h.a(context, "android.permission.ACCESS_BACKGROUND_LOCATION") : -1;
        if (i11 < 23) {
            if (a10 != 0 && i10 != 0) {
                n(z10, w3.c0.LOCATION_PERMISSIONS_MISSING_MANIFEST);
                bVar.a(null);
                return;
            }
        } else {
            if (a10 != 0) {
                try {
                    List asList = Arrays.asList(context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions);
                    w3.c0 c0Var = w3.c0.PERMISSION_DENIED;
                    if (asList.contains("android.permission.ACCESS_FINE_LOCATION")) {
                        f25057i = "android.permission.ACCESS_FINE_LOCATION";
                    } else if (!asList.contains("android.permission.ACCESS_COARSE_LOCATION")) {
                        w3.g1(w3.w.INFO, "Location permissions not added on AndroidManifest file");
                        c0Var = w3.c0.LOCATION_PERMISSIONS_MISSING_MANIFEST;
                    } else if (i10 != 0) {
                        f25057i = "android.permission.ACCESS_COARSE_LOCATION";
                    } else if (i11 >= 29 && asList.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                        f25057i = "android.permission.ACCESS_BACKGROUND_LOCATION";
                    }
                    if (f25057i != null && z10) {
                        g0.f25133a.d(z11, f25057i);
                        return;
                    } else if (i10 == 0) {
                        n(z10, w3.c0.PERMISSION_GRANTED);
                        p();
                        return;
                    } else {
                        n(z10, c0Var);
                        e();
                        return;
                    }
                } catch (PackageManager.NameNotFoundException e10) {
                    n(z10, w3.c0.ERROR);
                    e10.printStackTrace();
                    return;
                }
            }
            if (i11 >= 29 && a11 != 0) {
                b(context, z10, z11);
                return;
            }
        }
        n(z10, w3.c0.PERMISSION_GRANTED);
        p();
    }

    static c h() {
        if (f25053e == null) {
            synchronized (f25052d) {
                try {
                    if (f25053e == null) {
                        f25053e = new c();
                    }
                } finally {
                }
            }
        }
        return f25053e;
    }

    private static boolean i(Context context) {
        return h.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || h.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    static boolean j() {
        return OSUtils.B() && OSUtils.s();
    }

    static boolean k() {
        return OSUtils.G() && OSUtils.v();
    }

    static void l() {
        synchronized (f25052d) {
            try {
                if (j()) {
                    s.l();
                } else {
                    if (k()) {
                        z.l();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean m(Context context) {
        w3.w wVar;
        String str;
        if (!i(context)) {
            wVar = w3.w.DEBUG;
            str = "LocationController scheduleUpdate not possible, location permission not enabled";
        } else {
            if (w3.T0()) {
                long currentTimeMillis = w3.z0().getCurrentTimeMillis() - f();
                long j10 = (w3.R0() ? 300L : 600L) * 1000;
                w3.g1(w3.w.DEBUG, "LocationController scheduleUpdate lastTime: " + currentTimeMillis + " minTime: " + j10);
                e3.q().r(context, j10 - currentTimeMillis);
                return true;
            }
            wVar = w3.w.DEBUG;
            str = "LocationController scheduleUpdate not possible, location shared not enabled";
        }
        w3.g1(wVar, str);
        return false;
    }

    static void n(boolean z10, w3.c0 c0Var) {
        if (!z10) {
            w3.g1(w3.w.DEBUG, "LocationController sendAndClearPromptHandlers from non prompt flow");
            return;
        }
        List list = f25049a;
        synchronized (list) {
            try {
                w3.g1(w3.w.DEBUG, "LocationController calling prompt handlers");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).b(c0Var);
                }
                f25049a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void o(long j10) {
        h4.l(h4.f25168a, "OS_LAST_LOCATION_TIME", j10);
    }

    static void p() {
        w3.a(w3.w.DEBUG, "LocationController startGetLocation with lastLocation: " + f25056h);
        try {
            if (j()) {
                s.p();
            } else if (k()) {
                z.p();
            } else {
                w3.a(w3.w.WARN, "LocationController startGetLocation not possible, no location dependency found");
                e();
            }
        } catch (Throwable th) {
            w3.b(w3.w.WARN, "Location permission exists but there was an error initializing: ", th);
            e();
        }
    }
}
