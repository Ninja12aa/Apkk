package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzfe;
import com.google.android.gms.internal.measurement.zzfr;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzfv;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzfz;
import com.google.android.gms.internal.measurement.zzga;
import com.google.android.gms.internal.measurement.zzgb;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgk;
import com.google.android.gms.internal.measurement.zzgl;
import com.google.android.gms.internal.measurement.zzns;
import com.google.android.gms.internal.measurement.zzoh;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzoz;
import com.onesignal.outcomes.OSOutcomeConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class u9 implements zzgt {
    private static volatile u9 F;
    private final Map A;
    private final Map B;
    private f7 C;
    private String D;

    /* renamed from: a, reason: collision with root package name */
    private final n4 f8697a;

    /* renamed from: b, reason: collision with root package name */
    private final r3 f8698b;

    /* renamed from: c, reason: collision with root package name */
    private l f8699c;

    /* renamed from: d, reason: collision with root package name */
    private t3 f8700d;

    /* renamed from: e, reason: collision with root package name */
    private g9 f8701e;

    /* renamed from: f, reason: collision with root package name */
    private b f8702f;

    /* renamed from: g, reason: collision with root package name */
    private final x9 f8703g;

    /* renamed from: h, reason: collision with root package name */
    private d7 f8704h;

    /* renamed from: i, reason: collision with root package name */
    private p8 f8705i;

    /* renamed from: j, reason: collision with root package name */
    private final j9 f8706j;

    /* renamed from: k, reason: collision with root package name */
    private e4 f8707k;

    /* renamed from: l, reason: collision with root package name */
    private final v4 f8708l;

    /* renamed from: n, reason: collision with root package name */
    private boolean f8710n;

    /* renamed from: o, reason: collision with root package name */
    long f8711o;

    /* renamed from: p, reason: collision with root package name */
    private List f8712p;

    /* renamed from: q, reason: collision with root package name */
    private int f8713q;

    /* renamed from: r, reason: collision with root package name */
    private int f8714r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f8715s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f8716t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f8717u;

    /* renamed from: v, reason: collision with root package name */
    private FileLock f8718v;

    /* renamed from: w, reason: collision with root package name */
    private FileChannel f8719w;

    /* renamed from: x, reason: collision with root package name */
    private List f8720x;

    /* renamed from: y, reason: collision with root package name */
    private List f8721y;

    /* renamed from: z, reason: collision with root package name */
    private long f8722z;

    /* renamed from: m, reason: collision with root package name */
    private boolean f8709m = false;
    private final zzlg E = new p9(this);

    u9(w9 w9Var, v4 v4Var) {
        t1.e.m(w9Var);
        this.f8708l = v4.H(w9Var.f8814a, null, null);
        this.f8722z = -1L;
        this.f8706j = new j9(this);
        x9 x9Var = new x9(this);
        x9Var.j();
        this.f8703g = x9Var;
        r3 r3Var = new r3(this);
        r3Var.j();
        this.f8698b = r3Var;
        n4 n4Var = new n4(this);
        n4Var.j();
        this.f8697a = n4Var;
        this.A = new HashMap();
        this.B = new HashMap();
        a().z(new k9(this, w9Var));
    }

    static final void G(zzfr zzfrVar, int i6, String str) {
        List zzp = zzfrVar.zzp();
        for (int i7 = 0; i7 < zzp.size(); i7++) {
            if ("_err".equals(((zzfw) zzp.get(i7)).zzg())) {
                return;
            }
        }
        zzfv zze = zzfw.zze();
        zze.zzj("_err");
        zze.zzi(i6);
        zzfw zzfwVar = (zzfw) zze.zzaE();
        zzfv zze2 = zzfw.zze();
        zze2.zzj("_ev");
        zze2.zzk(str);
        zzfw zzfwVar2 = (zzfw) zze2.zzaE();
        zzfrVar.zzf(zzfwVar);
        zzfrVar.zzf(zzfwVar2);
    }

    static final void H(zzfr zzfrVar, String str) {
        List zzp = zzfrVar.zzp();
        for (int i6 = 0; i6 < zzp.size(); i6++) {
            if (str.equals(((zzfw) zzp.get(i6)).zzg())) {
                zzfrVar.zzh(i6);
                return;
            }
        }
    }

    private final zzq I(String str) {
        l lVar = this.f8699c;
        R(lVar);
        v5 R = lVar.R(str);
        if (R != null && !TextUtils.isEmpty(R.g0())) {
            Boolean J = J(R);
            if (J != null && !J.booleanValue()) {
                b().r().b("App version does not match; dropping. appId", m3.z(str));
                return null;
            }
            String i02 = R.i0();
            String g02 = R.g0();
            long L = R.L();
            String f02 = R.f0();
            long W = R.W();
            long T = R.T();
            boolean J2 = R.J();
            String h02 = R.h0();
            R.A();
            return new zzq(str, i02, g02, L, f02, W, T, (String) null, J2, false, h02, 0L, 0L, 0, R.I(), false, R.b0(), R.a0(), R.U(), R.c(), (String) null, V(str).h(), "", (String) null);
        }
        b().q().b("No app data available; dropping", str);
        return null;
    }

    private final Boolean J(v5 v5Var) {
        try {
            if (v5Var.L() != -2147483648L) {
                if (v5Var.L() == c2.c.a(this.f8708l.f()).e(v5Var.d0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = c2.c.a(this.f8708l.f()).e(v5Var.d0(), 0).versionName;
                String g02 = v5Var.g0();
                if (g02 != null && g02.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void K() {
        a().h();
        if (!this.f8715s && !this.f8716t && !this.f8717u) {
            b().v().a("Stopping uploading service(s)");
            List list = this.f8712p;
            if (list == null) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ((List) t1.e.m(this.f8712p)).clear();
            return;
        }
        b().v().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f8715s), Boolean.valueOf(this.f8716t), Boolean.valueOf(this.f8717u));
    }

    private final void L(zzgb zzgbVar, long j6, boolean z6) {
        String str;
        z9 z9Var;
        String str2;
        if (true != z6) {
            str = "_lte";
        } else {
            str = "_se";
        }
        String str3 = str;
        l lVar = this.f8699c;
        R(lVar);
        z9 X = lVar.X(zzgbVar.zzap(), str3);
        if (X != null && X.f8887e != null) {
            z9Var = new z9(zzgbVar.zzap(), "auto", str3, c().a(), Long.valueOf(((Long) X.f8887e).longValue() + j6));
        } else {
            z9Var = new z9(zzgbVar.zzap(), "auto", str3, c().a(), Long.valueOf(j6));
        }
        zzgk zzd = zzgl.zzd();
        zzd.zzf(str3);
        zzd.zzg(c().a());
        zzd.zze(((Long) z9Var.f8887e).longValue());
        zzgl zzglVar = (zzgl) zzd.zzaE();
        int w6 = x9.w(zzgbVar, str3);
        if (w6 >= 0) {
            zzgbVar.zzam(w6, zzglVar);
        } else {
            zzgbVar.zzm(zzglVar);
        }
        if (j6 > 0) {
            l lVar2 = this.f8699c;
            R(lVar2);
            lVar2.x(z9Var);
            if (true != z6) {
                str2 = "lifetime";
            } else {
                str2 = "session-scoped";
            }
            b().v().c("Updated engagement user property. scope, value", str2, z9Var.f8887e);
        }
    }

    private final void M() {
        long max;
        long j6;
        a().h();
        g();
        if (this.f8711o > 0) {
            long abs = 3600000 - Math.abs(c().b() - this.f8711o);
            if (abs > 0) {
                b().v().b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(abs));
                Z().c();
                g9 g9Var = this.f8701e;
                R(g9Var);
                g9Var.m();
                return;
            }
            this.f8711o = 0L;
        }
        if (this.f8708l.r() && O()) {
            long a7 = c().a();
            U();
            long max2 = Math.max(0L, ((Long) b3.B.a(null)).longValue());
            l lVar = this.f8699c;
            R(lVar);
            boolean z6 = true;
            if (!lVar.t()) {
                l lVar2 = this.f8699c;
                R(lVar2);
                if (!lVar2.s()) {
                    z6 = false;
                }
            }
            if (z6) {
                String u6 = U().u();
                if (!TextUtils.isEmpty(u6) && !".none.".equals(u6)) {
                    U();
                    max = Math.max(0L, ((Long) b3.f8106w.a(null)).longValue());
                } else {
                    U();
                    max = Math.max(0L, ((Long) b3.f8104v.a(null)).longValue());
                }
            } else {
                U();
                max = Math.max(0L, ((Long) b3.f8102u.a(null)).longValue());
            }
            long a8 = this.f8705i.f8556g.a();
            long a9 = this.f8705i.f8557h.a();
            l lVar3 = this.f8699c;
            R(lVar3);
            long j7 = 0;
            long M = lVar3.M();
            l lVar4 = this.f8699c;
            R(lVar4);
            boolean z7 = z6;
            long max3 = Math.max(M, lVar4.N());
            if (max3 == 0) {
                j6 = 0;
            } else {
                long abs2 = a7 - Math.abs(max3 - a7);
                long abs3 = Math.abs(a8 - a7);
                long abs4 = a7 - Math.abs(a9 - a7);
                long max4 = Math.max(a7 - abs3, abs4);
                long j8 = max2 + abs2;
                if (z7 && max4 > 0) {
                    j8 = Math.min(abs2, max4) + max;
                }
                x9 x9Var = this.f8703g;
                R(x9Var);
                if (!x9Var.M(max4, max)) {
                    j6 = max4 + max;
                } else {
                    j6 = j8;
                }
                if (abs4 != 0 && abs4 >= abs2) {
                    int i6 = 0;
                    while (true) {
                        U();
                        if (i6 < Math.min(20, Math.max(0, ((Integer) b3.D.a(null)).intValue()))) {
                            U();
                            j6 += Math.max(j7, ((Long) b3.C.a(null)).longValue()) * (1 << i6);
                            if (j6 > abs4) {
                                break;
                            }
                            i6++;
                            j7 = 0;
                        } else {
                            j6 = 0;
                            break;
                        }
                    }
                }
                j7 = 0;
            }
            if (j6 != j7) {
                r3 r3Var = this.f8698b;
                R(r3Var);
                if (r3Var.m()) {
                    long a10 = this.f8705i.f8555f.a();
                    U();
                    long max5 = Math.max(0L, ((Long) b3.f8098s.a(null)).longValue());
                    x9 x9Var2 = this.f8703g;
                    R(x9Var2);
                    if (!x9Var2.M(a10, max5)) {
                        j6 = Math.max(j6, a10 + max5);
                    }
                    Z().c();
                    long a11 = j6 - c().a();
                    if (a11 <= 0) {
                        U();
                        a11 = Math.max(0L, ((Long) b3.f8108x.a(null)).longValue());
                        this.f8705i.f8556g.b(c().a());
                    }
                    b().v().b("Upload scheduled in approximately ms", Long.valueOf(a11));
                    g9 g9Var2 = this.f8701e;
                    R(g9Var2);
                    g9Var2.n(a11);
                    return;
                }
                b().v().a("No network");
                Z().b();
                g9 g9Var3 = this.f8701e;
                R(g9Var3);
                g9Var3.m();
                return;
            }
            b().v().a("Next upload time is 0");
            Z().c();
            g9 g9Var4 = this.f8701e;
            R(g9Var4);
            g9Var4.m();
            return;
        }
        b().v().a("Nothing to upload or uploading impossible");
        Z().c();
        g9 g9Var5 = this.f8701e;
        R(g9Var5);
        g9Var5.m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:382:0x0b5a, code lost:
    
        if (r9 > (com.google.android.gms.measurement.internal.f.i() + r7)) goto L373;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03ae A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0471 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04b4 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0811 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x085c A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x087f A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:311:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x08fd A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x092b A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0b4a A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0bd1 A[Catch: all -> 0x00ef, TRY_LEAVE, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0522, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:67:0x0242, B:68:0x0218, B:70:0x0228, B:76:0x024d, B:78:0x0280, B:79:0x02aa, B:81:0x02e4, B:82:0x02ea, B:85:0x02f6, B:87:0x032c, B:88:0x0347, B:90:0x034d, B:92:0x035b, B:94:0x036f, B:95:0x0363, B:103:0x0376, B:106:0x037d, B:107:0x0395, B:109:0x03ae, B:110:0x03ba, B:113:0x03c4, B:117:0x03e7, B:118:0x03d6, B:127:0x0465, B:129:0x0471, B:132:0x0484, B:134:0x0495, B:136:0x04a1, B:137:0x0510, B:143:0x04b4, B:145:0x04c0, B:148:0x04d5, B:150:0x04e6, B:152:0x04f2, B:156:0x03ef, B:158:0x03fb, B:160:0x0407, B:164:0x044d, B:165:0x0425, B:168:0x0437, B:170:0x043d, B:172:0x0447, B:187:0x0539, B:189:0x0547, B:191:0x0552, B:193:0x0584, B:194:0x055a, B:196:0x0565, B:198:0x056b, B:200:0x0577, B:202:0x057f, B:209:0x0587, B:210:0x0593, B:213:0x059b, B:216:0x05ad, B:217:0x05b9, B:219:0x05c1, B:220:0x05e7, B:222:0x060c, B:224:0x061d, B:226:0x0623, B:228:0x062f, B:229:0x065e, B:231:0x0664, B:235:0x0672, B:233:0x0676, B:237:0x0679, B:238:0x067c, B:239:0x068a, B:241:0x0690, B:243:0x06a0, B:244:0x06a7, B:246:0x06b3, B:248:0x06ba, B:251:0x06bd, B:253:0x06fd, B:254:0x0710, B:256:0x0716, B:259:0x0731, B:261:0x074c, B:263:0x0763, B:265:0x0768, B:267:0x076c, B:269:0x0770, B:271:0x077a, B:272:0x0787, B:274:0x078b, B:276:0x0791, B:277:0x079e, B:278:0x07ac, B:281:0x09e9, B:285:0x07b7, B:353:0x07d2, B:289:0x07f5, B:291:0x0811, B:292:0x0819, B:294:0x081f, B:298:0x0831, B:301:0x0847, B:303:0x085c, B:304:0x087f, B:306:0x088b, B:308:0x08a0, B:309:0x08e1, B:314:0x08fd, B:316:0x0908, B:318:0x090c, B:320:0x0910, B:322:0x0914, B:323:0x0920, B:325:0x092b, B:327:0x0931, B:329:0x094b, B:330:0x0950, B:331:0x09e6, B:333:0x0967, B:335:0x096d, B:338:0x0996, B:340:0x09ba, B:341:0x09c1, B:345:0x09d7, B:346:0x097d, B:357:0x07da, B:359:0x09f4, B:361:0x0a03, B:362:0x0a09, B:363:0x0a11, B:365:0x0a17, B:368:0x0a32, B:370:0x0a43, B:371:0x0ab3, B:373:0x0ab9, B:375:0x0ad1, B:378:0x0ad8, B:379:0x0b07, B:381:0x0b4a, B:383:0x0b7f, B:385:0x0b83, B:386:0x0b8e, B:388:0x0bd1, B:390:0x0bde, B:392:0x0bed, B:395:0x0c06, B:398:0x0c1f, B:399:0x0b5c, B:400:0x0ae0, B:402:0x0aec, B:403:0x0af0, B:404:0x0c36, B:405:0x0c4e, B:408:0x0c56, B:410:0x0c5b, B:413:0x0c6b, B:415:0x0c85, B:416:0x0ca0, B:418:0x0ca9, B:419:0x0cc7, B:425:0x0cb4, B:426:0x0a5b, B:428:0x0a61, B:430:0x0a69, B:431:0x0a70, B:436:0x0a7e, B:437:0x0a85, B:439:0x0aa4, B:440:0x0aab, B:441:0x0aa8, B:442:0x0a82, B:444:0x0a6d, B:446:0x05c7, B:448:0x05cd, B:451:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0bed A[Catch: all -> 0x00ef, SQLiteException -> 0x0c05, TRY_LEAVE, TryCatch #1 {SQLiteException -> 0x0c05, blocks: (B:390:0x0bde, B:392:0x0bed), top: B:389:0x0bde, outer: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean N(String str, long j6) {
        int i6;
        long j7;
        zzgb zzgbVar;
        l lVar;
        zzgc zzgcVar;
        long a7;
        long zzk;
        ContentValues contentValues;
        Long l6;
        long j8;
        long parseLong;
        long j9;
        int i7;
        Long l7;
        zzgb zzgbVar2;
        int i8;
        Long l8;
        r9 r9Var;
        long s02;
        int i9;
        String str2;
        boolean z6;
        Long l9;
        int i10;
        String str3;
        int i11;
        int i12;
        int i13;
        boolean z7;
        String str4;
        int i14;
        String str5 = "_ai";
        Long l10 = 1L;
        l lVar2 = this.f8699c;
        R(lVar2);
        lVar2.e0();
        try {
            r9 r9Var2 = new r9(this, null);
            l lVar3 = this.f8699c;
            R(lVar3);
            lVar3.G(null, j6, this.f8722z, r9Var2);
            List list = r9Var2.f8616c;
            if (list != null && !list.isEmpty()) {
                zzgb zzgbVar3 = (zzgb) r9Var2.f8614a.zzby();
                zzgbVar3.zzr();
                zzfr zzfrVar = null;
                zzfr zzfrVar2 = null;
                int i15 = -1;
                int i16 = 0;
                int i17 = 0;
                int i18 = -1;
                int i19 = 0;
                while (true) {
                    i6 = i17;
                    if (i16 >= r9Var2.f8616c.size()) {
                        break;
                    }
                    zzfr zzfrVar3 = (zzfr) ((zzfs) r9Var2.f8616c.get(i16)).zzby();
                    n4 n4Var = this.f8697a;
                    R(n4Var);
                    zzfr zzfrVar4 = zzfrVar;
                    zzfr zzfrVar5 = zzfrVar2;
                    if (n4Var.F(r9Var2.f8614a.zzx(), zzfrVar3.zzo())) {
                        b().w().c("Dropping blocked raw event. appId", m3.z(r9Var2.f8614a.zzx()), this.f8708l.D().d(zzfrVar3.zzo()));
                        n4 n4Var2 = this.f8697a;
                        R(n4Var2);
                        if (!n4Var2.D(r9Var2.f8614a.zzx())) {
                            n4 n4Var3 = this.f8697a;
                            R(n4Var3);
                            if (!n4Var3.G(r9Var2.f8614a.zzx()) && !"_err".equals(zzfrVar3.zzo())) {
                                h0().B(this.E, r9Var2.f8614a.zzx(), 11, "_ev", zzfrVar3.zzo(), 0);
                            }
                        }
                        str2 = str5;
                        l9 = l10;
                        i13 = i16;
                        i17 = i6;
                        zzfrVar = zzfrVar4;
                        zzfrVar2 = zzfrVar5;
                    } else {
                        if (zzfrVar3.zzo().equals(s5.a(str5))) {
                            zzfrVar3.zzi(str5);
                            b().v().a("Renaming ad_impression to _ai");
                            if (Log.isLoggable(b().C(), 5)) {
                                int i20 = 0;
                                while (i20 < zzfrVar3.zza()) {
                                    String str6 = str5;
                                    if ("ad_platform".equals(zzfrVar3.zzn(i20).zzg()) && !zzfrVar3.zzn(i20).zzh().isEmpty() && "admob".equalsIgnoreCase(zzfrVar3.zzn(i20).zzh())) {
                                        b().x().a("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                    i20++;
                                    str5 = str6;
                                }
                            }
                        }
                        str2 = str5;
                        n4 n4Var4 = this.f8697a;
                        R(n4Var4);
                        boolean E = n4Var4.E(r9Var2.f8614a.zzx(), zzfrVar3.zzo());
                        if (E) {
                            z6 = E;
                            l9 = l10;
                        } else {
                            R(this.f8703g);
                            String zzo = zzfrVar3.zzo();
                            t1.e.g(zzo);
                            z6 = E;
                            int hashCode = zzo.hashCode();
                            l9 = l10;
                            if (hashCode == 94660 ? !zzo.equals("_in") : hashCode == 95025 ? !zzo.equals("_ug") : hashCode != 95027 || !zzo.equals("_ui")) {
                                str3 = "_et";
                                i11 = i16;
                                i10 = i18;
                                z6 = false;
                                if (z6) {
                                    ArrayList arrayList = new ArrayList(zzfrVar3.zzp());
                                    int i21 = -1;
                                    int i22 = -1;
                                    for (int i23 = 0; i23 < arrayList.size(); i23++) {
                                        if ("value".equals(((zzfw) arrayList.get(i23)).zzg())) {
                                            i21 = i23;
                                        } else if ("currency".equals(((zzfw) arrayList.get(i23)).zzg())) {
                                            i22 = i23;
                                        }
                                    }
                                    if (i21 != -1) {
                                        if (!((zzfw) arrayList.get(i21)).zzw() && !((zzfw) arrayList.get(i21)).zzu()) {
                                            b().x().a("Value must be specified with a numeric type.");
                                            zzfrVar3.zzh(i21);
                                            H(zzfrVar3, "_c");
                                            G(zzfrVar3, 18, "value");
                                        } else {
                                            if (i22 != -1) {
                                                String zzh = ((zzfw) arrayList.get(i22)).zzh();
                                                if (zzh.length() == 3) {
                                                    int i24 = 0;
                                                    while (i24 < zzh.length()) {
                                                        int codePointAt = zzh.codePointAt(i24);
                                                        if (Character.isLetter(codePointAt)) {
                                                            i24 += Character.charCount(codePointAt);
                                                        }
                                                    }
                                                }
                                            }
                                            b().x().a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                            zzfrVar3.zzh(i21);
                                            H(zzfrVar3, "_c");
                                            G(zzfrVar3, 19, "currency");
                                            break;
                                        }
                                    }
                                    if ("_e".equals(zzfrVar3.zzo())) {
                                        R(this.f8703g);
                                        if (x9.n((zzfs) zzfrVar3.zzaE(), "_fr") == null) {
                                            if (zzfrVar5 != null && Math.abs(zzfrVar5.zzc() - zzfrVar3.zzc()) <= 1000) {
                                                zzfr zzfrVar6 = (zzfr) zzfrVar5.clone();
                                                if (P(zzfrVar3, zzfrVar6)) {
                                                    zzgbVar3.zzS(i15, zzfrVar6);
                                                    i18 = i10;
                                                    zzfrVar = null;
                                                    zzfrVar2 = null;
                                                }
                                            }
                                            zzfrVar = zzfrVar3;
                                            i18 = i6;
                                            zzfrVar2 = zzfrVar5;
                                        }
                                        i18 = i10;
                                        zzfrVar = zzfrVar4;
                                        zzfrVar2 = zzfrVar5;
                                    } else {
                                        if ("_vs".equals(zzfrVar3.zzo())) {
                                            R(this.f8703g);
                                            if (x9.n((zzfs) zzfrVar3.zzaE(), str3) == null) {
                                                if (zzfrVar4 == null || Math.abs(zzfrVar4.zzc() - zzfrVar3.zzc()) > 1000) {
                                                    zzfrVar2 = zzfrVar3;
                                                    i18 = i10;
                                                    i15 = i6;
                                                    zzfrVar = zzfrVar4;
                                                } else {
                                                    zzfr zzfrVar7 = (zzfr) zzfrVar4.clone();
                                                    if (P(zzfrVar7, zzfrVar3)) {
                                                        i12 = i10;
                                                        zzgbVar3.zzS(i12, zzfrVar7);
                                                        zzfrVar = null;
                                                        zzfrVar2 = null;
                                                    } else {
                                                        i12 = i10;
                                                        zzfrVar2 = zzfrVar3;
                                                        i15 = i6;
                                                        zzfrVar = zzfrVar4;
                                                    }
                                                    i18 = i12;
                                                }
                                            }
                                        }
                                        i18 = i10;
                                        zzfrVar = zzfrVar4;
                                        zzfrVar2 = zzfrVar5;
                                    }
                                    i13 = i11;
                                    r9Var2.f8616c.set(i13, (zzfs) zzfrVar3.zzaE());
                                    i17 = i6 + 1;
                                    zzgbVar3.zzk(zzfrVar3);
                                }
                                if ("_e".equals(zzfrVar3.zzo())) {
                                }
                                i13 = i11;
                                r9Var2.f8616c.set(i13, (zzfs) zzfrVar3.zzaE());
                                i17 = i6 + 1;
                                zzgbVar3.zzk(zzfrVar3);
                            }
                        }
                        int i25 = 0;
                        boolean z8 = false;
                        boolean z9 = false;
                        while (true) {
                            z7 = z8;
                            if (i25 >= zzfrVar3.zza()) {
                                break;
                            }
                            if ("_c".equals(zzfrVar3.zzn(i25).zzg())) {
                                zzfv zzfvVar = (zzfv) zzfrVar3.zzn(i25).zzby();
                                i14 = i18;
                                zzfvVar.zzi(1L);
                                zzfrVar3.zzk(i25, (zzfw) zzfvVar.zzaE());
                                z9 = true;
                            } else {
                                i14 = i18;
                                if ("_r".equals(zzfrVar3.zzn(i25).zzg())) {
                                    zzfv zzfvVar2 = (zzfv) zzfrVar3.zzn(i25).zzby();
                                    zzfvVar2.zzi(1L);
                                    zzfrVar3.zzk(i25, (zzfw) zzfvVar2.zzaE());
                                    z8 = true;
                                    i25++;
                                    i18 = i14;
                                }
                            }
                            z8 = z7;
                            i25++;
                            i18 = i14;
                        }
                        i10 = i18;
                        if (z9 || !z6) {
                            str4 = "_et";
                            i11 = i16;
                        } else {
                            i11 = i16;
                            b().v().b("Marking event as conversion", this.f8708l.D().d(zzfrVar3.zzo()));
                            zzfv zze = zzfw.zze();
                            zze.zzj("_c");
                            str4 = "_et";
                            zze.zzi(1L);
                            zzfrVar3.zze(zze);
                        }
                        if (!z7) {
                            b().v().b("Marking event as real-time", this.f8708l.D().d(zzfrVar3.zzo()));
                            zzfv zze2 = zzfw.zze();
                            zze2.zzj("_r");
                            zze2.zzi(1L);
                            zzfrVar3.zze(zze2);
                        }
                        l lVar4 = this.f8699c;
                        R(lVar4);
                        str3 = str4;
                        if (lVar4.T(F(), r9Var2.f8614a.zzx(), false, false, false, false, true).f8344e > U().o(r9Var2.f8614a.zzx(), b3.f8092p)) {
                            H(zzfrVar3, "_r");
                        } else {
                            i19 = 1;
                        }
                        if (ba.X(zzfrVar3.zzo()) && z6) {
                            l lVar5 = this.f8699c;
                            R(lVar5);
                            if (lVar5.T(F(), r9Var2.f8614a.zzx(), false, false, true, false, false).f8342c > U().o(r9Var2.f8614a.zzx(), b3.f8090o)) {
                                b().w().b("Too many conversions. Not logging as conversion. appId", m3.z(r9Var2.f8614a.zzx()));
                                zzfv zzfvVar3 = null;
                                boolean z10 = false;
                                int i26 = -1;
                                for (int i27 = 0; i27 < zzfrVar3.zza(); i27++) {
                                    zzfw zzn = zzfrVar3.zzn(i27);
                                    if ("_c".equals(zzn.zzg())) {
                                        zzfvVar3 = (zzfv) zzn.zzby();
                                        i26 = i27;
                                    } else if ("_err".equals(zzn.zzg())) {
                                        z10 = true;
                                    }
                                }
                                if (z10) {
                                    if (zzfvVar3 != null) {
                                        zzfrVar3.zzh(i26);
                                    } else {
                                        zzfvVar3 = null;
                                    }
                                }
                                if (zzfvVar3 != null) {
                                    zzfv zzfvVar4 = (zzfv) zzfvVar3.clone();
                                    zzfvVar4.zzj("_err");
                                    zzfvVar4.zzi(10L);
                                    zzfrVar3.zzk(i26, (zzfw) zzfvVar4.zzaE());
                                } else {
                                    b().r().b("Did not find conversion parameter. appId", m3.z(r9Var2.f8614a.zzx()));
                                }
                            }
                        }
                        if (z6) {
                        }
                        if ("_e".equals(zzfrVar3.zzo())) {
                        }
                        i13 = i11;
                        r9Var2.f8616c.set(i13, (zzfs) zzfrVar3.zzaE());
                        i17 = i6 + 1;
                        zzgbVar3.zzk(zzfrVar3);
                    }
                    i16 = i13 + 1;
                    str5 = str2;
                    l10 = l9;
                }
                Long l11 = l10;
                long j10 = 0;
                long j11 = 0;
                int i28 = i6;
                int i29 = 0;
                while (i29 < i28) {
                    zzfs zze3 = zzgbVar3.zze(i29);
                    if ("_e".equals(zze3.zzh())) {
                        R(this.f8703g);
                        if (x9.n(zze3, "_fr") != null) {
                            zzgbVar3.zzA(i29);
                            i28--;
                            i29--;
                            i29++;
                        }
                    }
                    R(this.f8703g);
                    zzfw n6 = x9.n(zze3, "_et");
                    if (n6 != null) {
                        Long valueOf = n6.zzw() ? Long.valueOf(n6.zzd()) : null;
                        if (valueOf != null && valueOf.longValue() > 0) {
                            j11 += valueOf.longValue();
                        }
                    }
                    i29++;
                }
                L(zzgbVar3, j11, false);
                Iterator it = zzgbVar3.zzas().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if ("_s".equals(((zzfs) it.next()).zzh())) {
                        l lVar6 = this.f8699c;
                        R(lVar6);
                        lVar6.m(zzgbVar3.zzap(), "_se");
                        break;
                    }
                }
                if (x9.w(zzgbVar3, "_sid") >= 0) {
                    L(zzgbVar3, j11, true);
                } else {
                    int w6 = x9.w(zzgbVar3, "_se");
                    if (w6 >= 0) {
                        zzgbVar3.zzB(w6);
                        b().r().b("Session engagement user property is in the bundle without session ID. appId", m3.z(r9Var2.f8614a.zzx()));
                    }
                }
                x9 x9Var = this.f8703g;
                R(x9Var);
                x9Var.f8546a.b().v().a("Checking account type status for ad personalization signals");
                n4 n4Var5 = x9Var.f8317b.f8697a;
                R(n4Var5);
                if (n4Var5.B(zzgbVar3.zzap())) {
                    l lVar7 = x9Var.f8317b.f8699c;
                    R(lVar7);
                    v5 R = lVar7.R(zzgbVar3.zzap());
                    if (R != null && R.I() && x9Var.f8546a.A().s()) {
                        x9Var.f8546a.b().q().a("Turning off ad personalization due to account type");
                        zzgk zzd = zzgl.zzd();
                        zzd.zzf("_npa");
                        zzd.zzg(x9Var.f8546a.A().o());
                        zzd.zze(1L);
                        zzgl zzglVar = (zzgl) zzd.zzaE();
                        int i30 = 0;
                        while (true) {
                            if (i30 < zzgbVar3.zzb()) {
                                if ("_npa".equals(zzgbVar3.zzao(i30).zzf())) {
                                    zzgbVar3.zzam(i30, zzglVar);
                                    break;
                                }
                                i30++;
                            } else {
                                zzgbVar3.zzm(zzglVar);
                                break;
                            }
                        }
                    }
                }
                zzgbVar3.zzai(Long.MAX_VALUE);
                zzgbVar3.zzQ(Long.MIN_VALUE);
                for (int i31 = 0; i31 < zzgbVar3.zza(); i31++) {
                    zzfs zze4 = zzgbVar3.zze(i31);
                    if (zze4.zzd() < zzgbVar3.zzd()) {
                        zzgbVar3.zzai(zze4.zzd());
                    }
                    if (zze4.zzd() > zzgbVar3.zzc()) {
                        zzgbVar3.zzQ(zze4.zzd());
                    }
                }
                zzgbVar3.zzz();
                zzgbVar3.zzo();
                b bVar = this.f8702f;
                R(bVar);
                zzgbVar3.zzf(bVar.m(zzgbVar3.zzap(), zzgbVar3.zzas(), zzgbVar3.zzat(), Long.valueOf(zzgbVar3.zzd()), Long.valueOf(zzgbVar3.zzc())));
                if (U().F(r9Var2.f8614a.zzx())) {
                    HashMap hashMap = new HashMap();
                    ArrayList arrayList2 = new ArrayList();
                    SecureRandom u6 = h0().u();
                    int i32 = 0;
                    while (i32 < zzgbVar3.zza()) {
                        zzfr zzfrVar8 = (zzfr) zzgbVar3.zze(i32).zzby();
                        if (zzfrVar8.zzo().equals("_ep")) {
                            R(this.f8703g);
                            String str7 = (String) x9.o((zzfs) zzfrVar8.zzaE(), "_en");
                            r rVar = (r) hashMap.get(str7);
                            if (rVar == null) {
                                l lVar8 = this.f8699c;
                                R(lVar8);
                                rVar = lVar8.V(r9Var2.f8614a.zzx(), (String) t1.e.m(str7));
                                if (rVar != null) {
                                    hashMap.put(str7, rVar);
                                }
                            }
                            if (rVar == null || rVar.f8595i != null) {
                                l6 = l11;
                            } else {
                                Long l12 = rVar.f8596j;
                                if (l12 != null && l12.longValue() > 1) {
                                    R(this.f8703g);
                                    x9.P(zzfrVar8, "_sr", rVar.f8596j);
                                }
                                Boolean bool = rVar.f8597k;
                                if (bool == null || !bool.booleanValue()) {
                                    l6 = l11;
                                } else {
                                    R(this.f8703g);
                                    l6 = l11;
                                    x9.P(zzfrVar8, "_efs", l6);
                                }
                                arrayList2.add((zzfs) zzfrVar8.zzaE());
                            }
                            zzgbVar3.zzS(i32, zzfrVar8);
                            j8 = j10;
                        } else {
                            l6 = l11;
                            n4 n4Var6 = this.f8697a;
                            R(n4Var6);
                            String zzx = r9Var2.f8614a.zzx();
                            String e6 = n4Var6.e(zzx, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(e6)) {
                                j8 = j10;
                            } else {
                                try {
                                    parseLong = Long.parseLong(e6);
                                    j8 = j10;
                                } catch (NumberFormatException e7) {
                                    j8 = j10;
                                    n4Var6.f8546a.b().w().c("Unable to parse timezone offset. appId", m3.z(zzx), e7);
                                }
                                long s03 = h0().s0(zzfrVar8.zzc(), parseLong);
                                zzfs zzfsVar = (zzfs) zzfrVar8.zzaE();
                                if (!TextUtils.isEmpty("_dbg")) {
                                    for (zzfw zzfwVar : zzfsVar.zzi()) {
                                        j9 = parseLong;
                                        if (!"_dbg".equals(zzfwVar.zzg())) {
                                            parseLong = j9;
                                        } else if (l6.equals(Long.valueOf(zzfwVar.zzd()))) {
                                            i7 = 1;
                                            if (i7 > 0) {
                                            }
                                        } else {
                                            n4 n4Var7 = this.f8697a;
                                            R(n4Var7);
                                            i7 = n4Var7.r(r9Var2.f8614a.zzx(), zzfrVar8.zzo());
                                            if (i7 > 0) {
                                                b().w().c("Sample rate must be positive. event, rate", zzfrVar8.zzo(), Integer.valueOf(i7));
                                                arrayList2.add((zzfs) zzfrVar8.zzaE());
                                                zzgbVar3.zzS(i32, zzfrVar8);
                                            } else {
                                                r rVar2 = (r) hashMap.get(zzfrVar8.zzo());
                                                if (rVar2 == null) {
                                                    l lVar9 = this.f8699c;
                                                    R(lVar9);
                                                    rVar2 = lVar9.V(r9Var2.f8614a.zzx(), zzfrVar8.zzo());
                                                    if (rVar2 == null) {
                                                        l7 = l6;
                                                        b().w().c("Event being bundled has no eventAggregate. appId, eventName", r9Var2.f8614a.zzx(), zzfrVar8.zzo());
                                                        rVar2 = new r(r9Var2.f8614a.zzx(), zzfrVar8.zzo(), 1L, 1L, 1L, zzfrVar8.zzc(), 0L, null, null, null, null);
                                                        R(this.f8703g);
                                                        Long l13 = (Long) x9.o((zzfs) zzfrVar8.zzaE(), "_eid");
                                                        boolean z11 = l13 == null;
                                                        if (i7 != 1) {
                                                            arrayList2.add((zzfs) zzfrVar8.zzaE());
                                                            if (z11 && (rVar2.f8595i != null || rVar2.f8596j != null || rVar2.f8597k != null)) {
                                                                hashMap.put(zzfrVar8.zzo(), rVar2.a(null, null, null));
                                                            }
                                                            zzgbVar3.zzS(i32, zzfrVar8);
                                                            zzgbVar2 = zzgbVar3;
                                                            i9 = i32;
                                                            r9Var = r9Var2;
                                                            l6 = l7;
                                                        } else {
                                                            if (u6.nextInt(i7) == 0) {
                                                                R(this.f8703g);
                                                                boolean z12 = z11;
                                                                Long valueOf2 = Long.valueOf(i7);
                                                                x9.P(zzfrVar8, "_sr", valueOf2);
                                                                arrayList2.add((zzfs) zzfrVar8.zzaE());
                                                                if (z12) {
                                                                    rVar2 = rVar2.a(null, valueOf2, null);
                                                                }
                                                                hashMap.put(zzfrVar8.zzo(), rVar2.b(zzfrVar8.zzc(), s03));
                                                                zzgbVar2 = zzgbVar3;
                                                                i9 = i32;
                                                                r9Var = r9Var2;
                                                                l6 = l7;
                                                            } else {
                                                                boolean z13 = z11;
                                                                Long l14 = rVar2.f8594h;
                                                                if (l14 != null) {
                                                                    i8 = i32;
                                                                    l8 = l13;
                                                                    r9Var = r9Var2;
                                                                    zzgbVar2 = zzgbVar3;
                                                                    s02 = l14.longValue();
                                                                } else {
                                                                    zzgbVar2 = zzgbVar3;
                                                                    i8 = i32;
                                                                    l8 = l13;
                                                                    r9Var = r9Var2;
                                                                    s02 = h0().s0(zzfrVar8.zzb(), j9);
                                                                }
                                                                if (s02 != s03) {
                                                                    R(this.f8703g);
                                                                    l6 = l7;
                                                                    x9.P(zzfrVar8, "_efs", l6);
                                                                    R(this.f8703g);
                                                                    Long valueOf3 = Long.valueOf(i7);
                                                                    x9.P(zzfrVar8, "_sr", valueOf3);
                                                                    arrayList2.add((zzfs) zzfrVar8.zzaE());
                                                                    if (z13) {
                                                                        rVar2 = rVar2.a(null, valueOf3, Boolean.TRUE);
                                                                    }
                                                                    hashMap.put(zzfrVar8.zzo(), rVar2.b(zzfrVar8.zzc(), s03));
                                                                } else {
                                                                    l6 = l7;
                                                                    if (z13) {
                                                                        hashMap.put(zzfrVar8.zzo(), rVar2.a(l8, null, null));
                                                                    }
                                                                }
                                                                i9 = i8;
                                                            }
                                                            zzgbVar2.zzS(i9, zzfrVar8);
                                                        }
                                                        i32 = i9 + 1;
                                                        l11 = l6;
                                                        zzgbVar3 = zzgbVar2;
                                                        j10 = j8;
                                                        r9Var2 = r9Var;
                                                    }
                                                }
                                                l7 = l6;
                                                R(this.f8703g);
                                                Long l132 = (Long) x9.o((zzfs) zzfrVar8.zzaE(), "_eid");
                                                if (l132 == null) {
                                                }
                                                if (i7 != 1) {
                                                }
                                                i32 = i9 + 1;
                                                l11 = l6;
                                                zzgbVar3 = zzgbVar2;
                                                j10 = j8;
                                                r9Var2 = r9Var;
                                            }
                                        }
                                    }
                                }
                                j9 = parseLong;
                                n4 n4Var72 = this.f8697a;
                                R(n4Var72);
                                i7 = n4Var72.r(r9Var2.f8614a.zzx(), zzfrVar8.zzo());
                                if (i7 > 0) {
                                }
                            }
                            parseLong = j8;
                            long s032 = h0().s0(zzfrVar8.zzc(), parseLong);
                            zzfs zzfsVar2 = (zzfs) zzfrVar8.zzaE();
                            if (!TextUtils.isEmpty("_dbg")) {
                            }
                            j9 = parseLong;
                            n4 n4Var722 = this.f8697a;
                            R(n4Var722);
                            i7 = n4Var722.r(r9Var2.f8614a.zzx(), zzfrVar8.zzo());
                            if (i7 > 0) {
                            }
                        }
                        zzgbVar2 = zzgbVar3;
                        i9 = i32;
                        r9Var = r9Var2;
                        i32 = i9 + 1;
                        l11 = l6;
                        zzgbVar3 = zzgbVar2;
                        j10 = j8;
                        r9Var2 = r9Var;
                    }
                    j7 = j10;
                    zzgbVar = zzgbVar3;
                    r9 r9Var3 = r9Var2;
                    if (arrayList2.size() < zzgbVar.zza()) {
                        zzgbVar.zzr();
                        zzgbVar.zzg(arrayList2);
                    }
                    for (Map.Entry entry : hashMap.entrySet()) {
                        l lVar10 = this.f8699c;
                        R(lVar10);
                        lVar10.q((r) entry.getValue());
                    }
                    r9Var2 = r9Var3;
                } else {
                    j7 = 0;
                    zzgbVar = zzgbVar3;
                }
                String zzx2 = r9Var2.f8614a.zzx();
                l lVar11 = this.f8699c;
                R(lVar11);
                v5 R2 = lVar11.R(zzx2);
                if (R2 == null) {
                    b().r().b("Bundling raw events w/o app info. appId", m3.z(r9Var2.f8614a.zzx()));
                } else if (zzgbVar.zza() > 0) {
                    long X = R2.X();
                    if (X != j7) {
                        zzgbVar.zzab(X);
                    } else {
                        zzgbVar.zzv();
                    }
                    long Z = R2.Z();
                    if (Z != j7) {
                        X = Z;
                    }
                    if (X != j7) {
                        zzgbVar.zzac(X);
                    } else {
                        zzgbVar.zzw();
                    }
                    R2.e();
                    zzgbVar.zzI((int) R2.Y());
                    R2.C(zzgbVar.zzd());
                    R2.z(zzgbVar.zzc());
                    String c02 = R2.c0();
                    if (c02 != null) {
                        zzgbVar.zzW(c02);
                    } else {
                        zzgbVar.zzs();
                    }
                    l lVar12 = this.f8699c;
                    R(lVar12);
                    lVar12.p(R2);
                }
                if (zzgbVar.zza() > 0) {
                    this.f8708l.d();
                    n4 n4Var8 = this.f8697a;
                    R(n4Var8);
                    zzfe t6 = n4Var8.t(r9Var2.f8614a.zzx());
                    try {
                        try {
                            if (t6 != null && t6.zzs()) {
                                zzgbVar.zzK(t6.zzc());
                                lVar = this.f8699c;
                                R(lVar);
                                zzgcVar = (zzgc) zzgbVar.zzaE();
                                lVar.h();
                                lVar.i();
                                t1.e.m(zzgcVar);
                                t1.e.g(zzgcVar.zzx());
                                t1.e.q(zzgcVar.zzbe());
                                lVar.h0();
                                a7 = lVar.f8546a.c().a();
                                zzk = zzgcVar.zzk();
                                lVar.f8546a.z();
                                if (zzk >= a7 - f.i()) {
                                    long zzk2 = zzgcVar.zzk();
                                    lVar.f8546a.z();
                                }
                                lVar.f8546a.b().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", m3.z(zzgcVar.zzx()), Long.valueOf(a7), Long.valueOf(zzgcVar.zzk()));
                                byte[] zzbv = zzgcVar.zzbv();
                                x9 x9Var2 = lVar.f8317b.f8703g;
                                R(x9Var2);
                                byte[] O = x9Var2.O(zzbv);
                                lVar.f8546a.b().v().b("Saving bundle, size", Integer.valueOf(O.length));
                                contentValues = new ContentValues();
                                contentValues.put(OSOutcomeConstants.APP_ID, zzgcVar.zzx());
                                contentValues.put("bundle_end_timestamp", Long.valueOf(zzgcVar.zzk()));
                                contentValues.put("data", O);
                                contentValues.put("has_realtime", Integer.valueOf(i19));
                                if (zzgcVar.zzbk()) {
                                    contentValues.put("retry_count", Integer.valueOf(zzgcVar.zze()));
                                }
                                if (lVar.P().insert("queue", null, contentValues) == -1) {
                                    lVar.f8546a.b().r().b("Failed to insert bundle (got -1). appId", m3.z(zzgcVar.zzx()));
                                }
                            }
                            if (lVar.P().insert("queue", null, contentValues) == -1) {
                            }
                        } catch (SQLiteException e8) {
                            lVar.f8546a.b().r().c("Error storing bundle. appId", m3.z(zzgcVar.zzx()), e8);
                        }
                        x9 x9Var22 = lVar.f8317b.f8703g;
                        R(x9Var22);
                        byte[] O2 = x9Var22.O(zzbv);
                        lVar.f8546a.b().v().b("Saving bundle, size", Integer.valueOf(O2.length));
                        contentValues = new ContentValues();
                        contentValues.put(OSOutcomeConstants.APP_ID, zzgcVar.zzx());
                        contentValues.put("bundle_end_timestamp", Long.valueOf(zzgcVar.zzk()));
                        contentValues.put("data", O2);
                        contentValues.put("has_realtime", Integer.valueOf(i19));
                        if (zzgcVar.zzbk()) {
                        }
                    } catch (IOException e9) {
                        lVar.f8546a.b().r().c("Data loss. Failed to serialize bundle. appId", m3.z(zzgcVar.zzx()), e9);
                    }
                    if (r9Var2.f8614a.zzF().isEmpty()) {
                        zzgbVar.zzK(-1L);
                    } else {
                        b().w().b("Did not find measurement config or missing version info. appId", m3.z(r9Var2.f8614a.zzx()));
                    }
                    lVar = this.f8699c;
                    R(lVar);
                    zzgcVar = (zzgc) zzgbVar.zzaE();
                    lVar.h();
                    lVar.i();
                    t1.e.m(zzgcVar);
                    t1.e.g(zzgcVar.zzx());
                    t1.e.q(zzgcVar.zzbe());
                    lVar.h0();
                    a7 = lVar.f8546a.c().a();
                    zzk = zzgcVar.zzk();
                    lVar.f8546a.z();
                    if (zzk >= a7 - f.i()) {
                    }
                    lVar.f8546a.b().w().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", m3.z(zzgcVar.zzx()), Long.valueOf(a7), Long.valueOf(zzgcVar.zzk()));
                    byte[] zzbv2 = zzgcVar.zzbv();
                }
                l lVar13 = this.f8699c;
                R(lVar13);
                List list2 = r9Var2.f8615b;
                t1.e.m(list2);
                lVar13.h();
                lVar13.i();
                StringBuilder sb = new StringBuilder("rowid in (");
                for (int i33 = 0; i33 < list2.size(); i33++) {
                    if (i33 != 0) {
                        sb.append(",");
                    }
                    sb.append(((Long) list2.get(i33)).longValue());
                }
                sb.append(")");
                int delete = lVar13.P().delete("raw_events", sb.toString(), null);
                if (delete != list2.size()) {
                    lVar13.f8546a.b().r().c("Deleted fewer rows from raw events table than expected", Integer.valueOf(delete), Integer.valueOf(list2.size()));
                }
                l lVar14 = this.f8699c;
                R(lVar14);
                try {
                    lVar14.P().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{zzx2, zzx2});
                } catch (SQLiteException e10) {
                    lVar14.f8546a.b().r().c("Failed to remove unused event metadata. appId", m3.z(zzx2), e10);
                }
                l lVar15 = this.f8699c;
                R(lVar15);
                lVar15.o();
                l lVar16 = this.f8699c;
                R(lVar16);
                lVar16.f0();
                return true;
            }
            l lVar17 = this.f8699c;
            R(lVar17);
            lVar17.o();
            l lVar18 = this.f8699c;
            R(lVar18);
            lVar18.f0();
            return false;
        } catch (Throwable th) {
            l lVar19 = this.f8699c;
            R(lVar19);
            lVar19.f0();
            throw th;
        }
    }

    private final boolean O() {
        a().h();
        g();
        l lVar = this.f8699c;
        R(lVar);
        if (!lVar.r()) {
            l lVar2 = this.f8699c;
            R(lVar2);
            if (TextUtils.isEmpty(lVar2.Z())) {
                return false;
            }
            return true;
        }
        return true;
    }

    private final boolean P(zzfr zzfrVar, zzfr zzfrVar2) {
        String zzh;
        t1.e.a("_e".equals(zzfrVar.zzo()));
        R(this.f8703g);
        zzfw n6 = x9.n((zzfs) zzfrVar.zzaE(), "_sc");
        String str = null;
        if (n6 == null) {
            zzh = null;
        } else {
            zzh = n6.zzh();
        }
        R(this.f8703g);
        zzfw n7 = x9.n((zzfs) zzfrVar2.zzaE(), "_pc");
        if (n7 != null) {
            str = n7.zzh();
        }
        if (str != null && str.equals(zzh)) {
            t1.e.a("_e".equals(zzfrVar.zzo()));
            R(this.f8703g);
            zzfw n8 = x9.n((zzfs) zzfrVar.zzaE(), "_et");
            if (n8 != null && n8.zzw() && n8.zzd() > 0) {
                long zzd = n8.zzd();
                R(this.f8703g);
                zzfw n9 = x9.n((zzfs) zzfrVar2.zzaE(), "_et");
                if (n9 != null && n9.zzd() > 0) {
                    zzd += n9.zzd();
                }
                R(this.f8703g);
                x9.P(zzfrVar2, "_et", Long.valueOf(zzd));
                R(this.f8703g);
                x9.P(zzfrVar, "_fr", 1L);
                return true;
            }
            return true;
        }
        return false;
    }

    private static final boolean Q(zzq zzqVar) {
        if (TextUtils.isEmpty(zzqVar.f8912e) && TextUtils.isEmpty(zzqVar.f8927t)) {
            return false;
        }
        return true;
    }

    private static final i9 R(i9 i9Var) {
        if (i9Var != null) {
            if (i9Var.k()) {
                return i9Var;
            }
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(i9Var.getClass())));
        }
        throw new IllegalStateException("Upload Component not created");
    }

    public static u9 f0(Context context) {
        t1.e.m(context);
        t1.e.m(context.getApplicationContext());
        if (F == null) {
            synchronized (u9.class) {
                try {
                    if (F == null) {
                        F = new u9((w9) t1.e.m(new w9(context)), null);
                    }
                } finally {
                }
            }
        }
        return F;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* bridge */ /* synthetic */ void k0(u9 u9Var, w9 w9Var) {
        u9Var.a().h();
        u9Var.f8707k = new e4(u9Var);
        l lVar = new l(u9Var);
        lVar.j();
        u9Var.f8699c = lVar;
        u9Var.U().z((zzaf) t1.e.m(u9Var.f8697a));
        p8 p8Var = new p8(u9Var);
        p8Var.j();
        u9Var.f8705i = p8Var;
        b bVar = new b(u9Var);
        bVar.j();
        u9Var.f8702f = bVar;
        d7 d7Var = new d7(u9Var);
        d7Var.j();
        u9Var.f8704h = d7Var;
        g9 g9Var = new g9(u9Var);
        g9Var.j();
        u9Var.f8701e = g9Var;
        u9Var.f8700d = new t3(u9Var);
        if (u9Var.f8713q != u9Var.f8714r) {
            u9Var.b().r().c("Not all upload components initialized", Integer.valueOf(u9Var.f8713q), Integer.valueOf(u9Var.f8714r));
        }
        u9Var.f8709m = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void A(String str, h hVar) {
        a().h();
        g();
        this.A.put(str, hVar);
        l lVar = this.f8699c;
        R(lVar);
        t1.e.m(str);
        t1.e.m(hVar);
        lVar.h();
        lVar.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put(OSOutcomeConstants.APP_ID, str);
        contentValues.put("consent_state", hVar.h());
        try {
            if (lVar.P().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                lVar.f8546a.b().r().b("Failed to insert/update consent setting (got -1). appId", m3.z(str));
            }
        } catch (SQLiteException e6) {
            lVar.f8546a.b().r().c("Error storing consent setting. appId, error", m3.z(str), e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void B(zzlc zzlcVar, zzq zzqVar) {
        long j6;
        a().h();
        g();
        if (Q(zzqVar)) {
            if (!zzqVar.f8918k) {
                S(zzqVar);
                return;
            }
            int n02 = h0().n0(zzlcVar.f8905e);
            int i6 = 0;
            if (n02 != 0) {
                ba h02 = h0();
                String str = zzlcVar.f8905e;
                U();
                String r6 = h02.r(str, 24, true);
                String str2 = zzlcVar.f8905e;
                if (str2 != null) {
                    i6 = str2.length();
                }
                h0().B(this.E, zzqVar.f8911b, n02, "_ev", r6, i6);
                return;
            }
            int j02 = h0().j0(zzlcVar.f8905e, zzlcVar.t0());
            if (j02 != 0) {
                ba h03 = h0();
                String str3 = zzlcVar.f8905e;
                U();
                String r7 = h03.r(str3, 24, true);
                Object t02 = zzlcVar.t0();
                if (t02 != null && ((t02 instanceof String) || (t02 instanceof CharSequence))) {
                    i6 = t02.toString().length();
                }
                h0().B(this.E, zzqVar.f8911b, j02, "_ev", r7, i6);
                return;
            }
            Object p6 = h0().p(zzlcVar.f8905e, zzlcVar.t0());
            if (p6 == null) {
                return;
            }
            if ("_sid".equals(zzlcVar.f8905e)) {
                long j7 = zzlcVar.f8906f;
                String str4 = zzlcVar.f8909i;
                String str5 = (String) t1.e.m(zzqVar.f8911b);
                l lVar = this.f8699c;
                R(lVar);
                z9 X = lVar.X(str5, "_sno");
                if (X != null) {
                    Object obj = X.f8887e;
                    if (obj instanceof Long) {
                        j6 = ((Long) obj).longValue();
                        B(new zzlc("_sno", j7, Long.valueOf(j6 + 1), str4), zzqVar);
                    }
                }
                if (X != null) {
                    b().w().b("Retrieved last session number from database does not contain a valid (long) value", X.f8887e);
                }
                l lVar2 = this.f8699c;
                R(lVar2);
                r V = lVar2.V(str5, "_s");
                if (V != null) {
                    j6 = V.f8589c;
                    b().v().b("Backfill the session number. Last used session number", Long.valueOf(j6));
                } else {
                    j6 = 0;
                }
                B(new zzlc("_sno", j7, Long.valueOf(j6 + 1), str4), zzqVar);
            }
            z9 z9Var = new z9((String) t1.e.m(zzqVar.f8911b), (String) t1.e.m(zzlcVar.f8909i), zzlcVar.f8905e, zzlcVar.f8906f, p6);
            b().v().c("Setting user property", this.f8708l.D().f(z9Var.f8885c), p6);
            l lVar3 = this.f8699c;
            R(lVar3);
            lVar3.e0();
            try {
                if ("_id".equals(z9Var.f8885c)) {
                    l lVar4 = this.f8699c;
                    R(lVar4);
                    z9 X2 = lVar4.X(zzqVar.f8911b, "_id");
                    if (X2 != null && !z9Var.f8887e.equals(X2.f8887e)) {
                        l lVar5 = this.f8699c;
                        R(lVar5);
                        lVar5.m(zzqVar.f8911b, "_lair");
                    }
                }
                S(zzqVar);
                l lVar6 = this.f8699c;
                R(lVar6);
                boolean x6 = lVar6.x(z9Var);
                l lVar7 = this.f8699c;
                R(lVar7);
                lVar7.o();
                if (!x6) {
                    b().r().c("Too many unique user properties are set. Ignoring user property", this.f8708l.D().f(z9Var.f8885c), z9Var.f8887e);
                    h0().B(this.E, zzqVar.f8911b, 9, null, null, 0);
                }
                l lVar8 = this.f8699c;
                R(lVar8);
                lVar8.f0();
            } catch (Throwable th) {
                l lVar9 = this.f8699c;
                R(lVar9);
                lVar9.f0();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:270:0x058b, code lost:
    
        if (r13 == null) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        if (r10 == null) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0573: MOVE (r9 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:1396), block:B:281:0x0573 */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0283 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x028e A[ADDED_TO_REGION, EDGE_INSN: B:191:0x028e->B:189:0x028e BREAK  A[LOOP:4: B:161:0x01b5->B:187:0x0286], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02bf A[Catch: all -> 0x0293, TRY_ENTER, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02c2, B:84:0x02c8, B:86:0x02d4, B:87:0x02d8, B:89:0x02de, B:92:0x02f2, B:95:0x02fb, B:97:0x0301, B:101:0x0326, B:102:0x0316, B:105:0x0320, B:111:0x0329, B:113:0x0344, B:116:0x0354, B:118:0x0379, B:120:0x03b1, B:122:0x03b6, B:124:0x03be, B:125:0x03c1, B:127:0x03c6, B:128:0x03c9, B:130:0x03d5, B:132:0x03eb, B:135:0x03f1, B:137:0x0400, B:138:0x0412, B:140:0x0434, B:142:0x0445, B:144:0x048d, B:146:0x049f, B:147:0x04b4, B:149:0x04bf, B:150:0x04c8, B:152:0x04ad, B:153:0x050c, B:154:0x047a, B:155:0x0484, B:189:0x028e, B:203:0x0522, B:204:0x0525, B:198:0x02bf, B:251:0x0526, B:258:0x058d, B:260:0x0591, B:262:0x0597, B:264:0x05a2, B:266:0x056f, B:277:0x05ad, B:278:0x05b0), top: B:2:0x0010, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0522 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02c2, B:84:0x02c8, B:86:0x02d4, B:87:0x02d8, B:89:0x02de, B:92:0x02f2, B:95:0x02fb, B:97:0x0301, B:101:0x0326, B:102:0x0316, B:105:0x0320, B:111:0x0329, B:113:0x0344, B:116:0x0354, B:118:0x0379, B:120:0x03b1, B:122:0x03b6, B:124:0x03be, B:125:0x03c1, B:127:0x03c6, B:128:0x03c9, B:130:0x03d5, B:132:0x03eb, B:135:0x03f1, B:137:0x0400, B:138:0x0412, B:140:0x0434, B:142:0x0445, B:144:0x048d, B:146:0x049f, B:147:0x04b4, B:149:0x04bf, B:150:0x04c8, B:152:0x04ad, B:153:0x050c, B:154:0x047a, B:155:0x0484, B:189:0x028e, B:203:0x0522, B:204:0x0525, B:198:0x02bf, B:251:0x0526, B:258:0x058d, B:260:0x0591, B:262:0x0597, B:264:0x05a2, B:266:0x056f, B:277:0x05ad, B:278:0x05b0), top: B:2:0x0010, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0597 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02c2, B:84:0x02c8, B:86:0x02d4, B:87:0x02d8, B:89:0x02de, B:92:0x02f2, B:95:0x02fb, B:97:0x0301, B:101:0x0326, B:102:0x0316, B:105:0x0320, B:111:0x0329, B:113:0x0344, B:116:0x0354, B:118:0x0379, B:120:0x03b1, B:122:0x03b6, B:124:0x03be, B:125:0x03c1, B:127:0x03c6, B:128:0x03c9, B:130:0x03d5, B:132:0x03eb, B:135:0x03f1, B:137:0x0400, B:138:0x0412, B:140:0x0434, B:142:0x0445, B:144:0x048d, B:146:0x049f, B:147:0x04b4, B:149:0x04bf, B:150:0x04c8, B:152:0x04ad, B:153:0x050c, B:154:0x047a, B:155:0x0484, B:189:0x028e, B:203:0x0522, B:204:0x0525, B:198:0x02bf, B:251:0x0526, B:258:0x058d, B:260:0x0591, B:262:0x0597, B:264:0x05a2, B:266:0x056f, B:277:0x05ad, B:278:0x05b0), top: B:2:0x0010, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0136 A[Catch: all -> 0x0034, TryCatch #7 {all -> 0x0034, blocks: (B:6:0x0021, B:13:0x003e, B:18:0x0056, B:22:0x0067, B:26:0x0082, B:31:0x00b4, B:38:0x00c9, B:44:0x00f7, B:50:0x010c, B:51:0x0131, B:61:0x0136, B:62:0x0139, B:80:0x019c), top: B:4:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02c8 A[Catch: all -> 0x0293, TryCatch #16 {all -> 0x0293, blocks: (B:3:0x0010, B:11:0x0038, B:15:0x004e, B:20:0x005c, B:24:0x0077, B:28:0x0095, B:35:0x00bd, B:39:0x00e0, B:41:0x00f1, B:67:0x013a, B:70:0x0162, B:73:0x016a, B:82:0x02c2, B:84:0x02c8, B:86:0x02d4, B:87:0x02d8, B:89:0x02de, B:92:0x02f2, B:95:0x02fb, B:97:0x0301, B:101:0x0326, B:102:0x0316, B:105:0x0320, B:111:0x0329, B:113:0x0344, B:116:0x0354, B:118:0x0379, B:120:0x03b1, B:122:0x03b6, B:124:0x03be, B:125:0x03c1, B:127:0x03c6, B:128:0x03c9, B:130:0x03d5, B:132:0x03eb, B:135:0x03f1, B:137:0x0400, B:138:0x0412, B:140:0x0434, B:142:0x0445, B:144:0x048d, B:146:0x049f, B:147:0x04b4, B:149:0x04bf, B:150:0x04c8, B:152:0x04ad, B:153:0x050c, B:154:0x047a, B:155:0x0484, B:189:0x028e, B:203:0x0522, B:204:0x0525, B:198:0x02bf, B:251:0x0526, B:258:0x058d, B:260:0x0591, B:262:0x0597, B:264:0x05a2, B:266:0x056f, B:277:0x05ad, B:278:0x05b0), top: B:2:0x0010, inners: #9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        boolean z6;
        Cursor cursor;
        Cursor cursor2;
        l lVar;
        long I;
        Cursor cursor3;
        String str;
        boolean z7;
        boolean z8;
        Cursor cursor4;
        int i6;
        Cursor cursor5;
        List list;
        int i7;
        String str2;
        String str3;
        String str4;
        Cursor cursor6;
        byte[] blob;
        byte[] byteArray;
        Cursor cursor7;
        a().h();
        g();
        int i8 = 1;
        this.f8717u = true;
        int i9 = 0;
        try {
            this.f8708l.d();
            Boolean J = this.f8708l.L().J();
            try {
                if (J == null) {
                    b().w().a("Upload data called on the client side before use of service was decided");
                    this.f8717u = false;
                } else if (J.booleanValue()) {
                    b().r().a("Upload called in the client side when service should be used");
                    this.f8717u = false;
                } else if (this.f8711o > 0) {
                    M();
                    this.f8717u = false;
                } else {
                    a().h();
                    if (this.f8720x != null) {
                        b().v().a("Uploading requested multiple times");
                        this.f8717u = false;
                    } else {
                        r3 r3Var = this.f8698b;
                        R(r3Var);
                        if (!r3Var.m()) {
                            b().v().a("Network not connected, ignoring upload request");
                            M();
                            this.f8717u = false;
                        } else {
                            long a7 = c().a();
                            Cursor cursor8 = null;
                            int o6 = U().o(null, b3.R);
                            U();
                            long I2 = a7 - f.I();
                            for (int i10 = 0; i10 < o6 && N(null, I2); i10++) {
                            }
                            long a8 = this.f8705i.f8556g.a();
                            if (a8 != 0) {
                                b().q().b("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(a7 - a8)));
                            }
                            l lVar2 = this.f8699c;
                            R(lVar2);
                            String Z = lVar2.Z();
                            long j6 = -1;
                            if (!TextUtils.isEmpty(Z)) {
                                if (this.f8722z == -1) {
                                    l lVar3 = this.f8699c;
                                    R(lVar3);
                                    try {
                                        cursor7 = lVar3.P().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                        try {
                                            try {
                                                if (cursor7.moveToFirst()) {
                                                    j6 = cursor7.getLong(0);
                                                }
                                            } catch (SQLiteException e6) {
                                                e = e6;
                                                lVar3.f8546a.b().r().b("Error querying raw events", e);
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor8 = cursor7;
                                            if (cursor8 != null) {
                                                cursor8.close();
                                            }
                                            throw th;
                                        }
                                    } catch (SQLiteException e7) {
                                        e = e7;
                                        cursor7 = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (cursor8 != null) {
                                        }
                                        throw th;
                                    }
                                    cursor7.close();
                                    this.f8722z = j6;
                                }
                                int o7 = U().o(Z, b3.f8076h);
                                int max = Math.max(0, U().o(Z, b3.f8078i));
                                l lVar4 = this.f8699c;
                                R(lVar4);
                                lVar4.h();
                                lVar4.i();
                                if (o7 > 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                t1.e.a(z7);
                                if (max > 0) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                t1.e.a(z8);
                                t1.e.g(Z);
                                try {
                                    Cursor query = lVar4.P().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{Z}, null, null, "rowid", String.valueOf(o7));
                                    try {
                                        try {
                                            if (!query.moveToFirst()) {
                                                list = Collections.EMPTY_LIST;
                                                query.close();
                                                i6 = 1;
                                            } else {
                                                ArrayList arrayList = new ArrayList();
                                                int i11 = 0;
                                                while (true) {
                                                    long j7 = query.getLong(i9);
                                                    try {
                                                        blob = query.getBlob(i8);
                                                        i6 = i8;
                                                    } catch (IOException e8) {
                                                        e = e8;
                                                        i6 = i8;
                                                    }
                                                    try {
                                                        try {
                                                            x9 x9Var = lVar4.f8317b.f8703g;
                                                            R(x9Var);
                                                            try {
                                                                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                                                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                                byte[] bArr = new byte[1024];
                                                                while (true) {
                                                                    int read = gZIPInputStream.read(bArr);
                                                                    if (read <= 0) {
                                                                        break;
                                                                    }
                                                                    cursor6 = query;
                                                                    try {
                                                                        try {
                                                                            byteArrayOutputStream.write(bArr, 0, read);
                                                                            query = cursor6;
                                                                        } catch (IOException e9) {
                                                                            e = e9;
                                                                            try {
                                                                                x9Var.f8546a.b().r().b("Failed to ungzip content", e);
                                                                                throw e;
                                                                                break;
                                                                            } catch (IOException e10) {
                                                                                e = e10;
                                                                                lVar4.f8546a.b().r().c("Failed to unzip queued bundle. appId", m3.z(Z), e);
                                                                                if (!cursor6.moveToNext()) {
                                                                                }
                                                                                cursor6.close();
                                                                                list = arrayList;
                                                                                if (!list.isEmpty()) {
                                                                                }
                                                                                this.f8717u = false;
                                                                                K();
                                                                            }
                                                                        }
                                                                    } catch (SQLiteException e11) {
                                                                        e = e11;
                                                                        cursor5 = cursor6;
                                                                        try {
                                                                            lVar4.f8546a.b().r().c("Error querying bundles. appId", m3.z(Z), e);
                                                                            list = Collections.EMPTY_LIST;
                                                                            if (cursor5 != null) {
                                                                            }
                                                                            if (!list.isEmpty()) {
                                                                            }
                                                                            this.f8717u = false;
                                                                            K();
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            cursor4 = cursor5;
                                                                            if (cursor4 != null) {
                                                                                cursor4.close();
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        cursor4 = cursor6;
                                                                        if (cursor4 != null) {
                                                                        }
                                                                        throw th;
                                                                    }
                                                                }
                                                                gZIPInputStream.close();
                                                                byteArrayInputStream.close();
                                                                byteArray = byteArrayOutputStream.toByteArray();
                                                            } catch (IOException e12) {
                                                                e = e12;
                                                                cursor6 = query;
                                                            }
                                                        } catch (SQLiteException e13) {
                                                            e = e13;
                                                            cursor6 = query;
                                                            cursor5 = cursor6;
                                                            lVar4.f8546a.b().r().c("Error querying bundles. appId", m3.z(Z), e);
                                                            list = Collections.EMPTY_LIST;
                                                            if (cursor5 != null) {
                                                                cursor5.close();
                                                            }
                                                            if (!list.isEmpty()) {
                                                            }
                                                            this.f8717u = false;
                                                            K();
                                                        }
                                                    } catch (IOException e14) {
                                                        e = e14;
                                                        cursor6 = query;
                                                        lVar4.f8546a.b().r().c("Failed to unzip queued bundle. appId", m3.z(Z), e);
                                                        if (!cursor6.moveToNext()) {
                                                            break;
                                                        }
                                                        i8 = i6;
                                                        query = cursor6;
                                                        i9 = 0;
                                                        cursor6.close();
                                                        list = arrayList;
                                                        if (!list.isEmpty()) {
                                                        }
                                                        this.f8717u = false;
                                                        K();
                                                    }
                                                    if (!arrayList.isEmpty() && byteArray.length + i11 > max) {
                                                        cursor6 = query;
                                                        break;
                                                    }
                                                    try {
                                                        zzgb zzgbVar = (zzgb) x9.C(zzgc.zzt(), byteArray);
                                                        if (!query.isNull(2)) {
                                                            zzgbVar.zzaf(query.getInt(2));
                                                        }
                                                        i11 += byteArray.length;
                                                        arrayList.add(Pair.create((zzgc) zzgbVar.zzaE(), Long.valueOf(j7)));
                                                    } catch (IOException e15) {
                                                        lVar4.f8546a.b().r().c("Failed to merge queued bundle. appId", m3.z(Z), e15);
                                                    }
                                                    cursor6 = query;
                                                    if (!cursor6.moveToNext() || i11 > max) {
                                                        break;
                                                        break;
                                                    } else {
                                                        i8 = i6;
                                                        query = cursor6;
                                                        i9 = 0;
                                                    }
                                                }
                                                cursor6.close();
                                                list = arrayList;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            cursor6 = query;
                                        }
                                    } catch (SQLiteException e16) {
                                        e = e16;
                                        i6 = 1;
                                    }
                                } catch (SQLiteException e17) {
                                    e = e17;
                                    i6 = 1;
                                    cursor5 = null;
                                } catch (Throwable th6) {
                                    th = th6;
                                    cursor4 = null;
                                }
                                if (!list.isEmpty()) {
                                    if (V(Z).i(g.AD_STORAGE)) {
                                        Iterator it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                zzgc zzgcVar = (zzgc) ((Pair) it.next()).first;
                                                if (!zzgcVar.zzJ().isEmpty()) {
                                                    str4 = zzgcVar.zzJ();
                                                    break;
                                                }
                                            } else {
                                                str4 = null;
                                                break;
                                            }
                                        }
                                        if (str4 != null) {
                                            int i12 = 0;
                                            while (true) {
                                                if (i12 >= list.size()) {
                                                    break;
                                                }
                                                zzgc zzgcVar2 = (zzgc) ((Pair) list.get(i12)).first;
                                                if (!zzgcVar2.zzJ().isEmpty() && !zzgcVar2.zzJ().equals(str4)) {
                                                    list = list.subList(0, i12);
                                                    break;
                                                }
                                                i12++;
                                            }
                                        }
                                    }
                                    zzfz zza = zzga.zza();
                                    int size = list.size();
                                    ArrayList arrayList2 = new ArrayList(list.size());
                                    if (U().C(Z) && V(Z).i(g.AD_STORAGE)) {
                                        i7 = i6;
                                    } else {
                                        i7 = 0;
                                    }
                                    boolean i13 = V(Z).i(g.AD_STORAGE);
                                    boolean i14 = V(Z).i(g.ANALYTICS_STORAGE);
                                    zzoz.zzc();
                                    boolean B = U().B(null, b3.f8101t0);
                                    for (int i15 = 0; i15 < size; i15++) {
                                        zzgb zzgbVar2 = (zzgb) ((zzgc) ((Pair) list.get(i15)).first).zzby();
                                        arrayList2.add((Long) ((Pair) list.get(i15)).second);
                                        U().q();
                                        zzgbVar2.zzal(73000L);
                                        zzgbVar2.zzak(a7);
                                        this.f8708l.d();
                                        zzgbVar2.zzag(false);
                                        if (i7 == 0) {
                                            zzgbVar2.zzq();
                                        }
                                        if (!i13) {
                                            zzgbVar2.zzx();
                                            zzgbVar2.zzt();
                                        }
                                        if (!i14) {
                                            zzgbVar2.zzn();
                                        }
                                        h(Z, zzgbVar2);
                                        if (!B) {
                                            zzgbVar2.zzy();
                                        }
                                        if (U().B(Z, b3.V)) {
                                            byte[] zzbv = ((zzgc) zzgbVar2.zzaE()).zzbv();
                                            x9 x9Var2 = this.f8703g;
                                            R(x9Var2);
                                            zzgbVar2.zzJ(x9Var2.x(zzbv));
                                        }
                                        zza.zza(zzgbVar2);
                                    }
                                    if (Log.isLoggable(b().C(), 2)) {
                                        x9 x9Var3 = this.f8703g;
                                        R(x9Var3);
                                        str2 = x9Var3.D((zzga) zza.zzaE());
                                    } else {
                                        str2 = null;
                                    }
                                    R(this.f8703g);
                                    byte[] zzbv2 = ((zzga) zza.zzaE()).zzbv();
                                    j9 j9Var = this.f8706j;
                                    zzow.zzc();
                                    if (j9Var.f8546a.z().B(Z, b3.f8093p0)) {
                                        n4 n4Var = j9Var.f8317b.f8697a;
                                        R(n4Var);
                                        String w6 = n4Var.w(Z);
                                        if (!TextUtils.isEmpty(w6)) {
                                            Uri parse = Uri.parse((String) b3.f8096r.a(null));
                                            Uri.Builder buildUpon = parse.buildUpon();
                                            buildUpon.authority(w6 + "." + parse.getAuthority());
                                            str3 = buildUpon.build().toString();
                                        } else {
                                            str3 = (String) b3.f8096r.a(null);
                                        }
                                    } else {
                                        str3 = (String) b3.f8096r.a(null);
                                    }
                                    try {
                                        URL url = new URL(str3);
                                        t1.e.a(!arrayList2.isEmpty());
                                        if (this.f8720x != null) {
                                            b().r().a("Set uploading progress before finishing the previous upload");
                                        } else {
                                            this.f8720x = new ArrayList(arrayList2);
                                        }
                                        this.f8705i.f8557h.b(a7);
                                        String str5 = "?";
                                        if (size > 0) {
                                            str5 = zza.zzb(0).zzx();
                                        }
                                        b().v().d("Uploading data. app, uncompressed size, data", str5, Integer.valueOf(zzbv2.length), str2);
                                        this.f8716t = i6;
                                        r3 r3Var2 = this.f8698b;
                                        R(r3Var2);
                                        l9 l9Var = new l9(this, Z);
                                        r3Var2.h();
                                        r3Var2.i();
                                        t1.e.m(url);
                                        t1.e.m(zzbv2);
                                        t1.e.m(l9Var);
                                        r3Var2.f8546a.a().y(new q3(r3Var2, Z, url, zzbv2, null, l9Var));
                                    } catch (MalformedURLException unused) {
                                        b().r().c("Failed to parse upload URL. Not uploading. appId", m3.z(Z), str3);
                                    }
                                }
                            } else {
                                try {
                                    this.f8722z = -1L;
                                    lVar = this.f8699c;
                                    R(lVar);
                                    U();
                                    I = a7 - f.I();
                                    lVar.h();
                                    lVar.i();
                                } catch (Throwable th7) {
                                    th = th7;
                                    cursor2 = cursor;
                                }
                                try {
                                    cursor3 = lVar.P().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(I)});
                                    try {
                                    } catch (SQLiteException e18) {
                                        e = e18;
                                        lVar.f8546a.b().r().b("Error selecting expired configs", e);
                                    }
                                } catch (SQLiteException e19) {
                                    e = e19;
                                    cursor3 = null;
                                } catch (Throwable th8) {
                                    th = th8;
                                    cursor2 = null;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    throw th;
                                }
                                if (!cursor3.moveToFirst()) {
                                    lVar.f8546a.b().v().a("No expired configs for apps with pending events");
                                    cursor3.close();
                                    str = null;
                                    if (!TextUtils.isEmpty(str)) {
                                        l lVar5 = this.f8699c;
                                        R(lVar5);
                                        v5 R = lVar5.R(str);
                                        if (R != null) {
                                            i(R);
                                        }
                                    }
                                } else {
                                    str = cursor3.getString(0);
                                    cursor3.close();
                                    if (!TextUtils.isEmpty(str)) {
                                    }
                                }
                            }
                            this.f8717u = false;
                        }
                    }
                }
                K();
            } catch (Throwable th9) {
                th = th9;
                z6 = false;
                this.f8717u = z6;
                K();
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
            z6 = false;
            this.f8717u = z6;
            K();
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:273|(2:275|(7:277|278|(1:280)|44|(0)(0)|47|(0)(0)))|281|282|283|284|285|286|278|(0)|44|(0)(0)|47|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(64:(2:56|(5:58|(1:60)|61|62|63))|64|(2:66|(5:68|(1:70)|71|72|73))|74|75|(1:77)|78|(2:80|(1:84))|85|86|87|88|89|90|91|92|(1:94)|95|(2:97|(1:103)(3:100|101|102))(1:238)|104|(1:106)|107|(1:109)|110|(1:112)|113|(1:117)|118|(1:120)|121|(1:123)|124|(1:128)|129|(1:131)|132|(5:136|(4:139|(3:141|142|(2:144|(2:146|148)(1:229))(1:231))(1:235)|230|137)|236|149|(1:151)(27:152|(1:154)|155|(2:159|(2:163|(1:165)))|166|(2:168|(1:170))|171|(3:173|(1:175)|176)|177|(1:181)|182|(1:184)|185|(3:188|189|186)|190|191|192|193|194|(2:195|(2:197|(1:199)(1:214))(3:215|216|(1:221)(1:220)))|201|202|203|(1:205)(2:210|211)|206|207|208))|237|(0)|155|(3:157|159|(3:161|163|(0)))|166|(0)|171|(0)|177|(2:179|181)|182|(0)|185|(1:186)|190|191|192|193|194|(3:195|(0)(0)|214)|201|202|203|(0)(0)|206|207|208) */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x08fa, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x09b1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x09b8, code lost:
    
        r2.f8546a.b().r().c("Error storing raw event. appId", com.google.android.gms.measurement.internal.m3.z(r9.f8560a), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x09ce, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x09e9, code lost:
    
        b().r().c("Data loss. Failed to insert raw event metadata. appId", com.google.android.gms.measurement.internal.m3.z(r10.zzap()), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x026a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x026b, code lost:
    
        r14.f8546a.b().r().c("Error pruning currencies. appId", com.google.android.gms.measurement.internal.m3.z(r12), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05cb A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05d8 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05e5 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0610 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0621 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0660 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x06a4 A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x070c A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x072d A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0752 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x079a A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x07b4 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x081f A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0840 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0860 A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x08f0 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x099b A[Catch: all -> 0x0148, SQLiteException -> 0x09b1, TRY_LEAVE, TryCatch #5 {SQLiteException -> 0x09b1, blocks: (B:203:0x098c, B:205:0x099b), top: B:202:0x098c, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x08fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x057e A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02e9 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02a5 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0341 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04c4 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0507 A[Catch: all -> 0x0148, TryCatch #4 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0341, B:51:0x0346, B:52:0x035d, B:56:0x0370, B:58:0x0389, B:60:0x038f, B:61:0x03a6, B:66:0x03cd, B:70:0x03ee, B:71:0x0405, B:74:0x0416, B:77:0x0433, B:78:0x0447, B:80:0x0451, B:82:0x045e, B:84:0x0464, B:85:0x046d, B:87:0x047b, B:90:0x0493, B:94:0x04c4, B:95:0x04d9, B:97:0x0507, B:100:0x051f, B:103:0x0560, B:104:0x058e, B:106:0x05cb, B:107:0x05d0, B:109:0x05d8, B:110:0x05dd, B:112:0x05e5, B:113:0x05ea, B:115:0x05fa, B:117:0x0602, B:118:0x0607, B:120:0x0610, B:121:0x0614, B:123:0x0621, B:124:0x0626, B:126:0x064d, B:128:0x0655, B:129:0x065a, B:131:0x0660, B:132:0x0663, B:134:0x067b, B:136:0x0684, B:137:0x069e, B:139:0x06a4, B:142:0x06ba, B:144:0x06c6, B:146:0x06d3, B:233:0x06f1, B:149:0x0701, B:154:0x070c, B:155:0x070f, B:157:0x072d, B:159:0x0731, B:161:0x0743, B:163:0x0747, B:165:0x0752, B:166:0x075b, B:168:0x079a, B:170:0x07a4, B:171:0x07a7, B:173:0x07b4, B:175:0x07d4, B:176:0x07e1, B:177:0x0817, B:179:0x081f, B:181:0x0829, B:182:0x0836, B:184:0x0840, B:185:0x084d, B:186:0x085a, B:188:0x0860, B:191:0x0890, B:193:0x08d3, B:194:0x08de, B:195:0x08ea, B:197:0x08f0, B:201:0x093e, B:203:0x098c, B:205:0x099b, B:206:0x09fe, B:211:0x09b5, B:213:0x09b8, B:216:0x08fc, B:218:0x0928, B:224:0x09d1, B:225:0x09e8, B:228:0x09e9, B:238:0x057e, B:241:0x04ab, B:245:0x02e9, B:246:0x02f0, B:248:0x02f6, B:251:0x0302, B:256:0x015f, B:259:0x016b, B:261:0x0182, B:266:0x01a0, B:269:0x01e0, B:271:0x01e6, B:273:0x01f4, B:275:0x0205, B:277:0x0216, B:278:0x029a, B:280:0x02a5, B:282:0x023d, B:284:0x0257, B:286:0x027f, B:289:0x026b, B:290:0x01ae, B:295:0x01d6), top: B:29:0x0122, inners: #1, #5, #6, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void D(zzaw zzawVar, zzq zzqVar) {
        long j6;
        long longValue;
        String str;
        z9 z9Var;
        Object obj;
        l lVar;
        zzau zzauVar;
        long j7;
        long intValue;
        int i6;
        long j8;
        r V;
        q qVar;
        r rVar;
        zzgb zzt;
        long j9;
        long j10;
        Map c7;
        ArrayList arrayList;
        h c8;
        g gVar;
        v5 R;
        List c02;
        int i7;
        l lVar2;
        zzgc zzgcVar;
        l lVar3;
        s sVar;
        int i8;
        ContentValues contentValues;
        Pair n6;
        Object obj2;
        ArrayList arrayList2;
        t1.e.m(zzqVar);
        t1.e.g(zzqVar.f8911b);
        long nanoTime = System.nanoTime();
        a().h();
        g();
        String str2 = zzqVar.f8911b;
        R(this.f8703g);
        if (!x9.m(zzawVar, zzqVar)) {
            return;
        }
        if (zzqVar.f8918k) {
            n4 n4Var = this.f8697a;
            R(n4Var);
            if (n4Var.F(str2, zzawVar.f8900b)) {
                b().w().c("Dropping blocked event. appId", m3.z(str2), this.f8708l.D().d(zzawVar.f8900b));
                n4 n4Var2 = this.f8697a;
                R(n4Var2);
                if (!n4Var2.D(str2)) {
                    n4 n4Var3 = this.f8697a;
                    R(n4Var3);
                    if (!n4Var3.G(str2)) {
                        if ("_err".equals(zzawVar.f8900b)) {
                            return;
                        }
                        h0().B(this.E, str2, 11, "_ev", zzawVar.f8900b, 0);
                        return;
                    }
                }
                l lVar4 = this.f8699c;
                R(lVar4);
                v5 R2 = lVar4.R(str2);
                if (R2 != null) {
                    long abs = Math.abs(c().a() - Math.max(R2.V(), R2.M()));
                    U();
                    if (abs > ((Long) b3.A.a(null)).longValue()) {
                        b().q().a("Fetching config for blocked app");
                        i(R2);
                        return;
                    }
                    return;
                }
                return;
            }
            n3 b7 = n3.b(zzawVar);
            h0().A(b7, U().n(str2));
            zzaw a7 = b7.a();
            if (Log.isLoggable(b().C(), 2)) {
                b().v().b("Logging event", this.f8708l.D().c(a7));
            }
            l lVar5 = this.f8699c;
            R(lVar5);
            lVar5.e0();
            try {
                S(zzqVar);
                boolean z6 = "ecommerce_purchase".equals(a7.f8900b) || "purchase".equals(a7.f8900b) || "refund".equals(a7.f8900b);
                if (!"_iap".equals(a7.f8900b)) {
                    if (z6) {
                        z6 = true;
                    } else {
                        j6 = nanoTime;
                        str = "_err";
                        obj = null;
                        boolean X = ba.X(a7.f8900b);
                        boolean equals = str.equals(a7.f8900b);
                        h0();
                        zzauVar = a7.f8901e;
                        if (zzauVar != null) {
                            j7 = 0;
                        } else {
                            s sVar2 = new s(zzauVar);
                            j7 = 0;
                            while (sVar2.hasNext()) {
                                if (zzauVar.y0(sVar2.next()) instanceof Parcelable[]) {
                                    j7 += ((Parcelable[]) r15).length;
                                }
                            }
                        }
                        long j11 = j7 + 1;
                        l lVar6 = this.f8699c;
                        R(lVar6);
                        String str3 = str2;
                        j U = lVar6.U(F(), str3, j11, true, X, false, equals, false);
                        long j12 = U.f8341b;
                        U();
                        intValue = j12 - ((Integer) b3.f8084l.a(obj)).intValue();
                        if (intValue <= 0) {
                            if (intValue % 1000 == 1) {
                                b().r().c("Data loss. Too many events logged. appId, count", m3.z(str3), Long.valueOf(U.f8341b));
                            }
                            l lVar7 = this.f8699c;
                            R(lVar7);
                            lVar7.o();
                            l lVar8 = this.f8699c;
                            R(lVar8);
                            lVar8.f0();
                            return;
                        }
                        if (X) {
                            long j13 = U.f8340a;
                            U();
                            long intValue2 = j13 - ((Integer) b3.f8088n.a(obj)).intValue();
                            if (intValue2 > 0) {
                                if (intValue2 % 1000 == 1) {
                                    b().r().c("Data loss. Too many public events logged. appId, count", m3.z(str3), Long.valueOf(U.f8340a));
                                }
                                h0().B(this.E, str3, 16, "_ev", a7.f8900b, 0);
                                l lVar9 = this.f8699c;
                                R(lVar9);
                                lVar9.o();
                                l lVar10 = this.f8699c;
                                R(lVar10);
                                lVar10.f0();
                                return;
                            }
                        }
                        if (equals) {
                            long max = U.f8343d - Math.max(0, Math.min(1000000, U().o(zzqVar.f8911b, b3.f8086m)));
                            if (max > 0) {
                                if (max == 1) {
                                    b().r().c("Too many error events logged. appId, count", m3.z(str3), Long.valueOf(U.f8343d));
                                }
                                l lVar11 = this.f8699c;
                                R(lVar11);
                                lVar11.o();
                                l lVar12 = this.f8699c;
                                R(lVar12);
                                lVar12.f0();
                                return;
                            }
                        }
                        Bundle v02 = a7.f8901e.v0();
                        h0().C(v02, "_o", a7.f8902f);
                        if (h0().T(str3)) {
                            h0().C(v02, "_dbg", 1L);
                            h0().C(v02, "_r", 1L);
                        }
                        if ("_s".equals(a7.f8900b)) {
                            l lVar13 = this.f8699c;
                            R(lVar13);
                            z9 X2 = lVar13.X(zzqVar.f8911b, "_sno");
                            if (X2 != null && (X2.f8887e instanceof Long)) {
                                h0().C(v02, "_sno", X2.f8887e);
                            }
                        }
                        l lVar14 = this.f8699c;
                        R(lVar14);
                        t1.e.g(str3);
                        lVar14.h();
                        lVar14.i();
                        try {
                            SQLiteDatabase P = lVar14.P();
                            int min = Math.min(1000000, lVar14.f8546a.z().o(str3, b3.f8094q));
                            i6 = 0;
                            try {
                                j8 = P.delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str3, String.valueOf(Math.max(0, min))});
                            } catch (SQLiteException e6) {
                                e = e6;
                                lVar14.f8546a.b().r().c("Error deleting over the limit events. appId", m3.z(str3), e);
                                j8 = 0;
                                if (j8 > 0) {
                                }
                                int i9 = i6;
                                q qVar2 = new q(this.f8708l, a7.f8902f, str3, a7.f8900b, a7.f8903g, 0L, v02);
                                l lVar15 = this.f8699c;
                                R(lVar15);
                                V = lVar15.V(str3, qVar2.f8561b);
                                if (V != null) {
                                }
                                l lVar16 = this.f8699c;
                                R(lVar16);
                                lVar16.q(rVar);
                                a().h();
                                g();
                                t1.e.m(qVar);
                                t1.e.m(zzqVar);
                                t1.e.g(qVar.f8560a);
                                t1.e.a(qVar.f8560a.equals(zzqVar.f8911b));
                                zzt = zzgc.zzt();
                                zzt.zzad(1);
                                zzt.zzZ("android");
                                if (!TextUtils.isEmpty(zzqVar.f8911b)) {
                                }
                                if (!TextUtils.isEmpty(zzqVar.f8914g)) {
                                }
                                if (!TextUtils.isEmpty(zzqVar.f8913f)) {
                                }
                                zzoz.zzc();
                                if (U().B(null, b3.f8101t0)) {
                                    zzt.zzah(zzqVar.A);
                                }
                                j9 = zzqVar.f8920m;
                                if (j9 != -2147483648L) {
                                }
                                zzt.zzV(zzqVar.f8915h);
                                if (!TextUtils.isEmpty(zzqVar.f8912e)) {
                                }
                                zzt.zzL(V((String) t1.e.m(zzqVar.f8911b)).c(h.b(zzqVar.f8932y)).h());
                                if (zzt.zzaq().isEmpty()) {
                                    zzt.zzC(zzqVar.f8927t);
                                }
                                j10 = zzqVar.f8916i;
                                if (j10 != 0) {
                                }
                                zzt.zzP(zzqVar.f8929v);
                                x9 x9Var = this.f8703g;
                                R(x9Var);
                                c7 = b3.c(x9Var.f8317b.f8708l.f());
                                if (c7 != null) {
                                    arrayList2 = new ArrayList();
                                    int intValue3 = ((Integer) b3.Q.a(null)).intValue();
                                    while (r15.hasNext()) {
                                    }
                                    if (arrayList2.isEmpty()) {
                                    }
                                }
                                arrayList = null;
                                if (arrayList != null) {
                                }
                                c8 = V((String) t1.e.m(zzqVar.f8911b)).c(h.b(zzqVar.f8932y));
                                gVar = g.AD_STORAGE;
                                if (c8.i(gVar)) {
                                }
                                this.f8708l.A().k();
                                zzt.zzN(Build.MODEL);
                                this.f8708l.A().k();
                                zzt.zzY(Build.VERSION.RELEASE);
                                zzt.zzaj((int) this.f8708l.A().p());
                                zzt.zzan(this.f8708l.A().q());
                                if (this.f8708l.o()) {
                                }
                                l lVar17 = this.f8699c;
                                R(lVar17);
                                R = lVar17.R(zzqVar.f8911b);
                                if (R == null) {
                                }
                                if (c8.i(g.ANALYTICS_STORAGE)) {
                                }
                                if (!TextUtils.isEmpty(R.h0())) {
                                }
                                l lVar18 = this.f8699c;
                                R(lVar18);
                                c02 = lVar18.c0(zzqVar.f8911b);
                                while (i7 < c02.size()) {
                                }
                                lVar2 = this.f8699c;
                                R(lVar2);
                                zzgcVar = (zzgc) zzt.zzaE();
                                lVar2.h();
                                lVar2.i();
                                t1.e.m(zzgcVar);
                                t1.e.g(zzgcVar.zzx());
                                byte[] zzbv = zzgcVar.zzbv();
                                x9 x9Var2 = lVar2.f8317b.f8703g;
                                R(x9Var2);
                                long x6 = x9Var2.x(zzbv);
                                ContentValues contentValues2 = new ContentValues();
                                contentValues2.put(OSOutcomeConstants.APP_ID, zzgcVar.zzx());
                                contentValues2.put("metadata_fingerprint", Long.valueOf(x6));
                                contentValues2.put("metadata", zzbv);
                                lVar2.P().insertWithOnConflict("raw_events_metadata", null, contentValues2, 4);
                                lVar3 = this.f8699c;
                                R(lVar3);
                                sVar = new s(qVar.f8565f);
                                while (true) {
                                    if (sVar.hasNext()) {
                                    }
                                }
                                lVar3.h();
                                lVar3.i();
                                t1.e.m(qVar);
                                t1.e.g(qVar.f8560a);
                                x9 x9Var3 = lVar3.f8317b.f8703g;
                                R(x9Var3);
                                byte[] zzbv2 = x9Var3.B(qVar).zzbv();
                                contentValues = new ContentValues();
                                contentValues.put(OSOutcomeConstants.APP_ID, qVar.f8560a);
                                contentValues.put("name", qVar.f8561b);
                                contentValues.put("timestamp", Long.valueOf(qVar.f8563d));
                                contentValues.put("metadata_fingerprint", Long.valueOf(x6));
                                contentValues.put("data", zzbv2);
                                contentValues.put("realtime", Integer.valueOf(i8));
                                if (lVar3.P().insert("raw_events", null, contentValues) == -1) {
                                }
                                l lVar19 = this.f8699c;
                                R(lVar19);
                                lVar19.o();
                                l lVar20 = this.f8699c;
                                R(lVar20);
                                lVar20.f0();
                                M();
                                b().v().b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j6) + 500000) / 1000000));
                                return;
                            }
                        } catch (SQLiteException e7) {
                            e = e7;
                            i6 = 0;
                        }
                        if (j8 > 0) {
                            b().w().c("Data lost. Too many events stored on disk, deleted. appId", m3.z(str3), Long.valueOf(j8));
                        }
                        int i92 = i6;
                        q qVar22 = new q(this.f8708l, a7.f8902f, str3, a7.f8900b, a7.f8903g, 0L, v02);
                        l lVar152 = this.f8699c;
                        R(lVar152);
                        V = lVar152.V(str3, qVar22.f8561b);
                        if (V != null) {
                            l lVar21 = this.f8699c;
                            R(lVar21);
                            if (lVar21.O(str3) >= U().l(str3) && X) {
                                b().r().d("Too many event names used, ignoring event. appId, name, supported count", m3.z(str3), this.f8708l.D().d(qVar22.f8561b), Integer.valueOf(U().l(str3)));
                                h0().B(this.E, str3, 8, null, null, 0);
                                l lVar22 = this.f8699c;
                                R(lVar22);
                                lVar22.f0();
                                return;
                            }
                            rVar = new r(str3, qVar22.f8561b, 0L, 0L, 0L, qVar22.f8563d, 0L, null, null, null, null);
                            qVar = qVar22;
                        } else {
                            q a8 = qVar22.a(this.f8708l, V.f8592f);
                            r c9 = V.c(a8.f8563d);
                            qVar = a8;
                            rVar = c9;
                        }
                        l lVar162 = this.f8699c;
                        R(lVar162);
                        lVar162.q(rVar);
                        a().h();
                        g();
                        t1.e.m(qVar);
                        t1.e.m(zzqVar);
                        t1.e.g(qVar.f8560a);
                        t1.e.a(qVar.f8560a.equals(zzqVar.f8911b));
                        zzt = zzgc.zzt();
                        zzt.zzad(1);
                        zzt.zzZ("android");
                        if (!TextUtils.isEmpty(zzqVar.f8911b)) {
                            zzt.zzD(zzqVar.f8911b);
                        }
                        if (!TextUtils.isEmpty(zzqVar.f8914g)) {
                            zzt.zzF(zzqVar.f8914g);
                        }
                        if (!TextUtils.isEmpty(zzqVar.f8913f)) {
                            zzt.zzG(zzqVar.f8913f);
                        }
                        zzoz.zzc();
                        if (U().B(null, b3.f8101t0) && !TextUtils.isEmpty(zzqVar.A)) {
                            zzt.zzah(zzqVar.A);
                        }
                        j9 = zzqVar.f8920m;
                        if (j9 != -2147483648L) {
                            zzt.zzH((int) j9);
                        }
                        zzt.zzV(zzqVar.f8915h);
                        if (!TextUtils.isEmpty(zzqVar.f8912e)) {
                            zzt.zzU(zzqVar.f8912e);
                        }
                        zzt.zzL(V((String) t1.e.m(zzqVar.f8911b)).c(h.b(zzqVar.f8932y)).h());
                        if (zzt.zzaq().isEmpty() && !TextUtils.isEmpty(zzqVar.f8927t)) {
                            zzt.zzC(zzqVar.f8927t);
                        }
                        j10 = zzqVar.f8916i;
                        if (j10 != 0) {
                            zzt.zzM(j10);
                        }
                        zzt.zzP(zzqVar.f8929v);
                        x9 x9Var4 = this.f8703g;
                        R(x9Var4);
                        c7 = b3.c(x9Var4.f8317b.f8708l.f());
                        try {
                            if (c7 != null && !c7.isEmpty()) {
                                arrayList2 = new ArrayList();
                                int intValue32 = ((Integer) b3.Q.a(null)).intValue();
                                for (Map.Entry entry : c7.entrySet()) {
                                    if (((String) entry.getKey()).startsWith("measurement.id.")) {
                                        try {
                                            int parseInt = Integer.parseInt((String) entry.getValue());
                                            if (parseInt != 0) {
                                                arrayList2.add(Integer.valueOf(parseInt));
                                                if (arrayList2.size() >= intValue32) {
                                                    x9Var4.f8546a.b().w().b("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList2.size()));
                                                    break;
                                                }
                                                continue;
                                            } else {
                                                continue;
                                            }
                                        } catch (NumberFormatException e8) {
                                            x9Var4.f8546a.b().w().b("Experiment ID NumberFormatException", e8);
                                        }
                                    }
                                }
                                if (arrayList2.isEmpty()) {
                                    arrayList = arrayList2;
                                    if (arrayList != null) {
                                        zzt.zzh(arrayList);
                                    }
                                    c8 = V((String) t1.e.m(zzqVar.f8911b)).c(h.b(zzqVar.f8932y));
                                    gVar = g.AD_STORAGE;
                                    if (c8.i(gVar) && zzqVar.f8925r) {
                                        n6 = this.f8705i.n(zzqVar.f8911b, c8);
                                        if (!TextUtils.isEmpty((CharSequence) n6.first) && zzqVar.f8925r) {
                                            zzt.zzae((String) n6.first);
                                            obj2 = n6.second;
                                            if (obj2 != null) {
                                                zzt.zzX(((Boolean) obj2).booleanValue());
                                            }
                                        }
                                    }
                                    this.f8708l.A().k();
                                    zzt.zzN(Build.MODEL);
                                    this.f8708l.A().k();
                                    zzt.zzY(Build.VERSION.RELEASE);
                                    zzt.zzaj((int) this.f8708l.A().p());
                                    zzt.zzan(this.f8708l.A().q());
                                    if (this.f8708l.o()) {
                                        zzt.zzap();
                                        if (!TextUtils.isEmpty(null)) {
                                            zzt.zzO(null);
                                        }
                                    }
                                    l lVar172 = this.f8699c;
                                    R(lVar172);
                                    R = lVar172.R(zzqVar.f8911b);
                                    if (R == null) {
                                        R = new v5(this.f8708l, zzqVar.f8911b);
                                        R.h(i0(c8));
                                        R.v(zzqVar.f8921n);
                                        R.w(zzqVar.f8912e);
                                        if (c8.i(gVar)) {
                                            R.F(this.f8705i.o(zzqVar.f8911b, zzqVar.f8925r));
                                        }
                                        R.B(0L);
                                        R.C(0L);
                                        R.z(0L);
                                        R.j(zzqVar.f8913f);
                                        R.k(zzqVar.f8920m);
                                        R.i(zzqVar.f8914g);
                                        R.x(zzqVar.f8915h);
                                        R.s(zzqVar.f8916i);
                                        R.D(zzqVar.f8918k);
                                        R.t(zzqVar.f8929v);
                                        l lVar23 = this.f8699c;
                                        R(lVar23);
                                        lVar23.p(R);
                                    }
                                    if (c8.i(g.ANALYTICS_STORAGE) && !TextUtils.isEmpty(R.e0())) {
                                        zzt.zzE((String) t1.e.m(R.e0()));
                                    }
                                    if (!TextUtils.isEmpty(R.h0())) {
                                        zzt.zzT((String) t1.e.m(R.h0()));
                                    }
                                    l lVar182 = this.f8699c;
                                    R(lVar182);
                                    c02 = lVar182.c0(zzqVar.f8911b);
                                    for (i7 = i92; i7 < c02.size(); i7++) {
                                        zzgk zzd = zzgl.zzd();
                                        zzd.zzf(((z9) c02.get(i7)).f8885c);
                                        zzd.zzg(((z9) c02.get(i7)).f8886d);
                                        x9 x9Var5 = this.f8703g;
                                        R(x9Var5);
                                        x9Var5.K(zzd, ((z9) c02.get(i7)).f8887e);
                                        zzt.zzl(zzd);
                                    }
                                    lVar2 = this.f8699c;
                                    R(lVar2);
                                    zzgcVar = (zzgc) zzt.zzaE();
                                    lVar2.h();
                                    lVar2.i();
                                    t1.e.m(zzgcVar);
                                    t1.e.g(zzgcVar.zzx());
                                    byte[] zzbv3 = zzgcVar.zzbv();
                                    x9 x9Var22 = lVar2.f8317b.f8703g;
                                    R(x9Var22);
                                    long x62 = x9Var22.x(zzbv3);
                                    ContentValues contentValues22 = new ContentValues();
                                    contentValues22.put(OSOutcomeConstants.APP_ID, zzgcVar.zzx());
                                    contentValues22.put("metadata_fingerprint", Long.valueOf(x62));
                                    contentValues22.put("metadata", zzbv3);
                                    lVar2.P().insertWithOnConflict("raw_events_metadata", null, contentValues22, 4);
                                    lVar3 = this.f8699c;
                                    R(lVar3);
                                    sVar = new s(qVar.f8565f);
                                    while (true) {
                                        if (sVar.hasNext()) {
                                            if ("_r".equals(sVar.next())) {
                                                break;
                                            }
                                        } else {
                                            n4 n4Var4 = this.f8697a;
                                            R(n4Var4);
                                            boolean E = n4Var4.E(qVar.f8560a, qVar.f8561b);
                                            l lVar24 = this.f8699c;
                                            R(lVar24);
                                            j T = lVar24.T(F(), qVar.f8560a, false, false, false, false, false);
                                            if (!E || T.f8344e >= U().o(qVar.f8560a, b3.f8092p)) {
                                                i8 = i92;
                                            }
                                        }
                                    }
                                    lVar3.h();
                                    lVar3.i();
                                    t1.e.m(qVar);
                                    t1.e.g(qVar.f8560a);
                                    x9 x9Var32 = lVar3.f8317b.f8703g;
                                    R(x9Var32);
                                    byte[] zzbv22 = x9Var32.B(qVar).zzbv();
                                    contentValues = new ContentValues();
                                    contentValues.put(OSOutcomeConstants.APP_ID, qVar.f8560a);
                                    contentValues.put("name", qVar.f8561b);
                                    contentValues.put("timestamp", Long.valueOf(qVar.f8563d));
                                    contentValues.put("metadata_fingerprint", Long.valueOf(x62));
                                    contentValues.put("data", zzbv22);
                                    contentValues.put("realtime", Integer.valueOf(i8));
                                    if (lVar3.P().insert("raw_events", null, contentValues) == -1) {
                                        lVar3.f8546a.b().r().b("Failed to insert raw event (got -1). appId", m3.z(qVar.f8560a));
                                    } else {
                                        this.f8711o = 0L;
                                    }
                                    l lVar192 = this.f8699c;
                                    R(lVar192);
                                    lVar192.o();
                                    l lVar202 = this.f8699c;
                                    R(lVar202);
                                    lVar202.f0();
                                    M();
                                    b().v().b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j6) + 500000) / 1000000));
                                    return;
                                }
                            }
                            lVar2.P().insertWithOnConflict("raw_events_metadata", null, contentValues22, 4);
                            lVar3 = this.f8699c;
                            R(lVar3);
                            sVar = new s(qVar.f8565f);
                            while (true) {
                                if (sVar.hasNext()) {
                                }
                            }
                            lVar3.h();
                            lVar3.i();
                            t1.e.m(qVar);
                            t1.e.g(qVar.f8560a);
                            x9 x9Var322 = lVar3.f8317b.f8703g;
                            R(x9Var322);
                            byte[] zzbv222 = x9Var322.B(qVar).zzbv();
                            contentValues = new ContentValues();
                            contentValues.put(OSOutcomeConstants.APP_ID, qVar.f8560a);
                            contentValues.put("name", qVar.f8561b);
                            contentValues.put("timestamp", Long.valueOf(qVar.f8563d));
                            contentValues.put("metadata_fingerprint", Long.valueOf(x62));
                            contentValues.put("data", zzbv222);
                            contentValues.put("realtime", Integer.valueOf(i8));
                            if (lVar3.P().insert("raw_events", null, contentValues) == -1) {
                            }
                            l lVar1922 = this.f8699c;
                            R(lVar1922);
                            lVar1922.o();
                            l lVar2022 = this.f8699c;
                            R(lVar2022);
                            lVar2022.f0();
                            M();
                            b().v().b("Background event processing time, ms", Long.valueOf(((System.nanoTime() - j6) + 500000) / 1000000));
                            return;
                        } catch (SQLiteException e9) {
                            lVar2.f8546a.b().r().c("Error storing raw event metadata. appId", m3.z(zzgcVar.zzx()), e9);
                            throw e9;
                        }
                        arrayList = null;
                        if (arrayList != null) {
                        }
                        c8 = V((String) t1.e.m(zzqVar.f8911b)).c(h.b(zzqVar.f8932y));
                        gVar = g.AD_STORAGE;
                        if (c8.i(gVar)) {
                            n6 = this.f8705i.n(zzqVar.f8911b, c8);
                            if (!TextUtils.isEmpty((CharSequence) n6.first)) {
                                zzt.zzae((String) n6.first);
                                obj2 = n6.second;
                                if (obj2 != null) {
                                }
                            }
                        }
                        this.f8708l.A().k();
                        zzt.zzN(Build.MODEL);
                        this.f8708l.A().k();
                        zzt.zzY(Build.VERSION.RELEASE);
                        zzt.zzaj((int) this.f8708l.A().p());
                        zzt.zzan(this.f8708l.A().q());
                        if (this.f8708l.o()) {
                        }
                        l lVar1722 = this.f8699c;
                        R(lVar1722);
                        R = lVar1722.R(zzqVar.f8911b);
                        if (R == null) {
                        }
                        if (c8.i(g.ANALYTICS_STORAGE)) {
                            zzt.zzE((String) t1.e.m(R.e0()));
                        }
                        if (!TextUtils.isEmpty(R.h0())) {
                        }
                        l lVar1822 = this.f8699c;
                        R(lVar1822);
                        c02 = lVar1822.c0(zzqVar.f8911b);
                        while (i7 < c02.size()) {
                        }
                        lVar2 = this.f8699c;
                        R(lVar2);
                        zzgcVar = (zzgc) zzt.zzaE();
                        lVar2.h();
                        lVar2.i();
                        t1.e.m(zzgcVar);
                        t1.e.g(zzgcVar.zzx());
                        byte[] zzbv32 = zzgcVar.zzbv();
                        x9 x9Var222 = lVar2.f8317b.f8703g;
                        R(x9Var222);
                        long x622 = x9Var222.x(zzbv32);
                        ContentValues contentValues222 = new ContentValues();
                        contentValues222.put(OSOutcomeConstants.APP_ID, zzgcVar.zzx());
                        contentValues222.put("metadata_fingerprint", Long.valueOf(x622));
                        contentValues222.put("metadata", zzbv32);
                    }
                }
                String z02 = a7.f8901e.z0("currency");
                if (z6) {
                    double doubleValue = a7.f8901e.w0("value").doubleValue() * 1000000.0d;
                    if (doubleValue == 0.0d) {
                        j6 = nanoTime;
                        doubleValue = a7.f8901e.x0("value").longValue() * 1000000.0d;
                    } else {
                        j6 = nanoTime;
                    }
                    if (doubleValue <= 9.223372036854776E18d && doubleValue >= -9.223372036854776E18d) {
                        longValue = Math.round(doubleValue);
                        if ("refund".equals(a7.f8900b)) {
                            longValue = -longValue;
                        }
                    } else {
                        b().w().c("Data lost. Currency value is too big. appId", m3.z(str2), Double.valueOf(doubleValue));
                        l lVar25 = this.f8699c;
                        R(lVar25);
                        lVar25.o();
                        l lVar26 = this.f8699c;
                        R(lVar26);
                        lVar26.f0();
                        return;
                    }
                } else {
                    j6 = nanoTime;
                    longValue = a7.f8901e.x0("value").longValue();
                }
                if (!TextUtils.isEmpty(z02)) {
                    String upperCase = z02.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        String concat = "_ltv_".concat(upperCase);
                        l lVar27 = this.f8699c;
                        R(lVar27);
                        z9 X3 = lVar27.X(str2, concat);
                        if (X3 != null) {
                            Object obj3 = X3.f8887e;
                            if (obj3 instanceof Long) {
                                long longValue2 = ((Long) obj3).longValue();
                                String str4 = a7.f8902f;
                                long a9 = c().a();
                                Long valueOf = Long.valueOf(longValue2 + longValue);
                                str = "_err";
                                z9Var = new z9(str2, str4, concat, a9, valueOf);
                                str2 = str2;
                                obj = null;
                                lVar = this.f8699c;
                                R(lVar);
                                if (!lVar.x(z9Var)) {
                                    b().r().d("Too many unique user properties are set. Ignoring user property. appId", m3.z(str2), this.f8708l.D().f(z9Var.f8885c), z9Var.f8887e);
                                    h0().B(this.E, str2, 9, null, null, 0);
                                }
                                boolean X4 = ba.X(a7.f8900b);
                                boolean equals2 = str.equals(a7.f8900b);
                                h0();
                                zzauVar = a7.f8901e;
                                if (zzauVar != null) {
                                }
                                long j112 = j7 + 1;
                                l lVar62 = this.f8699c;
                                R(lVar62);
                                String str32 = str2;
                                j U2 = lVar62.U(F(), str32, j112, true, X4, false, equals2, false);
                                long j122 = U2.f8341b;
                                U();
                                intValue = j122 - ((Integer) b3.f8084l.a(obj)).intValue();
                                if (intValue <= 0) {
                                }
                            }
                        }
                        long j14 = longValue;
                        str = "_err";
                        l lVar28 = this.f8699c;
                        R(lVar28);
                        int o6 = U().o(str2, b3.F) - 1;
                        t1.e.g(str2);
                        lVar28.h();
                        lVar28.i();
                        lVar28.P().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '_ltv_%' order by set_timestamp desc limit ?,10);", new String[]{str2, str2, String.valueOf(o6)});
                        obj = null;
                        z9Var = new z9(str2, a7.f8902f, concat, c().a(), Long.valueOf(j14));
                        str2 = str2;
                        lVar = this.f8699c;
                        R(lVar);
                        if (!lVar.x(z9Var)) {
                        }
                        boolean X42 = ba.X(a7.f8900b);
                        boolean equals22 = str.equals(a7.f8900b);
                        h0();
                        zzauVar = a7.f8901e;
                        if (zzauVar != null) {
                        }
                        long j1122 = j7 + 1;
                        l lVar622 = this.f8699c;
                        R(lVar622);
                        String str322 = str2;
                        j U22 = lVar622.U(F(), str322, j1122, true, X42, false, equals22, false);
                        long j1222 = U22.f8341b;
                        U();
                        intValue = j1222 - ((Integer) b3.f8084l.a(obj)).intValue();
                        if (intValue <= 0) {
                        }
                    }
                }
                str = "_err";
                obj = null;
                boolean X422 = ba.X(a7.f8900b);
                boolean equals222 = str.equals(a7.f8900b);
                h0();
                zzauVar = a7.f8901e;
                if (zzauVar != null) {
                }
                long j11222 = j7 + 1;
                l lVar6222 = this.f8699c;
                R(lVar6222);
                String str3222 = str2;
                j U222 = lVar6222.U(F(), str3222, j11222, true, X422, false, equals222, false);
                long j12222 = U222.f8341b;
                U();
                intValue = j12222 - ((Integer) b3.f8084l.a(obj)).intValue();
                if (intValue <= 0) {
                }
            } catch (Throwable th) {
                l lVar29 = this.f8699c;
                R(lVar29);
                lVar29.f0();
                throw th;
            }
        } else {
            S(zzqVar);
        }
    }

    final boolean E() {
        a().h();
        FileLock fileLock = this.f8718v;
        if (fileLock != null && fileLock.isValid()) {
            b().v().a("Storage concurrent access okay");
            return true;
        }
        this.f8699c.f8546a.z();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.f8708l.f().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.f8719w = channel;
            FileLock tryLock = channel.tryLock();
            this.f8718v = tryLock;
            if (tryLock != null) {
                b().v().a("Storage concurrent access okay");
                return true;
            }
            b().r().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e6) {
            b().r().b("Failed to acquire storage lock", e6);
            return false;
        } catch (IOException e7) {
            b().r().b("Failed to access storage lock file", e7);
            return false;
        } catch (OverlappingFileLockException e8) {
            b().w().b("Storage lock already acquired", e8);
            return false;
        }
    }

    final long F() {
        long a7 = c().a();
        p8 p8Var = this.f8705i;
        p8Var.i();
        p8Var.h();
        long a8 = p8Var.f8558i.a();
        if (a8 == 0) {
            a8 = p8Var.f8546a.N().u().nextInt(86400000) + 1;
            p8Var.f8558i.b(a8);
        }
        return ((((a7 + a8) / 1000) / 60) / 60) / 24;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final v5 S(zzq zzqVar) {
        String str;
        a().h();
        g();
        t1.e.m(zzqVar);
        t1.e.g(zzqVar.f8911b);
        zzow.zzc();
        s9 s9Var = null;
        if (U().B(zzqVar.f8911b, b3.f8105v0) && !zzqVar.f8933z.isEmpty()) {
            this.B.put(zzqVar.f8911b, new t9(this, zzqVar.f8933z));
        }
        l lVar = this.f8699c;
        R(lVar);
        v5 R = lVar.R(zzqVar.f8911b);
        h c7 = V(zzqVar.f8911b).c(h.b(zzqVar.f8932y));
        g gVar = g.AD_STORAGE;
        if (c7.i(gVar)) {
            str = this.f8705i.o(zzqVar.f8911b, zzqVar.f8925r);
        } else {
            str = "";
        }
        if (R == null) {
            R = new v5(this.f8708l, zzqVar.f8911b);
            if (c7.i(g.ANALYTICS_STORAGE)) {
                R.h(i0(c7));
            }
            if (c7.i(gVar)) {
                R.F(str);
            }
        } else if (c7.i(gVar) && str != null && !str.equals(R.a())) {
            R.F(str);
            if (zzqVar.f8925r && !"00000000-0000-0000-0000-000000000000".equals(this.f8705i.n(zzqVar.f8911b, c7).first)) {
                R.h(i0(c7));
                l lVar2 = this.f8699c;
                R(lVar2);
                if (lVar2.X(zzqVar.f8911b, "_id") != null) {
                    l lVar3 = this.f8699c;
                    R(lVar3);
                    if (lVar3.X(zzqVar.f8911b, "_lair") == null) {
                        z9 z9Var = new z9(zzqVar.f8911b, "auto", "_lair", c().a(), 1L);
                        l lVar4 = this.f8699c;
                        R(lVar4);
                        lVar4.x(z9Var);
                    }
                }
            }
        } else if (TextUtils.isEmpty(R.e0()) && c7.i(g.ANALYTICS_STORAGE)) {
            R.h(i0(c7));
        }
        R.w(zzqVar.f8912e);
        R.f(zzqVar.f8927t);
        if (!TextUtils.isEmpty(zzqVar.f8921n)) {
            R.v(zzqVar.f8921n);
        }
        long j6 = zzqVar.f8915h;
        if (j6 != 0) {
            R.x(j6);
        }
        if (!TextUtils.isEmpty(zzqVar.f8913f)) {
            R.j(zzqVar.f8913f);
        }
        R.k(zzqVar.f8920m);
        String str2 = zzqVar.f8914g;
        if (str2 != null) {
            R.i(str2);
        }
        R.s(zzqVar.f8916i);
        R.D(zzqVar.f8918k);
        if (!TextUtils.isEmpty(zzqVar.f8917j)) {
            R.y(zzqVar.f8917j);
        }
        R.g(zzqVar.f8925r);
        R.E(zzqVar.f8928u);
        R.t(zzqVar.f8929v);
        zzoz.zzc();
        if (U().B(null, b3.f8101t0)) {
            R.H(zzqVar.A);
        }
        zzns.zzc();
        if (U().B(null, b3.f8085l0)) {
            R.G(zzqVar.f8930w);
        } else {
            zzns.zzc();
            if (U().B(null, b3.f8083k0)) {
                R.G(null);
            }
        }
        if (R.K()) {
            l lVar5 = this.f8699c;
            R(lVar5);
            lVar5.p(R);
        }
        return R;
    }

    public final b T() {
        b bVar = this.f8702f;
        R(bVar);
        return bVar;
    }

    public final f U() {
        return ((v4) t1.e.m(this.f8708l)).z();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final h V(String str) {
        String str2;
        h hVar = h.f8294b;
        a().h();
        g();
        h hVar2 = (h) this.A.get(str);
        if (hVar2 == null) {
            l lVar = this.f8699c;
            R(lVar);
            t1.e.m(str);
            lVar.h();
            lVar.i();
            Cursor cursor = null;
            try {
                try {
                    cursor = lVar.P().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                    if (cursor.moveToFirst()) {
                        str2 = cursor.getString(0);
                        cursor.close();
                    } else {
                        cursor.close();
                        str2 = "G1";
                    }
                    h b7 = h.b(str2);
                    A(str, b7);
                    return b7;
                } catch (SQLiteException e6) {
                    lVar.f8546a.b().r().c("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e6);
                    throw e6;
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        }
        return hVar2;
    }

    public final l W() {
        l lVar = this.f8699c;
        R(lVar);
        return lVar;
    }

    public final h3 X() {
        return this.f8708l.D();
    }

    public final r3 Y() {
        r3 r3Var = this.f8698b;
        R(r3Var);
        return r3Var;
    }

    public final t3 Z() {
        t3 t3Var = this.f8700d;
        if (t3Var != null) {
            return t3Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final s4 a() {
        return ((v4) t1.e.m(this.f8708l)).a();
    }

    public final n4 a0() {
        n4 n4Var = this.f8697a;
        R(n4Var);
        return n4Var;
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final m3 b() {
        return ((v4) t1.e.m(this.f8708l)).b();
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final Clock c() {
        return ((v4) t1.e.m(this.f8708l)).c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final v4 c0() {
        return this.f8708l;
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final c d() {
        throw null;
    }

    public final d7 d0() {
        d7 d7Var = this.f8704h;
        R(d7Var);
        return d7Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void e() {
        a().h();
        g();
        if (!this.f8710n) {
            this.f8710n = true;
            if (E()) {
                FileChannel fileChannel = this.f8719w;
                a().h();
                int i6 = 0;
                if (fileChannel != null && fileChannel.isOpen()) {
                    ByteBuffer allocate = ByteBuffer.allocate(4);
                    try {
                        fileChannel.position(0L);
                        int read = fileChannel.read(allocate);
                        if (read != 4) {
                            if (read != -1) {
                                b().w().b("Unexpected data length. Bytes read", Integer.valueOf(read));
                            }
                        } else {
                            allocate.flip();
                            i6 = allocate.getInt();
                        }
                    } catch (IOException e6) {
                        b().r().b("Failed to read from channel", e6);
                    }
                } else {
                    b().r().a("Bad channel to read from");
                }
                int p6 = this.f8708l.B().p();
                a().h();
                if (i6 > p6) {
                    b().r().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i6), Integer.valueOf(p6));
                    return;
                }
                if (i6 < p6) {
                    FileChannel fileChannel2 = this.f8719w;
                    a().h();
                    if (fileChannel2 != null && fileChannel2.isOpen()) {
                        ByteBuffer allocate2 = ByteBuffer.allocate(4);
                        allocate2.putInt(p6);
                        allocate2.flip();
                        try {
                            fileChannel2.truncate(0L);
                            fileChannel2.write(allocate2);
                            fileChannel2.force(true);
                            if (fileChannel2.size() != 4) {
                                b().r().b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                            }
                            b().v().c("Storage version upgraded. Previous, current version", Integer.valueOf(i6), Integer.valueOf(p6));
                            return;
                        } catch (IOException e7) {
                            b().r().b("Failed to write to channel", e7);
                        }
                    } else {
                        b().r().a("Bad channel to read from");
                    }
                    b().r().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i6), Integer.valueOf(p6));
                }
            }
        }
    }

    public final p8 e0() {
        return this.f8705i;
    }

    @Override // com.google.android.gms.measurement.internal.zzgt
    public final Context f() {
        return this.f8708l.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void g() {
        if (this.f8709m) {
        } else {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final x9 g0() {
        x9 x9Var = this.f8703g;
        R(x9Var);
        return x9Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void h(String str, zzgb zzgbVar) {
        int w6;
        int indexOf;
        zzow.zzc();
        if (U().B(str, b3.f8091o0)) {
            n4 n4Var = this.f8697a;
            R(n4Var);
            Set y6 = n4Var.y(str);
            if (y6 != null) {
                zzgbVar.zzi(y6);
            }
        }
        if (U().B(str, b3.f8095q0)) {
            n4 n4Var2 = this.f8697a;
            R(n4Var2);
            if (n4Var2.J(str)) {
                zzgbVar.zzp();
            }
            n4 n4Var3 = this.f8697a;
            R(n4Var3);
            if (n4Var3.M(str)) {
                if (U().B(str, b3.A0)) {
                    String zzar = zzgbVar.zzar();
                    if (!TextUtils.isEmpty(zzar) && (indexOf = zzar.indexOf(".")) != -1) {
                        zzgbVar.zzY(zzar.substring(0, indexOf));
                    }
                } else {
                    zzgbVar.zzu();
                }
            }
        }
        if (U().B(str, b3.f8097r0)) {
            n4 n4Var4 = this.f8697a;
            R(n4Var4);
            if (n4Var4.N(str) && (w6 = x9.w(zzgbVar, "_id")) != -1) {
                zzgbVar.zzB(w6);
            }
        }
        if (U().B(str, b3.f8099s0)) {
            n4 n4Var5 = this.f8697a;
            R(n4Var5);
            if (n4Var5.L(str)) {
                zzgbVar.zzq();
            }
        }
        if (U().B(str, b3.f8105v0)) {
            n4 n4Var6 = this.f8697a;
            R(n4Var6);
            if (n4Var6.I(str)) {
                zzgbVar.zzn();
                if (U().B(str, b3.f8107w0)) {
                    t9 t9Var = (t9) this.B.get(str);
                    if (t9Var == null || t9Var.f8673b + U().r(str, b3.T) < c().b()) {
                        t9Var = new t9(this);
                        this.B.put(str, t9Var);
                    }
                    zzgbVar.zzR(t9Var.f8672a);
                }
            }
        }
        if (U().B(str, b3.f8109x0)) {
            n4 n4Var7 = this.f8697a;
            R(n4Var7);
            if (n4Var7.K(str)) {
                zzgbVar.zzy();
            }
        }
    }

    public final ba h0() {
        return ((v4) t1.e.m(this.f8708l)).N();
    }

    final void i(v5 v5Var) {
        k.a aVar;
        k.a aVar2;
        a().h();
        if (TextUtils.isEmpty(v5Var.i0()) && TextUtils.isEmpty(v5Var.b0())) {
            n((String) t1.e.m(v5Var.d0()), 204, null, null, null);
            return;
        }
        j9 j9Var = this.f8706j;
        Uri.Builder builder = new Uri.Builder();
        String i02 = v5Var.i0();
        if (TextUtils.isEmpty(i02)) {
            i02 = v5Var.b0();
        }
        k.a aVar3 = null;
        Uri.Builder appendQueryParameter = builder.scheme((String) b3.f8072f.a(null)).encodedAuthority((String) b3.f8074g.a(null)).path("config/app/".concat(String.valueOf(i02))).appendQueryParameter("platform", "android");
        j9Var.f8546a.z().q();
        appendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(73000L)).appendQueryParameter("runtime_version", "0");
        zzow.zzc();
        if (!j9Var.f8546a.z().B(v5Var.d0(), b3.f8087m0)) {
            builder.appendQueryParameter("app_instance_id", v5Var.e0());
        }
        String uri = builder.build().toString();
        try {
            String str = (String) t1.e.m(v5Var.d0());
            URL url = new URL(uri);
            b().v().b("Fetching remote configuration", str);
            n4 n4Var = this.f8697a;
            R(n4Var);
            zzfe t6 = n4Var.t(str);
            n4 n4Var2 = this.f8697a;
            R(n4Var2);
            String v6 = n4Var2.v(str);
            if (t6 != null) {
                if (!TextUtils.isEmpty(v6)) {
                    aVar2 = new k.a();
                    aVar2.put("If-Modified-Since", v6);
                } else {
                    aVar2 = null;
                }
                zzow.zzc();
                if (U().B(null, b3.f8111y0)) {
                    n4 n4Var3 = this.f8697a;
                    R(n4Var3);
                    String u6 = n4Var3.u(str);
                    if (!TextUtils.isEmpty(u6)) {
                        if (aVar2 == null) {
                            aVar2 = new k.a();
                        }
                        aVar3 = aVar2;
                        aVar3.put("If-None-Match", u6);
                    }
                }
                aVar = aVar2;
                this.f8715s = true;
                r3 r3Var = this.f8698b;
                R(r3Var);
                m9 m9Var = new m9(this);
                r3Var.h();
                r3Var.i();
                t1.e.m(url);
                t1.e.m(m9Var);
                r3Var.f8546a.a().y(new q3(r3Var, str, url, null, aVar, m9Var));
            }
            aVar = aVar3;
            this.f8715s = true;
            r3 r3Var2 = this.f8698b;
            R(r3Var2);
            m9 m9Var2 = new m9(this);
            r3Var2.h();
            r3Var2.i();
            t1.e.m(url);
            t1.e.m(m9Var2);
            r3Var2.f8546a.a().y(new q3(r3Var2, str, url, null, aVar, m9Var2));
        } catch (MalformedURLException unused) {
            b().r().c("Failed to parse config URL. Not fetching. appId", m3.z(v5Var.d0()), uri);
        }
    }

    final String i0(h hVar) {
        if (hVar.i(g.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            h0().u().nextBytes(bArr);
            return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void j(zzaw zzawVar, zzq zzqVar) {
        zzaw zzawVar2;
        List<zzac> b02;
        List<zzac> b03;
        List<zzac> b04;
        String str;
        t1.e.m(zzqVar);
        t1.e.g(zzqVar.f8911b);
        a().h();
        g();
        String str2 = zzqVar.f8911b;
        long j6 = zzawVar.f8903g;
        n3 b7 = n3.b(zzawVar);
        a().h();
        f7 f7Var = null;
        if (this.C != null && (str = this.D) != null && str.equals(str2)) {
            f7Var = this.C;
        }
        int i6 = 0;
        ba.y(f7Var, b7.f8459d, false);
        zzaw a7 = b7.a();
        R(this.f8703g);
        if (!x9.m(a7, zzqVar)) {
            return;
        }
        if (!zzqVar.f8918k) {
            S(zzqVar);
            return;
        }
        List list = zzqVar.f8930w;
        if (list != null) {
            if (list.contains(a7.f8900b)) {
                Bundle v02 = a7.f8901e.v0();
                v02.putLong("ga_safelisted", 1L);
                zzawVar2 = new zzaw(a7.f8900b, new zzau(v02), a7.f8902f, a7.f8903g);
            } else {
                b().q().d("Dropping non-safelisted event. appId, event name, origin", str2, a7.f8900b, a7.f8902f);
                return;
            }
        } else {
            zzawVar2 = a7;
        }
        l lVar = this.f8699c;
        R(lVar);
        lVar.e0();
        try {
            l lVar2 = this.f8699c;
            R(lVar2);
            t1.e.g(str2);
            lVar2.h();
            lVar2.i();
            if (j6 < 0) {
                lVar2.f8546a.b().w().c("Invalid time querying timed out conditional properties", m3.z(str2), Long.valueOf(j6));
                b02 = Collections.EMPTY_LIST;
            } else {
                b02 = lVar2.b0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j6)});
            }
            for (zzac zzacVar : b02) {
                if (zzacVar != null) {
                    b().v().d("User property timed out", zzacVar.f8888b, this.f8708l.D().f(zzacVar.f8890f.f8905e), zzacVar.f8890f.t0());
                    zzaw zzawVar3 = zzacVar.f8894j;
                    if (zzawVar3 != null) {
                        D(new zzaw(zzawVar3, j6), zzqVar);
                    }
                    l lVar3 = this.f8699c;
                    R(lVar3);
                    lVar3.J(str2, zzacVar.f8890f.f8905e);
                }
            }
            l lVar4 = this.f8699c;
            R(lVar4);
            t1.e.g(str2);
            lVar4.h();
            lVar4.i();
            if (j6 < 0) {
                lVar4.f8546a.b().w().c("Invalid time querying expired conditional properties", m3.z(str2), Long.valueOf(j6));
                b03 = Collections.EMPTY_LIST;
            } else {
                b03 = lVar4.b0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j6)});
            }
            ArrayList arrayList = new ArrayList(b03.size());
            for (zzac zzacVar2 : b03) {
                if (zzacVar2 != null) {
                    b().v().d("User property expired", zzacVar2.f8888b, this.f8708l.D().f(zzacVar2.f8890f.f8905e), zzacVar2.f8890f.t0());
                    l lVar5 = this.f8699c;
                    R(lVar5);
                    lVar5.m(str2, zzacVar2.f8890f.f8905e);
                    zzaw zzawVar4 = zzacVar2.f8898n;
                    if (zzawVar4 != null) {
                        arrayList.add(zzawVar4);
                    }
                    l lVar6 = this.f8699c;
                    R(lVar6);
                    lVar6.J(str2, zzacVar2.f8890f.f8905e);
                }
            }
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                D(new zzaw((zzaw) obj, j6), zzqVar);
            }
            l lVar7 = this.f8699c;
            R(lVar7);
            String str3 = zzawVar2.f8900b;
            t1.e.g(str2);
            t1.e.g(str3);
            lVar7.h();
            lVar7.i();
            if (j6 < 0) {
                lVar7.f8546a.b().w().d("Invalid time querying triggered conditional properties", m3.z(str2), lVar7.f8546a.D().d(str3), Long.valueOf(j6));
                b04 = Collections.EMPTY_LIST;
            } else {
                b04 = lVar7.b0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j6)});
            }
            ArrayList arrayList2 = new ArrayList(b04.size());
            for (zzac zzacVar3 : b04) {
                if (zzacVar3 != null) {
                    zzlc zzlcVar = zzacVar3.f8890f;
                    z9 z9Var = new z9((String) t1.e.m(zzacVar3.f8888b), zzacVar3.f8889e, zzlcVar.f8905e, j6, t1.e.m(zzlcVar.t0()));
                    l lVar8 = this.f8699c;
                    R(lVar8);
                    if (lVar8.x(z9Var)) {
                        b().v().d("User property triggered", zzacVar3.f8888b, this.f8708l.D().f(z9Var.f8885c), z9Var.f8887e);
                    } else {
                        b().r().d("Too many active user properties, ignoring", m3.z(zzacVar3.f8888b), this.f8708l.D().f(z9Var.f8885c), z9Var.f8887e);
                    }
                    zzaw zzawVar5 = zzacVar3.f8896l;
                    if (zzawVar5 != null) {
                        arrayList2.add(zzawVar5);
                    }
                    zzacVar3.f8890f = new zzlc(z9Var);
                    zzacVar3.f8892h = true;
                    l lVar9 = this.f8699c;
                    R(lVar9);
                    lVar9.w(zzacVar3);
                }
            }
            D(zzawVar2, zzqVar);
            int size2 = arrayList2.size();
            while (i6 < size2) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                D(new zzaw((zzaw) obj2, j6), zzqVar);
            }
            l lVar10 = this.f8699c;
            R(lVar10);
            lVar10.o();
            l lVar11 = this.f8699c;
            R(lVar11);
            lVar11.f0();
        } catch (Throwable th) {
            l lVar12 = this.f8699c;
            R(lVar12);
            lVar12.f0();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String j0(zzq zzqVar) {
        try {
            return (String) a().s(new n9(this, zzqVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e6) {
            b().r().c("Failed to get app instance id. appId", m3.z(zzqVar.f8911b), e6);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void k(zzaw zzawVar, String str) {
        l lVar = this.f8699c;
        R(lVar);
        v5 R = lVar.R(str);
        if (R != null && !TextUtils.isEmpty(R.g0())) {
            Boolean J = J(R);
            if (J == null) {
                if (!"_ui".equals(zzawVar.f8900b)) {
                    b().w().b("Could not find package. appId", m3.z(str));
                }
            } else if (!J.booleanValue()) {
                b().r().b("App version does not match; dropping event. appId", m3.z(str));
                return;
            }
            String i02 = R.i0();
            String g02 = R.g0();
            long L = R.L();
            String f02 = R.f0();
            long W = R.W();
            long T = R.T();
            boolean J2 = R.J();
            String h02 = R.h0();
            R.A();
            l(zzawVar, new zzq(str, i02, g02, L, f02, W, T, (String) null, J2, false, h02, 0L, 0L, 0, R.I(), false, R.b0(), R.a0(), R.U(), R.c(), (String) null, V(str).h(), "", (String) null));
            return;
        }
        b().q().b("No app data available; dropping event", str);
    }

    final void l(zzaw zzawVar, zzq zzqVar) {
        t1.e.g(zzqVar.f8911b);
        n3 b7 = n3.b(zzawVar);
        ba h02 = h0();
        Bundle bundle = b7.f8459d;
        l lVar = this.f8699c;
        R(lVar);
        h02.z(bundle, lVar.Q(zzqVar.f8911b));
        h0().A(b7, U().n(zzqVar.f8911b));
        zzaw a7 = b7.a();
        if ("_cmp".equals(a7.f8900b) && "referrer API v2".equals(a7.f8901e.z0("_cis"))) {
            String z02 = a7.f8901e.z0("gclid");
            if (!TextUtils.isEmpty(z02)) {
                B(new zzlc("_lgclid", a7.f8903g, z02, "auto"), zzqVar);
            }
        }
        j(a7, zzqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void l0(Runnable runnable) {
        a().h();
        if (this.f8712p == null) {
            this.f8712p = new ArrayList();
        }
        this.f8712p.add(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void m() {
        this.f8714r++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a A[Catch: all -> 0x0013, TRY_ENTER, TryCatch #1 {all -> 0x0013, blocks: (B:82:0x0010, B:3:0x0016, B:15:0x0198, B:16:0x011f, B:51:0x011a, B:66:0x013e, B:75:0x019e, B:76:0x01a6, B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:81:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0159 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0183 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0167 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0133 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:5:0x0030, B:13:0x004e, B:14:0x0190, B:25:0x006b, B:29:0x00bd, B:30:0x00ae, B:33:0x00c5, B:35:0x00d1, B:37:0x00d7, B:38:0x00df, B:41:0x00f0, B:43:0x00fc, B:45:0x0102, B:49:0x010f, B:52:0x0144, B:54:0x0159, B:55:0x0178, B:57:0x0183, B:59:0x0189, B:60:0x018d, B:61:0x0167, B:62:0x0128, B:64:0x0133), top: B:4:0x0030, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n(String str, int i6, Throwable th, byte[] bArr, Map map) {
        boolean z6;
        List list;
        String str2;
        String str3;
        n4 n4Var;
        l lVar;
        r3 r3Var;
        n4 n4Var2;
        List list2;
        a().h();
        g();
        t1.e.g(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.f8715s = false;
                K();
                throw th2;
            }
        }
        k3 v6 = b().v();
        Integer valueOf = Integer.valueOf(bArr.length);
        v6.b("onConfigFetched. Response size", valueOf);
        l lVar2 = this.f8699c;
        R(lVar2);
        lVar2.e0();
        try {
            l lVar3 = this.f8699c;
            R(lVar3);
            v5 R = lVar3.R(str);
            if (i6 != 200 && i6 != 204) {
                if (i6 == 304) {
                    i6 = 304;
                }
                z6 = false;
                if (R == null) {
                    b().w().b("App does not exist in onConfigFetched. appId", m3.z(str));
                } else {
                    if (!z6 && i6 != 404) {
                        R.u(c().a());
                        l lVar4 = this.f8699c;
                        R(lVar4);
                        lVar4.p(R);
                        b().v().c("Fetching config failed. code, error", Integer.valueOf(i6), th);
                        n4 n4Var3 = this.f8697a;
                        R(n4Var3);
                        n4Var3.z(str);
                        this.f8705i.f8557h.b(c().a());
                        if (i6 == 503 || i6 == 429) {
                            this.f8705i.f8555f.b(c().a());
                        }
                        M();
                    }
                    if (map != null) {
                        list = (List) map.get("Last-Modified");
                    } else {
                        list = null;
                    }
                    if (list != null && !list.isEmpty()) {
                        str2 = (String) list.get(0);
                    } else {
                        str2 = null;
                    }
                    zzow.zzc();
                    if (U().B(null, b3.f8111y0)) {
                        if (map != null) {
                            list2 = (List) map.get("ETag");
                        } else {
                            list2 = null;
                        }
                        if (list2 != null && !list2.isEmpty()) {
                            str3 = (String) list2.get(0);
                            if (i6 != 404 && i6 != 304) {
                                n4Var2 = this.f8697a;
                                R(n4Var2);
                                if (!n4Var2.H(str, bArr, str2, str3)) {
                                    lVar = this.f8699c;
                                    R(lVar);
                                    lVar.f0();
                                    this.f8715s = false;
                                    K();
                                }
                                R.l(c().a());
                                l lVar5 = this.f8699c;
                                R(lVar5);
                                lVar5.p(R);
                                if (i6 != 404) {
                                    b().x().b("Config not found. Using empty config. appId", str);
                                } else {
                                    b().v().c("Successfully fetched config. Got network response. code, size", Integer.valueOf(i6), valueOf);
                                }
                                r3Var = this.f8698b;
                                R(r3Var);
                                if (!r3Var.m() && O()) {
                                    C();
                                } else {
                                    M();
                                }
                            }
                            n4Var = this.f8697a;
                            R(n4Var);
                            if (n4Var.t(str) == null) {
                                n4 n4Var4 = this.f8697a;
                                R(n4Var4);
                                if (!n4Var4.H(str, null, null, null)) {
                                    lVar = this.f8699c;
                                    R(lVar);
                                    lVar.f0();
                                    this.f8715s = false;
                                    K();
                                }
                            }
                            R.l(c().a());
                            l lVar52 = this.f8699c;
                            R(lVar52);
                            lVar52.p(R);
                            if (i6 != 404) {
                            }
                            r3Var = this.f8698b;
                            R(r3Var);
                            if (!r3Var.m()) {
                            }
                            M();
                        }
                    }
                    str3 = null;
                    if (i6 != 404) {
                        n4Var2 = this.f8697a;
                        R(n4Var2);
                        if (!n4Var2.H(str, bArr, str2, str3)) {
                        }
                        R.l(c().a());
                        l lVar522 = this.f8699c;
                        R(lVar522);
                        lVar522.p(R);
                        if (i6 != 404) {
                        }
                        r3Var = this.f8698b;
                        R(r3Var);
                        if (!r3Var.m()) {
                        }
                        M();
                    }
                    n4Var = this.f8697a;
                    R(n4Var);
                    if (n4Var.t(str) == null) {
                    }
                    R.l(c().a());
                    l lVar5222 = this.f8699c;
                    R(lVar5222);
                    lVar5222.p(R);
                    if (i6 != 404) {
                    }
                    r3Var = this.f8698b;
                    R(r3Var);
                    if (!r3Var.m()) {
                    }
                    M();
                }
                l lVar6 = this.f8699c;
                R(lVar6);
                lVar6.o();
                lVar = this.f8699c;
                R(lVar);
                lVar.f0();
                this.f8715s = false;
                K();
            }
            if (th == null) {
                z6 = true;
                if (R == null) {
                }
                l lVar62 = this.f8699c;
                R(lVar62);
                lVar62.o();
                lVar = this.f8699c;
                R(lVar);
                lVar.f0();
                this.f8715s = false;
                K();
            }
            z6 = false;
            if (R == null) {
            }
            l lVar622 = this.f8699c;
            R(lVar622);
            lVar622.o();
            lVar = this.f8699c;
            R(lVar);
            lVar.f0();
            this.f8715s = false;
            K();
        } catch (Throwable th3) {
            l lVar7 = this.f8699c;
            R(lVar7);
            lVar7.f0();
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void o(boolean z6) {
        M();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void p(int i6, Throwable th, byte[] bArr, String str) {
        l lVar;
        long longValue;
        a().h();
        g();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.f8716t = false;
                K();
                throw th2;
            }
        }
        List<Long> list = (List) t1.e.m(this.f8720x);
        this.f8720x = null;
        if (i6 != 200) {
            if (i6 == 204) {
                i6 = 204;
            }
            b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i6), th);
            this.f8705i.f8557h.b(c().a());
            if (i6 != 503 || i6 == 429) {
                this.f8705i.f8555f.b(c().a());
            }
            l lVar2 = this.f8699c;
            R(lVar2);
            lVar2.g0(list);
            M();
            this.f8716t = false;
            K();
        }
        if (th == null) {
            try {
                this.f8705i.f8556g.b(c().a());
                this.f8705i.f8557h.b(0L);
                M();
                b().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i6), Integer.valueOf(bArr.length));
                l lVar3 = this.f8699c;
                R(lVar3);
                lVar3.e0();
            } catch (SQLiteException e6) {
                b().r().b("Database error while trying to delete uploaded bundles", e6);
                this.f8711o = c().b();
                b().v().b("Disable upload, time", Long.valueOf(this.f8711o));
            }
            try {
                for (Long l6 : list) {
                    try {
                        lVar = this.f8699c;
                        R(lVar);
                        longValue = l6.longValue();
                        lVar.h();
                        lVar.i();
                    } catch (SQLiteException e7) {
                        List list2 = this.f8721y;
                        if (list2 == null || !list2.contains(l6)) {
                            throw e7;
                        }
                    }
                    try {
                        if (lVar.P().delete("queue", "rowid=?", new String[]{String.valueOf(longValue)}) != 1) {
                            throw new SQLiteException("Deleted fewer rows from queue than expected");
                            break;
                        }
                    } catch (SQLiteException e8) {
                        lVar.f8546a.b().r().b("Failed to delete a bundle in a queue table", e8);
                        throw e8;
                        break;
                    }
                }
                l lVar4 = this.f8699c;
                R(lVar4);
                lVar4.o();
                l lVar5 = this.f8699c;
                R(lVar5);
                lVar5.f0();
                this.f8721y = null;
                r3 r3Var = this.f8698b;
                R(r3Var);
                if (r3Var.m() && O()) {
                    C();
                } else {
                    this.f8722z = -1L;
                    M();
                }
                this.f8711o = 0L;
                this.f8716t = false;
                K();
            } catch (Throwable th3) {
                l lVar6 = this.f8699c;
                R(lVar6);
                lVar6.f0();
                throw th3;
            }
        }
        b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i6), th);
        this.f8705i.f8557h.b(c().a());
        if (i6 != 503) {
        }
        this.f8705i.f8555f.b(c().a());
        l lVar22 = this.f8699c;
        R(lVar22);
        lVar22.g0(list);
        M();
        this.f8716t = false;
        K();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(7:94|95|(2:97|(9:99|(3:101|(2:103|(1:105))(1:126)|125)(1:127)|106|(1:108)(1:124)|109|110|111|112|(4:114|(1:116)(1:120)|117|(1:119))))|128|111|112|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x04be, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x04bf, code lost:
    
        b().r().c("Application info is null, first open report might be inaccurate. appId", com.google.android.gms.measurement.internal.m3.z(r8), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04d2 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:123:0x04bf, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x054d A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:123:0x04bf, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0270 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:123:0x04bf, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011e A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:123:0x04bf, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0203 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:123:0x04bf, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023d A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:123:0x04bf, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0261 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:123:0x04bf, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0280 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0293, B:74:0x02bd, B:76:0x02c7, B:78:0x02d6, B:79:0x03c5, B:81:0x03f1, B:82:0x03f4, B:84:0x041d, B:88:0x04f1, B:89:0x04f4, B:90:0x0569, B:95:0x0432, B:97:0x0457, B:99:0x045f, B:101:0x0465, B:105:0x0478, B:106:0x048d, B:109:0x0499, B:112:0x04ae, B:123:0x04bf, B:114:0x04d2, B:116:0x04da, B:117:0x04e2, B:119:0x04e8, B:126:0x0484, B:131:0x0443, B:132:0x02e9, B:134:0x0316, B:135:0x0327, B:137:0x032e, B:139:0x0334, B:141:0x033e, B:143:0x0344, B:145:0x034a, B:147:0x0350, B:149:0x0355, B:154:0x037d, B:158:0x0382, B:159:0x0396, B:160:0x03a6, B:162:0x03b6, B:163:0x0506, B:165:0x0536, B:166:0x0539, B:167:0x054d, B:169:0x0551, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #3, #4, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(zzq zzqVar) {
        long j6;
        long j7;
        v5 R;
        long j8;
        int i6;
        r V;
        boolean z6;
        long j9;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        long j10;
        long j11;
        boolean z7;
        long j12;
        Object obj;
        long j13;
        boolean z8;
        boolean z9;
        int i7;
        a().h();
        g();
        t1.e.m(zzqVar);
        t1.e.g(zzqVar.f8911b);
        if (Q(zzqVar)) {
            l lVar = this.f8699c;
            R(lVar);
            v5 R2 = lVar.R(zzqVar.f8911b);
            if (R2 != null && TextUtils.isEmpty(R2.i0()) && !TextUtils.isEmpty(zzqVar.f8912e)) {
                R2.l(0L);
                l lVar2 = this.f8699c;
                R(lVar2);
                lVar2.p(R2);
                n4 n4Var = this.f8697a;
                R(n4Var);
                n4Var.A(zzqVar.f8911b);
            }
            if (!zzqVar.f8918k) {
                S(zzqVar);
                return;
            }
            long j14 = zzqVar.f8923p;
            if (j14 == 0) {
                j14 = c().a();
            }
            long j15 = j14;
            this.f8708l.A().r();
            int i8 = zzqVar.f8924q;
            if (i8 != 0 && i8 != 1) {
                b().w().c("Incorrect app type, assuming installed app. appId, appType", m3.z(zzqVar.f8911b), Integer.valueOf(i8));
                i8 = 0;
            }
            l lVar3 = this.f8699c;
            R(lVar3);
            lVar3.e0();
            try {
                l lVar4 = this.f8699c;
                R(lVar4);
                z9 X = lVar4.X(zzqVar.f8911b, "_npa");
                if (X != null && !"auto".equals(X.f8884b)) {
                    j6 = 1;
                    l lVar5 = this.f8699c;
                    R(lVar5);
                    R = lVar5.R((String) t1.e.m(zzqVar.f8911b));
                    if (R == null) {
                        j8 = j6;
                        if (h0().b0(zzqVar.f8912e, R.i0(), zzqVar.f8927t, R.b0())) {
                            b().w().b("New GMP App Id passed in. Removing cached database data. appId", m3.z(R.d0()));
                            l lVar6 = this.f8699c;
                            R(lVar6);
                            String d02 = R.d0();
                            lVar6.i();
                            lVar6.h();
                            t1.e.g(d02);
                            try {
                                SQLiteDatabase P = lVar6.P();
                                String[] strArr = {d02};
                                int delete = P.delete("events", "app_id=?", strArr) + P.delete("user_attributes", "app_id=?", strArr) + P.delete("conditional_properties", "app_id=?", strArr) + P.delete("apps", "app_id=?", strArr) + P.delete("raw_events", "app_id=?", strArr) + P.delete("raw_events_metadata", "app_id=?", strArr) + P.delete("event_filters", "app_id=?", strArr) + P.delete("property_filters", "app_id=?", strArr) + P.delete("audience_filter_values", "app_id=?", strArr) + P.delete("consent_settings", "app_id=?", strArr);
                                zzoh.zzc();
                                i6 = i8;
                                try {
                                    if (lVar6.f8546a.z().B(null, b3.D0)) {
                                        i7 = delete + P.delete("default_event_params", "app_id=?", strArr);
                                    } else {
                                        i7 = delete;
                                    }
                                    if (i7 > 0) {
                                        lVar6.f8546a.b().v().c("Deleted application data. app, records", d02, Integer.valueOf(i7));
                                    }
                                } catch (SQLiteException e6) {
                                    e = e6;
                                    lVar6.f8546a.b().r().c("Error deleting application data. appId, error", m3.z(d02), e);
                                    R = null;
                                    if (R != null) {
                                    }
                                    S(zzqVar);
                                    if (i6 != 0) {
                                    }
                                    if (V != null) {
                                    }
                                    l lVar7 = this.f8699c;
                                    R(lVar7);
                                    lVar7.o();
                                    l lVar8 = this.f8699c;
                                    R(lVar8);
                                    lVar8.f0();
                                }
                            } catch (SQLiteException e7) {
                                e = e7;
                                i6 = i8;
                            }
                            R = null;
                            if (R != null) {
                                if (R.L() != -2147483648L) {
                                    j13 = -2147483648L;
                                    if (R.L() != zzqVar.f8920m) {
                                        z8 = true;
                                        String g02 = R.g0();
                                        if (R.L() != j13 && g02 != null && !g02.equals(zzqVar.f8913f)) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (z8 | z9) {
                                            Bundle bundle = new Bundle();
                                            bundle.putString("_pv", g02);
                                            zzaw zzawVar = new zzaw("_au", new zzau(bundle), "auto", j15);
                                            j15 = j15;
                                            j(zzawVar, zzqVar);
                                        }
                                    }
                                } else {
                                    j13 = -2147483648L;
                                }
                                z8 = false;
                                String g022 = R.g0();
                                if (R.L() != j13) {
                                }
                                z9 = false;
                                if (z8 | z9) {
                                }
                            }
                            S(zzqVar);
                            if (i6 != 0) {
                                l lVar9 = this.f8699c;
                                R(lVar9);
                                V = lVar9.V(zzqVar.f8911b, "_f");
                                z6 = false;
                            } else {
                                l lVar10 = this.f8699c;
                                R(lVar10);
                                V = lVar10.V(zzqVar.f8911b, "_v");
                                z6 = true;
                            }
                            if (V != null) {
                                long j16 = ((j15 / 3600000) + j8) * 3600000;
                                if (!z6) {
                                    B(new zzlc("_fot", j15, Long.valueOf(j16), "auto"), zzqVar);
                                    a().h();
                                    e4 e4Var = (e4) t1.e.m(this.f8707k);
                                    String str = zzqVar.f8911b;
                                    if (str == null || str.isEmpty()) {
                                        j9 = j15;
                                        e4Var.f8219a.b().y().a("Install Referrer Reporter was called with invalid app package name");
                                    } else {
                                        e4Var.f8219a.a().h();
                                        if (!e4Var.a()) {
                                            e4Var.f8219a.b().u().a("Install Referrer Reporter is not available");
                                            j9 = j15;
                                        } else {
                                            d4 d4Var = new d4(e4Var, str);
                                            e4Var.f8219a.a().h();
                                            Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                            j9 = j15;
                                            intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                            PackageManager packageManager = e4Var.f8219a.f().getPackageManager();
                                            if (packageManager == null) {
                                                e4Var.f8219a.b().y().a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                            } else {
                                                List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 0);
                                                if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
                                                    ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                                                    if (serviceInfo != null) {
                                                        String str2 = serviceInfo.packageName;
                                                        if (serviceInfo.name != null && "com.android.vending".equals(str2) && e4Var.a()) {
                                                            try {
                                                                boolean a7 = z1.a.b().a(e4Var.f8219a.f(), new Intent(intent), d4Var, 1);
                                                                k3 v6 = e4Var.f8219a.b().v();
                                                                if (true == a7) {
                                                                    obj = "available";
                                                                } else {
                                                                    obj = "not available";
                                                                }
                                                                v6.b("Install Referrer Service is", obj);
                                                            } catch (RuntimeException e8) {
                                                                e4Var.f8219a.b().r().b("Exception occurred while binding to Install Referrer Service", e8.getMessage());
                                                            }
                                                        } else {
                                                            e4Var.f8219a.b().w().a("Play Store version 8.3.73 or higher required for Install Referrer");
                                                        }
                                                    }
                                                } else {
                                                    e4Var.f8219a.b().u().a("Play Service for fetching Install Referrer is unavailable on device");
                                                }
                                            }
                                        }
                                    }
                                    a().h();
                                    g();
                                    Bundle bundle2 = new Bundle();
                                    long j17 = j8;
                                    bundle2.putLong("_c", j17);
                                    bundle2.putLong("_r", j17);
                                    bundle2.putLong("_uwa", 0L);
                                    bundle2.putLong("_pfo", 0L);
                                    bundle2.putLong("_sys", 0L);
                                    bundle2.putLong("_sysu", 0L);
                                    bundle2.putLong("_et", j17);
                                    if (zzqVar.f8926s) {
                                        bundle2.putLong("_dac", j17);
                                    }
                                    String str3 = (String) t1.e.m(zzqVar.f8911b);
                                    l lVar11 = this.f8699c;
                                    R(lVar11);
                                    t1.e.g(str3);
                                    lVar11.h();
                                    lVar11.i();
                                    long L = lVar11.L(str3, "first_open_count");
                                    if (this.f8708l.f().getPackageManager() == null) {
                                        b().r().b("PackageManager is null, first open report might be inaccurate. appId", m3.z(str3));
                                    } else {
                                        try {
                                            packageInfo = c2.c.a(this.f8708l.f()).e(str3, 0);
                                        } catch (PackageManager.NameNotFoundException e9) {
                                            b().r().c("Package info is null, first open report might be inaccurate. appId", m3.z(str3), e9);
                                            packageInfo = null;
                                        }
                                        if (packageInfo != null) {
                                            long j18 = packageInfo.firstInstallTime;
                                            if (j18 != 0) {
                                                if (j18 != packageInfo.lastUpdateTime) {
                                                    applicationInfo = null;
                                                    if (U().B(null, b3.f8069d0)) {
                                                        if (L == 0) {
                                                            bundle2.putLong("_uwa", 1L);
                                                            z7 = false;
                                                            j11 = 0;
                                                        }
                                                    } else {
                                                        bundle2.putLong("_uwa", 1L);
                                                    }
                                                    j11 = L;
                                                    z7 = false;
                                                } else {
                                                    applicationInfo = null;
                                                    j11 = L;
                                                    z7 = true;
                                                }
                                                if (true != z7) {
                                                    j12 = 0;
                                                } else {
                                                    j12 = 1;
                                                }
                                                Long valueOf = Long.valueOf(j12);
                                                long j19 = j9;
                                                j9 = j19;
                                                B(new zzlc("_fi", j19, valueOf, "auto"), zzqVar);
                                                L = j11;
                                                applicationInfo = c2.c.a(this.f8708l.f()).c(str3, 0);
                                                if (applicationInfo != null) {
                                                    if ((applicationInfo.flags & 1) != 0) {
                                                        j10 = 1;
                                                        bundle2.putLong("_sys", 1L);
                                                    } else {
                                                        j10 = 1;
                                                    }
                                                    if ((applicationInfo.flags & 128) != 0) {
                                                        bundle2.putLong("_sysu", j10);
                                                    }
                                                }
                                            }
                                        }
                                        applicationInfo = null;
                                        applicationInfo = c2.c.a(this.f8708l.f()).c(str3, 0);
                                        if (applicationInfo != null) {
                                        }
                                    }
                                    if (L >= 0) {
                                        bundle2.putLong("_pfo", L);
                                    }
                                    l(new zzaw("_f", new zzau(bundle2), "auto", j9), zzqVar);
                                } else {
                                    B(new zzlc("_fvt", j15, Long.valueOf(j16), "auto"), zzqVar);
                                    a().h();
                                    g();
                                    Bundle bundle3 = new Bundle();
                                    bundle3.putLong("_c", 1L);
                                    bundle3.putLong("_r", 1L);
                                    bundle3.putLong("_et", 1L);
                                    if (zzqVar.f8926s) {
                                        bundle3.putLong("_dac", 1L);
                                    }
                                    l(new zzaw("_v", new zzau(bundle3), "auto", j15), zzqVar);
                                }
                            } else if (zzqVar.f8919l) {
                                l(new zzaw("_cd", new zzau(new Bundle()), "auto", j15), zzqVar);
                            }
                            l lVar72 = this.f8699c;
                            R(lVar72);
                            lVar72.o();
                            l lVar82 = this.f8699c;
                            R(lVar82);
                            lVar82.f0();
                        }
                    } else {
                        j8 = j6;
                    }
                    i6 = i8;
                    if (R != null) {
                    }
                    S(zzqVar);
                    if (i6 != 0) {
                    }
                    if (V != null) {
                    }
                    l lVar722 = this.f8699c;
                    R(lVar722);
                    lVar722.o();
                    l lVar822 = this.f8699c;
                    R(lVar822);
                    lVar822.f0();
                }
                if (zzqVar.f8928u != null) {
                    if (true != zzqVar.f8928u.booleanValue()) {
                        j7 = 0;
                    } else {
                        j7 = 1;
                    }
                    j6 = 1;
                    zzlc zzlcVar = new zzlc("_npa", j15, Long.valueOf(j7), "auto");
                    if (X == null || !X.f8887e.equals(zzlcVar.f8907g)) {
                        B(zzlcVar, zzqVar);
                    }
                } else {
                    j6 = 1;
                    if (X != null) {
                        u(new zzlc("_npa", j15, null, "auto"), zzqVar);
                    }
                }
                l lVar52 = this.f8699c;
                R(lVar52);
                R = lVar52.R((String) t1.e.m(zzqVar.f8911b));
                if (R == null) {
                }
                i6 = i8;
                if (R != null) {
                }
                S(zzqVar);
                if (i6 != 0) {
                }
                if (V != null) {
                }
                l lVar7222 = this.f8699c;
                R(lVar7222);
                lVar7222.o();
                l lVar8222 = this.f8699c;
                R(lVar8222);
                lVar8222.f0();
            } catch (Throwable th) {
                l lVar12 = this.f8699c;
                R(lVar12);
                lVar12.f0();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void r() {
        this.f8713q++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void s(zzac zzacVar) {
        zzq I = I((String) t1.e.m(zzacVar.f8888b));
        if (I != null) {
            t(zzacVar, I);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void t(zzac zzacVar, zzq zzqVar) {
        Bundle bundle;
        t1.e.m(zzacVar);
        t1.e.g(zzacVar.f8888b);
        t1.e.m(zzacVar.f8890f);
        t1.e.g(zzacVar.f8890f.f8905e);
        a().h();
        g();
        if (!Q(zzqVar)) {
            return;
        }
        if (zzqVar.f8918k) {
            l lVar = this.f8699c;
            R(lVar);
            lVar.e0();
            try {
                S(zzqVar);
                String str = (String) t1.e.m(zzacVar.f8888b);
                l lVar2 = this.f8699c;
                R(lVar2);
                zzac S = lVar2.S(str, zzacVar.f8890f.f8905e);
                if (S != null) {
                    b().q().c("Removing conditional user property", zzacVar.f8888b, this.f8708l.D().f(zzacVar.f8890f.f8905e));
                    l lVar3 = this.f8699c;
                    R(lVar3);
                    lVar3.J(str, zzacVar.f8890f.f8905e);
                    if (S.f8892h) {
                        l lVar4 = this.f8699c;
                        R(lVar4);
                        lVar4.m(str, zzacVar.f8890f.f8905e);
                    }
                    zzaw zzawVar = zzacVar.f8898n;
                    if (zzawVar != null) {
                        zzau zzauVar = zzawVar.f8901e;
                        if (zzauVar != null) {
                            bundle = zzauVar.v0();
                        } else {
                            bundle = null;
                        }
                        D((zzaw) t1.e.m(h0().w0(str, ((zzaw) t1.e.m(zzacVar.f8898n)).f8900b, bundle, S.f8889e, zzacVar.f8898n.f8903g, true, true)), zzqVar);
                    }
                } else {
                    b().w().c("Conditional user property doesn't exist", m3.z(zzacVar.f8888b), this.f8708l.D().f(zzacVar.f8890f.f8905e));
                }
                l lVar5 = this.f8699c;
                R(lVar5);
                lVar5.o();
                l lVar6 = this.f8699c;
                R(lVar6);
                lVar6.f0();
                return;
            } catch (Throwable th) {
                l lVar7 = this.f8699c;
                R(lVar7);
                lVar7.f0();
                throw th;
            }
        }
        S(zzqVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void u(zzlc zzlcVar, zzq zzqVar) {
        long j6;
        a().h();
        g();
        if (!Q(zzqVar)) {
            return;
        }
        if (!zzqVar.f8918k) {
            S(zzqVar);
            return;
        }
        if ("_npa".equals(zzlcVar.f8905e) && zzqVar.f8928u != null) {
            b().q().a("Falling back to manifest metadata value for ad personalization");
            long a7 = c().a();
            if (true != zzqVar.f8928u.booleanValue()) {
                j6 = 0;
            } else {
                j6 = 1;
            }
            B(new zzlc("_npa", a7, Long.valueOf(j6), "auto"), zzqVar);
            return;
        }
        b().q().b("Removing user property", this.f8708l.D().f(zzlcVar.f8905e));
        l lVar = this.f8699c;
        R(lVar);
        lVar.e0();
        try {
            S(zzqVar);
            if ("_id".equals(zzlcVar.f8905e)) {
                l lVar2 = this.f8699c;
                R(lVar2);
                lVar2.m((String) t1.e.m(zzqVar.f8911b), "_lair");
            }
            l lVar3 = this.f8699c;
            R(lVar3);
            lVar3.m((String) t1.e.m(zzqVar.f8911b), zzlcVar.f8905e);
            l lVar4 = this.f8699c;
            R(lVar4);
            lVar4.o();
            b().q().b("User property removed", this.f8708l.D().f(zzlcVar.f8905e));
            l lVar5 = this.f8699c;
            R(lVar5);
            lVar5.f0();
        } catch (Throwable th) {
            l lVar6 = this.f8699c;
            R(lVar6);
            lVar6.f0();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v(zzq zzqVar) {
        if (this.f8720x != null) {
            ArrayList arrayList = new ArrayList();
            this.f8721y = arrayList;
            arrayList.addAll(this.f8720x);
        }
        l lVar = this.f8699c;
        R(lVar);
        String str = (String) t1.e.m(zzqVar.f8911b);
        t1.e.g(str);
        lVar.h();
        lVar.i();
        try {
            SQLiteDatabase P = lVar.P();
            String[] strArr = {str};
            int delete = P.delete("apps", "app_id=?", strArr) + P.delete("events", "app_id=?", strArr) + P.delete("user_attributes", "app_id=?", strArr) + P.delete("conditional_properties", "app_id=?", strArr) + P.delete("raw_events", "app_id=?", strArr) + P.delete("raw_events_metadata", "app_id=?", strArr) + P.delete("queue", "app_id=?", strArr) + P.delete("audience_filter_values", "app_id=?", strArr) + P.delete("main_event_params", "app_id=?", strArr) + P.delete("default_event_params", "app_id=?", strArr);
            if (delete > 0) {
                lVar.f8546a.b().v().c("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e6) {
            lVar.f8546a.b().r().c("Error resetting analytics data. appId, error", m3.z(str), e6);
        }
        if (zzqVar.f8918k) {
            q(zzqVar);
        }
    }

    public final void w(String str, f7 f7Var) {
        a().h();
        String str2 = this.D;
        if (str2 != null && !str2.equals(str) && f7Var == null) {
            return;
        }
        this.D = str;
        this.C = f7Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void x() {
        a().h();
        l lVar = this.f8699c;
        R(lVar);
        lVar.h0();
        if (this.f8705i.f8556g.a() == 0) {
            this.f8705i.f8556g.b(c().a());
        }
        M();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void y(zzac zzacVar) {
        zzq I = I((String) t1.e.m(zzacVar.f8888b));
        if (I != null) {
            z(zzacVar, I);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void z(zzac zzacVar, zzq zzqVar) {
        t1.e.m(zzacVar);
        t1.e.g(zzacVar.f8888b);
        t1.e.m(zzacVar.f8889e);
        t1.e.m(zzacVar.f8890f);
        t1.e.g(zzacVar.f8890f.f8905e);
        a().h();
        g();
        if (!Q(zzqVar)) {
            return;
        }
        if (!zzqVar.f8918k) {
            S(zzqVar);
            return;
        }
        zzac zzacVar2 = new zzac(zzacVar);
        boolean z6 = false;
        zzacVar2.f8892h = false;
        l lVar = this.f8699c;
        R(lVar);
        lVar.e0();
        try {
            l lVar2 = this.f8699c;
            R(lVar2);
            zzac S = lVar2.S((String) t1.e.m(zzacVar2.f8888b), zzacVar2.f8890f.f8905e);
            if (S != null && !S.f8889e.equals(zzacVar2.f8889e)) {
                b().w().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.f8708l.D().f(zzacVar2.f8890f.f8905e), zzacVar2.f8889e, S.f8889e);
            }
            if (S != null && S.f8892h) {
                zzacVar2.f8889e = S.f8889e;
                zzacVar2.f8891g = S.f8891g;
                zzacVar2.f8895k = S.f8895k;
                zzacVar2.f8893i = S.f8893i;
                zzacVar2.f8896l = S.f8896l;
                zzacVar2.f8892h = true;
                zzlc zzlcVar = zzacVar2.f8890f;
                zzacVar2.f8890f = new zzlc(zzlcVar.f8905e, S.f8890f.f8906f, zzlcVar.t0(), S.f8890f.f8909i);
            } else if (TextUtils.isEmpty(zzacVar2.f8893i)) {
                zzlc zzlcVar2 = zzacVar2.f8890f;
                zzacVar2.f8890f = new zzlc(zzlcVar2.f8905e, zzacVar2.f8891g, zzlcVar2.t0(), zzacVar2.f8890f.f8909i);
                zzacVar2.f8892h = true;
                z6 = true;
            }
            if (zzacVar2.f8892h) {
                zzlc zzlcVar3 = zzacVar2.f8890f;
                z9 z9Var = new z9((String) t1.e.m(zzacVar2.f8888b), zzacVar2.f8889e, zzlcVar3.f8905e, zzlcVar3.f8906f, t1.e.m(zzlcVar3.t0()));
                l lVar3 = this.f8699c;
                R(lVar3);
                if (lVar3.x(z9Var)) {
                    b().q().d("User property updated immediately", zzacVar2.f8888b, this.f8708l.D().f(z9Var.f8885c), z9Var.f8887e);
                } else {
                    b().r().d("(2)Too many active user properties, ignoring", m3.z(zzacVar2.f8888b), this.f8708l.D().f(z9Var.f8885c), z9Var.f8887e);
                }
                if (z6 && zzacVar2.f8896l != null) {
                    D(new zzaw(zzacVar2.f8896l, zzacVar2.f8891g), zzqVar);
                }
            }
            l lVar4 = this.f8699c;
            R(lVar4);
            if (lVar4.w(zzacVar2)) {
                b().q().d("Conditional property added", zzacVar2.f8888b, this.f8708l.D().f(zzacVar2.f8890f.f8905e), zzacVar2.f8890f.t0());
            } else {
                b().r().d("Too many conditional properties, ignoring", m3.z(zzacVar2.f8888b), this.f8708l.D().f(zzacVar2.f8890f.f8905e), zzacVar2.f8890f.t0());
            }
            l lVar5 = this.f8699c;
            R(lVar5);
            lVar5.o();
            l lVar6 = this.f8699c;
            R(lVar6);
            lVar6.f0();
        } catch (Throwable th) {
            l lVar7 = this.f8699c;
            R(lVar7);
            lVar7.f0();
            throw th;
        }
    }
}
