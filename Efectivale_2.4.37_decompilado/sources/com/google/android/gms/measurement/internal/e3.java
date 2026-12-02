package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e3 extends x3 {

    /* renamed from: c, reason: collision with root package name */
    private String f8204c;

    /* renamed from: d, reason: collision with root package name */
    private String f8205d;

    /* renamed from: e, reason: collision with root package name */
    private int f8206e;

    /* renamed from: f, reason: collision with root package name */
    private String f8207f;

    /* renamed from: g, reason: collision with root package name */
    private String f8208g;

    /* renamed from: h, reason: collision with root package name */
    private long f8209h;

    /* renamed from: i, reason: collision with root package name */
    private final long f8210i;

    /* renamed from: j, reason: collision with root package name */
    private List f8211j;

    /* renamed from: k, reason: collision with root package name */
    private String f8212k;

    /* renamed from: l, reason: collision with root package name */
    private int f8213l;

    /* renamed from: m, reason: collision with root package name */
    private String f8214m;

    /* renamed from: n, reason: collision with root package name */
    private String f8215n;

    /* renamed from: o, reason: collision with root package name */
    private String f8216o;

    /* renamed from: p, reason: collision with root package name */
    private long f8217p;

    /* renamed from: q, reason: collision with root package name */
    private String f8218q;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e3(v4 v4Var, long j6) {
        super(v4Var);
        this.f8217p = 0L;
        this.f8218q = null;
        this.f8210i = j6;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:1|(1:3)(6:66|67|(1:69)(2:84|(1:86))|70|71|(20:73|(1:75)(1:82)|77|78|5|(1:65)(1:9)|10|11|13|(1:15)|16|17|(1:19)|20|(3:22|(1:24)(1:26)|25)|(3:28|(1:30)(1:33)|31)|34|(3:36|(1:38)(3:45|(3:48|(1:50)(1:51)|46)|52)|(2:40|41)(2:43|44))|53|(0)(0)))|4|5|(1:7)|65|10|11|13|(0)|16|17|(0)|20|(0)|(0)|34|(0)|53|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01bb, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01de, code lost:
    
        r11.f8546a.b().r().c("Fetching Google App Id failed with exception. appId", com.google.android.gms.measurement.internal.m3.z(r0), r2);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0194 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:17:0x0173, B:20:0x018c, B:22:0x0194, B:25:0x01b2, B:26:0x01ae, B:28:0x01bf, B:30:0x01d5, B:31:0x01da, B:33:0x01d8), top: B:16:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01bf A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:17:0x0173, B:20:0x018c, B:22:0x0194, B:25:0x01b2, B:26:0x01ae, B:28:0x01bf, B:30:0x01d5, B:31:0x01da, B:33:0x01d8), top: B:16:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00b6  */
    @Override // com.google.android.gms.measurement.internal.x3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void l() {
        String str;
        String str2;
        PackageInfo packageInfo;
        Object[] objArr;
        int x6;
        List y6;
        String b7;
        String str3;
        String packageName = this.f8546a.f().getPackageName();
        PackageManager packageManager = this.f8546a.f().getPackageManager();
        int i6 = Integer.MIN_VALUE;
        String str4 = "";
        String str5 = "unknown";
        String str6 = "Unknown";
        if (packageManager == null) {
            this.f8546a.b().r().b("PackageManager is null, app identity information might be inaccurate. appId", m3.z(packageName));
        } else {
            try {
                str5 = packageManager.getInstallerPackageName(packageName);
            } catch (IllegalArgumentException unused) {
                this.f8546a.b().r().b("Error retrieving app installer package name. appId", m3.z(packageName));
            }
            if (str5 == null) {
                str5 = "manual_install";
            } else if ("com.android.vending".equals(str5)) {
                str5 = "";
            }
            try {
                packageInfo = packageManager.getPackageInfo(this.f8546a.f().getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused2) {
                str = "Unknown";
            }
            if (packageInfo != null) {
                CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                if (TextUtils.isEmpty(applicationLabel)) {
                    str2 = "Unknown";
                } else {
                    str2 = applicationLabel.toString();
                }
                try {
                    str6 = packageInfo.versionName;
                    i6 = packageInfo.versionCode;
                } catch (PackageManager.NameNotFoundException unused3) {
                    str = str6;
                    str6 = str2;
                    this.f8546a.b().r().c("Error retrieving package info. appId, appName", m3.z(packageName), str6);
                    str2 = str6;
                    str6 = str;
                    this.f8204c = packageName;
                    this.f8207f = str5;
                    this.f8205d = str6;
                    this.f8206e = i6;
                    this.f8208g = str2;
                    this.f8209h = 0L;
                    if (TextUtils.isEmpty(this.f8546a.O())) {
                    }
                    objArr = false;
                    x6 = this.f8546a.x();
                    switch (x6) {
                    }
                    this.f8214m = "";
                    this.f8215n = "";
                    this.f8546a.d();
                    if (objArr != false) {
                    }
                    b7 = e7.b(this.f8546a.f(), "google_app_id", this.f8546a.R());
                    if (true != TextUtils.isEmpty(b7)) {
                    }
                    this.f8214m = str4;
                    if (!TextUtils.isEmpty(b7)) {
                    }
                    if (x6 == 0) {
                    }
                    this.f8211j = null;
                    this.f8546a.d();
                    y6 = this.f8546a.z().y("analytics.safelisted_events");
                    if (y6 != null) {
                    }
                    this.f8211j = y6;
                    if (packageManager == null) {
                    }
                }
                this.f8204c = packageName;
                this.f8207f = str5;
                this.f8205d = str6;
                this.f8206e = i6;
                this.f8208g = str2;
                this.f8209h = 0L;
                if (TextUtils.isEmpty(this.f8546a.O()) && "am".equals(this.f8546a.P())) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                x6 = this.f8546a.x();
                switch (x6) {
                    case 0:
                        this.f8546a.b().v().a("App measurement collection enabled");
                        break;
                    case 1:
                        this.f8546a.b().u().a("App measurement deactivated via the manifest");
                        break;
                    case 2:
                        this.f8546a.b().v().a("App measurement deactivated via the init parameters");
                        break;
                    case 3:
                        this.f8546a.b().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        break;
                    case 4:
                        this.f8546a.b().u().a("App measurement disabled via the manifest");
                        break;
                    case 5:
                        this.f8546a.b().v().a("App measurement disabled via the init parameters");
                        break;
                    case 6:
                        this.f8546a.b().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        break;
                    case 7:
                        this.f8546a.b().u().a("App measurement disabled via the global data collection setting");
                        break;
                    default:
                        this.f8546a.b().u().a("App measurement disabled due to denied storage consent");
                        break;
                }
                this.f8214m = "";
                this.f8215n = "";
                this.f8546a.d();
                if (objArr != false) {
                    this.f8215n = this.f8546a.O();
                }
                b7 = e7.b(this.f8546a.f(), "google_app_id", this.f8546a.R());
                if (true != TextUtils.isEmpty(b7)) {
                    str4 = b7;
                }
                this.f8214m = str4;
                if (!TextUtils.isEmpty(b7)) {
                    Context f6 = this.f8546a.f();
                    String R = this.f8546a.R();
                    t1.e.m(f6);
                    Resources resources = f6.getResources();
                    if (TextUtils.isEmpty(R)) {
                        R = o4.a(f6);
                    }
                    this.f8215n = o4.b("admob_app_id", resources, R);
                }
                if (x6 == 0) {
                    k3 v6 = this.f8546a.b().v();
                    String str7 = this.f8204c;
                    if (TextUtils.isEmpty(this.f8214m)) {
                        str3 = this.f8215n;
                    } else {
                        str3 = this.f8214m;
                    }
                    v6.c("App measurement enabled for app package, google app id", str7, str3);
                }
                this.f8211j = null;
                this.f8546a.d();
                y6 = this.f8546a.z().y("analytics.safelisted_events");
                if (y6 != null) {
                    if (y6.isEmpty()) {
                        this.f8546a.b().x().a("Safelisted event list is empty. Ignoring");
                    } else {
                        Iterator it = y6.iterator();
                        while (it.hasNext()) {
                            if (!this.f8546a.N().Q("safelisted event", (String) it.next())) {
                            }
                        }
                    }
                    if (packageManager == null) {
                        this.f8213l = c2.a.a(this.f8546a.f()) ? 1 : 0;
                        return;
                    } else {
                        this.f8213l = 0;
                        return;
                    }
                }
                this.f8211j = y6;
                if (packageManager == null) {
                }
            }
        }
        str2 = "Unknown";
        this.f8204c = packageName;
        this.f8207f = str5;
        this.f8205d = str6;
        this.f8206e = i6;
        this.f8208g = str2;
        this.f8209h = 0L;
        if (TextUtils.isEmpty(this.f8546a.O())) {
        }
        objArr = false;
        x6 = this.f8546a.x();
        switch (x6) {
        }
        this.f8214m = "";
        this.f8215n = "";
        this.f8546a.d();
        if (objArr != false) {
        }
        b7 = e7.b(this.f8546a.f(), "google_app_id", this.f8546a.R());
        if (true != TextUtils.isEmpty(b7)) {
        }
        this.f8214m = str4;
        if (!TextUtils.isEmpty(b7)) {
        }
        if (x6 == 0) {
        }
        this.f8211j = null;
        this.f8546a.d();
        y6 = this.f8546a.z().y("analytics.safelisted_events");
        if (y6 != null) {
        }
        this.f8211j = y6;
        if (packageManager == null) {
        }
    }

    @Override // com.google.android.gms.measurement.internal.x3
    protected final boolean n() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int o() {
        i();
        return this.f8213l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int p() {
        i();
        return this.f8206e;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v0 com.google.android.gms.measurement.internal.zzq, still in use, count: 2, list:
          (r2v0 com.google.android.gms.measurement.internal.zzq) from 0x019a: MOVE (r21v1 com.google.android.gms.measurement.internal.zzq) = (r2v0 com.google.android.gms.measurement.internal.zzq) (LINE:411)
          (r2v0 com.google.android.gms.measurement.internal.zzq) from 0x0195: MOVE (r21v4 com.google.android.gms.measurement.internal.zzq) = (r2v0 com.google.android.gms.measurement.internal.zzq) (LINE:406)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:80)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:56)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:447)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    final com.google.android.gms.measurement.internal.zzq q(java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.e3.q(java.lang.String):com.google.android.gms.measurement.internal.zzq");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String r() {
        i();
        return this.f8215n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String s() {
        i();
        t1.e.m(this.f8204c);
        return this.f8204c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String t() {
        h();
        i();
        t1.e.m(this.f8214m);
        return this.f8214m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final List u() {
        return this.f8211j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v() {
        String format;
        String str;
        h();
        if (!this.f8546a.F().q().i(g.ANALYTICS_STORAGE)) {
            this.f8546a.b().q().a("Analytics Storage consent is not granted");
            format = null;
        } else {
            byte[] bArr = new byte[16];
            this.f8546a.N().u().nextBytes(bArr);
            format = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        }
        k3 q6 = this.f8546a.b().q();
        if (format == null) {
            str = "null";
        } else {
            str = "not null";
        }
        q6.a(String.format("Resetting session stitching token to %s", str));
        this.f8216o = format;
        this.f8217p = this.f8546a.c().a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean w(String str) {
        String str2 = this.f8218q;
        boolean z6 = false;
        if (str2 != null && !str2.equals(str)) {
            z6 = true;
        }
        this.f8218q = str;
        return z6;
    }
}
