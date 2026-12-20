package com.onesignal;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
class z4 {

    /* renamed from: c, reason: collision with root package name */
    private static Class f25740c;

    /* renamed from: d, reason: collision with root package name */
    private static AtomicLong f25741d;

    /* renamed from: e, reason: collision with root package name */
    private static AtomicLong f25742e;

    /* renamed from: f, reason: collision with root package name */
    private static f2 f25743f;

    /* renamed from: a, reason: collision with root package name */
    private Object f25744a;

    /* renamed from: b, reason: collision with root package name */
    private Context f25745b;

    z4(Context context) {
        this.f25745b = context;
    }

    static boolean a() {
        try {
            f25740c = FirebaseAnalytics.class;
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private String b(f2 f2Var) {
        if (f2Var.l().isEmpty() || f2Var.k().isEmpty()) {
            return f2Var.m() != null ? f2Var.m().substring(0, Math.min(10, f2Var.m().length())) : "";
        }
        return f2Var.l() + " - " + f2Var.k();
    }

    private Object c(Context context) {
        if (this.f25744a == null) {
            try {
                this.f25744a = d(f25740c).invoke(null, context);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        }
        return this.f25744a;
    }

    private static Method d(Class cls) {
        try {
            return cls.getMethod("getInstance", Context.class);
        } catch (NoSuchMethodException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static Method e(Class cls) {
        try {
            return cls.getMethod("logEvent", String.class, Bundle.class);
        } catch (NoSuchMethodException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    void f() {
        if (f25741d == null || f25743f == null) {
            return;
        }
        long currentTimeMillis = w3.z0().getCurrentTimeMillis();
        if (currentTimeMillis - f25741d.get() > 120000) {
            return;
        }
        AtomicLong atomicLong = f25742e;
        if (atomicLong == null || currentTimeMillis - atomicLong.get() >= 30000) {
            try {
                Object c10 = c(this.f25745b);
                Method e10 = e(f25740c);
                Bundle bundle = new Bundle();
                bundle.putString("source", "OneSignal");
                bundle.putString("medium", "notification");
                bundle.putString("notification_id", f25743f.i());
                bundle.putString("campaign", b(f25743f));
                e10.invoke(c10, "os_notification_influence_open", bundle);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    void g(o2 o2Var) {
        if (f25742e == null) {
            f25742e = new AtomicLong();
        }
        f25742e.set(w3.z0().getCurrentTimeMillis());
        try {
            Object c10 = c(this.f25745b);
            Method e10 = e(f25740c);
            Bundle bundle = new Bundle();
            bundle.putString("source", "OneSignal");
            bundle.putString("medium", "notification");
            bundle.putString("notification_id", o2Var.e().i());
            bundle.putString("campaign", b(o2Var.e()));
            e10.invoke(c10, "os_notification_opened", bundle);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    void h(o2 o2Var) {
        try {
            Object c10 = c(this.f25745b);
            Method e10 = e(f25740c);
            Bundle bundle = new Bundle();
            bundle.putString("source", "OneSignal");
            bundle.putString("medium", "notification");
            bundle.putString("notification_id", o2Var.e().i());
            bundle.putString("campaign", b(o2Var.e()));
            e10.invoke(c10, "os_notification_received", bundle);
            if (f25741d == null) {
                f25741d = new AtomicLong();
            }
            f25741d.set(w3.z0().getCurrentTimeMillis());
            f25743f = o2Var.e();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
