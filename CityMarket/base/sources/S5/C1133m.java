package S5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzfe;
import java.lang.reflect.InvocationTargetException;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1133m extends V3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Boolean f7437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f7438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InterfaceC1126l f7439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f7440e;

    public C1133m(C1178s3 c1178s3) {
        super(c1178s3);
        this.f7439d = new InterfaceC1126l() { // from class: S5.k
            @Override // S5.InterfaceC1126l
            public final /* synthetic */ String a(String str, String str2) {
                return null;
            }
        };
    }

    public static final long j() {
        return Math.max(0L, ((Long) C1198v2.f7704V.a(null)).longValue());
    }

    public final boolean h(String str) {
        return "1".equals(this.f7439d.a(str, "measurement.event_sampling_enabled"));
    }

    public final boolean i() {
        if (this.f7437b == null) {
            Boolean boolS = s("app_measurement_lite");
            this.f7437b = boolS;
            if (boolS == null) {
                this.f7437b = Boolean.FALSE;
            }
        }
        return this.f7437b.booleanValue() || !this.f7124a.f7576b;
    }

    public final String k(String str) {
        C1178s3 c1178s3 = this.f7124a;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            C3247p.h(str2);
            return str2;
        } catch (ClassNotFoundException e10) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.b(e10, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e11) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e11, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e12) {
            N2 n12 = c1178s3.f7580f;
            C1178s3.m(n12);
            n12.f6995f.b(e12, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e13) {
            N2 n13 = c1178s3.f7580f;
            C1178s3.m(n13);
            n13.f6995f.b(e13, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final int l(String str, boolean z10) {
        return Math.max(z10 ? Math.max(Math.min(o(str, C1198v2.f7761q0), 500), 100) : 500, 256);
    }

    public final void m() {
        this.f7124a.getClass();
    }

    public final long n(String str, C1191u2 c1191u2) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) c1191u2.a(null)).longValue();
        }
        String strA = this.f7439d.a(str, c1191u2.f7642a);
        if (TextUtils.isEmpty(strA)) {
            return ((Long) c1191u2.a(null)).longValue();
        }
        try {
            return ((Long) c1191u2.a(Long.valueOf(Long.parseLong(strA)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) c1191u2.a(null)).longValue();
        }
    }

    public final int o(String str, C1191u2 c1191u2) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) c1191u2.a(null)).intValue();
        }
        String strA = this.f7439d.a(str, c1191u2.f7642a);
        if (TextUtils.isEmpty(strA)) {
            return ((Integer) c1191u2.a(null)).intValue();
        }
        try {
            return ((Integer) c1191u2.a(Integer.valueOf(Integer.parseInt(strA)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) c1191u2.a(null)).intValue();
        }
    }

    public final double p(String str, C1191u2 c1191u2) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) c1191u2.a(null)).doubleValue();
        }
        String strA = this.f7439d.a(str, c1191u2.f7642a);
        if (TextUtils.isEmpty(strA)) {
            return ((Double) c1191u2.a(null)).doubleValue();
        }
        try {
            return ((Double) c1191u2.a(Double.valueOf(Double.parseDouble(strA)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) c1191u2.a(null)).doubleValue();
        }
    }

    public final boolean q(String str, C1191u2 c1191u2) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) c1191u2.a(null)).booleanValue();
        }
        String strA = this.f7439d.a(str, c1191u2.f7642a);
        return TextUtils.isEmpty(strA) ? ((Boolean) c1191u2.a(null)).booleanValue() : Boolean.valueOf("1".equals(strA)).booleanValue();
    }

    public final Bundle r() {
        C1178s3 c1178s3 = this.f7124a;
        try {
            Context context = c1178s3.f7575a;
            Context context2 = c1178s3.f7575a;
            PackageManager packageManager = context.getPackageManager();
            N2 n10 = c1178s3.f7580f;
            if (packageManager == null) {
                C1178s3.m(n10);
                n10.f6995f.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoA = p402z5.d.a(context2).a(128, context2.getPackageName());
            if (applicationInfoA != null) {
                return applicationInfoA.metaData;
            }
            C1178s3.m(n10);
            n10.f6995f.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6995f.b(e10, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final Boolean s(String str) {
        C3247p.e(str);
        Bundle bundleR = r();
        if (bundleR != null) {
            if (bundleR.containsKey(str)) {
                return Boolean.valueOf(bundleR.getBoolean(str));
            }
            return null;
        }
        N2 n10 = this.f7124a.f7580f;
        C1178s3.m(n10);
        n10.f6995f.a("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    public final boolean t() {
        this.f7124a.getClass();
        Boolean boolS = s("firebase_analytics_collection_deactivated");
        return boolS != null && boolS.booleanValue();
    }

    public final boolean u() {
        Boolean boolS = s("google_analytics_automatic_screen_reporting_enabled");
        return boolS == null || boolS.booleanValue();
    }

    public final zzfe v(String str, boolean z10) {
        Object obj;
        C3247p.e(str);
        Bundle bundleR = r();
        C1178s3 c1178s3 = this.f7124a;
        if (bundleR == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleR.get(str);
        }
        if (obj == null) {
            return zzfe.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return zzfe.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return zzfe.DENIED;
        }
        if (z10 && "eu_consent_policy".equals(obj)) {
            return zzfe.POLICY;
        }
        N2 n11 = c1178s3.f7580f;
        C1178s3.m(n11);
        n11.f6998i.b(str, "Invalid manifest metadata for");
        return zzfe.UNINITIALIZED;
    }
}
