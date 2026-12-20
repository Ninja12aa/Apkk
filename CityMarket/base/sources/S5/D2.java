package S5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.ext.SdkExtensions;
import com.google.android.gms.internal.measurement.C1706j4;
import com.google.android.gms.internal.measurement.C1743l7;
import com.google.android.gms.internal.measurement.C1894u6;
import com.google.android.gms.internal.measurement.C1928w6;
import com.google.android.gms.internal.measurement.C1945x6;
import com.google.android.gms.internal.measurement.InterfaceC1723k4;
import com.google.android.gms.internal.measurement.zzfe;
import com.google.android.gms.internal.measurement.zzfg;
import com.medallia.digital.mobilesdk.C2527f4;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D2 extends G1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6791e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f6792f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f6793g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f6795i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f6796j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f6797k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f6798l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f6799m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f6800n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f6801o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f6802p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6803q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f6804r;

    public D2(C1178s3 c1178s3, long j10, long j11, String str) {
        super(c1178s3);
        this.f6803q = 0L;
        this.f6804r = null;
        this.f6795i = j10;
        this.f6796j = j11;
        this.f6799m = str;
    }

    @Override // S5.G1
    public final boolean j() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:121:0x024a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x015e  */
    /* JADX WARN: Code duplicated, block: B:54:0x017a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0198  */
    /* JADX WARN: Code duplicated, block: B:58:0x019a  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:66:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:78:0x021d  */
    /* JADX WARN: Code duplicated, block: B:82:0x022c  */
    /* JADX WARN: Code duplicated, block: B:83:0x022f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0246  */
    /* JADX WARN: Code duplicated, block: B:91:0x0257 A[Catch: NameNotFoundException -> 0x025d, TRY_LEAVE, TryCatch #4 {NameNotFoundException -> 0x025d, blocks: (B:89:0x0251, B:91:0x0257), top: B:117:0x0251 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x025a A[PHI: r11
      0x025a: PHI (r11v10 int) = (r11v9 int), (r11v11 int) binds: [B:95:0x025d, B:90:0x0255] A[DONT_GENERATE, DONT_INLINE]] */
    public final E6 k(String str) {
        boolean z10;
        long j10;
        String str2;
        long jA;
        long jMin;
        Boolean boolS;
        boolean z11;
        boolean z12;
        long j11;
        String str3;
        String str4;
        Boolean boolS2;
        boolean zBooleanValue;
        String strM;
        C1178s3 c1178s3;
        int i10;
        int i11;
        long j12;
        ApplicationInfo applicationInfoA;
        int extensionVersion;
        g();
        String strM2 = m();
        String strN = n();
        h();
        String str5 = this.f6790d;
        h();
        long j13 = this.f6791e;
        h();
        C3247p.h(this.f6792f);
        String str6 = this.f6792f;
        C1178s3 c1178s4 = this.f7124a;
        c1178s4.f7578d.m();
        h();
        g();
        long j14 = this.f6794h;
        Context context = c1178s4.f7575a;
        z6 z6Var = c1178s4.f7583i;
        if (j14 == 0) {
            C1178s3.k(z6Var);
            String packageName = context.getPackageName();
            z6Var.g();
            C3247p.e(packageName);
            PackageManager packageManager = context.getPackageManager();
            MessageDigest messageDigestB = z6.B();
            long jC = -1;
            C1178s3 c1178s5 = z6Var.f7124a;
            if (messageDigestB == null) {
                N2 n10 = c1178s5.f7580f;
                C1178s3.m(n10);
                n10.f6995f.a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (z6Var.R(context, packageName)) {
                            jC = 0;
                        } else {
                            Signature[] signatureArr = p402z5.d.a(context).b(64, c1178s5.f7575a.getPackageName()).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                N2 n11 = c1178s5.f7580f;
                                C1178s3.m(n11);
                                n11.f6998i.a("Could not get signatures");
                            } else {
                                jC = z6.C(messageDigestB.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e10) {
                        N2 n12 = c1178s5.f7580f;
                        C1178s3.m(n12);
                        n12.f6995f.b(e10, "Package name not found");
                        j14 = 0;
                    }
                }
                j14 = 0;
                this.f6794h = j14;
            }
            j14 = jC;
            this.f6794h = j14;
        }
        long j15 = j14;
        boolean zG = c1178s4.g();
        C1042a3 c1042a3 = c1178s4.f7579e;
        C1178s3.k(c1042a3);
        boolean z13 = !c1042a3.f7202q;
        g();
        boolean zG2 = c1178s4.g();
        C1133m c1133m = c1178s4.f7578d;
        if (zG2) {
            ((InterfaceC1723k4) C1706j4.f18086b.f18087a.f20515a).getClass();
            z10 = zG;
            boolean zQ = c1133m.q(null, C1198v2.f7677H0);
            N2 n13 = c1178s4.f7580f;
            if (!zQ) {
                try {
                    j10 = j15;
                    try {
                        Class<?> clsLoadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                        if (clsLoadClass == null) {
                            str2 = null;
                        } else {
                            try {
                                Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, context);
                                if (objInvoke == null) {
                                    str2 = null;
                                } else {
                                    try {
                                        str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                    } catch (Exception unused) {
                                        C1178s3.m(n13);
                                        n13.f7000k.a("Failed to retrieve Firebase Instance Id");
                                        str2 = null;
                                    }
                                }
                            } catch (Exception unused2) {
                                C1178s3.m(n13);
                                n13.f6999j.a("Failed to obtain Firebase Analytics instance");
                            }
                        }
                    } catch (ClassNotFoundException unused3) {
                    }
                } catch (ClassNotFoundException unused4) {
                    j10 = j15;
                }
                C1178s3.k(c1042a3);
                jA = c1042a3.f7191f.a();
                jMin = c1178s4.f7573E;
                if (jA != 0) {
                    jMin = Math.min(jMin, jA);
                }
                long j16 = jMin;
                h();
                int i12 = this.f6800n;
                boolS = c1133m.s("google_analytics_adid_collection_enabled");
                if (boolS != null || boolS.booleanValue()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                C1178s3.k(c1042a3);
                c1042a3.g();
                boolean z14 = c1042a3.l().getBoolean("deferred_analytics_collection", false);
                if (c1133m.v("google_analytics_default_allow_ad_personalization_signals", true) != zzfe.GRANTED) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                Boolean boolValueOf = Boolean.valueOf(z12);
                List list = this.f6797k;
                String strH = c1042a3.n().h();
                if (this.f6798l == null) {
                    C1178s3.k(z6Var);
                    byte[] bArr = new byte[16];
                    z6Var.k0().nextBytes(bArr);
                    this.f6798l = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
                }
                String str7 = this.f6798l;
                if (c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
                    g();
                    j11 = 0;
                    if (this.f6803q == 0) {
                        str3 = str6;
                    } else {
                        c1178s4.f7585k.getClass();
                        str3 = str6;
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.f6803q;
                        if (this.f6802p != null && jCurrentTimeMillis > C2527f4.b.f24738d && this.f6804r == null) {
                            l();
                        }
                    }
                    if (this.f6802p == null) {
                        l();
                    }
                    str4 = this.f6802p;
                } else {
                    str3 = str6;
                    j11 = 0;
                    str4 = null;
                }
                boolS2 = c1133m.s("google_analytics_sgtm_upload_enabled");
                if (boolS2 == null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = boolS2.booleanValue();
                }
                C1178s3.k(z6Var);
                strM = m();
                c1178s3 = z6Var.f7124a;
                if (c1178s3.f7575a.getPackageManager() == null) {
                    j12 = j11;
                } else {
                    try {
                        i10 = 0;
                        try {
                            applicationInfoA = p402z5.d.a(c1178s3.f7575a).a(0, strM);
                            if (applicationInfoA != null) {
                                i11 = applicationInfoA.targetSdkVersion;
                            } else {
                                i11 = i10;
                            }
                        } catch (PackageManager.NameNotFoundException unused5) {
                            N2 n14 = c1178s3.f7580f;
                            C1178s3.m(n14);
                            n14.f7001l.b(strM, "PackageManager failed to find running app: app_id");
                        }
                    } catch (PackageManager.NameNotFoundException unused6) {
                        i10 = 0;
                    }
                    j12 = i11;
                }
                C1178s3.k(c1042a3);
                C1945x6 c1945x6N = c1042a3.n();
                C1178s3.k(c1042a3);
                c1042a3.g();
                String str8 = C1928w6.c(c1042a3.l().getString("dma_consent_settings", null)).f18443b;
                C1178s3.k(z6Var);
                if (Build.VERSION.SDK_INT >= 30 || SdkExtensions.getExtensionVersion(30) <= 3) {
                    extensionVersion = 0;
                } else {
                    extensionVersion = SdkExtensions.getExtensionVersion(1000000);
                }
                C1178s3.k(z6Var);
                z6Var.g();
                String str9 = c1133m.f7438c;
                String strValueOf = String.valueOf(C1945x6.i(new C1894u6(c1133m.v("google_analytics_default_allow_ad_personalization_signals", true)).f18409a));
                int iZza = c1178s4.t().n().zza();
                long jA2 = c1042a3.f7200o.a();
                C1743l7 c1743l7 = c1178s4.f7582h;
                C1178s3.l(c1743l7);
                c1743l7.g();
                return new E6(strM2, strN, str5, j13, str3, 192000L, j10, str, z10, z13, str2, j16, i12, z11, z14, boolValueOf, this.f6795i, list, strH, str7, str4, zBooleanValue, j12, c1945x6N.f18470b, str8, extensionVersion, 0L, str9, strValueOf, c1178s4.f7573E, iZza, c1178s4.f7574F, jA2, c1743l7.f18136d, c1042a3.f7196k.a());
            }
            C1178s3.m(n13);
            n13.f7003n.a("Disabled IID for tests.");
        } else {
            z10 = zG;
        }
        j10 = j15;
        str2 = null;
        C1178s3.k(c1042a3);
        jA = c1042a3.f7191f.a();
        jMin = c1178s4.f7573E;
        if (jA != 0) {
            jMin = Math.min(jMin, jA);
        }
        long j17 = jMin;
        h();
        int i13 = this.f6800n;
        boolS = c1133m.s("google_analytics_adid_collection_enabled");
        if (boolS != null) {
            z11 = true;
        } else {
            z11 = true;
        }
        C1178s3.k(c1042a3);
        c1042a3.g();
        boolean z15 = c1042a3.l().getBoolean("deferred_analytics_collection", false);
        if (c1133m.v("google_analytics_default_allow_ad_personalization_signals", true) != zzfe.GRANTED) {
            z12 = true;
        } else {
            z12 = false;
        }
        Boolean boolValueOf2 = Boolean.valueOf(z12);
        List list2 = this.f6797k;
        String strH2 = c1042a3.n().h();
        if (this.f6798l == null) {
            C1178s3.k(z6Var);
            byte[] bArr2 = new byte[16];
            z6Var.k0().nextBytes(bArr2);
            this.f6798l = String.format(Locale.US, "%032x", new BigInteger(1, bArr2));
        }
        String str10 = this.f6798l;
        if (c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
            str3 = str6;
            j11 = 0;
            str4 = null;
        } else {
            g();
            j11 = 0;
            if (this.f6803q == 0) {
                str3 = str6;
            } else {
                c1178s4.f7585k.getClass();
                str3 = str6;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.f6803q;
                if (this.f6802p != null) {
                    l();
                }
            }
            if (this.f6802p == null) {
                l();
            }
            str4 = this.f6802p;
        }
        boolS2 = c1133m.s("google_analytics_sgtm_upload_enabled");
        if (boolS2 == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolS2.booleanValue();
        }
        C1178s3.k(z6Var);
        strM = m();
        c1178s3 = z6Var.f7124a;
        if (c1178s3.f7575a.getPackageManager() == null) {
            j12 = j11;
        } else {
            i10 = 0;
            applicationInfoA = p402z5.d.a(c1178s3.f7575a).a(0, strM);
            if (applicationInfoA != null) {
                i11 = applicationInfoA.targetSdkVersion;
            } else {
                i11 = i10;
            }
            j12 = i11;
        }
        C1178s3.k(c1042a3);
        C1945x6 c1945x6N2 = c1042a3.n();
        C1178s3.k(c1042a3);
        c1042a3.g();
        String str11 = C1928w6.c(c1042a3.l().getString("dma_consent_settings", null)).f18443b;
        C1178s3.k(z6Var);
        if (Build.VERSION.SDK_INT >= 30) {
            extensionVersion = 0;
        } else {
            extensionVersion = 0;
        }
        C1178s3.k(z6Var);
        z6Var.g();
        String str12 = c1133m.f7438c;
        String strValueOf2 = String.valueOf(C1945x6.i(new C1894u6(c1133m.v("google_analytics_default_allow_ad_personalization_signals", true)).f18409a));
        int iZza2 = c1178s4.t().n().zza();
        long jA3 = c1042a3.f7200o.a();
        C1743l7 c1743l8 = c1178s4.f7582h;
        C1178s3.l(c1743l8);
        c1743l8.g();
        return new E6(strM2, strN, str5, j13, str3, 192000L, j10, str, z10, z13, str2, j17, i13, z11, z15, boolValueOf2, this.f6795i, list2, strH2, str10, str4, zBooleanValue, j12, c1945x6N2.f18470b, str11, extensionVersion, 0L, str12, strValueOf2, c1178s4.f7573E, iZza2, c1178s4.f7574F, jA3, c1743l8.f18136d, c1042a3.f7196k.a());
    }

    public final void l() {
        String str;
        g();
        C1178s3 c1178s3 = this.f7124a;
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        boolean zJ = c1042a3.n().j(zzfg.ANALYTICS_STORAGE);
        N2 n10 = c1178s3.f7580f;
        if (zJ) {
            byte[] bArr = new byte[16];
            z6 z6Var = c1178s3.f7583i;
            C1178s3.k(z6Var);
            z6Var.k0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            C1178s3.m(n10);
            n10.f7002m.a("Analytics Storage consent is not granted");
            str = null;
        }
        C1178s3.m(n10);
        n10.f7002m.a("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.f6802p = str;
        c1178s3.f7585k.getClass();
        this.f6803q = System.currentTimeMillis();
    }

    public final String m() {
        h();
        C3247p.h(this.f6789c);
        return this.f6789c;
    }

    public final String n() {
        g();
        h();
        C3247p.h(this.f6801o);
        return this.f6801o;
    }
}
