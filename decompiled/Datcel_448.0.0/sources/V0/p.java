package V0;

import C0.C0010c;
import C0.V;
import S0.t0;
import android.content.Context;
import android.media.Spatializer;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.RandomAccess;
import v0.C1353P;
import v0.C1354Q;
import v0.C1355S;
import v0.C1361d;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.C1489y;
import x4.h0;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class p extends t {

    /* renamed from: k, reason: collision with root package name */
    public static final h0 f7006k = new C1489y(new F0.a(10));

    /* renamed from: c, reason: collision with root package name */
    public final Object f7007c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f7008d;

    /* renamed from: e, reason: collision with root package name */
    public final i4.e f7009e;

    /* renamed from: f, reason: collision with root package name */
    public j f7010f;

    /* renamed from: g, reason: collision with root package name */
    public Thread f7011g;

    /* renamed from: h, reason: collision with root package name */
    public C0010c f7012h;

    /* renamed from: i, reason: collision with root package name */
    public C1361d f7013i;

    /* renamed from: j, reason: collision with root package name */
    public Boolean f7014j;

    public p(Context context) {
        i4.e eVar = new i4.e(24);
        j jVar = j.f6964C;
        this.f7007c = new Object();
        this.f7008d = context != null ? context.getApplicationContext() : null;
        this.f7009e = eVar;
        if (jVar != null) {
            this.f7010f = jVar;
        } else {
            jVar.getClass();
            i iVar = new i(jVar);
            iVar.a(jVar);
            this.f7010f = new j(iVar);
        }
        this.f7013i = C1361d.f16874e;
        if (this.f7010f.f6971x && context == null) {
            AbstractC1506a.A("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
    }

    public static void c(t0 t0Var, j jVar, HashMap hashMap) {
        for (int i9 = 0; i9 < t0Var.f6166a; i9++) {
            C1354Q c1354q = (C1354Q) jVar.f16847r.get(t0Var.a(i9));
            if (c1354q != null) {
                C1353P c1353p = c1354q.f16809a;
                C1354Q c1354q2 = (C1354Q) hashMap.get(Integer.valueOf(c1353p.f16806c));
                if (c1354q2 == null || (c1354q2.f16810b.isEmpty() && !c1354q.f16810b.isEmpty())) {
                    hashMap.put(Integer.valueOf(c1353p.f16806c), c1354q);
                }
            }
        }
    }

    public static int d(C1372o c1372o, String str, boolean z8) {
        if (!TextUtils.isEmpty(str) && str.equals(c1372o.f16962d)) {
            return 4;
        }
        String g2 = g(str);
        String g9 = g(c1372o.f16962d);
        if (g9 == null || g2 == null) {
            return (z8 && g9 == null) ? 1 : 0;
        }
        if (g9.startsWith(g2) || g2.startsWith(g9)) {
            return 3;
        }
        String str2 = AbstractC1527v.f17731a;
        return g9.split("-", 2)[0].equals(g2.split("-", 2)[0]) ? 2 : 0;
    }

    public static String g(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    public static boolean h(j jVar, int i9, C1372o c1372o) {
        if ((i9 & 3584) == 0) {
            return false;
        }
        C1355S c1355s = jVar.f16844o;
        if (c1355s.f16814c && (i9 & 2048) == 0) {
            return false;
        }
        if (c1355s.f16813b) {
            boolean z8 = (c1372o.f16952I == 0 && c1372o.f16953J == 0) ? false : true;
            boolean z9 = (i9 & 1024) != 0;
            if (z8 && !z9) {
                return false;
            }
        }
        return true;
    }

    public static Pair i(int i9, D2.n nVar, int[][][] iArr, m mVar, Comparator comparator) {
        RandomAccess randomAccess;
        D2.n nVar2 = nVar;
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (i10 < nVar2.f1414a) {
            if (i9 == ((int[]) nVar2.f1415b)[i10]) {
                t0 t0Var = ((t0[]) nVar2.f1416c)[i10];
                for (int i11 = 0; i11 < t0Var.f6166a; i11++) {
                    C1353P a2 = t0Var.a(i11);
                    i0 a4 = mVar.a(i10, a2, iArr[i10][i11]);
                    int i12 = a2.f16804a;
                    boolean[] zArr = new boolean[i12];
                    for (int i13 = 0; i13 < i12; i13++) {
                        n nVar3 = (n) a4.get(i13);
                        int a6 = nVar3.a();
                        if (!zArr[i13] && a6 != 0) {
                            boolean z8 = true;
                            if (a6 == 1) {
                                randomAccess = AbstractC1451L.H(nVar3);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(nVar3);
                                int i14 = i13 + 1;
                                while (i14 < i12) {
                                    boolean z9 = z8;
                                    n nVar4 = (n) a4.get(i14);
                                    if (nVar4.a() == 2 && nVar3.b(nVar4)) {
                                        arrayList2.add(nVar4);
                                        zArr[i14] = z9;
                                    }
                                    i14++;
                                    z8 = z9;
                                }
                                randomAccess = arrayList2;
                            }
                            arrayList.add(randomAccess);
                        }
                    }
                }
            }
            i10++;
            nVar2 = nVar;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i15 = 0; i15 < list.size(); i15++) {
            iArr2[i15] = ((n) list.get(i15)).f6986c;
        }
        n nVar5 = (n) list.get(0);
        return Pair.create(new q(nVar5.f6985b, iArr2), Integer.valueOf(nVar5.f6984a));
    }

    @Override // V0.t
    public final void a() {
        C0010c c0010c;
        k kVar;
        Handler handler;
        synchronized (this.f7007c) {
            try {
                Thread thread = this.f7011g;
                if (thread != null) {
                    AbstractC1506a.h("DefaultTrackSelector is accessed on the wrong thread.", thread == Thread.currentThread());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Build.VERSION.SDK_INT >= 32 && (c0010c = this.f7012h) != null) {
            Spatializer spatializer = (Spatializer) c0010c.f819b;
            if (spatializer != null && (kVar = (k) c0010c.f821d) != null && (handler = (Handler) c0010c.f820c) != null) {
                spatializer.removeOnSpatializerStateChangedListener(kVar);
                handler.removeCallbacksAndMessages(null);
            }
            this.f7012h = null;
        }
        this.f7017a = null;
        this.f7018b = null;
    }

    @Override // V0.t
    public final void b(j jVar) {
        j(jVar);
        i iVar = new i(e());
        iVar.a(jVar);
        j(new j(iVar));
    }

    public final j e() {
        j jVar;
        synchronized (this.f7007c) {
            jVar = this.f7010f;
        }
        return jVar;
    }

    public final void f() {
        boolean z8;
        V v9;
        C0010c c0010c;
        synchronized (this.f7007c) {
            try {
                z8 = this.f7010f.f6971x && Build.VERSION.SDK_INT >= 32 && (c0010c = this.f7012h) != null && c0010c.f818a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z8 || (v9 = this.f7017a) == null) {
            return;
        }
        v9.f773u.e(10);
    }

    public final void j(j jVar) {
        boolean equals;
        synchronized (this.f7007c) {
            equals = this.f7010f.equals(jVar);
            this.f7010f = jVar;
        }
        if (equals) {
            return;
        }
        if (jVar.f6971x && this.f7008d == null) {
            AbstractC1506a.A("DefaultTrackSelector", "Audio channel count constraints cannot be applied without reference to Context. Build the track selector instance with one of the non-deprecated constructors that take a Context argument.");
        }
        V v9 = this.f7017a;
        if (v9 != null) {
            v9.f773u.e(10);
        }
    }
}
