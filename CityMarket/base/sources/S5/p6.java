package S5;

import android.app.BroadcastOptions;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.AbstractC1606d5;
import com.google.android.gms.internal.measurement.C1574b7;
import com.google.android.gms.internal.measurement.C1575b8;
import com.google.android.gms.internal.measurement.C1603d2;
import com.google.android.gms.internal.measurement.C1605d4;
import com.google.android.gms.internal.measurement.C1610d9;
import com.google.android.gms.internal.measurement.C1627e9;
import com.google.android.gms.internal.measurement.C1640f5;
import com.google.android.gms.internal.measurement.C1644f9;
import com.google.android.gms.internal.measurement.C1777n7;
import com.google.android.gms.internal.measurement.C1795o8;
import com.google.android.gms.internal.measurement.C1812p8;
import com.google.android.gms.internal.measurement.C1878t7;
import com.google.android.gms.internal.measurement.C1894u6;
import com.google.android.gms.internal.measurement.C1895u7;
import com.google.android.gms.internal.measurement.C1911v6;
import com.google.android.gms.internal.measurement.C1912v7;
import com.google.android.gms.internal.measurement.C1928w6;
import com.google.android.gms.internal.measurement.C1945x6;
import com.google.android.gms.internal.measurement.C1959y3;
import com.google.android.gms.internal.measurement.E8;
import com.google.android.gms.internal.measurement.F8;
import com.google.android.gms.internal.measurement.I8;
import com.google.android.gms.internal.measurement.InterfaceC1622e4;
import com.google.android.gms.internal.measurement.InterfaceC1976z3;
import com.google.android.gms.internal.measurement.J8;
import com.google.android.gms.internal.measurement.N8;
import com.google.android.gms.internal.measurement.P7;
import com.google.android.gms.internal.measurement.P8;
import com.google.android.gms.internal.measurement.Q6;
import com.google.android.gms.internal.measurement.Q8;
import com.google.android.gms.internal.measurement.R6;
import com.google.android.gms.internal.measurement.R8;
import com.google.android.gms.internal.measurement.T7;
import com.google.android.gms.internal.measurement.V6;
import com.google.android.gms.internal.measurement.V7;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.internal.measurement.zzfe;
import com.google.android.gms.internal.measurement.zzfg;
import com.google.android.gms.internal.measurement.zzhc;
import com.google.mlkit.common.MlKitException;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.medallia.digital.mobilesdk.C2527f4;
import io.flutter.plugins.firebase.analytics.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class p6 implements X3 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static volatile p6 f7493L;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ArrayList f7494A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public long f7495B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final HashMap f7496C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final HashMap f7497D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final HashMap f7498E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public C1574b7 f7500G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f7501H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public C1085f6 f7502I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public long f7503J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1151o3 f7505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S2 f7506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.internal.measurement.G6 f7507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public U2 f7508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C1878t7 f7509e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C1070e f7510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t6 f7511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public X4 f7512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public K5 f7513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C1053b6 f7514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final R6 f7515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C1066d3 f7516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1178s3 f7517m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f7519o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f7520p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f7522r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f7523s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7524t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f7525u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7526v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7527w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public FileLock f7528x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public FileChannel f7529y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ArrayList f7530z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f7518n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f7521q = -4611686018427387904L;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final HashMap f7499F = new HashMap();

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final C1109i6 f7504K = new C1109i6(this);

    public p6(q6 q6Var, C1178s3 c1178s3) {
        C3247p.h(q6Var);
        this.f7517m = C1178s3.a(q6Var.f7543a, null, null, null);
        this.f7495B = -1L;
        this.f7514j = new C1053b6(this);
        t6 t6Var = new t6(this);
        t6Var.j();
        this.f7511g = t6Var;
        S2 s10 = new S2(this);
        s10.j();
        this.f7506b = s10;
        C1151o3 c1151o3 = new C1151o3(this);
        c1151o3.j();
        this.f7505a = c1151o3;
        this.f7515k = new R6(this);
        this.f7496C = new HashMap();
        this.f7497D = new HashMap();
        this.f7498E = new HashMap();
        e().q(new RunnableC1061c6(this, q6Var));
    }

    public static p6 B(Context context) {
        C3247p.h(context);
        C3247p.h(context.getApplicationContext());
        if (f7493L == null) {
            synchronized (p6.class) {
                try {
                    if (f7493L == null) {
                        f7493L = new p6(new q6(context), null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f7493L;
    }

    public static final void C(E8 e10, int i10, String str) {
        List listS = e10.s();
        for (int i11 = 0; i11 < listS.size(); i11++) {
            if ("_err".equals(((J8) listS.get(i11)).z())) {
                return;
            }
        }
        I8 i8K = J8.K();
        i8K.s("_err");
        i8K.u(i10);
        J8 j10 = (J8) i8K.p();
        I8 i8K2 = J8.K();
        i8K2.s("_ev");
        i8K2.t(str);
        J8 j11 = (J8) i8K2.p();
        e10.v(j10);
        e10.v(j11);
    }

    public static final void D(E8 e10, @NonNull String str) {
        List listS = e10.s();
        for (int i10 = 0; i10 < listS.size(); i10++) {
            if (str.equals(((J8) listS.get(i10)).z())) {
                e10.x(i10);
                return;
            }
        }
    }

    public static final boolean U(E6 e10) {
        return !TextUtils.isEmpty(e10.f6839b);
    }

    public static final void V(Z5 z10) {
        if (z10 == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (!z10.f7180c) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(z10.getClass())));
        }
    }

    public static final Boolean e0(E6 e10) {
        Boolean bool = e10.f6853p;
        String str = e10.f6831C;
        if (!TextUtils.isEmpty(str)) {
            int iOrdinal = C1894u6.a(str).f18409a.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return null;
            }
            if (iOrdinal == 2) {
                return Boolean.TRUE;
            }
            if (iOrdinal == 3) {
                return Boolean.FALSE;
            }
        }
        return bool;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004f A[PHI: r11
      0x004f: PHI (r11v12 int) = (r11v2 int), (r11v0 int) binds: [B:15:0x0051, B:12:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:54:0x0168 A[Catch: all -> 0x0067, TryCatch #1 {all -> 0x0067, blocks: (B:8:0x0038, B:18:0x0056, B:55:0x016b, B:26:0x0074, B:31:0x00d0, B:30:0x00be, B:32:0x00d5, B:36:0x00ec, B:40:0x0102, B:42:0x011a, B:44:0x0135, B:46:0x013e, B:48:0x0144, B:49:0x0148, B:51:0x0151, B:53:0x0160, B:54:0x0168, B:43:0x0126, B:37:0x00f3, B:39:0x00fc), top: B:64:0x0038, outer: #0 }] */
    public final void A(String str, int i10, Throwable th, byte[] bArr, Map map) {
        boolean z10;
        S2 s10 = this.f7506b;
        e().g();
        m0();
        C3247p.e(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.f7525u = false;
                P();
                throw th2;
            }
        }
        L2 l9 = c().f7003n;
        Integer numValueOf = Integer.valueOf(bArr.length);
        l9.b(numValueOf, "onConfigFetched. Response size");
        t6 t6Var = this.f7511g;
        V(t6Var);
        t6Var.p(map);
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        g10.W();
        try {
            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
            V(g11);
            C1097h2 c1097h2N0 = g11.n0(str);
            if (i10 == 200 || i10 == 204) {
                if (th == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else if (i10 == 304) {
                i10 = 304;
                if (th == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (c1097h2N0 == null) {
                c().f6998i.b(N2.p(str), "App does not exist in onConfigFetched. appId");
            } else {
                C1151o3 c1151o3 = this.f7505a;
                if (z10 || i10 == 404) {
                    k0();
                    String strV = t6.v("Last-Modified", map);
                    k0();
                    String strV2 = t6.v("ETag", map);
                    if (i10 == 404 || i10 == 304) {
                        V(c1151o3);
                        if (c1151o3.s(str) == null) {
                            V(c1151o3);
                            c1151o3.t(str, null, null, null);
                        }
                    } else {
                        V(c1151o3);
                        c1151o3.t(str, bArr, strV, strV2);
                    }
                    d().getClass();
                    c1097h2N0.f(System.currentTimeMillis());
                    com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                    V(g12);
                    g12.m(c1097h2N0, false);
                    if (i10 == 404) {
                        c().f7000k.b(str, "Config not found. Using empty config. appId");
                    } else {
                        c().f7003n.c(Integer.valueOf(i10), numValueOf, "Successfully fetched config. Got network response. code, size");
                    }
                    V(s10);
                    if (s10.l() && N()) {
                        r();
                    } else {
                        V(s10);
                        if (s10.l()) {
                            com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
                            V(g13);
                            if (g13.r(c1097h2N0.H())) {
                                u(c1097h2N0.H());
                            } else {
                                O();
                            }
                        } else {
                            O();
                        }
                    }
                } else {
                    d().getClass();
                    c1097h2N0.g(System.currentTimeMillis());
                    com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
                    V(g14);
                    g14.m(c1097h2N0, false);
                    c().f7003n.c(Integer.valueOf(i10), th, "Fetching config failed. code, error");
                    V(c1151o3);
                    c1151o3.g();
                    c1151o3.f7475n.put(str, null);
                    X2 x10 = this.f7513i.f6962i;
                    d().getClass();
                    x10.b(System.currentTimeMillis());
                    if (i10 == 503 || i10 == 429) {
                        X2 x11 = this.f7513i.f6960g;
                        d().getClass();
                        x11.b(System.currentTimeMillis());
                    }
                    O();
                }
            }
            com.google.android.gms.internal.measurement.G6 g15 = this.f7507c;
            V(g15);
            g15.X();
            com.google.android.gms.internal.measurement.G6 g16 = this.f7507c;
            V(g16);
            g16.Y();
            this.f7525u = false;
            P();
        } catch (Throwable th3) {
            com.google.android.gms.internal.measurement.G6 g17 = this.f7507c;
            V(g17);
            g17.Y();
            throw th3;
        }
    }

    public final int E(String str, C1911v6 c1911v6) {
        zzfg zzfgVar;
        zzfe zzfeVarL;
        C1151o3 c1151o3 = this.f7505a;
        if (c1151o3.x(str) == null) {
            c1911v6.b(zzfg.AD_PERSONALIZATION, zzfb.FAILSAFE);
            return 1;
        }
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C1097h2 c1097h2N0 = g10.n0(str);
        if (c1097h2N0 != null) {
            if (C1894u6.a(c1097h2N0.s()).f18409a == zzfe.POLICY && (zzfeVarL = c1151o3.l(str, (zzfgVar = zzfg.AD_PERSONALIZATION))) != zzfe.UNINITIALIZED) {
                c1911v6.b(zzfgVar, zzfb.REMOTE_ENFORCED_DEFAULT);
                return zzfeVarL == zzfe.GRANTED ? 0 : 1;
            }
        }
        zzfg zzfgVar2 = zzfg.AD_PERSONALIZATION;
        c1911v6.b(zzfgVar2, zzfb.REMOTE_DEFAULT);
        return c1151o3.w(str, zzfgVar2) ? 0 : 1;
    }

    public final HashMap F(F8 f10) {
        Serializable serializableB;
        HashMap map = new HashMap();
        k0();
        HashMap map2 = new HashMap();
        for (J8 j10 : f10.B()) {
            if (j10.z().startsWith("gad_") && (serializableB = t6.B(j10)) != null) {
                map2.put(j10.z(), serializableB);
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    public final void G() {
        e().g();
        C1085f6 c1085f6 = this.f7502I;
        C1178s3 c1178s3 = this.f7517m;
        if (c1085f6 == null) {
            this.f7502I = new C1085f6(this, c1178s3);
        }
        if (this.f7502I.c()) {
            return;
        }
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        if (g10.q(null, V5.t(zzhc.SGTM_CLIENT), 1).isEmpty()) {
            return;
        }
        d().getClass();
        long jMax = Math.max(0L, ((Long) C1198v2.f7690O.a(null)).longValue() - (SystemClock.elapsedRealtime() - this.f7503J));
        N2 n2C = c();
        n2C.f7003n.b(Long.valueOf(jMax), "[sgtm] Scheduling process next sGTM batch runnable, delay in ms");
        if (this.f7502I == null) {
            this.f7502I = new C1085f6(this, c1178s3);
        }
        this.f7502I.b(jMax);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x035c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0377 A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0385 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x03a7 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x03b5 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:131:0x040e  */
    /* JADX WARN: Code duplicated, block: B:133:0x0413 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0472 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0476  */
    /* JADX WARN: Code duplicated, block: B:146:0x04dc A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x04ea A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x04f3 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:155:0x0503 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0505 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0509  */
    /* JADX WARN: Code duplicated, block: B:158:0x050a A[DONT_INVERT, PHI: r5
      0x050a: PHI (r5v147 com.google.android.gms.internal.measurement.I8) = (r5v146 com.google.android.gms.internal.measurement.I8), (r5v153 com.google.android.gms.internal.measurement.I8) binds: [B:154:0x0501, B:157:0x0509] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:159:0x050c A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x052b A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:299:0x08e9 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x08f3 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x08f9 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x0902  */
    /* JADX WARN: Code duplicated, block: B:385:0x0c14 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:387:0x0c29 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:394:0x0c52 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:396:0x0c5e A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:397:0x0c6b A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:399:0x0c84 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:401:0x0c8c A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:402:0x0c9e  */
    /* JADX WARN: Code duplicated, block: B:409:0x0d10 A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:414:0x0d8d A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:417:0x0dab A[Catch: all -> 0x0050, SQLiteException -> 0x0dc1, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x0dc1, blocks: (B:415:0x0d9a, B:417:0x0dab), top: B:449:0x0d9a, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:427:0x0e0d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:428:0x0e0f A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:432:0x0e3f A[Catch: all -> 0x0050, TryCatch #1 {all -> 0x0050, blocks: (B:3:0x0015, B:6:0x0022, B:8:0x002e, B:10:0x003a, B:19:0x0054, B:23:0x0063, B:25:0x0076, B:28:0x007f, B:29:0x00a9, B:32:0x00cb, B:35:0x00f1, B:37:0x0103, B:39:0x0115, B:40:0x012a, B:42:0x0163, B:45:0x017a, B:47:0x0184, B:254:0x07eb, B:49:0x01b3, B:52:0x01c9, B:54:0x01cf, B:56:0x01d5, B:69:0x0210, B:71:0x0222, B:74:0x0242, B:76:0x0248, B:78:0x0258, B:80:0x0266, B:82:0x0276, B:83:0x0283, B:84:0x0286, B:86:0x0290, B:87:0x02a0, B:89:0x02bd, B:91:0x02d2, B:93:0x02de, B:95:0x02ee, B:96:0x02f8, B:99:0x0303, B:100:0x030d, B:103:0x0315, B:106:0x0326, B:107:0x0329, B:109:0x0340, B:162:0x0544, B:163:0x0547, B:166:0x0553, B:169:0x0564, B:171:0x0575, B:173:0x0581, B:208:0x0655, B:210:0x065b, B:212:0x0661, B:214:0x0677, B:218:0x069d, B:215:0x067b, B:217:0x0688, B:219:0x06a9, B:221:0x06af, B:222:0x06bb, B:224:0x06c1, B:226:0x06d1, B:228:0x06db, B:229:0x06ec, B:231:0x06f2, B:232:0x070d, B:234:0x0713, B:235:0x0731, B:236:0x0740, B:241:0x076b, B:238:0x0749, B:240:0x0757, B:242:0x0774, B:243:0x0795, B:245:0x079b, B:247:0x07ae, B:248:0x07bb, B:249:0x07bf, B:251:0x07c5, B:253:0x07d5, B:178:0x05aa, B:181:0x05bc, B:184:0x05cf, B:186:0x05e0, B:188:0x05ec, B:191:0x0601, B:194:0x0611, B:196:0x061b, B:198:0x0625, B:201:0x0630, B:203:0x0636, B:205:0x0646, B:206:0x0651, B:117:0x0369, B:120:0x0377, B:122:0x0385, B:127:0x03d8, B:123:0x03a7, B:125:0x03b5, B:130:0x03e2, B:133:0x0413, B:134:0x043b, B:136:0x0472, B:138:0x0478, B:141:0x0484, B:143:0x04bb, B:144:0x04d6, B:146:0x04dc, B:148:0x04ea, B:153:0x04ff, B:150:0x04f3, B:156:0x0505, B:159:0x050c, B:160:0x052b, B:58:0x01db, B:60:0x01e6, B:62:0x01f2, B:64:0x01f8, B:68:0x0203, B:259:0x080c, B:261:0x081a, B:289:0x08be, B:265:0x0824, B:267:0x0838, B:270:0x0849, B:272:0x085b, B:274:0x0867, B:288:0x08b3, B:277:0x0873, B:279:0x087d, B:282:0x088e, B:284:0x08a0, B:286:0x08ac, B:293:0x08ca, B:295:0x08d8, B:297:0x08e1, B:309:0x0915, B:299:0x08e9, B:301:0x08f3, B:303:0x08f9, B:306:0x0905, B:308:0x090f, B:310:0x0917, B:311:0x0923, B:314:0x092b, B:316:0x093d, B:317:0x0948, B:319:0x0950, B:323:0x097c, B:325:0x0996, B:327:0x09ab, B:329:0x09c5, B:331:0x09da, B:332:0x09ff, B:334:0x0a05, B:336:0x0a19, B:337:0x0a27, B:339:0x0a37, B:340:0x0a45, B:341:0x0a48, B:343:0x0a8a, B:345:0x0a90, B:351:0x0ab7, B:353:0x0abf, B:354:0x0add, B:356:0x0ae3, B:357:0x0af7, B:359:0x0b4f, B:360:0x0b52, B:362:0x0b62, B:383:0x0c0e, B:385:0x0c14, B:387:0x0c29, B:388:0x0c2c, B:390:0x0c3c, B:393:0x0c43, B:399:0x0c84, B:401:0x0c8c, B:403:0x0c9f, B:405:0x0cbe, B:407:0x0cfd, B:410:0x0d31, B:411:0x0d35, B:412:0x0d3f, B:414:0x0d8d, B:415:0x0d9a, B:417:0x0dab, B:421:0x0dc3, B:423:0x0dda, B:409:0x0d10, B:394:0x0c52, B:396:0x0c5e, B:397:0x0c6b, B:424:0x0df0, B:425:0x0e07, B:428:0x0e0f, B:429:0x0e14, B:430:0x0e24, B:432:0x0e3f, B:433:0x0e5a, B:434:0x0e62, B:439:0x0e81, B:438:0x0e6e, B:364:0x0b7c, B:366:0x0b84, B:368:0x0b94, B:370:0x0b9b, B:376:0x0bb1, B:378:0x0bb8, B:380:0x0bff, B:382:0x0c06, B:381:0x0c03, B:377:0x0bb5, B:369:0x0b98, B:346:0x0a9e, B:348:0x0aa4, B:350:0x0aaa, B:330:0x09d7, B:326:0x09a8, B:320:0x0955, B:322:0x095b, B:440:0x0e8a, B:22:0x005f), top: B:448:0x0015, inners: #0, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:474:0x03de A[EDGE_INSN: B:474:0x03de->B:128:0x03de BREAK  A[LOOP:9: B:117:0x0369->B:127:0x03d8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x0e14 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0201  */
    /* JADX WARN: Type inference failed for: r5v229 */
    /* JADX WARN: Type inference failed for: r5v230 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59, types: [boolean, int] */
    public final boolean H(long j10, String str) {
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        C1178s3 c1178s3;
        Q8 q10;
        boolean z12;
        int i12;
        int i13;
        com.google.android.gms.internal.measurement.G6 g6H0;
        ArrayList arrayList;
        StringBuilder sb2;
        int i14;
        int iDelete;
        com.google.android.gms.internal.measurement.G6 g6H1;
        C1575b8 c1575b8S;
        ?? r10;
        com.google.android.gms.internal.measurement.G6 g6H2;
        C1178s3 c1178s4;
        R8 r11;
        long jCurrentTimeMillis;
        long jK2;
        C1191u2 c1191u2;
        ContentValues contentValues;
        boolean zJ;
        J8 j8U;
        Long lValueOf;
        String str2;
        String str3;
        int i15;
        boolean z13;
        boolean z14;
        boolean z15;
        String str4;
        I8 i16;
        int i17;
        boolean z16;
        int i18;
        J8 j8U2;
        int i19;
        Q8 q11;
        int i20;
        int i21;
        int i22;
        int i23;
        String str5;
        int i24;
        String str6;
        int i25;
        String str7 = "_f";
        String str8 = "_ai";
        String str9 = "1";
        String str10 = "purchase";
        String str11 = "items";
        h0().W();
        try {
            C1777n7 c1777n7 = new C1777n7(this);
            boolean zIsEmpty = TextUtils.isEmpty(str);
            C1053b6 c1053b6 = this.f7514j;
            if (!zIsEmpty && f0().q(str, C1198v2.f7686M) && f0().q(str, C1198v2.f7688N)) {
                c1053b6.g();
                if (c1053b6.i(str).f7220c == zzhc.SGTM_CLIENT) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            h0().z(str, j10, z10 ? -1L : this.f7495B, c1777n7);
            ArrayList arrayList2 = c1777n7.f18180c;
            if (arrayList2 == null || arrayList2.isEmpty()) {
                h0().X();
                z11 = false;
            } else {
                Q8 q12 = (Q8) c1777n7.f18178a.p();
                q12.m();
                ((R8) q12.f17495b).k0();
                boolean zQ = f0().q(null, C1198v2.f7754n1);
                E8 e10 = null;
                E8 e11 = null;
                int i26 = 0;
                int i27 = 0;
                boolean z17 = false;
                boolean z18 = false;
                int i28 = -1;
                int i29 = -1;
                while (true) {
                    int size = c1777n7.f18180c.size();
                    i10 = i27;
                    String str12 = str11;
                    String str13 = str7;
                    i11 = i28;
                    c1178s3 = this.f7517m;
                    q10 = q12;
                    z12 = zQ;
                    if (i26 >= size) {
                        break;
                    }
                    E8 e12 = (E8) ((F8) c1777n7.f18180c.get(i26)).p();
                    int i30 = i26;
                    if (g0().u(c1777n7.f18178a.y(), e12.y())) {
                        if (f0().q(c1777n7.f18178a.y(), C1198v2.f7695Q0) && f0().q(c1777n7.f18178a.y(), C1198v2.f7701T0)) {
                            h0().R(c1777n7.f18178a.y(), "event_dropped_count", "blocklisted", 1L, 0L);
                        }
                        c().l().c(N2.p(c1777n7.f18178a.y()), c1178s3.o().a(e12.y()), "Dropping blocked raw event. appId");
                        if (!str9.equals(g0().a(c1777n7.f18178a.y(), "measurement.upload.blacklist_internal")) && !str9.equals(g0().a(c1777n7.f18178a.y(), "measurement.upload.blacklist_public")) && !"_err".equals(e12.y())) {
                            l0();
                            z6.A(this.f7504K, c1777n7.f18178a.y(), 11, "_ev", e12.y(), 0);
                        }
                        i23 = i29;
                        str3 = str8;
                        str4 = str10;
                        i27 = i10;
                        str5 = str12;
                        i28 = i11;
                        q11 = q10;
                        i24 = i30;
                    } else {
                        String strY = e12.y();
                        int i31 = i29;
                        if (strY.equals(str10) || strY.equals("_iap") || strY.equals("ecommerce_purchase") || strY.equals("in_app_purchase")) {
                            I8 i8K = J8.K();
                            i8K.s("_ct");
                            if (z17) {
                                str2 = "returning";
                            } else {
                                String strY2 = c1777n7.f18178a.y();
                                if (S(strY2, str10) && S(strY2, "_iap") && S(strY2, "ecommerce_purchase")) {
                                    str2 = "new";
                                } else {
                                    str2 = "returning";
                                }
                            }
                            i8K.t(str2);
                            e12.v((J8) i8K.p());
                            z17 = true;
                        }
                        if (e12.y().equals(Z3.b(str8, Z3.f7176d, Z3.f7173a))) {
                            e12.z(str8);
                            c().o().a("Renaming ad_impression to _ai");
                            if (Log.isLoggable(c().r(), 5)) {
                                for (int i32 = 0; i32 < e12.t(); i32++) {
                                    if ("ad_platform".equals(e12.u(i32).z()) && !e12.u(i32).B().isEmpty() && "admob".equalsIgnoreCase(e12.u(i32).B())) {
                                        c().m().a("AdMob ad impression logged from app. Potentially duplicative.");
                                    }
                                }
                            }
                        }
                        if (e12.y().equals("in_app_purchase")) {
                            e12.z("_iap");
                            c().o().a("Renaming in_app_purchase to _iap");
                        }
                        boolean zV = g0().v(c1777n7.f18178a.y(), e12.y());
                        str3 = str8;
                        if ("_iap".equals(e12.y())) {
                            zV = x(e12);
                            k0();
                            J8 j8U3 = t6.u((F8) e12.p(), "_o");
                            if (j8U3 != null && !"auto".equals(j8U3.B())) {
                                String strY3 = c1777n7.f18178a.y();
                                if ("_iap".equals(e12.y())) {
                                    M(e12, "value", strY3);
                                    M(e12, "price", strY3);
                                }
                            }
                            if ("_iap".equals(e12.y())) {
                                ArrayList arrayList3 = new ArrayList(e12.s());
                                int i33 = 0;
                                while (true) {
                                    if (i33 >= arrayList3.size()) {
                                        I8 i8K2 = J8.K();
                                        i8K2.s("quantity");
                                        i8K2.u(1L);
                                        e12.v((J8) i8K2.p());
                                        break;
                                    }
                                    if ("quantity".equals(((J8) arrayList3.get(i33)).z())) {
                                        break;
                                    }
                                    i33++;
                                }
                            }
                        }
                        if (zV) {
                            i15 = 0;
                            z13 = false;
                            z14 = false;
                            while (true) {
                                z15 = z17;
                                str4 = str10;
                                if (i15 < e12.t()) {
                                    break;
                                    break;
                                }
                                if ("_c".equals(e12.u(i15).z())) {
                                    I8 i34 = (I8) e12.u(i15).p();
                                    i34.u(1L);
                                    J8 j11 = (J8) i34.p();
                                    e12.m();
                                    ((F8) e12.f17495b).Q(i15, j11);
                                    i19 = 1;
                                    z13 = true;
                                } else if ("_r".equals(e12.u(i15).z())) {
                                    I8 i35 = (I8) e12.u(i15).p();
                                    i35.u(1L);
                                    J8 j12 = (J8) i35.p();
                                    e12.m();
                                    ((F8) e12.f17495b).Q(i15, j12);
                                    i19 = 1;
                                    z14 = true;
                                } else {
                                    i19 = 1;
                                }
                                i15 += i19;
                                z17 = z15;
                                str10 = str4;
                            }
                            if (z13) {
                            }
                            if (!z14) {
                                c().o().b(c1178s3.o().a(e12.y()), "Marking event as real-time");
                                I8 i8K3 = J8.K();
                                i8K3.s("_r");
                                i8K3.u(1L);
                                e12.w(i8K3);
                            }
                            if (h0().n(g(), c1777n7.f18178a.y(), 1L, false, false, false, false, true, false).f17302e > f0().o(c1777n7.f18178a.y(), C1198v2.f7758p)) {
                                D(e12, "_r");
                            } else {
                                z18 = true;
                            }
                            if (z6.l0(e12.y())) {
                                c().l().b(N2.p(c1777n7.f18178a.y()), "Too many conversions. Not logging as conversion. appId");
                                i16 = null;
                                z16 = false;
                                i18 = -1;
                                for (i17 = 0; i17 < e12.t(); i17++) {
                                    j8U2 = e12.u(i17);
                                    if ("_c".equals(j8U2.z())) {
                                        i16 = (I8) j8U2.p();
                                        i18 = i17;
                                    } else if ("_err".equals(j8U2.z())) {
                                        z16 = true;
                                    }
                                }
                                if (z16) {
                                    if (i16 != null) {
                                        e12.x(i18);
                                    } else {
                                        i16 = null;
                                        if (i16 != null) {
                                            I8 i36 = (I8) i16.clone();
                                            i36.s("_err");
                                            i36.u(10L);
                                            J8 j13 = (J8) i36.p();
                                            e12.m();
                                            ((F8) e12.f17495b).Q(i18, j13);
                                        } else {
                                            c().k().b(N2.p(c1777n7.f18178a.y()), "Did not find conversion parameter. appId");
                                        }
                                    }
                                } else if (i16 != null) {
                                    I8 i37 = (I8) i16.clone();
                                    i37.s("_err");
                                    i37.u(10L);
                                    J8 j14 = (J8) i37.p();
                                    e12.m();
                                    ((F8) e12.f17495b).Q(i18, j14);
                                } else {
                                    c().k().b(N2.p(c1777n7.f18178a.y()), "Did not find conversion parameter. appId");
                                }
                            }
                        } else {
                            k0();
                            String strY4 = e12.y();
                            C3247p.e(strY4);
                            if (strY4.hashCode() == 95027 && strY4.equals("_ui")) {
                                i15 = 0;
                                z13 = false;
                                z14 = false;
                                while (true) {
                                    z15 = z17;
                                    str4 = str10;
                                    if (i15 < e12.t()) {
                                        break;
                                    }
                                    if ("_c".equals(e12.u(i15).z())) {
                                        I8 i38 = (I8) e12.u(i15).p();
                                        i38.u(1L);
                                        J8 j15 = (J8) i38.p();
                                        e12.m();
                                        ((F8) e12.f17495b).Q(i15, j15);
                                        i19 = 1;
                                        z13 = true;
                                    } else if ("_r".equals(e12.u(i15).z())) {
                                        I8 i39 = (I8) e12.u(i15).p();
                                        i39.u(1L);
                                        J8 j16 = (J8) i39.p();
                                        e12.m();
                                        ((F8) e12.f17495b).Q(i15, j16);
                                        i19 = 1;
                                        z14 = true;
                                    } else {
                                        i19 = 1;
                                    }
                                    i15 += i19;
                                    z17 = z15;
                                    str10 = str4;
                                }
                                if (z13 && zV) {
                                    c().o().b(c1178s3.o().a(e12.y()), "Marking event as conversion");
                                    I8 i8K4 = J8.K();
                                    i8K4.s("_c");
                                    i8K4.u(1L);
                                    e12.w(i8K4);
                                }
                                if (!z14) {
                                    c().o().b(c1178s3.o().a(e12.y()), "Marking event as real-time");
                                    I8 i8K5 = J8.K();
                                    i8K5.s("_r");
                                    i8K5.u(1L);
                                    e12.w(i8K5);
                                }
                                if (h0().n(g(), c1777n7.f18178a.y(), 1L, false, false, false, false, true, false).f17302e > f0().o(c1777n7.f18178a.y(), C1198v2.f7758p)) {
                                    D(e12, "_r");
                                } else {
                                    z18 = true;
                                }
                                if (z6.l0(e12.y()) && zV && h0().n(g(), c1777n7.f18178a.y(), 1L, false, false, true, false, false, false).f17300c > f0().o(c1777n7.f18178a.y(), C1198v2.f7755o)) {
                                    c().l().b(N2.p(c1777n7.f18178a.y()), "Too many conversions. Not logging as conversion. appId");
                                    i16 = null;
                                    z16 = false;
                                    i18 = -1;
                                    while (i17 < e12.t()) {
                                        j8U2 = e12.u(i17);
                                        if ("_c".equals(j8U2.z())) {
                                            i16 = (I8) j8U2.p();
                                            i18 = i17;
                                        } else if ("_err".equals(j8U2.z())) {
                                            z16 = true;
                                        }
                                    }
                                    if (z16) {
                                        if (i16 != null) {
                                            I8 i310 = (I8) i16.clone();
                                            i310.s("_err");
                                            i310.u(10L);
                                            J8 j17 = (J8) i310.p();
                                            e12.m();
                                            ((F8) e12.f17495b).Q(i18, j17);
                                        } else {
                                            c().k().b(N2.p(c1777n7.f18178a.y()), "Did not find conversion parameter. appId");
                                        }
                                    } else if (i16 != null) {
                                        e12.x(i18);
                                    } else {
                                        i16 = null;
                                        if (i16 != null) {
                                            I8 i311 = (I8) i16.clone();
                                            i311.s("_err");
                                            i311.u(10L);
                                            J8 j18 = (J8) i311.p();
                                            e12.m();
                                            ((F8) e12.f17495b).Q(i18, j18);
                                        } else {
                                            c().k().b(N2.p(c1777n7.f18178a.y()), "Did not find conversion parameter. appId");
                                        }
                                    }
                                }
                            } else {
                                z15 = z17;
                                str4 = str10;
                                str3 = str3;
                                zV = false;
                            }
                        }
                        if (zV) {
                            x(e12);
                        }
                        if ("_e".equals(e12.y())) {
                            if (!z12) {
                                k0();
                                if (t6.u((F8) e12.p(), "_fr") == null) {
                                    if (e10 != null && Math.abs(e10.A() - e12.A()) <= 1000) {
                                        E8 e13 = (E8) e10.clone();
                                        if (L(e12, e13)) {
                                            q11 = q10;
                                            q11.b0(i31, e13);
                                            i22 = i31;
                                            i21 = i11;
                                            e10 = null;
                                            e11 = null;
                                        }
                                    }
                                    q11 = q10;
                                    i22 = i31;
                                    e11 = e12;
                                    i21 = i10;
                                    str13 = str13;
                                }
                            }
                            q11 = q10;
                            i20 = i31;
                            str13 = str13;
                            i21 = i11;
                            i22 = i20;
                        } else {
                            q11 = q10;
                            i20 = i31;
                            if ("_vs".equals(e12.y())) {
                                if (!z12) {
                                    k0();
                                    if (t6.u((F8) e12.p(), "_et") == null) {
                                        if (e11 != null && Math.abs(e11.A() - e12.A()) <= 1000) {
                                            E8 e14 = (E8) e11.clone();
                                            if (L(e14, e12)) {
                                                i21 = i11;
                                                q11.b0(i21, e14);
                                                i22 = i20;
                                                e10 = null;
                                                e11 = null;
                                            }
                                        }
                                        i21 = i11;
                                        e10 = e12;
                                        i22 = i10;
                                        str13 = str13;
                                    }
                                }
                                i21 = i11;
                                str13 = str13;
                            } else {
                                i21 = i11;
                                str13 = str13;
                                if ((str13.equals(e12.y()) || "_v".equals(e12.y())) && (str13.equals(e12.y()) || "_v".equals(e12.y()))) {
                                    for (int i40 = 0; i40 < e12.t(); i40++) {
                                        J8 j8U4 = e12.u(i40);
                                        if ("_elt".equals(j8U4.z())) {
                                            e12.B(j8U4.D());
                                            e12.x(i40);
                                            break;
                                        }
                                    }
                                }
                            }
                            i22 = i20;
                        }
                        if (e12.E() && !e12.C()) {
                            long jQ = k0().q(((F8) e12.f17495b).O());
                            if (jQ != 0) {
                                e12.D(jQ);
                            } else if (f0().q(null, C1198v2.f7695Q0)) {
                                k0().r(((F8) e12.f17495b).O(), c1777n7.f18178a.y());
                            }
                            e12.m();
                            ((F8) e12.f17495b).y(0L);
                        }
                        if (e12.t() != 0) {
                            k0();
                            Bundle bundleT = t6.t(e12.s());
                            int i41 = 0;
                            while (i41 < e12.t()) {
                                J8 j8U5 = e12.u(i41);
                                String str14 = str12;
                                if (!j8U5.z().equals(str14) || j8U5.I().isEmpty()) {
                                    str6 = str13;
                                    i25 = i22;
                                    if (!j8U5.z().equals(str14)) {
                                        w(e12.y(), (I8) j8U5.p(), bundleT, c1777n7.f18178a.y());
                                    }
                                } else {
                                    String strY5 = c1777n7.f18178a.y();
                                    List listI = j8U5.I();
                                    Parcelable[] parcelableArr = new Bundle[listI.size()];
                                    int i42 = 0;
                                    while (i42 < listI.size()) {
                                        J8 j19 = (J8) listI.get(i42);
                                        k0();
                                        String str15 = str13;
                                        Bundle bundleT2 = t6.t(j19.I());
                                        Iterator it = j19.I().iterator();
                                        while (it.hasNext()) {
                                            w(e12.y(), (I8) ((J8) it.next()).p(), bundleT2, strY5);
                                            listI = listI;
                                            i22 = i22;
                                        }
                                        parcelableArr[i42] = bundleT2;
                                        i42++;
                                        str13 = str15;
                                        listI = listI;
                                        i22 = i22;
                                    }
                                    str6 = str13;
                                    i25 = i22;
                                    bundleT.putParcelableArray(str14, parcelableArr);
                                }
                                i41++;
                                str12 = str14;
                                str13 = str6;
                                i22 = i25;
                            }
                            str13 = str13;
                            i23 = i22;
                            str5 = str12;
                            e12.m();
                            ((F8) e12.f17495b).T();
                            t6 t6VarK0 = k0();
                            ArrayList arrayList4 = new ArrayList();
                            for (String str16 : bundleT.keySet()) {
                                I8 i8K6 = J8.K();
                                i8K6.s(str16);
                                Object obj = bundleT.get(str16);
                                if (obj != null) {
                                    t6VarK0.G(i8K6, obj);
                                    arrayList4.add((J8) i8K6.p());
                                }
                            }
                            Iterator it2 = arrayList4.iterator();
                            while (it2.hasNext()) {
                                e12.v((J8) it2.next());
                            }
                        } else {
                            str13 = str13;
                            i23 = i22;
                            str5 = str12;
                        }
                        i24 = i30;
                        c1777n7.f18180c.set(i24, (F8) e12.p());
                        q11.c0(e12);
                        i27 = i10 + 1;
                        i28 = i21;
                        z17 = z15;
                    }
                    i26 = i24 + 1;
                    q12 = q11;
                    str11 = str5;
                    str7 = str13;
                    i29 = i23;
                    zQ = z12;
                    str9 = str9;
                    str10 = str4;
                    str8 = str3;
                }
                int i43 = i29;
                int i44 = i11;
                if (z12) {
                    i12 = i10;
                    for (int i45 = 0; i45 < i12; i45++) {
                        String strE = q10.Z(i45).E();
                        if ("_e".equals(strE) || "_vs".equals(strE)) {
                            E8 e15 = (E8) q10.Z(i45).p();
                            if ("_e".equals(e15.y())) {
                                k0();
                                if (t6.u((F8) e15.p(), "_fr") == null) {
                                    if (e10 != null && Math.abs(e10.A() - e15.A()) <= 1000) {
                                        E8 e16 = (E8) e10.clone();
                                        if (L(e15, e16)) {
                                            q10.b0(i43, e16);
                                            e10 = null;
                                            e11 = null;
                                        }
                                    }
                                    i44 = i45;
                                    e11 = e15;
                                }
                            } else if ("_vs".equals(e15.y())) {
                                k0();
                                if (t6.u((F8) e15.p(), "_et") == null) {
                                    if (e11 != null && Math.abs(e11.A() - e15.A()) <= 1000) {
                                        E8 e17 = (E8) e11.clone();
                                        if (L(e17, e15)) {
                                            q10.b0(i44, e17);
                                            e10 = null;
                                            e11 = null;
                                        }
                                    }
                                    i43 = i45;
                                    e10 = e15;
                                }
                            }
                            q10.a0(i45, (F8) e15.p());
                        }
                    }
                } else {
                    i12 = i10;
                }
                int i46 = 0;
                long jLongValue = 0;
                while (i46 < i12) {
                    F8 f8Z = q10.Z(i46);
                    if ("_e".equals(f8Z.E())) {
                        k0();
                        if (t6.u(f8Z, "_fr") != null) {
                            q10.d0(i46);
                            i12--;
                            i46--;
                        } else {
                            k0();
                            j8U = t6.u(f8Z, "_et");
                            if (j8U != null) {
                                if (j8U.C()) {
                                    lValueOf = Long.valueOf(j8U.D());
                                } else {
                                    lValueOf = null;
                                }
                                if (lValueOf != null && lValueOf.longValue() > 0) {
                                    jLongValue += lValueOf.longValue();
                                }
                            }
                        }
                    } else {
                        k0();
                        j8U = t6.u(f8Z, "_et");
                        if (j8U != null) {
                            if (j8U.C()) {
                                lValueOf = Long.valueOf(j8U.D());
                            } else {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                jLongValue += lValueOf.longValue();
                            }
                        }
                    }
                    i46++;
                }
                K(q10, jLongValue, false);
                Iterator it3 = q10.X().iterator();
                while (it3.hasNext()) {
                    if ("_s".equals(((F8) it3.next()).E())) {
                        h0().d0(q10.z(), "_se");
                        break;
                    }
                }
                if (t6.U(q10, "_sid") >= 0) {
                    K(q10, jLongValue, true);
                } else {
                    int iU = t6.U(q10, "_se");
                    if (iU >= 0) {
                        q10.m();
                        ((R8) q10.f17495b).o0(iU);
                        c().k().b(N2.p(c1777n7.f18178a.y()), "Session engagement user property is in the bundle without session ID. appId");
                    }
                }
                String strY6 = c1777n7.f18178a.y();
                e().g();
                m0();
                C1097h2 c1097h2N0 = h0().n0(strY6);
                if (c1097h2N0 == null) {
                    c().k().b(N2.p(strY6), "Cannot fix consent fields without appInfo. appId");
                } else {
                    m(c1097h2N0, q10);
                }
                String strY7 = c1777n7.f18178a.y();
                e().g();
                m0();
                C1097h2 c1097h2N1 = h0().n0(strY7);
                if (c1097h2N1 == null) {
                    c().l().b(N2.p(strY7), "Cannot populate ad_campaign_info without appInfo. appId");
                } else {
                    n(c1097h2N1, q10);
                }
                o(q10, c1777n7.f18178a.y());
                q10.m();
                ((R8) q10.f17495b).r0(Long.MAX_VALUE);
                q10.m();
                ((R8) q10.f17495b).s0(Long.MIN_VALUE);
                for (int i47 = 0; i47 < q10.Y(); i47++) {
                    F8 f8Z2 = q10.Z(i47);
                    if (f8Z2.G() < ((R8) q10.f17495b).i2()) {
                        long jG = f8Z2.G();
                        q10.m();
                        ((R8) q10.f17495b).r0(jG);
                    }
                    if (f8Z2.G() > ((R8) q10.f17495b).k2()) {
                        long jG2 = f8Z2.G();
                        q10.m();
                        ((R8) q10.f17495b).s0(jG2);
                    }
                }
                q10.R();
                C1945x6 c1945x6 = C1945x6.f18467c;
                C1945x6 c1945x6K = a(c1777n7.f18178a.y()).k(C1945x6.d(100, c1777n7.f18178a.F0()));
                C1945x6 c1945x6T = h0().T(c1777n7.f18178a.y());
                h0().S(c1777n7.f18178a.y(), c1945x6K);
                zzfg zzfgVar = zzfg.ANALYTICS_STORAGE;
                if (!c1945x6K.j(zzfgVar) && c1945x6T.j(zzfgVar)) {
                    h0().b0(c1777n7.f18178a.y());
                } else if (c1945x6K.j(zzfgVar) && !c1945x6T.j(zzfgVar)) {
                    h0().c0(c1777n7.f18178a.y());
                }
                if (!c1945x6K.j(zzfg.AD_STORAGE)) {
                    q10.m();
                    ((R8) q10.f17495b).I1();
                    q10.m();
                    ((R8) q10.f17495b).K1();
                    q10.m();
                    ((R8) q10.f17495b).c1();
                }
                if (!c1945x6K.j(zzfgVar)) {
                    q10.m();
                    ((R8) q10.f17495b).M1();
                    q10.m();
                    ((R8) q10.f17495b).j1();
                }
                q10.m();
                ((R8) q10.f17495b).U1();
                q10.N(j0().l(q10.z(), q10.X(), Collections.unmodifiableList(((R8) q10.f17495b).c2()), Long.valueOf(((R8) q10.f17495b).i2()), Long.valueOf(((R8) q10.f17495b).k2()), !c1945x6K.j(zzfgVar)));
                if (f0().h(c1777n7.f18178a.y())) {
                    J(q10, c1777n7);
                }
                String strY8 = c1777n7.f18178a.y();
                C1097h2 c1097h2N2 = h0().n0(strY8);
                try {
                    if (c1097h2N2 == null) {
                        c().k().b(N2.p(c1777n7.f18178a.y()), "Bundling raw events w/o app info. appId");
                    } else {
                        C1178s3 c1178s5 = c1097h2N2.f7329a;
                        if (q10.Y() > 0) {
                            V6 v10 = c1178s5.f7581g;
                            C1178s3.m(v10);
                            v10.g();
                            long j20 = c1097h2N2.f7337i;
                            if (j20 != 0) {
                                q10.s(j20);
                            } else {
                                q10.t();
                            }
                            V6 v11 = c1178s5.f7581g;
                            C1178s3.m(v11);
                            v11.g();
                            long j21 = c1097h2N2.f7336h;
                            if (j21 != 0) {
                                j20 = j21;
                            }
                            if (j20 != 0) {
                                q10.f0(j20);
                            } else {
                                q10.g0();
                            }
                            c1097h2N2.h(q10.Y());
                            V6 v12 = c1178s5.f7581g;
                            C1178s3.m(v12);
                            v12.g();
                            int i48 = (int) c1097h2N2.f7311F;
                            q10.m();
                            ((R8) q10.f17495b).q1(i48);
                            V6 v13 = c1178s5.f7581g;
                            C1178s3.m(v13);
                            v13.g();
                            q10.H((int) c1097h2N2.f7335g);
                            c1097h2N2.P(((R8) q10.f17495b).i2());
                            c1097h2N2.Q(((R8) q10.f17495b).k2());
                            String strY9 = c1097h2N2.y();
                            if (strY9 != null) {
                                q10.I(strY9);
                            } else {
                                q10.J();
                            }
                            i13 = 0;
                            h0().m(c1097h2N2, false);
                        }
                        if (q10.Y() > 0) {
                            c1178s3.getClass();
                            if (f0().q(c1777n7.f18178a.y(), C1198v2.f7695Q0)) {
                                I(q10);
                            }
                            c1575b8S = g0().s(c1777n7.f18178a.y());
                            if (c1575b8S == null && c1575b8S.z()) {
                                long jA = c1575b8S.A();
                                q10.m();
                                ((R8) q10.f17495b).a1(jA);
                            } else if (c1777n7.f18178a.N().isEmpty()) {
                                q10.m();
                                ((R8) q10.f17495b).a1(-1L);
                            } else {
                                c().l().b(N2.p(c1777n7.f18178a.y()), "Did not find measurement config or missing version info. appId");
                            }
                            if (z18) {
                                r10 = 1;
                            } else {
                                zJ = c1053b6.j(strY8);
                                if (zJ) {
                                    r10 = zJ;
                                    c().o().b(N2.p(strY8), "Marking bundle as sGTM realtime. appId");
                                    r10 = zJ;
                                }
                            }
                            r10 = zJ;
                            c().o().d("Bundling raw events. appId, hasRealtimeData, totalEvents", strY8, Boolean.valueOf((boolean) r10), Integer.valueOf(q10.Y()));
                            g6H2 = h0();
                            c1178s4 = g6H2.f7124a;
                            r11 = (R8) q10.p();
                            g6H2.g();
                            g6H2.i();
                            C3247p.e(r11.y());
                            C3247p.k(r11.j2());
                            g6H2.u();
                            c1178s4.d().getClass();
                            jCurrentTimeMillis = System.currentTimeMillis();
                            jK2 = r11.k2();
                            c1191u2 = C1198v2.f7718b0;
                            if (jK2 >= jCurrentTimeMillis - ((Long) c1191u2.a(null)).longValue() || r11.k2() > ((Long) c1191u2.a(null)).longValue() + jCurrentTimeMillis) {
                                c1178s4.c().l().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", N2.p(r11.y()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(r11.k2()));
                            }
                            try {
                                byte[] bArrS = g6H2.f7088b.k0().S(r11.b());
                                c1178s4.c().o().b(Integer.valueOf(bArrS.length), "Saving bundle, size");
                                contentValues = new ContentValues();
                                contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, r11.y());
                                contentValues.put("bundle_end_timestamp", Long.valueOf(r11.k2()));
                                contentValues.put("data", bArrS);
                                contentValues.put("has_realtime", Integer.valueOf((int) r10));
                                contentValues.put("events_count", Integer.valueOf(r11.a2()));
                                if (r11.y0()) {
                                    contentValues.put("retry_count", Integer.valueOf(r11.z0()));
                                }
                                try {
                                    if (g6H2.Z().insert("queue", null, contentValues) == -1) {
                                        c1178s4.c().k().b(N2.p(r11.y()), "Failed to insert bundle (got -1). appId");
                                    }
                                } catch (SQLiteException e18) {
                                    c1178s4.c().k().c(N2.p(r11.y()), e18, "Error storing bundle. appId");
                                }
                            } catch (IOException e19) {
                                c1178s4.c().k().c(N2.p(r11.y()), e19, "Data loss. Failed to serialize bundle. appId");
                            }
                        }
                        g6H0 = h0();
                        arrayList = c1777n7.f18179b;
                        C3247p.h(arrayList);
                        g6H0.g();
                        g6H0.i();
                        sb2 = new StringBuilder("rowid in (");
                        for (i14 = i13; i14 < arrayList.size(); i14++) {
                            if (i14 != 0) {
                                sb2.append(',');
                            }
                            sb2.append(((Long) arrayList.get(i14)).longValue());
                        }
                        sb2.append(')');
                        iDelete = g6H0.Z().delete("raw_events", sb2.toString(), null);
                        if (iDelete != arrayList.size()) {
                            g6H0.f7124a.c().k().c(Integer.valueOf(iDelete), Integer.valueOf(arrayList.size()), "Deleted fewer rows from raw events table than expected");
                        }
                        g6H1 = h0();
                        g6H1.Z().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strY8, strY8});
                        h0().X();
                        z11 = true;
                    }
                    g6H1.Z().execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", new String[]{strY8, strY8});
                } catch (SQLiteException e20) {
                    g6H1.f7124a.c().k().c(N2.p(strY8), e20, "Failed to remove unused event metadata. appId");
                }
                i13 = 0;
                if (q10.Y() > 0) {
                    c1178s3.getClass();
                    if (f0().q(c1777n7.f18178a.y(), C1198v2.f7695Q0)) {
                        I(q10);
                    }
                    c1575b8S = g0().s(c1777n7.f18178a.y());
                    if (c1575b8S == null) {
                        if (c1777n7.f18178a.N().isEmpty()) {
                            q10.m();
                            ((R8) q10.f17495b).a1(-1L);
                        } else {
                            c().l().b(N2.p(c1777n7.f18178a.y()), "Did not find measurement config or missing version info. appId");
                        }
                    } else if (c1777n7.f18178a.N().isEmpty()) {
                        q10.m();
                        ((R8) q10.f17495b).a1(-1L);
                    } else {
                        c().l().b(N2.p(c1777n7.f18178a.y()), "Did not find measurement config or missing version info. appId");
                    }
                    if (z18) {
                        zJ = c1053b6.j(strY8);
                        if (zJ) {
                            r10 = zJ;
                            c().o().b(N2.p(strY8), "Marking bundle as sGTM realtime. appId");
                            r10 = zJ;
                        }
                    } else {
                        r10 = 1;
                    }
                    r10 = zJ;
                    c().o().d("Bundling raw events. appId, hasRealtimeData, totalEvents", strY8, Boolean.valueOf((boolean) r10), Integer.valueOf(q10.Y()));
                    g6H2 = h0();
                    c1178s4 = g6H2.f7124a;
                    r11 = (R8) q10.p();
                    g6H2.g();
                    g6H2.i();
                    C3247p.e(r11.y());
                    C3247p.k(r11.j2());
                    g6H2.u();
                    c1178s4.d().getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    jK2 = r11.k2();
                    c1191u2 = C1198v2.f7718b0;
                    if (jK2 >= jCurrentTimeMillis - ((Long) c1191u2.a(null)).longValue()) {
                        c1178s4.c().l().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", N2.p(r11.y()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(r11.k2()));
                    } else {
                        c1178s4.c().l().d("Storing bundle outside of the max uploading time span. appId, now, timestamp", N2.p(r11.y()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(r11.k2()));
                    }
                    byte[] bArrS2 = g6H2.f7088b.k0().S(r11.b());
                    c1178s4.c().o().b(Integer.valueOf(bArrS2.length), "Saving bundle, size");
                    contentValues = new ContentValues();
                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, r11.y());
                    contentValues.put("bundle_end_timestamp", Long.valueOf(r11.k2()));
                    contentValues.put("data", bArrS2);
                    contentValues.put("has_realtime", Integer.valueOf((int) r10));
                    contentValues.put("events_count", Integer.valueOf(r11.a2()));
                    if (r11.y0()) {
                        contentValues.put("retry_count", Integer.valueOf(r11.z0()));
                    }
                    if (g6H2.Z().insert("queue", null, contentValues) == -1) {
                        c1178s4.c().k().b(N2.p(r11.y()), "Failed to insert bundle (got -1). appId");
                    }
                }
                g6H0 = h0();
                arrayList = c1777n7.f18179b;
                C3247p.h(arrayList);
                g6H0.g();
                g6H0.i();
                sb2 = new StringBuilder("rowid in (");
                while (i14 < arrayList.size()) {
                    if (i14 != 0) {
                        sb2.append(',');
                    }
                    sb2.append(((Long) arrayList.get(i14)).longValue());
                }
                sb2.append(')');
                iDelete = g6H0.Z().delete("raw_events", sb2.toString(), null);
                if (iDelete != arrayList.size()) {
                    g6H0.f7124a.c().k().c(Integer.valueOf(iDelete), Integer.valueOf(arrayList.size()), "Deleted fewer rows from raw events table than expected");
                }
                g6H1 = h0();
                h0().X();
                z11 = true;
            }
            h0().Y();
            return z11;
        } catch (Throwable th) {
            h0().Y();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0211  */
    /* JADX WARN: Code duplicated, block: B:105:0x0223  */
    /* JADX WARN: Code duplicated, block: B:108:0x022d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0190 A[EDGE_INSN: B:124:0x0190->B:70:0x0190 BREAK  A[LOOP:0: B:43:0x00f3->B:72:0x019e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x009e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0 A[Catch: SQLiteException -> 0x00cd, all -> 0x01bc, TryCatch #6 {all -> 0x01bc, blocks: (B:30:0x00aa, B:34:0x00c6, B:37:0x00d0), top: B:116:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f3 A[Catch: all -> 0x011f, SQLiteException -> 0x0122, LOOP:0: B:43:0x00f3->B:72:0x019e, LOOP_START, PHI: r5 r9
      0x00f3: PHI (r5v3 long) = (r5v1 long), (r5v15 long) binds: [B:42:0x00f1, B:72:0x019e] A[DONT_GENERATE, DONT_INLINE]
      0x00f3: PHI (r9v7 boolean) = (r9v5 boolean), (r9v8 boolean) binds: [B:42:0x00f1, B:72:0x019e] A[DONT_GENERATE, DONT_INLINE], TryCatch #5 {SQLiteException -> 0x0122, blocks: (B:41:0x00ed, B:43:0x00f3, B:48:0x010b, B:46:0x0102), top: B:118:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102 A[Catch: all -> 0x011f, SQLiteException -> 0x0122, TryCatch #5 {SQLiteException -> 0x0122, blocks: (B:41:0x00ed, B:43:0x00f3, B:48:0x010b, B:46:0x0102), top: B:118:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:48:0x010b A[Catch: all -> 0x011f, SQLiteException -> 0x0122, TRY_LEAVE, TryCatch #5 {SQLiteException -> 0x0122, blocks: (B:41:0x00ed, B:43:0x00f3, B:48:0x010b, B:46:0x0102), top: B:118:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x0177 A[Catch: all -> 0x011f, SQLiteException -> 0x016f, TryCatch #3 {SQLiteException -> 0x016f, blocks: (B:68:0x018a, B:70:0x0190, B:57:0x013c, B:59:0x0159, B:61:0x0160, B:64:0x0171, B:66:0x0177, B:67:0x0181, B:76:0x01ac), top: B:115:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x019e A[LOOP:0: B:43:0x00f3->B:72:0x019e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:92:0x01de  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v20 */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22 */
    /* JADX WARN: Type inference failed for: r15v23 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r2v4, types: [long] */
    /* JADX WARN: Type inference failed for: r5v17, types: [long] */
    public final void I(Q8 q10) throws Throwable {
        C1178s3 c1178s3;
        ArrayList arrayList;
        C1097h2 c1097h2;
        ?? r16;
        ?? r15;
        List listEmptyList;
        SQLiteDatabase sQLiteDatabaseZ;
        String[] strArr;
        String str;
        String str2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        ?? r17;
        ?? r18;
        List listEmptyList2;
        ?? r19;
        ?? r110;
        List list;
        SQLiteDatabase sQLiteDatabase3;
        boolean zQ;
        String[] strArr2;
        String[] strArr3;
        String str3;
        String[] strArr4;
        Cursor cursorQuery;
        ?? r111;
        ?? r112;
        long j10;
        boolean z10;
        String string;
        String string2;
        boolean z11;
        String string3;
        C1895u7 c1895u7Y;
        boolean z12;
        p6 p6Var = this;
        e().g();
        String strZ = q10.z();
        if (TextUtils.isEmpty(strZ)) {
            return;
        }
        com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
        V(g10);
        C1097h2 c1097h2N0 = g10.n0(strZ);
        if (c1097h2N0 != null) {
            d().getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            d().getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jN = f0().n(strZ, C1198v2.f7777y0);
            boolean z13 = jElapsedRealtime - p6Var.f7521q >= jN;
            V6 v10 = c1097h2N0.f7329a.f7581g;
            C1178s3.m(v10);
            v10.g();
            String str4 = jCurrentTimeMillis - c1097h2N0.f7315J < jN ? "" : strZ;
            boolean z14 = z13;
            if (!str4.isEmpty()) {
                com.google.android.gms.internal.measurement.G6 g11 = p6Var.f7507c;
                V(g11);
                c1178s3 = g11.f7124a;
                g11.g();
                g11.i();
                arrayList = new ArrayList();
                try {
                    sQLiteDatabaseZ = g11.Z();
                    if (z14 || str4.isEmpty()) {
                        strArr = new String[]{str4};
                        str = "app_id = ?";
                    } else {
                        strArr = new String[]{str4, ""};
                        str = "app_id IN (?, ?)";
                    }
                    str2 = str;
                    sQLiteDatabaseZ.beginTransaction();
                    Cursor cursor = null;
                    try {
                        try {
                            zQ = c1178s3.f7578d.q(str4, C1198v2.f7746k1);
                            strArr2 = strArr;
                            c1097h2 = c1097h2N0;
                            try {
                                if (zQ) {
                                    strArr3 = new String[]{"signal_name", "metadata", "count", HiAnalyticsConstant.BI_KEY_APP_ID, "sum"};
                                } else {
                                    strArr3 = new String[]{"signal_name", "metadata", "count", HiAnalyticsConstant.BI_KEY_APP_ID};
                                }
                                sQLiteDatabase = sQLiteDatabaseZ;
                                str3 = "diagnostic_signals";
                                strArr4 = strArr3;
                                try {
                                    try {
                                        cursorQuery = sQLiteDatabaseZ.query(str3, strArr4, str2, strArr2, null, null, "rowid", null);
                                        try {
                                            try {
                                                try {
                                                    if (cursorQuery.moveToFirst()) {
                                                        while (true) {
                                                            string = cursorQuery.getString(0);
                                                            if (cursorQuery.isNull(1)) {
                                                                string2 = "";
                                                            } else {
                                                                string2 = cursorQuery.getString(1);
                                                                C3247p.h(string2);
                                                            }
                                                            if (string == null) {
                                                                N2 n10 = c1178s3.f7580f;
                                                                C1178s3.m(n10);
                                                                n10.f6995f.b(N2.p(str4), "Read null value from diagnostic signals table, ignoring it. appId");
                                                                z12 = z14 ? 1 : 0;
                                                            } else {
                                                                z11 = z14 ? 1 : 0;
                                                                try {
                                                                    long j11 = cursorQuery.getLong(2);
                                                                    string3 = cursorQuery.getString(3);
                                                                    c1895u7Y = C1912v7.y();
                                                                    c1895u7Y.m();
                                                                    ((C1912v7) c1895u7Y.f17495b).z(string);
                                                                    c1895u7Y.m();
                                                                    ((C1912v7) c1895u7Y.f17495b).C(j11);
                                                                    c1895u7Y.m();
                                                                    ((C1912v7) c1895u7Y.f17495b).B(string2);
                                                                    if (zQ && !cursorQuery.isNull(4)) {
                                                                        long j12 = cursorQuery.getLong(4);
                                                                        c1895u7Y.m();
                                                                        ((C1912v7) c1895u7Y.f17495b).D(j12);
                                                                    }
                                                                    if (TextUtils.isEmpty(string3)) {
                                                                        c1895u7Y.m();
                                                                        ((C1912v7) c1895u7Y.f17495b).A();
                                                                    }
                                                                    arrayList.add((C1912v7) c1895u7Y.p());
                                                                    z12 = z11;
                                                                } catch (SQLiteException e10) {
                                                                    e = e10;
                                                                    r111 = jElapsedRealtime;
                                                                    r112 = z11;
                                                                    cursor = cursorQuery;
                                                                    sQLiteDatabase = sQLiteDatabase;
                                                                    r17 = r112;
                                                                    r18 = r111;
                                                                    N2 n11 = c1178s3.f7580f;
                                                                    C1178s3.m(n11);
                                                                    n11.f6995f.c(N2.p(str4), e, "Error querying or deleting diagnostic signals. appId");
                                                                    listEmptyList2 = Collections.emptyList();
                                                                    sQLiteDatabase3 = sQLiteDatabase;
                                                                    list = listEmptyList2;
                                                                    r110 = r17;
                                                                    r19 = r18;
                                                                    if (cursor != null) {
                                                                        cursor.close();
                                                                        sQLiteDatabase3 = sQLiteDatabase;
                                                                        list = listEmptyList2;
                                                                        r110 = r17;
                                                                        r19 = r18;
                                                                    }
                                                                }
                                                            }
                                                            if (!cursorQuery.moveToNext()) {
                                                                break;
                                                            }
                                                            z14 = z12 ? 1 : 0;
                                                            jElapsedRealtime = jElapsedRealtime;
                                                        }
                                                        sQLiteDatabase.delete("diagnostic_signals", str2, strArr2);
                                                        sQLiteDatabase.setTransactionSuccessful();
                                                        z10 = z12;
                                                        j10 = jElapsedRealtime;
                                                    } else {
                                                        j10 = jElapsedRealtime;
                                                        z10 = z14 ? 1 : 0;
                                                        sQLiteDatabase.setTransactionSuccessful();
                                                    }
                                                    cursorQuery.close();
                                                    sQLiteDatabase3 = sQLiteDatabase;
                                                    list = arrayList;
                                                    r110 = z10;
                                                    r19 = j10;
                                                } catch (SQLiteException e11) {
                                                    e = e11;
                                                    r112 = str3;
                                                    r111 = strArr4;
                                                }
                                            } catch (SQLiteException e12) {
                                                e = e12;
                                                r111 = jElapsedRealtime;
                                                r112 = z14;
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = cursorQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            sQLiteDatabase.endTransaction();
                                            throw th;
                                        }
                                    } catch (SQLiteException e13) {
                                        e = e13;
                                        sQLiteDatabase2 = sQLiteDatabase;
                                        r17 = z14 ? 1 : 0;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        r18 = jElapsedRealtime;
                                        N2 n12 = c1178s3.f7580f;
                                        C1178s3.m(n12);
                                        n12.f6995f.c(N2.p(str4), e, "Error querying or deleting diagnostic signals. appId");
                                        listEmptyList2 = Collections.emptyList();
                                        sQLiteDatabase3 = sQLiteDatabase;
                                        list = listEmptyList2;
                                        r110 = r17;
                                        r19 = r18;
                                        if (cursor != null) {
                                            cursor.close();
                                            sQLiteDatabase3 = sQLiteDatabase;
                                            list = listEmptyList2;
                                            r110 = r17;
                                            r19 = r18;
                                        }
                                        sQLiteDatabase3.endTransaction();
                                        listEmptyList = list;
                                        r15 = r110;
                                        r16 = r19;
                                        if (!listEmptyList.isEmpty()) {
                                            q10.m();
                                            ((R8) q10.f17495b).v1(listEmptyList);
                                        }
                                        p6Var = this;
                                        if (r15 != 0) {
                                            p6Var.f7521q = r16;
                                        }
                                        if (str4.isEmpty()) {
                                        }
                                        C1097h2 c1097h3 = c1097h2;
                                        c1097h3.u(jCurrentTimeMillis);
                                        com.google.android.gms.internal.measurement.G6 g12 = p6Var.f7507c;
                                        V(g12);
                                        g12.m(c1097h3, false);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (SQLiteException e14) {
                                e = e14;
                                sQLiteDatabase2 = sQLiteDatabaseZ;
                                r17 = z14 ? 1 : 0;
                                sQLiteDatabase = sQLiteDatabase2;
                                r18 = jElapsedRealtime;
                                N2 n13 = c1178s3.f7580f;
                                C1178s3.m(n13);
                                n13.f6995f.c(N2.p(str4), e, "Error querying or deleting diagnostic signals. appId");
                                listEmptyList2 = Collections.emptyList();
                                sQLiteDatabase3 = sQLiteDatabase;
                                list = listEmptyList2;
                                r110 = r17;
                                r19 = r18;
                                if (cursor != null) {
                                    cursor.close();
                                    sQLiteDatabase3 = sQLiteDatabase;
                                    list = listEmptyList2;
                                    r110 = r17;
                                    r19 = r18;
                                }
                                sQLiteDatabase3.endTransaction();
                                listEmptyList = list;
                                r15 = r110;
                                r16 = r19;
                                if (!listEmptyList.isEmpty()) {
                                    q10.m();
                                    ((R8) q10.f17495b).v1(listEmptyList);
                                }
                                p6Var = this;
                                if (r15 != 0) {
                                    p6Var.f7521q = r16;
                                }
                                if (str4.isEmpty()) {
                                    C1097h2 c1097h4 = c1097h2;
                                    c1097h4.u(jCurrentTimeMillis);
                                    com.google.android.gms.internal.measurement.G6 g13 = p6Var.f7507c;
                                    V(g13);
                                    g13.m(c1097h4, false);
                                }
                            }
                        } catch (SQLiteException e15) {
                            e = e15;
                            c1097h2 = c1097h2N0;
                            jCurrentTimeMillis = jCurrentTimeMillis;
                        }
                        sQLiteDatabase3.endTransaction();
                        listEmptyList = list;
                        r15 = r110;
                        r16 = r19;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteDatabase = sQLiteDatabaseZ;
                    }
                } catch (SQLiteException e16) {
                    c1097h2 = c1097h2N0;
                    jCurrentTimeMillis = jCurrentTimeMillis;
                    r16 = jElapsedRealtime;
                    r15 = z14 ? 1 : 0;
                    N2 n14 = c1178s3.f7580f;
                    C1178s3.m(n14);
                    n14.f6995f.c(N2.p(str4), e16, "Error opening database for diagnostic signals. appId");
                    listEmptyList = Collections.emptyList();
                }
                if (!listEmptyList.isEmpty()) {
                    q10.m();
                    ((R8) q10.f17495b).v1(listEmptyList);
                }
                p6Var = this;
                if (r15 != 0) {
                    p6Var.f7521q = r16;
                }
            } else if (z13) {
                z14 = true;
                com.google.android.gms.internal.measurement.G6 g14 = p6Var.f7507c;
                V(g14);
                c1178s3 = g14.f7124a;
                g14.g();
                g14.i();
                arrayList = new ArrayList();
                sQLiteDatabaseZ = g14.Z();
                if (z14) {
                    strArr = new String[]{str4};
                    str = "app_id = ?";
                } else {
                    strArr = new String[]{str4};
                    str = "app_id = ?";
                }
                str2 = str;
                sQLiteDatabaseZ.beginTransaction();
                Cursor cursor2 = null;
                zQ = c1178s3.f7578d.q(str4, C1198v2.f7746k1);
                strArr2 = strArr;
                c1097h2 = c1097h2N0;
                if (zQ) {
                    strArr3 = new String[]{"signal_name", "metadata", "count", HiAnalyticsConstant.BI_KEY_APP_ID, "sum"};
                } else {
                    strArr3 = new String[]{"signal_name", "metadata", "count", HiAnalyticsConstant.BI_KEY_APP_ID};
                }
                sQLiteDatabase = sQLiteDatabaseZ;
                str3 = "diagnostic_signals";
                strArr4 = strArr3;
                cursorQuery = sQLiteDatabaseZ.query(str3, strArr4, str2, strArr2, null, null, "rowid", null);
                if (cursorQuery.moveToFirst()) {
                    while (true) {
                        string = cursorQuery.getString(0);
                        if (cursorQuery.isNull(1)) {
                            string2 = "";
                        } else {
                            string2 = cursorQuery.getString(1);
                            C3247p.h(string2);
                        }
                        if (string == null) {
                            N2 n15 = c1178s3.f7580f;
                            C1178s3.m(n15);
                            n15.f6995f.b(N2.p(str4), "Read null value from diagnostic signals table, ignoring it. appId");
                            z12 = z14 ? 1 : 0;
                        } else {
                            z11 = z14 ? 1 : 0;
                            long j13 = cursorQuery.getLong(2);
                            string3 = cursorQuery.getString(3);
                            c1895u7Y = C1912v7.y();
                            c1895u7Y.m();
                            ((C1912v7) c1895u7Y.f17495b).z(string);
                            c1895u7Y.m();
                            ((C1912v7) c1895u7Y.f17495b).C(j13);
                            c1895u7Y.m();
                            ((C1912v7) c1895u7Y.f17495b).B(string2);
                            if (zQ) {
                                long j14 = cursorQuery.getLong(4);
                                c1895u7Y.m();
                                ((C1912v7) c1895u7Y.f17495b).D(j14);
                            }
                            if (TextUtils.isEmpty(string3)) {
                                c1895u7Y.m();
                                ((C1912v7) c1895u7Y.f17495b).A();
                            }
                            arrayList.add((C1912v7) c1895u7Y.p());
                            z12 = z11;
                        }
                        if (!cursorQuery.moveToNext()) {
                            break;
                            break;
                        } else {
                            z14 = z12 ? 1 : 0;
                            jElapsedRealtime = jElapsedRealtime;
                        }
                    }
                    sQLiteDatabase.delete("diagnostic_signals", str2, strArr2);
                    sQLiteDatabase.setTransactionSuccessful();
                    z10 = z12;
                    j10 = jElapsedRealtime;
                } else {
                    j10 = jElapsedRealtime;
                    z10 = z14 ? 1 : 0;
                    sQLiteDatabase.setTransactionSuccessful();
                }
                cursorQuery.close();
                sQLiteDatabase3 = sQLiteDatabase;
                list = arrayList;
                r110 = z10;
                r19 = j10;
                sQLiteDatabase3.endTransaction();
                listEmptyList = list;
                r15 = r110;
                r16 = r19;
                if (!listEmptyList.isEmpty()) {
                    q10.m();
                    ((R8) q10.f17495b).v1(listEmptyList);
                }
                p6Var = this;
                if (r15 != 0) {
                    p6Var.f7521q = r16;
                }
            } else {
                c1097h2 = c1097h2N0;
                jCurrentTimeMillis = jCurrentTimeMillis;
            }
            if (str4.isEmpty()) {
                C1097h2 c1097h5 = c1097h2;
                c1097h5.u(jCurrentTimeMillis);
                com.google.android.gms.internal.measurement.G6 g15 = p6Var.f7507c;
                V(g15);
                g15.m(c1097h5, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0135  */
    public final void J(Q8 q10, C1777n7 c1777n7) {
        Map map;
        Integer num;
        int iIntValue;
        int i10;
        boolean z10;
        long jI;
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        SecureRandom secureRandomK0 = l0().k0();
        for (int i11 = 0; i11 < q10.Y(); i11++) {
            E8 e10 = (E8) q10.Z(i11).p();
            if (e10.y().equals("_ep")) {
                k0();
                J8 j8U = t6.u((F8) e10.p(), "_en");
                String str = (String) (j8U == null ? null : t6.B(j8U));
                C1209x c1209xF = (C1209x) map2.get(str);
                if (c1209xF == null) {
                    com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
                    V(g10);
                    String strY = c1777n7.f18178a.y();
                    C3247p.h(str);
                    c1209xF = g10.F("events", strY, str);
                    if (c1209xF != null) {
                        map2.put(str, c1209xF);
                    }
                }
                if (c1209xF != null && c1209xF.f7818i == null) {
                    Long l9 = c1209xF.f7819j;
                    if (l9 != null && l9.longValue() > 1) {
                        k0();
                        t6.s(e10, "_sr", l9);
                    }
                    Boolean bool = c1209xF.f7820k;
                    if (bool != null && bool.booleanValue()) {
                        k0();
                        t6.s(e10, "_efs", 1L);
                    }
                    arrayList.add((F8) e10.p());
                }
                q10.b0(i11, e10);
            } else {
                C1151o3 c1151o3 = this.f7505a;
                V(c1151o3);
                String strY2 = c1777n7.f18178a.y();
                String strA = c1151o3.a(strY2, "measurement.account.time_zone_offset_minutes");
                long j10 = 0;
                if (!TextUtils.isEmpty(strA)) {
                    try {
                        j10 = Long.parseLong(strA);
                    } catch (NumberFormatException e11) {
                        N2 n10 = c1151o3.f7124a.f7580f;
                        C1178s3.m(n10);
                        n10.f6998i.c(N2.p(strY2), e11, "Unable to parse timezone offset. appId");
                    }
                }
                l0();
                long jA = e10.A();
                long j11 = j10 * C2527f4.b.f24736b;
                long j12 = jA + j11;
                F8 f10 = (F8) e10.p();
                Long l10 = 1L;
                if (TextUtils.isEmpty("_dbg")) {
                    V(c1151o3);
                    String strY3 = c1777n7.f18178a.y();
                    String strY4 = e10.y();
                    c1151o3.g();
                    c1151o3.m(strY3);
                    map = (Map) c1151o3.f7471j.get(strY3);
                    if (map != null) {
                        iIntValue = 1;
                    } else {
                        iIntValue = 1;
                    }
                } else {
                    Iterator it = f10.B().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            J8 j13 = (J8) it.next();
                            if ("_dbg".equals(j13.z())) {
                                if (l10.equals(Long.valueOf(j13.D()))) {
                                    iIntValue = 1;
                                }
                            }
                        }
                        V(c1151o3);
                        String strY5 = c1777n7.f18178a.y();
                        String strY6 = e10.y();
                        c1151o3.g();
                        c1151o3.m(strY5);
                        map = (Map) c1151o3.f7471j.get(strY5);
                        if (map != null || (num = (Integer) map.get(strY6)) == null) {
                            iIntValue = 1;
                        } else {
                            iIntValue = num.intValue();
                        }
                    }
                }
                if (iIntValue <= 0) {
                    c().f6998i.c(e10.y(), Integer.valueOf(iIntValue), "Sample rate must be positive. event, rate");
                    arrayList.add((F8) e10.p());
                    q10.b0(i11, e10);
                } else {
                    C1209x c1209xB = (C1209x) map2.get(e10.y());
                    if (c1209xB == null) {
                        com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                        V(g11);
                        c1209xB = g11.F("events", c1777n7.f18178a.y(), e10.y());
                        if (c1209xB == null) {
                            c().f6998i.c(c1777n7.f18178a.y(), e10.y(), "Event being bundled has no eventAggregate. appId, eventName");
                            c1209xB = new C1209x(c1777n7.f18178a.y(), e10.y(), 1L, 1L, 1L, e10.A(), 0L, null, null, null, null);
                        }
                    }
                    k0();
                    J8 j8U2 = t6.u((F8) e10.p(), "_eid");
                    Long l11 = (Long) (j8U2 == null ? null : t6.B(j8U2));
                    if (l11 != null) {
                        i10 = 1;
                        z10 = true;
                    } else {
                        i10 = 1;
                        z10 = false;
                    }
                    if (iIntValue == i10) {
                        arrayList.add((F8) e10.p());
                        if (z10 && (c1209xB.f7818i != null || c1209xB.f7819j != null || c1209xB.f7820k != null)) {
                            map2.put(e10.y(), c1209xB.b(null, null, null));
                        }
                        q10.b0(i11, e10);
                    } else {
                        long j14 = j12 / C2527f4.b.f24738d;
                        if (secureRandomK0.nextInt(iIntValue) == 0) {
                            k0();
                            Long lValueOf = Long.valueOf(iIntValue);
                            t6.s(e10, "_sr", lValueOf);
                            arrayList.add((F8) e10.p());
                            if (z10) {
                                c1209xB = c1209xB.b(null, lValueOf, null);
                            }
                            map2.put(e10.y(), new C1209x(c1209xB.f7810a, c1209xB.f7811b, c1209xB.f7812c, c1209xB.f7813d, c1209xB.f7814e, c1209xB.f7815f, e10.A(), Long.valueOf(j14), c1209xB.f7818i, c1209xB.f7819j, c1209xB.f7820k));
                        } else {
                            Long l12 = c1209xB.f7817h;
                            if (l12 != null) {
                                jI = l12.longValue();
                            } else {
                                l0();
                                jI = (((F8) e10.f17495b).I() + j11) / C2527f4.b.f24738d;
                            }
                            if (jI != j14) {
                                k0();
                                t6.s(e10, "_efs", 1L);
                                k0();
                                Long lValueOf2 = Long.valueOf(iIntValue);
                                t6.s(e10, "_sr", lValueOf2);
                                arrayList.add((F8) e10.p());
                                if (z10) {
                                    c1209xB = c1209xB.b(null, lValueOf2, Boolean.TRUE);
                                }
                                map2.put(e10.y(), new C1209x(c1209xB.f7810a, c1209xB.f7811b, c1209xB.f7812c, c1209xB.f7813d, c1209xB.f7814e, c1209xB.f7815f, e10.A(), Long.valueOf(j14), c1209xB.f7818i, c1209xB.f7819j, c1209xB.f7820k));
                            } else if (z10) {
                                map2.put(e10.y(), c1209xB.b(l11, null, null));
                            }
                        }
                        q10.b0(i11, e10);
                    }
                }
            }
        }
        if (arrayList.size() < q10.Y()) {
            q10.m();
            ((R8) q10.f17495b).k0();
            q10.m();
            ((R8) q10.f17495b).j0(arrayList);
        }
        for (Map.Entry entry : map2.entrySet()) {
            com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
            V(g12);
            g12.G("events", (C1209x) entry.getValue());
        }
    }

    public final void K(Q8 q10, long j10, boolean z10) {
        w6 w6Var;
        Object obj;
        String str = true != z10 ? "_lte" : "_se";
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        w6 w6VarF0 = g10.f0(q10.z(), str);
        if (w6VarF0 == null || (obj = w6VarF0.f7809e) == null) {
            String strZ = q10.z();
            d().getClass();
            w6Var = new w6(strZ, "auto", str, System.currentTimeMillis(), Long.valueOf(j10));
        } else {
            String strZ2 = q10.z();
            d().getClass();
            w6Var = new w6(strZ2, "auto", str, System.currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j10));
        }
        C1627e9 c1627e9H = C1644f9.H();
        c1627e9H.m();
        ((C1644f9) c1627e9H.f17495b).J(str);
        d().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1627e9H.m();
        ((C1644f9) c1627e9H.f17495b).I(jCurrentTimeMillis);
        Object obj2 = w6Var.f7809e;
        long jLongValue = ((Long) obj2).longValue();
        c1627e9H.m();
        ((C1644f9) c1627e9H.f17495b).M(jLongValue);
        C1644f9 c1644f9 = (C1644f9) c1627e9H.p();
        int iU = t6.U(q10, str);
        if (iU >= 0) {
            q10.m();
            ((R8) q10.f17495b).m0(iU, c1644f9);
        } else {
            q10.m();
            ((R8) q10.f17495b).n0(c1644f9);
        }
        if (j10 > 0) {
            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
            V(g11);
            g11.e0(w6Var);
            c().f7003n.c(true != z10 ? "lifetime" : "session-scoped", obj2, "Updated engagement user property. scope, value");
        }
    }

    public final boolean L(E8 e10, E8 e11) {
        C3247p.b("_e".equals(e10.y()));
        k0();
        J8 j8U = t6.u((F8) e10.p(), "_sc");
        String strB = j8U == null ? null : j8U.B();
        k0();
        J8 j8U2 = t6.u((F8) e11.p(), "_pc");
        String strB2 = j8U2 != null ? j8U2.B() : null;
        if (strB2 == null || !strB2.equals(strB)) {
            return false;
        }
        C3247p.b("_e".equals(e10.y()));
        k0();
        J8 j8U3 = t6.u((F8) e10.p(), "_et");
        if (j8U3 == null || !j8U3.C() || j8U3.D() <= 0) {
            return true;
        }
        long jD = j8U3.D();
        k0();
        J8 j8U4 = t6.u((F8) e11.p(), "_et");
        if (j8U4 != null && j8U4.D() > 0) {
            jD += j8U4.D();
        }
        k0();
        t6.s(e11, "_et", Long.valueOf(jD));
        k0();
        t6.s(e10, "_fr", 1L);
        return true;
    }

    public final void M(E8 e10, String str, String str2) {
        ArrayList arrayList = new ArrayList(e10.s());
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                i10 = -1;
                break;
            } else if (str.equals(((J8) arrayList.get(i10)).z())) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 == -1) {
            return;
        }
        double dH = e10.u(i10).H() * 1000000.0d;
        if (dH == 0.0d) {
            dH = e10.u(i10).D() * 1000000.0d;
        }
        if (dH > 9.223372036854776E18d || dH < -9.223372036854776E18d) {
            c().f6998i.c(N2.p(str2), Double.valueOf(dH), android.support.v4.media.session.c.k("Data lost. Purchase ", str, " is too big. appId"));
            return;
        }
        e10.x(i10);
        I8 i8K = J8.K();
        i8K.s(str);
        i8K.u(Math.round(dH));
        e10.v((J8) i8K.p());
    }

    public final boolean N() {
        Dc.a.o(this);
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        if (g10.B("select count(1) > 0 from raw_events", null) != 0) {
            return true;
        }
        com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
        V(g11);
        return !TextUtils.isEmpty(g11.t());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0084  */
    /* JADX WARN: Code duplicated, block: B:87:0x02fe  */
    public final void O() {
        boolean z10;
        long jMax;
        long jMax2;
        int iIntValue;
        Dc.a.o(this);
        if (this.f7520p > 0) {
            d().getClass();
            long jAbs = C2527f4.b.f24737c - Math.abs(SystemClock.elapsedRealtime() - this.f7520p);
            if (jAbs > 0) {
                c().f7003n.b(Long.valueOf(jAbs), "Upload has been suspended. Will update scheduling later in approximately ms");
                i0().a();
                C1878t7 c1878t7 = this.f7509e;
                V(c1878t7);
                c1878t7.m();
                return;
            }
            this.f7520p = 0L;
        }
        if (!this.f7517m.i() || !N()) {
            c().f7003n.a("Nothing to upload or uploading impossible");
            i0().a();
            C1878t7 c1878t8 = this.f7509e;
            V(c1878t8);
            c1878t8.m();
            return;
        }
        d().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        f0();
        long jMax3 = Math.max(0L, ((Long) C1198v2.f7710Y.a(null)).longValue());
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        if (g10.B("select count(1) > 0 from raw_events where realtime = 1", null) != 0) {
            z10 = true;
        } else {
            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
            V(g11);
            if (g11.B("select count(1) > 0 from queue where has_realtime = 1", null) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            String strK = f0().k("debug.firebase.analytics.app");
            if (TextUtils.isEmpty(strK) || ".none.".equals(strK)) {
                f0();
                jMax = Math.max(0L, ((Long) C1198v2.f7698S.a(null)).longValue());
            } else {
                f0();
                jMax = Math.max(0L, ((Long) C1198v2.f7700T.a(null)).longValue());
            }
        } else {
            f0();
            jMax = Math.max(0L, ((Long) C1198v2.f7696R.a(null)).longValue());
        }
        long jA = this.f7513i.f6961h.a();
        long jA2 = this.f7513i.f6962i.a();
        com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
        V(g12);
        long j10 = jMax;
        long jC = g12.C("select max(bundle_end_timestamp) from queue", null, 0L);
        com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
        V(g13);
        long jMax4 = Math.max(jC, g13.C("select max(timestamp) from raw_events", null, 0L));
        t6 t6Var = this.f7511g;
        if (jMax4 != 0) {
            long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
            long jAbs3 = jCurrentTimeMillis - Math.abs(jA - jCurrentTimeMillis);
            long jAbs4 = jCurrentTimeMillis - Math.abs(jA2 - jCurrentTimeMillis);
            jMax2 = jAbs2 + jMax3;
            long jMax5 = Math.max(jAbs3, jAbs4);
            if (z10 && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + j10;
            }
            V(t6Var);
            if (!t6Var.Q(jMax5, j10)) {
                jMax2 = jMax5 + j10;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i10 = 0;
                while (true) {
                    f0();
                    if (i10 >= Math.min(20, Math.max(0, ((Integer) C1198v2.f7715a0.a(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    f0();
                    jMax2 += Math.max(0L, ((Long) C1198v2.f7712Z.a(null)).longValue()) * (1 << i10);
                    if (jMax2 > jAbs4) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        } else {
            jMax2 = 0;
            break;
        }
        if (jMax2 == 0) {
            c().f7003n.a("Next upload time is 0");
            i0().a();
            C1878t7 c1878t9 = this.f7509e;
            V(c1878t9);
            c1878t9.m();
            return;
        }
        S2 s10 = this.f7506b;
        V(s10);
        if (!s10.l()) {
            c().f7003n.a("No network");
            U2 u2I0 = i0();
            p6 p6Var = u2I0.f7105a;
            p6Var.m0();
            p6Var.e().g();
            if (!u2I0.f7106b) {
                p6Var.f7517m.f7575a.registerReceiver(u2I0, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                S2 s11 = p6Var.f7506b;
                V(s11);
                u2I0.f7107c = s11.l();
                p6Var.c().f7003n.b(Boolean.valueOf(u2I0.f7107c), "Registering connectivity change receiver. Network connected");
                u2I0.f7106b = true;
            }
            C1878t7 c1878t10 = this.f7509e;
            V(c1878t10);
            c1878t10.m();
            return;
        }
        long jA3 = this.f7513i.f6960g.a();
        f0();
        long jMax6 = Math.max(0L, ((Long) C1198v2.f7694Q.a(null)).longValue());
        V(t6Var);
        if (!t6Var.Q(jA3, jMax6)) {
            jMax2 = Math.max(jMax2, jA3 + jMax6);
        }
        i0().a();
        d().getClass();
        long jCurrentTimeMillis2 = jMax2 - System.currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            f0();
            jCurrentTimeMillis2 = Math.max(0L, ((Long) C1198v2.f7702U.a(null)).longValue());
            X2 x10 = this.f7513i.f6961h;
            d().getClass();
            x10.b(System.currentTimeMillis());
        }
        c().f7003n.b(Long.valueOf(jCurrentTimeMillis2), "Upload scheduled in approximately ms");
        C1878t7 c1878t11 = this.f7509e;
        V(c1878t11);
        c1878t11.i();
        C1178s3 c1178s3 = c1878t11.f7124a;
        c1178s3.getClass();
        Context context = c1178s3.f7575a;
        boolean zH0 = z6.h0(context);
        N2 n10 = c1178s3.f7580f;
        if (!zH0) {
            C1178s3.m(n10);
            n10.f7002m.a("Receiver not registered/enabled");
        }
        if (!z6.D(context)) {
            C1178s3.m(n10);
            n10.f7002m.a("Service not registered/enabled");
        }
        c1878t11.m();
        C1178s3.m(n10);
        n10.f7003n.b(Long.valueOf(jCurrentTimeMillis2), "Scheduling upload, millis");
        c1178s3.f7585k.getClass();
        SystemClock.elapsedRealtime();
        if (jCurrentTimeMillis2 < C1133m.j() && !c1878t11.l().c()) {
            c1878t11.l().b(jCurrentTimeMillis2);
        }
        ComponentName componentName = new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iN = c1878t11.n();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        JobInfo jobInfoBuild = new JobInfo.Builder(iN, componentName).setMinimumLatency(jCurrentTimeMillis2).setOverrideDeadline(jCurrentTimeMillis2 + jCurrentTimeMillis2).setExtras(persistableBundle).build();
        Method method = C1640f5.f18003a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        jobScheduler.getClass();
        Method method2 = C1640f5.f18003a;
        if (method2 == null || context.checkSelfPermission("android.permission.UPDATE_DEVICE_STATS") != 0) {
            jobScheduler.schedule(jobInfoBuild);
            return;
        }
        Method method3 = C1640f5.f18004b;
        if (method3 != null) {
            try {
                Integer num = (Integer) method3.invoke(UserHandle.class, null);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
            } catch (IllegalAccessException | InvocationTargetException e10) {
                if (Log.isLoggable("JobSchedulerCompat", 6)) {
                    Log.e("JobSchedulerCompat", "myUserId invocation illegal", e10);
                }
            }
        } else {
            iIntValue = 0;
        }
        try {
        } catch (IllegalAccessException | InvocationTargetException e11) {
            Log.e("UploadAlarm", "error calling scheduleAsPackage", e11);
            jobScheduler.schedule(jobInfoBuild);
        }
    }

    public final void P() {
        e().g();
        if (this.f7525u || this.f7526v || this.f7527w) {
            N2 n2C = c();
            n2C.f7003n.d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.f7525u), Boolean.valueOf(this.f7526v), Boolean.valueOf(this.f7527w));
            return;
        }
        c().f7003n.a("Stopping uploading service(s)");
        ArrayList arrayList = this.f7522r;
        if (arrayList == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ArrayList arrayList2 = this.f7522r;
        C3247p.h(arrayList2);
        arrayList2.clear();
    }

    public final Boolean Q(C1097h2 c1097h2) {
        try {
            long jT = c1097h2.T();
            C1178s3 c1178s3 = this.f7517m;
            if (jT != -2147483648L) {
                if (c1097h2.T() == p402z5.d.a(c1178s3.f7575a).b(0, c1097h2.H()).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = p402z5.d.a(c1178s3.f7575a).b(0, c1097h2.H()).versionName;
                String strR = c1097h2.R();
                if (strR != null && strR.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final E6 R(String str) {
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C1097h2 c1097h2N0 = g10.n0(str);
        if (c1097h2N0 == null || TextUtils.isEmpty(c1097h2N0.R())) {
            c().f7002m.b(str, "No app data available; dropping");
            return null;
        }
        Boolean boolQ = Q(c1097h2N0);
        if (boolQ != null && !boolQ.booleanValue()) {
            N2 n2C = c();
            n2C.f6995f.b(N2.p(str), "App version does not match; dropping. appId");
            return null;
        }
        String strK = c1097h2N0.K();
        String strR = c1097h2N0.R();
        long jT = c1097h2N0.T();
        C1178s3 c1178s3 = c1097h2N0.f7329a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.g();
        String str2 = c1097h2N0.f7340l;
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.g();
        long j10 = c1097h2N0.f7341m;
        V6 v12 = c1178s3.f7581g;
        C1178s3.m(v12);
        v12.g();
        long j11 = c1097h2N0.f7342n;
        V6 v13 = c1178s3.f7581g;
        C1178s3.m(v13);
        v13.g();
        boolean z10 = c1097h2N0.f7343o;
        String strN = c1097h2N0.N();
        V6 v14 = c1178s3.f7581g;
        C1178s3.m(v14);
        v14.g();
        boolean z11 = c1097h2N0.f7344p;
        Boolean boolA = c1097h2N0.A();
        long jB = c1097h2N0.b();
        V6 v15 = c1178s3.f7581g;
        C1178s3.m(v15);
        v15.g();
        ArrayList arrayList = c1097h2N0.f7347s;
        String strH = a(str).h();
        boolean zC = c1097h2N0.C();
        V6 v16 = c1178s3.f7581g;
        C1178s3.m(v16);
        v16.g();
        long j12 = c1097h2N0.f7350v;
        C1945x6 c1945x6A = a(str);
        String str3 = p0(str).f18443b;
        V6 v17 = c1178s3.f7581g;
        C1178s3.m(v17);
        v17.g();
        int i10 = c1097h2N0.f7352x;
        V6 v18 = c1178s3.f7581g;
        C1178s3.m(v18);
        v18.g();
        long j13 = c1097h2N0.f7307B;
        String strG = c1097h2N0.G();
        String strS = c1097h2N0.s();
        int iT = c1097h2N0.t();
        V6 v19 = c1178s3.f7581g;
        C1178s3.m(v19);
        v19.g();
        long j14 = c1097h2N0.f7316K;
        V6 v20 = c1178s3.f7581g;
        C1178s3.m(v20);
        v20.g();
        boolean z12 = c1097h2N0.f7317L;
        V6 v21 = c1178s3.f7581g;
        C1178s3.m(v21);
        v21.g();
        return new E6(str, strK, strR, jT, str2, j10, j11, (String) null, z10, false, strN, 0L, 0, z11, false, boolA, jB, (List) arrayList, strH, "", (String) null, zC, j12, c1945x6A.f18470b, str3, i10, j13, strG, strS, 0L, iT, 0L, j14, z12, c1097h2N0.f7318M);
    }

    public final boolean S(String str, String str2) {
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C1209x c1209xF = g10.F("events", str, str2);
        return c1209xF == null || c1209xF.f7812c < 1;
    }

    public final void T(int i10, int i11, String str, String str2) {
        e().g();
        if (i10 <= 0) {
            return;
        }
        if (f0().q(null, C1198v2.f7699S0)) {
            R6 r10 = this.f7515k;
            r10.b(i10, str, "bundles_count_scheduled_for_upload", str2);
            if (i11 > 0) {
                r10.b(i11, str, "events_count_scheduled_for_upload", str2);
                return;
            }
            return;
        }
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        g10.R(str, "bundles_count_scheduled_for_upload", str2, i10, 0L);
        if (i11 > 0) {
            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
            V(g11);
            g11.R(str, "events_count_scheduled_for_upload", str2, i11, 0L);
        }
    }

    public final void W() {
        Dc.a.o(this);
        if (this.f7519o) {
            return;
        }
        this.f7519o = true;
        e().g();
        FileLock fileLock = this.f7528x;
        C1178s3 c1178s3 = this.f7517m;
        if (fileLock == null || !fileLock.isValid()) {
            this.f7507c.f7124a.getClass();
            File filesDir = c1178s3.f7575a.getFilesDir();
            int i10 = com.google.android.gms.internal.measurement.Y4.f17834a;
            int i11 = AbstractC1606d5.f17958a;
            try {
                FileChannel channel = new RandomAccessFile(new File(new File(filesDir, "google_app_measurement.db").getPath()), "rw").getChannel();
                this.f7529y = channel;
                FileLock fileLockTryLock = channel.tryLock();
                this.f7528x = fileLockTryLock;
                if (fileLockTryLock == null) {
                    c().f6995f.a("Storage concurrent data access panic");
                    return;
                }
                c().f7003n.a("Storage concurrent access okay");
            } catch (FileNotFoundException e10) {
                c().f6995f.b(e10, "Failed to acquire storage lock");
                return;
            } catch (IOException e11) {
                c().f6995f.b(e11, "Failed to access storage lock file");
                return;
            } catch (OverlappingFileLockException e12) {
                c().f6998i.b(e12, "Storage lock already acquired");
                return;
            }
        } else {
            c().f7003n.a("Storage concurrent access okay");
        }
        FileChannel fileChannel = this.f7529y;
        e().g();
        int i12 = 0;
        if (fileChannel == null || !fileChannel.isOpen()) {
            c().f6995f.a("Bad channel to read from");
        } else {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            try {
                fileChannel.position(0L);
                int i13 = fileChannel.read(byteBufferAllocate);
                if (i13 == 4) {
                    byteBufferAllocate.flip();
                    i12 = byteBufferAllocate.getInt();
                } else if (i13 != -1) {
                    c().f6998i.b(Integer.valueOf(i13), "Unexpected data length. Bytes read");
                }
            } catch (IOException e13) {
                c().f6995f.b(e13, "Failed to read from channel");
            }
        }
        D2 d2S = c1178s3.s();
        d2S.h();
        int i14 = d2S.f6791e;
        e().g();
        if (i12 > i14) {
            N2 n2C = c();
            n2C.f6995f.c(Integer.valueOf(i12), Integer.valueOf(i14), "Panic: can't downgrade version. Previous, current version");
            return;
        }
        if (i12 < i14) {
            FileChannel fileChannel2 = this.f7529y;
            e().g();
            if (fileChannel2 == null || !fileChannel2.isOpen()) {
                c().f6995f.a("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                byteBufferAllocate2.putInt(i14);
                byteBufferAllocate2.flip();
                try {
                    fileChannel2.truncate(0L);
                    fileChannel2.write(byteBufferAllocate2);
                    fileChannel2.force(true);
                    if (fileChannel2.size() != 4) {
                        c().f6995f.b(Long.valueOf(fileChannel2.size()), "Error writing to channel. Bytes written");
                    }
                    N2 n2C2 = c();
                    n2C2.f7003n.c(Integer.valueOf(i12), Integer.valueOf(i14), "Storage version upgraded. Previous, current version");
                    return;
                } catch (IOException e14) {
                    c().f6995f.b(e14, "Failed to write to channel");
                }
            }
            N2 n2C3 = c();
            n2C3.f6995f.c(Integer.valueOf(i12), Integer.valueOf(i14), "Storage version upgrade failed. Previous, current version");
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f9  */
    public final void X(u6 u6Var, E6 e10) {
        C1209x c1209xF;
        long jLongValue;
        e().g();
        m0();
        if (U(e10)) {
            if (!e10.f6845h) {
                d0(e10);
                return;
            }
            z6 z6VarL0 = l0();
            String str = u6Var.f7652b;
            int iV0 = z6VarL0.v0(str);
            C1109i6 c1109i6 = this.f7504K;
            if (iV0 != 0) {
                l0();
                f0();
                String strQ = z6.q(24, str, true);
                int length = str != null ? str.length() : 0;
                l0();
                z6.A(c1109i6, e10.f6838a, iV0, "_ev", strQ, length);
                return;
            }
            int iX = l0().x(u6Var.zza(), str);
            if (iX != 0) {
                l0();
                f0();
                String strQ2 = z6.q(24, str, true);
                Object objZza = u6Var.zza();
                int length2 = (objZza == null || !((objZza instanceof String) || (objZza instanceof CharSequence))) ? 0 : objZza.toString().length();
                l0();
                z6.A(c1109i6, e10.f6838a, iX, "_ev", strQ2, length2);
                return;
            }
            Object objY = l0().y(u6Var.zza(), str);
            if (objY != null) {
                boolean zEquals = "_sid".equals(str);
                String str2 = e10.f6838a;
                if (zEquals) {
                    C3247p.h(str2);
                    com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
                    V(g10);
                    w6 w6VarF0 = g10.f0(str2, "_sno");
                    if (w6VarF0 != null) {
                        Object obj = w6VarF0.f7809e;
                        if (obj instanceof Long) {
                            jLongValue = ((Long) obj).longValue();
                        } else {
                            if (w6VarF0 != null) {
                                c().f6998i.b(w6VarF0.f7809e, "Retrieved last session number from database does not contain a valid (long) value");
                            }
                            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                            V(g11);
                            c1209xF = g11.F("events", str2, "_s");
                            if (c1209xF != null) {
                                N2 n2C = c();
                                long j10 = c1209xF.f7812c;
                                n2C.f7003n.b(Long.valueOf(j10), "Backfill the session number. Last used session number");
                                jLongValue = j10;
                            } else {
                                jLongValue = 0;
                            }
                        }
                    } else {
                        if (w6VarF0 != null) {
                            c().f6998i.b(w6VarF0.f7809e, "Retrieved last session number from database does not contain a valid (long) value");
                        }
                        com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                        V(g12);
                        c1209xF = g12.F("events", str2, "_s");
                        if (c1209xF != null) {
                            N2 n2C2 = c();
                            long j11 = c1209xF.f7812c;
                            n2C2.f7003n.b(Long.valueOf(j11), "Backfill the session number. Last used session number");
                            jLongValue = j11;
                        } else {
                            jLongValue = 0;
                        }
                    }
                    X(new u6("_sno", u6Var.f7653c, Long.valueOf(jLongValue + 1), u6Var.f7656f), e10);
                }
                C3247p.h(str2);
                String str3 = u6Var.f7656f;
                C3247p.h(str3);
                w6 w6Var = new w6(str2, str3, str, u6Var.f7653c, objY);
                N2 n2C3 = c();
                C1178s3 c1178s3 = this.f7517m;
                F2 f10 = c1178s3.f7584j;
                String str4 = w6Var.f7807c;
                n2C3.f7003n.c(f10.c(str4), objY, "Setting user property");
                com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
                V(g13);
                g13.W();
                try {
                    boolean zEquals2 = "_id".equals(str4);
                    Object obj2 = w6Var.f7809e;
                    if (zEquals2) {
                        com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
                        V(g14);
                        w6 w6VarF1 = g14.f0(str2, "_id");
                        if (w6VarF1 != null && !obj2.equals(w6VarF1.f7809e)) {
                            com.google.android.gms.internal.measurement.G6 g15 = this.f7507c;
                            V(g15);
                            g15.d0(str2, "_lair");
                        }
                    }
                    d0(e10);
                    com.google.android.gms.internal.measurement.G6 g16 = this.f7507c;
                    V(g16);
                    boolean zE0 = g16.e0(w6Var);
                    if ("_sid".equals(str)) {
                        t6 t6Var = this.f7511g;
                        V(t6Var);
                        String str5 = e10.f6858u;
                        long jR = TextUtils.isEmpty(str5) ? 0L : t6Var.R(str5.getBytes(StandardCharsets.UTF_8));
                        com.google.android.gms.internal.measurement.G6 g17 = this.f7507c;
                        V(g17);
                        C1097h2 c1097h2N0 = g17.n0(str2);
                        if (c1097h2N0 != null) {
                            c1097h2N0.E(jR);
                            if (c1097h2N0.o()) {
                                com.google.android.gms.internal.measurement.G6 g18 = this.f7507c;
                                V(g18);
                                g18.m(c1097h2N0, false);
                            }
                        }
                    }
                    com.google.android.gms.internal.measurement.G6 g19 = this.f7507c;
                    V(g19);
                    g19.X();
                    if (!zE0) {
                        c().f6995f.c(c1178s3.f7584j.c(str4), obj2, "Too many unique user properties are set. Ignoring user property");
                        l0();
                        z6.A(c1109i6, str2, 9, null, null, 0);
                    }
                } finally {
                    com.google.android.gms.internal.measurement.G6 g20 = this.f7507c;
                    V(g20);
                    g20.Y();
                }
            }
        }
    }

    public final void Y(String str, E6 e10) {
        e().g();
        m0();
        if (U(e10)) {
            if (!e10.f6845h) {
                d0(e10);
                return;
            }
            Boolean boolE0 = e0(e10);
            if ("_npa".equals(str) && boolE0 != null) {
                c().f7002m.a("Falling back to manifest metadata value for ad personalization");
                d().getClass();
                X(new u6("_npa", System.currentTimeMillis(), Long.valueOf(true != boolE0.booleanValue() ? 0L : 1L), "auto"), e10);
                return;
            }
            N2 n2C = c();
            C1178s3 c1178s3 = this.f7517m;
            n2C.f7002m.b(c1178s3.f7584j.c(str), "Removing user property");
            com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
            V(g10);
            g10.W();
            try {
                d0(e10);
                boolean zEquals = "_id".equals(str);
                String str2 = e10.f6838a;
                if (zEquals) {
                    com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                    V(g11);
                    C3247p.h(str2);
                    g11.d0(str2, "_lair");
                }
                com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                V(g12);
                C3247p.h(str2);
                g12.d0(str2, str);
                com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
                V(g13);
                g13.X();
                c().f7002m.b(c1178s3.f7584j.c(str), "User property removed");
            } finally {
                com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
                V(g14);
                g14.Y();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0290 A[Catch: all -> 0x01e3, TryCatch #1 {all -> 0x01e3, blocks: (B:60:0x017f, B:63:0x018d, B:65:0x0193, B:100:0x0264, B:102:0x0290, B:103:0x0293, B:70:0x01b1, B:72:0x01d7, B:75:0x01e8, B:77:0x01ef, B:79:0x01f5, B:81:0x01ff, B:83:0x0205, B:85:0x020b, B:87:0x0211, B:88:0x0216, B:94:0x022f, B:96:0x0233, B:97:0x0242, B:98:0x024d, B:99:0x0258), top: B:163:0x017f, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02ad A[Catch: all -> 0x02c2, TRY_LEAVE, TryCatch #0 {all -> 0x02c2, blocks: (B:105:0x0298, B:107:0x02ad, B:147:0x0361, B:148:0x0364, B:156:0x0414, B:112:0x02c5, B:117:0x02e4, B:119:0x02ec, B:123:0x02f8, B:126:0x0304, B:130:0x0310, B:133:0x0325, B:138:0x0344, B:140:0x034a, B:142:0x0352, B:144:0x0358, B:136:0x0332, B:115:0x02d2, B:149:0x038d, B:151:0x03c5, B:152:0x03c8, B:153:0x03ee, B:155:0x03f6), top: B:161:0x013c, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02e4 A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:105:0x0298, B:107:0x02ad, B:147:0x0361, B:148:0x0364, B:156:0x0414, B:112:0x02c5, B:117:0x02e4, B:119:0x02ec, B:123:0x02f8, B:126:0x0304, B:130:0x0310, B:133:0x0325, B:138:0x0344, B:140:0x034a, B:142:0x0352, B:144:0x0358, B:136:0x0332, B:115:0x02d2, B:149:0x038d, B:151:0x03c5, B:152:0x03c8, B:153:0x03ee, B:155:0x03f6), top: B:161:0x013c, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02ec A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:105:0x0298, B:107:0x02ad, B:147:0x0361, B:148:0x0364, B:156:0x0414, B:112:0x02c5, B:117:0x02e4, B:119:0x02ec, B:123:0x02f8, B:126:0x0304, B:130:0x0310, B:133:0x0325, B:138:0x0344, B:140:0x034a, B:142:0x0352, B:144:0x0358, B:136:0x0332, B:115:0x02d2, B:149:0x038d, B:151:0x03c5, B:152:0x03c8, B:153:0x03ee, B:155:0x03f6), top: B:161:0x013c, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f8 A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:105:0x0298, B:107:0x02ad, B:147:0x0361, B:148:0x0364, B:156:0x0414, B:112:0x02c5, B:117:0x02e4, B:119:0x02ec, B:123:0x02f8, B:126:0x0304, B:130:0x0310, B:133:0x0325, B:138:0x0344, B:140:0x034a, B:142:0x0352, B:144:0x0358, B:136:0x0332, B:115:0x02d2, B:149:0x038d, B:151:0x03c5, B:152:0x03c8, B:153:0x03ee, B:155:0x03f6), top: B:161:0x013c, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0301  */
    /* JADX WARN: Code duplicated, block: B:125:0x0303  */
    /* JADX WARN: Code duplicated, block: B:128:0x030b  */
    /* JADX WARN: Code duplicated, block: B:129:0x030e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0323  */
    /* JADX WARN: Code duplicated, block: B:138:0x0344 A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:105:0x0298, B:107:0x02ad, B:147:0x0361, B:148:0x0364, B:156:0x0414, B:112:0x02c5, B:117:0x02e4, B:119:0x02ec, B:123:0x02f8, B:126:0x0304, B:130:0x0310, B:133:0x0325, B:138:0x0344, B:140:0x034a, B:142:0x0352, B:144:0x0358, B:136:0x0332, B:115:0x02d2, B:149:0x038d, B:151:0x03c5, B:152:0x03c8, B:153:0x03ee, B:155:0x03f6), top: B:161:0x013c, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x034a A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:105:0x0298, B:107:0x02ad, B:147:0x0361, B:148:0x0364, B:156:0x0414, B:112:0x02c5, B:117:0x02e4, B:119:0x02ec, B:123:0x02f8, B:126:0x0304, B:130:0x0310, B:133:0x0325, B:138:0x0344, B:140:0x034a, B:142:0x0352, B:144:0x0358, B:136:0x0332, B:115:0x02d2, B:149:0x038d, B:151:0x03c5, B:152:0x03c8, B:153:0x03ee, B:155:0x03f6), top: B:161:0x013c, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0350  */
    /* JADX WARN: Code duplicated, block: B:144:0x0358 A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:105:0x0298, B:107:0x02ad, B:147:0x0361, B:148:0x0364, B:156:0x0414, B:112:0x02c5, B:117:0x02e4, B:119:0x02ec, B:123:0x02f8, B:126:0x0304, B:130:0x0310, B:133:0x0325, B:138:0x0344, B:140:0x034a, B:142:0x0352, B:144:0x0358, B:136:0x0332, B:115:0x02d2, B:149:0x038d, B:151:0x03c5, B:152:0x03c8, B:153:0x03ee, B:155:0x03f6), top: B:161:0x013c, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x0361 A[Catch: all -> 0x02c2, TryCatch #0 {all -> 0x02c2, blocks: (B:105:0x0298, B:107:0x02ad, B:147:0x0361, B:148:0x0364, B:156:0x0414, B:112:0x02c5, B:117:0x02e4, B:119:0x02ec, B:123:0x02f8, B:126:0x0304, B:130:0x0310, B:133:0x0325, B:138:0x0344, B:140:0x034a, B:142:0x0352, B:144:0x0358, B:136:0x0332, B:115:0x02d2, B:149:0x038d, B:151:0x03c5, B:152:0x03c8, B:153:0x03ee, B:155:0x03f6), top: B:161:0x013c, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x02c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0185  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12, types: [S5.p6] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [S5.p6] */
    /* JADX WARN: Type inference failed for: r4v2, types: [S5.p6] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final void Z(E6 e10) throws Throwable {
        long jElapsedRealtime;
        ?? r10;
        C1209x c1209xF;
        p6 p6Var;
        long j10;
        C1178s3 c1178s3;
        String str;
        Bundle bundle;
        String str2;
        long jY;
        C1178s3 c1178s4;
        PackageInfo packageInfoB;
        E6 e11;
        ApplicationInfo applicationInfoA;
        long j11;
        long j12;
        boolean z10;
        long j13;
        C1178s3 c1178s5 = this.f7517m;
        e().g();
        m0();
        C3247p.h(e10);
        String str3 = e10.f6838a;
        C3247p.e(str3);
        if (!U(e10)) {
            return;
        }
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C1097h2 c1097h2N0 = g10.n0(str3);
        if (c1097h2N0 != null && TextUtils.isEmpty(c1097h2N0.K()) && !TextUtils.isEmpty(e10.f6839b)) {
            c1097h2N0.f(0L);
            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
            V(g11);
            g11.m(c1097h2N0, false);
            C1151o3 c1151o3 = this.f7505a;
            V(c1151o3);
            c1151o3.g();
            c1151o3.f7470i.remove(str3);
        }
        if (!e10.f6845h) {
            d0(e10);
            return;
        }
        long jCurrentTimeMillis = e10.f6849l;
        if (jCurrentTimeMillis == 0) {
            d().getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
            d().getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = e10.f6834F;
        }
        int i10 = e10.f6850m;
        if (i10 != 0 && i10 != 1) {
            c().f6998i.c(N2.p(str3), Integer.valueOf(i10), "Incorrect app type, assuming installed app. appId, appType");
            i10 = 0;
        }
        com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
        V(g12);
        g12.W();
        try {
            com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
            V(g13);
            w6 w6VarF0 = g13.f0(str3, "_npa");
            Boolean boolE0 = e0(e10);
            if (w6VarF0 == null || "auto".equals(w6VarF0.f7806b)) {
                if (boolE0 != null) {
                    u6 u6Var = new u6("_npa", jCurrentTimeMillis, Long.valueOf(true != boolE0.booleanValue() ? 0L : 1L), "auto");
                    if (w6VarF0 == null || !w6VarF0.f7809e.equals(u6Var.f7654d)) {
                        X(u6Var, e10);
                    }
                } else if (w6VarF0 != null) {
                    Y("_npa", e10);
                }
            }
            if (f0().q(null, C1198v2.f7689N0)) {
                c0(e10, e10.f6832D);
            } else {
                c0(e10, jCurrentTimeMillis);
            }
            d0(e10);
            if (i10 == 0) {
                com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
                V(g14);
                c1209xF = g14.F("events", str3, "_f");
                r10 = 0;
            } else {
                com.google.android.gms.internal.measurement.G6 g15 = this.f7507c;
                V(g15);
                c1209xF = g15.F("events", str3, "_v");
                r10 = 1;
            }
            try {
                if (c1209xF == null) {
                    long j14 = ((jCurrentTimeMillis / C2527f4.b.f24737c) + 1) * C2527f4.b.f24737c;
                    boolean z11 = e10.f6852o;
                    if (r10 == 0) {
                        X(new u6("_fot", jCurrentTimeMillis, Long.valueOf(j14), "auto"), e10);
                        e().g();
                        C1066d3 c1066d3 = this.f7516l;
                        C3247p.h(c1066d3);
                        C1178s3 c1178s6 = c1066d3.f7256a;
                        if (str3 != null) {
                            try {
                                if (str3.isEmpty()) {
                                    str = str3;
                                    c1178s3 = c1178s5;
                                    j10 = jCurrentTimeMillis;
                                    N2 n10 = c1178s6.f7580f;
                                    C1178s3.m(n10);
                                    n10.f6999j.a("Install Referrer Reporter was called with invalid app package name");
                                } else {
                                    j10 = jCurrentTimeMillis;
                                    V6 v10 = c1178s6.f7581g;
                                    Context context = c1178s6.f7575a;
                                    C1178s3.m(v10);
                                    v10.g();
                                    boolean zA = c1066d3.a();
                                    c1178s3 = c1178s5;
                                    N2 n11 = c1178s6.f7580f;
                                    if (zA) {
                                        ServiceConnectionC1058c3 serviceConnectionC1058c3 = new ServiceConnectionC1058c3(c1066d3, str3);
                                        V6 v11 = c1178s6.f7581g;
                                        C1178s3.m(v11);
                                        v11.g();
                                        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                        str = str3;
                                        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                        PackageManager packageManager = context.getPackageManager();
                                        if (packageManager == null) {
                                            C1178s3.m(n11);
                                            n11.f6999j.a("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                        } else {
                                            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                                C1178s3.m(n11);
                                                n11.f7001l.a("Play Service for fetching Install Referrer is unavailable on device");
                                            } else {
                                                ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                                if (serviceInfo != null) {
                                                    String str4 = serviceInfo.packageName;
                                                    if (serviceInfo.name != null && "com.android.vending".equals(str4) && c1066d3.a()) {
                                                        try {
                                                            boolean zA2 = p355w5.a.b().a(context, new Intent(intent), serviceConnectionC1058c3, 1);
                                                            C1178s3.m(n11);
                                                            n11.f7003n.b(zA2 ? "available" : "not available", "Install Referrer Service is");
                                                        } catch (RuntimeException e12) {
                                                            C1178s3.m(n11);
                                                            n11.f6995f.b(e12.getMessage(), "Exception occurred while binding to Install Referrer Service");
                                                        }
                                                    } else {
                                                        C1178s3.m(n11);
                                                        n11.f6998i.a("Play Store version 8.3.73 or higher required for Install Referrer");
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        C1178s3.m(n11);
                                        n11.f7001l.a("Install Referrer Reporter is not available");
                                        str = str3;
                                    }
                                }
                                e().g();
                                m0();
                                bundle = new Bundle();
                                bundle.putLong("_c", 1L);
                                bundle.putLong("_r", 1L);
                                bundle.putLong("_uwa", 0L);
                                bundle.putLong("_pfo", 0L);
                                bundle.putLong("_sys", 0L);
                                bundle.putLong("_sysu", 0L);
                                bundle.putLong("_et", 1L);
                                if (z11) {
                                    bundle.putLong("_dac", 1L);
                                }
                                C3247p.h(str);
                                r10 = this;
                                com.google.android.gms.internal.measurement.G6 g16 = r10.f7507c;
                                V(g16);
                                str2 = str;
                                jY = g16.y(str2);
                                c1178s4 = c1178s3;
                                if (c1178s4.f7575a.getPackageManager() == null) {
                                    c().f6995f.b(N2.p(str2), "PackageManager is null, first open report might be inaccurate. appId");
                                    e11 = e10;
                                } else {
                                    try {
                                        packageInfoB = p402z5.d.a(c1178s4.f7575a).b(0, str2);
                                    } catch (PackageManager.NameNotFoundException e13) {
                                        c().f6995f.c(N2.p(str2), e13, "Package info is null, first open report might be inaccurate. appId");
                                        packageInfoB = null;
                                    }
                                    if (packageInfoB != null) {
                                        j12 = packageInfoB.firstInstallTime;
                                        if (j12 != 0) {
                                            if (j12 != packageInfoB.lastUpdateTime) {
                                                z10 = true;
                                            } else if (jY == 0) {
                                                bundle.putLong("_uwa", 1L);
                                                z10 = false;
                                                jY = 0;
                                            } else {
                                                z10 = false;
                                            }
                                            if (true != z10) {
                                                j13 = 0;
                                            } else {
                                                j13 = 1;
                                            }
                                            e11 = e10;
                                            r10.X(new u6("_fi", j10, Long.valueOf(j13), "auto"), e11);
                                        } else {
                                            e11 = e10;
                                        }
                                    } else {
                                        e11 = e10;
                                    }
                                    try {
                                        applicationInfoA = p402z5.d.a(c1178s4.f7575a).a(0, str2);
                                    } catch (PackageManager.NameNotFoundException e14) {
                                        c().f6995f.c(N2.p(str2), e14, "Application info is null, first open report might be inaccurate. appId");
                                        applicationInfoA = null;
                                    }
                                    if (applicationInfoA != null) {
                                        if ((applicationInfoA.flags & 1) != 0) {
                                            j11 = 1;
                                            bundle.putLong("_sys", 1L);
                                        } else {
                                            j11 = 1;
                                        }
                                        if ((applicationInfoA.flags & 128) != 0) {
                                            bundle.putLong("_sysu", j11);
                                        }
                                    }
                                }
                                if (jY >= 0) {
                                    bundle.putLong("_pfo", jY);
                                }
                                d().getClass();
                                bundle.putLong("_elt", System.currentTimeMillis());
                                r10.i(new C("_f", new C1223z(bundle), "auto", j10, jElapsedRealtime), e11);
                                r10 = r10;
                            } catch (Throwable th) {
                                th = th;
                                r10 = this;
                                com.google.android.gms.internal.measurement.G6 g17 = r10.f7507c;
                                V(g17);
                                g17.Y();
                                throw th;
                            }
                        } else {
                            str = str3;
                            c1178s3 = c1178s5;
                            j10 = jCurrentTimeMillis;
                            N2 n12 = c1178s6.f7580f;
                            C1178s3.m(n12);
                            n12.f6999j.a("Install Referrer Reporter was called with invalid app package name");
                            e().g();
                            m0();
                            bundle = new Bundle();
                            bundle.putLong("_c", 1L);
                            bundle.putLong("_r", 1L);
                            bundle.putLong("_uwa", 0L);
                            bundle.putLong("_pfo", 0L);
                            bundle.putLong("_sys", 0L);
                            bundle.putLong("_sysu", 0L);
                            bundle.putLong("_et", 1L);
                            if (z11) {
                                bundle.putLong("_dac", 1L);
                            }
                            C3247p.h(str);
                            r10 = this;
                            com.google.android.gms.internal.measurement.G6 g18 = r10.f7507c;
                            V(g18);
                            str2 = str;
                            jY = g18.y(str2);
                            c1178s4 = c1178s3;
                            if (c1178s4.f7575a.getPackageManager() == null) {
                                c().f6995f.b(N2.p(str2), "PackageManager is null, first open report might be inaccurate. appId");
                                e11 = e10;
                            } else {
                                packageInfoB = p402z5.d.a(c1178s4.f7575a).b(0, str2);
                                if (packageInfoB != null) {
                                    j12 = packageInfoB.firstInstallTime;
                                    if (j12 != 0) {
                                        if (j12 != packageInfoB.lastUpdateTime) {
                                            z10 = true;
                                        } else if (jY == 0) {
                                            bundle.putLong("_uwa", 1L);
                                            z10 = false;
                                            jY = 0;
                                        } else {
                                            z10 = false;
                                        }
                                        if (true != z10) {
                                            j13 = 0;
                                        } else {
                                            j13 = 1;
                                        }
                                        e11 = e10;
                                        r10.X(new u6("_fi", j10, Long.valueOf(j13), "auto"), e11);
                                    } else {
                                        e11 = e10;
                                    }
                                } else {
                                    e11 = e10;
                                }
                                applicationInfoA = p402z5.d.a(c1178s4.f7575a).a(0, str2);
                                if (applicationInfoA != null) {
                                    if ((applicationInfoA.flags & 1) != 0) {
                                        j11 = 1;
                                        bundle.putLong("_sys", 1L);
                                    } else {
                                        j11 = 1;
                                    }
                                    if ((applicationInfoA.flags & 128) != 0) {
                                        bundle.putLong("_sysu", j11);
                                    }
                                }
                            }
                            if (jY >= 0) {
                                bundle.putLong("_pfo", jY);
                            }
                            d().getClass();
                            bundle.putLong("_elt", System.currentTimeMillis());
                            r10.i(new C("_f", new C1223z(bundle), "auto", j10, jElapsedRealtime), e11);
                            r10 = r10;
                        }
                    } else {
                        p6 p6Var2 = this;
                        long j15 = jCurrentTimeMillis;
                        p6Var2.X(new u6("_fvt", j15, Long.valueOf(j14), "auto"), e10);
                        e().g();
                        m0();
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("_c", 1L);
                        bundle2.putLong("_r", 1L);
                        bundle2.putLong("_et", 1L);
                        if (z11) {
                            bundle2.putLong("_dac", 1L);
                        }
                        d().getClass();
                        bundle2.putLong("_elt", System.currentTimeMillis());
                        p6Var2.i(new C("_v", new C1223z(bundle2), "auto", j15, jElapsedRealtime), e10);
                        r10 = p6Var2;
                    }
                } else {
                    p6Var = this;
                    long j16 = jCurrentTimeMillis;
                    if (e10.f6846i) {
                        r10 = p6Var;
                        p6Var.i(new C("_cd", new C1223z(new Bundle()), "auto", j16, 0L), e10);
                        r10 = p6Var;
                    }
                }
                r10 = p6Var;
                com.google.android.gms.internal.measurement.G6 g19 = r10.f7507c;
                V(g19);
                g19.X();
                com.google.android.gms.internal.measurement.G6 g20 = r10.f7507c;
                V(g20);
                g20.Y();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = this;
        }
    }

    public final C1945x6 a(String str) {
        C1945x6 c1945x6 = C1945x6.f18467c;
        Dc.a.o(this);
        HashMap map = this.f7496C;
        C1945x6 c1945x6P = (C1945x6) map.get(str);
        if (c1945x6P == null) {
            com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
            V(g10);
            c1945x6P = g10.P(str);
            if (c1945x6P == null) {
                c1945x6P = C1945x6.f18467c;
            }
            e().g();
            m0();
            map.put(str, c1945x6P);
            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
            V(g11);
            g11.Q(str, c1945x6P);
        }
        return c1945x6P;
    }

    public final void a0(C1102i c1102i, E6 e10) {
        C3247p.h(c1102i);
        C3247p.e(c1102i.f7366a);
        C3247p.h(c1102i.f7367b);
        C3247p.h(c1102i.f7368c);
        C3247p.e(c1102i.f7368c.f7652b);
        e().g();
        m0();
        if (U(e10)) {
            if (!e10.f6845h) {
                d0(e10);
                return;
            }
            C1102i c1102i2 = new C1102i(c1102i);
            boolean z10 = false;
            c1102i2.f7370e = false;
            com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
            V(g10);
            g10.W();
            try {
                com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                V(g11);
                String str = c1102i2.f7366a;
                C3247p.h(str);
                C1102i c1102iJ0 = g11.j0(str, c1102i2.f7368c.f7652b);
                C1178s3 c1178s3 = this.f7517m;
                if (c1102iJ0 != null && !c1102iJ0.f7367b.equals(c1102i2.f7367b)) {
                    c().f6998i.d("Updating a conditional user property with different origin. name, origin, origin (from DB)", c1178s3.f7584j.c(c1102i2.f7368c.f7652b), c1102i2.f7367b, c1102iJ0.f7367b);
                }
                if (c1102iJ0 != null && c1102iJ0.f7370e) {
                    c1102i2.f7367b = c1102iJ0.f7367b;
                    c1102i2.f7369d = c1102iJ0.f7369d;
                    c1102i2.f7373h = c1102iJ0.f7373h;
                    c1102i2.f7371f = c1102iJ0.f7371f;
                    c1102i2.f7374i = c1102iJ0.f7374i;
                    c1102i2.f7370e = true;
                    u6 u6Var = c1102i2.f7368c;
                    c1102i2.f7368c = new u6(u6Var.f7652b, c1102iJ0.f7368c.f7653c, u6Var.zza(), c1102iJ0.f7368c.f7656f);
                } else if (TextUtils.isEmpty(c1102i2.f7371f)) {
                    u6 u6Var2 = c1102i2.f7368c;
                    c1102i2.f7368c = new u6(u6Var2.f7652b, c1102i2.f7369d, u6Var2.zza(), c1102i2.f7368c.f7656f);
                    c1102i2.f7370e = true;
                    z10 = true;
                }
                if (c1102i2.f7370e) {
                    u6 u6Var3 = c1102i2.f7368c;
                    String str2 = c1102i2.f7366a;
                    C3247p.h(str2);
                    String str3 = c1102i2.f7367b;
                    String str4 = u6Var3.f7652b;
                    long j10 = u6Var3.f7653c;
                    Object objZza = u6Var3.zza();
                    C3247p.h(objZza);
                    w6 w6Var = new w6(str2, str3, str4, j10, objZza);
                    Object obj = w6Var.f7809e;
                    String str5 = w6Var.f7807c;
                    com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                    V(g12);
                    if (g12.e0(w6Var)) {
                        c().f7002m.d("User property updated immediately", c1102i2.f7366a, c1178s3.f7584j.c(str5), obj);
                    } else {
                        c().f6995f.d("(2)Too many active user properties, ignoring", N2.p(c1102i2.f7366a), c1178s3.f7584j.c(str5), obj);
                    }
                    if (z10 && c1102i2.f7374i != null) {
                        l(new C(c1102i2.f7374i, c1102i2.f7369d, 0L), e10);
                    }
                }
                com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
                V(g13);
                if (g13.i0(c1102i2)) {
                    c().f7002m.d("Conditional property added", c1102i2.f7366a, c1178s3.f7584j.c(c1102i2.f7368c.f7652b), c1102i2.f7368c.zza());
                } else {
                    c().f6995f.d("Too many conditional properties, ignoring", N2.p(c1102i2.f7366a), c1178s3.f7584j.c(c1102i2.f7368c.f7652b), c1102i2.f7368c.zza());
                }
                com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
                V(g14);
                g14.X();
            } finally {
                com.google.android.gms.internal.measurement.G6 g15 = this.f7507c;
                V(g15);
                g15.Y();
            }
        }
    }

    @Override // S5.X3
    public final C1078f b() {
        return this.f7517m.f7577c;
    }

    public final void b0(C1102i c1102i, E6 e10) {
        C3247p.h(c1102i);
        C3247p.e(c1102i.f7366a);
        C3247p.h(c1102i.f7368c);
        C3247p.e(c1102i.f7368c.f7652b);
        e().g();
        m0();
        if (U(e10)) {
            if (!e10.f6845h) {
                d0(e10);
                return;
            }
            com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
            V(g10);
            g10.W();
            try {
                d0(e10);
                String str = c1102i.f7366a;
                C3247p.h(str);
                com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                V(g11);
                C1102i c1102iJ0 = g11.j0(str, c1102i.f7368c.f7652b);
                C1178s3 c1178s3 = this.f7517m;
                if (c1102iJ0 != null) {
                    c().f7002m.c(c1102i.f7366a, c1178s3.f7584j.c(c1102i.f7368c.f7652b), "Removing conditional user property");
                    com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                    V(g12);
                    g12.k0(str, c1102i.f7368c.f7652b);
                    if (c1102iJ0.f7370e) {
                        com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
                        V(g13);
                        g13.d0(str, c1102i.f7368c.f7652b);
                    }
                    C c10 = c1102i.f7376k;
                    if (c10 != null) {
                        C1223z c1223z = c10.f6772b;
                        C cQ = l0().Q(str, c10.f6771a, c1223z != null ? c1223z.y() : null, c1102iJ0.f7367b, c10.f6774d, c10.f6775e, true, f0().q(null, C1198v2.f7699S0) ? this.f7515k : Q6.f17649a);
                        C3247p.h(cQ);
                        l(cQ, e10);
                    }
                } else {
                    c().f6998i.c(N2.p(c1102i.f7366a), c1178s3.f7584j.c(c1102i.f7368c.f7652b), "Conditional user property doesn't exist");
                }
                com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
                V(g14);
                g14.X();
            } finally {
                com.google.android.gms.internal.measurement.G6 g15 = this.f7507c;
                V(g15);
                g15.Y();
            }
        }
    }

    @Override // S5.X3
    public final N2 c() {
        C1178s3 c1178s3 = this.f7517m;
        C3247p.h(c1178s3);
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        return n10;
    }

    public final void c0(E6 e10, long j10) throws Throwable {
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        String str = e10.f6838a;
        C3247p.h(str);
        C1097h2 c1097h2N0 = g10.n0(str);
        if (c1097h2N0 != null) {
            l0();
            String strK = c1097h2N0.K();
            String[] strArr = z6.f7849g;
            String str2 = e10.f6839b;
            boolean zIsEmpty = TextUtils.isEmpty(str2);
            boolean zIsEmpty2 = TextUtils.isEmpty(strK);
            if (!zIsEmpty && !zIsEmpty2) {
                C3247p.h(str2);
                if (!str2.equals(strK)) {
                    c().f6998i.b(N2.p(c1097h2N0.H()), "New GMP App Id passed in. Removing cached database data. appId");
                    com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                    V(g11);
                    C1178s3 c1178s3 = g11.f7124a;
                    String strH = c1097h2N0.H();
                    g11.i();
                    g11.g();
                    C3247p.e(strH);
                    try {
                        SQLiteDatabase sQLiteDatabaseZ = g11.Z();
                        String[] strArr2 = {strH};
                        int iDelete = sQLiteDatabaseZ.delete("events", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("user_attributes", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("conditional_properties", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("apps", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("raw_events", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("raw_events_metadata", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("event_filters", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("property_filters", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("audience_filter_values", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("consent_settings", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("default_event_params", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("trigger_uris", "app_id=?", strArr2) + sQLiteDatabaseZ.delete("diagnostic_signals", "app_id=?", strArr2);
                        if (iDelete > 0) {
                            N2 n10 = c1178s3.f7580f;
                            C1178s3.m(n10);
                            n10.f7003n.c(strH, Integer.valueOf(iDelete), "Deleted application data. app, records");
                        }
                    } catch (SQLiteException e11) {
                        N2 n11 = c1178s3.f7580f;
                        C1178s3.m(n11);
                        n11.f6995f.c(N2.p(strH), e11, "Error deleting application data. appId, error");
                    }
                    c1097h2N0 = null;
                }
            }
        }
        if (c1097h2N0 != null) {
            boolean z10 = (c1097h2N0.T() == -2147483648L || c1097h2N0.T() == e10.f6847j) ? false : true;
            String strR = c1097h2N0.R();
            if (z10 || ((c1097h2N0.T() != -2147483648L || strR == null || strR.equals(e10.f6840c)) ? false : true)) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", strR);
                i(new C("_au", new C1223z(bundle), "auto", j10, 0L), e10);
            }
        }
    }

    @Override // S5.X3
    public final p370x5.b d() {
        C1178s3 c1178s3 = this.f7517m;
        C3247p.h(c1178s3);
        return c1178s3.f7585k;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x011a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0142  */
    /* JADX WARN: Code duplicated, block: B:48:0x014d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0158  */
    /* JADX WARN: Code duplicated, block: B:54:0x0164  */
    /* JADX WARN: Code duplicated, block: B:57:0x0179  */
    /* JADX WARN: Code duplicated, block: B:60:0x018c  */
    /* JADX WARN: Code duplicated, block: B:61:0x018e  */
    /* JADX WARN: Code duplicated, block: B:64:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:70:0x020e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0210  */
    /* JADX WARN: Code duplicated, block: B:74:0x0226  */
    /* JADX WARN: Code duplicated, block: B:75:0x0228  */
    /* JADX WARN: Code duplicated, block: B:78:0x0243  */
    /* JADX WARN: Code duplicated, block: B:80:0x0253  */
    /* JADX WARN: Code duplicated, block: B:81:0x0255  */
    /* JADX WARN: Code duplicated, block: B:85:0x0270  */
    /* JADX WARN: Code duplicated, block: B:86:0x0272  */
    /* JADX WARN: Code duplicated, block: B:89:0x0288  */
    /* JADX WARN: Code duplicated, block: B:92:0x029c  */
    /* JADX WARN: Code duplicated, block: B:95:0x02b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x02b4  */
    public final C1097h2 d0(E6 e10) {
        boolean z10;
        String str;
        long j10;
        String str2;
        String str3;
        String str4;
        C1178s3 c1178s3;
        boolean z11;
        C1959y3 c1959y3;
        boolean z12;
        boolean z13;
        boolean z14;
        String str5;
        String str6;
        boolean z15;
        String str7;
        String str8;
        boolean z16;
        int i10;
        int i11;
        boolean z17;
        e().g();
        m0();
        C3247p.h(e10);
        String str9 = e10.f6838a;
        C3247p.e(str9);
        String str10 = e10.f6857t;
        if (!str10.isEmpty()) {
            this.f7498E.put(str9, new C1125k6(this, str10, null));
        }
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C1097h2 c1097h2N0 = g10.n0(str9);
        C1945x6 c1945x6K = a(str9).k(C1945x6.d(100, e10.f6856s));
        String strN = this.f7513i.n(e10, c1945x6K);
        boolean z18 = true;
        boolean z19 = e10.f6851n;
        if (c1097h2N0 != null) {
            if (c1945x6K.j(zzfg.AD_STORAGE) && strN != null) {
                C1178s3 c1178s4 = c1097h2N0.f7329a;
                V6 v10 = c1178s4.f7581g;
                C1178s3.m(v10);
                v10.g();
                if (!strN.equals(c1097h2N0.f7333e)) {
                    V6 v11 = c1178s4.f7581g;
                    C1178s3.m(v11);
                    v11.g();
                    boolean zIsEmpty = TextUtils.isEmpty(c1097h2N0.f7333e);
                    c1097h2N0.M(strN);
                    if (z19 && !"00000000-0000-0000-0000-000000000000".equals(this.f7513i.l(e10, c1945x6K).first) && !zIsEmpty) {
                        if (c1945x6K.j(zzfg.ANALYTICS_STORAGE)) {
                            c1097h2N0.J(p(c1945x6K));
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                        V(g11);
                        if (g11.f0(str9, "_id") != null) {
                            com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                            V(g12);
                            if (g12.f0(str9, "_lair") == null) {
                                d().getClass();
                                w6 w6Var = new w6(str9, "auto", "_lair", System.currentTimeMillis(), 1L);
                                com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
                                V(g13);
                                g13.e0(w6Var);
                            }
                        }
                    } else if (TextUtils.isEmpty(c1097h2N0.I()) && c1945x6K.j(zzfg.ANALYTICS_STORAGE)) {
                        c1097h2N0.J(p(c1945x6K));
                    }
                } else if (TextUtils.isEmpty(c1097h2N0.I())) {
                    c1097h2N0.J(p(c1945x6K));
                }
            } else if (TextUtils.isEmpty(c1097h2N0.I()) && c1945x6K.j(zzfg.ANALYTICS_STORAGE)) {
                c1097h2N0.J(p(c1945x6K));
            }
            c1097h2N0.L(e10.f6839b);
            str = e10.f6848k;
            if (!TextUtils.isEmpty(str)) {
                c1097h2N0.O(str);
            }
            j10 = e10.f6842e;
            if (j10 != 0) {
                c1097h2N0.W(j10);
            }
            str2 = e10.f6840c;
            if (!TextUtils.isEmpty(str2)) {
                c1097h2N0.S(str2);
            }
            c1097h2N0.U(e10.f6847j);
            str3 = e10.f6841d;
            if (str3 != null) {
                c1097h2N0.V(str3);
            }
            c1097h2N0.a(e10.f6843f);
            c1097h2N0.d(e10.f6845h);
            str4 = e10.f6844g;
            if (!TextUtils.isEmpty(str4)) {
                c1097h2N0.z(str4);
            }
            c1178s3 = c1097h2N0.f7329a;
            V6 v12 = c1178s3.f7581g;
            C1178s3.m(v12);
            v12.g();
            boolean z20 = c1097h2N0.f7326U;
            if (c1097h2N0.f7344p != z19) {
                z11 = true;
            } else {
                z11 = false;
            }
            c1097h2N0.f7326U = z20 | z11;
            c1097h2N0.f7344p = z19;
            V6 v13 = c1178s3.f7581g;
            C1178s3.m(v13);
            v13.g();
            boolean z21 = c1097h2N0.f7326U;
            Boolean bool = c1097h2N0.f7345q;
            Boolean bool2 = e10.f6853p;
            c1097h2N0.f7326U = z21 | (!Objects.equals(bool, bool2));
            c1097h2N0.f7345q = bool2;
            c1097h2N0.c(e10.f6854q);
            V6 v14 = c1178s3.f7581g;
            C1178s3.m(v14);
            v14.g();
            boolean z22 = c1097h2N0.f7326U;
            String str11 = c1097h2N0.f7348t;
            String str12 = e10.f6858u;
            c1097h2N0.f7326U = z22 | (!Objects.equals(str11, str12));
            c1097h2N0.f7348t = str12;
            c1959y3 = C1959y3.f18488b;
            ((InterfaceC1976z3) c1959y3.f18489a.f20515a).getClass();
            if (f0().q(null, C1198v2.f7683K0)) {
                c1097h2N0.B(e10.f6855r);
            } else {
                ((InterfaceC1976z3) c1959y3.f18489a.f20515a).getClass();
                if (f0().q(null, C1198v2.f7681J0)) {
                    c1097h2N0.B(null);
                }
            }
            V6 v15 = c1178s3.f7581g;
            C1178s3.m(v15);
            v15.g();
            boolean z23 = c1097h2N0.f7326U;
            z12 = c1097h2N0.f7349u;
            z13 = e10.f6859v;
            if (z12 != z13) {
                z14 = true;
            } else {
                z14 = false;
            }
            c1097h2N0.f7326U = z23 | z14;
            c1097h2N0.f7349u = z13;
            V6 v16 = c1178s3.f7581g;
            C1178s3.m(v16);
            v16.g();
            boolean z24 = c1097h2N0.f7326U;
            str5 = c1097h2N0.f7308C;
            str6 = e10.f6830B;
            if (str5 != str6) {
                z15 = true;
            } else {
                z15 = false;
            }
            c1097h2N0.f7326U = z24 | z15;
            c1097h2N0.f7308C = str6;
            com.google.android.gms.internal.measurement.U3.f17731b.get().getClass();
            if (f0().q(null, C1198v2.f7687M0)) {
                V6 v17 = c1178s3.f7581g;
                C1178s3.m(v17);
                v17.g();
                boolean z25 = c1097h2N0.f7326U;
                i10 = c1097h2N0.f7352x;
                i11 = e10.f6863z;
                if (i10 != i11) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                c1097h2N0.f7326U = z25 | z17;
                c1097h2N0.f7352x = i11;
            }
            c1097h2N0.D(e10.f6860w);
            V6 v18 = c1178s3.f7581g;
            C1178s3.m(v18);
            v18.g();
            boolean z26 = c1097h2N0.f7326U;
            str7 = c1097h2N0.f7312G;
            str8 = e10.f6831C;
            if (str7 != str8) {
                z16 = true;
            } else {
                z16 = false;
            }
            c1097h2N0.f7326U = z26 | z16;
            c1097h2N0.f7312G = str8;
            V6 v19 = c1178s3.f7581g;
            C1178s3.m(v19);
            v19.g();
            boolean z27 = c1097h2N0.f7326U;
            int i12 = c1097h2N0.f7314I;
            int i13 = e10.f6833E;
            c1097h2N0.f7326U = z27 | (i12 != i13);
            c1097h2N0.f7314I = i13;
            if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
                c1097h2N0.v(e10.f6835G);
                c1097h2N0.w(e10.f6836H);
                c1097h2N0.x(e10.f6837I);
            }
            if (!c1097h2N0.o()) {
                if (z10) {
                }
                return c1097h2N0;
            }
            z18 = z10;
            com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
            V(g14);
            g14.m(c1097h2N0, z18);
            return c1097h2N0;
        }
        c1097h2N0 = new C1097h2(this.f7517m, str9);
        if (c1945x6K.j(zzfg.ANALYTICS_STORAGE)) {
            c1097h2N0.J(p(c1945x6K));
        }
        if (c1945x6K.j(zzfg.AD_STORAGE)) {
            c1097h2N0.M(strN);
        }
        z10 = false;
        c1097h2N0.L(e10.f6839b);
        str = e10.f6848k;
        if (!TextUtils.isEmpty(str)) {
            c1097h2N0.O(str);
        }
        j10 = e10.f6842e;
        if (j10 != 0) {
            c1097h2N0.W(j10);
        }
        str2 = e10.f6840c;
        if (!TextUtils.isEmpty(str2)) {
            c1097h2N0.S(str2);
        }
        c1097h2N0.U(e10.f6847j);
        str3 = e10.f6841d;
        if (str3 != null) {
            c1097h2N0.V(str3);
        }
        c1097h2N0.a(e10.f6843f);
        c1097h2N0.d(e10.f6845h);
        str4 = e10.f6844g;
        if (!TextUtils.isEmpty(str4)) {
            c1097h2N0.z(str4);
        }
        c1178s3 = c1097h2N0.f7329a;
        V6 v110 = c1178s3.f7581g;
        C1178s3.m(v110);
        v110.g();
        boolean z28 = c1097h2N0.f7326U;
        if (c1097h2N0.f7344p != z19) {
            z11 = true;
        } else {
            z11 = false;
        }
        c1097h2N0.f7326U = z28 | z11;
        c1097h2N0.f7344p = z19;
        V6 v111 = c1178s3.f7581g;
        C1178s3.m(v111);
        v111.g();
        boolean z29 = c1097h2N0.f7326U;
        Boolean bool3 = c1097h2N0.f7345q;
        Boolean bool4 = e10.f6853p;
        c1097h2N0.f7326U = z29 | (!Objects.equals(bool3, bool4));
        c1097h2N0.f7345q = bool4;
        c1097h2N0.c(e10.f6854q);
        V6 v112 = c1178s3.f7581g;
        C1178s3.m(v112);
        v112.g();
        boolean z210 = c1097h2N0.f7326U;
        String str13 = c1097h2N0.f7348t;
        String str14 = e10.f6858u;
        c1097h2N0.f7326U = z210 | (!Objects.equals(str13, str14));
        c1097h2N0.f7348t = str14;
        c1959y3 = C1959y3.f18488b;
        ((InterfaceC1976z3) c1959y3.f18489a.f20515a).getClass();
        if (f0().q(null, C1198v2.f7683K0)) {
            c1097h2N0.B(e10.f6855r);
        } else {
            ((InterfaceC1976z3) c1959y3.f18489a.f20515a).getClass();
            if (f0().q(null, C1198v2.f7681J0)) {
                c1097h2N0.B(null);
            }
        }
        V6 v113 = c1178s3.f7581g;
        C1178s3.m(v113);
        v113.g();
        boolean z211 = c1097h2N0.f7326U;
        z12 = c1097h2N0.f7349u;
        z13 = e10.f6859v;
        if (z12 != z13) {
            z14 = true;
        } else {
            z14 = false;
        }
        c1097h2N0.f7326U = z211 | z14;
        c1097h2N0.f7349u = z13;
        V6 v114 = c1178s3.f7581g;
        C1178s3.m(v114);
        v114.g();
        boolean z212 = c1097h2N0.f7326U;
        str5 = c1097h2N0.f7308C;
        str6 = e10.f6830B;
        if (str5 != str6) {
            z15 = true;
        } else {
            z15 = false;
        }
        c1097h2N0.f7326U = z212 | z15;
        c1097h2N0.f7308C = str6;
        com.google.android.gms.internal.measurement.U3.f17731b.get().getClass();
        if (f0().q(null, C1198v2.f7687M0)) {
            V6 v115 = c1178s3.f7581g;
            C1178s3.m(v115);
            v115.g();
            boolean z213 = c1097h2N0.f7326U;
            i10 = c1097h2N0.f7352x;
            i11 = e10.f6863z;
            if (i10 != i11) {
                z17 = true;
            } else {
                z17 = false;
            }
            c1097h2N0.f7326U = z213 | z17;
            c1097h2N0.f7352x = i11;
        }
        c1097h2N0.D(e10.f6860w);
        V6 v116 = c1178s3.f7581g;
        C1178s3.m(v116);
        v116.g();
        boolean z214 = c1097h2N0.f7326U;
        str7 = c1097h2N0.f7312G;
        str8 = e10.f6831C;
        if (str7 != str8) {
            z16 = true;
        } else {
            z16 = false;
        }
        c1097h2N0.f7326U = z214 | z16;
        c1097h2N0.f7312G = str8;
        V6 v117 = c1178s3.f7581g;
        C1178s3.m(v117);
        v117.g();
        boolean z215 = c1097h2N0.f7326U;
        int i14 = c1097h2N0.f7314I;
        int i15 = e10.f6833E;
        c1097h2N0.f7326U = z215 | (i14 != i15);
        c1097h2N0.f7314I = i15;
        if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
            c1097h2N0.v(e10.f6835G);
            c1097h2N0.w(e10.f6836H);
            c1097h2N0.x(e10.f6837I);
        }
        if (!c1097h2N0.o()) {
            if (z10) {
            }
            return c1097h2N0;
        }
        z18 = z10;
        com.google.android.gms.internal.measurement.G6 g15 = this.f7507c;
        V(g15);
        g15.m(c1097h2N0, z18);
        return c1097h2N0;
    }

    @Override // S5.X3
    public final V6 e() {
        C1178s3 c1178s3 = this.f7517m;
        C3247p.h(c1178s3);
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        return v10;
    }

    @Override // S5.X3
    public final Context f() {
        return this.f7517m.f7575a;
    }

    public final C1133m f0() {
        C1178s3 c1178s3 = this.f7517m;
        C3247p.h(c1178s3);
        return c1178s3.f7578d;
    }

    public final long g() {
        d().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        K5 k10 = this.f7513i;
        k10.i();
        k10.g();
        X2 x10 = k10.f6963j;
        long jA = x10.a();
        if (jA == 0) {
            z6 z6Var = k10.f7124a.f7583i;
            C1178s3.k(z6Var);
            jA = ((long) z6Var.k0().nextInt(86400000)) + 1;
            x10.b(jA);
        }
        return ((((jCurrentTimeMillis + jA) / 1000) / 60) / 60) / 24;
    }

    public final C1151o3 g0() {
        C1151o3 c1151o3 = this.f7505a;
        V(c1151o3);
        return c1151o3;
    }

    public final void h(C c10, String str) throws Throwable {
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C1097h2 c1097h2N0 = g10.n0(str);
        if (c1097h2N0 == null || TextUtils.isEmpty(c1097h2N0.R())) {
            c().f7002m.b(str, "No app data available; dropping event");
            return;
        }
        Boolean boolQ = Q(c1097h2N0);
        if (boolQ == null) {
            if (!"_ui".equals(c10.f6771a)) {
                N2 n2C = c();
                n2C.f6998i.b(N2.p(str), "Could not find package. appId");
            }
        } else if (!boolQ.booleanValue()) {
            N2 n2C2 = c();
            n2C2.f6995f.b(N2.p(str), "App version does not match; dropping event. appId");
            return;
        }
        String strK = c1097h2N0.K();
        String strR = c1097h2N0.R();
        long jT = c1097h2N0.T();
        C1178s3 c1178s3 = c1097h2N0.f7329a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.g();
        String str2 = c1097h2N0.f7340l;
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.g();
        long j10 = c1097h2N0.f7341m;
        V6 v12 = c1178s3.f7581g;
        C1178s3.m(v12);
        v12.g();
        long j11 = c1097h2N0.f7342n;
        V6 v13 = c1178s3.f7581g;
        C1178s3.m(v13);
        v13.g();
        boolean z10 = c1097h2N0.f7343o;
        String strN = c1097h2N0.N();
        V6 v14 = c1178s3.f7581g;
        C1178s3.m(v14);
        v14.g();
        boolean z11 = c1097h2N0.f7344p;
        Boolean boolA = c1097h2N0.A();
        long jB = c1097h2N0.b();
        V6 v15 = c1178s3.f7581g;
        C1178s3.m(v15);
        v15.g();
        ArrayList arrayList = c1097h2N0.f7347s;
        String strH = a(str).h();
        boolean zC = c1097h2N0.C();
        V6 v16 = c1178s3.f7581g;
        C1178s3.m(v16);
        v16.g();
        long j12 = c1097h2N0.f7350v;
        C1945x6 c1945x6A = a(str);
        String str3 = p0(str).f18443b;
        V6 v17 = c1178s3.f7581g;
        C1178s3.m(v17);
        v17.g();
        int i10 = c1097h2N0.f7352x;
        V6 v18 = c1178s3.f7581g;
        C1178s3.m(v18);
        v18.g();
        long j13 = c1097h2N0.f7307B;
        String strG = c1097h2N0.G();
        String strS = c1097h2N0.s();
        int iT = c1097h2N0.t();
        V6 v19 = c1178s3.f7581g;
        C1178s3.m(v19);
        v19.g();
        long j14 = c1097h2N0.f7316K;
        V6 v20 = c1178s3.f7581g;
        C1178s3.m(v20);
        v20.g();
        boolean z12 = c1097h2N0.f7317L;
        V6 v21 = c1178s3.f7581g;
        C1178s3.m(v21);
        v21.g();
        i(c10, new E6(str, strK, strR, jT, str2, j10, j11, (String) null, z10, false, strN, 0L, 0, z11, false, boolA, jB, (List) arrayList, strH, "", (String) null, zC, j12, c1945x6A.f18470b, str3, i10, j13, strG, strS, 0L, iT, 0L, j14, z12, c1097h2N0.f7318M));
    }

    public final com.google.android.gms.internal.measurement.G6 h0() {
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        return g10;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008c  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:40:0x0105  */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0076: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:18:0x0076 */
    public final void i(C c10, E6 e10) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        Bundle bundleT;
        C cB;
        C1223z c1223z;
        String string;
        String str = e10.f6838a;
        C3247p.e(str);
        O2 o2A = O2.a(c10);
        z6 z6VarL0 = l0();
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C1178s3 c1178s3 = g10.f7124a;
        g10.g();
        g10.i();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = g10.Z().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (cursorRawQuery.moveToFirst()) {
                        try {
                            F8 f10 = (F8) ((E8) t6.T(F8.P(), cursorRawQuery.getBlob(0))).p();
                            g10.h();
                            bundleT = t6.t(f10.B());
                            cursorRawQuery.close();
                        } catch (IOException e11) {
                            N2 n10 = c1178s3.f7580f;
                            C1178s3.m(n10);
                            n10.f6995f.c(N2.p(str), e11, "Failed to retrieve default event parameters. appId");
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            bundleT = null;
                        }
                        z6VarL0.w(o2A.f7017e, bundleT);
                        z6 z6VarL1 = l0();
                        C1133m c1133mF0 = f0();
                        c1133mF0.getClass();
                        z6VarL1.u(o2A, Math.max(Math.min(c1133mF0.o(str, C1198v2.f7736h0), 100), 25));
                        cB = o2A.b();
                        if (!f0().q(null, C1198v2.f7691O0) && "_cmp".equals(cB.f6771a)) {
                            c1223z = cB.f6772b;
                            if ("referrer API v2".equals(c1223z.f7839a.getString("_cis"))) {
                                string = c1223z.f7839a.getString("gclid");
                                if (!TextUtils.isEmpty(string)) {
                                    X(new u6("_lgclid", cB.f6774d, string, "auto"), e10);
                                }
                            }
                        }
                        j(cB, e10);
                    }
                    N2 n11 = c1178s3.f7580f;
                    C1178s3.m(n11);
                    n11.f7003n.a("Default event parameters not found");
                } catch (SQLiteException e12) {
                    e = e12;
                    N2 n12 = c1178s3.f7580f;
                    C1178s3.m(n12);
                    n12.f6995f.b(e, "Error selecting default event parameters");
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e13) {
            e = e13;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        bundleT = null;
        z6VarL0.w(o2A.f7017e, bundleT);
        z6 z6VarL2 = l0();
        C1133m c1133mF1 = f0();
        c1133mF1.getClass();
        z6VarL2.u(o2A, Math.max(Math.min(c1133mF1.o(str, C1198v2.f7736h0), 100), 25));
        cB = o2A.b();
        if (!f0().q(null, C1198v2.f7691O0)) {
            c1223z = cB.f6772b;
            if ("referrer API v2".equals(c1223z.f7839a.getString("_cis"))) {
                string = c1223z.f7839a.getString("gclid");
                if (!TextUtils.isEmpty(string)) {
                    X(new u6("_lgclid", cB.f6774d, string, "auto"), e10);
                }
            }
        }
        j(cB, e10);
    }

    public final U2 i0() {
        U2 u10 = this.f7508d;
        if (u10 != null) {
            return u10;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final void j(C c10, E6 e10) {
        List listM0;
        C1178s3 c1178s3;
        long j10;
        List listM1;
        List<C1102i> listM2;
        String str;
        c10 = c10;
        C3247p.h(e10);
        String str2 = e10.f6838a;
        C3247p.e(str2);
        e().g();
        m0();
        O2 o2A = O2.a(c10);
        e().g();
        C1574b7 c1574b7 = this.f7500G;
        if (c1574b7 == null || (str = this.f7501H) == null || !str.equals(str2)) {
            c1574b7 = null;
        }
        z6.i0(c1574b7, o2A.f7017e, false);
        C cB = o2A.b();
        k0();
        if (TextUtils.isEmpty(e10.f6839b)) {
            return;
        }
        if (!e10.f6845h) {
            d0(e10);
            return;
        }
        List list = e10.f6855r;
        if (list != null) {
            String str3 = cB.f6771a;
            if (!list.contains(str3)) {
                c().f7002m.d("Dropping non-safelisted event. appId, event name, origin", str2, str3, cB.f6773c);
                if (f0().q(str2, C1198v2.f7695Q0) && f0().q(str2, C1198v2.f7703U0)) {
                    com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
                    V(g10);
                    g10.R(str2, "event_dropped_count", "not_safelisted", 1L, 0L);
                    return;
                }
                return;
            }
            Bundle bundleY = cB.f6772b.y();
            bundleY.putLong("ga_safelisted", 1L);
            cB = new C(str3, new C1223z(bundleY), cB.f6773c, cB.f6774d, cB.f6775e);
        }
        com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
        V(g11);
        g11.W();
        try {
            String str4 = cB.f6771a;
            if ("_s".equals(str4)) {
                com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                V(g12);
                if (!g12.L(str2, "_s") && cB.f6772b.f7839a.getLong("_sid") != 0) {
                    com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
                    V(g13);
                    if (g13.L(str2, "_f")) {
                        com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
                        V(g14);
                        g14.O(str2, null, "_sid", k(cB, str2));
                    } else {
                        com.google.android.gms.internal.measurement.G6 g15 = this.f7507c;
                        V(g15);
                        if (g15.L(str2, "_v")) {
                            com.google.android.gms.internal.measurement.G6 g16 = this.f7507c;
                            V(g16);
                            g16.O(str2, null, "_sid", k(cB, str2));
                        } else {
                            com.google.android.gms.internal.measurement.G6 g17 = this.f7507c;
                            V(g17);
                            d().getClass();
                            g17.O(str2, Long.valueOf(System.currentTimeMillis() - 15000), "_sid", k(cB, str2));
                        }
                    }
                }
            }
            com.google.android.gms.internal.measurement.G6 g18 = this.f7507c;
            V(g18);
            C3247p.e(str2);
            g18.g();
            g18.i();
            long j11 = c10.f6774d;
            if (j11 < 0) {
                N2 n10 = g18.f7124a.f7580f;
                C1178s3.m(n10);
                n10.f6998i.c(N2.p(str2), Long.valueOf(j11), "Invalid time querying timed out conditional properties");
                listM0 = Collections.emptyList();
            } else {
                listM0 = g18.m0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j11)});
            }
            Iterator it = listM0.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                c1178s3 = this.f7517m;
                j10 = c10.f6775e;
                if (!zHasNext) {
                    break;
                }
                C1102i c1102i = (C1102i) it.next();
                if (c1102i != null) {
                    Iterator it2 = it;
                    c().f7003n.d("User property timed out", c1102i.f7366a, c1178s3.f7584j.c(c1102i.f7368c.f7652b), c1102i.f7368c.zza());
                    C c11 = c1102i.f7372g;
                    if (c11 != null) {
                        l(new C(c11, j11, j10), e10);
                    }
                    com.google.android.gms.internal.measurement.G6 g19 = this.f7507c;
                    V(g19);
                    g19.k0(str2, c1102i.f7368c.f7652b);
                    it = it2;
                }
            }
            com.google.android.gms.internal.measurement.G6 g20 = this.f7507c;
            V(g20);
            C3247p.e(str2);
            g20.g();
            g20.i();
            if (j11 < 0) {
                N2 n11 = g20.f7124a.f7580f;
                C1178s3.m(n11);
                n11.f6998i.c(N2.p(str2), Long.valueOf(j11), "Invalid time querying expired conditional properties");
                listM1 = Collections.emptyList();
            } else {
                listM1 = g20.m0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j11)});
            }
            ArrayList arrayList = new ArrayList(listM1.size());
            Iterator it3 = listM1.iterator();
            while (it3.hasNext()) {
                C1102i c1102i2 = (C1102i) it3.next();
                if (c1102i2 != null) {
                    Iterator it4 = it3;
                    c().f7003n.d("User property expired", c1102i2.f7366a, c1178s3.f7584j.c(c1102i2.f7368c.f7652b), c1102i2.f7368c.zza());
                    com.google.android.gms.internal.measurement.G6 g21 = this.f7507c;
                    V(g21);
                    g21.d0(str2, c1102i2.f7368c.f7652b);
                    C c12 = c1102i2.f7376k;
                    if (c12 != null) {
                        arrayList.add(c12);
                    }
                    com.google.android.gms.internal.measurement.G6 g22 = this.f7507c;
                    V(g22);
                    g22.k0(str2, c1102i2.f7368c.f7652b);
                    it3 = it4;
                }
            }
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                l(new C((C) it5.next(), j11, j10), e10);
            }
            com.google.android.gms.internal.measurement.G6 g23 = this.f7507c;
            V(g23);
            C3247p.e(str2);
            C3247p.e(str4);
            g23.g();
            g23.i();
            if (j11 < 0) {
                C1178s3 c1178s4 = g23.f7124a;
                N2 n12 = c1178s4.f7580f;
                C1178s3.m(n12);
                n12.f6998i.d("Invalid time querying triggered conditional properties", N2.p(str2), c1178s4.f7584j.a(str4), Long.valueOf(j11));
                listM2 = Collections.emptyList();
            } else {
                listM2 = g23.m0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str4, String.valueOf(j11)});
            }
            ArrayList arrayList2 = new ArrayList(listM2.size());
            for (C1102i c1102i3 : listM2) {
                if (c1102i3 != null) {
                    u6 u6Var = c1102i3.f7368c;
                    String str5 = c1102i3.f7366a;
                    C3247p.h(str5);
                    String str6 = c1102i3.f7367b;
                    String str7 = u6Var.f7652b;
                    Object objZza = u6Var.zza();
                    C3247p.h(objZza);
                    w6 w6Var = new w6(str5, str6, str7, j11, objZza);
                    Object obj = w6Var.f7809e;
                    String str8 = w6Var.f7807c;
                    com.google.android.gms.internal.measurement.G6 g24 = this.f7507c;
                    V(g24);
                    if (g24.e0(w6Var)) {
                        c().f7003n.d("User property triggered", c1102i3.f7366a, c1178s3.f7584j.c(str8), obj);
                    } else {
                        c().f6995f.d("Too many active user properties, ignoring", N2.p(c1102i3.f7366a), c1178s3.f7584j.c(str8), obj);
                    }
                    C c13 = c1102i3.f7374i;
                    if (c13 != null) {
                        arrayList2.add(c13);
                    }
                    c1102i3.f7368c = new u6(w6Var);
                    c1102i3.f7370e = true;
                    com.google.android.gms.internal.measurement.G6 g25 = this.f7507c;
                    V(g25);
                    g25.i0(c1102i3);
                }
            }
            l(cB, e10);
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                l(new C((C) it6.next(), j11, j10), e10);
            }
            com.google.android.gms.internal.measurement.G6 g26 = this.f7507c;
            V(g26);
            g26.X();
        } finally {
            com.google.android.gms.internal.measurement.G6 g27 = this.f7507c;
            V(g27);
            g27.Y();
        }
    }

    public final C1070e j0() {
        C1070e c1070e = this.f7510f;
        V(c1070e);
        return c1070e;
    }

    public final Bundle k(C c10, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", c10.f6772b.f7839a.getLong("_sid"));
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        w6 w6VarF0 = g10.f0(str, "_sno");
        if (w6VarF0 != null) {
            Object obj = w6VarF0.f7809e;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    public final t6 k0() {
        t6 t6Var = this.f7511g;
        V(t6Var);
        return t6Var;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x03da A[Catch: all -> 0x025b, TryCatch #13 {, blocks: (B:50:0x0239, B:53:0x0248, B:55:0x0250, B:62:0x0260, B:117:0x041a, B:129:0x0452, B:120:0x042c, B:121:0x0433, B:124:0x0441, B:126:0x0449, B:68:0x0283, B:71:0x0293, B:73:0x02a8, B:78:0x02bb, B:84:0x02ea, B:86:0x02f0, B:88:0x02fe, B:90:0x030c, B:93:0x0324, B:96:0x033a, B:111:0x03d0, B:113:0x03da, B:102:0x0370, B:103:0x0389, B:108:0x03b0, B:110:0x03bf, B:107:0x039d, B:81:0x02c7), top: B:380:0x0239, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0409  */
    /* JADX WARN: Code duplicated, block: B:119:0x0429  */
    /* JADX WARN: Code duplicated, block: B:120:0x042c A[Catch: all -> 0x025b, TryCatch #13 {, blocks: (B:50:0x0239, B:53:0x0248, B:55:0x0250, B:62:0x0260, B:117:0x041a, B:129:0x0452, B:120:0x042c, B:121:0x0433, B:124:0x0441, B:126:0x0449, B:68:0x0283, B:71:0x0293, B:73:0x02a8, B:78:0x02bb, B:84:0x02ea, B:86:0x02f0, B:88:0x02fe, B:90:0x030c, B:93:0x0324, B:96:0x033a, B:111:0x03d0, B:113:0x03da, B:102:0x0370, B:103:0x0389, B:108:0x03b0, B:110:0x03bf, B:107:0x039d, B:81:0x02c7), top: B:380:0x0239, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x049e A[Catch: all -> 0x04bb, TRY_ENTER, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:137:0x04a5 A[Catch: all -> 0x04bb, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:141:0x04c2 A[Catch: all -> 0x04bb, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:146:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:148:0x04f2 A[Catch: all -> 0x04bb, TRY_LEAVE, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:151:0x050b A[Catch: all -> 0x04bb, TRY_ENTER, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0512 A[Catch: all -> 0x04bb, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:156:0x053b A[Catch: all -> 0x04bb, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0560  */
    /* JADX WARN: Code duplicated, block: B:163:0x0568 A[Catch: all -> 0x04bb, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0586  */
    /* JADX WARN: Code duplicated, block: B:168:0x058c A[Catch: all -> 0x04bb, TRY_ENTER, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:170:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:174:0x05c9 A[Catch: all -> 0x04bb, TRY_ENTER, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:175:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:178:0x05ec A[Catch: all -> 0x04bb, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:182:0x05fe A[Catch: all -> 0x04bb, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:197:0x065a A[Catch: all -> 0x04bb, TryCatch #12 {all -> 0x04bb, blocks: (B:131:0x047f, B:135:0x049e, B:137:0x04a5, B:141:0x04c2, B:143:0x04d0, B:144:0x04e1, B:148:0x04f2, B:151:0x050b, B:153:0x0512, B:154:0x0527, B:156:0x053b, B:158:0x0547, B:159:0x0558, B:163:0x0568, B:168:0x058c, B:169:0x05a1, B:171:0x05ac, B:174:0x05c9, B:176:0x05e2, B:178:0x05ec, B:180:0x05f8, B:182:0x05fe, B:183:0x0605, B:185:0x060b, B:186:0x0614, B:188:0x0637, B:197:0x065a, B:198:0x066f, B:194:0x0644), top: B:379:0x047f }] */
    /* JADX WARN: Code duplicated, block: B:202:0x06a5 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x06cb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0757 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:221:0x0794 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x07a2 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x07ad A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x07b8 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:233:0x07c4 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x07d3 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:240:0x0803 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x082d A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:270:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:273:0x093a A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:275:0x0944  */
    /* JADX WARN: Code duplicated, block: B:276:0x0945 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:280:0x095a A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x0978 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x09be A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:290:0x09e1 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x09ff A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x0a18 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0a62 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x0a74 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:305:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:306:0x0a83 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:309:0x0a9f A[Catch: all -> 0x0730, TRY_LEAVE, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x0aaa  */
    /* JADX WARN: Code duplicated, block: B:320:0x0b15 A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:325:0x0b4e A[Catch: all -> 0x0730, TryCatch #9 {all -> 0x0730, blocks: (B:200:0x0675, B:202:0x06a5, B:205:0x06cd, B:207:0x06d7, B:209:0x0717, B:211:0x0723, B:217:0x073b, B:219:0x0763, B:221:0x0794, B:222:0x0797, B:224:0x07a2, B:225:0x07a5, B:227:0x07ad, B:228:0x07b0, B:230:0x07b8, B:231:0x07bb, B:233:0x07c4, B:234:0x07c8, B:236:0x07d3, B:238:0x07db, B:240:0x0803, B:241:0x0806, B:243:0x082d, B:245:0x0831, B:248:0x0845, B:250:0x0850, B:251:0x0859, B:253:0x0863, B:255:0x086f, B:258:0x087b, B:260:0x0887, B:262:0x089f, B:264:0x08bf, B:266:0x08cb, B:267:0x08d4, B:271:0x08f9, B:273:0x093a, B:276:0x0945, B:277:0x094f, B:278:0x0950, B:280:0x095a, B:282:0x0978, B:283:0x0981, B:285:0x09be, B:286:0x09cd, B:288:0x09d9, B:290:0x09e1, B:292:0x09eb, B:293:0x09f5, B:295:0x09ff, B:296:0x0a09, B:297:0x0a12, B:299:0x0a18, B:301:0x0a62, B:303:0x0a74, B:307:0x0a8f, B:309:0x0a9f, B:306:0x0a83, B:313:0x0ab4, B:314:0x0af5, B:315:0x0b00, B:317:0x0b08, B:318:0x0b0f, B:320:0x0b15, B:329:0x0b62, B:330:0x0bb5, B:332:0x0bc6, B:347:0x0c26, B:337:0x0bdd, B:338:0x0be0, B:323:0x0b24, B:325:0x0b4e, B:344:0x0bf9, B:345:0x0c10, B:346:0x0c11, B:218:0x0757), top: B:374:0x0675, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:328:0x0b60 A[EDGE_INSN: B:328:0x0b60->B:329:0x0b62 BREAK  A[LOOP:2: B:318:0x0b0f->B:389:?]] */
    /* JADX WARN: Code duplicated, block: B:332:0x0bc6 A[Catch: all -> 0x0730, SQLiteException -> 0x0bd8, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x0bd8, blocks: (B:330:0x0bb5, B:332:0x0bc6), top: B:356:0x0bb5, outer: #9 }] */
    /* JADX WARN: Code duplicated, block: B:336:0x0bdb  */
    /* JADX WARN: Code duplicated, block: B:370:0x0439 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x02e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x0aac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x0b24 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x0433 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0293 A[Catch: all -> 0x025b, TRY_ENTER, TryCatch #13 {, blocks: (B:50:0x0239, B:53:0x0248, B:55:0x0250, B:62:0x0260, B:117:0x041a, B:129:0x0452, B:120:0x042c, B:121:0x0433, B:124:0x0441, B:126:0x0449, B:68:0x0283, B:71:0x0293, B:73:0x02a8, B:78:0x02bb, B:84:0x02ea, B:86:0x02f0, B:88:0x02fe, B:90:0x030c, B:93:0x0324, B:96:0x033a, B:111:0x03d0, B:113:0x03da, B:102:0x0370, B:103:0x0389, B:108:0x03b0, B:110:0x03bf, B:107:0x039d, B:81:0x02c7), top: B:380:0x0239, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x02a8 A[Catch: all -> 0x025b, TryCatch #13 {, blocks: (B:50:0x0239, B:53:0x0248, B:55:0x0250, B:62:0x0260, B:117:0x041a, B:129:0x0452, B:120:0x042c, B:121:0x0433, B:124:0x0441, B:126:0x0449, B:68:0x0283, B:71:0x0293, B:73:0x02a8, B:78:0x02bb, B:84:0x02ea, B:86:0x02f0, B:88:0x02fe, B:90:0x030c, B:93:0x0324, B:96:0x033a, B:111:0x03d0, B:113:0x03da, B:102:0x0370, B:103:0x0389, B:108:0x03b0, B:110:0x03bf, B:107:0x039d, B:81:0x02c7), top: B:380:0x0239, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x02f0 A[Catch: all -> 0x025b, TryCatch #13 {, blocks: (B:50:0x0239, B:53:0x0248, B:55:0x0250, B:62:0x0260, B:117:0x041a, B:129:0x0452, B:120:0x042c, B:121:0x0433, B:124:0x0441, B:126:0x0449, B:68:0x0283, B:71:0x0293, B:73:0x02a8, B:78:0x02bb, B:84:0x02ea, B:86:0x02f0, B:88:0x02fe, B:90:0x030c, B:93:0x0324, B:96:0x033a, B:111:0x03d0, B:113:0x03da, B:102:0x0370, B:103:0x0389, B:108:0x03b0, B:110:0x03bf, B:107:0x039d, B:81:0x02c7), top: B:380:0x0239, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02fe A[Catch: all -> 0x025b, TryCatch #13 {, blocks: (B:50:0x0239, B:53:0x0248, B:55:0x0250, B:62:0x0260, B:117:0x041a, B:129:0x0452, B:120:0x042c, B:121:0x0433, B:124:0x0441, B:126:0x0449, B:68:0x0283, B:71:0x0293, B:73:0x02a8, B:78:0x02bb, B:84:0x02ea, B:86:0x02f0, B:88:0x02fe, B:90:0x030c, B:93:0x0324, B:96:0x033a, B:111:0x03d0, B:113:0x03da, B:102:0x0370, B:103:0x0389, B:108:0x03b0, B:110:0x03bf, B:107:0x039d, B:81:0x02c7), top: B:380:0x0239, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x030c A[Catch: all -> 0x025b, TryCatch #13 {, blocks: (B:50:0x0239, B:53:0x0248, B:55:0x0250, B:62:0x0260, B:117:0x041a, B:129:0x0452, B:120:0x042c, B:121:0x0433, B:124:0x0441, B:126:0x0449, B:68:0x0283, B:71:0x0293, B:73:0x02a8, B:78:0x02bb, B:84:0x02ea, B:86:0x02f0, B:88:0x02fe, B:90:0x030c, B:93:0x0324, B:96:0x033a, B:111:0x03d0, B:113:0x03da, B:102:0x0370, B:103:0x0389, B:108:0x03b0, B:110:0x03bf, B:107:0x039d, B:81:0x02c7), top: B:380:0x0239, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0312  */
    /* JADX WARN: Code duplicated, block: B:93:0x0324 A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #13 {, blocks: (B:50:0x0239, B:53:0x0248, B:55:0x0250, B:62:0x0260, B:117:0x041a, B:129:0x0452, B:120:0x042c, B:121:0x0433, B:124:0x0441, B:126:0x0449, B:68:0x0283, B:71:0x0293, B:73:0x02a8, B:78:0x02bb, B:84:0x02ea, B:86:0x02f0, B:88:0x02fe, B:90:0x030c, B:93:0x0324, B:96:0x033a, B:111:0x03d0, B:113:0x03da, B:102:0x0370, B:103:0x0389, B:108:0x03b0, B:110:0x03bf, B:107:0x039d, B:81:0x02c7), top: B:380:0x0239, inners: #6 }] */
    public final void l(C c10, E6 e10) throws Throwable {
        String str;
        Throwable th;
        String strX;
        Bundle bundle;
        C1109i6 c1109i6;
        long jRound;
        C c11;
        String str2;
        String str3;
        boolean z10;
        String upperCase;
        String strConcat;
        w6 w6VarF0;
        com.google.android.gms.internal.measurement.G6 g6H0;
        w6 w6Var;
        w6 w6Var2;
        Object obj;
        double dDoubleValue;
        boolean zL0;
        String str4;
        boolean zEquals;
        C1216y c1216y;
        long length;
        Object objT;
        String str5;
        final String str6;
        com.google.android.gms.internal.measurement.B6 b6N;
        long j10;
        long jIntValue;
        String str7;
        Bundle bundleY;
        C1178s3 c1178s3;
        String str8;
        long jDelete;
        C1202w c1202w;
        C1178s3 c1178s4;
        String str9;
        String str10;
        C1209x c1209xA0;
        C1209x c1209xA;
        Q8 q8E0;
        String str11;
        String str12;
        String str13;
        long j11;
        long j12;
        String str14;
        String str15;
        long j13;
        long j14;
        C1945x6 c1945x6K;
        zzfg zzfgVar;
        long j15;
        String str16;
        C1097h2 c1097h2N0;
        C1945x6 c1945x6;
        int i10;
        List listG0;
        int i11;
        com.google.android.gms.internal.measurement.G6 g6H1;
        R8 r10;
        com.google.android.gms.internal.measurement.G6 g6H2;
        C1178s3 c1178s5;
        C1202w c1202w2;
        C1216y c1216y2;
        boolean zV;
        String str17;
        ContentValues contentValues;
        String str18;
        String str19;
        t6 t6VarK0;
        long jR;
        boolean z11;
        C1097h2 c1097h2N1;
        long jM;
        C1133m c1133mF0;
        C1191u2 c1191u2;
        w6 w6VarF1;
        Object obj2;
        long j16;
        long j17;
        long j18;
        long j19;
        String str20;
        C3247p.h(e10);
        String str21 = e10.f6838a;
        C3247p.e(str21);
        long jNanoTime = System.nanoTime();
        e().g();
        m0();
        k0();
        String str22 = e10.f6839b;
        if (TextUtils.isEmpty(str22)) {
            return;
        }
        boolean z12 = e10.f6845h;
        if (!z12) {
            d0(e10);
            return;
        }
        boolean zQ = f0().q(str21, C1198v2.f7695Q0);
        C1151o3 c1151o3G0 = g0();
        String str23 = c10.f6771a;
        boolean zU = c1151o3G0.u(str21, str23);
        C1178s3 c1178s6 = this.f7517m;
        C1109i6 c1109i7 = this.f7504K;
        if (zU) {
            if (zQ && f0().q(str21, C1198v2.f7701T0)) {
                str20 = "_err";
                h0().R(str21, "event_dropped_count", "blocklisted", 1L, 0L);
            } else {
                str20 = "_err";
            }
            c().l().c(N2.p(str21), c1178s6.o().a(str23), "Dropping blocked event. appId");
            if (!"1".equals(g0().a(str21, "measurement.upload.blacklist_internal")) && !"1".equals(g0().a(str21, "measurement.upload.blacklist_public"))) {
                if (str20.equals(str23)) {
                    return;
                }
                l0();
                z6.A(c1109i7, str21, 11, "_ev", str23, 0);
                return;
            }
            C1097h2 c1097h2N2 = h0().n0(str21);
            if (c1097h2N2 != null) {
                C1178s3 c1178s7 = c1097h2N2.f7329a;
                V6 v10 = c1178s7.f7581g;
                C1178s3.m(v10);
                v10.g();
                long j20 = c1097h2N2.f7328W;
                V6 v11 = c1178s7.f7581g;
                C1178s3.m(v11);
                v11.g();
                long jMax = Math.max(j20, c1097h2N2.f7327V);
                d().getClass();
                long jAbs = Math.abs(System.currentTimeMillis() - jMax);
                f0();
                if (jAbs > ((Long) C1198v2.f7708X.a(null)).longValue()) {
                    c().n().a("Fetching config for blocked app");
                    z(c1097h2N2);
                    return;
                }
                return;
            }
            return;
        }
        String str24 = str21;
        boolean zBooleanValue = ((Boolean) C1198v2.f7731f1.a(null)).booleanValue();
        long j21 = e10.f6837I;
        long j22 = e10.f6835G;
        boolean z13 = e10.f6836H;
        if (zBooleanValue && z13) {
            str = "_err";
            if (c10.f6774d - j21 > j22) {
                c().o().a("Current session is expired, remove the session number, ID, and engagement time");
                str24 = str24;
                h0().d0(str24, "_sid");
                h0().d0(str24, "_sno");
                h0().d0(str24, "_se");
            } else {
                str24 = str24;
            }
        } else {
            str = "_err";
        }
        O2 o2A = O2.a(c10);
        z6 z6VarL0 = l0();
        String str25 = str;
        C1133m c1133mF1 = f0();
        c1133mF1.getClass();
        String str26 = "_sno";
        z6VarL0.u(o2A, Math.max(Math.min(c1133mF1.o(str24, C1198v2.f7736h0), 100), 25));
        int iMax = Math.max(Math.min(f0().o(str24, C1198v2.f7759p0), 35), 10);
        Bundle bundle2 = o2A.f7017e;
        Iterator it = new TreeSet(bundle2.keySet()).iterator();
        while (it.hasNext()) {
            String str27 = (String) it.next();
            Iterator it2 = it;
            if ("items".equals(str27)) {
                l0().v(A0.b.b(bundle2, str27), iMax);
            }
            it = it2;
        }
        C cB = o2A.b();
        String str28 = cB.f6771a;
        if (Log.isLoggable(c().r(), 2)) {
            c().o().b(c1178s6.o().d(cB), "Logging event");
        }
        h0().W();
        d0(e10);
        int i12 = 1;
        boolean z14 = "ecommerce_purchase".equals(str28) || "purchase".equals(str28) || "refund".equals(str28);
        boolean zEquals2 = "_iap".equals(str28);
        C1223z c1223z = cB.f6772b;
        if (!zEquals2) {
            if (z14) {
                z14 = true;
                strX = c1223z.x();
                bundle = c1223z.f7839a;
                c1109i6 = c1109i7;
                if (z14) {
                    dDoubleValue = c1223z.v().doubleValue() * 1000000.0d;
                    if (dDoubleValue == 0.0d) {
                        dDoubleValue = bundle.getLong("value") * 1000000.0d;
                    }
                    if (dDoubleValue <= 9.223372036854776E18d) {
                    }
                    c().l().c(N2.p(str24), Double.valueOf(dDoubleValue), "Data lost. Currency value is too big. appId");
                    h0().X();
                    h0().Y();
                    return;
                }
                jRound = bundle.getLong("value");
                if (!TextUtils.isEmpty(strX)) {
                    z13 = z13;
                    j22 = j22;
                    str28 = str28;
                    c11 = cB;
                    str2 = str25;
                    str26 = str26;
                    str3 = "_sid";
                    z10 = z12;
                    c1109i6 = c1109i6;
                } else {
                    upperCase = strX.toUpperCase(Locale.US);
                    if (upperCase.matches("[A-Z]{3}")) {
                        strConcat = "_ltv_".concat(upperCase);
                        w6VarF0 = h0().f0(str24, strConcat);
                        if (w6VarF0 != null) {
                            obj = w6VarF0.f7809e;
                            if (obj instanceof Long) {
                                long jLongValue = ((Long) obj).longValue();
                                String str29 = cB.f6773c;
                                d().getClass();
                                str3 = "_sid";
                                str2 = str25;
                                z10 = z12;
                                c11 = cB;
                                w6Var = new w6(str24, str29, strConcat, System.currentTimeMillis(), Long.valueOf(jLongValue + jRound));
                                w6Var2 = w6Var;
                                if (!h0().e0(w6Var2)) {
                                    c().k().d("Too many unique user properties are set. Ignoring user property. appId", N2.p(str24), c1178s6.o().c(w6Var2.f7807c), w6Var2.f7809e);
                                    l0();
                                    z6.A(c1109i6, str24, 9, null, null, 0);
                                }
                            } else {
                                c11 = cB;
                                str2 = str25;
                                str3 = "_sid";
                                g6H0 = h0();
                                int iO = f0().o(str24, C1198v2.f7724d0) - 1;
                                C3247p.e(str24);
                                g6H0.g();
                                g6H0.i();
                                g6H0.Z().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str24, str24, String.valueOf(iO)});
                                String str30 = c11.f6773c;
                                d().getClass();
                                z10 = z12;
                                w6Var = new w6(str24, str30, strConcat, System.currentTimeMillis(), Long.valueOf(jRound));
                                w6Var2 = w6Var;
                                if (!h0().e0(w6Var2)) {
                                    c().k().d("Too many unique user properties are set. Ignoring user property. appId", N2.p(str24), c1178s6.o().c(w6Var2.f7807c), w6Var2.f7809e);
                                    l0();
                                    z6.A(c1109i6, str24, 9, null, null, 0);
                                }
                            }
                        } else {
                            c11 = cB;
                            str2 = str25;
                            str3 = "_sid";
                            g6H0 = h0();
                            int iO2 = f0().o(str24, C1198v2.f7724d0) - 1;
                            C3247p.e(str24);
                            g6H0.g();
                            g6H0.i();
                            g6H0.Z().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str24, str24, String.valueOf(iO2)});
                            String str31 = c11.f6773c;
                            d().getClass();
                            z10 = z12;
                            w6Var = new w6(str24, str31, strConcat, System.currentTimeMillis(), Long.valueOf(jRound));
                            w6Var2 = w6Var;
                            if (!h0().e0(w6Var2)) {
                                c().k().d("Too many unique user properties are set. Ignoring user property. appId", N2.p(str24), c1178s6.o().c(w6Var2.f7807c), w6Var2.f7809e);
                                l0();
                                z6.A(c1109i6, str24, 9, null, null, 0);
                            }
                        }
                    } else {
                        z13 = z13;
                        j22 = j22;
                        str28 = str28;
                        c11 = cB;
                        str2 = str25;
                        str26 = str26;
                        str3 = "_sid";
                        z10 = z12;
                        c1109i6 = c1109i6;
                    }
                }
            } else {
                z13 = z13;
                j22 = j22;
                str28 = str28;
                z10 = z12;
                c1109i6 = c1109i7;
                c11 = cB;
                str2 = str25;
                str26 = str26;
                str3 = "_sid";
            }
            zL0 = z6.l0(str28);
            str4 = str28;
            zEquals = str2.equals(str4);
            l0();
            if (c1223z == null) {
                length = 0;
            } else {
                c1216y = new C1216y(c1223z);
                length = 0;
                while (c1216y.hasNext()) {
                    objT = c1223z.t((String) c1216y.f7828a.next());
                    if (objT instanceof Parcelable[]) {
                        length += (long) ((Parcelable[]) objT).length;
                    }
                }
            }
            str5 = str26;
            str6 = str24;
            b6N = h0().n(g(), str24, length + 1, true, zL0, false, zEquals, false, false);
            j10 = b6N.f17299b;
            f0();
            jIntValue = j10 - ((long) ((Integer) C1198v2.f7747l.a(null)).intValue());
            if (jIntValue <= 0) {
                if (!zL0) {
                    str7 = e10.f6838a;
                    if (zEquals) {
                        long jMax2 = Math.max(0, Math.min(1000000, f0().o(str7, C1198v2.f7750m)));
                        j16 = b6N.f17301d;
                        j17 = j16 - jMax2;
                        if (j17 > 0) {
                            if (j17 == 1) {
                                c().k().c(N2.p(str6), Long.valueOf(j16), "Too many error events logged. appId, count");
                            }
                            h0().X();
                        }
                    }
                    bundleY = c1223z.y();
                    l0().z(bundleY, c11.f6773c, "_o");
                    if (l0().O(str6, e10.f6830B)) {
                        l0().z(bundleY, 1L, "_dbg");
                        l0().z(bundleY, 1L, "_r");
                    }
                    if ("_s".equals(str4)) {
                        obj2 = w6VarF1.f7809e;
                        if (obj2 instanceof Long) {
                            l0().z(bundleY, obj2, str5);
                        }
                    }
                    com.google.android.gms.internal.measurement.G6 g6H3 = h0();
                    c1178s3 = g6H3.f7124a;
                    C3247p.e(str6);
                    g6H3.g();
                    g6H3.i();
                    str8 = "raw_events";
                    jDelete = g6H3.Z().delete(str8, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str6, String.valueOf(Math.max(0, Math.min(1000000, c1178s3.n().o(str6, C1198v2.f7760q))))});
                    if (jDelete > 0) {
                        c().l().c(N2.p(str6), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                    }
                    c1178s4 = this.f7517m;
                    str9 = str8;
                    c1202w = new C1202w(c1178s4, c11.f6773c, str6, c11.f6771a, c11.f6774d, c11.f6775e, 0L, bundleY);
                    com.google.android.gms.internal.measurement.G6 g6H4 = h0();
                    str10 = c1202w.f7790b;
                    c1209xA0 = g6H4.a0(str6, str10);
                    if (c1209xA0 == null) {
                        jM = h0().M(str6);
                        c1133mF0 = f0();
                        c1133mF0.getClass();
                        c1191u2 = C1198v2.f7733g0;
                        if (jM >= Math.max(Math.min(c1133mF0.o(str6, c1191u2), 2000), 500)) {
                        }
                        c1209xA = new C1209x(str6, str10, 0L, 0L, 0L, c1202w.f7792d, 0L, null, null, null, null);
                    } else {
                        c1202w = c1202w.a(c1178s4, c1209xA0.f7815f);
                        c1209xA = c1209xA0.a(c1202w.f7792d);
                    }
                    h0().G("events", c1209xA);
                    e().g();
                    m0();
                    String str32 = c1202w.f7789a;
                    C3247p.e(str32);
                    C3247p.b(str32.equals(str7));
                    q8E0 = R8.e0();
                    q8E0.K();
                    q8E0.u();
                    if (!TextUtils.isEmpty(str7)) {
                        q8E0.A(str7);
                    }
                    str11 = e10.f6841d;
                    if (!TextUtils.isEmpty(str11)) {
                        q8E0.y(str11);
                    }
                    str12 = e10.f6840c;
                    if (!TextUtils.isEmpty(str12)) {
                        q8E0.B(str12);
                    }
                    str13 = e10.f6858u;
                    if (!TextUtils.isEmpty(str13)) {
                        q8E0.V(str13);
                    }
                    j11 = e10.f6847j;
                    if (j11 != -2147483648L) {
                        q8E0.P((int) j11);
                    }
                    j12 = e10.f6842e;
                    q8E0.C(j12);
                    if (TextUtils.isEmpty(str22)) {
                        str14 = str22;
                    } else {
                        str14 = str22;
                        q8E0.M(str14);
                    }
                    C3247p.h(str7);
                    C1945x6 c1945x6A = a(str7);
                    str15 = str13;
                    String str33 = e10.f6856s;
                    q8E0.U(c1945x6A.k(C1945x6.d(100, str33)).g());
                    j13 = e10.f6843f;
                    if (j13 != 0) {
                        q8E0.G(j13);
                    }
                    j14 = e10.f6854q;
                    q8E0.T(j14);
                    f0();
                    q8E0.L(com.google.android.gms.internal.measurement.Y2.a());
                    c1945x6K = a(str7).k(C1945x6.d(100, str33));
                    zzfgVar = zzfg.AD_STORAGE;
                    if (c1945x6K.j(zzfgVar)) {
                        j15 = j13;
                        str14 = str14;
                        str16 = "_r";
                    } else {
                        j15 = j13;
                        str14 = str14;
                        str16 = "_r";
                    }
                    c1178s4.r().i();
                    q8E0.v(Build.MODEL);
                    c1178s4.r().i();
                    String str34 = Build.VERSION.RELEASE;
                    q8E0.m();
                    ((R8) q8E0.f17495b).x1(str34);
                    q8E0.x((int) c1178s4.r().k());
                    q8E0.w(c1178s4.r().l());
                    q8E0.W(e10.f6860w);
                    if (c1178s4.g()) {
                        q8E0.z();
                        if (!TextUtils.isEmpty(null)) {
                            q8E0.m();
                            ((R8) q8E0.f17495b).b1(null);
                            throw null;
                        }
                    }
                    c1097h2N0 = h0().n0(str7);
                    if (c1097h2N0 == null) {
                        c1097h2N0 = new C1097h2(c1178s4, str7);
                        c1945x6 = c1945x6K;
                        c1097h2N0.J(p(c1945x6));
                        c1097h2N0.O(e10.f6848k);
                        c1097h2N0.L(str14);
                        if (c1945x6.j(zzfgVar)) {
                            c1097h2N0.M(this.f7513i.n(e10, c1945x6));
                        }
                        c1097h2N0.e(0L);
                        c1097h2N0.P(0L);
                        c1097h2N0.Q(0L);
                        c1097h2N0.S(str12);
                        c1097h2N0.U(j11);
                        c1097h2N0.V(str11);
                        c1097h2N0.W(j12);
                        c1097h2N0.a(j15);
                        c1097h2N0.d(z10);
                        c1097h2N0.c(j14);
                        if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
                            c1097h2N0.v(j22);
                            c1097h2N0.w(z13);
                            c1097h2N0.x(j21);
                        }
                        i10 = 0;
                        h0().m(c1097h2N0, false);
                    } else {
                        c1945x6 = c1945x6K;
                        i10 = 0;
                    }
                    if (c1945x6.j(zzfg.ANALYTICS_STORAGE)) {
                        String strI = c1097h2N0.I();
                        C3247p.h(strI);
                        q8E0.F(strI);
                    }
                    if (!TextUtils.isEmpty(c1097h2N0.N())) {
                        String strN = c1097h2N0.N();
                        C3247p.h(strN);
                        q8E0.O(strN);
                    }
                    listG0 = h0().g0(str7);
                    i11 = i10;
                    while (i11 < listG0.size()) {
                        C1627e9 c1627e9H = C1644f9.H();
                        String str35 = ((w6) listG0.get(i11)).f7807c;
                        c1627e9H.m();
                        ((C1644f9) c1627e9H.f17495b).J(str35);
                        long j23 = ((w6) listG0.get(i11)).f7808d;
                        c1627e9H.m();
                        ((C1644f9) c1627e9H.f17495b).I(j23);
                        k0().F(c1627e9H, ((w6) listG0.get(i11)).f7809e);
                        q8E0.e0(c1627e9H);
                        str18 = str3;
                        if (str18.equals(((w6) listG0.get(i11)).f7807c)) {
                            V6 v12 = c1097h2N0.f7329a.f7581g;
                            C1178s3.m(v12);
                            v12.g();
                            if (c1097h2N0.f7351w != 0) {
                                t6VarK0 = k0();
                                if (TextUtils.isEmpty(str15)) {
                                    str19 = str15;
                                    jR = 0;
                                } else {
                                    str19 = str15;
                                    jR = t6VarK0.R(str19.getBytes(StandardCharsets.UTF_8));
                                }
                                V6 v13 = c1097h2N0.f7329a.f7581g;
                                C1178s3.m(v13);
                                v13.g();
                                if (jR != c1097h2N0.f7351w) {
                                    q8E0.m();
                                    ((R8) q8E0.f17495b).j1();
                                }
                            } else {
                                str19 = str15;
                            }
                        } else {
                            str19 = str15;
                        }
                        i11++;
                        str3 = str18;
                        str15 = str19;
                    }
                    g6H1 = h0();
                    r10 = (R8) q8E0.p();
                    g6H1.g();
                    g6H1.i();
                    C3247p.e(r10.y());
                    byte[] bArrB = r10.b();
                    long jR2 = g6H1.f7088b.k0().R(bArrB);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(HiAnalyticsConstant.BI_KEY_APP_ID, r10.y());
                    contentValues2.put("metadata_fingerprint", Long.valueOf(jR2));
                    contentValues2.put("metadata", bArrB);
                    g6H1.Z().insertWithOnConflict("raw_events_metadata", null, contentValues2, 4);
                    g6H2 = h0();
                    c1178s5 = g6H2.f7124a;
                    c1202w2 = c1202w;
                    c1216y2 = new C1216y(c1202w2.f7795g);
                    do {
                        if (!c1216y2.hasNext()) {
                            C1151o3 c1151o3G1 = g0();
                            String str36 = c1202w2.f7789a;
                            zV = c1151o3G1.v(str36, c1202w2.f7790b);
                            com.google.android.gms.internal.measurement.B6 b6N2 = h0().n(g(), str36, 1L, false, false, false, false, false, false);
                            if (!zV) {
                                i12 = i10;
                                break;
                            } else {
                                i12 = i10;
                                break;
                            }
                        }
                    } while (!str16.equals((String) c1216y2.f7828a.next()));
                    g6H2.g();
                    g6H2.i();
                    str17 = c1202w2.f7789a;
                    C3247p.e(str17);
                    byte[] bArrB2 = g6H2.f7088b.k0().H(c1202w2).b();
                    contentValues = new ContentValues();
                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str17);
                    contentValues.put(Constants.NAME, c1202w2.f7790b);
                    contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(c1202w2.f7792d));
                    contentValues.put("metadata_fingerprint", Long.valueOf(jR2));
                    contentValues.put("data", bArrB2);
                    contentValues.put("realtime", Integer.valueOf(i12));
                    contentValues.put("elapsed_time", Long.valueOf(c1202w2.f7793e));
                    if (g6H2.Z().insert(str9, null, contentValues) == -1) {
                        c1178s5.c().k().b(N2.p(str17), "Failed to insert raw event (got -1). appId");
                    } else {
                        this.f7520p = 0L;
                    }
                    h0().X();
                    h0().Y();
                    O();
                    c().o().b(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                    return;
                }
                f0();
                long jIntValue2 = ((Integer) C1198v2.f7752n.a(null)).intValue();
                j18 = b6N.f17298a;
                j19 = j18 - jIntValue2;
                if (j19 <= 0) {
                    str7 = e10.f6838a;
                    if (zEquals) {
                        long jMax3 = Math.max(0, Math.min(1000000, f0().o(str7, C1198v2.f7750m)));
                        j16 = b6N.f17301d;
                        j17 = j16 - jMax3;
                        if (j17 > 0) {
                            if (j17 == 1) {
                                c().k().c(N2.p(str6), Long.valueOf(j16), "Too many error events logged. appId, count");
                            }
                            h0().X();
                        }
                    }
                    bundleY = c1223z.y();
                    l0().z(bundleY, c11.f6773c, "_o");
                    if (l0().O(str6, e10.f6830B)) {
                        l0().z(bundleY, 1L, "_dbg");
                        l0().z(bundleY, 1L, "_r");
                    }
                    if ("_s".equals(str4)) {
                        obj2 = w6VarF1.f7809e;
                        if (obj2 instanceof Long) {
                            l0().z(bundleY, obj2, str5);
                        }
                    }
                    com.google.android.gms.internal.measurement.G6 g6H5 = h0();
                    c1178s3 = g6H5.f7124a;
                    C3247p.e(str6);
                    g6H5.g();
                    g6H5.i();
                    str8 = "raw_events";
                    jDelete = g6H5.Z().delete(str8, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str6, String.valueOf(Math.max(0, Math.min(1000000, c1178s3.n().o(str6, C1198v2.f7760q))))});
                    if (jDelete > 0) {
                        c().l().c(N2.p(str6), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                    }
                    c1178s4 = this.f7517m;
                    str9 = str8;
                    c1202w = new C1202w(c1178s4, c11.f6773c, str6, c11.f6771a, c11.f6774d, c11.f6775e, 0L, bundleY);
                    com.google.android.gms.internal.measurement.G6 g6H6 = h0();
                    str10 = c1202w.f7790b;
                    c1209xA0 = g6H6.a0(str6, str10);
                    if (c1209xA0 == null) {
                        jM = h0().M(str6);
                        c1133mF0 = f0();
                        c1133mF0.getClass();
                        c1191u2 = C1198v2.f7733g0;
                        if (jM >= Math.max(Math.min(c1133mF0.o(str6, c1191u2), 2000), 500)) {
                        }
                        c1209xA = new C1209x(str6, str10, 0L, 0L, 0L, c1202w.f7792d, 0L, null, null, null, null);
                    } else {
                        c1202w = c1202w.a(c1178s4, c1209xA0.f7815f);
                        c1209xA = c1209xA0.a(c1202w.f7792d);
                    }
                    h0().G("events", c1209xA);
                    e().g();
                    m0();
                    String str37 = c1202w.f7789a;
                    C3247p.e(str37);
                    C3247p.b(str37.equals(str7));
                    q8E0 = R8.e0();
                    q8E0.K();
                    q8E0.u();
                    if (!TextUtils.isEmpty(str7)) {
                        q8E0.A(str7);
                    }
                    str11 = e10.f6841d;
                    if (!TextUtils.isEmpty(str11)) {
                        q8E0.y(str11);
                    }
                    str12 = e10.f6840c;
                    if (!TextUtils.isEmpty(str12)) {
                        q8E0.B(str12);
                    }
                    str13 = e10.f6858u;
                    if (!TextUtils.isEmpty(str13)) {
                        q8E0.V(str13);
                    }
                    j11 = e10.f6847j;
                    if (j11 != -2147483648L) {
                        q8E0.P((int) j11);
                    }
                    j12 = e10.f6842e;
                    q8E0.C(j12);
                    if (TextUtils.isEmpty(str22)) {
                        str14 = str22;
                        q8E0.M(str14);
                    } else {
                        str14 = str22;
                    }
                    C3247p.h(str7);
                    C1945x6 c1945x6A2 = a(str7);
                    str15 = str13;
                    String str38 = e10.f6856s;
                    q8E0.U(c1945x6A2.k(C1945x6.d(100, str38)).g());
                    j13 = e10.f6843f;
                    if (j13 != 0) {
                        q8E0.G(j13);
                    }
                    j14 = e10.f6854q;
                    q8E0.T(j14);
                    f0();
                    q8E0.L(com.google.android.gms.internal.measurement.Y2.a());
                    c1945x6K = a(str7).k(C1945x6.d(100, str38));
                    zzfgVar = zzfg.AD_STORAGE;
                    if (c1945x6K.j(zzfgVar)) {
                        j15 = j13;
                        str14 = str14;
                        str16 = "_r";
                    } else {
                        j15 = j13;
                        str14 = str14;
                        str16 = "_r";
                    }
                    c1178s4.r().i();
                    q8E0.v(Build.MODEL);
                    c1178s4.r().i();
                    String str39 = Build.VERSION.RELEASE;
                    q8E0.m();
                    ((R8) q8E0.f17495b).x1(str39);
                    q8E0.x((int) c1178s4.r().k());
                    q8E0.w(c1178s4.r().l());
                    q8E0.W(e10.f6860w);
                    if (c1178s4.g()) {
                        q8E0.z();
                        if (!TextUtils.isEmpty(null)) {
                            q8E0.m();
                            ((R8) q8E0.f17495b).b1(null);
                            throw null;
                        }
                    }
                    c1097h2N0 = h0().n0(str7);
                    if (c1097h2N0 == null) {
                        c1097h2N0 = new C1097h2(c1178s4, str7);
                        c1945x6 = c1945x6K;
                        c1097h2N0.J(p(c1945x6));
                        c1097h2N0.O(e10.f6848k);
                        c1097h2N0.L(str14);
                        if (c1945x6.j(zzfgVar)) {
                            c1097h2N0.M(this.f7513i.n(e10, c1945x6));
                        }
                        c1097h2N0.e(0L);
                        c1097h2N0.P(0L);
                        c1097h2N0.Q(0L);
                        c1097h2N0.S(str12);
                        c1097h2N0.U(j11);
                        c1097h2N0.V(str11);
                        c1097h2N0.W(j12);
                        c1097h2N0.a(j15);
                        c1097h2N0.d(z10);
                        c1097h2N0.c(j14);
                        if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
                            c1097h2N0.v(j22);
                            c1097h2N0.w(z13);
                            c1097h2N0.x(j21);
                        }
                        i10 = 0;
                        h0().m(c1097h2N0, false);
                    } else {
                        c1945x6 = c1945x6K;
                        i10 = 0;
                    }
                    if (c1945x6.j(zzfg.ANALYTICS_STORAGE)) {
                        String strI2 = c1097h2N0.I();
                        C3247p.h(strI2);
                        q8E0.F(strI2);
                    }
                    if (!TextUtils.isEmpty(c1097h2N0.N())) {
                        String strN2 = c1097h2N0.N();
                        C3247p.h(strN2);
                        q8E0.O(strN2);
                    }
                    listG0 = h0().g0(str7);
                    i11 = i10;
                    while (i11 < listG0.size()) {
                        C1627e9 c1627e9H2 = C1644f9.H();
                        String str310 = ((w6) listG0.get(i11)).f7807c;
                        c1627e9H2.m();
                        ((C1644f9) c1627e9H2.f17495b).J(str310);
                        long j24 = ((w6) listG0.get(i11)).f7808d;
                        c1627e9H2.m();
                        ((C1644f9) c1627e9H2.f17495b).I(j24);
                        k0().F(c1627e9H2, ((w6) listG0.get(i11)).f7809e);
                        q8E0.e0(c1627e9H2);
                        str18 = str3;
                        if (str18.equals(((w6) listG0.get(i11)).f7807c)) {
                            V6 v14 = c1097h2N0.f7329a.f7581g;
                            C1178s3.m(v14);
                            v14.g();
                            if (c1097h2N0.f7351w != 0) {
                                t6VarK0 = k0();
                                if (TextUtils.isEmpty(str15)) {
                                    str19 = str15;
                                    jR = 0;
                                } else {
                                    str19 = str15;
                                    jR = t6VarK0.R(str19.getBytes(StandardCharsets.UTF_8));
                                }
                                V6 v15 = c1097h2N0.f7329a.f7581g;
                                C1178s3.m(v15);
                                v15.g();
                                if (jR != c1097h2N0.f7351w) {
                                    q8E0.m();
                                    ((R8) q8E0.f17495b).j1();
                                }
                            } else {
                                str19 = str15;
                            }
                        } else {
                            str19 = str15;
                        }
                        i11++;
                        str3 = str18;
                        str15 = str19;
                    }
                    g6H1 = h0();
                    r10 = (R8) q8E0.p();
                    g6H1.g();
                    g6H1.i();
                    C3247p.e(r10.y());
                    byte[] bArrB3 = r10.b();
                    long jR3 = g6H1.f7088b.k0().R(bArrB3);
                    ContentValues contentValues3 = new ContentValues();
                    contentValues3.put(HiAnalyticsConstant.BI_KEY_APP_ID, r10.y());
                    contentValues3.put("metadata_fingerprint", Long.valueOf(jR3));
                    contentValues3.put("metadata", bArrB3);
                    g6H1.Z().insertWithOnConflict("raw_events_metadata", null, contentValues3, 4);
                    g6H2 = h0();
                    c1178s5 = g6H2.f7124a;
                    c1202w2 = c1202w;
                    c1216y2 = new C1216y(c1202w2.f7795g);
                    do {
                        if (!c1216y2.hasNext()) {
                            C1151o3 c1151o3G2 = g0();
                            String str311 = c1202w2.f7789a;
                            zV = c1151o3G2.v(str311, c1202w2.f7790b);
                            com.google.android.gms.internal.measurement.B6 b6N3 = h0().n(g(), str311, 1L, false, false, false, false, false, false);
                            if (!zV) {
                                i12 = i10;
                                break;
                            } else {
                                i12 = i10;
                                break;
                            }
                        }
                    } while (!str16.equals((String) c1216y2.f7828a.next()));
                    g6H2.g();
                    g6H2.i();
                    str17 = c1202w2.f7789a;
                    C3247p.e(str17);
                    byte[] bArrB4 = g6H2.f7088b.k0().H(c1202w2).b();
                    contentValues = new ContentValues();
                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str17);
                    contentValues.put(Constants.NAME, c1202w2.f7790b);
                    contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(c1202w2.f7792d));
                    contentValues.put("metadata_fingerprint", Long.valueOf(jR3));
                    contentValues.put("data", bArrB4);
                    contentValues.put("realtime", Integer.valueOf(i12));
                    contentValues.put("elapsed_time", Long.valueOf(c1202w2.f7793e));
                    if (g6H2.Z().insert(str9, null, contentValues) == -1) {
                        c1178s5.c().k().b(N2.p(str17), "Failed to insert raw event (got -1). appId");
                    } else {
                        this.f7520p = 0L;
                    }
                    h0().X();
                    h0().Y();
                    O();
                    c().o().b(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                    return;
                }
                if (j19 % 1000 == 1) {
                    c().k().c(N2.p(str6), Long.valueOf(j18), "Data loss. Too many public events logged. appId, count");
                }
                l0();
                z6.A(c1109i6, str6, 16, "_ev", c11.f6771a, 0);
                if (zQ) {
                    h0().R(str6, "event_dropped_count", "quota_exceeded", 1L, 0L);
                }
                h0().X();
                h0().Y();
                return;
            }
            if (jIntValue % 1000 == 1) {
                c().k().c(N2.p(str6), Long.valueOf(j10), "Data loss. Too many events logged. appId, count");
            }
            if (zQ) {
                h0().R(str6, "event_dropped_count", "quota_exceeded", 1L, 0L);
            }
            h0().X();
            h0().Y();
            return;
        }
        strX = c1223z.x();
        bundle = c1223z.f7839a;
        c1109i6 = c1109i7;
        if (z14) {
            dDoubleValue = c1223z.v().doubleValue() * 1000000.0d;
            if (dDoubleValue == 0.0d) {
                dDoubleValue = bundle.getLong("value") * 1000000.0d;
            }
            if (dDoubleValue <= 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                c().l().c(N2.p(str24), Double.valueOf(dDoubleValue), "Data lost. Currency value is too big. appId");
                h0().X();
            } else {
                jRound = Math.round(dDoubleValue);
                if ("refund".equals(str28)) {
                    jRound = -jRound;
                }
            }
            h0().Y();
            return;
        }
        try {
            jRound = bundle.getLong("value");
        } catch (Throwable th2) {
            th = th2;
            th = th;
            h0().Y();
            throw th;
        }
        if (!TextUtils.isEmpty(strX)) {
            z13 = z13;
            j22 = j22;
            str28 = str28;
            c11 = cB;
            str2 = str25;
            str26 = str26;
            str3 = "_sid";
            z10 = z12;
            c1109i6 = c1109i6;
            zL0 = z6.l0(str28);
            str4 = str28;
            zEquals = str2.equals(str4);
            l0();
            if (c1223z == null) {
                length = 0;
            } else {
                c1216y = new C1216y(c1223z);
                length = 0;
                while (c1216y.hasNext()) {
                    objT = c1223z.t((String) c1216y.f7828a.next());
                    if (objT instanceof Parcelable[]) {
                        length += (long) ((Parcelable[]) objT).length;
                    }
                }
            }
            str5 = str26;
            str6 = str24;
            b6N = h0().n(g(), str24, length + 1, true, zL0, false, zEquals, false, false);
            j10 = b6N.f17299b;
            f0();
            jIntValue = j10 - ((long) ((Integer) C1198v2.f7747l.a(null)).intValue());
            if (jIntValue <= 0) {
                if (!zL0) {
                    str7 = e10.f6838a;
                    if (zEquals) {
                        long jMax4 = Math.max(0, Math.min(1000000, f0().o(str7, C1198v2.f7750m)));
                        j16 = b6N.f17301d;
                        j17 = j16 - jMax4;
                        if (j17 > 0) {
                            if (j17 == 1) {
                                c().k().c(N2.p(str6), Long.valueOf(j16), "Too many error events logged. appId, count");
                            }
                            h0().X();
                        }
                    }
                    bundleY = c1223z.y();
                    l0().z(bundleY, c11.f6773c, "_o");
                    if (l0().O(str6, e10.f6830B)) {
                        l0().z(bundleY, 1L, "_dbg");
                        l0().z(bundleY, 1L, "_r");
                    }
                    if ("_s".equals(str4)) {
                        obj2 = w6VarF1.f7809e;
                        if (obj2 instanceof Long) {
                            l0().z(bundleY, obj2, str5);
                        }
                    }
                    com.google.android.gms.internal.measurement.G6 g6H7 = h0();
                    c1178s3 = g6H7.f7124a;
                    C3247p.e(str6);
                    g6H7.g();
                    g6H7.i();
                    str8 = "raw_events";
                    jDelete = g6H7.Z().delete(str8, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str6, String.valueOf(Math.max(0, Math.min(1000000, c1178s3.n().o(str6, C1198v2.f7760q))))});
                    if (jDelete > 0) {
                        c().l().c(N2.p(str6), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                    }
                    c1178s4 = this.f7517m;
                    str9 = str8;
                    c1202w = new C1202w(c1178s4, c11.f6773c, str6, c11.f6771a, c11.f6774d, c11.f6775e, 0L, bundleY);
                    com.google.android.gms.internal.measurement.G6 g6H8 = h0();
                    str10 = c1202w.f7790b;
                    c1209xA0 = g6H8.a0(str6, str10);
                    if (c1209xA0 == null) {
                        jM = h0().M(str6);
                        c1133mF0 = f0();
                        c1133mF0.getClass();
                        c1191u2 = C1198v2.f7733g0;
                        if (jM >= Math.max(Math.min(c1133mF0.o(str6, c1191u2), 2000), 500)) {
                        }
                        c1209xA = new C1209x(str6, str10, 0L, 0L, 0L, c1202w.f7792d, 0L, null, null, null, null);
                    } else {
                        c1202w = c1202w.a(c1178s4, c1209xA0.f7815f);
                        c1209xA = c1209xA0.a(c1202w.f7792d);
                    }
                    h0().G("events", c1209xA);
                    e().g();
                    m0();
                    String str312 = c1202w.f7789a;
                    C3247p.e(str312);
                    C3247p.b(str312.equals(str7));
                    q8E0 = R8.e0();
                    q8E0.K();
                    q8E0.u();
                    if (!TextUtils.isEmpty(str7)) {
                        q8E0.A(str7);
                    }
                    str11 = e10.f6841d;
                    if (!TextUtils.isEmpty(str11)) {
                        q8E0.y(str11);
                    }
                    str12 = e10.f6840c;
                    if (!TextUtils.isEmpty(str12)) {
                        q8E0.B(str12);
                    }
                    str13 = e10.f6858u;
                    if (!TextUtils.isEmpty(str13)) {
                        q8E0.V(str13);
                    }
                    j11 = e10.f6847j;
                    if (j11 != -2147483648L) {
                        q8E0.P((int) j11);
                    }
                    j12 = e10.f6842e;
                    q8E0.C(j12);
                    if (TextUtils.isEmpty(str22)) {
                        str14 = str22;
                        q8E0.M(str14);
                    } else {
                        str14 = str22;
                    }
                    C3247p.h(str7);
                    C1945x6 c1945x6A3 = a(str7);
                    str15 = str13;
                    String str313 = e10.f6856s;
                    q8E0.U(c1945x6A3.k(C1945x6.d(100, str313)).g());
                    j13 = e10.f6843f;
                    if (j13 != 0) {
                        q8E0.G(j13);
                    }
                    j14 = e10.f6854q;
                    q8E0.T(j14);
                    f0();
                    q8E0.L(com.google.android.gms.internal.measurement.Y2.a());
                    c1945x6K = a(str7).k(C1945x6.d(100, str313));
                    zzfgVar = zzfg.AD_STORAGE;
                    if (c1945x6K.j(zzfgVar)) {
                        j15 = j13;
                        str14 = str14;
                        str16 = "_r";
                    } else {
                        j15 = j13;
                        str14 = str14;
                        str16 = "_r";
                    }
                    c1178s4.r().i();
                    q8E0.v(Build.MODEL);
                    c1178s4.r().i();
                    String str314 = Build.VERSION.RELEASE;
                    q8E0.m();
                    ((R8) q8E0.f17495b).x1(str314);
                    q8E0.x((int) c1178s4.r().k());
                    q8E0.w(c1178s4.r().l());
                    q8E0.W(e10.f6860w);
                    if (c1178s4.g()) {
                        q8E0.z();
                        if (!TextUtils.isEmpty(null)) {
                            q8E0.m();
                            ((R8) q8E0.f17495b).b1(null);
                            throw null;
                        }
                    }
                    c1097h2N0 = h0().n0(str7);
                    if (c1097h2N0 == null) {
                        c1097h2N0 = new C1097h2(c1178s4, str7);
                        c1945x6 = c1945x6K;
                        c1097h2N0.J(p(c1945x6));
                        c1097h2N0.O(e10.f6848k);
                        c1097h2N0.L(str14);
                        if (c1945x6.j(zzfgVar)) {
                            c1097h2N0.M(this.f7513i.n(e10, c1945x6));
                        }
                        c1097h2N0.e(0L);
                        c1097h2N0.P(0L);
                        c1097h2N0.Q(0L);
                        c1097h2N0.S(str12);
                        c1097h2N0.U(j11);
                        c1097h2N0.V(str11);
                        c1097h2N0.W(j12);
                        c1097h2N0.a(j15);
                        c1097h2N0.d(z10);
                        c1097h2N0.c(j14);
                        if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
                            c1097h2N0.v(j22);
                            c1097h2N0.w(z13);
                            c1097h2N0.x(j21);
                        }
                        i10 = 0;
                        h0().m(c1097h2N0, false);
                    } else {
                        c1945x6 = c1945x6K;
                        i10 = 0;
                    }
                    if (c1945x6.j(zzfg.ANALYTICS_STORAGE)) {
                        String strI3 = c1097h2N0.I();
                        C3247p.h(strI3);
                        q8E0.F(strI3);
                    }
                    if (!TextUtils.isEmpty(c1097h2N0.N())) {
                        String strN3 = c1097h2N0.N();
                        C3247p.h(strN3);
                        q8E0.O(strN3);
                    }
                    listG0 = h0().g0(str7);
                    i11 = i10;
                    while (i11 < listG0.size()) {
                        C1627e9 c1627e9H3 = C1644f9.H();
                        String str315 = ((w6) listG0.get(i11)).f7807c;
                        c1627e9H3.m();
                        ((C1644f9) c1627e9H3.f17495b).J(str315);
                        long j25 = ((w6) listG0.get(i11)).f7808d;
                        c1627e9H3.m();
                        ((C1644f9) c1627e9H3.f17495b).I(j25);
                        k0().F(c1627e9H3, ((w6) listG0.get(i11)).f7809e);
                        q8E0.e0(c1627e9H3);
                        str18 = str3;
                        if (str18.equals(((w6) listG0.get(i11)).f7807c)) {
                            V6 v16 = c1097h2N0.f7329a.f7581g;
                            C1178s3.m(v16);
                            v16.g();
                            if (c1097h2N0.f7351w != 0) {
                                t6VarK0 = k0();
                                if (TextUtils.isEmpty(str15)) {
                                    str19 = str15;
                                    jR = 0;
                                } else {
                                    str19 = str15;
                                    jR = t6VarK0.R(str19.getBytes(StandardCharsets.UTF_8));
                                }
                                V6 v17 = c1097h2N0.f7329a.f7581g;
                                C1178s3.m(v17);
                                v17.g();
                                if (jR != c1097h2N0.f7351w) {
                                    q8E0.m();
                                    ((R8) q8E0.f17495b).j1();
                                }
                            } else {
                                str19 = str15;
                            }
                        } else {
                            str19 = str15;
                        }
                        i11++;
                        str3 = str18;
                        str15 = str19;
                    }
                    g6H1 = h0();
                    r10 = (R8) q8E0.p();
                    g6H1.g();
                    g6H1.i();
                    C3247p.e(r10.y());
                    byte[] bArrB5 = r10.b();
                    long jR4 = g6H1.f7088b.k0().R(bArrB5);
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put(HiAnalyticsConstant.BI_KEY_APP_ID, r10.y());
                    contentValues4.put("metadata_fingerprint", Long.valueOf(jR4));
                    contentValues4.put("metadata", bArrB5);
                    g6H1.Z().insertWithOnConflict("raw_events_metadata", null, contentValues4, 4);
                    g6H2 = h0();
                    c1178s5 = g6H2.f7124a;
                    c1202w2 = c1202w;
                    c1216y2 = new C1216y(c1202w2.f7795g);
                    do {
                        if (!c1216y2.hasNext()) {
                            C1151o3 c1151o3G3 = g0();
                            String str316 = c1202w2.f7789a;
                            zV = c1151o3G3.v(str316, c1202w2.f7790b);
                            com.google.android.gms.internal.measurement.B6 b6N4 = h0().n(g(), str316, 1L, false, false, false, false, false, false);
                            if (!zV) {
                                i12 = i10;
                                break;
                            } else {
                                i12 = i10;
                                break;
                            }
                        }
                    } while (!str16.equals((String) c1216y2.f7828a.next()));
                    g6H2.g();
                    g6H2.i();
                    str17 = c1202w2.f7789a;
                    C3247p.e(str17);
                    byte[] bArrB6 = g6H2.f7088b.k0().H(c1202w2).b();
                    contentValues = new ContentValues();
                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str17);
                    contentValues.put(Constants.NAME, c1202w2.f7790b);
                    contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(c1202w2.f7792d));
                    contentValues.put("metadata_fingerprint", Long.valueOf(jR4));
                    contentValues.put("data", bArrB6);
                    contentValues.put("realtime", Integer.valueOf(i12));
                    contentValues.put("elapsed_time", Long.valueOf(c1202w2.f7793e));
                    if (g6H2.Z().insert(str9, null, contentValues) == -1) {
                        c1178s5.c().k().b(N2.p(str17), "Failed to insert raw event (got -1). appId");
                    } else {
                        this.f7520p = 0L;
                    }
                    h0().X();
                    h0().Y();
                    O();
                    c().o().b(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                    return;
                }
                f0();
                long jIntValue3 = ((Integer) C1198v2.f7752n.a(null)).intValue();
                j18 = b6N.f17298a;
                j19 = j18 - jIntValue3;
                if (j19 <= 0) {
                    str7 = e10.f6838a;
                    if (zEquals) {
                        long jMax5 = Math.max(0, Math.min(1000000, f0().o(str7, C1198v2.f7750m)));
                        j16 = b6N.f17301d;
                        j17 = j16 - jMax5;
                        if (j17 > 0) {
                            if (j17 == 1) {
                                c().k().c(N2.p(str6), Long.valueOf(j16), "Too many error events logged. appId, count");
                            }
                            h0().X();
                        }
                    }
                    bundleY = c1223z.y();
                    l0().z(bundleY, c11.f6773c, "_o");
                    if (l0().O(str6, e10.f6830B)) {
                        l0().z(bundleY, 1L, "_dbg");
                        l0().z(bundleY, 1L, "_r");
                    }
                    if ("_s".equals(str4)) {
                        obj2 = w6VarF1.f7809e;
                        if (obj2 instanceof Long) {
                            l0().z(bundleY, obj2, str5);
                        }
                    }
                    com.google.android.gms.internal.measurement.G6 g6H9 = h0();
                    c1178s3 = g6H9.f7124a;
                    C3247p.e(str6);
                    g6H9.g();
                    g6H9.i();
                    str8 = "raw_events";
                    jDelete = g6H9.Z().delete(str8, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str6, String.valueOf(Math.max(0, Math.min(1000000, c1178s3.n().o(str6, C1198v2.f7760q))))});
                    if (jDelete > 0) {
                        c().l().c(N2.p(str6), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                    }
                    c1178s4 = this.f7517m;
                    str9 = str8;
                    c1202w = new C1202w(c1178s4, c11.f6773c, str6, c11.f6771a, c11.f6774d, c11.f6775e, 0L, bundleY);
                    com.google.android.gms.internal.measurement.G6 g6H10 = h0();
                    str10 = c1202w.f7790b;
                    c1209xA0 = g6H10.a0(str6, str10);
                    if (c1209xA0 == null) {
                        jM = h0().M(str6);
                        c1133mF0 = f0();
                        c1133mF0.getClass();
                        c1191u2 = C1198v2.f7733g0;
                        if (jM >= Math.max(Math.min(c1133mF0.o(str6, c1191u2), 2000), 500)) {
                        }
                        c1209xA = new C1209x(str6, str10, 0L, 0L, 0L, c1202w.f7792d, 0L, null, null, null, null);
                    } else {
                        c1202w = c1202w.a(c1178s4, c1209xA0.f7815f);
                        c1209xA = c1209xA0.a(c1202w.f7792d);
                    }
                    h0().G("events", c1209xA);
                    e().g();
                    m0();
                    String str317 = c1202w.f7789a;
                    C3247p.e(str317);
                    C3247p.b(str317.equals(str7));
                    q8E0 = R8.e0();
                    q8E0.K();
                    q8E0.u();
                    if (!TextUtils.isEmpty(str7)) {
                        q8E0.A(str7);
                    }
                    str11 = e10.f6841d;
                    if (!TextUtils.isEmpty(str11)) {
                        q8E0.y(str11);
                    }
                    str12 = e10.f6840c;
                    if (!TextUtils.isEmpty(str12)) {
                        q8E0.B(str12);
                    }
                    str13 = e10.f6858u;
                    if (!TextUtils.isEmpty(str13)) {
                        q8E0.V(str13);
                    }
                    j11 = e10.f6847j;
                    if (j11 != -2147483648L) {
                        q8E0.P((int) j11);
                    }
                    j12 = e10.f6842e;
                    q8E0.C(j12);
                    if (TextUtils.isEmpty(str22)) {
                        str14 = str22;
                        q8E0.M(str14);
                    } else {
                        str14 = str22;
                    }
                    C3247p.h(str7);
                    C1945x6 c1945x6A4 = a(str7);
                    str15 = str13;
                    String str318 = e10.f6856s;
                    q8E0.U(c1945x6A4.k(C1945x6.d(100, str318)).g());
                    j13 = e10.f6843f;
                    if (j13 != 0) {
                        q8E0.G(j13);
                    }
                    j14 = e10.f6854q;
                    q8E0.T(j14);
                    f0();
                    q8E0.L(com.google.android.gms.internal.measurement.Y2.a());
                    c1945x6K = a(str7).k(C1945x6.d(100, str318));
                    zzfgVar = zzfg.AD_STORAGE;
                    if (c1945x6K.j(zzfgVar)) {
                        j15 = j13;
                        str14 = str14;
                        str16 = "_r";
                    } else {
                        j15 = j13;
                        str14 = str14;
                        str16 = "_r";
                    }
                    c1178s4.r().i();
                    q8E0.v(Build.MODEL);
                    c1178s4.r().i();
                    String str319 = Build.VERSION.RELEASE;
                    q8E0.m();
                    ((R8) q8E0.f17495b).x1(str319);
                    q8E0.x((int) c1178s4.r().k());
                    q8E0.w(c1178s4.r().l());
                    q8E0.W(e10.f6860w);
                    if (c1178s4.g()) {
                        q8E0.z();
                        if (!TextUtils.isEmpty(null)) {
                            q8E0.m();
                            ((R8) q8E0.f17495b).b1(null);
                            throw null;
                        }
                    }
                    c1097h2N0 = h0().n0(str7);
                    if (c1097h2N0 == null) {
                        c1097h2N0 = new C1097h2(c1178s4, str7);
                        c1945x6 = c1945x6K;
                        c1097h2N0.J(p(c1945x6));
                        c1097h2N0.O(e10.f6848k);
                        c1097h2N0.L(str14);
                        if (c1945x6.j(zzfgVar)) {
                            c1097h2N0.M(this.f7513i.n(e10, c1945x6));
                        }
                        c1097h2N0.e(0L);
                        c1097h2N0.P(0L);
                        c1097h2N0.Q(0L);
                        c1097h2N0.S(str12);
                        c1097h2N0.U(j11);
                        c1097h2N0.V(str11);
                        c1097h2N0.W(j12);
                        c1097h2N0.a(j15);
                        c1097h2N0.d(z10);
                        c1097h2N0.c(j14);
                        if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
                            c1097h2N0.v(j22);
                            c1097h2N0.w(z13);
                            c1097h2N0.x(j21);
                        }
                        i10 = 0;
                        h0().m(c1097h2N0, false);
                    } else {
                        c1945x6 = c1945x6K;
                        i10 = 0;
                    }
                    if (c1945x6.j(zzfg.ANALYTICS_STORAGE)) {
                        String strI4 = c1097h2N0.I();
                        C3247p.h(strI4);
                        q8E0.F(strI4);
                    }
                    if (!TextUtils.isEmpty(c1097h2N0.N())) {
                        String strN4 = c1097h2N0.N();
                        C3247p.h(strN4);
                        q8E0.O(strN4);
                    }
                    listG0 = h0().g0(str7);
                    i11 = i10;
                    while (i11 < listG0.size()) {
                        C1627e9 c1627e9H4 = C1644f9.H();
                        String str3110 = ((w6) listG0.get(i11)).f7807c;
                        c1627e9H4.m();
                        ((C1644f9) c1627e9H4.f17495b).J(str3110);
                        long j26 = ((w6) listG0.get(i11)).f7808d;
                        c1627e9H4.m();
                        ((C1644f9) c1627e9H4.f17495b).I(j26);
                        k0().F(c1627e9H4, ((w6) listG0.get(i11)).f7809e);
                        q8E0.e0(c1627e9H4);
                        str18 = str3;
                        if (str18.equals(((w6) listG0.get(i11)).f7807c)) {
                            V6 v18 = c1097h2N0.f7329a.f7581g;
                            C1178s3.m(v18);
                            v18.g();
                            if (c1097h2N0.f7351w != 0) {
                                t6VarK0 = k0();
                                if (TextUtils.isEmpty(str15)) {
                                    str19 = str15;
                                    jR = 0;
                                } else {
                                    str19 = str15;
                                    jR = t6VarK0.R(str19.getBytes(StandardCharsets.UTF_8));
                                }
                                V6 v19 = c1097h2N0.f7329a.f7581g;
                                C1178s3.m(v19);
                                v19.g();
                                if (jR != c1097h2N0.f7351w) {
                                    q8E0.m();
                                    ((R8) q8E0.f17495b).j1();
                                }
                            } else {
                                str19 = str15;
                            }
                        } else {
                            str19 = str15;
                        }
                        i11++;
                        str3 = str18;
                        str15 = str19;
                    }
                    g6H1 = h0();
                    r10 = (R8) q8E0.p();
                    g6H1.g();
                    g6H1.i();
                    C3247p.e(r10.y());
                    byte[] bArrB7 = r10.b();
                    long jR5 = g6H1.f7088b.k0().R(bArrB7);
                    ContentValues contentValues5 = new ContentValues();
                    contentValues5.put(HiAnalyticsConstant.BI_KEY_APP_ID, r10.y());
                    contentValues5.put("metadata_fingerprint", Long.valueOf(jR5));
                    contentValues5.put("metadata", bArrB7);
                    g6H1.Z().insertWithOnConflict("raw_events_metadata", null, contentValues5, 4);
                    g6H2 = h0();
                    c1178s5 = g6H2.f7124a;
                    c1202w2 = c1202w;
                    c1216y2 = new C1216y(c1202w2.f7795g);
                    do {
                        if (!c1216y2.hasNext()) {
                            C1151o3 c1151o3G4 = g0();
                            String str3111 = c1202w2.f7789a;
                            zV = c1151o3G4.v(str3111, c1202w2.f7790b);
                            com.google.android.gms.internal.measurement.B6 b6N5 = h0().n(g(), str3111, 1L, false, false, false, false, false, false);
                            if (!zV) {
                                i12 = i10;
                                break;
                            } else {
                                i12 = i10;
                                break;
                            }
                        }
                    } while (!str16.equals((String) c1216y2.f7828a.next()));
                    g6H2.g();
                    g6H2.i();
                    str17 = c1202w2.f7789a;
                    C3247p.e(str17);
                    byte[] bArrB8 = g6H2.f7088b.k0().H(c1202w2).b();
                    contentValues = new ContentValues();
                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str17);
                    contentValues.put(Constants.NAME, c1202w2.f7790b);
                    contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(c1202w2.f7792d));
                    contentValues.put("metadata_fingerprint", Long.valueOf(jR5));
                    contentValues.put("data", bArrB8);
                    contentValues.put("realtime", Integer.valueOf(i12));
                    contentValues.put("elapsed_time", Long.valueOf(c1202w2.f7793e));
                    if (g6H2.Z().insert(str9, null, contentValues) == -1) {
                        c1178s5.c().k().b(N2.p(str17), "Failed to insert raw event (got -1). appId");
                    } else {
                        this.f7520p = 0L;
                    }
                    h0().X();
                    h0().Y();
                    O();
                    c().o().b(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                    return;
                }
                if (j19 % 1000 == 1) {
                    c().k().c(N2.p(str6), Long.valueOf(j18), "Data loss. Too many public events logged. appId, count");
                }
                l0();
                z6.A(c1109i6, str6, 16, "_ev", c11.f6771a, 0);
                if (zQ) {
                    h0().R(str6, "event_dropped_count", "quota_exceeded", 1L, 0L);
                }
                h0().X();
                h0().Y();
                return;
            }
            if (jIntValue % 1000 == 1) {
                c().k().c(N2.p(str6), Long.valueOf(j10), "Data loss. Too many events logged. appId, count");
            }
            if (zQ) {
                h0().R(str6, "event_dropped_count", "quota_exceeded", 1L, 0L);
            }
            h0().X();
            h0().Y();
            return;
        }
        upperCase = strX.toUpperCase(Locale.US);
        if (upperCase.matches("[A-Z]{3}")) {
            strConcat = "_ltv_".concat(upperCase);
            w6VarF0 = h0().f0(str24, strConcat);
            if (w6VarF0 != null) {
                obj = w6VarF0.f7809e;
                if (obj instanceof Long) {
                    c11 = cB;
                    str2 = str25;
                    str3 = "_sid";
                    g6H0 = h0();
                    int iO3 = f0().o(str24, C1198v2.f7724d0) - 1;
                    C3247p.e(str24);
                    g6H0.g();
                    g6H0.i();
                    try {
                        g6H0.Z().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str24, str24, String.valueOf(iO3)});
                    } catch (SQLiteException e11) {
                        g6H0.f7124a.c().k().c(N2.p(str24), e11, "Error pruning currencies. appId");
                    }
                    String str320 = c11.f6773c;
                    try {
                        d().getClass();
                        z10 = z12;
                        w6Var = new w6(str24, str320, strConcat, System.currentTimeMillis(), Long.valueOf(jRound));
                        w6Var2 = w6Var;
                        if (!h0().e0(w6Var2)) {
                            c().k().d("Too many unique user properties are set. Ignoring user property. appId", N2.p(str24), c1178s6.o().c(w6Var2.f7807c), w6Var2.f7809e);
                            l0();
                            z6.A(c1109i6, str24, 9, null, null, 0);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        h0().Y();
                        throw th;
                    }
                } else {
                    long jLongValue2 = ((Long) obj).longValue();
                    String str210 = cB.f6773c;
                    try {
                        d().getClass();
                        str3 = "_sid";
                        str2 = str25;
                        z10 = z12;
                        c11 = cB;
                        w6Var = new w6(str24, str210, strConcat, System.currentTimeMillis(), Long.valueOf(jLongValue2 + jRound));
                        w6Var2 = w6Var;
                        if (!h0().e0(w6Var2)) {
                            c().k().d("Too many unique user properties are set. Ignoring user property. appId", N2.p(str24), c1178s6.o().c(w6Var2.f7807c), w6Var2.f7809e);
                            l0();
                            z6.A(c1109i6, str24, 9, null, null, 0);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        h0().Y();
                        throw th;
                    }
                }
            } else {
                c11 = cB;
                str2 = str25;
                str3 = "_sid";
                g6H0 = h0();
                int iO4 = f0().o(str24, C1198v2.f7724d0) - 1;
                C3247p.e(str24);
                g6H0.g();
                g6H0.i();
                g6H0.Z().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str24, str24, String.valueOf(iO4)});
                String str321 = c11.f6773c;
                d().getClass();
                z10 = z12;
                w6Var = new w6(str24, str321, strConcat, System.currentTimeMillis(), Long.valueOf(jRound));
                w6Var2 = w6Var;
                if (!h0().e0(w6Var2)) {
                    c().k().d("Too many unique user properties are set. Ignoring user property. appId", N2.p(str24), c1178s6.o().c(w6Var2.f7807c), w6Var2.f7809e);
                    l0();
                    z6.A(c1109i6, str24, 9, null, null, 0);
                }
            }
        } else {
            z13 = z13;
            j22 = j22;
            str28 = str28;
            c11 = cB;
            str2 = str25;
            str26 = str26;
            str3 = "_sid";
            z10 = z12;
            c1109i6 = c1109i6;
        }
        zL0 = z6.l0(str28);
        str4 = str28;
        zEquals = str2.equals(str4);
        l0();
        if (c1223z == null) {
            length = 0;
        } else {
            c1216y = new C1216y(c1223z);
            length = 0;
            while (c1216y.hasNext()) {
                try {
                    objT = c1223z.t((String) c1216y.f7828a.next());
                    if (objT instanceof Parcelable[]) {
                        length += (long) ((Parcelable[]) objT).length;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    h0().Y();
                    throw th;
                }
            }
        }
        str5 = str26;
        str6 = str24;
        try {
            b6N = h0().n(g(), str24, length + 1, true, zL0, false, zEquals, false, false);
            j10 = b6N.f17299b;
            f0();
            try {
                jIntValue = j10 - ((long) ((Integer) C1198v2.f7747l.a(null)).intValue());
                if (jIntValue <= 0) {
                    if (!zL0) {
                        str7 = e10.f6838a;
                        if (zEquals) {
                            long jMax6 = Math.max(0, Math.min(1000000, f0().o(str7, C1198v2.f7750m)));
                            j16 = b6N.f17301d;
                            j17 = j16 - jMax6;
                            if (j17 > 0) {
                                if (j17 == 1) {
                                    c().k().c(N2.p(str6), Long.valueOf(j16), "Too many error events logged. appId, count");
                                }
                                h0().X();
                            }
                        }
                        bundleY = c1223z.y();
                        l0().z(bundleY, c11.f6773c, "_o");
                        if (l0().O(str6, e10.f6830B)) {
                            l0().z(bundleY, 1L, "_dbg");
                            l0().z(bundleY, 1L, "_r");
                        }
                        if ("_s".equals(str4)) {
                            obj2 = w6VarF1.f7809e;
                            if (obj2 instanceof Long) {
                                l0().z(bundleY, obj2, str5);
                            }
                        }
                        com.google.android.gms.internal.measurement.G6 g6H11 = h0();
                        c1178s3 = g6H11.f7124a;
                        C3247p.e(str6);
                        g6H11.g();
                        g6H11.i();
                        str8 = "raw_events";
                        jDelete = g6H11.Z().delete(str8, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str6, String.valueOf(Math.max(0, Math.min(1000000, c1178s3.n().o(str6, C1198v2.f7760q))))});
                        if (jDelete > 0) {
                            c().l().c(N2.p(str6), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                        }
                        c1178s4 = this.f7517m;
                        str9 = str8;
                        c1202w = new C1202w(c1178s4, c11.f6773c, str6, c11.f6771a, c11.f6774d, c11.f6775e, 0L, bundleY);
                        com.google.android.gms.internal.measurement.G6 g6H12 = h0();
                        str10 = c1202w.f7790b;
                        c1209xA0 = g6H12.a0(str6, str10);
                        if (c1209xA0 == null) {
                            jM = h0().M(str6);
                            c1133mF0 = f0();
                            c1133mF0.getClass();
                            c1191u2 = C1198v2.f7733g0;
                            if (jM >= Math.max(Math.min(c1133mF0.o(str6, c1191u2), 2000), 500)) {
                            }
                            c1209xA = new C1209x(str6, str10, 0L, 0L, 0L, c1202w.f7792d, 0L, null, null, null, null);
                        } else {
                            c1202w = c1202w.a(c1178s4, c1209xA0.f7815f);
                            c1209xA = c1209xA0.a(c1202w.f7792d);
                        }
                        h0().G("events", c1209xA);
                        e().g();
                        m0();
                        String str3112 = c1202w.f7789a;
                        C3247p.e(str3112);
                        C3247p.b(str3112.equals(str7));
                        q8E0 = R8.e0();
                        q8E0.K();
                        q8E0.u();
                        if (!TextUtils.isEmpty(str7)) {
                            q8E0.A(str7);
                        }
                        str11 = e10.f6841d;
                        if (!TextUtils.isEmpty(str11)) {
                            q8E0.y(str11);
                        }
                        str12 = e10.f6840c;
                        if (!TextUtils.isEmpty(str12)) {
                            q8E0.B(str12);
                        }
                        str13 = e10.f6858u;
                        if (!TextUtils.isEmpty(str13)) {
                            q8E0.V(str13);
                        }
                        j11 = e10.f6847j;
                        if (j11 != -2147483648L) {
                            q8E0.P((int) j11);
                        }
                        j12 = e10.f6842e;
                        q8E0.C(j12);
                        if (TextUtils.isEmpty(str22)) {
                            str14 = str22;
                            q8E0.M(str14);
                        } else {
                            str14 = str22;
                        }
                        C3247p.h(str7);
                        C1945x6 c1945x6A5 = a(str7);
                        str15 = str13;
                        String str3113 = e10.f6856s;
                        q8E0.U(c1945x6A5.k(C1945x6.d(100, str3113)).g());
                        j13 = e10.f6843f;
                        if (j13 != 0) {
                            q8E0.G(j13);
                        }
                        j14 = e10.f6854q;
                        q8E0.T(j14);
                        f0();
                        q8E0.L(com.google.android.gms.internal.measurement.Y2.a());
                        c1945x6K = a(str7).k(C1945x6.d(100, str3113));
                        zzfgVar = zzfg.AD_STORAGE;
                        if (c1945x6K.j(zzfgVar)) {
                            j15 = j13;
                            str14 = str14;
                            str16 = "_r";
                        } else {
                            j15 = j13;
                            str14 = str14;
                            str16 = "_r";
                        }
                        c1178s4.r().i();
                        q8E0.v(Build.MODEL);
                        c1178s4.r().i();
                        String str3114 = Build.VERSION.RELEASE;
                        q8E0.m();
                        ((R8) q8E0.f17495b).x1(str3114);
                        q8E0.x((int) c1178s4.r().k());
                        q8E0.w(c1178s4.r().l());
                        q8E0.W(e10.f6860w);
                        if (c1178s4.g()) {
                            q8E0.z();
                            if (!TextUtils.isEmpty(null)) {
                                q8E0.m();
                                ((R8) q8E0.f17495b).b1(null);
                                throw null;
                            }
                        }
                        c1097h2N0 = h0().n0(str7);
                        if (c1097h2N0 == null) {
                            c1097h2N0 = new C1097h2(c1178s4, str7);
                            c1945x6 = c1945x6K;
                            c1097h2N0.J(p(c1945x6));
                            c1097h2N0.O(e10.f6848k);
                            c1097h2N0.L(str14);
                            if (c1945x6.j(zzfgVar)) {
                                c1097h2N0.M(this.f7513i.n(e10, c1945x6));
                            }
                            c1097h2N0.e(0L);
                            c1097h2N0.P(0L);
                            c1097h2N0.Q(0L);
                            c1097h2N0.S(str12);
                            c1097h2N0.U(j11);
                            c1097h2N0.V(str11);
                            c1097h2N0.W(j12);
                            c1097h2N0.a(j15);
                            c1097h2N0.d(z10);
                            c1097h2N0.c(j14);
                            if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
                                c1097h2N0.v(j22);
                                c1097h2N0.w(z13);
                                c1097h2N0.x(j21);
                            }
                            i10 = 0;
                            h0().m(c1097h2N0, false);
                        } else {
                            c1945x6 = c1945x6K;
                            i10 = 0;
                        }
                        if (c1945x6.j(zzfg.ANALYTICS_STORAGE)) {
                            String strI5 = c1097h2N0.I();
                            C3247p.h(strI5);
                            q8E0.F(strI5);
                        }
                        if (!TextUtils.isEmpty(c1097h2N0.N())) {
                            String strN5 = c1097h2N0.N();
                            C3247p.h(strN5);
                            q8E0.O(strN5);
                        }
                        listG0 = h0().g0(str7);
                        i11 = i10;
                        while (i11 < listG0.size()) {
                            C1627e9 c1627e9H5 = C1644f9.H();
                            String str3115 = ((w6) listG0.get(i11)).f7807c;
                            c1627e9H5.m();
                            ((C1644f9) c1627e9H5.f17495b).J(str3115);
                            long j27 = ((w6) listG0.get(i11)).f7808d;
                            c1627e9H5.m();
                            ((C1644f9) c1627e9H5.f17495b).I(j27);
                            k0().F(c1627e9H5, ((w6) listG0.get(i11)).f7809e);
                            q8E0.e0(c1627e9H5);
                            str18 = str3;
                            if (str18.equals(((w6) listG0.get(i11)).f7807c)) {
                                V6 v110 = c1097h2N0.f7329a.f7581g;
                                C1178s3.m(v110);
                                v110.g();
                                if (c1097h2N0.f7351w != 0) {
                                    t6VarK0 = k0();
                                    if (TextUtils.isEmpty(str15)) {
                                        str19 = str15;
                                        jR = 0;
                                    } else {
                                        str19 = str15;
                                        jR = t6VarK0.R(str19.getBytes(StandardCharsets.UTF_8));
                                    }
                                    V6 v111 = c1097h2N0.f7329a.f7581g;
                                    C1178s3.m(v111);
                                    v111.g();
                                    if (jR != c1097h2N0.f7351w) {
                                        q8E0.m();
                                        ((R8) q8E0.f17495b).j1();
                                    }
                                } else {
                                    str19 = str15;
                                }
                            } else {
                                str19 = str15;
                            }
                            i11++;
                            str3 = str18;
                            str15 = str19;
                        }
                        g6H1 = h0();
                        r10 = (R8) q8E0.p();
                        g6H1.g();
                        g6H1.i();
                        C3247p.e(r10.y());
                        byte[] bArrB9 = r10.b();
                        long jR6 = g6H1.f7088b.k0().R(bArrB9);
                        ContentValues contentValues6 = new ContentValues();
                        contentValues6.put(HiAnalyticsConstant.BI_KEY_APP_ID, r10.y());
                        contentValues6.put("metadata_fingerprint", Long.valueOf(jR6));
                        contentValues6.put("metadata", bArrB9);
                        g6H1.Z().insertWithOnConflict("raw_events_metadata", null, contentValues6, 4);
                        g6H2 = h0();
                        c1178s5 = g6H2.f7124a;
                        c1202w2 = c1202w;
                        c1216y2 = new C1216y(c1202w2.f7795g);
                        do {
                            if (!c1216y2.hasNext()) {
                                C1151o3 c1151o3G5 = g0();
                                String str3116 = c1202w2.f7789a;
                                zV = c1151o3G5.v(str3116, c1202w2.f7790b);
                                com.google.android.gms.internal.measurement.B6 b6N6 = h0().n(g(), str3116, 1L, false, false, false, false, false, false);
                                if (!zV) {
                                    i12 = i10;
                                    break;
                                } else {
                                    i12 = i10;
                                    break;
                                }
                            }
                        } while (!str16.equals((String) c1216y2.f7828a.next()));
                        g6H2.g();
                        g6H2.i();
                        str17 = c1202w2.f7789a;
                        C3247p.e(str17);
                        byte[] bArrB10 = g6H2.f7088b.k0().H(c1202w2).b();
                        contentValues = new ContentValues();
                        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str17);
                        contentValues.put(Constants.NAME, c1202w2.f7790b);
                        contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(c1202w2.f7792d));
                        contentValues.put("metadata_fingerprint", Long.valueOf(jR6));
                        contentValues.put("data", bArrB10);
                        contentValues.put("realtime", Integer.valueOf(i12));
                        contentValues.put("elapsed_time", Long.valueOf(c1202w2.f7793e));
                        if (g6H2.Z().insert(str9, null, contentValues) == -1) {
                            c1178s5.c().k().b(N2.p(str17), "Failed to insert raw event (got -1). appId");
                        } else {
                            this.f7520p = 0L;
                        }
                        h0().X();
                        h0().Y();
                        O();
                        c().o().b(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                        return;
                    }
                    f0();
                    long jIntValue4 = ((Integer) C1198v2.f7752n.a(null)).intValue();
                    j18 = b6N.f17298a;
                    j19 = j18 - jIntValue4;
                    if (j19 <= 0) {
                        str7 = e10.f6838a;
                        if (zEquals) {
                            long jMax7 = Math.max(0, Math.min(1000000, f0().o(str7, C1198v2.f7750m)));
                            j16 = b6N.f17301d;
                            j17 = j16 - jMax7;
                            if (j17 > 0) {
                                if (j17 == 1) {
                                    c().k().c(N2.p(str6), Long.valueOf(j16), "Too many error events logged. appId, count");
                                }
                                h0().X();
                            }
                        }
                        bundleY = c1223z.y();
                        l0().z(bundleY, c11.f6773c, "_o");
                        if (l0().O(str6, e10.f6830B)) {
                            l0().z(bundleY, 1L, "_dbg");
                            l0().z(bundleY, 1L, "_r");
                        }
                        if ("_s".equals(str4) && (w6VarF1 = h0().f0(str7, str5)) != null) {
                            obj2 = w6VarF1.f7809e;
                            if (obj2 instanceof Long) {
                                l0().z(bundleY, obj2, str5);
                            }
                        }
                        com.google.android.gms.internal.measurement.G6 g6H13 = h0();
                        c1178s3 = g6H13.f7124a;
                        C3247p.e(str6);
                        g6H13.g();
                        g6H13.i();
                        try {
                            str8 = "raw_events";
                            try {
                                jDelete = g6H13.Z().delete(str8, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str6, String.valueOf(Math.max(0, Math.min(1000000, c1178s3.n().o(str6, C1198v2.f7760q))))});
                            } catch (SQLiteException e12) {
                                e = e12;
                                c1178s3.c().k().c(N2.p(str6), e, "Error deleting over the limit events. appId");
                                jDelete = 0;
                            }
                        } catch (SQLiteException e13) {
                            e = e13;
                            str8 = "raw_events";
                        }
                        if (jDelete > 0) {
                            c().l().c(N2.p(str6), Long.valueOf(jDelete), "Data lost. Too many events stored on disk, deleted. appId");
                        }
                        try {
                            c1178s4 = this.f7517m;
                            str9 = str8;
                            c1202w = new C1202w(c1178s4, c11.f6773c, str6, c11.f6771a, c11.f6774d, c11.f6775e, 0L, bundleY);
                            com.google.android.gms.internal.measurement.G6 g6H14 = h0();
                            str10 = c1202w.f7790b;
                            c1209xA0 = g6H14.a0(str6, str10);
                            if (c1209xA0 == null) {
                                jM = h0().M(str6);
                                c1133mF0 = f0();
                                c1133mF0.getClass();
                                c1191u2 = C1198v2.f7733g0;
                                if (jM >= Math.max(Math.min(c1133mF0.o(str6, c1191u2), 2000), 500) || !zL0 || l0().u0(str10)) {
                                    c1209xA = new C1209x(str6, str10, 0L, 0L, 0L, c1202w.f7792d, 0L, null, null, null, null);
                                } else {
                                    L2 l2K = c().k();
                                    M2 m2P = N2.p(str6);
                                    String strA = c1178s4.o().a(str10);
                                    C1133m c1133mF2 = f0();
                                    c1133mF2.getClass();
                                    l2K.d("Too many event names used, ignoring event. appId, name, supported count", m2P, strA, Integer.valueOf(Math.max(Math.min(c1133mF2.o(str6, c1191u2), 2000), 500)));
                                    l0();
                                    z6.A(c1109i6, str6, 8, null, null, 0);
                                    if (zQ && f0().q(str6, C1198v2.f7711Y0)) {
                                        e().q(new Runnable() { // from class: S5.o6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                com.google.android.gms.internal.measurement.G6 g10 = this.f7481a.f7507c;
                                                p6.V(g10);
                                                g10.R(str6, "event_dropped_count", "event_cardinality_exceeded", 1L, 0L);
                                            }
                                        });
                                    }
                                }
                            } else {
                                c1202w = c1202w.a(c1178s4, c1209xA0.f7815f);
                                c1209xA = c1209xA0.a(c1202w.f7792d);
                            }
                            h0().G("events", c1209xA);
                            e().g();
                            m0();
                            String str3117 = c1202w.f7789a;
                            C3247p.e(str3117);
                            C3247p.b(str3117.equals(str7));
                            q8E0 = R8.e0();
                            q8E0.K();
                            q8E0.u();
                            if (!TextUtils.isEmpty(str7)) {
                                q8E0.A(str7);
                            }
                            str11 = e10.f6841d;
                            if (!TextUtils.isEmpty(str11)) {
                                q8E0.y(str11);
                            }
                            str12 = e10.f6840c;
                            if (!TextUtils.isEmpty(str12)) {
                                q8E0.B(str12);
                            }
                            str13 = e10.f6858u;
                            if (!TextUtils.isEmpty(str13)) {
                                q8E0.V(str13);
                            }
                            j11 = e10.f6847j;
                            if (j11 != -2147483648L) {
                                q8E0.P((int) j11);
                            }
                            j12 = e10.f6842e;
                            q8E0.C(j12);
                            if (TextUtils.isEmpty(str22)) {
                                str14 = str22;
                                q8E0.M(str14);
                            } else {
                                str14 = str22;
                            }
                            C3247p.h(str7);
                            C1945x6 c1945x6A6 = a(str7);
                            str15 = str13;
                            String str3118 = e10.f6856s;
                            q8E0.U(c1945x6A6.k(C1945x6.d(100, str3118)).g());
                            j13 = e10.f6843f;
                            if (j13 != 0) {
                                q8E0.G(j13);
                            }
                            j14 = e10.f6854q;
                            q8E0.T(j14);
                            f0();
                            q8E0.L(com.google.android.gms.internal.measurement.Y2.a());
                            c1945x6K = a(str7).k(C1945x6.d(100, str3118));
                            zzfgVar = zzfg.AD_STORAGE;
                            try {
                                try {
                                    try {
                                        if (c1945x6K.j(zzfgVar) || !(z11 = e10.f6851n)) {
                                            j15 = j13;
                                        } else {
                                            Pair pairL = this.f7513i.l(e10, c1945x6K);
                                            j15 = j13;
                                            if (!TextUtils.isEmpty((CharSequence) pairL.first) && z11) {
                                                q8E0.D((String) pairL.first);
                                                Object obj3 = pairL.second;
                                                if (obj3 != null) {
                                                    q8E0.E(((Boolean) obj3).booleanValue());
                                                }
                                                if (!c1202w.f7790b.equals("_fx") && !((String) pairL.first).equals("00000000-0000-0000-0000-000000000000") && (c1097h2N1 = h0().n0(str7)) != null) {
                                                    C1178s3 c1178s8 = c1097h2N1.f7329a;
                                                    V6 v20 = c1178s8.f7581g;
                                                    C1178s3.m(v20);
                                                    v20.g();
                                                    if (c1097h2N1.f7353y) {
                                                        c1202w = c1202w;
                                                        v(str7, false, null, null);
                                                        Bundle bundle3 = new Bundle();
                                                        V6 v21 = c1178s8.f7581g;
                                                        C1178s3.m(v21);
                                                        v21.g();
                                                        Long l9 = c1097h2N1.f7354z;
                                                        if (l9 != null) {
                                                            bundle3.putLong("_pfo", Math.max(0L, l9.longValue()));
                                                        }
                                                        V6 v22 = c1178s8.f7581g;
                                                        C1178s3.m(v22);
                                                        v22.g();
                                                        Long l10 = c1097h2N1.f7306A;
                                                        if (l10 != null) {
                                                            bundle3.putLong("_uwa", l10.longValue());
                                                        }
                                                        str16 = "_r";
                                                        bundle3.putLong(str16, 1L);
                                                        c1109i6.b(str7, "_fx", bundle3);
                                                    }
                                                    c1178s4.r().i();
                                                    q8E0.v(Build.MODEL);
                                                    c1178s4.r().i();
                                                    String str3119 = Build.VERSION.RELEASE;
                                                    q8E0.m();
                                                    ((R8) q8E0.f17495b).x1(str3119);
                                                    q8E0.x((int) c1178s4.r().k());
                                                    q8E0.w(c1178s4.r().l());
                                                    q8E0.W(e10.f6860w);
                                                    if (c1178s4.g()) {
                                                        q8E0.z();
                                                        if (!TextUtils.isEmpty(null)) {
                                                            q8E0.m();
                                                            ((R8) q8E0.f17495b).b1(null);
                                                            throw null;
                                                        }
                                                    }
                                                    c1097h2N0 = h0().n0(str7);
                                                    if (c1097h2N0 == null) {
                                                        c1097h2N0 = new C1097h2(c1178s4, str7);
                                                        c1945x6 = c1945x6K;
                                                        c1097h2N0.J(p(c1945x6));
                                                        c1097h2N0.O(e10.f6848k);
                                                        c1097h2N0.L(str14);
                                                        if (c1945x6.j(zzfgVar)) {
                                                            c1097h2N0.M(this.f7513i.n(e10, c1945x6));
                                                        }
                                                        c1097h2N0.e(0L);
                                                        c1097h2N0.P(0L);
                                                        c1097h2N0.Q(0L);
                                                        c1097h2N0.S(str12);
                                                        c1097h2N0.U(j11);
                                                        c1097h2N0.V(str11);
                                                        c1097h2N0.W(j12);
                                                        c1097h2N0.a(j15);
                                                        c1097h2N0.d(z10);
                                                        c1097h2N0.c(j14);
                                                        if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
                                                            c1097h2N0.v(j22);
                                                            c1097h2N0.w(z13);
                                                            c1097h2N0.x(j21);
                                                        }
                                                        i10 = 0;
                                                        h0().m(c1097h2N0, false);
                                                    } else {
                                                        c1945x6 = c1945x6K;
                                                        i10 = 0;
                                                    }
                                                    if (c1945x6.j(zzfg.ANALYTICS_STORAGE) && !TextUtils.isEmpty(c1097h2N0.I())) {
                                                        String strI6 = c1097h2N0.I();
                                                        C3247p.h(strI6);
                                                        q8E0.F(strI6);
                                                    }
                                                    if (!TextUtils.isEmpty(c1097h2N0.N())) {
                                                        String strN6 = c1097h2N0.N();
                                                        C3247p.h(strN6);
                                                        q8E0.O(strN6);
                                                    }
                                                    listG0 = h0().g0(str7);
                                                    i11 = i10;
                                                    while (i11 < listG0.size()) {
                                                        C1627e9 c1627e9H6 = C1644f9.H();
                                                        String str31110 = ((w6) listG0.get(i11)).f7807c;
                                                        c1627e9H6.m();
                                                        ((C1644f9) c1627e9H6.f17495b).J(str31110);
                                                        long j28 = ((w6) listG0.get(i11)).f7808d;
                                                        c1627e9H6.m();
                                                        ((C1644f9) c1627e9H6.f17495b).I(j28);
                                                        k0().F(c1627e9H6, ((w6) listG0.get(i11)).f7809e);
                                                        q8E0.e0(c1627e9H6);
                                                        str18 = str3;
                                                        if (str18.equals(((w6) listG0.get(i11)).f7807c)) {
                                                            V6 v112 = c1097h2N0.f7329a.f7581g;
                                                            C1178s3.m(v112);
                                                            v112.g();
                                                            if (c1097h2N0.f7351w != 0) {
                                                                t6VarK0 = k0();
                                                                if (TextUtils.isEmpty(str15)) {
                                                                    str19 = str15;
                                                                    jR = 0;
                                                                } else {
                                                                    str19 = str15;
                                                                    jR = t6VarK0.R(str19.getBytes(StandardCharsets.UTF_8));
                                                                }
                                                                V6 v113 = c1097h2N0.f7329a.f7581g;
                                                                C1178s3.m(v113);
                                                                v113.g();
                                                                if (jR != c1097h2N0.f7351w) {
                                                                    q8E0.m();
                                                                    ((R8) q8E0.f17495b).j1();
                                                                }
                                                            } else {
                                                                str19 = str15;
                                                            }
                                                        } else {
                                                            str19 = str15;
                                                        }
                                                        i11++;
                                                        str3 = str18;
                                                        str15 = str19;
                                                    }
                                                    g6H1 = h0();
                                                    r10 = (R8) q8E0.p();
                                                    g6H1.g();
                                                    g6H1.i();
                                                    C3247p.e(r10.y());
                                                    byte[] bArrB11 = r10.b();
                                                    long jR7 = g6H1.f7088b.k0().R(bArrB11);
                                                    ContentValues contentValues7 = new ContentValues();
                                                    contentValues7.put(HiAnalyticsConstant.BI_KEY_APP_ID, r10.y());
                                                    contentValues7.put("metadata_fingerprint", Long.valueOf(jR7));
                                                    contentValues7.put("metadata", bArrB11);
                                                    g6H1.Z().insertWithOnConflict("raw_events_metadata", null, contentValues7, 4);
                                                    g6H2 = h0();
                                                    c1178s5 = g6H2.f7124a;
                                                    c1202w2 = c1202w;
                                                    c1216y2 = new C1216y(c1202w2.f7795g);
                                                    do {
                                                        if (!c1216y2.hasNext()) {
                                                            C1151o3 c1151o3G6 = g0();
                                                            String str31111 = c1202w2.f7789a;
                                                            zV = c1151o3G6.v(str31111, c1202w2.f7790b);
                                                            com.google.android.gms.internal.measurement.B6 b6N7 = h0().n(g(), str31111, 1L, false, false, false, false, false, false);
                                                            if (!zV && b6N7.f17302e < f0().o(str31111, C1198v2.f7758p)) {
                                                                break;
                                                            }
                                                            i12 = i10;
                                                            break;
                                                        }
                                                    } while (!str16.equals((String) c1216y2.f7828a.next()));
                                                    g6H2.g();
                                                    g6H2.i();
                                                    str17 = c1202w2.f7789a;
                                                    C3247p.e(str17);
                                                    byte[] bArrB12 = g6H2.f7088b.k0().H(c1202w2).b();
                                                    contentValues = new ContentValues();
                                                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str17);
                                                    contentValues.put(Constants.NAME, c1202w2.f7790b);
                                                    contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(c1202w2.f7792d));
                                                    contentValues.put("metadata_fingerprint", Long.valueOf(jR7));
                                                    contentValues.put("data", bArrB12);
                                                    contentValues.put("realtime", Integer.valueOf(i12));
                                                    contentValues.put("elapsed_time", Long.valueOf(c1202w2.f7793e));
                                                    if (g6H2.Z().insert(str9, null, contentValues) == -1) {
                                                        c1178s5.c().k().b(N2.p(str17), "Failed to insert raw event (got -1). appId");
                                                    } else {
                                                        this.f7520p = 0L;
                                                    }
                                                    h0().X();
                                                    h0().Y();
                                                    O();
                                                    c().o().b(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                                                    return;
                                                }
                                            }
                                        }
                                        if (g6H2.Z().insert(str9, null, contentValues) == -1) {
                                            c1178s5.c().k().b(N2.p(str17), "Failed to insert raw event (got -1). appId");
                                        } else {
                                            this.f7520p = 0L;
                                        }
                                    } catch (SQLiteException e14) {
                                        c1178s5.c().k().c(N2.p(c1202w2.f7789a), e14, "Error storing raw event. appId");
                                    }
                                    g6H1.Z().insertWithOnConflict("raw_events_metadata", null, contentValues7, 4);
                                    g6H2 = h0();
                                    c1178s5 = g6H2.f7124a;
                                    c1202w2 = c1202w;
                                    c1216y2 = new C1216y(c1202w2.f7795g);
                                    do {
                                        if (!c1216y2.hasNext()) {
                                            C1151o3 c1151o3G7 = g0();
                                            String str31112 = c1202w2.f7789a;
                                            zV = c1151o3G7.v(str31112, c1202w2.f7790b);
                                            com.google.android.gms.internal.measurement.B6 b6N8 = h0().n(g(), str31112, 1L, false, false, false, false, false, false);
                                            if (!zV) {
                                                i12 = i10;
                                                break;
                                            } else {
                                                i12 = i10;
                                                break;
                                            }
                                        }
                                    } while (!str16.equals((String) c1216y2.f7828a.next()));
                                    g6H2.g();
                                    g6H2.i();
                                    str17 = c1202w2.f7789a;
                                    C3247p.e(str17);
                                    byte[] bArrB13 = g6H2.f7088b.k0().H(c1202w2).b();
                                    contentValues = new ContentValues();
                                    contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str17);
                                    contentValues.put(Constants.NAME, c1202w2.f7790b);
                                    contentValues.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, Long.valueOf(c1202w2.f7792d));
                                    contentValues.put("metadata_fingerprint", Long.valueOf(jR7));
                                    contentValues.put("data", bArrB13);
                                    contentValues.put("realtime", Integer.valueOf(i12));
                                    contentValues.put("elapsed_time", Long.valueOf(c1202w2.f7793e));
                                } catch (SQLiteException e15) {
                                    g6H1.f7124a.c().k().c(N2.p(r10.y()), e15, "Error storing raw event metadata. appId");
                                    throw e15;
                                }
                                g6H1 = h0();
                                r10 = (R8) q8E0.p();
                                g6H1.g();
                                g6H1.i();
                                C3247p.e(r10.y());
                                byte[] bArrB14 = r10.b();
                                long jR8 = g6H1.f7088b.k0().R(bArrB14);
                                ContentValues contentValues8 = new ContentValues();
                                contentValues8.put(HiAnalyticsConstant.BI_KEY_APP_ID, r10.y());
                                contentValues8.put("metadata_fingerprint", Long.valueOf(jR8));
                                contentValues8.put("metadata", bArrB14);
                            } catch (IOException e16) {
                                c().k().c(N2.p(q8E0.z()), e16, "Data loss. Failed to insert raw event metadata. appId");
                            }
                            str14 = str14;
                            str16 = "_r";
                            c1178s4.r().i();
                            q8E0.v(Build.MODEL);
                            c1178s4.r().i();
                            String str31113 = Build.VERSION.RELEASE;
                            q8E0.m();
                            ((R8) q8E0.f17495b).x1(str31113);
                            q8E0.x((int) c1178s4.r().k());
                            q8E0.w(c1178s4.r().l());
                            q8E0.W(e10.f6860w);
                            if (c1178s4.g()) {
                                q8E0.z();
                                if (!TextUtils.isEmpty(null)) {
                                    q8E0.m();
                                    ((R8) q8E0.f17495b).b1(null);
                                    throw null;
                                }
                            }
                            c1097h2N0 = h0().n0(str7);
                            if (c1097h2N0 == null) {
                                c1097h2N0 = new C1097h2(c1178s4, str7);
                                c1945x6 = c1945x6K;
                                c1097h2N0.J(p(c1945x6));
                                c1097h2N0.O(e10.f6848k);
                                c1097h2N0.L(str14);
                                if (c1945x6.j(zzfgVar)) {
                                    c1097h2N0.M(this.f7513i.n(e10, c1945x6));
                                }
                                c1097h2N0.e(0L);
                                c1097h2N0.P(0L);
                                c1097h2N0.Q(0L);
                                c1097h2N0.S(str12);
                                c1097h2N0.U(j11);
                                c1097h2N0.V(str11);
                                c1097h2N0.W(j12);
                                c1097h2N0.a(j15);
                                c1097h2N0.d(z10);
                                c1097h2N0.c(j14);
                                if (((Boolean) C1198v2.f7731f1.a(null)).booleanValue()) {
                                    c1097h2N0.v(j22);
                                    c1097h2N0.w(z13);
                                    c1097h2N0.x(j21);
                                }
                                i10 = 0;
                                h0().m(c1097h2N0, false);
                            } else {
                                c1945x6 = c1945x6K;
                                i10 = 0;
                            }
                            if (c1945x6.j(zzfg.ANALYTICS_STORAGE)) {
                                String strI7 = c1097h2N0.I();
                                C3247p.h(strI7);
                                q8E0.F(strI7);
                            }
                            if (!TextUtils.isEmpty(c1097h2N0.N())) {
                                String strN7 = c1097h2N0.N();
                                C3247p.h(strN7);
                                q8E0.O(strN7);
                            }
                            listG0 = h0().g0(str7);
                            i11 = i10;
                            while (i11 < listG0.size()) {
                                C1627e9 c1627e9H7 = C1644f9.H();
                                String str31114 = ((w6) listG0.get(i11)).f7807c;
                                c1627e9H7.m();
                                ((C1644f9) c1627e9H7.f17495b).J(str31114);
                                long j29 = ((w6) listG0.get(i11)).f7808d;
                                c1627e9H7.m();
                                ((C1644f9) c1627e9H7.f17495b).I(j29);
                                k0().F(c1627e9H7, ((w6) listG0.get(i11)).f7809e);
                                q8E0.e0(c1627e9H7);
                                str18 = str3;
                                if (str18.equals(((w6) listG0.get(i11)).f7807c)) {
                                    V6 v114 = c1097h2N0.f7329a.f7581g;
                                    C1178s3.m(v114);
                                    v114.g();
                                    if (c1097h2N0.f7351w != 0) {
                                        t6VarK0 = k0();
                                        if (TextUtils.isEmpty(str15)) {
                                            str19 = str15;
                                            jR = 0;
                                        } else {
                                            str19 = str15;
                                            jR = t6VarK0.R(str19.getBytes(StandardCharsets.UTF_8));
                                        }
                                        V6 v115 = c1097h2N0.f7329a.f7581g;
                                        C1178s3.m(v115);
                                        v115.g();
                                        if (jR != c1097h2N0.f7351w) {
                                            q8E0.m();
                                            ((R8) q8E0.f17495b).j1();
                                        }
                                    } else {
                                        str19 = str15;
                                    }
                                } else {
                                    str19 = str15;
                                }
                                i11++;
                                str3 = str18;
                                str15 = str19;
                            }
                            h0().X();
                            h0().Y();
                            O();
                            c().o().b(Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000), "Background event processing time, ms");
                            return;
                        } catch (Throwable th6) {
                            th = th6;
                            th = th;
                            h0().Y();
                            throw th;
                        }
                    }
                    if (j19 % 1000 == 1) {
                        c().k().c(N2.p(str6), Long.valueOf(j18), "Data loss. Too many public events logged. appId, count");
                    }
                    l0();
                    z6.A(c1109i6, str6, 16, "_ev", c11.f6771a, 0);
                    if (zQ && f0().q(str6, C1198v2.f7709X0)) {
                        h0().R(str6, "event_dropped_count", "quota_exceeded", 1L, 0L);
                    }
                    h0().X();
                    h0().Y();
                    return;
                }
                if (jIntValue % 1000 == 1) {
                    c().k().c(N2.p(str6), Long.valueOf(j10), "Data loss. Too many events logged. appId, count");
                }
                if (zQ && f0().q(str6, C1198v2.f7709X0)) {
                    h0().R(str6, "event_dropped_count", "quota_exceeded", 1L, 0L);
                }
                h0().X();
                h0().Y();
                return;
            } catch (Throwable th7) {
                th = th7;
                th = th;
                h0().Y();
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
        }
        h0().Y();
        throw th;
    }

    public final z6 l0() {
        C1178s3 c1178s3 = this.f7517m;
        C3247p.h(c1178s3);
        z6 z6Var = c1178s3.f7583i;
        C1178s3.k(z6Var);
        return z6Var;
    }

    public final void m(C1097h2 c1097h2, Q8 q10) {
        C1644f9 c1644f9;
        Dc.a.o(this);
        C1911v6 c1911v6C = C1911v6.c(((R8) q10.f17495b).L0());
        String strH = c1097h2.H();
        e().g();
        m0();
        C1945x6 c1945x6A = a(strH);
        zzfe zzfeVar = zzfe.UNINITIALIZED;
        EnumMap enumMap = c1945x6A.f18469a;
        zzfg zzfgVar = zzfg.AD_STORAGE;
        zzfe zzfeVar2 = (zzfe) enumMap.get(zzfgVar);
        if (zzfeVar2 == null) {
            zzfeVar2 = zzfe.UNINITIALIZED;
        }
        int iOrdinal = zzfeVar2.ordinal();
        int i10 = c1945x6A.f18470b;
        if (iOrdinal == 1) {
            c1911v6C.b(zzfgVar, zzfb.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            c1911v6C.a(zzfgVar, i10);
        } else {
            c1911v6C.b(zzfgVar, zzfb.FAILSAFE);
        }
        zzfg zzfgVar2 = zzfg.ANALYTICS_STORAGE;
        zzfe zzfeVar3 = (zzfe) enumMap.get(zzfgVar2);
        if (zzfeVar3 == null) {
            zzfeVar3 = zzfe.UNINITIALIZED;
        }
        int iOrdinal2 = zzfeVar3.ordinal();
        if (iOrdinal2 == 1) {
            c1911v6C.b(zzfgVar2, zzfb.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            c1911v6C.a(zzfgVar2, i10);
        } else {
            c1911v6C.b(zzfgVar2, zzfb.FAILSAFE);
        }
        String strH2 = c1097h2.H();
        e().g();
        m0();
        C1928w6 c1928w6R0 = r0(strH2, p0(strH2), a(strH2), c1911v6C);
        Boolean bool = c1928w6R0.f18444c;
        C3247p.h(bool);
        boolean zBooleanValue = bool.booleanValue();
        q10.m();
        ((R8) q10.f17495b).o1(zBooleanValue);
        String str = c1928w6R0.f18445d;
        if (!TextUtils.isEmpty(str)) {
            q10.m();
            ((R8) q10.f17495b).p1(str);
        }
        Dc.a.o(this);
        Iterator it = Collections.unmodifiableList(((R8) q10.f17495b).c2()).iterator();
        do {
            if (!it.hasNext()) {
                c1644f9 = null;
                break;
            }
            c1644f9 = (C1644f9) it.next();
        } while (!"_npa".equals(c1644f9.A()));
        if (c1644f9 != null) {
            zzfg zzfgVar3 = zzfg.AD_PERSONALIZATION;
            zzfb zzfbVar = (zzfb) c1911v6C.f18432a.get(zzfgVar3);
            if (zzfbVar == null) {
                zzfbVar = zzfb.UNSET;
            }
            if (zzfbVar == zzfb.UNSET) {
                com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
                V(g10);
                w6 w6VarF0 = g10.f0(c1097h2.H(), "_npa");
                if (w6VarF0 != null) {
                    String str2 = w6VarF0.f7806b;
                    if ("tcf".equals(str2)) {
                        c1911v6C.b(zzfgVar3, zzfb.TCF);
                    } else if ("app".equals(str2)) {
                        c1911v6C.b(zzfgVar3, zzfb.API);
                    } else {
                        c1911v6C.b(zzfgVar3, zzfb.MANIFEST);
                    }
                } else {
                    Boolean boolA = c1097h2.A();
                    if (boolA == null || ((boolA.booleanValue() && c1644f9.E() != 1) || !(boolA.booleanValue() || c1644f9.E() == 0))) {
                        c1911v6C.b(zzfgVar3, zzfb.API);
                    } else {
                        c1911v6C.b(zzfgVar3, zzfb.MANIFEST);
                    }
                }
            }
        } else {
            int iE = E(c1097h2.H(), c1911v6C);
            C1627e9 c1627e9H = C1644f9.H();
            c1627e9H.m();
            ((C1644f9) c1627e9H.f17495b).J("_npa");
            d().getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1627e9H.m();
            ((C1644f9) c1627e9H.f17495b).I(jCurrentTimeMillis);
            c1627e9H.m();
            ((C1644f9) c1627e9H.f17495b).M(iE);
            C1644f9 c1644f10 = (C1644f9) c1627e9H.p();
            q10.m();
            ((R8) q10.f17495b).n0(c1644f10);
            c().f7003n.c("non_personalized_ads(_npa)", Integer.valueOf(iE), "Setting user property");
        }
        String string = c1911v6C.toString();
        q10.m();
        ((R8) q10.f17495b).n1(string);
        String strH3 = c1097h2.H();
        C1151o3 c1151o3 = this.f7505a;
        c1151o3.g();
        c1151o3.m(strH3);
        V7 v7X = c1151o3.x(strH3);
        int i11 = 0;
        boolean z10 = v7X == null || !v7X.B() || v7X.C();
        List listX = q10.X();
        for (int i12 = 0; i12 < listX.size(); i12++) {
            if ("_tcf".equals(((F8) listX.get(i12)).E())) {
                E8 e10 = (E8) ((F8) listX.get(i12)).p();
                List listS = e10.s();
                for (int i13 = 0; i13 < listS.size(); i13++) {
                    if ("_tcfd".equals(((J8) listS.get(i13)).z())) {
                        String strB = ((J8) listS.get(i13)).B();
                        if (z10 && strB.length() > 4) {
                            char[] charArray = strB.toCharArray();
                            for (int i14 = 1; i14 < 64; i14++) {
                                if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i14)) {
                                    i11 = i14;
                                    break;
                                }
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(1 | i11);
                            strB = String.valueOf(charArray);
                        }
                        I8 i8K = J8.K();
                        i8K.s("_tcfd");
                        i8K.t(strB);
                        e10.m();
                        ((F8) e10.f17495b).Q(i13, (J8) i8K.p());
                        break;
                    }
                }
                q10.b0(i12, e10);
                return;
            }
        }
    }

    public final void m0() {
        if (!this.f7518n.get()) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final void n(C1097h2 c1097h2, Q8 q10) {
        Serializable serializableB;
        e().g();
        m0();
        C1795o8 c1795o8E0 = C1812p8.e0();
        C1178s3 c1178s3 = c1097h2.f7329a;
        V6 v10 = c1178s3.f7581g;
        C1178s3.m(v10);
        v10.g();
        byte[] bArr = c1097h2.f7313H;
        if (bArr != null) {
            try {
                c1795o8E0 = (C1795o8) t6.T(c1795o8E0, bArr);
            } catch (C1603d2 unused) {
                c().f6998i.b(N2.p(c1097h2.H()), "Failed to parse locally stored ad campaign info. appId");
            }
        }
        Iterator it = q10.X().iterator();
        while (it.hasNext()) {
            F8 f10 = (F8) it.next();
            if (f10.E().equals("_cmp")) {
                Serializable serializableW = t6.w(f10, "gclid");
                if (serializableW == null) {
                    serializableW = "";
                }
                String str = (String) serializableW;
                Serializable serializableW2 = t6.w(f10, "gbraid");
                if (serializableW2 == null) {
                    serializableW2 = "";
                }
                String str2 = (String) serializableW2;
                Serializable serializableW3 = t6.w(f10, "gad_source");
                if (serializableW3 == null) {
                    serializableW3 = "";
                }
                String str3 = (String) serializableW3;
                Serializable serializableW4 = t6.w(f10, "deep_link_url");
                String str4 = (String) (serializableW4 != null ? serializableW4 : "");
                String[] strArrSplit = ((String) C1198v2.f7693P0.a(null)).split(",");
                k0();
                HashMap map = new HashMap();
                for (J8 j10 : f10.B()) {
                    Iterator it2 = it;
                    if (Arrays.asList(strArrSplit).contains(j10.z()) && (serializableB = t6.B(j10)) != null) {
                        map.put(j10.z(), serializableB);
                    }
                    it = it2;
                }
                Iterator it3 = it;
                if (!map.isEmpty()) {
                    Serializable serializableW5 = t6.w(f10, "click_timestamp");
                    long jLongValue = ((Long) (serializableW5 != null ? serializableW5 : 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = f10.G();
                    }
                    long j11 = jLongValue;
                    J8 j8U = t6.u(f10, "_cis");
                    if ("referrer API v2".equals(j8U == null ? null : t6.B(j8U))) {
                        if (j11 > ((C1812p8) c1795o8E0.f17495b).b0()) {
                            if (str.isEmpty()) {
                                c1795o8E0.m();
                                ((C1812p8) c1795o8E0.f17495b).B();
                            } else {
                                c1795o8E0.m();
                                ((C1812p8) c1795o8E0.f17495b).A(str);
                            }
                            if (str2.isEmpty()) {
                                c1795o8E0.m();
                                ((C1812p8) c1795o8E0.f17495b).D();
                            } else {
                                c1795o8E0.m();
                                ((C1812p8) c1795o8E0.f17495b).C(str2);
                            }
                            if (str3.isEmpty()) {
                                c1795o8E0.m();
                                ((C1812p8) c1795o8E0.f17495b).F();
                            } else {
                                c1795o8E0.m();
                                ((C1812p8) c1795o8E0.f17495b).E(str3);
                            }
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).G(j11);
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).I().clear();
                            HashMap mapF = F(f10);
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).I().putAll(mapF);
                        }
                    } else if (j11 > ((C1812p8) c1795o8E0.f17495b).T()) {
                        if (str.isEmpty()) {
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).h0();
                        } else {
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).g0(str);
                        }
                        if (str2.isEmpty()) {
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).j0();
                        } else {
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).i0(str2);
                        }
                        if (str3.isEmpty()) {
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).y();
                        } else {
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).k0(str3);
                        }
                        if (str4.isEmpty()) {
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).K();
                        } else {
                            c1795o8E0.m();
                            ((C1812p8) c1795o8E0.f17495b).J(str4);
                        }
                        c1795o8E0.m();
                        ((C1812p8) c1795o8E0.f17495b).z(j11);
                        c1795o8E0.m();
                        ((C1812p8) c1795o8E0.f17495b).H().clear();
                        HashMap mapF2 = F(f10);
                        c1795o8E0.m();
                        ((C1812p8) c1795o8E0.f17495b).H().putAll(mapF2);
                    }
                }
                it = it3;
            }
        }
        if (!((C1812p8) c1795o8E0.p()).equals(C1812p8.f0())) {
            C1812p8 c1812p8 = (C1812p8) c1795o8E0.p();
            q10.m();
            ((R8) q10.f17495b).r1(c1812p8);
        }
        byte[] bArrB = ((C1812p8) c1795o8E0.p()).b();
        V6 v11 = c1178s3.f7581g;
        C1178s3.m(v11);
        v11.g();
        c1097h2.f7326U |= c1097h2.f7313H != bArrB;
        c1097h2.f7313H = bArrB;
        if (c1097h2.o()) {
            com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
            V(g10);
            g10.m(c1097h2, false);
        }
        for (int i10 = 0; i10 < q10.Y(); i10++) {
            F8 f8Z = q10.Z(i10);
            if ("_cmp".equals(f8Z.E())) {
                E8 e10 = (E8) f8Z.p();
                List listS = e10.s();
                for (int i11 = 0; i11 < listS.size(); i11++) {
                    if ("deep_link_url".equals(((J8) listS.get(i11)).z())) {
                        e10.x(i11);
                        q10.b0(i10, e10);
                        break;
                    }
                }
            }
        }
        if (f0().q(null, C1198v2.f7691O0)) {
            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
            V(g11);
            g11.d0(c1097h2.H(), "_lgclid");
        }
    }

    public final void n0(E6 e10) {
        Dc.a.o(this);
        String str = e10.f6838a;
        C3247p.e(str);
        C1945x6 c1945x6D = C1945x6.d(e10.f6861x, e10.f6856s);
        a(str);
        c().f7003n.c(str, c1945x6D, "Setting storage consent for package");
        e().g();
        m0();
        this.f7496C.put(str, c1945x6D);
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        g10.Q(str, c1945x6D);
    }

    public final void o(Q8 q10, String str) {
        Dc.a.o(this);
        C1151o3 c1151o3 = this.f7505a;
        V(c1151o3);
        c1151o3.g();
        c1151o3.m(str);
        List list = (List) c1151o3.f7469h.get(str);
        if (list != null) {
            q10.m();
            ((R8) q10.f17495b).e1(list);
        }
    }

    public final void o0(E6 e10) {
        Dc.a.o(this);
        String str = e10.f6838a;
        C3247p.e(str);
        C1928w6 c1928w6C = C1928w6.c(e10.f6862y);
        c().f7003n.c(str, c1928w6C, "Setting DMA consent for package");
        e().g();
        m0();
        zzfe zzfeVarB = C1928w6.d(100, q0(str)).b();
        this.f7497D.put(str, c1928w6C);
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C3247p.h(str);
        C3247p.h(c1928w6C);
        g10.g();
        g10.i();
        C1945x6 c1945x6P = g10.P(str);
        C1945x6 c1945x6 = C1945x6.f18467c;
        if (c1945x6P == c1945x6) {
            g10.Q(str, c1945x6);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        contentValues.put("dma_consent_settings", c1928w6C.f18443b);
        g10.E(contentValues);
        zzfe zzfeVarB2 = C1928w6.d(100, q0(str)).b();
        Dc.a.o(this);
        zzfe zzfeVar = zzfe.DENIED;
        boolean z10 = zzfeVarB == zzfeVar && zzfeVarB2 == zzfe.GRANTED;
        boolean z11 = zzfeVarB == zzfe.GRANTED && zzfeVarB2 == zzfeVar;
        if (z10 || z11) {
            c().f7003n.b(str, "Generated _dcu event for");
            Bundle bundle = new Bundle();
            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
            V(g11);
            if (g11.n(g(), str, 1L, false, false, false, false, false, false).f17303f < f0().o(str, C1198v2.f7769u0)) {
                bundle.putLong("_r", 1L);
                com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                V(g12);
                c().f7003n.c(str, Long.valueOf(g12.n(g(), str, 1L, false, false, false, false, false, true).f17303f), "_dcu realtime event count");
            }
            this.f7504K.b(str, "_dcu", bundle);
        }
    }

    public final String p(C1945x6 c1945x6) {
        if (!c1945x6.j(zzfg.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        l0().k0().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    public final C1928w6 p0(String str) {
        Dc.a.o(this);
        HashMap map = this.f7497D;
        C1928w6 c1928w6 = (C1928w6) map.get(str);
        if (c1928w6 != null) {
            return c1928w6;
        }
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C3247p.h(str);
        g10.g();
        g10.i();
        C1928w6 c1928w6C = C1928w6.c(g10.D("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}));
        map.put(str, c1928w6C);
        return c1928w6C;
    }

    public final void q(ArrayList arrayList) {
        C3247p.b(!arrayList.isEmpty());
        if (this.f7530z != null) {
            c().f6995f.a("Set uploading progress before finishing the previous upload");
        } else {
            this.f7530z = new ArrayList(arrayList);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    public final Bundle q0(String str) {
        Dc.a.o(this);
        C1151o3 c1151o3 = this.f7505a;
        V(c1151o3);
        if (c1151o3.x(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        C1945x6 c1945x6A = a(str);
        Bundle bundle2 = new Bundle();
        Iterator it = c1945x6A.f18469a.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            int iOrdinal = ((zzfe) entry.getValue()).ordinal();
            String str2 = iOrdinal != 2 ? iOrdinal != 3 ? null : "granted" : "denied";
            if (str2 != null) {
                bundle2.putString(((zzfg) entry.getKey()).zze, str2);
            }
        }
        bundle.putAll(bundle2);
        C1928w6 c1928w6R0 = r0(str, p0(str), c1945x6A, new C1911v6());
        Bundle bundle3 = new Bundle();
        for (Map.Entry entry2 : c1928w6R0.f18446e.entrySet()) {
            int iOrdinal2 = ((zzfe) entry2.getValue()).ordinal();
            String str3 = iOrdinal2 != 2 ? iOrdinal2 != 3 ? null : "granted" : "denied";
            if (str3 != null) {
                bundle3.putString(((zzfg) entry2.getKey()).zze, str3);
            }
        }
        Boolean bool = c1928w6R0.f18444c;
        if (bool != null) {
            bundle3.putString("is_dma_region", bool.toString());
        }
        String str4 = c1928w6R0.f18445d;
        if (str4 != null) {
            bundle3.putString("cps_display_str", str4);
        }
        bundle.putAll(bundle3);
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        w6 w6VarF0 = g10.f0(str, "_npa");
        bundle.putString("ad_personalization", 1 != (w6VarF0 != null ? w6VarF0.f7809e.equals(1L) : E(str, new C1911v6())) ? "granted" : "denied");
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x019e A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0007, B:5:0x0014, B:8:0x0024, B:10:0x002a, B:11:0x0037, B:13:0x003f, B:14:0x0044, B:19:0x0053, B:20:0x0060, B:22:0x006b, B:23:0x007b, B:25:0x00a5, B:27:0x00ab, B:28:0x00ae, B:30:0x00c4, B:31:0x00d9, B:33:0x00ea, B:35:0x00f0, B:38:0x0105, B:48:0x0122, B:50:0x0127, B:51:0x012a, B:52:0x012b, B:53:0x0130, B:58:0x0173, B:74:0x0198, B:76:0x019e, B:78:0x01a9, B:82:0x01b4, B:83:0x01b7, B:36:0x00f5, B:40:0x0109, B:45:0x0111), top: B:86:0x0007, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a9 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0007, B:5:0x0014, B:8:0x0024, B:10:0x002a, B:11:0x0037, B:13:0x003f, B:14:0x0044, B:19:0x0053, B:20:0x0060, B:22:0x006b, B:23:0x007b, B:25:0x00a5, B:27:0x00ab, B:28:0x00ae, B:30:0x00c4, B:31:0x00d9, B:33:0x00ea, B:35:0x00f0, B:38:0x0105, B:48:0x0122, B:50:0x0127, B:51:0x012a, B:52:0x012b, B:53:0x0130, B:58:0x0173, B:74:0x0198, B:76:0x019e, B:78:0x01a9, B:82:0x01b4, B:83:0x01b7, B:36:0x00f5, B:40:0x0109, B:45:0x0111), top: B:86:0x0007, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b4 A[Catch: all -> 0x0021, TRY_ENTER, TryCatch #0 {all -> 0x0021, blocks: (B:3:0x0007, B:5:0x0014, B:8:0x0024, B:10:0x002a, B:11:0x0037, B:13:0x003f, B:14:0x0044, B:19:0x0053, B:20:0x0060, B:22:0x006b, B:23:0x007b, B:25:0x00a5, B:27:0x00ab, B:28:0x00ae, B:30:0x00c4, B:31:0x00d9, B:33:0x00ea, B:35:0x00f0, B:38:0x0105, B:48:0x0122, B:50:0x0127, B:51:0x012a, B:52:0x012b, B:53:0x0130, B:58:0x0173, B:74:0x0198, B:76:0x019e, B:78:0x01a9, B:82:0x01b4, B:83:0x01b7, B:36:0x00f5, B:40:0x0109, B:45:0x0111), top: B:86:0x0007, inners: #6 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void r() {
        SQLiteException e10;
        Cursor cursorRawQuery;
        C1097h2 c1097h2N0;
        Dc.a.o(this);
        boolean z10 = true;
        this.f7527w = true;
        try {
            C1178s3 c1178s3 = this.f7517m;
            c1178s3.getClass();
            Boolean bool = c1178s3.q().f6901e;
            if (bool == null) {
                c().f6998i.a("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                c().f6995f.a("Upload called in the client side when service should be used");
            } else if (this.f7520p > 0) {
                O();
            } else {
                e().g();
                if (this.f7530z == null) {
                    z10 = false;
                }
                if (z10) {
                    c().f7003n.a("Uploading requested multiple times");
                } else {
                    S2 s10 = this.f7506b;
                    V(s10);
                    if (s10.l()) {
                        d().getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Cursor cursor = null;
                        cursorRawQuery = null;
                        Cursor cursorRawQuery2 = null;
                        string = null;
                        string = null;
                        String string = null;
                        int iO = f0().o(null, C1198v2.f7763r0);
                        f0();
                        long jLongValue = jCurrentTimeMillis - ((Long) C1198v2.f7726e.a(null)).longValue();
                        for (int i10 = 0; i10 < iO && H(jLongValue, null); i10++) {
                        }
                        e().g();
                        G();
                        long jA = this.f7513i.f6961h.a();
                        if (jA != 0) {
                            c().f7002m.b(Long.valueOf(Math.abs(jCurrentTimeMillis - jA)), "Uploading events. Elapsed time since last upload attempt (ms)");
                        }
                        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
                        V(g10);
                        String strT = g10.t();
                        long j10 = -1;
                        if (TextUtils.isEmpty(strT)) {
                            this.f7495B = -1L;
                            com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                            V(g11);
                            f0();
                            long jLongValue2 = jCurrentTimeMillis - ((Long) C1198v2.f7726e.a(null)).longValue();
                            g11.g();
                            g11.i();
                            try {
                                cursorRawQuery = g11.Z().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jLongValue2)});
                                try {
                                    try {
                                        if (cursorRawQuery.moveToFirst()) {
                                            string = cursorRawQuery.getString(0);
                                        } else {
                                            N2 n10 = g11.f7124a.f7580f;
                                            C1178s3.m(n10);
                                            n10.f7003n.a("No expired configs for apps with pending events");
                                        }
                                    } catch (SQLiteException e11) {
                                        e10 = e11;
                                        N2 n11 = g11.f7124a.f7580f;
                                        C1178s3.m(n11);
                                        n11.f6995f.b(e10, "Error selecting expired configs");
                                        if (cursorRawQuery != null) {
                                        }
                                        if (!TextUtils.isEmpty(string)) {
                                            com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                                            V(g12);
                                            c1097h2N0 = g12.n0(string);
                                            if (c1097h2N0 != null) {
                                                z(c1097h2N0);
                                            }
                                        }
                                        this.f7527w = false;
                                        P();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    cursor = cursorRawQuery;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e12) {
                                e10 = e12;
                                cursorRawQuery = null;
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursor != null) {
                                    cursor.close();
                                }
                                throw th;
                            }
                            cursorRawQuery.close();
                            if (!TextUtils.isEmpty(string)) {
                                com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
                                V(g13);
                                c1097h2N0 = g13.n0(string);
                                if (c1097h2N0 != null) {
                                    z(c1097h2N0);
                                }
                            }
                        } else {
                            if (this.f7495B == -1) {
                                com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
                                V(g14);
                                try {
                                    try {
                                        cursorRawQuery2 = g14.Z().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                        if (cursorRawQuery2.moveToFirst()) {
                                            j10 = cursorRawQuery2.getLong(0);
                                        }
                                    } catch (SQLiteException e13) {
                                        N2 n12 = g14.f7124a.f7580f;
                                        C1178s3.m(n12);
                                        n12.f6995f.b(e13, "Error querying raw events");
                                        if (cursorRawQuery2 != null) {
                                        }
                                        this.f7495B = j10;
                                        s(jCurrentTimeMillis, strT);
                                        this.f7527w = false;
                                        P();
                                    }
                                    cursorRawQuery2.close();
                                    this.f7495B = j10;
                                } catch (Throwable th3) {
                                    if (cursorRawQuery2 != null) {
                                        cursorRawQuery2.close();
                                    }
                                    throw th3;
                                }
                            }
                            s(jCurrentTimeMillis, strT);
                        }
                    } else {
                        c().f7003n.a("Network not connected, ignoring upload request");
                        O();
                    }
                }
            }
            this.f7527w = false;
            P();
        } catch (Throwable th4) {
            this.f7527w = false;
            P();
            throw th4;
        }
    }

    public final C1928w6 r0(String str, C1928w6 c1928w6, C1945x6 c1945x6, C1911v6 c1911v6) {
        zzfe zzfeVar;
        zzfg zzfgVarR;
        zzfg zzfgVar;
        C1151o3 c1151o3 = this.f7505a;
        V(c1151o3);
        int i10 = 90;
        if (c1151o3.x(str) == null) {
            if (c1928w6.b() == zzfe.DENIED) {
                zzfg zzfgVar2 = zzfg.AD_USER_DATA;
                i10 = c1928w6.f18442a;
                c1911v6.a(zzfgVar2, i10);
            } else {
                c1911v6.b(zzfg.AD_USER_DATA, zzfb.FAILSAFE);
            }
            return new C1928w6(Boolean.FALSE, i10, Boolean.TRUE, "-");
        }
        zzfe zzfeVarB = c1928w6.b();
        zzfe zzfeVar2 = zzfe.GRANTED;
        if (zzfeVarB == zzfeVar2 || zzfeVarB == (zzfeVar = zzfe.DENIED)) {
            zzfg zzfgVar3 = zzfg.AD_USER_DATA;
            i10 = c1928w6.f18442a;
            c1911v6.a(zzfgVar3, i10);
        } else if (zzfeVarB != zzfe.POLICY || (zzfeVarB = c1151o3.l(str, (zzfgVar = zzfg.AD_USER_DATA))) == zzfe.UNINITIALIZED) {
            zzfg zzfgVar4 = zzfg.AD_USER_DATA;
            c1151o3.g();
            c1151o3.m(str);
            V7 v7X = c1151o3.x(str);
            if (v7X != null) {
                Iterator it = v7X.z().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zzfgVarR = null;
                        break;
                    }
                    P7 p10 = (P7) it.next();
                    if (zzfgVar4 == C1151o3.r(p10.z())) {
                        zzfgVarR = C1151o3.r(p10.A());
                        break;
                    }
                }
            } else {
                zzfgVarR = null;
                break;
            }
            EnumMap enumMap = c1945x6.f18469a;
            zzfg zzfgVar5 = zzfg.AD_STORAGE;
            zzfe zzfeVar3 = (zzfe) enumMap.get(zzfgVar5);
            if (zzfeVar3 == null) {
                zzfeVar3 = zzfe.UNINITIALIZED;
            }
            boolean z10 = zzfeVar3 == zzfeVar2 || zzfeVar3 == zzfeVar;
            if (zzfgVarR == zzfgVar5 && z10) {
                c1911v6.b(zzfgVar4, zzfb.REMOTE_DELEGATION);
                zzfeVarB = zzfeVar3;
            } else {
                c1911v6.b(zzfgVar4, zzfb.REMOTE_DEFAULT);
                zzfeVarB = true != c1151o3.w(str, zzfgVar4) ? zzfeVar : zzfeVar2;
            }
        } else {
            c1911v6.b(zzfgVar, zzfb.REMOTE_ENFORCED_DEFAULT);
        }
        c1151o3.g();
        c1151o3.m(str);
        V7 v7X2 = c1151o3.x(str);
        boolean z11 = v7X2 == null || !v7X2.B() || v7X2.C();
        V(c1151o3);
        c1151o3.g();
        c1151o3.m(str);
        TreeSet treeSet = new TreeSet();
        V7 v7X3 = c1151o3.x(str);
        if (v7X3 != null) {
            Iterator it2 = v7X3.A().iterator();
            while (it2.hasNext()) {
                treeSet.add(((T7) it2.next()).y());
            }
        }
        if (zzfeVarB == zzfe.DENIED || treeSet.isEmpty()) {
            return new C1928w6(Boolean.FALSE, i10, Boolean.valueOf(z11), "-");
        }
        return new C1928w6(Boolean.TRUE, i10, Boolean.valueOf(z11), z11 ? TextUtils.join("", treeSet) : "");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020a  */
    /* JADX WARN: Code duplicated, block: B:102:0x0216  */
    /* JADX WARN: Code duplicated, block: B:104:0x0222  */
    /* JADX WARN: Code duplicated, block: B:106:0x022d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0245  */
    /* JADX WARN: Code duplicated, block: B:113:0x024f  */
    /* JADX WARN: Code duplicated, block: B:118:0x026b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0272  */
    /* JADX WARN: Code duplicated, block: B:124:0x0287  */
    /* JADX WARN: Code duplicated, block: B:130:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:133:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:137:0x0302  */
    /* JADX WARN: Code duplicated, block: B:139:0x0357  */
    /* JADX WARN: Code duplicated, block: B:141:0x0365  */
    /* JADX WARN: Code duplicated, block: B:144:0x037c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0392  */
    /* JADX WARN: Code duplicated, block: B:149:0x03af  */
    /* JADX WARN: Code duplicated, block: B:150:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:153:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:155:0x03df  */
    /* JADX WARN: Code duplicated, block: B:158:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:162:0x0408  */
    /* JADX WARN: Code duplicated, block: B:172:0x044a  */
    /* JADX WARN: Code duplicated, block: B:175:0x045a  */
    /* JADX WARN: Code duplicated, block: B:182:0x048a  */
    /* JADX WARN: Code duplicated, block: B:186:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:202:0x052f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0540  */
    /* JADX WARN: Code duplicated, block: B:209:0x055a  */
    /* JADX WARN: Code duplicated, block: B:211:0x0566  */
    /* JADX WARN: Code duplicated, block: B:214:0x057e  */
    /* JADX WARN: Code duplicated, block: B:218:0x058b  */
    /* JADX WARN: Code duplicated, block: B:221:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:225:0x05be  */
    /* JADX WARN: Code duplicated, block: B:229:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:232:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:237:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:239:0x0611  */
    /* JADX WARN: Code duplicated, block: B:242:0x061f  */
    /* JADX WARN: Code duplicated, block: B:243:0x0622  */
    /* JADX WARN: Code duplicated, block: B:245:0x062e  */
    /* JADX WARN: Code duplicated, block: B:248:0x0651  */
    /* JADX WARN: Code duplicated, block: B:253:0x0687  */
    /* JADX WARN: Code duplicated, block: B:255:0x069c  */
    /* JADX WARN: Code duplicated, block: B:257:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:258:0x06af  */
    /* JADX WARN: Code duplicated, block: B:261:0x06b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:263:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:264:0x06c0 A[PHI: r6
      0x06c0: PHI (r6v10 boolean) = (r6v9 boolean), (r6v27 boolean) binds: [B:260:0x06b2, B:262:0x06b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:267:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:273:0x0704  */
    /* JADX WARN: Code duplicated, block: B:274:0x0711  */
    /* JADX WARN: Code duplicated, block: B:277:0x072a  */
    /* JADX WARN: Code duplicated, block: B:281:0x0747 A[LOOP:6: B:279:0x0741->B:281:0x0747, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:284:0x0787  */
    /* JADX WARN: Code duplicated, block: B:285:0x078a  */
    /* JADX WARN: Code duplicated, block: B:288:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:291:0x07dc A[LOOP:7: B:289:0x07d6->B:291:0x07dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:294:0x0838  */
    /* JADX WARN: Code duplicated, block: B:296:0x0887  */
    /* JADX WARN: Code duplicated, block: B:297:0x088a  */
    /* JADX WARN: Code duplicated, block: B:299:0x0895  */
    /* JADX WARN: Code duplicated, block: B:301:0x08a4  */
    /* JADX WARN: Code duplicated, block: B:302:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:305:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:307:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:310:0x08c9 A[LOOP:8: B:308:0x08c3->B:310:0x08c9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:313:0x0921  */
    /* JADX WARN: Code duplicated, block: B:315:0x0941  */
    /* JADX WARN: Code duplicated, block: B:316:0x0945  */
    /* JADX WARN: Code duplicated, block: B:318:0x0955  */
    /* JADX WARN: Code duplicated, block: B:320:0x0961  */
    /* JADX WARN: Code duplicated, block: B:323:0x096f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:324:0x0970  */
    /* JADX WARN: Code duplicated, block: B:326:0x097f  */
    /* JADX WARN: Code duplicated, block: B:327:0x0987  */
    /* JADX WARN: Code duplicated, block: B:330:0x099f  */
    /* JADX WARN: Code duplicated, block: B:337:0x09c8  */
    /* JADX WARN: Code duplicated, block: B:344:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:359:0x0268 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:? A[LOOP:0: B:111:0x0249->B:361:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x0297 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x067a A[EDGE_INSN: B:366:0x067a->B:251:0x067a BREAK  A[LOOP:2: B:135:0x02fa->B:250:0x066b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x05f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x05ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x05b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x09d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:379:0x09c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x06e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:0x06e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:? A[LOOP:5: B:265:0x06ce->B:383:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r27v0, types: [S5.p6] */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.database.Cursor] */
    public final void s(long j10, String str) throws Throwable {
        ?? r10;
        Cursor cursorQuery;
        List listEmptyList;
        C1945x6 c1945x6A;
        zzfg zzfgVar;
        N8 n8F;
        int size;
        ArrayList arrayList;
        boolean z10;
        boolean zJ;
        boolean zJ2;
        boolean zQ;
        C1053b6 c1053b6;
        C1045a6 c1045a6I;
        int i10;
        C1151o3 c1151o3;
        t6 t6Var;
        C1178s3 c1178s3;
        C1045a6 c1045a6;
        P8 p10;
        ArrayList arrayList2;
        zzhc zzhcVar;
        zzhc zzhcVar2;
        boolean z11;
        zzhc zzhcVar3;
        Iterator it;
        String string;
        N8 n8G;
        String str2;
        ArrayList arrayList3;
        Iterator it2;
        String strC;
        P8 p11;
        N8 n10;
        int i11;
        String str3;
        Intent intent;
        Context context;
        N8 n8F2;
        Iterator it3;
        String str4;
        C1045a6 c1045a7;
        zzhc zzhcVar4;
        zzhc zzhcVar5;
        S2 s10;
        String strJ;
        int i12;
        int iA2;
        Q8 q10;
        C1045a6 c1045a8;
        p080f0.a aVar;
        Set set;
        boolean z12;
        t6 t6Var2;
        String strE;
        ArrayList arrayList4;
        Iterator it4;
        boolean z13;
        boolean z14;
        Long lValueOf;
        Long lValueOf2;
        boolean z15;
        F8 f10;
        J8 j8U;
        J8 j8U2;
        C1045a6 c1045a9;
        C1610d9 c1610d9;
        int iU;
        int iIndexOf;
        Iterator it5;
        String strE2;
        int i13;
        R8 r11;
        R8 r12;
        com.google.android.gms.internal.measurement.G6 g10;
        long jE;
        long jE2;
        int iO = f0().o(str, C1198v2.f7735h);
        int i14 = 0;
        int iMax = Math.max(0, f0().o(str, C1198v2.f7738i));
        com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
        V(g11);
        C1178s3 c1178s4 = g11.f7124a;
        g11.g();
        g11.i();
        int i15 = 1;
        C3247p.b(iO > 0);
        boolean z16 = iMax > 0;
        C3247p.b(z16);
        C3247p.e(str);
        try {
            try {
                cursorQuery = g11.Z().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(iO));
                try {
                    if (cursorQuery.moveToFirst()) {
                        ArrayList arrayList5 = new ArrayList();
                        int length = 0;
                        while (true) {
                            long j11 = cursorQuery.getLong(i14);
                            try {
                                byte[] blob = cursorQuery.getBlob(i15);
                                t6 t6Var3 = g11.f7088b.f7511g;
                                V(t6Var3);
                                try {
                                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                                    GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    g10 = g11;
                                    try {
                                        byte[] bArr = new byte[1024];
                                        while (true) {
                                            int i16 = gZIPInputStream.read(bArr);
                                            if (i16 <= 0) {
                                                break;
                                            } else {
                                                byteArrayOutputStream.write(bArr, 0, i16);
                                            }
                                        }
                                        gZIPInputStream.close();
                                        byteArrayInputStream.close();
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        if (!arrayList5.isEmpty() && byteArray.length + length > iMax) {
                                            break;
                                        }
                                        try {
                                            Q8 q11 = (Q8) t6.T(R8.e0(), byteArray);
                                            if (!arrayList5.isEmpty()) {
                                                R8 r13 = (R8) ((Pair) arrayList5.get(0)).first;
                                                R8 r14 = (R8) q11.p();
                                                if (!r13.F0().equals(r14.F0()) || !r13.L0().equals(r14.L0()) || r13.N0() != r14.N0() || !r13.P0().equals(r14.P0())) {
                                                    break;
                                                }
                                                Iterator it6 = r13.c2().iterator();
                                                while (true) {
                                                    jE = -1;
                                                    if (!it6.hasNext()) {
                                                        jE2 = -1;
                                                        break;
                                                    }
                                                    C1644f9 c1644f9 = (C1644f9) it6.next();
                                                    if ("_npa".equals(c1644f9.A())) {
                                                        jE2 = c1644f9.E();
                                                        break;
                                                    }
                                                }
                                                for (C1644f9 c1644f10 : r14.c2()) {
                                                    if ("_npa".equals(c1644f10.A())) {
                                                        jE = c1644f10.E();
                                                        break;
                                                    }
                                                }
                                                if (jE2 != jE) {
                                                    break;
                                                }
                                            }
                                            if (!cursorQuery.isNull(2)) {
                                                int i17 = cursorQuery.getInt(2);
                                                q11.m();
                                                ((R8) q11.f17495b).d1(i17);
                                            }
                                            length += byteArray.length;
                                            arrayList5.add(Pair.create((R8) q11.p(), Long.valueOf(j11)));
                                        } catch (IOException e10) {
                                            N2 n11 = c1178s4.f7580f;
                                            C1178s3.m(n11);
                                            n11.f6995f.c(N2.p(str), e10, "Failed to merge queued bundle. appId");
                                        }
                                        if (!cursorQuery.moveToNext() || length > iMax) {
                                            break;
                                        }
                                        g11 = g10;
                                        i14 = 0;
                                        i15 = 1;
                                    } catch (IOException e11) {
                                        e = e11;
                                        try {
                                            N2 n12 = t6Var3.f7124a.f7580f;
                                            C1178s3.m(n12);
                                            n12.f6995f.b(e, "Failed to ungzip content");
                                            throw e;
                                        } catch (IOException e12) {
                                            e = e12;
                                            N2 n13 = c1178s4.f7580f;
                                            C1178s3.m(n13);
                                            n13.f6995f.c(N2.p(str), e, "Failed to unzip queued bundle. appId");
                                            if (!cursorQuery.moveToNext()) {
                                                break;
                                            }
                                            break;
                                            break;
                                            cursorQuery.close();
                                            listEmptyList = arrayList5;
                                            if (listEmptyList.isEmpty()) {
                                                c().f7003n.b(str, "No bundles to upload. appId");
                                                return;
                                            }
                                            if (f0().q(str, C1198v2.f7686M)) {
                                                e().g();
                                                if (this.f7530z != null) {
                                                    c().f7003n.a("Uploading requested multiple times");
                                                    return;
                                                }
                                            }
                                            c1945x6A = a(str);
                                            zzfgVar = zzfg.AD_STORAGE;
                                            if (c1945x6A.j(zzfgVar)) {
                                                it5 = listEmptyList.iterator();
                                                while (true) {
                                                    if (!it5.hasNext()) {
                                                        strE2 = null;
                                                        break;
                                                    }
                                                    r12 = (R8) ((Pair) it5.next()).first;
                                                    if (!r12.E().isEmpty()) {
                                                        strE2 = r12.E();
                                                        break;
                                                    }
                                                }
                                                if (strE2 != null) {
                                                    for (i13 = 0; i13 < listEmptyList.size(); i13++) {
                                                        r11 = (R8) ((Pair) listEmptyList.get(i13)).first;
                                                        if (r11.E().isEmpty()) {
                                                            listEmptyList = listEmptyList.subList(0, i13);
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                            n8F = P8.F();
                                            size = listEmptyList.size();
                                            arrayList = new ArrayList(listEmptyList.size());
                                            if ("1".equals(f0().f7439d.a(str, "gaia_collection_enabled"))) {
                                                z10 = false;
                                            } else {
                                                z10 = false;
                                            }
                                            zJ = a(str).j(zzfgVar);
                                            zJ2 = a(str).j(zzfg.ANALYTICS_STORAGE);
                                            ((InterfaceC1622e4) C1605d4.f17956b.f17957a.f20515a).getClass();
                                            zQ = f0().q(str, C1198v2.f7685L0);
                                            c1053b6 = this.f7514j;
                                            c1045a6I = c1053b6.i(str);
                                            i10 = 0;
                                            while (true) {
                                                c1151o3 = this.f7505a;
                                                t6Var = this.f7511g;
                                                c1178s3 = this.f7517m;
                                                if (i10 >= size) {
                                                    break;
                                                }
                                                int i18 = size;
                                                q10 = (Q8) ((R8) ((Pair) listEmptyList.get(i10)).first).p();
                                                List list = listEmptyList;
                                                arrayList.add((Long) ((Pair) listEmptyList.get(i10)).second);
                                                f0().m();
                                                q10.m();
                                                ((R8) q10.f17495b).G1();
                                                q10.m();
                                                c1045a8 = c1045a6I;
                                                int i19 = i10;
                                                ((R8) q10.f17495b).p0(j10);
                                                c1178s3.getClass();
                                                q10.m();
                                                ((R8) q10.f17495b).S1();
                                                if (!z10) {
                                                    if (!((R8) q10.f17495b).X().isEmpty()) {
                                                        c().f7003n.b(str, "dsid is cleared since it's not enabled to upload");
                                                    }
                                                    q10.m();
                                                    ((R8) q10.f17495b).c1();
                                                }
                                                if (!zJ) {
                                                    q10.m();
                                                    ((R8) q10.f17495b).I1();
                                                    q10.m();
                                                    ((R8) q10.f17495b).K1();
                                                }
                                                if (!zJ2) {
                                                    q10.m();
                                                    ((R8) q10.f17495b).M1();
                                                }
                                                V(c1151o3);
                                                c1151o3.g();
                                                c1151o3.m(str);
                                                aVar = c1151o3.f7466e;
                                                set = (Set) aVar.get(str);
                                                if (set != null) {
                                                    q10.m();
                                                    ((R8) q10.f17495b).k1(set);
                                                }
                                                V(c1151o3);
                                                c1151o3.g();
                                                c1151o3.m(str);
                                                if (aVar.get(str) != null) {
                                                    z12 = z10;
                                                    if (((Set) aVar.get(str)).contains("device_model")) {
                                                        q10.m();
                                                        ((R8) q10.f17495b).z1();
                                                    } else {
                                                        q10.m();
                                                        ((R8) q10.f17495b).z1();
                                                    }
                                                } else {
                                                    z12 = z10;
                                                }
                                                V(c1151o3);
                                                c1151o3.g();
                                                c1151o3.m(str);
                                                if (aVar.get(str) == null) {
                                                }
                                                V(c1151o3);
                                                c1151o3.g();
                                                c1151o3.m(str);
                                                if (aVar.get(str) != null) {
                                                    q10.m();
                                                    ((R8) q10.f17495b).o0(iU);
                                                }
                                                V(c1151o3);
                                                c1151o3.g();
                                                c1151o3.m(str);
                                                if (aVar.get(str) != null) {
                                                    if (!((R8) q10.f17495b).X().isEmpty()) {
                                                        c().f7003n.b(str, "dsid is cleared due to data control");
                                                    }
                                                    q10.m();
                                                    ((R8) q10.f17495b).c1();
                                                }
                                                V(c1151o3);
                                                c1151o3.g();
                                                c1151o3.m(str);
                                                if (aVar.get(str) == null) {
                                                    t6Var2 = t6Var;
                                                } else {
                                                    t6Var2 = t6Var;
                                                }
                                                V(c1151o3);
                                                c1151o3.g();
                                                c1151o3.m(str);
                                                if (aVar.get(str) != null) {
                                                    q10.m();
                                                    ((R8) q10.f17495b).j1();
                                                }
                                                if (!zQ) {
                                                    q10.m();
                                                    ((R8) q10.f17495b).j1();
                                                }
                                                if (!zJ2) {
                                                    q10.m();
                                                    ((R8) q10.f17495b).U1();
                                                }
                                                strE = ((R8) q10.f17495b).E();
                                                if (TextUtils.isEmpty(strE)) {
                                                    arrayList4 = new ArrayList(q10.X());
                                                    it4 = arrayList4.iterator();
                                                    z13 = false;
                                                    z14 = false;
                                                    lValueOf = null;
                                                    lValueOf2 = null;
                                                    while (it4.hasNext()) {
                                                        f10 = (F8) it4.next();
                                                        zJ2 = zJ2;
                                                        if ("_fx".equals(f10.E())) {
                                                            it4.remove();
                                                            z13 = true;
                                                        } else if ("_f".equals(f10.E())) {
                                                            k0();
                                                            j8U = t6.u(f10, "_pfo");
                                                            if (j8U != null) {
                                                                lValueOf = Long.valueOf(j8U.D());
                                                            }
                                                            k0();
                                                            j8U2 = t6.u(f10, "_uwa");
                                                            if (j8U2 != null) {
                                                                lValueOf2 = Long.valueOf(j8U2.D());
                                                            }
                                                        } else {
                                                            zJ2 = zJ2;
                                                        }
                                                        z14 = true;
                                                    }
                                                    z15 = zJ2;
                                                    if (z13) {
                                                        q10.m();
                                                        ((R8) q10.f17495b).k0();
                                                        q10.m();
                                                        ((R8) q10.f17495b).j0(arrayList4);
                                                    }
                                                    if (z14) {
                                                        v(q10.z(), true, lValueOf, lValueOf2);
                                                    }
                                                } else {
                                                    arrayList4 = new ArrayList(q10.X());
                                                    it4 = arrayList4.iterator();
                                                    z13 = false;
                                                    z14 = false;
                                                    lValueOf = null;
                                                    lValueOf2 = null;
                                                    while (it4.hasNext()) {
                                                        f10 = (F8) it4.next();
                                                        zJ2 = zJ2;
                                                        if ("_fx".equals(f10.E())) {
                                                            it4.remove();
                                                            z13 = true;
                                                        } else if ("_f".equals(f10.E())) {
                                                            k0();
                                                            j8U = t6.u(f10, "_pfo");
                                                            if (j8U != null) {
                                                                lValueOf = Long.valueOf(j8U.D());
                                                            }
                                                            k0();
                                                            j8U2 = t6.u(f10, "_uwa");
                                                            if (j8U2 != null) {
                                                                lValueOf2 = Long.valueOf(j8U2.D());
                                                            }
                                                        } else {
                                                            zJ2 = zJ2;
                                                        }
                                                        z14 = true;
                                                    }
                                                    z15 = zJ2;
                                                    if (z13) {
                                                        q10.m();
                                                        ((R8) q10.f17495b).k0();
                                                        q10.m();
                                                        ((R8) q10.f17495b).j0(arrayList4);
                                                    }
                                                    if (z14) {
                                                        v(q10.z(), true, lValueOf, lValueOf2);
                                                    }
                                                }
                                                if (q10.Y() == 0) {
                                                    c1045a9 = c1045a8;
                                                } else {
                                                    if (f0().q(str, C1198v2.f7779z0)) {
                                                        byte[] bArrB = ((R8) q10.p()).b();
                                                        V(t6Var2);
                                                        long jR = t6Var2.R(bArrB);
                                                        q10.m();
                                                        ((R8) q10.f17495b).g1(jR);
                                                    }
                                                    c1045a9 = c1045a8;
                                                    c1610d9 = c1045a9.f7221d;
                                                    if (c1610d9 != null) {
                                                        q10.m();
                                                        ((R8) q10.f17495b).s1(c1610d9);
                                                    }
                                                    n8F.m();
                                                    ((P8) n8F.f17495b).I((R8) q10.p());
                                                }
                                                i10 = i19 + 1;
                                                c1045a6I = c1045a9;
                                                size = i18;
                                                listEmptyList = list;
                                                zJ = zJ;
                                                z10 = z12;
                                                zJ2 = z15;
                                            }
                                            c1045a6 = c1045a6I;
                                            if (((P8) n8F.f17495b).z() == 0) {
                                                q(arrayList);
                                                y(false, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, str, Collections.emptyList(), null);
                                                return;
                                            }
                                            p10 = (P8) n8F.p();
                                            arrayList2 = new ArrayList();
                                            zzhcVar = zzhc.SGTM_CLIENT;
                                            zzhcVar2 = c1045a6.f7220c;
                                            if (zzhcVar2 == zzhcVar) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            zzhcVar3 = zzhc.SGTM;
                                            if (zzhcVar2 == zzhcVar3) {
                                                it = ((P8) n8F.p()).y().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((R8) it.next()).W()) {
                                                            string = UUID.randomUUID().toString();
                                                            break;
                                                        }
                                                    } else {
                                                        string = null;
                                                        break;
                                                    }
                                                }
                                                P8 p12 = (P8) n8F.p();
                                                e().g();
                                                m0();
                                                n8G = P8.G(p12);
                                                if (!TextUtils.isEmpty(string)) {
                                                    n8G.m();
                                                    ((P8) n8G.f17495b).L(string);
                                                }
                                                V(c1151o3);
                                                c1151o3.g();
                                                c1151o3.m(str);
                                                str2 = (String) c1151o3.f7474m.get(str);
                                                if (!TextUtils.isEmpty(str2)) {
                                                    n8G.m();
                                                    ((P8) n8G.f17495b).M(str2);
                                                }
                                                arrayList3 = new ArrayList();
                                                for (it2 = p12.y().iterator(); it2.hasNext(); it2 = it2) {
                                                    Q8 q8F0 = R8.f0((R8) it2.next());
                                                    q8F0.m();
                                                    ((R8) q8F0.f17495b).c1();
                                                    arrayList3.add((R8) q8F0.p());
                                                }
                                                n8G.m();
                                                ((P8) n8G.f17495b).K();
                                                n8G.m();
                                                ((P8) n8G.f17495b).J(arrayList3);
                                                N2 n2C = c();
                                                if (TextUtils.isEmpty(string)) {
                                                    strC = "null";
                                                } else {
                                                    strC = ((P8) n8G.f17495b).C();
                                                }
                                                n2C.f7003n.b(strC, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                                                p11 = (P8) n8G.p();
                                                if (TextUtils.isEmpty(string)) {
                                                    zzhcVar3 = zzhcVar3;
                                                } else {
                                                    P8 p13 = (P8) n8F.p();
                                                    e().g();
                                                    m0();
                                                    n8F2 = P8.F();
                                                    c().f7003n.b(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                                    n8F2.m();
                                                    ((P8) n8F2.f17495b).L(string);
                                                    it3 = p13.y().iterator();
                                                    while (it3.hasNext()) {
                                                        R8 r15 = (R8) it3.next();
                                                        Q8 q8E0 = R8.e0();
                                                        String strX = r15.X();
                                                        q8E0.m();
                                                        Iterator it7 = it3;
                                                        ((R8) q8E0.f17495b).b1(strX);
                                                        int iU0 = r15.U0();
                                                        q8E0.m();
                                                        ((R8) q8E0.f17495b).q1(iU0);
                                                        n8F2.m();
                                                        ((P8) n8F2.f17495b).I((R8) q8E0.p());
                                                        it3 = it7;
                                                    }
                                                    P8 p14 = (P8) n8F2.p();
                                                    C1151o3 c1151o4 = c1053b6.f7088b.f7505a;
                                                    V(c1151o4);
                                                    c1151o4.g();
                                                    c1151o4.m(str);
                                                    str4 = (String) c1151o4.f7474m.get(str);
                                                    if (TextUtils.isEmpty(str4)) {
                                                        String str5 = (String) C1198v2.f7764s.a(null);
                                                        if (z11) {
                                                            zzhcVar4 = zzhc.GOOGLE_SIGNAL_PENDING;
                                                        } else {
                                                            zzhcVar4 = zzhc.GOOGLE_SIGNAL;
                                                        }
                                                        c1045a7 = new C1045a6(str5, Collections.emptyMap(), zzhcVar4, null);
                                                    } else {
                                                        Uri uri = Uri.parse((String) C1198v2.f7764s.a(null));
                                                        Uri.Builder builderBuildUpon = uri.buildUpon();
                                                        String authority = uri.getAuthority();
                                                        StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(authority).length());
                                                        sb2.append(str4);
                                                        sb2.append('.');
                                                        sb2.append(authority);
                                                        builderBuildUpon.authority(sb2.toString());
                                                        String string2 = builderBuildUpon.build().toString();
                                                        if (z11) {
                                                            zzhcVar5 = zzhc.GOOGLE_SIGNAL_PENDING;
                                                        } else {
                                                            zzhcVar5 = zzhc.GOOGLE_SIGNAL;
                                                        }
                                                        c1045a7 = new C1045a6(string2, Collections.emptyMap(), zzhcVar5, null);
                                                    }
                                                    arrayList2.add(Pair.create(p14, c1045a7));
                                                }
                                                if (z11) {
                                                    n10 = (N8) p11.p();
                                                    for (i11 = 0; i11 < p11.z(); i11++) {
                                                        Q8 q12 = (Q8) p11.A(i11).p();
                                                        q12.m();
                                                        ((R8) q12.f17495b).q0();
                                                        q12.m();
                                                        ((R8) q12.f17495b).t1(j10);
                                                        n10.m();
                                                        ((P8) n10.f17495b).H(i11, (R8) q12.p());
                                                    }
                                                    arrayList2.add(Pair.create((P8) n10.p(), c1045a6));
                                                    q(arrayList);
                                                    y(false, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, str, arrayList2, null);
                                                    str3 = c1045a6.f7218a;
                                                    if (t(str, str3)) {
                                                        c().f7003n.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                                                        return;
                                                    }
                                                    c().f7003n.b(str, "[sgtm] Sending sgtm batches available notification to app");
                                                    intent = new Intent();
                                                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                    intent.setPackage(str);
                                                    context = c1178s3.f7575a;
                                                    if (Build.VERSION.SDK_INT < 34) {
                                                        context.sendBroadcast(intent);
                                                        return;
                                                    } else {
                                                        context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                                        return;
                                                    }
                                                }
                                                p10 = p11;
                                            } else if (z11) {
                                                z11 = true;
                                                it = ((P8) n8F.p()).y().iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (((R8) it.next()).W()) {
                                                            string = UUID.randomUUID().toString();
                                                            break;
                                                        }
                                                    } else {
                                                        string = null;
                                                        break;
                                                    }
                                                }
                                                P8 p15 = (P8) n8F.p();
                                                e().g();
                                                m0();
                                                n8G = P8.G(p15);
                                                if (!TextUtils.isEmpty(string)) {
                                                    n8G.m();
                                                    ((P8) n8G.f17495b).L(string);
                                                }
                                                V(c1151o3);
                                                c1151o3.g();
                                                c1151o3.m(str);
                                                str2 = (String) c1151o3.f7474m.get(str);
                                                if (!TextUtils.isEmpty(str2)) {
                                                    n8G.m();
                                                    ((P8) n8G.f17495b).M(str2);
                                                }
                                                arrayList3 = new ArrayList();
                                                while (it2.hasNext()) {
                                                    Q8 q8F1 = R8.f0((R8) it2.next());
                                                    q8F1.m();
                                                    ((R8) q8F1.f17495b).c1();
                                                    arrayList3.add((R8) q8F1.p());
                                                }
                                                n8G.m();
                                                ((P8) n8G.f17495b).K();
                                                n8G.m();
                                                ((P8) n8G.f17495b).J(arrayList3);
                                                N2 n2C2 = c();
                                                if (TextUtils.isEmpty(string)) {
                                                    strC = "null";
                                                } else {
                                                    strC = ((P8) n8G.f17495b).C();
                                                }
                                                n2C2.f7003n.b(strC, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                                                p11 = (P8) n8G.p();
                                                if (TextUtils.isEmpty(string)) {
                                                    P8 p16 = (P8) n8F.p();
                                                    e().g();
                                                    m0();
                                                    n8F2 = P8.F();
                                                    c().f7003n.b(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                                                    n8F2.m();
                                                    ((P8) n8F2.f17495b).L(string);
                                                    it3 = p16.y().iterator();
                                                    while (it3.hasNext()) {
                                                        R8 r16 = (R8) it3.next();
                                                        Q8 q8E1 = R8.e0();
                                                        String strX2 = r16.X();
                                                        q8E1.m();
                                                        Iterator it8 = it3;
                                                        ((R8) q8E1.f17495b).b1(strX2);
                                                        int iU1 = r16.U0();
                                                        q8E1.m();
                                                        ((R8) q8E1.f17495b).q1(iU1);
                                                        n8F2.m();
                                                        ((P8) n8F2.f17495b).I((R8) q8E1.p());
                                                        it3 = it8;
                                                    }
                                                    P8 p17 = (P8) n8F2.p();
                                                    C1151o3 c1151o5 = c1053b6.f7088b.f7505a;
                                                    V(c1151o5);
                                                    c1151o5.g();
                                                    c1151o5.m(str);
                                                    str4 = (String) c1151o5.f7474m.get(str);
                                                    if (TextUtils.isEmpty(str4)) {
                                                        Uri uri2 = Uri.parse((String) C1198v2.f7764s.a(null));
                                                        Uri.Builder builderBuildUpon2 = uri2.buildUpon();
                                                        String authority2 = uri2.getAuthority();
                                                        StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(authority2).length());
                                                        sb3.append(str4);
                                                        sb3.append('.');
                                                        sb3.append(authority2);
                                                        builderBuildUpon2.authority(sb3.toString());
                                                        String string3 = builderBuildUpon2.build().toString();
                                                        if (z11) {
                                                            zzhcVar5 = zzhc.GOOGLE_SIGNAL_PENDING;
                                                        } else {
                                                            zzhcVar5 = zzhc.GOOGLE_SIGNAL;
                                                        }
                                                        c1045a7 = new C1045a6(string3, Collections.emptyMap(), zzhcVar5, null);
                                                    } else {
                                                        String str6 = (String) C1198v2.f7764s.a(null);
                                                        if (z11) {
                                                            zzhcVar4 = zzhc.GOOGLE_SIGNAL_PENDING;
                                                        } else {
                                                            zzhcVar4 = zzhc.GOOGLE_SIGNAL;
                                                        }
                                                        c1045a7 = new C1045a6(str6, Collections.emptyMap(), zzhcVar4, null);
                                                    }
                                                    arrayList2.add(Pair.create(p17, c1045a7));
                                                } else {
                                                    zzhcVar3 = zzhcVar3;
                                                }
                                                if (z11) {
                                                    n10 = (N8) p11.p();
                                                    while (i11 < p11.z()) {
                                                        Q8 q13 = (Q8) p11.A(i11).p();
                                                        q13.m();
                                                        ((R8) q13.f17495b).q0();
                                                        q13.m();
                                                        ((R8) q13.f17495b).t1(j10);
                                                        n10.m();
                                                        ((P8) n10.f17495b).H(i11, (R8) q13.p());
                                                    }
                                                    arrayList2.add(Pair.create((P8) n10.p(), c1045a6));
                                                    q(arrayList);
                                                    y(false, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, str, arrayList2, null);
                                                    str3 = c1045a6.f7218a;
                                                    if (t(str, str3)) {
                                                        c().f7003n.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                                                        return;
                                                    }
                                                    c().f7003n.b(str, "[sgtm] Sending sgtm batches available notification to app");
                                                    intent = new Intent();
                                                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                                    intent.setPackage(str);
                                                    context = c1178s3.f7575a;
                                                    if (Build.VERSION.SDK_INT < 34) {
                                                        context.sendBroadcast(intent);
                                                        return;
                                                    } else {
                                                        context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                                        return;
                                                    }
                                                }
                                                p10 = p11;
                                            } else {
                                                zzhcVar2 = zzhcVar2;
                                                zzhcVar3 = zzhcVar3;
                                            }
                                            s10 = this.f7506b;
                                            V(s10);
                                            if (s10.l()) {
                                                if (Log.isLoggable(c().r(), 2)) {
                                                    V(t6Var);
                                                    strJ = t6Var.J(p10);
                                                } else {
                                                    strJ = null;
                                                }
                                                k0();
                                                byte[] bArrB2 = p10.b();
                                                q(arrayList);
                                                if (f0().q(null, C1198v2.f7695Q0)) {
                                                    e().g();
                                                    i12 = 0;
                                                    iA2 = 0;
                                                    for (R8 r17 : p10.y()) {
                                                        if (r17.z0() <= 0) {
                                                            i12++;
                                                            iA2 += r17.a2();
                                                        }
                                                    }
                                                    T(i12, iA2, str, "sgtm");
                                                }
                                                this.f7513i.f6962i.b(j10);
                                                c().f7003n.d("Uploading data. app, uncompressed size, data", str, Integer.valueOf(bArrB2.length), strJ);
                                                this.f7526v = true;
                                                V(s10);
                                                s10.m(str, c1045a6, p10, new C1069d6(this, str, arrayList2));
                                            }
                                            return;
                                        }
                                    }
                                } catch (IOException e13) {
                                    e = e13;
                                    g10 = g11;
                                }
                            } catch (IOException e14) {
                                e = e14;
                                g10 = g11;
                            }
                        }
                        cursorQuery.close();
                        listEmptyList = arrayList5;
                    } else {
                        listEmptyList = Collections.emptyList();
                        cursorQuery.close();
                    }
                } catch (SQLiteException e15) {
                    e = e15;
                    N2 n14 = c1178s4.f7580f;
                    C1178s3.m(n14);
                    n14.f6995f.c(N2.p(str), e, "Error querying bundles. appId");
                    listEmptyList = Collections.emptyList();
                    if (cursorQuery != null) {
                    }
                    if (listEmptyList.isEmpty()) {
                        c().f7003n.b(str, "No bundles to upload. appId");
                        return;
                    }
                    if (f0().q(str, C1198v2.f7686M)) {
                        e().g();
                        if (this.f7530z != null) {
                            c().f7003n.a("Uploading requested multiple times");
                            return;
                        }
                    }
                    c1945x6A = a(str);
                    zzfgVar = zzfg.AD_STORAGE;
                    if (c1945x6A.j(zzfgVar)) {
                        it5 = listEmptyList.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                strE2 = null;
                                break;
                            }
                            r12 = (R8) ((Pair) it5.next()).first;
                            if (!r12.E().isEmpty()) {
                                strE2 = r12.E();
                                break;
                            }
                        }
                        if (strE2 != null) {
                            while (i13 < listEmptyList.size()) {
                                r11 = (R8) ((Pair) listEmptyList.get(i13)).first;
                                if (r11.E().isEmpty()) {
                                    listEmptyList = listEmptyList.subList(0, i13);
                                    break;
                                }
                            }
                        }
                    }
                    n8F = P8.F();
                    size = listEmptyList.size();
                    arrayList = new ArrayList(listEmptyList.size());
                    if ("1".equals(f0().f7439d.a(str, "gaia_collection_enabled"))) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    zJ = a(str).j(zzfgVar);
                    zJ2 = a(str).j(zzfg.ANALYTICS_STORAGE);
                    ((InterfaceC1622e4) C1605d4.f17956b.f17957a.f20515a).getClass();
                    zQ = f0().q(str, C1198v2.f7685L0);
                    c1053b6 = this.f7514j;
                    c1045a6I = c1053b6.i(str);
                    i10 = 0;
                    while (true) {
                        c1151o3 = this.f7505a;
                        t6Var = this.f7511g;
                        c1178s3 = this.f7517m;
                        if (i10 >= size) {
                            break;
                            break;
                        }
                        int i110 = size;
                        q10 = (Q8) ((R8) ((Pair) listEmptyList.get(i10)).first).p();
                        List list2 = listEmptyList;
                        arrayList.add((Long) ((Pair) listEmptyList.get(i10)).second);
                        f0().m();
                        q10.m();
                        ((R8) q10.f17495b).G1();
                        q10.m();
                        c1045a8 = c1045a6I;
                        int i111 = i10;
                        ((R8) q10.f17495b).p0(j10);
                        c1178s3.getClass();
                        q10.m();
                        ((R8) q10.f17495b).S1();
                        if (!z10) {
                            if (!((R8) q10.f17495b).X().isEmpty()) {
                                c().f7003n.b(str, "dsid is cleared since it's not enabled to upload");
                            }
                            q10.m();
                            ((R8) q10.f17495b).c1();
                        }
                        if (!zJ) {
                            q10.m();
                            ((R8) q10.f17495b).I1();
                            q10.m();
                            ((R8) q10.f17495b).K1();
                        }
                        if (!zJ2) {
                            q10.m();
                            ((R8) q10.f17495b).M1();
                        }
                        V(c1151o3);
                        c1151o3.g();
                        c1151o3.m(str);
                        aVar = c1151o3.f7466e;
                        set = (Set) aVar.get(str);
                        if (set != null) {
                            q10.m();
                            ((R8) q10.f17495b).k1(set);
                        }
                        V(c1151o3);
                        c1151o3.g();
                        c1151o3.m(str);
                        if (aVar.get(str) != null) {
                            z12 = z10;
                            if (((Set) aVar.get(str)).contains("device_model")) {
                                q10.m();
                                ((R8) q10.f17495b).z1();
                            } else {
                                q10.m();
                                ((R8) q10.f17495b).z1();
                            }
                        } else {
                            z12 = z10;
                        }
                        V(c1151o3);
                        c1151o3.g();
                        c1151o3.m(str);
                        if (aVar.get(str) == null) {
                        }
                        V(c1151o3);
                        c1151o3.g();
                        c1151o3.m(str);
                        if (aVar.get(str) != null) {
                            q10.m();
                            ((R8) q10.f17495b).o0(iU);
                        }
                        V(c1151o3);
                        c1151o3.g();
                        c1151o3.m(str);
                        if (aVar.get(str) != null) {
                            if (!((R8) q10.f17495b).X().isEmpty()) {
                                c().f7003n.b(str, "dsid is cleared due to data control");
                            }
                            q10.m();
                            ((R8) q10.f17495b).c1();
                        }
                        V(c1151o3);
                        c1151o3.g();
                        c1151o3.m(str);
                        if (aVar.get(str) == null) {
                            t6Var2 = t6Var;
                        } else {
                            t6Var2 = t6Var;
                        }
                        V(c1151o3);
                        c1151o3.g();
                        c1151o3.m(str);
                        if (aVar.get(str) != null) {
                            q10.m();
                            ((R8) q10.f17495b).j1();
                        }
                        if (!zQ) {
                            q10.m();
                            ((R8) q10.f17495b).j1();
                        }
                        if (!zJ2) {
                            q10.m();
                            ((R8) q10.f17495b).U1();
                        }
                        strE = ((R8) q10.f17495b).E();
                        if (TextUtils.isEmpty(strE)) {
                            arrayList4 = new ArrayList(q10.X());
                            it4 = arrayList4.iterator();
                            z13 = false;
                            z14 = false;
                            lValueOf = null;
                            lValueOf2 = null;
                            while (it4.hasNext()) {
                                f10 = (F8) it4.next();
                                zJ2 = zJ2;
                                if ("_fx".equals(f10.E())) {
                                    it4.remove();
                                    z13 = true;
                                } else if ("_f".equals(f10.E())) {
                                    k0();
                                    j8U = t6.u(f10, "_pfo");
                                    if (j8U != null) {
                                        lValueOf = Long.valueOf(j8U.D());
                                    }
                                    k0();
                                    j8U2 = t6.u(f10, "_uwa");
                                    if (j8U2 != null) {
                                        lValueOf2 = Long.valueOf(j8U2.D());
                                    }
                                } else {
                                    zJ2 = zJ2;
                                }
                                z14 = true;
                            }
                            z15 = zJ2;
                            if (z13) {
                                q10.m();
                                ((R8) q10.f17495b).k0();
                                q10.m();
                                ((R8) q10.f17495b).j0(arrayList4);
                            }
                            if (z14) {
                                v(q10.z(), true, lValueOf, lValueOf2);
                            }
                        } else {
                            arrayList4 = new ArrayList(q10.X());
                            it4 = arrayList4.iterator();
                            z13 = false;
                            z14 = false;
                            lValueOf = null;
                            lValueOf2 = null;
                            while (it4.hasNext()) {
                                f10 = (F8) it4.next();
                                zJ2 = zJ2;
                                if ("_fx".equals(f10.E())) {
                                    it4.remove();
                                    z13 = true;
                                } else if ("_f".equals(f10.E())) {
                                    k0();
                                    j8U = t6.u(f10, "_pfo");
                                    if (j8U != null) {
                                        lValueOf = Long.valueOf(j8U.D());
                                    }
                                    k0();
                                    j8U2 = t6.u(f10, "_uwa");
                                    if (j8U2 != null) {
                                        lValueOf2 = Long.valueOf(j8U2.D());
                                    }
                                } else {
                                    zJ2 = zJ2;
                                }
                                z14 = true;
                            }
                            z15 = zJ2;
                            if (z13) {
                                q10.m();
                                ((R8) q10.f17495b).k0();
                                q10.m();
                                ((R8) q10.f17495b).j0(arrayList4);
                            }
                            if (z14) {
                                v(q10.z(), true, lValueOf, lValueOf2);
                            }
                        }
                        if (q10.Y() == 0) {
                            c1045a9 = c1045a8;
                        } else {
                            if (f0().q(str, C1198v2.f7779z0)) {
                                byte[] bArrB3 = ((R8) q10.p()).b();
                                V(t6Var2);
                                long jR2 = t6Var2.R(bArrB3);
                                q10.m();
                                ((R8) q10.f17495b).g1(jR2);
                            }
                            c1045a9 = c1045a8;
                            c1610d9 = c1045a9.f7221d;
                            if (c1610d9 != null) {
                                q10.m();
                                ((R8) q10.f17495b).s1(c1610d9);
                            }
                            n8F.m();
                            ((P8) n8F.f17495b).I((R8) q10.p());
                        }
                        i10 = i111 + 1;
                        c1045a6I = c1045a9;
                        size = i110;
                        listEmptyList = list2;
                        zJ = zJ;
                        z10 = z12;
                        zJ2 = z15;
                    }
                    c1045a6 = c1045a6I;
                    if (((P8) n8F.f17495b).z() == 0) {
                        q(arrayList);
                        y(false, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, str, Collections.emptyList(), null);
                        return;
                    }
                    p10 = (P8) n8F.p();
                    arrayList2 = new ArrayList();
                    zzhcVar = zzhc.SGTM_CLIENT;
                    zzhcVar2 = c1045a6.f7220c;
                    if (zzhcVar2 == zzhcVar) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zzhcVar3 = zzhc.SGTM;
                    if (zzhcVar2 == zzhcVar3) {
                        it = ((P8) n8F.p()).y().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((R8) it.next()).W()) {
                                    string = UUID.randomUUID().toString();
                                    break;
                                }
                            } else {
                                string = null;
                                break;
                            }
                        }
                        P8 p18 = (P8) n8F.p();
                        e().g();
                        m0();
                        n8G = P8.G(p18);
                        if (!TextUtils.isEmpty(string)) {
                            n8G.m();
                            ((P8) n8G.f17495b).L(string);
                        }
                        V(c1151o3);
                        c1151o3.g();
                        c1151o3.m(str);
                        str2 = (String) c1151o3.f7474m.get(str);
                        if (!TextUtils.isEmpty(str2)) {
                            n8G.m();
                            ((P8) n8G.f17495b).M(str2);
                        }
                        arrayList3 = new ArrayList();
                        while (it2.hasNext()) {
                            Q8 q8F2 = R8.f0((R8) it2.next());
                            q8F2.m();
                            ((R8) q8F2.f17495b).c1();
                            arrayList3.add((R8) q8F2.p());
                        }
                        n8G.m();
                        ((P8) n8G.f17495b).K();
                        n8G.m();
                        ((P8) n8G.f17495b).J(arrayList3);
                        N2 n2C3 = c();
                        if (TextUtils.isEmpty(string)) {
                            strC = "null";
                        } else {
                            strC = ((P8) n8G.f17495b).C();
                        }
                        n2C3.f7003n.b(strC, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                        p11 = (P8) n8G.p();
                        if (TextUtils.isEmpty(string)) {
                            P8 p19 = (P8) n8F.p();
                            e().g();
                            m0();
                            n8F2 = P8.F();
                            c().f7003n.b(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                            n8F2.m();
                            ((P8) n8F2.f17495b).L(string);
                            it3 = p19.y().iterator();
                            while (it3.hasNext()) {
                                R8 r18 = (R8) it3.next();
                                Q8 q8E2 = R8.e0();
                                String strX3 = r18.X();
                                q8E2.m();
                                Iterator it9 = it3;
                                ((R8) q8E2.f17495b).b1(strX3);
                                int iU2 = r18.U0();
                                q8E2.m();
                                ((R8) q8E2.f17495b).q1(iU2);
                                n8F2.m();
                                ((P8) n8F2.f17495b).I((R8) q8E2.p());
                                it3 = it9;
                            }
                            P8 p110 = (P8) n8F2.p();
                            C1151o3 c1151o6 = c1053b6.f7088b.f7505a;
                            V(c1151o6);
                            c1151o6.g();
                            c1151o6.m(str);
                            str4 = (String) c1151o6.f7474m.get(str);
                            if (TextUtils.isEmpty(str4)) {
                                Uri uri3 = Uri.parse((String) C1198v2.f7764s.a(null));
                                Uri.Builder builderBuildUpon3 = uri3.buildUpon();
                                String authority3 = uri3.getAuthority();
                                StringBuilder sb4 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(authority3).length());
                                sb4.append(str4);
                                sb4.append('.');
                                sb4.append(authority3);
                                builderBuildUpon3.authority(sb4.toString());
                                String string4 = builderBuildUpon3.build().toString();
                                if (z11) {
                                    zzhcVar5 = zzhc.GOOGLE_SIGNAL_PENDING;
                                } else {
                                    zzhcVar5 = zzhc.GOOGLE_SIGNAL;
                                }
                                c1045a7 = new C1045a6(string4, Collections.emptyMap(), zzhcVar5, null);
                            } else {
                                String str7 = (String) C1198v2.f7764s.a(null);
                                if (z11) {
                                    zzhcVar4 = zzhc.GOOGLE_SIGNAL_PENDING;
                                } else {
                                    zzhcVar4 = zzhc.GOOGLE_SIGNAL;
                                }
                                c1045a7 = new C1045a6(str7, Collections.emptyMap(), zzhcVar4, null);
                            }
                            arrayList2.add(Pair.create(p110, c1045a7));
                        } else {
                            zzhcVar3 = zzhcVar3;
                        }
                        if (z11) {
                            n10 = (N8) p11.p();
                            while (i11 < p11.z()) {
                                Q8 q14 = (Q8) p11.A(i11).p();
                                q14.m();
                                ((R8) q14.f17495b).q0();
                                q14.m();
                                ((R8) q14.f17495b).t1(j10);
                                n10.m();
                                ((P8) n10.f17495b).H(i11, (R8) q14.p());
                            }
                            arrayList2.add(Pair.create((P8) n10.p(), c1045a6));
                            q(arrayList);
                            y(false, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, str, arrayList2, null);
                            str3 = c1045a6.f7218a;
                            if (t(str, str3)) {
                                c().f7003n.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                                return;
                            }
                            c().f7003n.b(str, "[sgtm] Sending sgtm batches available notification to app");
                            intent = new Intent();
                            intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            intent.setPackage(str);
                            context = c1178s3.f7575a;
                            if (Build.VERSION.SDK_INT < 34) {
                                context.sendBroadcast(intent);
                                return;
                            } else {
                                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                return;
                            }
                        }
                        p10 = p11;
                    } else if (z11) {
                        z11 = true;
                        it = ((P8) n8F.p()).y().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((R8) it.next()).W()) {
                                    string = UUID.randomUUID().toString();
                                    break;
                                }
                            } else {
                                string = null;
                                break;
                            }
                        }
                        P8 p111 = (P8) n8F.p();
                        e().g();
                        m0();
                        n8G = P8.G(p111);
                        if (!TextUtils.isEmpty(string)) {
                            n8G.m();
                            ((P8) n8G.f17495b).L(string);
                        }
                        V(c1151o3);
                        c1151o3.g();
                        c1151o3.m(str);
                        str2 = (String) c1151o3.f7474m.get(str);
                        if (!TextUtils.isEmpty(str2)) {
                            n8G.m();
                            ((P8) n8G.f17495b).M(str2);
                        }
                        arrayList3 = new ArrayList();
                        while (it2.hasNext()) {
                            Q8 q8F3 = R8.f0((R8) it2.next());
                            q8F3.m();
                            ((R8) q8F3.f17495b).c1();
                            arrayList3.add((R8) q8F3.p());
                        }
                        n8G.m();
                        ((P8) n8G.f17495b).K();
                        n8G.m();
                        ((P8) n8G.f17495b).J(arrayList3);
                        N2 n2C4 = c();
                        if (TextUtils.isEmpty(string)) {
                            strC = "null";
                        } else {
                            strC = ((P8) n8G.f17495b).C();
                        }
                        n2C4.f7003n.b(strC, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
                        p11 = (P8) n8G.p();
                        if (TextUtils.isEmpty(string)) {
                            P8 p112 = (P8) n8F.p();
                            e().g();
                            m0();
                            n8F2 = P8.F();
                            c().f7003n.b(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                            n8F2.m();
                            ((P8) n8F2.f17495b).L(string);
                            it3 = p112.y().iterator();
                            while (it3.hasNext()) {
                                R8 r19 = (R8) it3.next();
                                Q8 q8E3 = R8.e0();
                                String strX4 = r19.X();
                                q8E3.m();
                                Iterator it10 = it3;
                                ((R8) q8E3.f17495b).b1(strX4);
                                int iU3 = r19.U0();
                                q8E3.m();
                                ((R8) q8E3.f17495b).q1(iU3);
                                n8F2.m();
                                ((P8) n8F2.f17495b).I((R8) q8E3.p());
                                it3 = it10;
                            }
                            P8 p113 = (P8) n8F2.p();
                            C1151o3 c1151o7 = c1053b6.f7088b.f7505a;
                            V(c1151o7);
                            c1151o7.g();
                            c1151o7.m(str);
                            str4 = (String) c1151o7.f7474m.get(str);
                            if (TextUtils.isEmpty(str4)) {
                                Uri uri4 = Uri.parse((String) C1198v2.f7764s.a(null));
                                Uri.Builder builderBuildUpon4 = uri4.buildUpon();
                                String authority4 = uri4.getAuthority();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(authority4).length());
                                sb5.append(str4);
                                sb5.append('.');
                                sb5.append(authority4);
                                builderBuildUpon4.authority(sb5.toString());
                                String string5 = builderBuildUpon4.build().toString();
                                if (z11) {
                                    zzhcVar5 = zzhc.GOOGLE_SIGNAL_PENDING;
                                } else {
                                    zzhcVar5 = zzhc.GOOGLE_SIGNAL;
                                }
                                c1045a7 = new C1045a6(string5, Collections.emptyMap(), zzhcVar5, null);
                            } else {
                                String str8 = (String) C1198v2.f7764s.a(null);
                                if (z11) {
                                    zzhcVar4 = zzhc.GOOGLE_SIGNAL_PENDING;
                                } else {
                                    zzhcVar4 = zzhc.GOOGLE_SIGNAL;
                                }
                                c1045a7 = new C1045a6(str8, Collections.emptyMap(), zzhcVar4, null);
                            }
                            arrayList2.add(Pair.create(p113, c1045a7));
                        } else {
                            zzhcVar3 = zzhcVar3;
                        }
                        if (z11) {
                            n10 = (N8) p11.p();
                            while (i11 < p11.z()) {
                                Q8 q15 = (Q8) p11.A(i11).p();
                                q15.m();
                                ((R8) q15.f17495b).q0();
                                q15.m();
                                ((R8) q15.f17495b).t1(j10);
                                n10.m();
                                ((P8) n10.f17495b).H(i11, (R8) q15.p());
                            }
                            arrayList2.add(Pair.create((P8) n10.p(), c1045a6));
                            q(arrayList);
                            y(false, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, str, arrayList2, null);
                            str3 = c1045a6.f7218a;
                            if (t(str, str3)) {
                                c().f7003n.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                                return;
                            }
                            c().f7003n.b(str, "[sgtm] Sending sgtm batches available notification to app");
                            intent = new Intent();
                            intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            intent.setPackage(str);
                            context = c1178s3.f7575a;
                            if (Build.VERSION.SDK_INT < 34) {
                                context.sendBroadcast(intent);
                                return;
                            } else {
                                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                return;
                            }
                        }
                        p10 = p11;
                    } else {
                        zzhcVar2 = zzhcVar2;
                        zzhcVar3 = zzhcVar3;
                    }
                    s10 = this.f7506b;
                    V(s10);
                    if (s10.l()) {
                        return;
                    }
                    if (Log.isLoggable(c().r(), 2)) {
                        V(t6Var);
                        strJ = t6Var.J(p10);
                    } else {
                        strJ = null;
                    }
                    k0();
                    byte[] bArrB4 = p10.b();
                    q(arrayList);
                    if (f0().q(null, C1198v2.f7695Q0)) {
                        e().g();
                        i12 = 0;
                        iA2 = 0;
                        while (r4.hasNext()) {
                            if (r17.z0() <= 0) {
                                i12++;
                                iA2 += r17.a2();
                            }
                        }
                        T(i12, iA2, str, "sgtm");
                    }
                    this.f7513i.f6962i.b(j10);
                    c().f7003n.d("Uploading data. app, uncompressed size, data", str, Integer.valueOf(bArrB4.length), strJ);
                    this.f7526v = true;
                    V(s10);
                    s10.m(str, c1045a6, p10, new C1069d6(this, str, arrayList2));
                }
            } catch (Throwable th) {
                th = th;
                r10 = z16;
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (SQLiteException e16) {
            e = e16;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            r10 = 0;
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
        if (listEmptyList.isEmpty()) {
            c().f7003n.b(str, "No bundles to upload. appId");
            return;
        }
        if (f0().q(str, C1198v2.f7686M)) {
            e().g();
            if (this.f7530z != null) {
                c().f7003n.a("Uploading requested multiple times");
                return;
            }
        }
        c1945x6A = a(str);
        zzfgVar = zzfg.AD_STORAGE;
        if (c1945x6A.j(zzfgVar)) {
            it5 = listEmptyList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    strE2 = null;
                    break;
                }
                r12 = (R8) ((Pair) it5.next()).first;
                if (!r12.E().isEmpty()) {
                    strE2 = r12.E();
                    break;
                }
            }
            if (strE2 != null) {
                while (i13 < listEmptyList.size()) {
                    r11 = (R8) ((Pair) listEmptyList.get(i13)).first;
                    if (r11.E().isEmpty() && !r11.E().equals(strE2)) {
                        listEmptyList = listEmptyList.subList(0, i13);
                        break;
                    }
                }
            }
        }
        n8F = P8.F();
        size = listEmptyList.size();
        arrayList = new ArrayList(listEmptyList.size());
        if ("1".equals(f0().f7439d.a(str, "gaia_collection_enabled")) || !a(str).j(zzfgVar)) {
            z10 = false;
        } else {
            z10 = true;
        }
        zJ = a(str).j(zzfgVar);
        zJ2 = a(str).j(zzfg.ANALYTICS_STORAGE);
        ((InterfaceC1622e4) C1605d4.f17956b.f17957a.f20515a).getClass();
        zQ = f0().q(str, C1198v2.f7685L0);
        c1053b6 = this.f7514j;
        c1045a6I = c1053b6.i(str);
        i10 = 0;
        while (true) {
            c1151o3 = this.f7505a;
            t6Var = this.f7511g;
            c1178s3 = this.f7517m;
            if (i10 >= size) {
                break;
                break;
            }
            int i112 = size;
            q10 = (Q8) ((R8) ((Pair) listEmptyList.get(i10)).first).p();
            List list3 = listEmptyList;
            arrayList.add((Long) ((Pair) listEmptyList.get(i10)).second);
            f0().m();
            q10.m();
            ((R8) q10.f17495b).G1();
            q10.m();
            c1045a8 = c1045a6I;
            int i113 = i10;
            ((R8) q10.f17495b).p0(j10);
            c1178s3.getClass();
            q10.m();
            ((R8) q10.f17495b).S1();
            if (!z10) {
                if (!((R8) q10.f17495b).X().isEmpty()) {
                    c().f7003n.b(str, "dsid is cleared since it's not enabled to upload");
                }
                q10.m();
                ((R8) q10.f17495b).c1();
            }
            if (!zJ) {
                q10.m();
                ((R8) q10.f17495b).I1();
                q10.m();
                ((R8) q10.f17495b).K1();
            }
            if (!zJ2) {
                q10.m();
                ((R8) q10.f17495b).M1();
            }
            V(c1151o3);
            c1151o3.g();
            c1151o3.m(str);
            aVar = c1151o3.f7466e;
            set = (Set) aVar.get(str);
            if (set != null) {
                q10.m();
                ((R8) q10.f17495b).k1(set);
            }
            V(c1151o3);
            c1151o3.g();
            c1151o3.m(str);
            if (aVar.get(str) != null) {
                z12 = z10;
                if (((Set) aVar.get(str)).contains("device_model") || ((Set) aVar.get(str)).contains("device_info")) {
                    q10.m();
                    ((R8) q10.f17495b).z1();
                }
            } else {
                z12 = z10;
            }
            V(c1151o3);
            c1151o3.g();
            c1151o3.m(str);
            if (aVar.get(str) == null && (((Set) aVar.get(str)).contains("os_version") || ((Set) aVar.get(str)).contains("device_info"))) {
                String strQ2 = ((R8) q10.f17495b).q2();
                if (!TextUtils.isEmpty(strQ2) && (iIndexOf = strQ2.indexOf(".")) != -1) {
                    String strSubstring = strQ2.substring(0, iIndexOf);
                    q10.m();
                    ((R8) q10.f17495b).x1(strSubstring);
                }
            }
            V(c1151o3);
            c1151o3.g();
            c1151o3.m(str);
            if (aVar.get(str) != null && ((Set) aVar.get(str)).contains("user_id") && (iU = t6.U(q10, "_id")) != -1) {
                q10.m();
                ((R8) q10.f17495b).o0(iU);
            }
            V(c1151o3);
            c1151o3.g();
            c1151o3.m(str);
            if (aVar.get(str) != null && ((Set) aVar.get(str)).contains("google_signals")) {
                if (!((R8) q10.f17495b).X().isEmpty()) {
                    c().f7003n.b(str, "dsid is cleared due to data control");
                }
                q10.m();
                ((R8) q10.f17495b).c1();
            }
            V(c1151o3);
            c1151o3.g();
            c1151o3.m(str);
            if (aVar.get(str) == null && ((Set) aVar.get(str)).contains("app_instance_id")) {
                q10.m();
                ((R8) q10.f17495b).M1();
                if (a(str).j(zzfg.ANALYTICS_STORAGE)) {
                    HashMap map = this.f7498E;
                    C1125k6 c1125k6 = (C1125k6) map.get(str);
                    if (c1125k6 != null) {
                        t6Var2 = t6Var;
                        long jN = f0().n(str, C1198v2.f7767t0) + c1125k6.f7420b;
                        d().getClass();
                        if (jN < SystemClock.elapsedRealtime()) {
                        }
                        q10.m();
                        ((R8) q10.f17495b).l1(c1125k6.f7419a);
                    } else {
                        t6Var2 = t6Var;
                    }
                    c1125k6 = new C1125k6((p6) this, (byte[]) null);
                    map.put(str, c1125k6);
                    q10.m();
                    ((R8) q10.f17495b).l1(c1125k6.f7419a);
                } else {
                    t6Var2 = t6Var;
                }
            } else {
                t6Var2 = t6Var;
            }
            V(c1151o3);
            c1151o3.g();
            c1151o3.m(str);
            if (aVar.get(str) != null && ((Set) aVar.get(str)).contains("enhanced_user_id")) {
                q10.m();
                ((R8) q10.f17495b).j1();
            }
            if (!zQ) {
                q10.m();
                ((R8) q10.f17495b).j1();
            }
            if (!zJ2) {
                q10.m();
                ((R8) q10.f17495b).U1();
            }
            strE = ((R8) q10.f17495b).E();
            if (TextUtils.isEmpty(strE) || strE.equals("00000000-0000-0000-0000-000000000000")) {
                arrayList4 = new ArrayList(q10.X());
                it4 = arrayList4.iterator();
                z13 = false;
                z14 = false;
                lValueOf = null;
                lValueOf2 = null;
                while (it4.hasNext()) {
                    f10 = (F8) it4.next();
                    zJ2 = zJ2;
                    if ("_fx".equals(f10.E())) {
                        it4.remove();
                        z13 = true;
                    } else if ("_f".equals(f10.E())) {
                        k0();
                        j8U = t6.u(f10, "_pfo");
                        if (j8U != null) {
                            lValueOf = Long.valueOf(j8U.D());
                        }
                        k0();
                        j8U2 = t6.u(f10, "_uwa");
                        if (j8U2 != null) {
                            lValueOf2 = Long.valueOf(j8U2.D());
                        }
                    } else {
                        zJ2 = zJ2;
                    }
                    z14 = true;
                }
                z15 = zJ2;
                if (z13) {
                    q10.m();
                    ((R8) q10.f17495b).k0();
                    q10.m();
                    ((R8) q10.f17495b).j0(arrayList4);
                }
                if (z14) {
                    v(q10.z(), true, lValueOf, lValueOf2);
                }
            } else {
                z15 = zJ2;
            }
            if (q10.Y() == 0) {
                c1045a9 = c1045a8;
            } else {
                if (f0().q(str, C1198v2.f7779z0)) {
                    byte[] bArrB5 = ((R8) q10.p()).b();
                    V(t6Var2);
                    long jR3 = t6Var2.R(bArrB5);
                    q10.m();
                    ((R8) q10.f17495b).g1(jR3);
                }
                c1045a9 = c1045a8;
                c1610d9 = c1045a9.f7221d;
                if (c1610d9 != null) {
                    q10.m();
                    ((R8) q10.f17495b).s1(c1610d9);
                }
                n8F.m();
                ((P8) n8F.f17495b).I((R8) q10.p());
            }
            i10 = i113 + 1;
            c1045a6I = c1045a9;
            size = i112;
            listEmptyList = list3;
            zJ = zJ;
            z10 = z12;
            zJ2 = z15;
        }
        c1045a6 = c1045a6I;
        if (((P8) n8F.f17495b).z() == 0) {
            q(arrayList);
            y(false, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, str, Collections.emptyList(), null);
            return;
        }
        p10 = (P8) n8F.p();
        arrayList2 = new ArrayList();
        zzhcVar = zzhc.SGTM_CLIENT;
        zzhcVar2 = c1045a6.f7220c;
        if (zzhcVar2 == zzhcVar) {
            z11 = true;
        } else {
            z11 = false;
        }
        zzhcVar3 = zzhc.SGTM;
        if (zzhcVar2 == zzhcVar3) {
            it = ((P8) n8F.p()).y().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((R8) it.next()).W()) {
                        string = UUID.randomUUID().toString();
                        break;
                    }
                } else {
                    string = null;
                    break;
                }
            }
            P8 p114 = (P8) n8F.p();
            e().g();
            m0();
            n8G = P8.G(p114);
            if (!TextUtils.isEmpty(string)) {
                n8G.m();
                ((P8) n8G.f17495b).L(string);
            }
            V(c1151o3);
            c1151o3.g();
            c1151o3.m(str);
            str2 = (String) c1151o3.f7474m.get(str);
            if (!TextUtils.isEmpty(str2)) {
                n8G.m();
                ((P8) n8G.f17495b).M(str2);
            }
            arrayList3 = new ArrayList();
            while (it2.hasNext()) {
                Q8 q8F4 = R8.f0((R8) it2.next());
                q8F4.m();
                ((R8) q8F4.f17495b).c1();
                arrayList3.add((R8) q8F4.p());
            }
            n8G.m();
            ((P8) n8G.f17495b).K();
            n8G.m();
            ((P8) n8G.f17495b).J(arrayList3);
            N2 n2C5 = c();
            if (TextUtils.isEmpty(string)) {
                strC = "null";
            } else {
                strC = ((P8) n8G.f17495b).C();
            }
            n2C5.f7003n.b(strC, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
            p11 = (P8) n8G.p();
            if (TextUtils.isEmpty(string)) {
                P8 p115 = (P8) n8F.p();
                e().g();
                m0();
                n8F2 = P8.F();
                c().f7003n.b(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                n8F2.m();
                ((P8) n8F2.f17495b).L(string);
                it3 = p115.y().iterator();
                while (it3.hasNext()) {
                    R8 r110 = (R8) it3.next();
                    Q8 q8E4 = R8.e0();
                    String strX5 = r110.X();
                    q8E4.m();
                    Iterator it11 = it3;
                    ((R8) q8E4.f17495b).b1(strX5);
                    int iU4 = r110.U0();
                    q8E4.m();
                    ((R8) q8E4.f17495b).q1(iU4);
                    n8F2.m();
                    ((P8) n8F2.f17495b).I((R8) q8E4.p());
                    it3 = it11;
                }
                P8 p116 = (P8) n8F2.p();
                C1151o3 c1151o8 = c1053b6.f7088b.f7505a;
                V(c1151o8);
                c1151o8.g();
                c1151o8.m(str);
                str4 = (String) c1151o8.f7474m.get(str);
                if (TextUtils.isEmpty(str4)) {
                    Uri uri5 = Uri.parse((String) C1198v2.f7764s.a(null));
                    Uri.Builder builderBuildUpon5 = uri5.buildUpon();
                    String authority5 = uri5.getAuthority();
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(authority5).length());
                    sb6.append(str4);
                    sb6.append('.');
                    sb6.append(authority5);
                    builderBuildUpon5.authority(sb6.toString());
                    String string6 = builderBuildUpon5.build().toString();
                    if (z11) {
                        zzhcVar5 = zzhc.GOOGLE_SIGNAL_PENDING;
                    } else {
                        zzhcVar5 = zzhc.GOOGLE_SIGNAL;
                    }
                    c1045a7 = new C1045a6(string6, Collections.emptyMap(), zzhcVar5, null);
                } else {
                    String str9 = (String) C1198v2.f7764s.a(null);
                    if (z11) {
                        zzhcVar4 = zzhc.GOOGLE_SIGNAL_PENDING;
                    } else {
                        zzhcVar4 = zzhc.GOOGLE_SIGNAL;
                    }
                    c1045a7 = new C1045a6(str9, Collections.emptyMap(), zzhcVar4, null);
                }
                arrayList2.add(Pair.create(p116, c1045a7));
            } else {
                zzhcVar3 = zzhcVar3;
            }
            if (z11) {
                n10 = (N8) p11.p();
                while (i11 < p11.z()) {
                    Q8 q16 = (Q8) p11.A(i11).p();
                    q16.m();
                    ((R8) q16.f17495b).q0();
                    q16.m();
                    ((R8) q16.f17495b).t1(j10);
                    n10.m();
                    ((P8) n10.f17495b).H(i11, (R8) q16.p());
                }
                arrayList2.add(Pair.create((P8) n10.p(), c1045a6));
                q(arrayList);
                y(false, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, str, arrayList2, null);
                str3 = c1045a6.f7218a;
                if (t(str, str3)) {
                    c().f7003n.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                    return;
                }
                c().f7003n.b(str, "[sgtm] Sending sgtm batches available notification to app");
                intent = new Intent();
                intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                intent.setPackage(str);
                context = c1178s3.f7575a;
                if (Build.VERSION.SDK_INT < 34) {
                    context.sendBroadcast(intent);
                    return;
                } else {
                    context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                    return;
                }
            }
            p10 = p11;
        } else if (z11) {
            z11 = true;
            it = ((P8) n8F.p()).y().iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((R8) it.next()).W()) {
                        string = UUID.randomUUID().toString();
                        break;
                    }
                } else {
                    string = null;
                    break;
                }
            }
            P8 p117 = (P8) n8F.p();
            e().g();
            m0();
            n8G = P8.G(p117);
            if (!TextUtils.isEmpty(string)) {
                n8G.m();
                ((P8) n8G.f17495b).L(string);
            }
            V(c1151o3);
            c1151o3.g();
            c1151o3.m(str);
            str2 = (String) c1151o3.f7474m.get(str);
            if (!TextUtils.isEmpty(str2)) {
                n8G.m();
                ((P8) n8G.f17495b).M(str2);
            }
            arrayList3 = new ArrayList();
            while (it2.hasNext()) {
                Q8 q8F5 = R8.f0((R8) it2.next());
                q8F5.m();
                ((R8) q8F5.f17495b).c1();
                arrayList3.add((R8) q8F5.p());
            }
            n8G.m();
            ((P8) n8G.f17495b).K();
            n8G.m();
            ((P8) n8G.f17495b).J(arrayList3);
            N2 n2C6 = c();
            if (TextUtils.isEmpty(string)) {
                strC = "null";
            } else {
                strC = ((P8) n8G.f17495b).C();
            }
            n2C6.f7003n.b(strC, "[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ");
            p11 = (P8) n8G.p();
            if (TextUtils.isEmpty(string)) {
                P8 p118 = (P8) n8F.p();
                e().g();
                m0();
                n8F2 = P8.F();
                c().f7003n.b(string, "[sgtm] Processing Google Signal, sgtmJoinId:");
                n8F2.m();
                ((P8) n8F2.f17495b).L(string);
                it3 = p118.y().iterator();
                while (it3.hasNext()) {
                    R8 r111 = (R8) it3.next();
                    Q8 q8E5 = R8.e0();
                    String strX6 = r111.X();
                    q8E5.m();
                    Iterator it12 = it3;
                    ((R8) q8E5.f17495b).b1(strX6);
                    int iU5 = r111.U0();
                    q8E5.m();
                    ((R8) q8E5.f17495b).q1(iU5);
                    n8F2.m();
                    ((P8) n8F2.f17495b).I((R8) q8E5.p());
                    it3 = it12;
                }
                P8 p119 = (P8) n8F2.p();
                C1151o3 c1151o9 = c1053b6.f7088b.f7505a;
                V(c1151o9);
                c1151o9.g();
                c1151o9.m(str);
                str4 = (String) c1151o9.f7474m.get(str);
                if (TextUtils.isEmpty(str4)) {
                    Uri uri6 = Uri.parse((String) C1198v2.f7764s.a(null));
                    Uri.Builder builderBuildUpon6 = uri6.buildUpon();
                    String authority6 = uri6.getAuthority();
                    StringBuilder sb7 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(authority6).length());
                    sb7.append(str4);
                    sb7.append('.');
                    sb7.append(authority6);
                    builderBuildUpon6.authority(sb7.toString());
                    String string7 = builderBuildUpon6.build().toString();
                    if (z11) {
                        zzhcVar5 = zzhc.GOOGLE_SIGNAL_PENDING;
                    } else {
                        zzhcVar5 = zzhc.GOOGLE_SIGNAL;
                    }
                    c1045a7 = new C1045a6(string7, Collections.emptyMap(), zzhcVar5, null);
                } else {
                    String str10 = (String) C1198v2.f7764s.a(null);
                    if (z11) {
                        zzhcVar4 = zzhc.GOOGLE_SIGNAL_PENDING;
                    } else {
                        zzhcVar4 = zzhc.GOOGLE_SIGNAL;
                    }
                    c1045a7 = new C1045a6(str10, Collections.emptyMap(), zzhcVar4, null);
                }
                arrayList2.add(Pair.create(p119, c1045a7));
            } else {
                zzhcVar3 = zzhcVar3;
            }
            if (z11) {
                n10 = (N8) p11.p();
                while (i11 < p11.z()) {
                    Q8 q17 = (Q8) p11.A(i11).p();
                    q17.m();
                    ((R8) q17.f17495b).q0();
                    q17.m();
                    ((R8) q17.f17495b).t1(j10);
                    n10.m();
                    ((P8) n10.f17495b).H(i11, (R8) q17.p());
                }
                arrayList2.add(Pair.create((P8) n10.p(), c1045a6));
                q(arrayList);
                y(false, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, str, arrayList2, null);
                str3 = c1045a6.f7218a;
                if (t(str, str3)) {
                    c().f7003n.c(str, str3, "[sgtm] sgtm destination is not ready. appId, url");
                    return;
                }
                c().f7003n.b(str, "[sgtm] Sending sgtm batches available notification to app");
                intent = new Intent();
                intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                intent.setPackage(str);
                context = c1178s3.f7575a;
                if (Build.VERSION.SDK_INT < 34) {
                    context.sendBroadcast(intent);
                    return;
                } else {
                    context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                    return;
                }
            }
            p10 = p11;
        } else {
            zzhcVar2 = zzhcVar2;
            zzhcVar3 = zzhcVar3;
        }
        s10 = this.f7506b;
        V(s10);
        if (s10.l()) {
            return;
        }
        if (Log.isLoggable(c().r(), 2)) {
            V(t6Var);
            strJ = t6Var.J(p10);
        } else {
            strJ = null;
        }
        k0();
        byte[] bArrB6 = p10.b();
        q(arrayList);
        if (f0().q(null, C1198v2.f7695Q0) && f0().q(null, C1198v2.f7716a1) && zzhcVar2 == zzhcVar3) {
            e().g();
            i12 = 0;
            iA2 = 0;
            while (r4.hasNext()) {
                if (r17.z0() <= 0) {
                    i12++;
                    iA2 += r17.a2();
                }
            }
            T(i12, iA2, str, "sgtm");
        }
        this.f7513i.f6962i.b(j10);
        c().f7003n.d("Uploading data. app, uncompressed size, data", str, Integer.valueOf(bArrB6.length), strJ);
        this.f7526v = true;
        V(s10);
        s10.m(str, c1045a6, p10, new C1069d6(this, str, arrayList2));
    }

    public final boolean t(String str, String str2) {
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C1097h2 c1097h2N0 = g10.n0(str);
        HashMap map = this.f7499F;
        if (c1097h2N0 != null && l0().O(str, c1097h2N0.G())) {
            map.remove(str2);
            return true;
        }
        l6 l6Var = (l6) map.get(str2);
        if (l6Var == null) {
            return true;
        }
        l6Var.f7434a.d().getClass();
        return System.currentTimeMillis() >= l6Var.f7436c;
    }

    public final void u(String str) {
        P8 p10;
        Dc.a.o(this);
        this.f7527w = true;
        try {
            C1178s3 c1178s3 = this.f7517m;
            c1178s3.getClass();
            Boolean bool = c1178s3.q().f6901e;
            if (bool == null) {
                c().f6998i.a("Upload data called on the client side before use of service was decided");
            } else if (bool.booleanValue()) {
                c().f6995f.a("Upload called in the client side when service should be used");
            } else if (this.f7520p > 0) {
                O();
            } else {
                S2 s10 = this.f7506b;
                V(s10);
                if (s10.l()) {
                    com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
                    V(g10);
                    if (g10.r(str)) {
                        com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                        V(g11);
                        C3247p.e(str);
                        g11.g();
                        g11.i();
                        List listQ = g11.q(str, V5.t(zzhc.GOOGLE_SIGNAL), 1);
                        s6 s6Var = listQ.isEmpty() ? null : (s6) listQ.get(0);
                        if (s6Var != null && (p10 = s6Var.f7613c) != null) {
                            c().f7003n.d("[sgtm] Uploading data from upload queue. appId, type, url", str, s6Var.f7616f, s6Var.f7614d);
                            byte[] bArrB = p10.b();
                            if (Log.isLoggable(c().r(), 2)) {
                                t6 t6Var = this.f7511g;
                                V(t6Var);
                                c().f7003n.d("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(bArrB.length), t6Var.J(p10));
                            }
                            C1045a6 c1045a6 = new C1045a6(s6Var.f7614d, s6Var.f7615e, s6Var.f7616f, null);
                            this.f7526v = true;
                            S2 s11 = this.f7506b;
                            V(s11);
                            s11.m(str, c1045a6, p10, new C1077e6(this, str, s6Var));
                        }
                    } else {
                        c().f7003n.b(str, "[sgtm] Upload queue has no batches for appId");
                    }
                } else {
                    c().f7003n.a("Network not connected, ignoring upload request");
                    O();
                }
            }
        } finally {
            this.f7527w = false;
            P();
        }
    }

    public final void v(String str, boolean z10, Long l9, Long l10) {
        com.google.android.gms.internal.measurement.G6 g10 = this.f7507c;
        V(g10);
        C1097h2 c1097h2N0 = g10.n0(str);
        if (c1097h2N0 != null) {
            C1178s3 c1178s3 = c1097h2N0.f7329a;
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            v10.g();
            c1097h2N0.f7326U |= c1097h2N0.f7353y != z10;
            c1097h2N0.f7353y = z10;
            V6 v11 = c1178s3.f7581g;
            C1178s3.m(v11);
            v11.g();
            c1097h2N0.f7326U |= !Objects.equals(c1097h2N0.f7354z, l9);
            c1097h2N0.f7354z = l9;
            V6 v12 = c1178s3.f7581g;
            C1178s3.m(v12);
            v12.g();
            c1097h2N0.f7326U |= !Objects.equals(c1097h2N0.f7306A, l10);
            c1097h2N0.f7306A = l10;
            if (c1097h2N0.o()) {
                com.google.android.gms.internal.measurement.G6 g11 = this.f7507c;
                V(g11);
                g11.m(c1097h2N0, false);
            }
        }
    }

    public final void w(String str, I8 i10, Bundle bundle, String str2) {
        int iL;
        List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si", "deep_link_url"));
        if (z6.N(((J8) i10.f17495b).z()) || z6.N(str)) {
            iL = f0().l(str2, true);
        } else {
            C1133m c1133mF0 = f0();
            c1133mF0.getClass();
            iL = Math.max(Math.min(c1133mF0.o(str2, C1198v2.f7761q0), 500), 100);
        }
        long j10 = iL;
        long jCodePointCount = ((J8) i10.f17495b).B().codePointCount(0, ((J8) i10.f17495b).B().length());
        l0();
        String strZ = ((J8) i10.f17495b).z();
        f0();
        String strQ = z6.q(40, strZ, true);
        if (jCodePointCount <= j10 || listUnmodifiableList.contains(((J8) i10.f17495b).z())) {
            return;
        }
        if ("_ev".equals(((J8) i10.f17495b).z())) {
            l0();
            bundle.putString("_ev", z6.q(f0().l(str2, true), ((J8) i10.f17495b).B(), true));
            return;
        }
        c().f7000k.c(strQ, Long.valueOf(jCodePointCount), "Param value is too long; discarded. Name, value length");
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strQ);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(((J8) i10.f17495b).z());
    }

    public final boolean x(E8 e10) {
        ArrayList arrayList = new ArrayList(e10.s());
        int i10 = -1;
        int i11 = -1;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            if ("value".equals(((J8) arrayList.get(i12)).z())) {
                i10 = i12;
            } else if ("currency".equals(((J8) arrayList.get(i12)).z())) {
                i11 = i12;
            }
        }
        if (i10 == -1) {
            if (!"_iap".equals(e10.y())) {
                return true;
            }
            D(e10, "_c");
            C(e10, 18, "value");
            return false;
        }
        if (!((J8) arrayList.get(i10)).C() && !((J8) arrayList.get(i10)).G()) {
            c().f7000k.a("Value must be specified with a numeric type.");
            e10.x(i10);
            D(e10, "_c");
            C(e10, 18, "value");
            return false;
        }
        if (i11 != -1) {
            String strB = ((J8) arrayList.get(i11)).B();
            if (strB.length() == 3) {
                int iCharCount = 0;
                while (iCharCount < strB.length()) {
                    int iCodePointAt = strB.codePointAt(iCharCount);
                    if (Character.isLetter(iCodePointAt)) {
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return true;
            }
        }
        c().f7000k.a("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
        e10.x(i10);
        D(e10, "_c");
        C(e10, 19, "currency");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c0 A[Catch: SQLiteException -> 0x00be, all -> 0x02d1, TryCatch #5 {SQLiteException -> 0x00be, blocks: (B:26:0x00ab, B:30:0x00c1, B:32:0x00cf, B:35:0x00eb, B:99:0x02ad, B:101:0x02c0, B:103:0x02cb, B:113:0x02ed, B:107:0x02d4, B:109:0x02dd, B:111:0x02e3, B:112:0x02e7, B:115:0x02f1, B:116:0x02f9, B:34:0x00e0), top: B:130:0x00ab, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x02cb A[Catch: SQLiteException -> 0x00be, all -> 0x02d1, TryCatch #5 {SQLiteException -> 0x00be, blocks: (B:26:0x00ab, B:30:0x00c1, B:32:0x00cf, B:35:0x00eb, B:99:0x02ad, B:101:0x02c0, B:103:0x02cb, B:113:0x02ed, B:107:0x02d4, B:109:0x02dd, B:111:0x02e3, B:112:0x02e7, B:115:0x02f1, B:116:0x02f9, B:34:0x00e0), top: B:130:0x00ab, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x02d4 A[Catch: SQLiteException -> 0x00be, all -> 0x02d1, TryCatch #5 {SQLiteException -> 0x00be, blocks: (B:26:0x00ab, B:30:0x00c1, B:32:0x00cf, B:35:0x00eb, B:99:0x02ad, B:101:0x02c0, B:103:0x02cb, B:113:0x02ed, B:107:0x02d4, B:109:0x02dd, B:111:0x02e3, B:112:0x02e7, B:115:0x02f1, B:116:0x02f9, B:34:0x00e0), top: B:130:0x00ab, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02dd A[Catch: SQLiteException -> 0x00be, all -> 0x02d1, TryCatch #5 {SQLiteException -> 0x00be, blocks: (B:26:0x00ab, B:30:0x00c1, B:32:0x00cf, B:35:0x00eb, B:99:0x02ad, B:101:0x02c0, B:103:0x02cb, B:113:0x02ed, B:107:0x02d4, B:109:0x02dd, B:111:0x02e3, B:112:0x02e7, B:115:0x02f1, B:116:0x02f9, B:34:0x00e0), top: B:130:0x00ab, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02e7 A[Catch: SQLiteException -> 0x00be, all -> 0x02d1, TryCatch #5 {SQLiteException -> 0x00be, blocks: (B:26:0x00ab, B:30:0x00c1, B:32:0x00cf, B:35:0x00eb, B:99:0x02ad, B:101:0x02c0, B:103:0x02cb, B:113:0x02ed, B:107:0x02d4, B:109:0x02dd, B:111:0x02e3, B:112:0x02e7, B:115:0x02f1, B:116:0x02f9, B:34:0x00e0), top: B:130:0x00ab, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0173 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0096 A[Catch: all -> 0x02d1, PHI: r0
      0x0096: PHI (r0v4 int) = (r0v0 int), (r0v40 int) binds: [B:10:0x002b, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x02d1, blocks: (B:9:0x0019, B:24:0x0096, B:30:0x00c1, B:35:0x00eb, B:99:0x02ad, B:101:0x02c0, B:103:0x02cb, B:113:0x02ed, B:107:0x02d4, B:109:0x02dd, B:111:0x02e3, B:112:0x02e7, B:115:0x02f1, B:116:0x02f9, B:34:0x00e0, B:117:0x02fa, B:26:0x00ab, B:32:0x00cf), top: B:127:0x0019, inners: #5 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00cf A[Catch: all -> 0x0013, SQLiteException -> 0x00be, TRY_ENTER, TRY_LEAVE, TryCatch #5 {SQLiteException -> 0x00be, blocks: (B:26:0x00ab, B:30:0x00c1, B:32:0x00cf, B:35:0x00eb, B:99:0x02ad, B:101:0x02c0, B:103:0x02cb, B:113:0x02ed, B:107:0x02d4, B:109:0x02dd, B:111:0x02e3, B:112:0x02e7, B:115:0x02f1, B:116:0x02f9, B:34:0x00e0), top: B:130:0x00ab, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0 A[Catch: SQLiteException -> 0x00be, all -> 0x02d1, TRY_ENTER, TryCatch #5 {SQLiteException -> 0x00be, blocks: (B:26:0x00ab, B:30:0x00c1, B:32:0x00cf, B:35:0x00eb, B:99:0x02ad, B:101:0x02c0, B:103:0x02cb, B:113:0x02ed, B:107:0x02d4, B:109:0x02dd, B:111:0x02e3, B:112:0x02e7, B:115:0x02f1, B:116:0x02f9, B:34:0x00e0), top: B:130:0x00ab, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0104 A[Catch: all -> 0x0169, TryCatch #4 {all -> 0x0169, blocks: (B:36:0x00f3, B:37:0x00fc, B:39:0x0104, B:41:0x011b, B:43:0x0126, B:44:0x012a, B:48:0x014e, B:50:0x0158, B:54:0x016c, B:55:0x0173, B:57:0x0179, B:59:0x018f, B:61:0x01a5, B:62:0x01a9, B:64:0x01c1, B:68:0x01d1, B:69:0x01e3, B:71:0x01e9, B:72:0x01f5, B:73:0x01fa, B:75:0x0214, B:77:0x023a, B:78:0x0249, B:79:0x024d, B:81:0x0253, B:82:0x025a, B:83:0x0275, B:86:0x0280, B:87:0x0287, B:89:0x0289, B:90:0x0297, B:92:0x0299, B:94:0x029d, B:97:0x02a4, B:98:0x02a5), top: B:129:0x00f3, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0126 A[Catch: all -> 0x0169, TryCatch #4 {all -> 0x0169, blocks: (B:36:0x00f3, B:37:0x00fc, B:39:0x0104, B:41:0x011b, B:43:0x0126, B:44:0x012a, B:48:0x014e, B:50:0x0158, B:54:0x016c, B:55:0x0173, B:57:0x0179, B:59:0x018f, B:61:0x01a5, B:62:0x01a9, B:64:0x01c1, B:68:0x01d1, B:69:0x01e3, B:71:0x01e9, B:72:0x01f5, B:73:0x01fa, B:75:0x0214, B:77:0x023a, B:78:0x0249, B:79:0x024d, B:81:0x0253, B:82:0x025a, B:83:0x0275, B:86:0x0280, B:87:0x0287, B:89:0x0289, B:90:0x0297, B:92:0x0299, B:94:0x029d, B:97:0x02a4, B:98:0x02a5), top: B:129:0x00f3, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x014a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0179 A[Catch: all -> 0x0169, TryCatch #4 {all -> 0x0169, blocks: (B:36:0x00f3, B:37:0x00fc, B:39:0x0104, B:41:0x011b, B:43:0x0126, B:44:0x012a, B:48:0x014e, B:50:0x0158, B:54:0x016c, B:55:0x0173, B:57:0x0179, B:59:0x018f, B:61:0x01a5, B:62:0x01a9, B:64:0x01c1, B:68:0x01d1, B:69:0x01e3, B:71:0x01e9, B:72:0x01f5, B:73:0x01fa, B:75:0x0214, B:77:0x023a, B:78:0x0249, B:79:0x024d, B:81:0x0253, B:82:0x025a, B:83:0x0275, B:86:0x0280, B:87:0x0287, B:89:0x0289, B:90:0x0297, B:92:0x0299, B:94:0x029d, B:97:0x02a4, B:98:0x02a5), top: B:129:0x00f3, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01a5 A[Catch: all -> 0x0169, TryCatch #4 {all -> 0x0169, blocks: (B:36:0x00f3, B:37:0x00fc, B:39:0x0104, B:41:0x011b, B:43:0x0126, B:44:0x012a, B:48:0x014e, B:50:0x0158, B:54:0x016c, B:55:0x0173, B:57:0x0179, B:59:0x018f, B:61:0x01a5, B:62:0x01a9, B:64:0x01c1, B:68:0x01d1, B:69:0x01e3, B:71:0x01e9, B:72:0x01f5, B:73:0x01fa, B:75:0x0214, B:77:0x023a, B:78:0x0249, B:79:0x024d, B:81:0x0253, B:82:0x025a, B:83:0x0275, B:86:0x0280, B:87:0x0287, B:89:0x0289, B:90:0x0297, B:92:0x0299, B:94:0x029d, B:97:0x02a4, B:98:0x02a5), top: B:129:0x00f3, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0214 A[Catch: all -> 0x0169, TryCatch #4 {all -> 0x0169, blocks: (B:36:0x00f3, B:37:0x00fc, B:39:0x0104, B:41:0x011b, B:43:0x0126, B:44:0x012a, B:48:0x014e, B:50:0x0158, B:54:0x016c, B:55:0x0173, B:57:0x0179, B:59:0x018f, B:61:0x01a5, B:62:0x01a9, B:64:0x01c1, B:68:0x01d1, B:69:0x01e3, B:71:0x01e9, B:72:0x01f5, B:73:0x01fa, B:75:0x0214, B:77:0x023a, B:78:0x0249, B:79:0x024d, B:81:0x0253, B:82:0x025a, B:83:0x0275, B:86:0x0280, B:87:0x0287, B:89:0x0289, B:90:0x0297, B:92:0x0299, B:94:0x029d, B:97:0x02a4, B:98:0x02a5), top: B:129:0x00f3, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x023a A[Catch: all -> 0x0169, TryCatch #4 {all -> 0x0169, blocks: (B:36:0x00f3, B:37:0x00fc, B:39:0x0104, B:41:0x011b, B:43:0x0126, B:44:0x012a, B:48:0x014e, B:50:0x0158, B:54:0x016c, B:55:0x0173, B:57:0x0179, B:59:0x018f, B:61:0x01a5, B:62:0x01a9, B:64:0x01c1, B:68:0x01d1, B:69:0x01e3, B:71:0x01e9, B:72:0x01f5, B:73:0x01fa, B:75:0x0214, B:77:0x023a, B:78:0x0249, B:79:0x024d, B:81:0x0253, B:82:0x025a, B:83:0x0275, B:86:0x0280, B:87:0x0287, B:89:0x0289, B:90:0x0297, B:92:0x0299, B:94:0x029d, B:97:0x02a4, B:98:0x02a5), top: B:129:0x00f3, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0253 A[Catch: all -> 0x0169, TRY_LEAVE, TryCatch #4 {all -> 0x0169, blocks: (B:36:0x00f3, B:37:0x00fc, B:39:0x0104, B:41:0x011b, B:43:0x0126, B:44:0x012a, B:48:0x014e, B:50:0x0158, B:54:0x016c, B:55:0x0173, B:57:0x0179, B:59:0x018f, B:61:0x01a5, B:62:0x01a9, B:64:0x01c1, B:68:0x01d1, B:69:0x01e3, B:71:0x01e9, B:72:0x01f5, B:73:0x01fa, B:75:0x0214, B:77:0x023a, B:78:0x0249, B:79:0x024d, B:81:0x0253, B:82:0x025a, B:83:0x0275, B:86:0x0280, B:87:0x0287, B:89:0x0289, B:90:0x0297, B:92:0x0299, B:94:0x029d, B:97:0x02a4, B:98:0x02a5), top: B:129:0x00f3, inners: #1 }] */
    public final void y(boolean z10, int i10, Throwable th, byte[] bArr, String str, List list, Map map) throws Throwable {
        boolean z11;
        byte[] bArr2;
        Integer numValueOf;
        boolean z12;
        HashMap map2;
        Iterator it;
        Iterator it2;
        List listQ;
        com.google.android.gms.internal.measurement.G6 g10;
        com.google.android.gms.internal.measurement.G6 g11;
        long jLongValue;
        long j10;
        P8 p10;
        C1045a6 c1045a6;
        Map mapEmptyMap;
        P8 p11;
        C1045a6 c1045a7;
        Map mapEmptyMap2;
        long jP;
        int i11 = i10;
        S2 s10 = this.f7506b;
        Dc.a.o(this);
        if (bArr == null) {
            try {
                bArr2 = new byte[0];
            } catch (Throwable th2) {
                th = th2;
                z11 = false;
                this.f7526v = z11;
                P();
                throw th;
            }
        } else {
            bArr2 = bArr;
        }
        try {
            t6 t6Var = this.f7511g;
            V(t6Var);
            t6Var.p(map);
            ArrayList arrayList = this.f7530z;
            C3247p.h(arrayList);
            this.f7530z = null;
            if (z10) {
                if (i11 == 200) {
                    if (th != null) {
                        L2 l9 = c().f7003n;
                        numValueOf = Integer.valueOf(i11);
                        l9.c(numValueOf, Boolean.valueOf(z10), "Network upload successful with code, uploadAttempted");
                        if (z10) {
                            X2 x10 = this.f7513i.f6961h;
                            d().getClass();
                            x10.b(System.currentTimeMillis());
                        }
                        this.f7513i.f6962i.b(0L);
                        O();
                        if (z10) {
                            c().f7003n.c(numValueOf, Integer.valueOf(bArr2.length), "Successful upload. Got network response. code, size");
                        } else {
                            c().f7003n.a("Purged empty bundles");
                        }
                        com.google.android.gms.internal.measurement.G6 g12 = this.f7507c;
                        V(g12);
                        g12.W();
                        map2 = new HashMap();
                        it = list.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            p11 = (P8) pair.first;
                            c1045a7 = (C1045a6) pair.second;
                            if (c1045a7.f7220c != zzhc.SGTM_CLIENT) {
                                com.google.android.gms.internal.measurement.G6 g13 = this.f7507c;
                                V(g13);
                                String str2 = c1045a7.f7218a;
                                mapEmptyMap2 = c1045a7.f7219b;
                                if (mapEmptyMap2 == null) {
                                    mapEmptyMap2 = Collections.emptyMap();
                                }
                                ArrayList arrayList2 = arrayList;
                                jP = g13.p(str, p11, str2, mapEmptyMap2, c1045a7.f7220c, null);
                                if (c1045a7.f7220c == zzhc.GOOGLE_SIGNAL_PENDING) {
                                    map2.put(p11.C(), Long.valueOf(jP));
                                }
                                arrayList = arrayList2;
                            }
                        }
                        ArrayList<Long> arrayList3 = arrayList;
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            Pair pair2 = (Pair) it2.next();
                            p10 = (P8) pair2.first;
                            c1045a6 = (C1045a6) pair2.second;
                            if (c1045a6.f7220c == zzhc.SGTM_CLIENT) {
                                Long l10 = (Long) map2.get(p10.C());
                                com.google.android.gms.internal.measurement.G6 g14 = this.f7507c;
                                V(g14);
                                String str3 = c1045a6.f7218a;
                                mapEmptyMap = c1045a6.f7219b;
                                if (mapEmptyMap == null) {
                                    mapEmptyMap = Collections.emptyMap();
                                }
                                long jP2 = g14.p(str, p10, str3, mapEmptyMap, c1045a6.f7220c, l10);
                                if (!f0().q(null, C1198v2.f7695Q0)) {
                                }
                            }
                        }
                        com.google.android.gms.internal.measurement.G6 g15 = this.f7507c;
                        V(g15);
                        listQ = g15.q(str, V5.t(zzhc.SGTM_CLIENT), 1);
                        if (!listQ.isEmpty()) {
                            j10 = ((s6) listQ.get(0)).f7617g;
                            d().getClass();
                            if (System.currentTimeMillis() > j10 + ((Long) C1198v2.f7692P.a(null)).longValue()) {
                                c().f6998i.c(str, Long.valueOf(j10), "[sgtm] client batches are queued too long. appId, creationTime");
                            }
                        }
                        for (Long l11 : arrayList3) {
                            g11 = this.f7507c;
                            V(g11);
                            jLongValue = l11.longValue();
                            g11.g();
                            g11.i();
                            if (g11.Z().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                                throw new SQLiteException("Deleted fewer rows from queue than expected");
                            }
                        }
                        com.google.android.gms.internal.measurement.G6 g16 = this.f7507c;
                        V(g16);
                        g16.X();
                        com.google.android.gms.internal.measurement.G6 g17 = this.f7507c;
                        V(g17);
                        g17.Y();
                        this.f7494A = null;
                        V(s10);
                        if (s10.l()) {
                            g10 = this.f7507c;
                            V(g10);
                            if (g10.r(str)) {
                                u(str);
                            } else {
                                V(s10);
                                if (s10.l()) {
                                    this.f7495B = -1L;
                                    O();
                                } else {
                                    this.f7495B = -1L;
                                    O();
                                }
                            }
                        } else {
                            V(s10);
                            if (s10.l()) {
                                this.f7495B = -1L;
                                O();
                            } else {
                                this.f7495B = -1L;
                                O();
                            }
                        }
                        this.f7520p = 0L;
                        z12 = false;
                    }
                } else if (i11 == 204) {
                    i11 = 204;
                    if (th != null) {
                        L2 l12 = c().f7003n;
                        numValueOf = Integer.valueOf(i11);
                        l12.c(numValueOf, Boolean.valueOf(z10), "Network upload successful with code, uploadAttempted");
                        if (z10) {
                            X2 x11 = this.f7513i.f6961h;
                            d().getClass();
                            x11.b(System.currentTimeMillis());
                        }
                        this.f7513i.f6962i.b(0L);
                        O();
                        if (z10) {
                            c().f7003n.c(numValueOf, Integer.valueOf(bArr2.length), "Successful upload. Got network response. code, size");
                        } else {
                            c().f7003n.a("Purged empty bundles");
                        }
                        com.google.android.gms.internal.measurement.G6 g18 = this.f7507c;
                        V(g18);
                        g18.W();
                        map2 = new HashMap();
                        it = list.iterator();
                        while (it.hasNext()) {
                            Pair pair3 = (Pair) it.next();
                            p11 = (P8) pair3.first;
                            c1045a7 = (C1045a6) pair3.second;
                            if (c1045a7.f7220c != zzhc.SGTM_CLIENT) {
                                com.google.android.gms.internal.measurement.G6 g19 = this.f7507c;
                                V(g19);
                                String str4 = c1045a7.f7218a;
                                mapEmptyMap2 = c1045a7.f7219b;
                                if (mapEmptyMap2 == null) {
                                    mapEmptyMap2 = Collections.emptyMap();
                                }
                                ArrayList arrayList4 = arrayList;
                                jP = g19.p(str, p11, str4, mapEmptyMap2, c1045a7.f7220c, null);
                                if (c1045a7.f7220c == zzhc.GOOGLE_SIGNAL_PENDING) {
                                    map2.put(p11.C(), Long.valueOf(jP));
                                }
                                arrayList = arrayList4;
                            }
                        }
                        ArrayList<Long> arrayList5 = arrayList;
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            Pair pair4 = (Pair) it2.next();
                            p10 = (P8) pair4.first;
                            c1045a6 = (C1045a6) pair4.second;
                            if (c1045a6.f7220c == zzhc.SGTM_CLIENT) {
                                Long l13 = (Long) map2.get(p10.C());
                                com.google.android.gms.internal.measurement.G6 g110 = this.f7507c;
                                V(g110);
                                String str5 = c1045a6.f7218a;
                                mapEmptyMap = c1045a6.f7219b;
                                if (mapEmptyMap == null) {
                                    mapEmptyMap = Collections.emptyMap();
                                }
                                long jP3 = g110.p(str, p10, str5, mapEmptyMap, c1045a6.f7220c, l13);
                                if (!f0().q(null, C1198v2.f7695Q0)) {
                                }
                            }
                        }
                        com.google.android.gms.internal.measurement.G6 g111 = this.f7507c;
                        V(g111);
                        listQ = g111.q(str, V5.t(zzhc.SGTM_CLIENT), 1);
                        if (!listQ.isEmpty()) {
                            j10 = ((s6) listQ.get(0)).f7617g;
                            d().getClass();
                            if (System.currentTimeMillis() > j10 + ((Long) C1198v2.f7692P.a(null)).longValue()) {
                                c().f6998i.c(str, Long.valueOf(j10), "[sgtm] client batches are queued too long. appId, creationTime");
                            }
                        }
                        while (r2.hasNext()) {
                            g11 = this.f7507c;
                            V(g11);
                            jLongValue = l11.longValue();
                            g11.g();
                            g11.i();
                            if (g11.Z().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                                throw new SQLiteException("Deleted fewer rows from queue than expected");
                            }
                        }
                        com.google.android.gms.internal.measurement.G6 g112 = this.f7507c;
                        V(g112);
                        g112.X();
                        com.google.android.gms.internal.measurement.G6 g113 = this.f7507c;
                        V(g113);
                        g113.Y();
                        this.f7494A = null;
                        V(s10);
                        if (s10.l()) {
                            g10 = this.f7507c;
                            V(g10);
                            if (g10.r(str)) {
                                u(str);
                            } else {
                                V(s10);
                                if (s10.l()) {
                                    this.f7495B = -1L;
                                    O();
                                } else {
                                    this.f7495B = -1L;
                                    O();
                                }
                            }
                        } else {
                            V(s10);
                            if (s10.l()) {
                                this.f7495B = -1L;
                                O();
                            } else {
                                this.f7495B = -1L;
                                O();
                            }
                        }
                        this.f7520p = 0L;
                        z12 = false;
                    }
                }
                String str6 = new String(bArr2, StandardCharsets.UTF_8);
                c().f7000k.d("Network upload failed. Will retry later. code, error", Integer.valueOf(i11), th, str6.substring(0, Math.min(32, str6.length())));
                X2 x12 = this.f7513i.f6962i;
                d().getClass();
                x12.b(System.currentTimeMillis());
                if (i11 == 503 || i11 == 429) {
                    X2 x13 = this.f7513i.f6960g;
                    d().getClass();
                    x13.b(System.currentTimeMillis());
                }
                com.google.android.gms.internal.measurement.G6 g20 = this.f7507c;
                V(g20);
                g20.v(arrayList);
                O();
                z12 = false;
            } else {
                L2 l14 = c().f7003n;
                numValueOf = Integer.valueOf(i11);
                l14.c(numValueOf, Boolean.valueOf(z10), "Network upload successful with code, uploadAttempted");
                if (z10) {
                    try {
                        X2 x14 = this.f7513i.f6961h;
                        d().getClass();
                        x14.b(System.currentTimeMillis());
                    } catch (SQLiteException e10) {
                        c().f6995f.b(e10, "Database error while trying to delete uploaded bundles");
                        d().getClass();
                        this.f7520p = SystemClock.elapsedRealtime();
                        c().f7003n.b(Long.valueOf(this.f7520p), "Disable upload, time");
                    }
                }
                this.f7513i.f6962i.b(0L);
                O();
                if (z10) {
                    c().f7003n.c(numValueOf, Integer.valueOf(bArr2.length), "Successful upload. Got network response. code, size");
                } else {
                    c().f7003n.a("Purged empty bundles");
                }
                com.google.android.gms.internal.measurement.G6 g114 = this.f7507c;
                V(g114);
                g114.W();
                try {
                    map2 = new HashMap();
                    it = list.iterator();
                    while (it.hasNext()) {
                        Pair pair5 = (Pair) it.next();
                        p11 = (P8) pair5.first;
                        c1045a7 = (C1045a6) pair5.second;
                        if (c1045a7.f7220c != zzhc.SGTM_CLIENT) {
                            com.google.android.gms.internal.measurement.G6 g115 = this.f7507c;
                            V(g115);
                            String str7 = c1045a7.f7218a;
                            mapEmptyMap2 = c1045a7.f7219b;
                            if (mapEmptyMap2 == null) {
                                mapEmptyMap2 = Collections.emptyMap();
                            }
                            ArrayList arrayList6 = arrayList;
                            jP = g115.p(str, p11, str7, mapEmptyMap2, c1045a7.f7220c, null);
                            if (c1045a7.f7220c == zzhc.GOOGLE_SIGNAL_PENDING && jP != -1 && !p11.C().isEmpty()) {
                                map2.put(p11.C(), Long.valueOf(jP));
                            }
                            arrayList = arrayList6;
                        }
                    }
                    ArrayList<Long> arrayList7 = arrayList;
                    it2 = list.iterator();
                    while (it2.hasNext()) {
                        Pair pair6 = (Pair) it2.next();
                        p10 = (P8) pair6.first;
                        c1045a6 = (C1045a6) pair6.second;
                        if (c1045a6.f7220c == zzhc.SGTM_CLIENT) {
                            Long l15 = (Long) map2.get(p10.C());
                            com.google.android.gms.internal.measurement.G6 g116 = this.f7507c;
                            V(g116);
                            String str8 = c1045a6.f7218a;
                            mapEmptyMap = c1045a6.f7219b;
                            if (mapEmptyMap == null) {
                                mapEmptyMap = Collections.emptyMap();
                            }
                            long jP4 = g116.p(str, p10, str8, mapEmptyMap, c1045a6.f7220c, l15);
                            if (!f0().q(null, C1198v2.f7695Q0) && f0().q(null, C1198v2.f7716a1) && jP4 != -1) {
                                int iZ = p10.z();
                                k0();
                                Iterator it3 = p10.y().iterator();
                                int iA2 = 0;
                                while (it3.hasNext()) {
                                    iA2 += ((R8) it3.next()).a2();
                                }
                                T(iZ, iA2, str, "sgtm_client");
                            }
                        }
                    }
                    com.google.android.gms.internal.measurement.G6 g117 = this.f7507c;
                    V(g117);
                    listQ = g117.q(str, V5.t(zzhc.SGTM_CLIENT), 1);
                    if (!listQ.isEmpty()) {
                        j10 = ((s6) listQ.get(0)).f7617g;
                        d().getClass();
                        if (System.currentTimeMillis() > j10 + ((Long) C1198v2.f7692P.a(null)).longValue()) {
                            c().f6998i.c(str, Long.valueOf(j10), "[sgtm] client batches are queued too long. appId, creationTime");
                        }
                    }
                    while (r2.hasNext()) {
                        try {
                            g11 = this.f7507c;
                            V(g11);
                            jLongValue = l11.longValue();
                            g11.g();
                            g11.i();
                            try {
                                if (g11.Z().delete("queue", "rowid=?", new String[]{String.valueOf(jLongValue)}) != 1) {
                                    throw new SQLiteException("Deleted fewer rows from queue than expected");
                                }
                            } catch (SQLiteException e11) {
                                N2 n10 = g11.f7124a.f7580f;
                                C1178s3.m(n10);
                                n10.f6995f.b(e11, "Failed to delete a bundle in a queue table");
                                throw e11;
                            }
                        } catch (SQLiteException e12) {
                            ArrayList arrayList8 = this.f7494A;
                            if (arrayList8 == null || !arrayList8.contains(l11)) {
                                throw e12;
                            }
                        }
                    }
                    com.google.android.gms.internal.measurement.G6 g118 = this.f7507c;
                    V(g118);
                    g118.X();
                    com.google.android.gms.internal.measurement.G6 g119 = this.f7507c;
                    V(g119);
                    g119.Y();
                    this.f7494A = null;
                    V(s10);
                    if (s10.l()) {
                        g10 = this.f7507c;
                        V(g10);
                        if (g10.r(str)) {
                            u(str);
                        } else {
                            V(s10);
                            if (s10.l() || !N()) {
                                this.f7495B = -1L;
                                O();
                            } else {
                                r();
                            }
                        }
                    } else {
                        V(s10);
                        if (s10.l()) {
                            this.f7495B = -1L;
                            O();
                        } else {
                            this.f7495B = -1L;
                            O();
                        }
                    }
                    this.f7520p = 0L;
                    z12 = false;
                } catch (Throwable th3) {
                    com.google.android.gms.internal.measurement.G6 g21 = this.f7507c;
                    V(g21);
                    g21.Y();
                    throw th3;
                }
            }
            this.f7526v = z12;
            P();
        } catch (Throwable th4) {
            th = th4;
            z11 = false;
            this.f7526v = z11;
            P();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z(C1097h2 c1097h2) {
        p080f0.a aVar;
        p080f0.a aVar2;
        e().g();
        if (TextUtils.isEmpty(c1097h2.K())) {
            String strH = c1097h2.H();
            C3247p.h(strH);
            A(strH, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, null, null, null);
            return;
        }
        String strH2 = c1097h2.H();
        C3247p.h(strH2);
        c().f7003n.b(strH2, "Fetching remote configuration");
        C1151o3 c1151o3 = this.f7505a;
        V(c1151o3);
        C1575b8 c1575b8S = c1151o3.s(strH2);
        V(c1151o3);
        c1151o3.g();
        String str = (String) c1151o3.f7475n.get(strH2);
        if (c1575b8S != null) {
            if (TextUtils.isEmpty(str)) {
                aVar2 = null;
            } else {
                aVar2 = new p080f0.a();
                aVar2.put("If-Modified-Since", str);
            }
            V(c1151o3);
            c1151o3.g();
            String str2 = (String) c1151o3.f7476o.get(strH2);
            if (!TextUtils.isEmpty(str2)) {
                if (aVar2 == null) {
                    aVar2 = new p080f0.a();
                }
                aVar2.put("If-None-Match", str2);
            }
            aVar = aVar2;
        } else {
            aVar = null;
        }
        this.f7525u = true;
        S2 s10 = this.f7506b;
        V(s10);
        P2 p10 = new P2() { // from class: S5.m6
            @Override // S5.P2
            public final /* synthetic */ void a(String str3, int i10, Throwable th, byte[] bArr, Map map) {
                this.f7448a.A(str3, i10, th, bArr, map);
            }
        };
        C1178s3 c1178s3 = s10.f7124a;
        s10.g();
        s10.i();
        C1053b6 c1053b6 = s10.f7088b.f7514j;
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) C1198v2.f7729f.a(null)).encodedAuthority((String) C1198v2.f7732g.a(null)).path("config/app/".concat(String.valueOf(c1097h2.K()))).appendQueryParameter("platform", "android");
        c1053b6.f7124a.f7578d.m();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(192000L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            URL url = new URI(string).toURL();
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            v10.t(new R2(s10, c1097h2.H(), url, null, aVar, p10));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6995f.c(N2.p(c1097h2.H()), string, "Failed to parse config URL. Not fetching. appId");
        }
    }
}
