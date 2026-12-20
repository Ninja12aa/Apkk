package S5;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.A7;
import com.google.android.gms.internal.measurement.B7;
import com.google.android.gms.internal.measurement.C1558a8;
import com.google.android.gms.internal.measurement.C1575b8;
import com.google.android.gms.internal.measurement.C1603d2;
import com.google.android.gms.internal.measurement.C1679ha;
import com.google.android.gms.internal.measurement.C1682hd;
import com.google.android.gms.internal.measurement.C1694i8;
import com.google.android.gms.internal.measurement.C1710j8;
import com.google.android.gms.internal.measurement.C1728k9;
import com.google.android.gms.internal.measurement.C1762m9;
import com.google.android.gms.internal.measurement.C1828q7;
import com.google.android.gms.internal.measurement.C1929w7;
import com.google.android.gms.internal.measurement.C1944x5;
import com.google.android.gms.internal.measurement.C1946x7;
import com.google.android.gms.internal.measurement.C1963y7;
import com.google.android.gms.internal.measurement.C1980z7;
import com.google.android.gms.internal.measurement.F7;
import com.google.android.gms.internal.measurement.Fd;
import com.google.android.gms.internal.measurement.G7;
import com.google.android.gms.internal.measurement.M7;
import com.google.android.gms.internal.measurement.V7;
import com.google.android.gms.internal.measurement.X7;
import com.google.android.gms.internal.measurement.Y7;
import com.google.android.gms.internal.measurement.Z7;
import com.google.android.gms.internal.measurement.zzfe;
import com.google.android.gms.internal.measurement.zzfg;
import com.google.common.collect.C2401z;
import com.google.common.collect.MapMaker;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.o3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1151o3 extends Z5 implements InterfaceC1126l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final com.google.common.collect.A f7464p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p080f0.a f7465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p080f0.a f7466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p080f0.a f7467f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p080f0.a f7468g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p080f0.a f7469h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p080f0.a f7470i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p080f0.a f7471j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C1090g3 f7472k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C1098h3 f7473l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p080f0.a f7474m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p080f0.a f7475n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p080f0.a f7476o;

    static {
        MapMaker mapMaker = new C2401z().f20899a;
        mapMaker.d();
        f7464p = new com.google.common.collect.A(mapMaker);
    }

    public C1151o3(p6 p6Var) {
        super(p6Var);
        this.f7465d = new p080f0.a();
        this.f7466e = new p080f0.a();
        this.f7467f = new p080f0.a();
        this.f7468g = new p080f0.a();
        this.f7469h = new p080f0.a();
        this.f7470i = new p080f0.a();
        this.f7474m = new p080f0.a();
        this.f7475n = new p080f0.a();
        this.f7476o = new p080f0.a();
        this.f7471j = new p080f0.a();
        this.f7472k = new C1090g3(this, 20);
        this.f7473l = new C1098h3(this);
    }

    public static final p080f0.a q(C1575b8 c1575b8) {
        p080f0.a aVar = new p080f0.a();
        for (C1710j8 c1710j8 : c1575b8.D()) {
            aVar.put(c1710j8.y(), c1710j8.z());
        }
        return aVar;
    }

    public static final zzfg r(int i10) {
        int i11 = i10 - 1;
        if (i11 == 1) {
            return zzfg.AD_STORAGE;
        }
        if (i11 == 2) {
            return zzfg.ANALYTICS_STORAGE;
        }
        if (i11 == 3) {
            return zzfg.AD_USER_DATA;
        }
        if (i11 != 4) {
            return null;
        }
        return zzfg.AD_PERSONALIZATION;
    }

    @Override // S5.InterfaceC1126l
    public final String a(String str, String str2) {
        g();
        m(str);
        Map map = (Map) this.f7465d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // S5.Z5
    public final void k() {
    }

    public final zzfe l(String str, zzfg zzfgVar) {
        g();
        m(str);
        V7 v7X = x(str);
        if (v7X == null) {
            return zzfe.UNINITIALIZED;
        }
        for (M7 m10 : v7X.D()) {
            if (r(m10.z()) == zzfgVar) {
                int iA = m10.A() - 1;
                if (iA != 1) {
                    return iA != 2 ? zzfe.UNINITIALIZED : zzfe.DENIED;
                }
                return zzfe.GRANTED;
            }
        }
        return zzfe.UNINITIALIZED;
    }

    public final void m(String str) {
        i();
        g();
        C3247p.e(str);
        p080f0.a aVar = this.f7470i;
        if (aVar.get(str) == 0) {
            com.google.android.gms.internal.measurement.G6 g10 = this.f7088b.f7507c;
            p6.V(g10);
            com.google.android.gms.internal.measurement.A6 a6O = g10.o(str);
            p080f0.a aVar2 = this.f7476o;
            p080f0.a aVar3 = this.f7475n;
            p080f0.a aVar4 = this.f7474m;
            p080f0.a aVar5 = this.f7465d;
            if (a6O == null) {
                aVar5.put(str, null);
                this.f7467f.put(str, null);
                this.f7466e.put(str, null);
                this.f7468g.put(str, null);
                this.f7469h.put(str, null);
                aVar.put(str, null);
                aVar4.put(str, null);
                aVar3.put(str, null);
                aVar2.put(str, null);
                this.f7471j.put(str, null);
                return;
            }
            C1558a8 c1558a8 = (C1558a8) p(str, a6O.f17276a).p();
            n(str, c1558a8);
            C1575b8 c1575b8 = (C1575b8) c1558a8.p();
            aVar5.put(str, q(c1575b8));
            o(str, c1575b8);
            c1558a8.m();
            ((C1575b8) c1558a8.f17495b).X();
            aVar.put(str, (C1575b8) c1558a8.p());
            aVar4.put(str, ((C1575b8) c1558a8.f17495b).M());
            aVar3.put(str, a6O.f17277b);
            aVar2.put(str, a6O.f17278c);
        }
    }

    public final void n(String str, C1558a8 c1558a8) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        p080f0.a aVar = new p080f0.a();
        p080f0.a aVar2 = new p080f0.a();
        p080f0.a aVar3 = new p080f0.a();
        Iterator it = Collections.unmodifiableList(((C1575b8) c1558a8.f17495b).L()).iterator();
        while (it.hasNext()) {
            hashSet.add(((X7) it.next()).y());
        }
        arrayList.addAll(Collections.unmodifiableList(((C1575b8) c1558a8.f17495b).R()));
        for (int i10 = 0; i10 < ((C1575b8) c1558a8.f17495b).G(); i10++) {
            Y7 y10 = (Y7) ((C1575b8) c1558a8.f17495b).H(i10).p();
            boolean zIsEmpty = y10.s().isEmpty();
            C1178s3 c1178s3 = this.f7124a;
            if (zIsEmpty) {
                N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f6998i.a("EventConfig contained null event name");
            } else {
                String strS = y10.s();
                String strB = Z3.b(y10.s(), Z3.f7173a, Z3.f7176d);
                if (!TextUtils.isEmpty(strB)) {
                    y10.m();
                    ((Z7) y10.f17495b).F(strB);
                    c1558a8.m();
                    ((C1575b8) c1558a8.f17495b).V(i10, (Z7) y10.p());
                }
                if (((Z7) y10.f17495b).z() && ((Z7) y10.f17495b).A()) {
                    aVar.put(strS, Boolean.TRUE);
                }
                if (((Z7) y10.f17495b).B() && ((Z7) y10.f17495b).C()) {
                    aVar2.put(y10.s(), Boolean.TRUE);
                }
                if (((Z7) y10.f17495b).D()) {
                    if (((Z7) y10.f17495b).E() < 2 || ((Z7) y10.f17495b).E() > 65535) {
                        N2 n11 = c1178s3.f7580f;
                        C1178s3.m(n11);
                        n11.f6998i.c(y10.s(), Integer.valueOf(((Z7) y10.f17495b).E()), "Invalid sampling rate. Event name, sample rate");
                    } else {
                        aVar3.put(y10.s(), Integer.valueOf(((Z7) y10.f17495b).E()));
                    }
                }
            }
        }
        this.f7466e.put(str, hashSet);
        this.f7469h.put(str, arrayList);
        this.f7467f.put(str, aVar);
        this.f7468g.put(str, aVar2);
        this.f7471j.put(str, aVar3);
    }

    public final void o(final String key, C1575b8 c1575b8) {
        Object oldValue;
        if (c1575b8.K() == 0) {
            C1090g3 c1090g3 = this.f7472k;
            c1090g3.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            synchronized (c1090g3.f27208c) {
                try {
                    p095g0.c<K, V> cVar = c1090g3.f27207b;
                    cVar.getClass();
                    Intrinsics.checkNotNullParameter(key, "key");
                    oldValue = cVar.f27430a.remove(key);
                    if (oldValue != null) {
                        int i10 = c1090g3.f27209d;
                        p080f0.g.d(key, oldValue);
                        c1090g3.f27209d = i10 - 1;
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (oldValue != null) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(oldValue, "oldValue");
                return;
            }
            return;
        }
        C1178s3 c1178s3 = this.f7124a;
        N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        n10.f7003n.b(Integer.valueOf(c1575b8.K()), "EES programs found");
        C1762m9 c1762m9 = (C1762m9) c1575b8.J().get(0);
        try {
            C1828q7.f18270b = ((Boolean) C1198v2.f7725d1.a(null)).booleanValue();
            com.google.android.gms.internal.measurement.Z4 z10 = new com.google.android.gms.internal.measurement.Z4();
            z10.f17856a.f18390d.f18159a.put("internal.remoteConfig", new Callable() { // from class: S5.n3
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new C1679ha("internal.remoteConfig", new C1106i3(this.f7453a, key));
                }
            });
            z10.f17856a.f18390d.f18159a.put("internal.appMetadata", new Callable() { // from class: S5.k3
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    final C1151o3 c1151o3 = this.f7402a;
                    final String str = key;
                    return new Fd("internal.appMetadata", new Callable() { // from class: S5.m3
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            C1151o3 c1151o4 = c1151o3;
                            com.google.android.gms.internal.measurement.G6 g10 = c1151o4.f7088b.f7507c;
                            p6.V(g10);
                            String str2 = str;
                            C1097h2 c1097h2N0 = g10.n0(str2);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str2);
                            c1151o4.f7124a.f7578d.m();
                            map.put("gmp_version", 192000L);
                            if (c1097h2N0 != null) {
                                String strR = c1097h2N0.R();
                                if (strR != null) {
                                    map.put("app_version", strR);
                                }
                                map.put("app_version_int", Long.valueOf(c1097h2N0.T()));
                                map.put("dynamite_version", Long.valueOf(c1097h2N0.b()));
                            }
                            return map;
                        }
                    });
                }
            });
            z10.f17856a.f18390d.f18159a.put("internal.logger", new Callable() { // from class: S5.l3
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return new C1682hd(this.f7424a.f7473l);
                }
            });
            z10.b(c1762m9);
            this.f7472k.c(key, z10);
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f7003n.c(key, Integer.valueOf(c1762m9.z().z()), "EES program loaded for appId, activities");
            for (C1728k9 c1728k9 : c1762m9.z().y()) {
                N2 n12 = c1178s3.f7580f;
                C1178s3.m(n12);
                n12.f7003n.b(c1728k9.y(), "EES program activity");
            }
        } catch (C1944x5 unused) {
            N2 n13 = this.f7124a.f7580f;
            C1178s3.m(n13);
            n13.f6995f.b(key, "Failed to load EES program. appId");
        }
    }

    public final C1575b8 p(String str, byte[] bArr) {
        C1178s3 c1178s3 = this.f7124a;
        if (bArr == null) {
            return C1575b8.T();
        }
        try {
            C1558a8 c1558a8 = (C1558a8) t6.T(C1575b8.S(), bArr);
            if (c1178s3.f7578d.q(null, C1198v2.f7722c1)) {
                for (int i10 = 0; i10 < ((C1575b8) c1558a8.f17495b).E(); i10++) {
                    C1710j8 c1710j8F = ((C1575b8) c1558a8.f17495b).F(i10);
                    C1694i8 c1694i8 = (C1694i8) c1710j8F.p();
                    com.google.common.collect.A a10 = f7464p;
                    String str2 = (String) a10.a(c1710j8F.y());
                    c1694i8.m();
                    ((C1710j8) c1694i8.f17495b).A(str2);
                    String str3 = (String) a10.a(c1710j8F.z());
                    c1694i8.m();
                    ((C1710j8) c1694i8.f17495b).B(str3);
                    C1710j8 c1710j8 = (C1710j8) c1694i8.p();
                    c1558a8.m();
                    ((C1575b8) c1558a8.f17495b).U(i10, c1710j8);
                }
            }
            C1575b8 c1575b8 = (C1575b8) c1558a8.p();
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.c(c1575b8.z() ? Long.valueOf(c1575b8.A()) : null, c1575b8.B() ? c1575b8.C() : null, "Parsed config. version, gmp_app_id");
            return c1575b8;
        } catch (C1603d2 e10) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6998i.c(N2.p(str), e10, "Unable to merge remote config. appId");
            return C1575b8.T();
        } catch (RuntimeException e11) {
            N2 n12 = c1178s3.f7580f;
            C1178s3.m(n12);
            n12.f6998i.c(N2.p(str), e11, "Unable to merge remote config. appId");
            return C1575b8.T();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1575b8 s(String str) {
        i();
        g();
        C3247p.e(str);
        m(str);
        return (C1575b8) this.f7470i.get(str);
    }

    public final void t(String str, byte[] bArr, String str2, String str3) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        C1178s3 c1178s3;
        C1558a8 c1558a8;
        byte[] bArrB;
        C1558a8 c1558a9;
        boolean z10;
        i();
        g();
        C3247p.e(str);
        C1558a8 c1558a10 = (C1558a8) p(str, bArr).p();
        n(str, c1558a10);
        o(str, (C1575b8) c1558a10.p());
        C1575b8 c1575b8 = (C1575b8) c1558a10.p();
        p080f0.a aVar = this.f7470i;
        aVar.put(str, c1575b8);
        this.f7474m.put(str, ((C1575b8) c1558a10.f17495b).M());
        this.f7475n.put(str, str2);
        this.f7476o.put(str, str3);
        this.f7465d.put(str, q((C1575b8) c1558a10.p()));
        p6 p6Var = this.f7088b;
        com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
        p6.V(g10);
        ArrayList<C1946x7> arrayList = new ArrayList(Collections.unmodifiableList(((C1575b8) c1558a10.f17495b).I()));
        String str4 = "app_id=? and audience_id=?";
        int i10 = 0;
        while (i10 < arrayList.size()) {
            C1929w7 c1929w7 = (C1929w7) ((C1946x7) arrayList.get(i10)).p();
            if (((C1946x7) c1929w7.f17495b).E() != 0) {
                int i11 = 0;
                while (i11 < ((C1946x7) c1929w7.f17495b).E()) {
                    C1963y7 c1963y7 = (C1963y7) ((C1946x7) c1929w7.f17495b).F(i11).p();
                    C1963y7 c1963y8 = (C1963y7) c1963y7.clone();
                    p6 p6Var2 = p6Var;
                    String strB = Z3.b(((C1980z7) c1963y7.f17495b).A(), Z3.f7173a, Z3.f7176d);
                    if (strB != null) {
                        c1963y8.m();
                        ((C1980z7) c1963y8.f17495b).L(strB);
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i12 = 0;
                    while (i12 < ((C1980z7) c1963y7.f17495b).C()) {
                        B7 b7D = ((C1980z7) c1963y7.f17495b).D(i12);
                        C1963y7 c1963y9 = c1963y7;
                        C1558a8 c1558a11 = c1558a10;
                        String str5 = str4;
                        String strB2 = Z3.b(b7D.F(), C1043a4.f7209a, C1043a4.f7210b);
                        if (strB2 != null) {
                            A7 a10 = (A7) b7D.p();
                            a10.m();
                            ((B7) a10.f17495b).H(strB2);
                            B7 b10 = (B7) a10.p();
                            c1963y8.m();
                            ((C1980z7) c1963y8.f17495b).M(i12, b10);
                            z10 = true;
                        }
                        i12++;
                        c1963y7 = c1963y9;
                        c1558a10 = c1558a11;
                        str4 = str5;
                    }
                    C1558a8 c1558a12 = c1558a10;
                    String str6 = str4;
                    if (z10) {
                        c1929w7.m();
                        ((C1946x7) c1929w7.f17495b).H(i11, (C1980z7) c1963y8.p());
                        arrayList.set(i10, (C1946x7) c1929w7.p());
                    }
                    i11++;
                    p6Var = p6Var2;
                    c1558a10 = c1558a12;
                    str4 = str6;
                }
                c1558a9 = c1558a10;
            } else {
                c1558a9 = c1558a10;
            }
            p6 p6Var3 = p6Var;
            String str7 = str4;
            if (((C1946x7) c1929w7.f17495b).B() != 0) {
                for (int i13 = 0; i13 < ((C1946x7) c1929w7.f17495b).B(); i13++) {
                    G7 g7C = ((C1946x7) c1929w7.f17495b).C(i13);
                    String strB3 = Z3.b(g7C.A(), Y3.f7158a, Y3.f7159b);
                    if (strB3 != null) {
                        F7 f10 = (F7) g7C.p();
                        f10.m();
                        ((G7) f10.f17495b).H(strB3);
                        c1929w7.m();
                        ((C1946x7) c1929w7.f17495b).G(i13, (G7) f10.p());
                        arrayList.set(i10, (C1946x7) c1929w7.p());
                    }
                }
            }
            i10++;
            aVar = aVar;
            p6Var = p6Var3;
            c1558a10 = c1558a9;
            str4 = str7;
        }
        C1558a8 c1558a13 = c1558a10;
        p080f0.a aVar2 = aVar;
        p6 p6Var4 = p6Var;
        String str8 = str4;
        g10.i();
        g10.g();
        C3247p.e(str);
        SQLiteDatabase sQLiteDatabaseZ = g10.Z();
        sQLiteDatabaseZ.beginTransaction();
        try {
            g10.i();
            g10.g();
            C3247p.e(str);
            SQLiteDatabase sQLiteDatabaseZ2 = g10.Z();
            sQLiteDatabaseZ2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseZ2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it = arrayList.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                c1178s3 = g10.f7124a;
                if (!zHasNext) {
                    break;
                }
                try {
                    C1946x7 c1946x7 = (C1946x7) it.next();
                    g10.i();
                    g10.g();
                    C3247p.e(str);
                    C3247p.h(c1946x7);
                    if (c1946x7.y()) {
                        int iZ = c1946x7.z();
                        Iterator<E> it2 = c1946x7.D().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (!((C1980z7) it2.next()).y()) {
                                    N2 n10 = c1178s3.f7580f;
                                    C1178s3.m(n10);
                                    n10.f6998i.c(N2.p(str), Integer.valueOf(iZ), "Event filter with no ID. Audience definition ignored. appId, audienceId");
                                    break;
                                }
                            } else {
                                Iterator it3 = c1946x7.A().iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (!((G7) it3.next()).y()) {
                                            N2 n11 = c1178s3.f7580f;
                                            C1178s3.m(n11);
                                            n11.f6998i.c(N2.p(str), Integer.valueOf(iZ), "Property filter with no ID. Audience definition ignored. appId, audienceId");
                                            break;
                                        }
                                    } else {
                                        Iterator it4 = c1946x7.D().iterator();
                                        while (true) {
                                            boolean zHasNext2 = it4.hasNext();
                                            Iterator it5 = it;
                                            String str9 = HiAnalyticsConstant.BI_KEY_APP_ID;
                                            try {
                                                if (!zHasNext2) {
                                                    sQLiteDatabase = sQLiteDatabaseZ;
                                                    Iterator it6 = c1946x7.A().iterator();
                                                    while (true) {
                                                        if (it6.hasNext()) {
                                                            G7 g11 = (G7) it6.next();
                                                            g10.i();
                                                            g10.g();
                                                            C3247p.e(str);
                                                            C3247p.h(g11);
                                                            if (g11.A().isEmpty()) {
                                                                N2 n12 = c1178s3.f7580f;
                                                                C1178s3.m(n12);
                                                                n12.f6998i.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", N2.p(str), Integer.valueOf(iZ), String.valueOf(g11.y() ? Integer.valueOf(g11.z()) : null));
                                                            } else {
                                                                byte[] bArrB2 = g11.b();
                                                                ContentValues contentValues = new ContentValues();
                                                                contentValues.put(str9, str);
                                                                Iterator it7 = it6;
                                                                contentValues.put("audience_id", Integer.valueOf(iZ));
                                                                contentValues.put("filter_id", g11.y() ? Integer.valueOf(g11.z()) : null);
                                                                String str10 = str9;
                                                                contentValues.put("property_name", g11.A());
                                                                contentValues.put("session_scoped", g11.E() ? Boolean.valueOf(g11.F()) : null);
                                                                contentValues.put("data", bArrB2);
                                                                try {
                                                                    if (g10.Z().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                                        N2 n13 = c1178s3.f7580f;
                                                                        C1178s3.m(n13);
                                                                        n13.f6995f.b(N2.p(str), "Failed to insert property filter (got -1). appId");
                                                                    } else {
                                                                        it6 = it7;
                                                                        str9 = str10;
                                                                    }
                                                                } catch (SQLiteException e10) {
                                                                    N2 n14 = c1178s3.f7580f;
                                                                    C1178s3.m(n14);
                                                                    n14.f6995f.c(N2.p(str), e10, "Error storing property filter. appId");
                                                                }
                                                            }
                                                        }
                                                        it = it5;
                                                        sQLiteDatabaseZ = sQLiteDatabase;
                                                        break;
                                                    }
                                                }
                                                C1980z7 c1980z7 = (C1980z7) it4.next();
                                                g10.i();
                                                g10.g();
                                                C3247p.e(str);
                                                C3247p.h(c1980z7);
                                                if (!c1980z7.A().isEmpty()) {
                                                    Iterator it8 = it4;
                                                    byte[] bArrB3 = c1980z7.b();
                                                    sQLiteDatabase = sQLiteDatabaseZ;
                                                    ContentValues contentValues2 = new ContentValues();
                                                    contentValues2.put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
                                                    contentValues2.put("audience_id", Integer.valueOf(iZ));
                                                    contentValues2.put("filter_id", c1980z7.y() ? Integer.valueOf(c1980z7.z()) : null);
                                                    contentValues2.put("event_name", c1980z7.A());
                                                    contentValues2.put("session_scoped", c1980z7.I() ? Boolean.valueOf(c1980z7.J()) : null);
                                                    contentValues2.put("data", bArrB3);
                                                    try {
                                                        if (g10.Z().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                            N2 n15 = c1178s3.f7580f;
                                                            C1178s3.m(n15);
                                                            n15.f6995f.b(N2.p(str), "Failed to insert event filter (got -1). appId");
                                                        }
                                                        it = it5;
                                                        it4 = it8;
                                                        sQLiteDatabaseZ = sQLiteDatabase;
                                                    } catch (SQLiteException e11) {
                                                        N2 n16 = c1178s3.f7580f;
                                                        C1178s3.m(n16);
                                                        n16.f6995f.c(N2.p(str), e11, "Error storing event filter. appId");
                                                        g10.i();
                                                        g10.g();
                                                        C3247p.e(str);
                                                        SQLiteDatabase sQLiteDatabaseZ3 = g10.Z();
                                                        String str11 = str8;
                                                        sQLiteDatabaseZ3.delete("property_filters", str11, new String[]{str, String.valueOf(iZ)});
                                                        sQLiteDatabaseZ3.delete("event_filters", str11, new String[]{str, String.valueOf(iZ)});
                                                        str8 = str11;
                                                        it = it5;
                                                        sQLiteDatabaseZ = sQLiteDatabase;
                                                        break;
                                                    }
                                                } else {
                                                    N2 n17 = c1178s3.f7580f;
                                                    C1178s3.m(n17);
                                                    n17.f6998i.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", N2.p(str), Integer.valueOf(iZ), String.valueOf(c1980z7.y() ? Integer.valueOf(c1980z7.z()) : null));
                                                    sQLiteDatabase = sQLiteDatabaseZ;
                                                }
                                                g10.i();
                                                g10.g();
                                                C3247p.e(str);
                                                SQLiteDatabase sQLiteDatabaseZ4 = g10.Z();
                                                String str12 = str8;
                                                sQLiteDatabaseZ4.delete("property_filters", str12, new String[]{str, String.valueOf(iZ)});
                                                sQLiteDatabaseZ4.delete("event_filters", str12, new String[]{str, String.valueOf(iZ)});
                                                str8 = str12;
                                                it = it5;
                                                sQLiteDatabaseZ = sQLiteDatabase;
                                                break;
                                                break;
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        N2 n18 = c1178s3.f7580f;
                        C1178s3.m(n18);
                        n18.f6998i.b(N2.p(str), "Audience with no ID. appId");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteDatabase = sQLiteDatabaseZ;
                }
                th = th;
                sQLiteDatabase.endTransaction();
                throw th;
            }
            sQLiteDatabase = sQLiteDatabaseZ;
            ArrayList arrayList2 = new ArrayList();
            for (C1946x7 c1946x8 : arrayList) {
                arrayList2.add(c1946x8.y() ? Integer.valueOf(c1946x8.z()) : null);
            }
            C3247p.e(str);
            g10.i();
            g10.g();
            SQLiteDatabase sQLiteDatabaseZ5 = g10.Z();
            try {
                long jB = g10.B("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(2000, c1178s3.f7578d.o(str, C1198v2.f7727e0)));
                if (jB > iMax) {
                    ArrayList arrayList3 = new ArrayList();
                    int i14 = 0;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            String strJoin = TextUtils.join(",", arrayList3);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(strJoin).length() + 2);
                            sb2.append('(');
                            sb2.append(strJoin);
                            sb2.append(')');
                            String string = sb2.toString();
                            StringBuilder sb3 = new StringBuilder(string.length() + 140);
                            sb3.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb3.append(string);
                            sb3.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseZ5.delete("audience_filter_values", sb3.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList2.get(i14);
                        if (num == null) {
                            break;
                        }
                        arrayList3.add(Integer.toString(num.intValue()));
                        i14++;
                    }
                }
            } catch (SQLiteException e12) {
                N2 n19 = c1178s3.f7580f;
                C1178s3.m(n19);
                n19.f6995f.c(N2.p(str), e12, "Database error querying filters. appId");
            }
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            try {
                c1558a13.m();
                c1558a8 = c1558a13;
                try {
                    ((C1575b8) c1558a8.f17495b).W();
                    bArrB = ((C1575b8) c1558a8.p()).b();
                } catch (RuntimeException e13) {
                    e = e13;
                    N2 n20 = this.f7124a.f7580f;
                    C1178s3.m(n20);
                    n20.f6998i.c(N2.p(str), e, "Unable to serialize reduced-size config. Storing full config instead. appId");
                    bArrB = bArr;
                }
            } catch (RuntimeException e14) {
                e = e14;
                c1558a8 = c1558a13;
            }
            com.google.android.gms.internal.measurement.G6 g12 = p6Var4.f7507c;
            p6.V(g12);
            C1178s3 c1178s4 = g12.f7124a;
            C3247p.e(str);
            g12.g();
            g12.i();
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("remote_config", bArrB);
            contentValues3.put("config_last_modified_time", str2);
            contentValues3.put("e_tag", str3);
            try {
                if (g12.Z().update("apps", contentValues3, "app_id = ?", new String[]{str}) == 0) {
                    N2 n21 = c1178s4.f7580f;
                    C1178s3.m(n21);
                    n21.f6995f.b(N2.p(str), "Failed to update remote config (got 0). appId");
                }
            } catch (SQLiteException e15) {
                N2 n22 = c1178s4.f7580f;
                C1178s3.m(n22);
                n22.f6995f.c(N2.p(str), e15, "Error storing remote config. appId");
            }
            c1558a8.m();
            ((C1575b8) c1558a8.f17495b).X();
            aVar2.put(str, (C1575b8) c1558a8.p());
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = sQLiteDatabaseZ;
        }
    }

    public final boolean u(String str, String str2) {
        Boolean bool;
        g();
        m(str);
        if ("1".equals(a(str, "measurement.upload.blacklist_internal")) && z6.N(str2)) {
            return true;
        }
        if ("1".equals(a(str, "measurement.upload.blacklist_public")) && z6.l0(str2)) {
            return true;
        }
        Map map = (Map) this.f7467f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean v(String str, String str2) {
        Boolean bool;
        g();
        m(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f7468g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean w(String str, zzfg zzfgVar) {
        g();
        m(str);
        V7 v7X = x(str);
        if (v7X == null) {
            return false;
        }
        for (M7 m10 : v7X.y()) {
            if (zzfgVar == r(m10.z())) {
                if (m10.A() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final V7 x(String str) {
        g();
        m(str);
        C1575b8 c1575b8S = s(str);
        if (c1575b8S == null || !c1575b8S.N()) {
            return null;
        }
        return c1575b8S.O();
    }
}
