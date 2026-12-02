package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f extends p5 {

    /* renamed from: b, reason: collision with root package name */
    private Boolean f8240b;

    /* renamed from: c, reason: collision with root package name */
    private zzaf f8241c;

    /* renamed from: d, reason: collision with root package name */
    private Boolean f8242d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(v4 v4Var) {
        super(v4Var);
        this.f8241c = new zzaf() { // from class: com.google.android.gms.measurement.internal.e
            @Override // com.google.android.gms.measurement.internal.zzaf
            public final String e(String str, String str2) {
                return null;
            }
        };
    }

    public static final long I() {
        return ((Long) b3.f8070e.a(null)).longValue();
    }

    public static final long i() {
        return ((Long) b3.E.a(null)).longValue();
    }

    private final String j(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            t1.e.m(str3);
            return str3;
        } catch (ClassNotFoundException e6) {
            this.f8546a.b().r().b("Could not find SystemProperties class", e6);
            return "";
        } catch (IllegalAccessException e7) {
            this.f8546a.b().r().b("Could not access SystemProperties.get()", e7);
            return "";
        } catch (NoSuchMethodException e8) {
            this.f8546a.b().r().b("Could not find SystemProperties.get() method", e8);
            return "";
        } catch (InvocationTargetException e9) {
            this.f8546a.b().r().b("SystemProperties.get() threw an exception", e9);
            return "";
        }
    }

    public final boolean A() {
        Boolean t6 = t("google_analytics_adid_collection_enabled");
        if (t6 != null && !t6.booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean B(String str, a3 a3Var) {
        if (str == null) {
            return ((Boolean) a3Var.a(null)).booleanValue();
        }
        String e6 = this.f8241c.e(str, a3Var.b());
        if (TextUtils.isEmpty(e6)) {
            return ((Boolean) a3Var.a(null)).booleanValue();
        }
        return ((Boolean) a3Var.a(Boolean.valueOf("1".equals(e6)))).booleanValue();
    }

    public final boolean C(String str) {
        return "1".equals(this.f8241c.e(str, "gaia_collection_enabled"));
    }

    public final boolean D() {
        Boolean t6 = t("google_analytics_automatic_screen_reporting_enabled");
        if (t6 != null && !t6.booleanValue()) {
            return false;
        }
        return true;
    }

    public final boolean E() {
        this.f8546a.d();
        Boolean t6 = t("firebase_analytics_collection_deactivated");
        if (t6 != null && t6.booleanValue()) {
            return true;
        }
        return false;
    }

    public final boolean F(String str) {
        return "1".equals(this.f8241c.e(str, "measurement.event_sampling_enabled"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean G() {
        if (this.f8240b == null) {
            Boolean t6 = t("app_measurement_lite");
            this.f8240b = t6;
            if (t6 == null) {
                this.f8240b = Boolean.FALSE;
            }
        }
        if (!this.f8240b.booleanValue() && this.f8546a.s()) {
            return false;
        }
        return true;
    }

    public final boolean H() {
        if (this.f8242d == null) {
            synchronized (this) {
                try {
                    if (this.f8242d == null) {
                        ApplicationInfo applicationInfo = this.f8546a.f().getApplicationInfo();
                        String a7 = a2.n.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z6 = false;
                            if (str != null && str.equals(a7)) {
                                z6 = true;
                            }
                            this.f8242d = Boolean.valueOf(z6);
                        }
                        if (this.f8242d == null) {
                            this.f8242d = Boolean.TRUE;
                            this.f8546a.b().r().a("My process not in the list of running processes");
                        }
                    }
                } finally {
                }
            }
        }
        return this.f8242d.booleanValue();
    }

    public final double k(String str, a3 a3Var) {
        if (str == null) {
            return ((Double) a3Var.a(null)).doubleValue();
        }
        String e6 = this.f8241c.e(str, a3Var.b());
        if (TextUtils.isEmpty(e6)) {
            return ((Double) a3Var.a(null)).doubleValue();
        }
        try {
            return ((Double) a3Var.a(Double.valueOf(Double.parseDouble(e6)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) a3Var.a(null)).doubleValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int l(String str) {
        return p(str, b3.I, 500, 2000);
    }

    public final int m() {
        ba N = this.f8546a.N();
        Boolean J = N.f8546a.L().J();
        if (N.o0() < 201500) {
            if (J == null || J.booleanValue()) {
                return 25;
            }
            return 100;
        }
        return 100;
    }

    public final int n(String str) {
        return p(str, b3.J, 25, 100);
    }

    public final int o(String str, a3 a3Var) {
        if (str == null) {
            return ((Integer) a3Var.a(null)).intValue();
        }
        String e6 = this.f8241c.e(str, a3Var.b());
        if (TextUtils.isEmpty(e6)) {
            return ((Integer) a3Var.a(null)).intValue();
        }
        try {
            return ((Integer) a3Var.a(Integer.valueOf(Integer.parseInt(e6)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) a3Var.a(null)).intValue();
        }
    }

    public final int p(String str, a3 a3Var, int i6, int i7) {
        return Math.max(Math.min(o(str, a3Var), i7), i6);
    }

    public final long q() {
        this.f8546a.d();
        return 73000L;
    }

    public final long r(String str, a3 a3Var) {
        if (str == null) {
            return ((Long) a3Var.a(null)).longValue();
        }
        String e6 = this.f8241c.e(str, a3Var.b());
        if (TextUtils.isEmpty(e6)) {
            return ((Long) a3Var.a(null)).longValue();
        }
        try {
            return ((Long) a3Var.a(Long.valueOf(Long.parseLong(e6)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) a3Var.a(null)).longValue();
        }
    }

    final Bundle s() {
        try {
            if (this.f8546a.f().getPackageManager() == null) {
                this.f8546a.b().r().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo c7 = c2.c.a(this.f8546a.f()).c(this.f8546a.f().getPackageName(), 128);
            if (c7 == null) {
                this.f8546a.b().r().a("Failed to load metadata: ApplicationInfo is null");
                return null;
            }
            return c7.metaData;
        } catch (PackageManager.NameNotFoundException e6) {
            this.f8546a.b().r().b("Failed to load metadata: Package name not found", e6);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Boolean t(String str) {
        t1.e.g(str);
        Bundle s6 = s();
        if (s6 == null) {
            this.f8546a.b().r().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (!s6.containsKey(str)) {
            return null;
        }
        return Boolean.valueOf(s6.getBoolean(str));
    }

    public final String u() {
        return j("debug.firebase.analytics.app", "");
    }

    public final String v() {
        return j("debug.deferred.deeplink", "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String w() {
        this.f8546a.d();
        return "FA";
    }

    public final String x(String str, a3 a3Var) {
        if (str == null) {
            return (String) a3Var.a(null);
        }
        return (String) a3Var.a(this.f8241c.e(str, a3Var.b()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List y(String str) {
        Integer valueOf;
        t1.e.g("analytics.safelisted_events");
        Bundle s6 = s();
        if (s6 == null) {
            this.f8546a.b().r().a("Failed to load metadata: Metadata bundle is null");
        } else if (s6.containsKey("analytics.safelisted_events")) {
            valueOf = Integer.valueOf(s6.getInt("analytics.safelisted_events"));
            if (valueOf != null) {
                try {
                    String[] stringArray = this.f8546a.f().getResources().getStringArray(valueOf.intValue());
                    if (stringArray == null) {
                        return null;
                    }
                    return Arrays.asList(stringArray);
                } catch (Resources.NotFoundException e6) {
                    this.f8546a.b().r().b("Failed to load string array from metadata: resource not found", e6);
                }
            }
            return null;
        }
        valueOf = null;
        if (valueOf != null) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void z(zzaf zzafVar) {
        this.f8241c = zzafVar;
    }
}
