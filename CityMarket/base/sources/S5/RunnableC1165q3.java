package S5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C1743l7;
import com.google.android.gms.internal.measurement.C1844r7;
import com.google.android.gms.internal.measurement.C1928w6;
import com.google.android.gms.internal.measurement.C1945x6;
import com.google.android.gms.internal.measurement.C1978z5;
import com.google.android.gms.internal.measurement.V6;
import com.google.android.gms.internal.measurement.zzfe;
import com.google.android.gms.internal.measurement.zzfg;
import com.google.android.gms.internal.measurement.zzkp;
import com.huawei.hms.android.SystemUtils;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1165q3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1067d4 f7535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1178s3 f7536b;

    public RunnableC1165q3(C1178s3 c1178s3, C1067d4 c1067d4) {
        this.f7535a = c1067d4;
        Objects.requireNonNull(c1178s3);
        this.f7536b = c1178s3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c0 A[Catch: NotFoundException -> 0x02c5, TRY_LEAVE, TryCatch #1 {NotFoundException -> 0x02c5, blocks: (B:101:0x02af, B:104:0x02c0), top: B:278:0x02af }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:112:0x02db  */
    /* JADX WARN: Code duplicated, block: B:113:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:116:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:119:0x0304 A[EDGE_INSN: B:119:0x0304->B:120:0x0306 BREAK  A[LOOP:0: B:114:0x02ea->B:292:?]] */
    /* JADX WARN: Code duplicated, block: B:121:0x0308  */
    /* JADX WARN: Code duplicated, block: B:122:0x030f  */
    /* JADX WARN: Code duplicated, block: B:125:0x032a  */
    /* JADX WARN: Code duplicated, block: B:127:0x034b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0353  */
    /* JADX WARN: Code duplicated, block: B:131:0x037f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0388  */
    /* JADX WARN: Code duplicated, block: B:135:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:138:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:140:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:142:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:145:0x0443  */
    /* JADX WARN: Code duplicated, block: B:147:0x0493  */
    /* JADX WARN: Code duplicated, block: B:149:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:151:0x0512  */
    /* JADX WARN: Code duplicated, block: B:152:0x0515  */
    /* JADX WARN: Code duplicated, block: B:154:0x051f  */
    /* JADX WARN: Code duplicated, block: B:155:0x0536  */
    /* JADX WARN: Code duplicated, block: B:156:0x0541  */
    /* JADX WARN: Code duplicated, block: B:159:0x0562 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x0564  */
    /* JADX WARN: Code duplicated, block: B:176:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:179:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:182:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:185:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:187:0x0605 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x061e  */
    /* JADX WARN: Code duplicated, block: B:194:0x0624  */
    /* JADX WARN: Code duplicated, block: B:196:0x0644  */
    /* JADX WARN: Code duplicated, block: B:200:0x0674  */
    /* JADX WARN: Code duplicated, block: B:203:0x068e  */
    /* JADX WARN: Code duplicated, block: B:208:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:210:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:212:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:213:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:216:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:219:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:223:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:226:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:228:0x070c  */
    /* JADX WARN: Code duplicated, block: B:230:0x071c  */
    /* JADX WARN: Code duplicated, block: B:232:0x073c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:235:0x0747  */
    /* JADX WARN: Code duplicated, block: B:237:0x0763  */
    /* JADX WARN: Code duplicated, block: B:238:0x0771  */
    /* JADX WARN: Code duplicated, block: B:241:0x0782  */
    /* JADX WARN: Code duplicated, block: B:246:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:255:0x081a  */
    /* JADX WARN: Code duplicated, block: B:258:0x0823  */
    /* JADX WARN: Code duplicated, block: B:260:0x082b  */
    /* JADX WARN: Code duplicated, block: B:264:0x0838  */
    /* JADX WARN: Code duplicated, block: B:268:0x0868  */
    /* JADX WARN: Code duplicated, block: B:278:0x02af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0178 A[Catch: NameNotFoundException -> 0x019f, TryCatch #3 {NameNotFoundException -> 0x019f, blocks: (B:41:0x016d, B:43:0x0178, B:45:0x0184), top: B:282:0x016d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0184 A[Catch: NameNotFoundException -> 0x019f, TRY_LEAVE, TryCatch #3 {NameNotFoundException -> 0x019f, blocks: (B:41:0x016d, B:43:0x0178, B:45:0x0184), top: B:282:0x016d }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0189  */
    /* JADX WARN: Code duplicated, block: B:57:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:65:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01db  */
    /* JADX WARN: Code duplicated, block: B:69:0x01df  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:72:0x020a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0215  */
    /* JADX WARN: Code duplicated, block: B:74:0x0220  */
    /* JADX WARN: Code duplicated, block: B:75:0x022b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0236  */
    /* JADX WARN: Code duplicated, block: B:80:0x024a  */
    /* JADX WARN: Code duplicated, block: B:81:0x024b A[Catch: IllegalStateException -> 0x026c, TryCatch #6 {IllegalStateException -> 0x026c, blocks: (B:78:0x0242, B:82:0x0251, B:86:0x0259, B:88:0x025d, B:81:0x024b), top: B:288:0x0242 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0257  */
    /* JADX WARN: Code duplicated, block: B:85:0x0258  */
    /* JADX WARN: Code duplicated, block: B:88:0x025d A[Catch: IllegalStateException -> 0x026c, TRY_LEAVE, TryCatch #6 {IllegalStateException -> 0x026c, blocks: (B:78:0x0242, B:82:0x0251, B:86:0x0259, B:88:0x025d, B:81:0x024b), top: B:288:0x0242 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0290  */
    /* JADX WARN: Code duplicated, block: B:96:0x029e  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a5  */
    /* JADX WARN: Type inference failed for: r2v22, types: [S5.K4] */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        String str3;
        String string;
        int i10;
        String str4;
        String str5;
        PackageInfo packageInfo;
        CharSequence applicationLabel;
        String str6;
        int iH;
        List listAsList;
        Bundle bundleR;
        C1178s3 c1178s3;
        Integer numValueOf;
        String[] stringArray;
        C1844r7 c1844r7;
        N2 n10;
        L2 l9;
        String strM;
        L2 l10;
        int i11;
        AtomicInteger atomicInteger;
        int i12;
        L2 l11;
        boolean zBooleanValue;
        C1743l7 c1743l7;
        final R4 r10;
        zzkp zzkpVarN;
        zzkp zzkpVar;
        z6 z6Var;
        C1945x6 c1945x6N;
        zzfe zzfeVarV;
        zzfe zzfeVar;
        C1945x6 c1945x6A;
        zzfe zzfeVarV2;
        L2 l12;
        zzfe zzfeVarV3;
        Boolean boolS;
        C1178s3 c1178s4;
        X2 x10;
        long jA;
        long j10;
        I6 i13;
        boolean zIsEmpty;
        Z2 z10;
        boolean zG;
        SharedPreferences sharedPreferences;
        String strN;
        String string2;
        boolean zIsEmpty2;
        Boolean boolValueOf;
        z6 z6Var2;
        L2 l13;
        Context context;
        int i14;
        C1844r7 c1844r7T;
        Long l14;
        long jLongValue;
        zzkp zzkpVarN2;
        C1178s3 c1178s5;
        int iSchedule;
        String str7;
        Iterator it;
        String str8;
        z6 z6Var3;
        String strA;
        Bundle bundle;
        C1178s3 c1178s6 = this.f7536b;
        V6 v10 = c1178s6.f7581g;
        C1178s3.m(v10);
        v10.g();
        C1133m c1133m = c1178s6.f7578d;
        c1133m.f7124a.getClass();
        C1195v c1195v = new C1195v(c1178s6);
        c1195v.j();
        c1178s6.f7593s = c1195v;
        C1067d4 c1067d4 = this.f7535a;
        C1978z5 c1978z5 = c1067d4.f7260d;
        D2 d10 = new D2(c1178s6, c1067d4.f7259c, c1978z5 == null ? 0L : c1978z5.f18523a, (c1978z5 == null || (bundle = c1978z5.f18526d) == null) ? "" : bundle.getString("runtime_google_app_id", ""));
        d10.i();
        c1178s6.f7594t = d10;
        com.google.android.gms.internal.measurement.K6 k10 = new com.google.android.gms.internal.measurement.K6(c1178s6);
        k10.i();
        c1178s6.f7591q = k10;
        H5 h10 = new H5(c1178s6);
        h10.i();
        c1178s6.f7592r = h10;
        z6 z6Var4 = c1178s6.f7583i;
        if (z6Var4.f7139b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        z6Var4.g();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                N2 n11 = z6Var4.f7124a.f7580f;
                C1178s3.m(n11);
                n11.f6998i.a("Utils falling back to Random for random id");
            }
        }
        z6Var4.f7853d.set(jNextLong);
        C1178s3 c1178s7 = z6Var4.f7124a;
        c1178s7.f7572D.incrementAndGet();
        z6Var4.f7139b = true;
        C1042a3 c1042a3 = c1178s6.f7579e;
        if (c1042a3.f7139b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        SharedPreferences sharedPreferences2 = c1042a3.f7124a.f7575a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        c1042a3.f7188c = sharedPreferences2;
        boolean z11 = sharedPreferences2.getBoolean("has_been_opened", false);
        c1042a3.f7202q = z11;
        if (!z11) {
            SharedPreferences.Editor editorEdit = c1042a3.f7188c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        c1042a3.f7190e = new Y2(c1042a3, "health_monitor", Math.max(0L, ((Long) C1198v2.f7723d.a(null)).longValue()), null);
        c1042a3.f7124a.f7572D.incrementAndGet();
        c1042a3.f7139b = true;
        D2 d11 = c1178s6.f7594t;
        if (d11.f6880b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        C1178s3 c1178s8 = d11.f7124a;
        N2 n12 = c1178s8.f7580f;
        C1178s3.m(n12);
        n12.f7003n.c(Long.valueOf(d11.f6796j), Long.valueOf(d11.f6795i), "sdkVersion bundled with app, dynamiteVersion");
        Context context2 = c1178s8.f7575a;
        String packageName = context2.getPackageName();
        PackageManager packageManager = context2.getPackageManager();
        N2 n13 = c1178s8.f7580f;
        String str9 = "";
        String installerPackageName = SystemUtils.UNKNOWN;
        try {
            if (packageManager != null) {
                str = "Unknown";
                str2 = "Can't initialize twice";
                try {
                    installerPackageName = packageManager.getInstallerPackageName(packageName);
                } catch (IllegalArgumentException unused) {
                    C1178s3.m(n13);
                    n13.f6995f.b(N2.p(packageName), "Error retrieving app installer package name. appId");
                }
                String str10 = installerPackageName;
                try {
                    if (str10 != null) {
                        if ("com.android.vending".equals(str10)) {
                            installerPackageName = "";
                        }
                        packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                        if (packageInfo != null) {
                            applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                            if (TextUtils.isEmpty(applicationLabel)) {
                                string = str;
                            } else {
                                string = applicationLabel.toString();
                            }
                            try {
                                str6 = packageInfo.versionName;
                                try {
                                    str4 = installerPackageName;
                                    i10 = packageInfo.versionCode;
                                    str5 = str6;
                                } catch (PackageManager.NameNotFoundException unused2) {
                                    str3 = string;
                                    str = str6;
                                    C1178s3.m(n13);
                                    n13.f6995f.c(N2.p(packageName), str3, "Error retrieving package info. appId, appName");
                                    string = str3;
                                    i10 = Integer.MIN_VALUE;
                                    str4 = installerPackageName;
                                    str5 = str;
                                }
                            } catch (PackageManager.NameNotFoundException unused3) {
                                str3 = string;
                            }
                        }
                        d11.f6789c = packageName;
                        d11.f6792f = str4;
                        d11.f6790d = str5;
                        d11.f6791e = i10;
                        d11.f6793g = string;
                        d11.f6794h = 0L;
                        iH = c1178s8.h();
                        if (iH == 0) {
                            C1178s3.m(n13);
                            n13.f7003n.a("App measurement collection enabled");
                        } else if (iH == 1) {
                            C1178s3.m(n13);
                            n13.f7001l.a("App measurement deactivated via the manifest");
                        } else if (iH == 3) {
                            C1178s3.m(n13);
                            n13.f7001l.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        } else if (iH == 4) {
                            C1178s3.m(n13);
                            n13.f7001l.a("App measurement disabled via the manifest");
                        } else if (iH == 6) {
                            C1178s3.m(n13);
                            n13.f7000k.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        } else if (iH == 7) {
                            C1178s3.m(n13);
                            n13.f7001l.a("App measurement disabled via the global data collection setting");
                        } else if (iH != 8) {
                            C1178s3.m(n13);
                            n13.f7001l.a("App measurement disabled");
                            C1178s3.m(n13);
                            n13.f6996g.a("Invalid scion state in identity");
                        } else {
                            C1178s3.m(n13);
                            n13.f7001l.a("App measurement disabled due to denied storage consent");
                        }
                        d11.f6801o = "";
                        strA = d11.f6799m;
                        if (TextUtils.isEmpty(strA)) {
                            strA = Z3.a(context2, c1178s8.f7590p);
                        }
                        if (!TextUtils.isEmpty(strA)) {
                            str9 = strA;
                        }
                        d11.f6801o = str9;
                        if (iH == 0) {
                            C1178s3.m(n13);
                            n13.f7003n.c(d11.f6789c, d11.f6801o, "App measurement enabled for app package, google app id");
                        }
                        listAsList = null;
                        d11.f6797k = null;
                        C1133m c1133m2 = c1178s8.f7578d;
                        c1133m2.getClass();
                        C3247p.e("analytics.safelisted_events");
                        bundleR = c1133m2.r();
                        c1178s3 = c1133m2.f7124a;
                        if (bundleR != null) {
                            if (bundleR.containsKey("analytics.safelisted_events")) {
                                numValueOf = Integer.valueOf(bundleR.getInt("analytics.safelisted_events"));
                            }
                            if (numValueOf != null) {
                                try {
                                    stringArray = c1178s3.f7575a.getResources().getStringArray(numValueOf.intValue());
                                    if (stringArray == null) {
                                        listAsList = Arrays.asList(stringArray);
                                    }
                                } catch (Resources.NotFoundException e10) {
                                    N2 n14 = c1178s3.f7580f;
                                    C1178s3.m(n14);
                                    n14.f6995f.b(e10, "Failed to load string array from metadata: resource not found");
                                }
                            }
                            if (listAsList != null) {
                                d11.f6797k = listAsList;
                                break;
                            }
                            if (listAsList.isEmpty()) {
                                it = listAsList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        d11.f6797k = listAsList;
                                        break;
                                    } else {
                                        str8 = (String) it.next();
                                        z6Var3 = c1178s8.f7583i;
                                        C1178s3.k(z6Var3);
                                    }
                                } while (z6Var3.q0("safelisted event", str8));
                            } else {
                                C1178s3.m(n13);
                                n13.f7000k.a("Safelisted event list is empty. Ignoring");
                            }
                            if (packageManager != null) {
                                d11.f6800n = p402z5.b.a(context2) ? 1 : 0;
                            } else {
                                d11.f6800n = 0;
                            }
                            d11.f7124a.f7572D.incrementAndGet();
                            d11.f6880b = true;
                            c1844r7 = new C1844r7(c1178s6);
                            c1844r7.i();
                            c1178s6.f7595u = c1844r7;
                            if (!c1844r7.f6880b) {
                                throw new IllegalStateException(str2);
                            }
                            c1844r7.f18303c = (JobScheduler) c1844r7.f7124a.f7575a.getSystemService("jobscheduler");
                            c1844r7.f7124a.f7572D.incrementAndGet();
                            c1844r7.f6880b = true;
                            if (c1133m.q(null, C1198v2.m1)) {
                                c1178s6.f7596v = new C1161q(c1178s6);
                            } else {
                                c1178s6.f7596v = null;
                            }
                            n10 = c1178s6.f7580f;
                            C1178s3.m(n10);
                            c1133m.m();
                            l9 = n10.f7001l;
                            l9.b(192000L, "App measurement initialized, version");
                            C1178s3.m(n10);
                            l9.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                            strM = d10.m();
                            if (z6Var4.O(strM, c1133m.f7438c)) {
                                C1178s3.m(n10);
                                l9.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                            } else {
                                C1178s3.m(n10);
                                l9.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM)));
                            }
                            C1178s3.m(n10);
                            l10 = n10.f7002m;
                            l10.a("Debug-level message logging enabled");
                            i11 = c1178s6.f7570B;
                            atomicInteger = c1178s6.f7572D;
                            i12 = atomicInteger.get();
                            l11 = n10.f6995f;
                            if (i11 != i12) {
                                C1178s3.m(n10);
                                l11.c(Integer.valueOf(c1178s6.f7570B), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                            }
                            c1178s6.f7597w = true;
                            V6 v11 = c1178s6.f7581g;
                            C1178s3.m(v11);
                            v11.g();
                            zBooleanValue = ((Boolean) C1198v2.f7728e1.a(null)).booleanValue();
                            c1743l7 = c1178s6.f7582h;
                            r10 = c1178s6.f7587m;
                            if (zBooleanValue) {
                                c1178s6.f7585k.getClass();
                                if (c1042a3.p(System.currentTimeMillis())) {
                                    C1178s3.l(c1743l7);
                                    c1743l7.g();
                                    if (c1743l7.f18136d) {
                                        C1178s3.l(r10);
                                        r10.v("auto", System.currentTimeMillis(), null, "_sid");
                                        C1178s3.l(r10);
                                        r10.v("auto", System.currentTimeMillis(), null, "_sno");
                                        C1178s3.l(r10);
                                        r10.v("auto", System.currentTimeMillis(), null, "_se");
                                        c1042a3.f7201p.b(0L);
                                    }
                                }
                            }
                            zzkpVarN = c1178s6.t().n();
                            zzkpVar = zzkp.CLIENT_UPLOAD_ELIGIBLE;
                            if (zzkpVarN == zzkpVar) {
                                z6Var4.g();
                                IntentFilter intentFilter = new IntentFilter();
                                intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                p270r0.a.d(c1178s7.f7575a, new H6(c1178s7), intentFilter, null);
                                N2 n15 = c1178s7.f7580f;
                                C1178s3.m(n15);
                                n15.f7002m.a("Registered app receiver");
                                c1178s6.t().l(((Long) C1198v2.f7672F.a(null)).longValue());
                                if (z6.G((String) C1198v2.f7680J.a(null), c1178s6.s().m())) {
                                    c1844r7T = c1178s6.t();
                                    l14 = (Long) C1198v2.f7678I.a(null);
                                    c1178s7 = c1178s7;
                                    jLongValue = l14.longValue();
                                    c1844r7T.h();
                                    c1844r7T.g();
                                    zzkpVarN2 = c1844r7T.n();
                                    z6Var = z6Var4;
                                    c1178s5 = c1844r7T.f7124a;
                                    if (zzkpVarN2 == zzkpVar) {
                                        N2 n16 = c1178s5.f7580f;
                                        C1178s3.m(n16);
                                        n16.f7003n.c(l14, Integer.valueOf(c1844r7T.m() + 2), "[sgtm] Scheduling periodic upload: interval millis, jobId");
                                        PersistableBundle persistableBundle = new PersistableBundle();
                                        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                                        JobInfo jobInfoBuild = new JobInfo.Builder(c1844r7T.m() + 2, new ComponentName(c1178s5.f7575a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setPeriodic(jLongValue).setExtras(persistableBundle).build();
                                        JobScheduler jobScheduler = c1844r7T.f18303c;
                                        C3247p.h(jobScheduler);
                                        iSchedule = jobScheduler.schedule(jobInfoBuild);
                                        N2 n17 = c1178s5.f7580f;
                                        C1178s3.m(n17);
                                        if (iSchedule == 1) {
                                            str7 = "SUCCESS";
                                        } else {
                                            str7 = "FAILURE";
                                        }
                                        n17.f7003n.b(str7, "[sgtm] Periodic upload job scheduled with result");
                                    } else {
                                        N2 n18 = c1178s5.f7580f;
                                        C1178s3.m(n18);
                                        n18.f7003n.b(zzkpVarN2.name(), "[sgtm] Not eligible for Scion upload");
                                    }
                                } else {
                                    c1178s7 = c1178s7;
                                    z6Var = z6Var4;
                                }
                            } else {
                                z6Var = z6Var4;
                            }
                            c1945x6N = c1042a3.n();
                            zzfe zzfeVarV4 = c1133m.v("google_analytics_default_allow_ad_storage", false);
                            zzfeVarV = c1133m.v("google_analytics_default_allow_analytics_storage", false);
                            zzfeVar = zzfe.UNINITIALIZED;
                            if ((zzfeVarV4 != zzfeVar && zzfeVarV == zzfeVar) || !C1945x6.m(-10, c1042a3.l().getInt("consent_source", 100))) {
                                if (!TextUtils.isEmpty(c1178s6.s().n()) && ((i14 = c1945x6N.f18470b) == 0 || i14 == 30 || i14 == 10 || i14 == 40)) {
                                    C1178s3.l(r10);
                                    r10.l(new C1945x6(null, null, -10), false);
                                }
                                c1945x6A = null;
                            }
                            if (c1945x6A != null) {
                                C1178s3.l(r10);
                                r10.l(c1945x6A, true);
                                c1945x6N = c1945x6A;
                            }
                            C1178s3.l(r10);
                            r10.o(c1945x6N);
                            c1042a3.g();
                            int i15 = C1928w6.c(c1042a3.l().getString("dma_consent_settings", null)).f18442a;
                            zzfeVarV2 = c1133m.v("google_analytics_default_allow_ad_personalization_signals", true);
                            l12 = n10.f7003n;
                            if (zzfeVarV2 != zzfeVar) {
                                C1178s3.m(n10);
                                l12.b(zzfeVarV2, "Default ad personalization consent from Manifest");
                            }
                            zzfeVarV3 = c1133m.v("google_analytics_default_allow_ad_user_data", true);
                            if (zzfeVarV3 == zzfeVar && C1945x6.m(-10, i15)) {
                                C1178s3.l(r10);
                                r10.k(C1928w6.a(zzfeVarV3), true);
                            } else if (!TextUtils.isEmpty(c1178s6.s().n()) && (i15 == 0 || i15 == 30)) {
                                C1178s3.l(r10);
                                r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                            boolS = c1133m.s("google_analytics_tcf_data_enabled");
                            if (boolS != null || boolS.booleanValue()) {
                                C1178s3.m(n10);
                                l10.a("TCF client enabled.");
                                C1178s3.l(r10);
                                r10.g();
                                c1178s4 = r10.f7124a;
                                N2 n19 = c1178s4.f7580f;
                                C1178s3.m(n19);
                                n19.f7002m.a("Register tcfPrefChangeListener.");
                                if (r10.f7074p == null) {
                                    r10.f7075q = new C1107i4(r10, c1178s4);
                                    r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                                            R4 r11 = r10;
                                            r11.getClass();
                                            if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                                                N2 n20 = r11.f7124a.f7580f;
                                                C1178s3.m(n20);
                                                n20.f7003n.a("IABTCF_TCString change picked up in listener.");
                                                C1107i4 c1107i4 = r11.f7075q;
                                                C3247p.h(c1107i4);
                                                c1107i4.b(500L);
                                            }
                                        }
                                    };
                                }
                                C1042a3 c1042a4 = c1178s4.f7579e;
                                C1178s3.k(c1042a4);
                                c1042a4.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
                                C1178s3.l(r10);
                                r10.q();
                            }
                            x10 = c1042a3.f7191f;
                            jA = x10.a();
                            j10 = c1178s6.f7573E;
                            if (jA == 0) {
                                C1178s3.m(n10);
                                l12.b(Long.valueOf(j10), "Persisting first open");
                                x10.b(j10);
                            }
                            C1178s3.l(r10);
                            i13 = r10.f7071m;
                            if (i13.c() && i13.b()) {
                                C1042a3 c1042a5 = i13.f6918a.f7579e;
                                C1178s3.k(c1042a5);
                                c1042a5.f7206u.b(null);
                            }
                            if (!c1178s6.i()) {
                                zIsEmpty = TextUtils.isEmpty(c1178s6.s().n());
                                z10 = c1042a3.f7192g;
                                if (!zIsEmpty) {
                                    strN = c1178s6.s().n();
                                    c1042a3.g();
                                    string2 = c1042a3.l().getString("gmp_app_id", null);
                                    zIsEmpty2 = TextUtils.isEmpty(strN);
                                    boolean zIsEmpty3 = TextUtils.isEmpty(string2);
                                    if (!zIsEmpty2 && !zIsEmpty3) {
                                        C3247p.h(strN);
                                        if (!strN.equals(string2)) {
                                            C1178s3.m(n10);
                                            l9.a("Rechecking which service to use due to a GMP App Id change");
                                            c1042a3.g();
                                            c1042a3.g();
                                            if (c1042a3.l().contains("measurement_enabled")) {
                                                boolValueOf = Boolean.valueOf(c1042a3.l().getBoolean("measurement_enabled", true));
                                            } else {
                                                boolValueOf = null;
                                            }
                                            SharedPreferences.Editor editorEdit2 = c1042a3.l().edit();
                                            editorEdit2.clear();
                                            editorEdit2.apply();
                                            if (boolValueOf != null) {
                                                c1042a3.g();
                                                SharedPreferences.Editor editorEdit3 = c1042a3.l().edit();
                                                editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                editorEdit3.apply();
                                            }
                                            c1178s6.p().k();
                                            c1178s6.f7592r.o();
                                            c1178s6.f7592r.m();
                                            x10.b(j10);
                                            z10.b(null);
                                        }
                                    }
                                    String strN2 = c1178s6.s().n();
                                    c1042a3.g();
                                    SharedPreferences.Editor editorEdit4 = c1042a3.l().edit();
                                    editorEdit4.putString("gmp_app_id", strN2);
                                    editorEdit4.apply();
                                }
                                if (!c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
                                    z10.b(null);
                                }
                                C1178s3.l(r10);
                                r10.f7065g.set(z10.a());
                                try {
                                    c1178s7.f7575a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                } catch (ClassNotFoundException unused4) {
                                    Z2 z12 = c1042a3.f7205t;
                                    if (!TextUtils.isEmpty(z12.a())) {
                                        C1178s3.m(n10);
                                        n10.f6998i.a("Remote config removed with active feature rollouts");
                                        z12.b(null);
                                    }
                                }
                                if (!TextUtils.isEmpty(c1178s6.s().n())) {
                                    zG = c1178s6.g();
                                    sharedPreferences = c1042a3.f7188c;
                                    if (!(sharedPreferences != null ? sharedPreferences.contains("deferred_analytics_collection") : false) && !c1133m.t()) {
                                        c1042a3.o(!zG);
                                    }
                                    if (zG) {
                                        C1178s3.l(r10);
                                        r10.w();
                                    }
                                    C1178s3.l(c1743l7);
                                    c1743l7.f18137e.h();
                                    c1178s6.q().k(new AtomicReference());
                                    c1178s6.q().l(c1042a3.f7208w.a());
                                }
                            } else if (c1178s6.g()) {
                                z6Var2 = z6Var;
                                if (z6Var2.F("android.permission.INTERNET")) {
                                    l13 = l11;
                                } else {
                                    C1178s3.m(n10);
                                    l13 = l11;
                                    l13.a("App is missing INTERNET permission");
                                }
                                if (!z6Var2.F("android.permission.ACCESS_NETWORK_STATE")) {
                                    C1178s3.m(n10);
                                    l13.a("App is missing ACCESS_NETWORK_STATE permission");
                                }
                                context = c1178s6.f7575a;
                                if (!p402z5.d.a(context).c() && !c1133m.i()) {
                                    if (!z6.h0(context)) {
                                        C1178s3.m(n10);
                                        l13.a("AppMeasurementReceiver not registered/enabled");
                                    }
                                    if (!z6.D(context)) {
                                        C1178s3.m(n10);
                                        l13.a("AppMeasurementService not registered/enabled");
                                    }
                                }
                                C1178s3.m(n10);
                                l13.a("Uploading is not possible. App measurement disabled");
                            }
                            c1042a3.f7199n.a(true);
                        }
                        N2 n20 = c1178s3.f7580f;
                        C1178s3.m(n20);
                        n20.f6995f.a("Failed to load metadata: Metadata bundle is null");
                        numValueOf = null;
                        if (numValueOf != null) {
                            stringArray = c1178s3.f7575a.getResources().getStringArray(numValueOf.intValue());
                            if (stringArray == null) {
                                listAsList = Arrays.asList(stringArray);
                            }
                        }
                        if (listAsList != null) {
                            d11.f6797k = listAsList;
                            break;
                        }
                        if (listAsList.isEmpty()) {
                            it = listAsList.iterator();
                            do {
                                if (it.hasNext()) {
                                    d11.f6797k = listAsList;
                                    break;
                                } else {
                                    str8 = (String) it.next();
                                    z6Var3 = c1178s8.f7583i;
                                    C1178s3.k(z6Var3);
                                }
                            } while (z6Var3.q0("safelisted event", str8));
                        } else {
                            C1178s3.m(n13);
                            n13.f7000k.a("Safelisted event list is empty. Ignoring");
                        }
                        if (packageManager != null) {
                            d11.f6800n = p402z5.b.a(context2) ? 1 : 0;
                        } else {
                            d11.f6800n = 0;
                        }
                        d11.f7124a.f7572D.incrementAndGet();
                        d11.f6880b = true;
                        c1844r7 = new C1844r7(c1178s6);
                        c1844r7.i();
                        c1178s6.f7595u = c1844r7;
                        if (!c1844r7.f6880b) {
                            throw new IllegalStateException(str2);
                        }
                        c1844r7.f18303c = (JobScheduler) c1844r7.f7124a.f7575a.getSystemService("jobscheduler");
                        c1844r7.f7124a.f7572D.incrementAndGet();
                        c1844r7.f6880b = true;
                        if (c1133m.q(null, C1198v2.m1)) {
                            c1178s6.f7596v = new C1161q(c1178s6);
                        } else {
                            c1178s6.f7596v = null;
                        }
                        n10 = c1178s6.f7580f;
                        C1178s3.m(n10);
                        c1133m.m();
                        l9 = n10.f7001l;
                        l9.b(192000L, "App measurement initialized, version");
                        C1178s3.m(n10);
                        l9.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                        strM = d10.m();
                        if (z6Var4.O(strM, c1133m.f7438c)) {
                            C1178s3.m(n10);
                            l9.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                        } else {
                            C1178s3.m(n10);
                            l9.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM)));
                        }
                        C1178s3.m(n10);
                        l10 = n10.f7002m;
                        l10.a("Debug-level message logging enabled");
                        i11 = c1178s6.f7570B;
                        atomicInteger = c1178s6.f7572D;
                        i12 = atomicInteger.get();
                        l11 = n10.f6995f;
                        if (i11 != i12) {
                            C1178s3.m(n10);
                            l11.c(Integer.valueOf(c1178s6.f7570B), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                        }
                        c1178s6.f7597w = true;
                        V6 v12 = c1178s6.f7581g;
                        C1178s3.m(v12);
                        v12.g();
                        zBooleanValue = ((Boolean) C1198v2.f7728e1.a(null)).booleanValue();
                        c1743l7 = c1178s6.f7582h;
                        r10 = c1178s6.f7587m;
                        if (zBooleanValue) {
                            c1178s6.f7585k.getClass();
                            if (c1042a3.p(System.currentTimeMillis())) {
                                C1178s3.l(c1743l7);
                                c1743l7.g();
                                if (c1743l7.f18136d) {
                                    C1178s3.l(r10);
                                    r10.v("auto", System.currentTimeMillis(), null, "_sid");
                                    C1178s3.l(r10);
                                    r10.v("auto", System.currentTimeMillis(), null, "_sno");
                                    C1178s3.l(r10);
                                    r10.v("auto", System.currentTimeMillis(), null, "_se");
                                    c1042a3.f7201p.b(0L);
                                }
                            }
                        }
                        zzkpVarN = c1178s6.t().n();
                        zzkpVar = zzkp.CLIENT_UPLOAD_ELIGIBLE;
                        if (zzkpVarN == zzkpVar) {
                            z6Var4.g();
                            IntentFilter intentFilter2 = new IntentFilter();
                            intentFilter2.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            p270r0.a.d(c1178s7.f7575a, new H6(c1178s7), intentFilter2, null);
                            N2 n110 = c1178s7.f7580f;
                            C1178s3.m(n110);
                            n110.f7002m.a("Registered app receiver");
                            c1178s6.t().l(((Long) C1198v2.f7672F.a(null)).longValue());
                            if (z6.G((String) C1198v2.f7680J.a(null), c1178s6.s().m())) {
                                c1844r7T = c1178s6.t();
                                l14 = (Long) C1198v2.f7678I.a(null);
                                c1178s7 = c1178s7;
                                jLongValue = l14.longValue();
                                c1844r7T.h();
                                c1844r7T.g();
                                zzkpVarN2 = c1844r7T.n();
                                z6Var = z6Var4;
                                c1178s5 = c1844r7T.f7124a;
                                if (zzkpVarN2 == zzkpVar) {
                                    N2 n111 = c1178s5.f7580f;
                                    C1178s3.m(n111);
                                    n111.f7003n.c(l14, Integer.valueOf(c1844r7T.m() + 2), "[sgtm] Scheduling periodic upload: interval millis, jobId");
                                    PersistableBundle persistableBundle2 = new PersistableBundle();
                                    persistableBundle2.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                                    JobInfo jobInfoBuild2 = new JobInfo.Builder(c1844r7T.m() + 2, new ComponentName(c1178s5.f7575a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setPeriodic(jLongValue).setExtras(persistableBundle2).build();
                                    JobScheduler jobScheduler2 = c1844r7T.f18303c;
                                    C3247p.h(jobScheduler2);
                                    iSchedule = jobScheduler2.schedule(jobInfoBuild2);
                                    N2 n112 = c1178s5.f7580f;
                                    C1178s3.m(n112);
                                    if (iSchedule == 1) {
                                        str7 = "SUCCESS";
                                    } else {
                                        str7 = "FAILURE";
                                    }
                                    n112.f7003n.b(str7, "[sgtm] Periodic upload job scheduled with result");
                                } else {
                                    N2 n113 = c1178s5.f7580f;
                                    C1178s3.m(n113);
                                    n113.f7003n.b(zzkpVarN2.name(), "[sgtm] Not eligible for Scion upload");
                                }
                            } else {
                                c1178s7 = c1178s7;
                                z6Var = z6Var4;
                            }
                        } else {
                            z6Var = z6Var4;
                        }
                        c1945x6N = c1042a3.n();
                        zzfe zzfeVarV5 = c1133m.v("google_analytics_default_allow_ad_storage", false);
                        zzfeVarV = c1133m.v("google_analytics_default_allow_analytics_storage", false);
                        zzfeVar = zzfe.UNINITIALIZED;
                        c1945x6A = zzfeVarV5 != zzfeVar ? C1945x6.a(zzfeVarV5, zzfeVarV) : C1945x6.a(zzfeVarV5, zzfeVarV);
                        if (c1945x6A != null) {
                            C1178s3.l(r10);
                            r10.l(c1945x6A, true);
                            c1945x6N = c1945x6A;
                        }
                        C1178s3.l(r10);
                        r10.o(c1945x6N);
                        c1042a3.g();
                        int i16 = C1928w6.c(c1042a3.l().getString("dma_consent_settings", null)).f18442a;
                        zzfeVarV2 = c1133m.v("google_analytics_default_allow_ad_personalization_signals", true);
                        l12 = n10.f7003n;
                        if (zzfeVarV2 != zzfeVar) {
                            C1178s3.m(n10);
                            l12.b(zzfeVarV2, "Default ad personalization consent from Manifest");
                        }
                        zzfeVarV3 = c1133m.v("google_analytics_default_allow_ad_user_data", true);
                        if (zzfeVarV3 == zzfeVar) {
                            if (!TextUtils.isEmpty(c1178s6.s().n())) {
                                C1178s3.l(r10);
                                r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                        } else if (!TextUtils.isEmpty(c1178s6.s().n())) {
                            C1178s3.l(r10);
                            r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
                        }
                        boolS = c1133m.s("google_analytics_tcf_data_enabled");
                        if (boolS != null) {
                            C1178s3.m(n10);
                            l10.a("TCF client enabled.");
                            C1178s3.l(r10);
                            r10.g();
                            c1178s4 = r10.f7124a;
                            N2 n114 = c1178s4.f7580f;
                            C1178s3.m(n114);
                            n114.f7002m.a("Register tcfPrefChangeListener.");
                            if (r10.f7074p == null) {
                                r10.f7075q = new C1107i4(r10, c1178s4);
                                r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                                        R4 r11 = r10;
                                        r11.getClass();
                                        if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                                            N2 n21 = r11.f7124a.f7580f;
                                            C1178s3.m(n21);
                                            n21.f7003n.a("IABTCF_TCString change picked up in listener.");
                                            C1107i4 c1107i4 = r11.f7075q;
                                            C3247p.h(c1107i4);
                                            c1107i4.b(500L);
                                        }
                                    }
                                };
                            }
                            C1042a3 c1042a6 = c1178s4.f7579e;
                            C1178s3.k(c1042a6);
                            c1042a6.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
                            C1178s3.l(r10);
                            r10.q();
                        } else {
                            C1178s3.m(n10);
                            l10.a("TCF client enabled.");
                            C1178s3.l(r10);
                            r10.g();
                            c1178s4 = r10.f7124a;
                            N2 n115 = c1178s4.f7580f;
                            C1178s3.m(n115);
                            n115.f7002m.a("Register tcfPrefChangeListener.");
                            if (r10.f7074p == null) {
                                r10.f7075q = new C1107i4(r10, c1178s4);
                                r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                                        R4 r11 = r10;
                                        r11.getClass();
                                        if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                                            N2 n21 = r11.f7124a.f7580f;
                                            C1178s3.m(n21);
                                            n21.f7003n.a("IABTCF_TCString change picked up in listener.");
                                            C1107i4 c1107i4 = r11.f7075q;
                                            C3247p.h(c1107i4);
                                            c1107i4.b(500L);
                                        }
                                    }
                                };
                            }
                            C1042a3 c1042a7 = c1178s4.f7579e;
                            C1178s3.k(c1042a7);
                            c1042a7.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
                            C1178s3.l(r10);
                            r10.q();
                        }
                        x10 = c1042a3.f7191f;
                        jA = x10.a();
                        j10 = c1178s6.f7573E;
                        if (jA == 0) {
                            C1178s3.m(n10);
                            l12.b(Long.valueOf(j10), "Persisting first open");
                            x10.b(j10);
                        }
                        C1178s3.l(r10);
                        i13 = r10.f7071m;
                        if (i13.c()) {
                            C1042a3 c1042a8 = i13.f6918a.f7579e;
                            C1178s3.k(c1042a8);
                            c1042a8.f7206u.b(null);
                        }
                        if (!c1178s6.i()) {
                            zIsEmpty = TextUtils.isEmpty(c1178s6.s().n());
                            z10 = c1042a3.f7192g;
                            if (!zIsEmpty) {
                                strN = c1178s6.s().n();
                                c1042a3.g();
                                string2 = c1042a3.l().getString("gmp_app_id", null);
                                zIsEmpty2 = TextUtils.isEmpty(strN);
                                boolean zIsEmpty4 = TextUtils.isEmpty(string2);
                                if (!zIsEmpty2) {
                                    C3247p.h(strN);
                                    if (!strN.equals(string2)) {
                                        C1178s3.m(n10);
                                        l9.a("Rechecking which service to use due to a GMP App Id change");
                                        c1042a3.g();
                                        c1042a3.g();
                                        if (c1042a3.l().contains("measurement_enabled")) {
                                            boolValueOf = Boolean.valueOf(c1042a3.l().getBoolean("measurement_enabled", true));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        SharedPreferences.Editor editorEdit5 = c1042a3.l().edit();
                                        editorEdit5.clear();
                                        editorEdit5.apply();
                                        if (boolValueOf != null) {
                                            c1042a3.g();
                                            SharedPreferences.Editor editorEdit6 = c1042a3.l().edit();
                                            editorEdit6.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                            editorEdit6.apply();
                                        }
                                        c1178s6.p().k();
                                        c1178s6.f7592r.o();
                                        c1178s6.f7592r.m();
                                        x10.b(j10);
                                        z10.b(null);
                                    }
                                }
                                String strN3 = c1178s6.s().n();
                                c1042a3.g();
                                SharedPreferences.Editor editorEdit7 = c1042a3.l().edit();
                                editorEdit7.putString("gmp_app_id", strN3);
                                editorEdit7.apply();
                            }
                            if (!c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
                                z10.b(null);
                            }
                            C1178s3.l(r10);
                            r10.f7065g.set(z10.a());
                            c1178s7.f7575a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                            if (!TextUtils.isEmpty(c1178s6.s().n())) {
                                zG = c1178s6.g();
                                sharedPreferences = c1042a3.f7188c;
                                if (!(sharedPreferences != null ? sharedPreferences.contains("deferred_analytics_collection") : false)) {
                                    c1042a3.o(!zG);
                                }
                                if (zG) {
                                    C1178s3.l(r10);
                                    r10.w();
                                }
                                C1178s3.l(c1743l7);
                                c1743l7.f18137e.h();
                                c1178s6.q().k(new AtomicReference());
                                c1178s6.q().l(c1042a3.f7208w.a());
                            }
                        } else if (c1178s6.g()) {
                            z6Var2 = z6Var;
                            if (z6Var2.F("android.permission.INTERNET")) {
                                C1178s3.m(n10);
                                l13 = l11;
                                l13.a("App is missing INTERNET permission");
                            } else {
                                l13 = l11;
                            }
                            if (!z6Var2.F("android.permission.ACCESS_NETWORK_STATE")) {
                                C1178s3.m(n10);
                                l13.a("App is missing ACCESS_NETWORK_STATE permission");
                            }
                            context = c1178s6.f7575a;
                            if (!p402z5.d.a(context).c()) {
                                if (!z6.h0(context)) {
                                    C1178s3.m(n10);
                                    l13.a("AppMeasurementReceiver not registered/enabled");
                                }
                                if (!z6.D(context)) {
                                    C1178s3.m(n10);
                                    l13.a("AppMeasurementService not registered/enabled");
                                }
                            }
                            C1178s3.m(n10);
                            l13.a("Uploading is not possible. App measurement disabled");
                        }
                        c1042a3.f7199n.a(true);
                    }
                    str10 = "manual_install";
                    packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                    if (packageInfo != null) {
                        applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        if (TextUtils.isEmpty(applicationLabel)) {
                            string = applicationLabel.toString();
                        } else {
                            string = str;
                        }
                        str6 = packageInfo.versionName;
                        str4 = installerPackageName;
                        i10 = packageInfo.versionCode;
                        str5 = str6;
                    }
                } catch (PackageManager.NameNotFoundException unused5) {
                    str3 = str;
                }
                installerPackageName = str10;
                d11.f6789c = packageName;
                d11.f6792f = str4;
                d11.f6790d = str5;
                d11.f6791e = i10;
                d11.f6793g = string;
                d11.f6794h = 0L;
                iH = c1178s8.h();
                if (iH == 0) {
                    C1178s3.m(n13);
                    n13.f7003n.a("App measurement collection enabled");
                } else if (iH == 1) {
                    C1178s3.m(n13);
                    n13.f7001l.a("App measurement deactivated via the manifest");
                } else if (iH == 3) {
                    C1178s3.m(n13);
                    n13.f7001l.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                } else if (iH == 4) {
                    C1178s3.m(n13);
                    n13.f7001l.a("App measurement disabled via the manifest");
                } else if (iH == 6) {
                    C1178s3.m(n13);
                    n13.f7000k.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                } else if (iH == 7) {
                    C1178s3.m(n13);
                    n13.f7001l.a("App measurement disabled via the global data collection setting");
                } else if (iH != 8) {
                    C1178s3.m(n13);
                    n13.f7001l.a("App measurement disabled");
                    C1178s3.m(n13);
                    n13.f6996g.a("Invalid scion state in identity");
                } else {
                    C1178s3.m(n13);
                    n13.f7001l.a("App measurement disabled due to denied storage consent");
                }
                d11.f6801o = "";
                strA = d11.f6799m;
                if (TextUtils.isEmpty(strA)) {
                    strA = Z3.a(context2, c1178s8.f7590p);
                }
                if (!TextUtils.isEmpty(strA)) {
                    str9 = strA;
                }
                d11.f6801o = str9;
                if (iH == 0) {
                    C1178s3.m(n13);
                    n13.f7003n.c(d11.f6789c, d11.f6801o, "App measurement enabled for app package, google app id");
                }
                listAsList = null;
                d11.f6797k = null;
                C1133m c1133m3 = c1178s8.f7578d;
                c1133m3.getClass();
                C3247p.e("analytics.safelisted_events");
                bundleR = c1133m3.r();
                c1178s3 = c1133m3.f7124a;
                if (bundleR != null) {
                    if (bundleR.containsKey("analytics.safelisted_events")) {
                        numValueOf = Integer.valueOf(bundleR.getInt("analytics.safelisted_events"));
                    }
                    if (numValueOf != null) {
                        stringArray = c1178s3.f7575a.getResources().getStringArray(numValueOf.intValue());
                        if (stringArray == null) {
                            listAsList = Arrays.asList(stringArray);
                        }
                    }
                    if (listAsList != null) {
                        d11.f6797k = listAsList;
                        break;
                    }
                    if (listAsList.isEmpty()) {
                        it = listAsList.iterator();
                        do {
                            if (it.hasNext()) {
                                d11.f6797k = listAsList;
                                break;
                            } else {
                                str8 = (String) it.next();
                                z6Var3 = c1178s8.f7583i;
                                C1178s3.k(z6Var3);
                            }
                        } while (z6Var3.q0("safelisted event", str8));
                    } else {
                        C1178s3.m(n13);
                        n13.f7000k.a("Safelisted event list is empty. Ignoring");
                    }
                    if (packageManager != null) {
                        d11.f6800n = p402z5.b.a(context2) ? 1 : 0;
                    } else {
                        d11.f6800n = 0;
                    }
                    d11.f7124a.f7572D.incrementAndGet();
                    d11.f6880b = true;
                    c1844r7 = new C1844r7(c1178s6);
                    c1844r7.i();
                    c1178s6.f7595u = c1844r7;
                    if (!c1844r7.f6880b) {
                        throw new IllegalStateException(str2);
                    }
                    c1844r7.f18303c = (JobScheduler) c1844r7.f7124a.f7575a.getSystemService("jobscheduler");
                    c1844r7.f7124a.f7572D.incrementAndGet();
                    c1844r7.f6880b = true;
                    if (c1133m.q(null, C1198v2.m1)) {
                        c1178s6.f7596v = new C1161q(c1178s6);
                    } else {
                        c1178s6.f7596v = null;
                    }
                    n10 = c1178s6.f7580f;
                    C1178s3.m(n10);
                    c1133m.m();
                    l9 = n10.f7001l;
                    l9.b(192000L, "App measurement initialized, version");
                    C1178s3.m(n10);
                    l9.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                    strM = d10.m();
                    if (z6Var4.O(strM, c1133m.f7438c)) {
                        C1178s3.m(n10);
                        l9.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                    } else {
                        C1178s3.m(n10);
                        l9.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM)));
                    }
                    C1178s3.m(n10);
                    l10 = n10.f7002m;
                    l10.a("Debug-level message logging enabled");
                    i11 = c1178s6.f7570B;
                    atomicInteger = c1178s6.f7572D;
                    i12 = atomicInteger.get();
                    l11 = n10.f6995f;
                    if (i11 != i12) {
                        C1178s3.m(n10);
                        l11.c(Integer.valueOf(c1178s6.f7570B), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                    }
                    c1178s6.f7597w = true;
                    V6 v13 = c1178s6.f7581g;
                    C1178s3.m(v13);
                    v13.g();
                    zBooleanValue = ((Boolean) C1198v2.f7728e1.a(null)).booleanValue();
                    c1743l7 = c1178s6.f7582h;
                    r10 = c1178s6.f7587m;
                    if (zBooleanValue) {
                        c1178s6.f7585k.getClass();
                        if (c1042a3.p(System.currentTimeMillis())) {
                            C1178s3.l(c1743l7);
                            c1743l7.g();
                            if (c1743l7.f18136d) {
                                C1178s3.l(r10);
                                r10.v("auto", System.currentTimeMillis(), null, "_sid");
                                C1178s3.l(r10);
                                r10.v("auto", System.currentTimeMillis(), null, "_sno");
                                C1178s3.l(r10);
                                r10.v("auto", System.currentTimeMillis(), null, "_se");
                                c1042a3.f7201p.b(0L);
                            }
                        }
                    }
                    zzkpVarN = c1178s6.t().n();
                    zzkpVar = zzkp.CLIENT_UPLOAD_ELIGIBLE;
                    if (zzkpVarN == zzkpVar) {
                        z6Var4.g();
                        IntentFilter intentFilter3 = new IntentFilter();
                        intentFilter3.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        p270r0.a.d(c1178s7.f7575a, new H6(c1178s7), intentFilter3, null);
                        N2 n116 = c1178s7.f7580f;
                        C1178s3.m(n116);
                        n116.f7002m.a("Registered app receiver");
                        c1178s6.t().l(((Long) C1198v2.f7672F.a(null)).longValue());
                        if (z6.G((String) C1198v2.f7680J.a(null), c1178s6.s().m())) {
                            c1844r7T = c1178s6.t();
                            l14 = (Long) C1198v2.f7678I.a(null);
                            c1178s7 = c1178s7;
                            jLongValue = l14.longValue();
                            c1844r7T.h();
                            c1844r7T.g();
                            zzkpVarN2 = c1844r7T.n();
                            z6Var = z6Var4;
                            c1178s5 = c1844r7T.f7124a;
                            if (zzkpVarN2 == zzkpVar) {
                                N2 n117 = c1178s5.f7580f;
                                C1178s3.m(n117);
                                n117.f7003n.c(l14, Integer.valueOf(c1844r7T.m() + 2), "[sgtm] Scheduling periodic upload: interval millis, jobId");
                                PersistableBundle persistableBundle3 = new PersistableBundle();
                                persistableBundle3.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                                JobInfo jobInfoBuild3 = new JobInfo.Builder(c1844r7T.m() + 2, new ComponentName(c1178s5.f7575a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setPeriodic(jLongValue).setExtras(persistableBundle3).build();
                                JobScheduler jobScheduler3 = c1844r7T.f18303c;
                                C3247p.h(jobScheduler3);
                                iSchedule = jobScheduler3.schedule(jobInfoBuild3);
                                N2 n118 = c1178s5.f7580f;
                                C1178s3.m(n118);
                                if (iSchedule == 1) {
                                    str7 = "SUCCESS";
                                } else {
                                    str7 = "FAILURE";
                                }
                                n118.f7003n.b(str7, "[sgtm] Periodic upload job scheduled with result");
                            } else {
                                N2 n119 = c1178s5.f7580f;
                                C1178s3.m(n119);
                                n119.f7003n.b(zzkpVarN2.name(), "[sgtm] Not eligible for Scion upload");
                            }
                        } else {
                            c1178s7 = c1178s7;
                            z6Var = z6Var4;
                        }
                    } else {
                        z6Var = z6Var4;
                    }
                    c1945x6N = c1042a3.n();
                    zzfe zzfeVarV6 = c1133m.v("google_analytics_default_allow_ad_storage", false);
                    zzfeVarV = c1133m.v("google_analytics_default_allow_analytics_storage", false);
                    zzfeVar = zzfe.UNINITIALIZED;
                    if (zzfeVarV6 != zzfeVar) {
                    }
                    if (c1945x6A != null) {
                        C1178s3.l(r10);
                        r10.l(c1945x6A, true);
                        c1945x6N = c1945x6A;
                    }
                    C1178s3.l(r10);
                    r10.o(c1945x6N);
                    c1042a3.g();
                    int i17 = C1928w6.c(c1042a3.l().getString("dma_consent_settings", null)).f18442a;
                    zzfeVarV2 = c1133m.v("google_analytics_default_allow_ad_personalization_signals", true);
                    l12 = n10.f7003n;
                    if (zzfeVarV2 != zzfeVar) {
                        C1178s3.m(n10);
                        l12.b(zzfeVarV2, "Default ad personalization consent from Manifest");
                    }
                    zzfeVarV3 = c1133m.v("google_analytics_default_allow_ad_user_data", true);
                    if (zzfeVarV3 == zzfeVar) {
                        if (!TextUtils.isEmpty(c1178s6.s().n())) {
                            C1178s3.l(r10);
                            r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
                        }
                    } else if (!TextUtils.isEmpty(c1178s6.s().n())) {
                        C1178s3.l(r10);
                        r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
                    }
                    boolS = c1133m.s("google_analytics_tcf_data_enabled");
                    if (boolS != null) {
                        C1178s3.m(n10);
                        l10.a("TCF client enabled.");
                        C1178s3.l(r10);
                        r10.g();
                        c1178s4 = r10.f7124a;
                        N2 n1110 = c1178s4.f7580f;
                        C1178s3.m(n1110);
                        n1110.f7002m.a("Register tcfPrefChangeListener.");
                        if (r10.f7074p == null) {
                            r10.f7075q = new C1107i4(r10, c1178s4);
                            r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                                    R4 r11 = r10;
                                    r11.getClass();
                                    if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                                        N2 n21 = r11.f7124a.f7580f;
                                        C1178s3.m(n21);
                                        n21.f7003n.a("IABTCF_TCString change picked up in listener.");
                                        C1107i4 c1107i4 = r11.f7075q;
                                        C3247p.h(c1107i4);
                                        c1107i4.b(500L);
                                    }
                                }
                            };
                        }
                        C1042a3 c1042a9 = c1178s4.f7579e;
                        C1178s3.k(c1042a9);
                        c1042a9.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
                        C1178s3.l(r10);
                        r10.q();
                    } else {
                        C1178s3.m(n10);
                        l10.a("TCF client enabled.");
                        C1178s3.l(r10);
                        r10.g();
                        c1178s4 = r10.f7124a;
                        N2 n1111 = c1178s4.f7580f;
                        C1178s3.m(n1111);
                        n1111.f7002m.a("Register tcfPrefChangeListener.");
                        if (r10.f7074p == null) {
                            r10.f7075q = new C1107i4(r10, c1178s4);
                            r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                                    R4 r11 = r10;
                                    r11.getClass();
                                    if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                                        N2 n21 = r11.f7124a.f7580f;
                                        C1178s3.m(n21);
                                        n21.f7003n.a("IABTCF_TCString change picked up in listener.");
                                        C1107i4 c1107i4 = r11.f7075q;
                                        C3247p.h(c1107i4);
                                        c1107i4.b(500L);
                                    }
                                }
                            };
                        }
                        C1042a3 c1042a10 = c1178s4.f7579e;
                        C1178s3.k(c1042a10);
                        c1042a10.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
                        C1178s3.l(r10);
                        r10.q();
                    }
                    x10 = c1042a3.f7191f;
                    jA = x10.a();
                    j10 = c1178s6.f7573E;
                    if (jA == 0) {
                        C1178s3.m(n10);
                        l12.b(Long.valueOf(j10), "Persisting first open");
                        x10.b(j10);
                    }
                    C1178s3.l(r10);
                    i13 = r10.f7071m;
                    if (i13.c()) {
                        C1042a3 c1042a11 = i13.f6918a.f7579e;
                        C1178s3.k(c1042a11);
                        c1042a11.f7206u.b(null);
                    }
                    if (!c1178s6.i()) {
                        zIsEmpty = TextUtils.isEmpty(c1178s6.s().n());
                        z10 = c1042a3.f7192g;
                        if (!zIsEmpty) {
                            strN = c1178s6.s().n();
                            c1042a3.g();
                            string2 = c1042a3.l().getString("gmp_app_id", null);
                            zIsEmpty2 = TextUtils.isEmpty(strN);
                            boolean zIsEmpty5 = TextUtils.isEmpty(string2);
                            if (!zIsEmpty2) {
                                C3247p.h(strN);
                                if (!strN.equals(string2)) {
                                    C1178s3.m(n10);
                                    l9.a("Rechecking which service to use due to a GMP App Id change");
                                    c1042a3.g();
                                    c1042a3.g();
                                    if (c1042a3.l().contains("measurement_enabled")) {
                                        boolValueOf = Boolean.valueOf(c1042a3.l().getBoolean("measurement_enabled", true));
                                    } else {
                                        boolValueOf = null;
                                    }
                                    SharedPreferences.Editor editorEdit8 = c1042a3.l().edit();
                                    editorEdit8.clear();
                                    editorEdit8.apply();
                                    if (boolValueOf != null) {
                                        c1042a3.g();
                                        SharedPreferences.Editor editorEdit9 = c1042a3.l().edit();
                                        editorEdit9.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                        editorEdit9.apply();
                                    }
                                    c1178s6.p().k();
                                    c1178s6.f7592r.o();
                                    c1178s6.f7592r.m();
                                    x10.b(j10);
                                    z10.b(null);
                                }
                            }
                            String strN4 = c1178s6.s().n();
                            c1042a3.g();
                            SharedPreferences.Editor editorEdit10 = c1042a3.l().edit();
                            editorEdit10.putString("gmp_app_id", strN4);
                            editorEdit10.apply();
                        }
                        if (!c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
                            z10.b(null);
                        }
                        C1178s3.l(r10);
                        r10.f7065g.set(z10.a());
                        c1178s7.f7575a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                        if (!TextUtils.isEmpty(c1178s6.s().n())) {
                            zG = c1178s6.g();
                            sharedPreferences = c1042a3.f7188c;
                            if (!(sharedPreferences != null ? sharedPreferences.contains("deferred_analytics_collection") : false)) {
                                c1042a3.o(!zG);
                            }
                            if (zG) {
                                C1178s3.l(r10);
                                r10.w();
                            }
                            C1178s3.l(c1743l7);
                            c1743l7.f18137e.h();
                            c1178s6.q().k(new AtomicReference());
                            c1178s6.q().l(c1042a3.f7208w.a());
                        }
                    } else if (c1178s6.g()) {
                        z6Var2 = z6Var;
                        if (z6Var2.F("android.permission.INTERNET")) {
                            C1178s3.m(n10);
                            l13 = l11;
                            l13.a("App is missing INTERNET permission");
                        } else {
                            l13 = l11;
                        }
                        if (!z6Var2.F("android.permission.ACCESS_NETWORK_STATE")) {
                            C1178s3.m(n10);
                            l13.a("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        context = c1178s6.f7575a;
                        if (!p402z5.d.a(context).c()) {
                            if (!z6.h0(context)) {
                                C1178s3.m(n10);
                                l13.a("AppMeasurementReceiver not registered/enabled");
                            }
                            if (!z6.D(context)) {
                                C1178s3.m(n10);
                                l13.a("AppMeasurementService not registered/enabled");
                            }
                        }
                        C1178s3.m(n10);
                        l13.a("Uploading is not possible. App measurement disabled");
                    }
                    c1042a3.f7199n.a(true);
                }
                N2 n21 = c1178s3.f7580f;
                C1178s3.m(n21);
                n21.f6995f.a("Failed to load metadata: Metadata bundle is null");
                numValueOf = null;
                if (numValueOf != null) {
                    stringArray = c1178s3.f7575a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = Arrays.asList(stringArray);
                    }
                }
                if (listAsList != null) {
                    d11.f6797k = listAsList;
                    break;
                }
                if (listAsList.isEmpty()) {
                    it = listAsList.iterator();
                    do {
                        if (it.hasNext()) {
                            d11.f6797k = listAsList;
                            break;
                        } else {
                            str8 = (String) it.next();
                            z6Var3 = c1178s8.f7583i;
                            C1178s3.k(z6Var3);
                        }
                    } while (z6Var3.q0("safelisted event", str8));
                } else {
                    C1178s3.m(n13);
                    n13.f7000k.a("Safelisted event list is empty. Ignoring");
                }
                if (packageManager != null) {
                    d11.f6800n = p402z5.b.a(context2) ? 1 : 0;
                } else {
                    d11.f6800n = 0;
                }
                d11.f7124a.f7572D.incrementAndGet();
                d11.f6880b = true;
                c1844r7 = new C1844r7(c1178s6);
                c1844r7.i();
                c1178s6.f7595u = c1844r7;
                if (!c1844r7.f6880b) {
                    throw new IllegalStateException(str2);
                }
                c1844r7.f18303c = (JobScheduler) c1844r7.f7124a.f7575a.getSystemService("jobscheduler");
                c1844r7.f7124a.f7572D.incrementAndGet();
                c1844r7.f6880b = true;
                if (c1133m.q(null, C1198v2.m1)) {
                    c1178s6.f7596v = new C1161q(c1178s6);
                } else {
                    c1178s6.f7596v = null;
                }
                n10 = c1178s6.f7580f;
                C1178s3.m(n10);
                c1133m.m();
                l9 = n10.f7001l;
                l9.b(192000L, "App measurement initialized, version");
                C1178s3.m(n10);
                l9.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                strM = d10.m();
                if (z6Var4.O(strM, c1133m.f7438c)) {
                    C1178s3.m(n10);
                    l9.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                } else {
                    C1178s3.m(n10);
                    l9.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM)));
                }
                C1178s3.m(n10);
                l10 = n10.f7002m;
                l10.a("Debug-level message logging enabled");
                i11 = c1178s6.f7570B;
                atomicInteger = c1178s6.f7572D;
                i12 = atomicInteger.get();
                l11 = n10.f6995f;
                if (i11 != i12) {
                    C1178s3.m(n10);
                    l11.c(Integer.valueOf(c1178s6.f7570B), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                }
                c1178s6.f7597w = true;
                V6 v14 = c1178s6.f7581g;
                C1178s3.m(v14);
                v14.g();
                zBooleanValue = ((Boolean) C1198v2.f7728e1.a(null)).booleanValue();
                c1743l7 = c1178s6.f7582h;
                r10 = c1178s6.f7587m;
                if (zBooleanValue) {
                    c1178s6.f7585k.getClass();
                    if (c1042a3.p(System.currentTimeMillis())) {
                        C1178s3.l(c1743l7);
                        c1743l7.g();
                        if (c1743l7.f18136d) {
                            C1178s3.l(r10);
                            r10.v("auto", System.currentTimeMillis(), null, "_sid");
                            C1178s3.l(r10);
                            r10.v("auto", System.currentTimeMillis(), null, "_sno");
                            C1178s3.l(r10);
                            r10.v("auto", System.currentTimeMillis(), null, "_se");
                            c1042a3.f7201p.b(0L);
                        }
                    }
                }
                zzkpVarN = c1178s6.t().n();
                zzkpVar = zzkp.CLIENT_UPLOAD_ELIGIBLE;
                if (zzkpVarN == zzkpVar) {
                    z6Var4.g();
                    IntentFilter intentFilter4 = new IntentFilter();
                    intentFilter4.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    p270r0.a.d(c1178s7.f7575a, new H6(c1178s7), intentFilter4, null);
                    N2 n1112 = c1178s7.f7580f;
                    C1178s3.m(n1112);
                    n1112.f7002m.a("Registered app receiver");
                    c1178s6.t().l(((Long) C1198v2.f7672F.a(null)).longValue());
                    if (z6.G((String) C1198v2.f7680J.a(null), c1178s6.s().m())) {
                        c1844r7T = c1178s6.t();
                        l14 = (Long) C1198v2.f7678I.a(null);
                        c1178s7 = c1178s7;
                        jLongValue = l14.longValue();
                        c1844r7T.h();
                        c1844r7T.g();
                        zzkpVarN2 = c1844r7T.n();
                        z6Var = z6Var4;
                        c1178s5 = c1844r7T.f7124a;
                        if (zzkpVarN2 == zzkpVar) {
                            N2 n1113 = c1178s5.f7580f;
                            C1178s3.m(n1113);
                            n1113.f7003n.c(l14, Integer.valueOf(c1844r7T.m() + 2), "[sgtm] Scheduling periodic upload: interval millis, jobId");
                            PersistableBundle persistableBundle4 = new PersistableBundle();
                            persistableBundle4.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                            JobInfo jobInfoBuild4 = new JobInfo.Builder(c1844r7T.m() + 2, new ComponentName(c1178s5.f7575a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setPeriodic(jLongValue).setExtras(persistableBundle4).build();
                            JobScheduler jobScheduler4 = c1844r7T.f18303c;
                            C3247p.h(jobScheduler4);
                            iSchedule = jobScheduler4.schedule(jobInfoBuild4);
                            N2 n1114 = c1178s5.f7580f;
                            C1178s3.m(n1114);
                            if (iSchedule == 1) {
                                str7 = "SUCCESS";
                            } else {
                                str7 = "FAILURE";
                            }
                            n1114.f7003n.b(str7, "[sgtm] Periodic upload job scheduled with result");
                        } else {
                            N2 n1115 = c1178s5.f7580f;
                            C1178s3.m(n1115);
                            n1115.f7003n.b(zzkpVarN2.name(), "[sgtm] Not eligible for Scion upload");
                        }
                    } else {
                        c1178s7 = c1178s7;
                        z6Var = z6Var4;
                    }
                } else {
                    z6Var = z6Var4;
                }
                c1945x6N = c1042a3.n();
                zzfe zzfeVarV7 = c1133m.v("google_analytics_default_allow_ad_storage", false);
                zzfeVarV = c1133m.v("google_analytics_default_allow_analytics_storage", false);
                zzfeVar = zzfe.UNINITIALIZED;
                if (zzfeVarV7 != zzfeVar) {
                }
                if (c1945x6A != null) {
                    C1178s3.l(r10);
                    r10.l(c1945x6A, true);
                    c1945x6N = c1945x6A;
                }
                C1178s3.l(r10);
                r10.o(c1945x6N);
                c1042a3.g();
                int i18 = C1928w6.c(c1042a3.l().getString("dma_consent_settings", null)).f18442a;
                zzfeVarV2 = c1133m.v("google_analytics_default_allow_ad_personalization_signals", true);
                l12 = n10.f7003n;
                if (zzfeVarV2 != zzfeVar) {
                    C1178s3.m(n10);
                    l12.b(zzfeVarV2, "Default ad personalization consent from Manifest");
                }
                zzfeVarV3 = c1133m.v("google_analytics_default_allow_ad_user_data", true);
                if (zzfeVarV3 == zzfeVar) {
                    if (!TextUtils.isEmpty(c1178s6.s().n())) {
                        C1178s3.l(r10);
                        r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
                    }
                } else if (!TextUtils.isEmpty(c1178s6.s().n())) {
                    C1178s3.l(r10);
                    r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
                }
                boolS = c1133m.s("google_analytics_tcf_data_enabled");
                if (boolS != null) {
                    C1178s3.m(n10);
                    l10.a("TCF client enabled.");
                    C1178s3.l(r10);
                    r10.g();
                    c1178s4 = r10.f7124a;
                    N2 n1116 = c1178s4.f7580f;
                    C1178s3.m(n1116);
                    n1116.f7002m.a("Register tcfPrefChangeListener.");
                    if (r10.f7074p == null) {
                        r10.f7075q = new C1107i4(r10, c1178s4);
                        r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                                R4 r11 = r10;
                                r11.getClass();
                                if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                                    N2 n22 = r11.f7124a.f7580f;
                                    C1178s3.m(n22);
                                    n22.f7003n.a("IABTCF_TCString change picked up in listener.");
                                    C1107i4 c1107i4 = r11.f7075q;
                                    C3247p.h(c1107i4);
                                    c1107i4.b(500L);
                                }
                            }
                        };
                    }
                    C1042a3 c1042a12 = c1178s4.f7579e;
                    C1178s3.k(c1042a12);
                    c1042a12.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
                    C1178s3.l(r10);
                    r10.q();
                } else {
                    C1178s3.m(n10);
                    l10.a("TCF client enabled.");
                    C1178s3.l(r10);
                    r10.g();
                    c1178s4 = r10.f7124a;
                    N2 n1117 = c1178s4.f7580f;
                    C1178s3.m(n1117);
                    n1117.f7002m.a("Register tcfPrefChangeListener.");
                    if (r10.f7074p == null) {
                        r10.f7075q = new C1107i4(r10, c1178s4);
                        r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                                R4 r11 = r10;
                                r11.getClass();
                                if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                                    N2 n22 = r11.f7124a.f7580f;
                                    C1178s3.m(n22);
                                    n22.f7003n.a("IABTCF_TCString change picked up in listener.");
                                    C1107i4 c1107i4 = r11.f7075q;
                                    C3247p.h(c1107i4);
                                    c1107i4.b(500L);
                                }
                            }
                        };
                    }
                    C1042a3 c1042a13 = c1178s4.f7579e;
                    C1178s3.k(c1042a13);
                    c1042a13.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
                    C1178s3.l(r10);
                    r10.q();
                }
                x10 = c1042a3.f7191f;
                jA = x10.a();
                j10 = c1178s6.f7573E;
                if (jA == 0) {
                    C1178s3.m(n10);
                    l12.b(Long.valueOf(j10), "Persisting first open");
                    x10.b(j10);
                }
                C1178s3.l(r10);
                i13 = r10.f7071m;
                if (i13.c()) {
                    C1042a3 c1042a14 = i13.f6918a.f7579e;
                    C1178s3.k(c1042a14);
                    c1042a14.f7206u.b(null);
                }
                if (!c1178s6.i()) {
                    zIsEmpty = TextUtils.isEmpty(c1178s6.s().n());
                    z10 = c1042a3.f7192g;
                    if (!zIsEmpty) {
                        strN = c1178s6.s().n();
                        c1042a3.g();
                        string2 = c1042a3.l().getString("gmp_app_id", null);
                        zIsEmpty2 = TextUtils.isEmpty(strN);
                        boolean zIsEmpty6 = TextUtils.isEmpty(string2);
                        if (!zIsEmpty2) {
                            C3247p.h(strN);
                            if (!strN.equals(string2)) {
                                C1178s3.m(n10);
                                l9.a("Rechecking which service to use due to a GMP App Id change");
                                c1042a3.g();
                                c1042a3.g();
                                if (c1042a3.l().contains("measurement_enabled")) {
                                    boolValueOf = Boolean.valueOf(c1042a3.l().getBoolean("measurement_enabled", true));
                                } else {
                                    boolValueOf = null;
                                }
                                SharedPreferences.Editor editorEdit11 = c1042a3.l().edit();
                                editorEdit11.clear();
                                editorEdit11.apply();
                                if (boolValueOf != null) {
                                    c1042a3.g();
                                    SharedPreferences.Editor editorEdit12 = c1042a3.l().edit();
                                    editorEdit12.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                    editorEdit12.apply();
                                }
                                c1178s6.p().k();
                                c1178s6.f7592r.o();
                                c1178s6.f7592r.m();
                                x10.b(j10);
                                z10.b(null);
                            }
                        }
                        String strN5 = c1178s6.s().n();
                        c1042a3.g();
                        SharedPreferences.Editor editorEdit13 = c1042a3.l().edit();
                        editorEdit13.putString("gmp_app_id", strN5);
                        editorEdit13.apply();
                    }
                    if (!c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
                        z10.b(null);
                    }
                    C1178s3.l(r10);
                    r10.f7065g.set(z10.a());
                    c1178s7.f7575a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    if (!TextUtils.isEmpty(c1178s6.s().n())) {
                        zG = c1178s6.g();
                        sharedPreferences = c1042a3.f7188c;
                        if (!(sharedPreferences != null ? sharedPreferences.contains("deferred_analytics_collection") : false)) {
                            c1042a3.o(!zG);
                        }
                        if (zG) {
                            C1178s3.l(r10);
                            r10.w();
                        }
                        C1178s3.l(c1743l7);
                        c1743l7.f18137e.h();
                        c1178s6.q().k(new AtomicReference());
                        c1178s6.q().l(c1042a3.f7208w.a());
                    }
                } else if (c1178s6.g()) {
                    z6Var2 = z6Var;
                    if (z6Var2.F("android.permission.INTERNET")) {
                        C1178s3.m(n10);
                        l13 = l11;
                        l13.a("App is missing INTERNET permission");
                    } else {
                        l13 = l11;
                    }
                    if (!z6Var2.F("android.permission.ACCESS_NETWORK_STATE")) {
                        C1178s3.m(n10);
                        l13.a("App is missing ACCESS_NETWORK_STATE permission");
                    }
                    context = c1178s6.f7575a;
                    if (!p402z5.d.a(context).c()) {
                        if (!z6.h0(context)) {
                            C1178s3.m(n10);
                            l13.a("AppMeasurementReceiver not registered/enabled");
                        }
                        if (!z6.D(context)) {
                            C1178s3.m(n10);
                            l13.a("AppMeasurementService not registered/enabled");
                        }
                    }
                    C1178s3.m(n10);
                    l13.a("Uploading is not possible. App measurement disabled");
                }
                c1042a3.f7199n.a(true);
            }
            C1178s3.m(n13);
            str = "Unknown";
            str2 = "Can't initialize twice";
            n13.f6995f.b(N2.p(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
            strA = d11.f6799m;
            if (TextUtils.isEmpty(strA)) {
                strA = Z3.a(context2, c1178s8.f7590p);
            }
            if (!TextUtils.isEmpty(strA)) {
                str9 = strA;
            }
            d11.f6801o = str9;
            if (iH == 0) {
                C1178s3.m(n13);
                n13.f7003n.c(d11.f6789c, d11.f6801o, "App measurement enabled for app package, google app id");
            }
        } catch (IllegalStateException e11) {
            C1178s3.m(n13);
            n13.f6995f.c(N2.p(packageName), e11, "Fetching Google App Id failed with exception. appId");
        }
        i10 = Integer.MIN_VALUE;
        str4 = installerPackageName;
        str5 = str;
        string = str5;
        d11.f6789c = packageName;
        d11.f6792f = str4;
        d11.f6790d = str5;
        d11.f6791e = i10;
        d11.f6793g = string;
        d11.f6794h = 0L;
        iH = c1178s8.h();
        if (iH == 0) {
            C1178s3.m(n13);
            n13.f7003n.a("App measurement collection enabled");
        } else if (iH == 1) {
            C1178s3.m(n13);
            n13.f7001l.a("App measurement deactivated via the manifest");
        } else if (iH == 3) {
            C1178s3.m(n13);
            n13.f7001l.a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
        } else if (iH == 4) {
            C1178s3.m(n13);
            n13.f7001l.a("App measurement disabled via the manifest");
        } else if (iH == 6) {
            C1178s3.m(n13);
            n13.f7000k.a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
        } else if (iH == 7) {
            C1178s3.m(n13);
            n13.f7001l.a("App measurement disabled via the global data collection setting");
        } else if (iH != 8) {
            C1178s3.m(n13);
            n13.f7001l.a("App measurement disabled");
            C1178s3.m(n13);
            n13.f6996g.a("Invalid scion state in identity");
        } else {
            C1178s3.m(n13);
            n13.f7001l.a("App measurement disabled due to denied storage consent");
        }
        d11.f6801o = "";
        listAsList = null;
        d11.f6797k = null;
        C1133m c1133m4 = c1178s8.f7578d;
        c1133m4.getClass();
        C3247p.e("analytics.safelisted_events");
        bundleR = c1133m4.r();
        c1178s3 = c1133m4.f7124a;
        if (bundleR != null) {
            if (bundleR.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleR.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                stringArray = c1178s3.f7575a.getResources().getStringArray(numValueOf.intValue());
                if (stringArray == null) {
                    listAsList = Arrays.asList(stringArray);
                }
            }
            if (listAsList != null) {
                d11.f6797k = listAsList;
                break;
            }
            if (listAsList.isEmpty()) {
                it = listAsList.iterator();
                do {
                    if (it.hasNext()) {
                        d11.f6797k = listAsList;
                        break;
                    } else {
                        str8 = (String) it.next();
                        z6Var3 = c1178s8.f7583i;
                        C1178s3.k(z6Var3);
                    }
                } while (z6Var3.q0("safelisted event", str8));
            } else {
                C1178s3.m(n13);
                n13.f7000k.a("Safelisted event list is empty. Ignoring");
            }
            if (packageManager != null) {
                d11.f6800n = p402z5.b.a(context2) ? 1 : 0;
            } else {
                d11.f6800n = 0;
            }
            d11.f7124a.f7572D.incrementAndGet();
            d11.f6880b = true;
            c1844r7 = new C1844r7(c1178s6);
            c1844r7.i();
            c1178s6.f7595u = c1844r7;
            if (!c1844r7.f6880b) {
                throw new IllegalStateException(str2);
            }
            c1844r7.f18303c = (JobScheduler) c1844r7.f7124a.f7575a.getSystemService("jobscheduler");
            c1844r7.f7124a.f7572D.incrementAndGet();
            c1844r7.f6880b = true;
            if (c1133m.q(null, C1198v2.m1)) {
                c1178s6.f7596v = new C1161q(c1178s6);
            } else {
                c1178s6.f7596v = null;
            }
            n10 = c1178s6.f7580f;
            C1178s3.m(n10);
            c1133m.m();
            l9 = n10.f7001l;
            l9.b(192000L, "App measurement initialized, version");
            C1178s3.m(n10);
            l9.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
            strM = d10.m();
            if (z6Var4.O(strM, c1133m.f7438c)) {
                C1178s3.m(n10);
                l9.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                C1178s3.m(n10);
                l9.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM)));
            }
            C1178s3.m(n10);
            l10 = n10.f7002m;
            l10.a("Debug-level message logging enabled");
            i11 = c1178s6.f7570B;
            atomicInteger = c1178s6.f7572D;
            i12 = atomicInteger.get();
            l11 = n10.f6995f;
            if (i11 != i12) {
                C1178s3.m(n10);
                l11.c(Integer.valueOf(c1178s6.f7570B), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
            }
            c1178s6.f7597w = true;
            V6 v15 = c1178s6.f7581g;
            C1178s3.m(v15);
            v15.g();
            zBooleanValue = ((Boolean) C1198v2.f7728e1.a(null)).booleanValue();
            c1743l7 = c1178s6.f7582h;
            r10 = c1178s6.f7587m;
            if (zBooleanValue) {
                c1178s6.f7585k.getClass();
                if (c1042a3.p(System.currentTimeMillis())) {
                    C1178s3.l(c1743l7);
                    c1743l7.g();
                    if (c1743l7.f18136d) {
                        C1178s3.l(r10);
                        r10.v("auto", System.currentTimeMillis(), null, "_sid");
                        C1178s3.l(r10);
                        r10.v("auto", System.currentTimeMillis(), null, "_sno");
                        C1178s3.l(r10);
                        r10.v("auto", System.currentTimeMillis(), null, "_se");
                        c1042a3.f7201p.b(0L);
                    }
                }
            }
            zzkpVarN = c1178s6.t().n();
            zzkpVar = zzkp.CLIENT_UPLOAD_ELIGIBLE;
            if (zzkpVarN == zzkpVar) {
                z6Var4.g();
                IntentFilter intentFilter5 = new IntentFilter();
                intentFilter5.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                p270r0.a.d(c1178s7.f7575a, new H6(c1178s7), intentFilter5, null);
                N2 n1118 = c1178s7.f7580f;
                C1178s3.m(n1118);
                n1118.f7002m.a("Registered app receiver");
                c1178s6.t().l(((Long) C1198v2.f7672F.a(null)).longValue());
                if (z6.G((String) C1198v2.f7680J.a(null), c1178s6.s().m())) {
                    c1844r7T = c1178s6.t();
                    l14 = (Long) C1198v2.f7678I.a(null);
                    c1178s7 = c1178s7;
                    jLongValue = l14.longValue();
                    c1844r7T.h();
                    c1844r7T.g();
                    zzkpVarN2 = c1844r7T.n();
                    z6Var = z6Var4;
                    c1178s5 = c1844r7T.f7124a;
                    if (zzkpVarN2 == zzkpVar) {
                        N2 n1119 = c1178s5.f7580f;
                        C1178s3.m(n1119);
                        n1119.f7003n.c(l14, Integer.valueOf(c1844r7T.m() + 2), "[sgtm] Scheduling periodic upload: interval millis, jobId");
                        PersistableBundle persistableBundle5 = new PersistableBundle();
                        persistableBundle5.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                        JobInfo jobInfoBuild5 = new JobInfo.Builder(c1844r7T.m() + 2, new ComponentName(c1178s5.f7575a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setPeriodic(jLongValue).setExtras(persistableBundle5).build();
                        JobScheduler jobScheduler5 = c1844r7T.f18303c;
                        C3247p.h(jobScheduler5);
                        iSchedule = jobScheduler5.schedule(jobInfoBuild5);
                        N2 n11110 = c1178s5.f7580f;
                        C1178s3.m(n11110);
                        if (iSchedule == 1) {
                            str7 = "SUCCESS";
                        } else {
                            str7 = "FAILURE";
                        }
                        n11110.f7003n.b(str7, "[sgtm] Periodic upload job scheduled with result");
                    } else {
                        N2 n11111 = c1178s5.f7580f;
                        C1178s3.m(n11111);
                        n11111.f7003n.b(zzkpVarN2.name(), "[sgtm] Not eligible for Scion upload");
                    }
                } else {
                    c1178s7 = c1178s7;
                    z6Var = z6Var4;
                }
            } else {
                z6Var = z6Var4;
            }
            c1945x6N = c1042a3.n();
            zzfe zzfeVarV8 = c1133m.v("google_analytics_default_allow_ad_storage", false);
            zzfeVarV = c1133m.v("google_analytics_default_allow_analytics_storage", false);
            zzfeVar = zzfe.UNINITIALIZED;
            if (zzfeVarV8 != zzfeVar) {
            }
            if (c1945x6A != null) {
                C1178s3.l(r10);
                r10.l(c1945x6A, true);
                c1945x6N = c1945x6A;
            }
            C1178s3.l(r10);
            r10.o(c1945x6N);
            c1042a3.g();
            int i19 = C1928w6.c(c1042a3.l().getString("dma_consent_settings", null)).f18442a;
            zzfeVarV2 = c1133m.v("google_analytics_default_allow_ad_personalization_signals", true);
            l12 = n10.f7003n;
            if (zzfeVarV2 != zzfeVar) {
                C1178s3.m(n10);
                l12.b(zzfeVarV2, "Default ad personalization consent from Manifest");
            }
            zzfeVarV3 = c1133m.v("google_analytics_default_allow_ad_user_data", true);
            if (zzfeVarV3 == zzfeVar) {
                if (!TextUtils.isEmpty(c1178s6.s().n())) {
                    C1178s3.l(r10);
                    r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
                }
            } else if (!TextUtils.isEmpty(c1178s6.s().n())) {
                C1178s3.l(r10);
                r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
            }
            boolS = c1133m.s("google_analytics_tcf_data_enabled");
            if (boolS != null) {
                C1178s3.m(n10);
                l10.a("TCF client enabled.");
                C1178s3.l(r10);
                r10.g();
                c1178s4 = r10.f7124a;
                N2 n11112 = c1178s4.f7580f;
                C1178s3.m(n11112);
                n11112.f7002m.a("Register tcfPrefChangeListener.");
                if (r10.f7074p == null) {
                    r10.f7075q = new C1107i4(r10, c1178s4);
                    r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                            R4 r11 = r10;
                            r11.getClass();
                            if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                                N2 n22 = r11.f7124a.f7580f;
                                C1178s3.m(n22);
                                n22.f7003n.a("IABTCF_TCString change picked up in listener.");
                                C1107i4 c1107i4 = r11.f7075q;
                                C3247p.h(c1107i4);
                                c1107i4.b(500L);
                            }
                        }
                    };
                }
                C1042a3 c1042a15 = c1178s4.f7579e;
                C1178s3.k(c1042a15);
                c1042a15.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
                C1178s3.l(r10);
                r10.q();
            } else {
                C1178s3.m(n10);
                l10.a("TCF client enabled.");
                C1178s3.l(r10);
                r10.g();
                c1178s4 = r10.f7124a;
                N2 n11113 = c1178s4.f7580f;
                C1178s3.m(n11113);
                n11113.f7002m.a("Register tcfPrefChangeListener.");
                if (r10.f7074p == null) {
                    r10.f7075q = new C1107i4(r10, c1178s4);
                    r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                            R4 r11 = r10;
                            r11.getClass();
                            if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                                N2 n22 = r11.f7124a.f7580f;
                                C1178s3.m(n22);
                                n22.f7003n.a("IABTCF_TCString change picked up in listener.");
                                C1107i4 c1107i4 = r11.f7075q;
                                C3247p.h(c1107i4);
                                c1107i4.b(500L);
                            }
                        }
                    };
                }
                C1042a3 c1042a16 = c1178s4.f7579e;
                C1178s3.k(c1042a16);
                c1042a16.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
                C1178s3.l(r10);
                r10.q();
            }
            x10 = c1042a3.f7191f;
            jA = x10.a();
            j10 = c1178s6.f7573E;
            if (jA == 0) {
                C1178s3.m(n10);
                l12.b(Long.valueOf(j10), "Persisting first open");
                x10.b(j10);
            }
            C1178s3.l(r10);
            i13 = r10.f7071m;
            if (i13.c()) {
                C1042a3 c1042a17 = i13.f6918a.f7579e;
                C1178s3.k(c1042a17);
                c1042a17.f7206u.b(null);
            }
            if (!c1178s6.i()) {
                zIsEmpty = TextUtils.isEmpty(c1178s6.s().n());
                z10 = c1042a3.f7192g;
                if (!zIsEmpty) {
                    strN = c1178s6.s().n();
                    c1042a3.g();
                    string2 = c1042a3.l().getString("gmp_app_id", null);
                    zIsEmpty2 = TextUtils.isEmpty(strN);
                    boolean zIsEmpty7 = TextUtils.isEmpty(string2);
                    if (!zIsEmpty2) {
                        C3247p.h(strN);
                        if (!strN.equals(string2)) {
                            C1178s3.m(n10);
                            l9.a("Rechecking which service to use due to a GMP App Id change");
                            c1042a3.g();
                            c1042a3.g();
                            if (c1042a3.l().contains("measurement_enabled")) {
                                boolValueOf = Boolean.valueOf(c1042a3.l().getBoolean("measurement_enabled", true));
                            } else {
                                boolValueOf = null;
                            }
                            SharedPreferences.Editor editorEdit14 = c1042a3.l().edit();
                            editorEdit14.clear();
                            editorEdit14.apply();
                            if (boolValueOf != null) {
                                c1042a3.g();
                                SharedPreferences.Editor editorEdit15 = c1042a3.l().edit();
                                editorEdit15.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                editorEdit15.apply();
                            }
                            c1178s6.p().k();
                            c1178s6.f7592r.o();
                            c1178s6.f7592r.m();
                            x10.b(j10);
                            z10.b(null);
                        }
                    }
                    String strN6 = c1178s6.s().n();
                    c1042a3.g();
                    SharedPreferences.Editor editorEdit16 = c1042a3.l().edit();
                    editorEdit16.putString("gmp_app_id", strN6);
                    editorEdit16.apply();
                }
                if (!c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
                    z10.b(null);
                }
                C1178s3.l(r10);
                r10.f7065g.set(z10.a());
                c1178s7.f7575a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                if (!TextUtils.isEmpty(c1178s6.s().n())) {
                    zG = c1178s6.g();
                    sharedPreferences = c1042a3.f7188c;
                    if (!(sharedPreferences != null ? sharedPreferences.contains("deferred_analytics_collection") : false)) {
                        c1042a3.o(!zG);
                    }
                    if (zG) {
                        C1178s3.l(r10);
                        r10.w();
                    }
                    C1178s3.l(c1743l7);
                    c1743l7.f18137e.h();
                    c1178s6.q().k(new AtomicReference());
                    c1178s6.q().l(c1042a3.f7208w.a());
                }
            } else if (c1178s6.g()) {
                z6Var2 = z6Var;
                if (z6Var2.F("android.permission.INTERNET")) {
                    C1178s3.m(n10);
                    l13 = l11;
                    l13.a("App is missing INTERNET permission");
                } else {
                    l13 = l11;
                }
                if (!z6Var2.F("android.permission.ACCESS_NETWORK_STATE")) {
                    C1178s3.m(n10);
                    l13.a("App is missing ACCESS_NETWORK_STATE permission");
                }
                context = c1178s6.f7575a;
                if (!p402z5.d.a(context).c()) {
                    if (!z6.h0(context)) {
                        C1178s3.m(n10);
                        l13.a("AppMeasurementReceiver not registered/enabled");
                    }
                    if (!z6.D(context)) {
                        C1178s3.m(n10);
                        l13.a("AppMeasurementService not registered/enabled");
                    }
                }
                C1178s3.m(n10);
                l13.a("Uploading is not possible. App measurement disabled");
            }
            c1042a3.f7199n.a(true);
        }
        N2 n22 = c1178s3.f7580f;
        C1178s3.m(n22);
        n22.f6995f.a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = c1178s3.f7575a.getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                listAsList = Arrays.asList(stringArray);
            }
        }
        if (listAsList != null) {
            d11.f6797k = listAsList;
            break;
        }
        if (listAsList.isEmpty()) {
            it = listAsList.iterator();
            do {
                if (it.hasNext()) {
                    d11.f6797k = listAsList;
                    break;
                } else {
                    str8 = (String) it.next();
                    z6Var3 = c1178s8.f7583i;
                    C1178s3.k(z6Var3);
                }
            } while (z6Var3.q0("safelisted event", str8));
        } else {
            C1178s3.m(n13);
            n13.f7000k.a("Safelisted event list is empty. Ignoring");
        }
        if (packageManager != null) {
            d11.f6800n = p402z5.b.a(context2) ? 1 : 0;
        } else {
            d11.f6800n = 0;
        }
        d11.f7124a.f7572D.incrementAndGet();
        d11.f6880b = true;
        c1844r7 = new C1844r7(c1178s6);
        c1844r7.i();
        c1178s6.f7595u = c1844r7;
        if (!c1844r7.f6880b) {
            throw new IllegalStateException(str2);
        }
        c1844r7.f18303c = (JobScheduler) c1844r7.f7124a.f7575a.getSystemService("jobscheduler");
        c1844r7.f7124a.f7572D.incrementAndGet();
        c1844r7.f6880b = true;
        if (c1133m.q(null, C1198v2.m1)) {
            c1178s6.f7596v = new C1161q(c1178s6);
        } else {
            c1178s6.f7596v = null;
        }
        n10 = c1178s6.f7580f;
        C1178s3.m(n10);
        c1133m.m();
        l9 = n10.f7001l;
        l9.b(192000L, "App measurement initialized, version");
        C1178s3.m(n10);
        l9.a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        strM = d10.m();
        if (z6Var4.O(strM, c1133m.f7438c)) {
            C1178s3.m(n10);
            l9.a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        } else {
            C1178s3.m(n10);
            l9.a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM)));
        }
        C1178s3.m(n10);
        l10 = n10.f7002m;
        l10.a("Debug-level message logging enabled");
        i11 = c1178s6.f7570B;
        atomicInteger = c1178s6.f7572D;
        i12 = atomicInteger.get();
        l11 = n10.f6995f;
        if (i11 != i12) {
            C1178s3.m(n10);
            l11.c(Integer.valueOf(c1178s6.f7570B), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
        }
        c1178s6.f7597w = true;
        V6 v16 = c1178s6.f7581g;
        C1178s3.m(v16);
        v16.g();
        zBooleanValue = ((Boolean) C1198v2.f7728e1.a(null)).booleanValue();
        c1743l7 = c1178s6.f7582h;
        r10 = c1178s6.f7587m;
        if (zBooleanValue) {
            c1178s6.f7585k.getClass();
            if (c1042a3.p(System.currentTimeMillis())) {
                C1178s3.l(c1743l7);
                c1743l7.g();
                if (c1743l7.f18136d) {
                    C1178s3.l(r10);
                    r10.v("auto", System.currentTimeMillis(), null, "_sid");
                    C1178s3.l(r10);
                    r10.v("auto", System.currentTimeMillis(), null, "_sno");
                    C1178s3.l(r10);
                    r10.v("auto", System.currentTimeMillis(), null, "_se");
                    c1042a3.f7201p.b(0L);
                }
            }
        }
        zzkpVarN = c1178s6.t().n();
        zzkpVar = zzkp.CLIENT_UPLOAD_ELIGIBLE;
        if (zzkpVarN == zzkpVar) {
            z6Var4.g();
            IntentFilter intentFilter6 = new IntentFilter();
            intentFilter6.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
            p270r0.a.d(c1178s7.f7575a, new H6(c1178s7), intentFilter6, null);
            N2 n11114 = c1178s7.f7580f;
            C1178s3.m(n11114);
            n11114.f7002m.a("Registered app receiver");
            c1178s6.t().l(((Long) C1198v2.f7672F.a(null)).longValue());
            if (z6.G((String) C1198v2.f7680J.a(null), c1178s6.s().m())) {
                c1844r7T = c1178s6.t();
                l14 = (Long) C1198v2.f7678I.a(null);
                c1178s7 = c1178s7;
                jLongValue = l14.longValue();
                c1844r7T.h();
                c1844r7T.g();
                zzkpVarN2 = c1844r7T.n();
                z6Var = z6Var4;
                c1178s5 = c1844r7T.f7124a;
                if (zzkpVarN2 == zzkpVar) {
                    N2 n11115 = c1178s5.f7580f;
                    C1178s3.m(n11115);
                    n11115.f7003n.c(l14, Integer.valueOf(c1844r7T.m() + 2), "[sgtm] Scheduling periodic upload: interval millis, jobId");
                    PersistableBundle persistableBundle6 = new PersistableBundle();
                    persistableBundle6.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                    JobInfo jobInfoBuild6 = new JobInfo.Builder(c1844r7T.m() + 2, new ComponentName(c1178s5.f7575a, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setPeriodic(jLongValue).setExtras(persistableBundle6).build();
                    JobScheduler jobScheduler6 = c1844r7T.f18303c;
                    C3247p.h(jobScheduler6);
                    iSchedule = jobScheduler6.schedule(jobInfoBuild6);
                    N2 n11116 = c1178s5.f7580f;
                    C1178s3.m(n11116);
                    if (iSchedule == 1) {
                        str7 = "SUCCESS";
                    } else {
                        str7 = "FAILURE";
                    }
                    n11116.f7003n.b(str7, "[sgtm] Periodic upload job scheduled with result");
                } else {
                    N2 n11117 = c1178s5.f7580f;
                    C1178s3.m(n11117);
                    n11117.f7003n.b(zzkpVarN2.name(), "[sgtm] Not eligible for Scion upload");
                }
            } else {
                c1178s7 = c1178s7;
                z6Var = z6Var4;
            }
        } else {
            z6Var = z6Var4;
        }
        c1945x6N = c1042a3.n();
        zzfe zzfeVarV9 = c1133m.v("google_analytics_default_allow_ad_storage", false);
        zzfeVarV = c1133m.v("google_analytics_default_allow_analytics_storage", false);
        zzfeVar = zzfe.UNINITIALIZED;
        if (zzfeVarV9 != zzfeVar) {
        }
        if (c1945x6A != null) {
            C1178s3.l(r10);
            r10.l(c1945x6A, true);
            c1945x6N = c1945x6A;
        }
        C1178s3.l(r10);
        r10.o(c1945x6N);
        c1042a3.g();
        int i110 = C1928w6.c(c1042a3.l().getString("dma_consent_settings", null)).f18442a;
        zzfeVarV2 = c1133m.v("google_analytics_default_allow_ad_personalization_signals", true);
        l12 = n10.f7003n;
        if (zzfeVarV2 != zzfeVar) {
            C1178s3.m(n10);
            l12.b(zzfeVarV2, "Default ad personalization consent from Manifest");
        }
        zzfeVarV3 = c1133m.v("google_analytics_default_allow_ad_user_data", true);
        if (zzfeVarV3 == zzfeVar) {
            if (!TextUtils.isEmpty(c1178s6.s().n())) {
                C1178s3.l(r10);
                r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
            }
        } else if (!TextUtils.isEmpty(c1178s6.s().n())) {
            C1178s3.l(r10);
            r10.k(new C1928w6((Boolean) null, -10, (Boolean) null, (String) null), true);
        }
        boolS = c1133m.s("google_analytics_tcf_data_enabled");
        if (boolS != null) {
            C1178s3.m(n10);
            l10.a("TCF client enabled.");
            C1178s3.l(r10);
            r10.g();
            c1178s4 = r10.f7124a;
            N2 n11118 = c1178s4.f7580f;
            C1178s3.m(n11118);
            n11118.f7002m.a("Register tcfPrefChangeListener.");
            if (r10.f7074p == null) {
                r10.f7075q = new C1107i4(r10, c1178s4);
                r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                        R4 r11 = r10;
                        r11.getClass();
                        if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                            N2 n23 = r11.f7124a.f7580f;
                            C1178s3.m(n23);
                            n23.f7003n.a("IABTCF_TCString change picked up in listener.");
                            C1107i4 c1107i4 = r11.f7075q;
                            C3247p.h(c1107i4);
                            c1107i4.b(500L);
                        }
                    }
                };
            }
            C1042a3 c1042a18 = c1178s4.f7579e;
            C1178s3.k(c1042a18);
            c1042a18.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
            C1178s3.l(r10);
            r10.q();
        } else {
            C1178s3.m(n10);
            l10.a("TCF client enabled.");
            C1178s3.l(r10);
            r10.g();
            c1178s4 = r10.f7124a;
            N2 n11119 = c1178s4.f7580f;
            C1178s3.m(n11119);
            n11119.f7002m.a("Register tcfPrefChangeListener.");
            if (r10.f7074p == null) {
                r10.f7075q = new C1107i4(r10, c1178s4);
                r10.f7074p = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: S5.K4
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str11) {
                        R4 r11 = r10;
                        r11.getClass();
                        if (Objects.equals(str11, "IABTCF_TCString") || Objects.equals(str11, "IABTCF_gdprApplies") || Objects.equals(str11, "IABTCF_EnableAdvertiserConsentMode")) {
                            N2 n23 = r11.f7124a.f7580f;
                            C1178s3.m(n23);
                            n23.f7003n.a("IABTCF_TCString change picked up in listener.");
                            C1107i4 c1107i4 = r11.f7075q;
                            C3247p.h(c1107i4);
                            c1107i4.b(500L);
                        }
                    }
                };
            }
            C1042a3 c1042a19 = c1178s4.f7579e;
            C1178s3.k(c1042a19);
            c1042a19.m().registerOnSharedPreferenceChangeListener(r10.f7074p);
            C1178s3.l(r10);
            r10.q();
        }
        x10 = c1042a3.f7191f;
        jA = x10.a();
        j10 = c1178s6.f7573E;
        if (jA == 0) {
            C1178s3.m(n10);
            l12.b(Long.valueOf(j10), "Persisting first open");
            x10.b(j10);
        }
        C1178s3.l(r10);
        i13 = r10.f7071m;
        if (i13.c()) {
            C1042a3 c1042a110 = i13.f6918a.f7579e;
            C1178s3.k(c1042a110);
            c1042a110.f7206u.b(null);
        }
        if (!c1178s6.i()) {
            zIsEmpty = TextUtils.isEmpty(c1178s6.s().n());
            z10 = c1042a3.f7192g;
            if (!zIsEmpty) {
                strN = c1178s6.s().n();
                c1042a3.g();
                string2 = c1042a3.l().getString("gmp_app_id", null);
                zIsEmpty2 = TextUtils.isEmpty(strN);
                boolean zIsEmpty8 = TextUtils.isEmpty(string2);
                if (!zIsEmpty2) {
                    C3247p.h(strN);
                    if (!strN.equals(string2)) {
                        C1178s3.m(n10);
                        l9.a("Rechecking which service to use due to a GMP App Id change");
                        c1042a3.g();
                        c1042a3.g();
                        if (c1042a3.l().contains("measurement_enabled")) {
                            boolValueOf = Boolean.valueOf(c1042a3.l().getBoolean("measurement_enabled", true));
                        } else {
                            boolValueOf = null;
                        }
                        SharedPreferences.Editor editorEdit17 = c1042a3.l().edit();
                        editorEdit17.clear();
                        editorEdit17.apply();
                        if (boolValueOf != null) {
                            c1042a3.g();
                            SharedPreferences.Editor editorEdit18 = c1042a3.l().edit();
                            editorEdit18.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                            editorEdit18.apply();
                        }
                        c1178s6.p().k();
                        c1178s6.f7592r.o();
                        c1178s6.f7592r.m();
                        x10.b(j10);
                        z10.b(null);
                    }
                }
                String strN7 = c1178s6.s().n();
                c1042a3.g();
                SharedPreferences.Editor editorEdit19 = c1042a3.l().edit();
                editorEdit19.putString("gmp_app_id", strN7);
                editorEdit19.apply();
            }
            if (!c1042a3.n().j(zzfg.ANALYTICS_STORAGE)) {
                z10.b(null);
            }
            C1178s3.l(r10);
            r10.f7065g.set(z10.a());
            c1178s7.f7575a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            if (!TextUtils.isEmpty(c1178s6.s().n())) {
                zG = c1178s6.g();
                sharedPreferences = c1042a3.f7188c;
                if (!(sharedPreferences != null ? sharedPreferences.contains("deferred_analytics_collection") : false)) {
                    c1042a3.o(!zG);
                }
                if (zG) {
                    C1178s3.l(r10);
                    r10.w();
                }
                C1178s3.l(c1743l7);
                c1743l7.f18137e.h();
                c1178s6.q().k(new AtomicReference());
                c1178s6.q().l(c1042a3.f7208w.a());
            }
        } else if (c1178s6.g()) {
            z6Var2 = z6Var;
            if (z6Var2.F("android.permission.INTERNET")) {
                C1178s3.m(n10);
                l13 = l11;
                l13.a("App is missing INTERNET permission");
            } else {
                l13 = l11;
            }
            if (!z6Var2.F("android.permission.ACCESS_NETWORK_STATE")) {
                C1178s3.m(n10);
                l13.a("App is missing ACCESS_NETWORK_STATE permission");
            }
            context = c1178s6.f7575a;
            if (!p402z5.d.a(context).c()) {
                if (!z6.h0(context)) {
                    C1178s3.m(n10);
                    l13.a("AppMeasurementReceiver not registered/enabled");
                }
                if (!z6.D(context)) {
                    C1178s3.m(n10);
                    l13.a("AppMeasurementService not registered/enabled");
                }
            }
            C1178s3.m(n10);
            l13.a("Uploading is not possible. App measurement disabled");
        }
        c1042a3.f7199n.a(true);
    }
}
