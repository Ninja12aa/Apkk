package I0;

import A0.w;
import C0.X;
import C0.Y;
import E0.x;
import S0.B;
import S0.C0252b;
import S0.h0;
import S0.l0;
import S0.t0;
import a1.C;
import a1.I;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import o4.AbstractC1032b;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1353P;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1447H;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.C1526u;
import z5.C1563d;

/* loaded from: classes.dex */
public final class r implements W0.i, W0.l, l0, a1.s, h0 {

    /* renamed from: l0, reason: collision with root package name */
    public static final Set f3134l0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* renamed from: A, reason: collision with root package name */
    public final ArrayList f3135A;

    /* renamed from: B, reason: collision with root package name */
    public final List f3136B;

    /* renamed from: C, reason: collision with root package name */
    public final o f3137C;

    /* renamed from: D, reason: collision with root package name */
    public final o f3138D;

    /* renamed from: E, reason: collision with root package name */
    public final Handler f3139E;

    /* renamed from: F, reason: collision with root package name */
    public final ArrayList f3140F;

    /* renamed from: G, reason: collision with root package name */
    public final Map f3141G;

    /* renamed from: H, reason: collision with root package name */
    public T0.e f3142H;

    /* renamed from: I, reason: collision with root package name */
    public q[] f3143I;

    /* renamed from: J, reason: collision with root package name */
    public int[] f3144J;

    /* renamed from: K, reason: collision with root package name */
    public final HashSet f3145K;

    /* renamed from: L, reason: collision with root package name */
    public final SparseIntArray f3146L;

    /* renamed from: M, reason: collision with root package name */
    public p f3147M;

    /* renamed from: N, reason: collision with root package name */
    public int f3148N;

    /* renamed from: O, reason: collision with root package name */
    public int f3149O;
    public boolean P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f3150Q;

    /* renamed from: R, reason: collision with root package name */
    public int f3151R;

    /* renamed from: S, reason: collision with root package name */
    public C1372o f3152S;

    /* renamed from: T, reason: collision with root package name */
    public C1372o f3153T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f3154U;

    /* renamed from: V, reason: collision with root package name */
    public t0 f3155V;

    /* renamed from: W, reason: collision with root package name */
    public Set f3156W;

    /* renamed from: X, reason: collision with root package name */
    public int[] f3157X;

    /* renamed from: Y, reason: collision with root package name */
    public int f3158Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f3159Z;

    /* renamed from: a, reason: collision with root package name */
    public final String f3160a;

    /* renamed from: a0, reason: collision with root package name */
    public boolean[] f3161a0;

    /* renamed from: b, reason: collision with root package name */
    public final int f3162b;

    /* renamed from: b0, reason: collision with root package name */
    public boolean[] f3163b0;

    /* renamed from: c, reason: collision with root package name */
    public final L5.c f3164c;

    /* renamed from: c0, reason: collision with root package name */
    public long f3165c0;

    /* renamed from: d, reason: collision with root package name */
    public final j f3166d;
    public long d0;

    /* renamed from: e, reason: collision with root package name */
    public final W0.e f3167e;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f3168e0;

    /* renamed from: f, reason: collision with root package name */
    public final C1372o f3169f;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f3170f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f3171g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f3172h0;

    /* renamed from: i0, reason: collision with root package name */
    public long f3173i0;

    /* renamed from: j0, reason: collision with root package name */
    public C1369l f3174j0;

    /* renamed from: k0, reason: collision with root package name */
    public k f3175k0;

    /* renamed from: t, reason: collision with root package name */
    public final H0.j f3176t;

    /* renamed from: u, reason: collision with root package name */
    public final H0.f f3177u;

    /* renamed from: v, reason: collision with root package name */
    public final C1563d f3178v;

    /* renamed from: w, reason: collision with root package name */
    public final W0.n f3179w = new W0.n("Loader:HlsSampleStreamWrapper");

    /* renamed from: x, reason: collision with root package name */
    public final H0.f f3180x;

    /* renamed from: y, reason: collision with root package name */
    public final int f3181y;

    /* renamed from: z, reason: collision with root package name */
    public final f f3182z;

    /* JADX WARN: Type inference failed for: r1v12, types: [I0.o] */
    /* JADX WARN: Type inference failed for: r1v13, types: [I0.o] */
    public r(String str, int i9, L5.c cVar, j jVar, Map map, W0.e eVar, long j9, C1372o c1372o, H0.j jVar2, H0.f fVar, C1563d c1563d, H0.f fVar2, int i10) {
        this.f3160a = str;
        this.f3162b = i9;
        this.f3164c = cVar;
        this.f3166d = jVar;
        this.f3141G = map;
        this.f3167e = eVar;
        this.f3169f = c1372o;
        this.f3176t = jVar2;
        this.f3177u = fVar;
        this.f3178v = c1563d;
        this.f3180x = fVar2;
        this.f3181y = i10;
        f fVar3 = new f();
        fVar3.f3031c = null;
        fVar3.f3030b = false;
        fVar3.f3032d = null;
        this.f3182z = fVar3;
        this.f3144J = new int[0];
        Set set = f3134l0;
        this.f3145K = new HashSet(set.size());
        this.f3146L = new SparseIntArray(set.size());
        this.f3143I = new q[0];
        this.f3163b0 = new boolean[0];
        this.f3161a0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.f3135A = arrayList;
        this.f3136B = Collections.unmodifiableList(arrayList);
        this.f3140F = new ArrayList();
        final int i11 = 0;
        this.f3137C = new Runnable(this) { // from class: I0.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ r f3124b;

            {
                this.f3124b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i11) {
                    case 0:
                        this.f3124b.F();
                        break;
                    default:
                        r rVar = this.f3124b;
                        rVar.P = true;
                        rVar.F();
                        break;
                }
            }
        };
        final int i12 = 1;
        this.f3138D = new Runnable(this) { // from class: I0.o

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ r f3124b;

            {
                this.f3124b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i12) {
                    case 0:
                        this.f3124b.F();
                        break;
                    default:
                        r rVar = this.f3124b;
                        rVar.P = true;
                        rVar.F();
                        break;
                }
            }
        };
        this.f3139E = AbstractC1527v.n(null);
        this.f3165c0 = j9;
        this.d0 = j9;
    }

    public static C1372o A(C1372o c1372o, C1372o c1372o2, boolean z8) {
        String str;
        String str2;
        if (c1372o == null) {
            return c1372o2;
        }
        String str3 = c1372o2.f16970n;
        int h9 = AbstractC1341D.h(str3);
        String str4 = c1372o.f16969k;
        if (AbstractC1527v.t(h9, str4) == 1) {
            str2 = AbstractC1527v.u(h9, str4);
            str = AbstractC1341D.d(str2);
        } else {
            String b9 = AbstractC1341D.b(str4, str3);
            str = str3;
            str2 = b9;
        }
        C1371n a2 = c1372o2.a();
        a2.f16920a = c1372o.f16959a;
        a2.f16921b = c1372o.f16960b;
        a2.f16922c = AbstractC1451L.D(c1372o.f16961c);
        a2.f16923d = c1372o.f16962d;
        a2.f16924e = c1372o.f16963e;
        a2.f16925f = c1372o.f16964f;
        a2.f16927h = z8 ? c1372o.f16966h : -1;
        a2.f16928i = z8 ? c1372o.f16967i : -1;
        a2.f16929j = str2;
        if (h9 == 2) {
            a2.f16937t = c1372o.f16977u;
            a2.f16938u = c1372o.f16978v;
            a2.f16941x = c1372o.f16981y;
        }
        if (str != null) {
            a2.m = AbstractC1341D.n(str);
        }
        int i9 = c1372o.f16949F;
        if (i9 != -1 && h9 == 1) {
            a2.f16910E = i9;
        }
        C1340C c1340c = c1372o.l;
        if (c1340c != null) {
            C1340C c1340c2 = c1372o2.l;
            if (c1340c2 != null) {
                c1340c = c1340c2.b(c1340c);
            }
            a2.f16930k = c1340c;
        }
        return new C1372o(a2);
    }

    public static int D(int i9) {
        if (i9 == 1) {
            return 2;
        }
        if (i9 != 2) {
            return i9 != 3 ? 0 : 1;
        }
        return 3;
    }

    public static a1.p y(int i9, int i10) {
        AbstractC1506a.A("HlsSampleStreamWrapper", "Unmapped track with id " + i9 + " of type " + i10);
        return new a1.p();
    }

    public final void B(int i9) {
        ArrayList arrayList;
        AbstractC1506a.i(!this.f3179w.d());
        while (true) {
            arrayList = this.f3135A;
            if (i9 >= arrayList.size()) {
                i9 = -1;
                break;
            } else if (g(i9)) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 == -1) {
            return;
        }
        long j9 = C().f6383u;
        k kVar = (k) arrayList.get(i9);
        AbstractC1527v.R(arrayList, i9, arrayList.size());
        for (int i10 = 0; i10 < this.f3143I.length; i10++) {
            this.f3143I[i10].k(kVar.g(i10));
        }
        if (arrayList.isEmpty()) {
            this.d0 = this.f3165c0;
        } else {
            ((k) AbstractC1484t.j(arrayList)).f3079W = true;
        }
        this.f3171g0 = false;
        this.f3180x.i(this.f3148N, kVar.f6382t, j9);
    }

    public final k C() {
        return (k) this.f3135A.get(r0.size() - 1);
    }

    public final boolean E() {
        return this.d0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        int i9;
        if (!this.f3154U && this.f3157X == null && this.P) {
            int i10 = 0;
            for (q qVar : this.f3143I) {
                if (qVar.t() == null) {
                    return;
                }
            }
            t0 t0Var = this.f3155V;
            if (t0Var != null) {
                int i11 = t0Var.f6166a;
                int[] iArr = new int[i11];
                this.f3157X = iArr;
                Arrays.fill(iArr, -1);
                for (int i12 = 0; i12 < i11; i12++) {
                    int i13 = 0;
                    while (true) {
                        q[] qVarArr = this.f3143I;
                        if (i13 < qVarArr.length) {
                            C1372o t5 = qVarArr[i13].t();
                            AbstractC1506a.j(t5);
                            C1372o c1372o = this.f3155V.a(i12).f16807d[0];
                            String str = c1372o.f16970n;
                            String str2 = t5.f16970n;
                            int h9 = AbstractC1341D.h(str2);
                            if (h9 == 3) {
                                if (Objects.equals(str2, str)) {
                                    if ((!"application/cea-608".equals(str2) && !"application/cea-708".equals(str2)) || t5.f16954K == c1372o.f16954K) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i13++;
                            } else if (h9 == AbstractC1341D.h(str)) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                    }
                    this.f3157X[i12] = i13;
                }
                Iterator it = this.f3140F.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).b();
                }
                return;
            }
            int length = this.f3143I.length;
            int i14 = 0;
            int i15 = -1;
            int i16 = -2;
            while (true) {
                int i17 = 1;
                if (i14 >= length) {
                    break;
                }
                C1372o t6 = this.f3143I[i14].t();
                AbstractC1506a.j(t6);
                String str3 = t6.f16970n;
                if (AbstractC1341D.m(str3)) {
                    i17 = 2;
                } else if (!AbstractC1341D.i(str3)) {
                    i17 = AbstractC1341D.l(str3) ? 3 : -2;
                }
                if (D(i17) > D(i16)) {
                    i15 = i14;
                    i16 = i17;
                } else if (i17 == i16 && i15 != -1) {
                    i15 = -1;
                }
                i14++;
            }
            C1353P c1353p = this.f3166d.f3047h;
            int i18 = c1353p.f16804a;
            this.f3158Y = -1;
            this.f3157X = new int[length];
            for (int i19 = 0; i19 < length; i19++) {
                this.f3157X[i19] = i19;
            }
            C1353P[] c1353pArr = new C1353P[length];
            int i20 = 0;
            while (i20 < length) {
                C1372o t8 = this.f3143I[i20].t();
                AbstractC1506a.j(t8);
                String str4 = this.f3160a;
                C1372o c1372o2 = this.f3169f;
                if (i20 == i15) {
                    C1372o[] c1372oArr = new C1372o[i18];
                    for (int i21 = i10; i21 < i18; i21++) {
                        C1372o c1372o3 = c1353p.f16807d[i21];
                        if (i16 == 1 && c1372o2 != null) {
                            c1372o3 = c1372o3.d(c1372o2);
                        }
                        c1372oArr[i21] = i18 == 1 ? t8.d(c1372o3) : A(c1372o3, t8, true);
                    }
                    c1353pArr[i20] = new C1353P(str4, c1372oArr);
                    this.f3158Y = i20;
                    i9 = 0;
                } else {
                    if (i16 != 2 || !AbstractC1341D.i(t8.f16970n)) {
                        c1372o2 = null;
                    }
                    StringBuilder c3 = B.j.c(str4, ":muxed:");
                    c3.append(i20 < i15 ? i20 : i20 - 1);
                    i9 = 0;
                    c1353pArr[i20] = new C1353P(c3.toString(), A(c1372o2, t8, false));
                }
                i20++;
                i10 = i9;
            }
            int i22 = i10;
            this.f3155V = z(c1353pArr);
            AbstractC1506a.i(this.f3156W == null ? 1 : i22);
            this.f3156W = Collections.EMPTY_SET;
            this.f3150Q = true;
            this.f3164c.T();
        }
    }

    public final void G() {
        this.f3179w.a();
        j jVar = this.f3166d;
        C0252b c0252b = jVar.f3051n;
        if (c0252b != null) {
            throw c0252b;
        }
        Uri uri = jVar.f3052o;
        if (uri == null || !uri.equals(jVar.f3053p)) {
            return;
        }
        J0.b bVar = (J0.b) jVar.f3046g.f3288d.get(jVar.f3052o);
        bVar.f3272b.a();
        IOException iOException = bVar.f3280w;
        if (iOException != null) {
            throw iOException;
        }
    }

    public final void H(C1353P[] c1353pArr, int... iArr) {
        this.f3155V = z(c1353pArr);
        this.f3156W = new HashSet();
        for (int i9 : iArr) {
            this.f3156W.add(this.f3155V.a(i9));
        }
        this.f3158Y = 0;
        this.f3139E.post(new A6.m(this.f3164c, 11));
        this.f3150Q = true;
    }

    public final void I() {
        for (q qVar : this.f3143I) {
            qVar.B(this.f3168e0);
        }
        this.f3168e0 = false;
    }

    public final boolean J(long j9, boolean z8) {
        k kVar;
        boolean z9;
        boolean D8;
        this.f3165c0 = j9;
        if (E()) {
            this.d0 = j9;
            return true;
        }
        boolean z10 = this.f3166d.f3054q;
        ArrayList arrayList = this.f3135A;
        if (z10) {
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                kVar = (k) arrayList.get(i9);
                if (kVar.f6382t == j9) {
                    break;
                }
            }
        }
        kVar = null;
        if (this.P && !z8 && !arrayList.isEmpty()) {
            int length = this.f3143I.length;
            for (int i10 = 0; i10 < length; i10++) {
                q qVar = this.f3143I[i10];
                if (kVar != null) {
                    D8 = qVar.C(kVar.g(i10));
                } else {
                    long l = l();
                    D8 = qVar.D(j9, l == Long.MIN_VALUE || j9 < l);
                }
                if (!D8 && (this.f3163b0[i10] || !this.f3159Z)) {
                    z9 = false;
                    break;
                }
            }
            z9 = true;
            if (z9) {
                return false;
            }
        }
        this.d0 = j9;
        this.f3171g0 = false;
        arrayList.clear();
        W0.n nVar = this.f3179w;
        if (!nVar.d()) {
            nVar.f7224c = null;
            I();
            return true;
        }
        if (this.P) {
            for (q qVar2 : this.f3143I) {
                qVar2.h();
            }
        }
        nVar.b();
        return true;
    }

    @Override // S0.h0
    public final void a() {
        this.f3139E.post(this.f3137C);
    }

    @Override // S0.l0
    public final boolean c() {
        return this.f3179w.d();
    }

    @Override // W0.i
    public final void d(W0.k kVar, long j9, long j10, int i9) {
        B b9;
        T0.e eVar = (T0.e) kVar;
        if (i9 == 0) {
            long j11 = eVar.f6376a;
            b9 = new B(eVar.f6377b);
        } else {
            long j12 = eVar.f6376a;
            Uri uri = eVar.f6384v.f3c;
            b9 = new B(j10);
        }
        B b10 = b9;
        int i10 = eVar.f6378c;
        this.f3180x.h(b10, i10, this.f3162b, eVar.f6379d, eVar.f6380e, eVar.f6381f, eVar.f6382t, eVar.f6383u, i9);
    }

    @Override // W0.l
    public final void e() {
        for (q qVar : this.f3143I) {
            qVar.A();
        }
    }

    public final void f() {
        AbstractC1506a.i(this.f3150Q);
        this.f3155V.getClass();
        this.f3156W.getClass();
    }

    public final boolean g(int i9) {
        int i10 = i9;
        while (true) {
            ArrayList arrayList = this.f3135A;
            if (i10 >= arrayList.size()) {
                k kVar = (k) arrayList.get(i9);
                for (int i11 = 0; i11 < this.f3143I.length; i11++) {
                    if (this.f3143I[i11].q() > kVar.g(i11)) {
                        return false;
                    }
                }
                return true;
            }
            if (((k) arrayList.get(i10)).f3081Y) {
                return false;
            }
            i10++;
        }
    }

    @Override // W0.i
    public final void i(W0.k kVar, long j9, long j10, boolean z8) {
        T0.e eVar = (T0.e) kVar;
        this.f3142H = null;
        long j11 = eVar.f6376a;
        Uri uri = eVar.f6384v.f3c;
        B b9 = new B(j10);
        this.f3178v.getClass();
        this.f3180x.c(b9, eVar.f6378c, this.f3162b, eVar.f6379d, eVar.f6380e, eVar.f6381f, eVar.f6382t, eVar.f6383u);
        if (z8) {
            return;
        }
        if (E() || this.f3151R == 0) {
            I();
        }
        if (this.f3151R > 0) {
            this.f3164c.i(this);
        }
    }

    @Override // a1.s
    public final void j() {
        this.f3172h0 = true;
        this.f3139E.post(this.f3138D);
    }

    @Override // S0.l0
    public final long l() {
        if (E()) {
            return this.d0;
        }
        if (this.f3171g0) {
            return Long.MIN_VALUE;
        }
        return C().f6383u;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0128  */
    @Override // S0.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean o(Y y8) {
        long max;
        long j9;
        long j10;
        List list;
        long j11;
        long j12;
        j jVar;
        j jVar2;
        long j13;
        Uri uri;
        J0.c cVar;
        long j14;
        long j15;
        long j16;
        j jVar3;
        k kVar;
        Uri uri2;
        long j17;
        J0.l lVar;
        int i9;
        i d4;
        long j18;
        boolean z8;
        boolean z9;
        long j19;
        byte[] bArr;
        boolean z10;
        byte[] bArr2;
        A0.h hVar;
        J0.i iVar;
        W0.n nVar;
        i iVar2;
        A0.k kVar2;
        A0.h hVar2;
        boolean z11;
        o1.i iVar3;
        b bVar;
        C1521p c1521p;
        C1526u c1526u;
        byte[] bArr3;
        A0.h hVar3;
        String str;
        J0.b bVar2;
        boolean z12;
        if (!this.f3171g0) {
            W0.n nVar2 = this.f3179w;
            if (!nVar2.d() && !nVar2.c()) {
                long j20 = -9223372036854775807L;
                if (E()) {
                    List list2 = Collections.EMPTY_LIST;
                    long j21 = this.d0;
                    for (q qVar : this.f3143I) {
                        qVar.f6094t = this.d0;
                    }
                    list = list2;
                    j9 = -9223372036854775807L;
                    j11 = j21;
                    j10 = j11;
                } else {
                    k C8 = C();
                    boolean z13 = C8.f3077U;
                    long j22 = C8.f6382t;
                    if (z13 && C8.h()) {
                        long j23 = C8.f3080X;
                        max = j23 != -9223372036854775807L ? j22 + j23 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.f3165c0, j22);
                    }
                    long j24 = this.f3165c0;
                    boolean z14 = this.P;
                    List list3 = this.f3136B;
                    if (z14) {
                        q[] qVarArr = this.f3143I;
                        int length = qVarArr.length;
                        int i10 = 0;
                        while (i10 < length) {
                            j24 = Math.max(j24, qVarArr[i10].o());
                            i10++;
                            j20 = j20;
                        }
                    }
                    j9 = j20;
                    j10 = j24;
                    list = list3;
                    j11 = max;
                }
                f fVar = this.f3182z;
                fVar.f3031c = null;
                fVar.f3030b = false;
                fVar.f3032d = null;
                boolean z15 = this.f3150Q || !list.isEmpty();
                j jVar4 = this.f3166d;
                k kVar3 = list.isEmpty() ? null : (k) AbstractC1484t.j(list);
                int a2 = kVar3 == null ? -1 : jVar4.f3047h.a(kVar3.f6379d);
                long j25 = y8.f785a;
                long j26 = j11 - j25;
                long j27 = jVar4.f3056s;
                long j28 = j27 != j9 ? j27 - j25 : j9;
                if (kVar3 == null || jVar4.f3054q) {
                    j12 = j28;
                    jVar = jVar4;
                } else {
                    jVar = jVar4;
                    j12 = j28;
                    long j29 = kVar3.f6383u - kVar3.f6382t;
                    j26 = Math.max(0L, j26 - j29);
                    if (j12 != j9) {
                        j13 = Math.max(0L, j12 - j29);
                        jVar2 = jVar;
                        jVar2.f3055r.r(j25, j26, j13, list, jVar2.a(kVar3, j11));
                        int g2 = jVar2.f3055r.g();
                        k kVar4 = kVar3;
                        boolean z16 = a2 == g2;
                        Uri[] uriArr = jVar2.f3044e;
                        uri = uriArr[g2];
                        cVar = jVar2.f3046g;
                        if (cVar.c(uri)) {
                            fVar.f3032d = uri;
                            jVar2.f3053p = uri;
                        } else {
                            int i11 = a2;
                            J0.l a4 = cVar.a(true, uri);
                            a4.getClass();
                            jVar2.f3054q = a4.f3393c;
                            boolean z17 = a4.f3364o;
                            long j30 = a4.f3359h;
                            if (z17) {
                                j14 = j30;
                                j15 = j9;
                            } else {
                                j14 = j30;
                                j15 = (j14 + a4.f3370u) - cVar.f3284A;
                            }
                            jVar2.f3056s = j15;
                            long j31 = j14 - cVar.f3284A;
                            Pair c3 = jVar2.c(kVar4, z16, a4, j31, j11);
                            j jVar5 = jVar2;
                            long longValue = ((Long) c3.first).longValue();
                            int intValue = ((Integer) c3.second).intValue();
                            if (z16 && kVar4 != null) {
                                j16 = j31;
                                if (longValue < a4.f3362k || ((d4 = j.d(a4, longValue, intValue)) != null && j16 + d4.f3036a.f3343e < j10)) {
                                    Uri uri3 = uriArr[i11];
                                    J0.l a6 = cVar.a(true, uri3);
                                    a6.getClass();
                                    long j32 = a6.f3359h - cVar.f3284A;
                                    Pair c9 = jVar5.c(kVar4, false, a6, j32, j11);
                                    jVar3 = jVar5;
                                    kVar = kVar4;
                                    long longValue2 = ((Long) c9.first).longValue();
                                    uri2 = uri3;
                                    intValue = ((Integer) c9.second).intValue();
                                    j17 = longValue2;
                                    j16 = j32;
                                    lVar = a6;
                                    i9 = i11;
                                    if (i9 != i11 && i11 != -1) {
                                        bVar2 = (J0.b) cVar.f3288d.get(uriArr[i11]);
                                        if (bVar2 != null) {
                                            bVar2.f3281x = false;
                                        }
                                    }
                                    j18 = lVar.f3362k;
                                    if (j17 >= j18) {
                                        jVar3.f3051n = new C0252b();
                                    } else {
                                        i d7 = j.d(lVar, j17, intValue);
                                        if (d7 == null) {
                                            if (lVar.f3364o) {
                                                if (!z15) {
                                                    AbstractC1451L abstractC1451L = lVar.f3367r;
                                                    if (!abstractC1451L.isEmpty()) {
                                                        d7 = new i((J0.j) AbstractC1484t.j(abstractC1451L), (j18 + abstractC1451L.size()) - 1, -1);
                                                    }
                                                }
                                                fVar.f3030b = true;
                                            } else {
                                                fVar.f3032d = uri2;
                                                jVar3.f3053p = uri2;
                                            }
                                        }
                                        jVar3.f3053p = null;
                                        SystemClock.elapsedRealtime();
                                        J0.j jVar6 = d7.f3036a;
                                        J0.i iVar4 = jVar6.f3340b;
                                        String str2 = lVar.f3391a;
                                        Uri y9 = (iVar4 == null || (str = iVar4.f3345t) == null) ? null : AbstractC1506a.y(str2, str);
                                        e e9 = jVar3.e(y9, i9, true);
                                        fVar.f3031c = e9;
                                        if (e9 == null) {
                                            String str3 = jVar6.f3345t;
                                            Uri y10 = str3 == null ? null : AbstractC1506a.y(str2, str3);
                                            long j33 = j11;
                                            e e10 = jVar3.e(y10, i9, false);
                                            fVar.f3031c = e10;
                                            if (e10 == null) {
                                                boolean z18 = jVar6 instanceof J0.g;
                                                boolean z19 = lVar.f3393c;
                                                boolean z20 = z18 ? ((J0.g) jVar6).f3332y || (d7.f3038c == 0 && z19) : z19;
                                                long j34 = jVar6.f3343e;
                                                if (kVar == null) {
                                                    AtomicInteger atomicInteger = k.f3057Z;
                                                } else if (!uri2.equals(kVar.f3084z) || !kVar.f3077U) {
                                                    long j35 = j16 + j34;
                                                    if (!z20 || j35 < j33) {
                                                        z8 = true;
                                                        z9 = d7.f3039d;
                                                        if (z8 || !z9) {
                                                            C1372o c1372o = jVar3.f3045f[i9];
                                                            int k2 = jVar3.f3055r.k();
                                                            Object o8 = jVar3.f3055r.o();
                                                            boolean z21 = jVar3.l;
                                                            x xVar = jVar3.f3049j;
                                                            if (y10 != null) {
                                                                xVar.getClass();
                                                                j19 = j34;
                                                                bArr = null;
                                                            } else {
                                                                j19 = j34;
                                                                bArr = (byte[]) ((d) xVar.f2012b).get(y10);
                                                            }
                                                            byte[] bArr4 = y9 != null ? null : (byte[]) ((d) xVar.f2012b).get(y9);
                                                            AtomicInteger atomicInteger2 = k.f3057Z;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri y11 = AbstractC1506a.y(str2, jVar6.f3339a);
                                                            int i12 = !z9 ? 8 : 0;
                                                            AbstractC1506a.k(y11, "The uri must be set.");
                                                            A0.k kVar5 = new A0.k(y11, 1, null, map, jVar6.f3347v, jVar6.f3348w, null, i12);
                                                            z10 = bArr == null;
                                                            if (z10) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str4 = jVar6.f3346u;
                                                                str4.getClass();
                                                                bArr2 = k.f(str4);
                                                            }
                                                            A0.h hVar4 = jVar3.f3041b;
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                hVar = new a(hVar4, bArr, bArr2);
                                                            } else {
                                                                hVar = hVar4;
                                                            }
                                                            iVar = jVar6.f3340b;
                                                            if (iVar == null) {
                                                                boolean z22 = bArr4 != null;
                                                                if (z22) {
                                                                    String str5 = iVar.f3346u;
                                                                    str5.getClass();
                                                                    bArr3 = k.f(str5);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z23 = z22;
                                                                Uri y12 = AbstractC1506a.y(str2, iVar.f3339a);
                                                                AbstractC1506a.k(y12, "The uri must be set.");
                                                                nVar = nVar2;
                                                                iVar2 = d7;
                                                                A0.k kVar6 = new A0.k(y12, 1, null, map, iVar.f3347v, iVar.f3348w, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    hVar3 = new a(hVar4, bArr4, bArr3);
                                                                } else {
                                                                    hVar3 = hVar4;
                                                                }
                                                                z11 = z23;
                                                                hVar2 = hVar3;
                                                                kVar2 = kVar6;
                                                            } else {
                                                                nVar = nVar2;
                                                                iVar2 = d7;
                                                                kVar2 = null;
                                                                hVar2 = null;
                                                                z11 = false;
                                                            }
                                                            long j36 = j16 + j19;
                                                            long j37 = j36 + jVar6.f3341c;
                                                            int i13 = lVar.f3361j + jVar6.f3342d;
                                                            if (kVar == null) {
                                                                A0.k kVar7 = kVar.f3061D;
                                                                b bVar3 = ((kVar2 == kVar7 || (kVar2 != null && kVar7 != null && kVar2.f40a.equals(kVar7.f40a) && (kVar2.f44e > kVar7.f44e ? 1 : (kVar2.f44e == kVar7.f44e ? 0 : -1)) == 0)) && (uri2.equals(kVar.f3084z) && kVar.f3077U) && !kVar.f3079W && kVar.f3083y == i13) ? kVar.P : null;
                                                                iVar3 = kVar.f3069L;
                                                                c1521p = kVar.f3070M;
                                                                bVar = bVar3;
                                                            } else {
                                                                iVar3 = new o1.i(null);
                                                                bVar = null;
                                                                c1521p = new C1521p(10);
                                                            }
                                                            o1.i iVar5 = iVar3;
                                                            boolean z24 = !z9;
                                                            SparseArray sparseArray = (SparseArray) jVar3.f3043d.f1314b;
                                                            c1526u = (C1526u) sparseArray.get(i13);
                                                            if (c1526u == null) {
                                                                c1526u = new C1526u(9223372036854775806L);
                                                                sparseArray.put(i13, c1526u);
                                                            }
                                                            fVar.f3031c = new k(jVar3.f3040a, hVar, kVar5, c1372o, z10, hVar2, kVar2, z11, uri2, jVar3.f3048i, k2, o8, j36, j37, iVar2.f3037b, iVar2.f3038c, z24, i13, jVar6.f3349x, z21, c1526u, jVar6.f3344f, bVar, iVar5, c1521p, z8, z20, jVar3.f3050k);
                                                            z12 = fVar.f3030b;
                                                            T0.e eVar = (T0.e) fVar.f3031c;
                                                            Uri uri4 = (Uri) fVar.f3032d;
                                                            if (!z12) {
                                                                this.d0 = j9;
                                                                this.f3171g0 = true;
                                                                return true;
                                                            }
                                                            if (eVar == null) {
                                                                if (uri4 == null) {
                                                                    return false;
                                                                }
                                                                ((J0.b) ((l) this.f3164c.f4340a).f3096b.f3288d.get(uri4)).c(true);
                                                                return false;
                                                            }
                                                            if (eVar instanceof k) {
                                                                k kVar8 = (k) eVar;
                                                                ArrayList arrayList = this.f3135A;
                                                                if (!arrayList.isEmpty()) {
                                                                    if (!C().h()) {
                                                                        B(arrayList.size() - 1);
                                                                    }
                                                                    if (kVar8.f3058A && kVar8.f3081Y) {
                                                                        int size = arrayList.size() - 1;
                                                                        while (true) {
                                                                            if (size < 0) {
                                                                                break;
                                                                            }
                                                                            long j38 = ((k) arrayList.get(size)).f6382t;
                                                                            long j39 = kVar8.f6382t;
                                                                            if (j38 < j39) {
                                                                                break;
                                                                            }
                                                                            if (j38 == j39 && g(size)) {
                                                                                B(size);
                                                                                kVar8.f3081Y = false;
                                                                                break;
                                                                            }
                                                                            size--;
                                                                        }
                                                                    }
                                                                }
                                                                this.f3175k0 = kVar8;
                                                                this.f3152S = kVar8.f6379d;
                                                                this.d0 = -9223372036854775807L;
                                                                arrayList.add(kVar8);
                                                                C1447H C9 = AbstractC1451L.C();
                                                                for (q qVar2 : this.f3143I) {
                                                                    C9.a(Integer.valueOf(qVar2.f6091q + qVar2.f6090p));
                                                                }
                                                                i0 f9 = C9.f();
                                                                kVar8.f3073Q = this;
                                                                kVar8.f3078V = f9;
                                                                for (q qVar3 : this.f3143I) {
                                                                    qVar3.getClass();
                                                                    qVar3.f6072C = kVar8.f3082x;
                                                                    if (kVar8.f3081Y) {
                                                                        qVar3.f6076G = true;
                                                                    }
                                                                }
                                                            }
                                                            this.f3142H = eVar;
                                                            nVar.f(eVar, this, this.f3178v.k(eVar.f6378c));
                                                            return true;
                                                        }
                                                    }
                                                }
                                                z8 = false;
                                                z9 = d7.f3039d;
                                                if (z8) {
                                                }
                                                C1372o c1372o2 = jVar3.f3045f[i9];
                                                int k22 = jVar3.f3055r.k();
                                                Object o82 = jVar3.f3055r.o();
                                                boolean z212 = jVar3.l;
                                                x xVar2 = jVar3.f3049j;
                                                if (y10 != null) {
                                                }
                                                if (y9 != null) {
                                                }
                                                AtomicInteger atomicInteger22 = k.f3057Z;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri y112 = AbstractC1506a.y(str2, jVar6.f3339a);
                                                if (!z9) {
                                                }
                                                AbstractC1506a.k(y112, "The uri must be set.");
                                                A0.k kVar52 = new A0.k(y112, 1, null, map2, jVar6.f3347v, jVar6.f3348w, null, i12);
                                                if (bArr == null) {
                                                }
                                                if (z10) {
                                                }
                                                A0.h hVar42 = jVar3.f3041b;
                                                if (bArr == null) {
                                                }
                                                iVar = jVar6.f3340b;
                                                if (iVar == null) {
                                                }
                                                long j362 = j16 + j19;
                                                long j372 = j362 + jVar6.f3341c;
                                                int i132 = lVar.f3361j + jVar6.f3342d;
                                                if (kVar == null) {
                                                }
                                                o1.i iVar52 = iVar3;
                                                boolean z242 = !z9;
                                                SparseArray sparseArray2 = (SparseArray) jVar3.f3043d.f1314b;
                                                c1526u = (C1526u) sparseArray2.get(i132);
                                                if (c1526u == null) {
                                                }
                                                fVar.f3031c = new k(jVar3.f3040a, hVar, kVar52, c1372o2, z10, hVar2, kVar2, z11, uri2, jVar3.f3048i, k22, o82, j362, j372, iVar2.f3037b, iVar2.f3038c, z242, i132, jVar6.f3349x, z212, c1526u, jVar6.f3344f, bVar, iVar52, c1521p, z8, z20, jVar3.f3050k);
                                                z12 = fVar.f3030b;
                                                T0.e eVar2 = (T0.e) fVar.f3031c;
                                                Uri uri42 = (Uri) fVar.f3032d;
                                                if (!z12) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                j16 = j31;
                            }
                            jVar3 = jVar5;
                            kVar = kVar4;
                            j17 = longValue;
                            lVar = a4;
                            uri2 = uri;
                            i9 = g2;
                            if (i9 != i11) {
                                bVar2 = (J0.b) cVar.f3288d.get(uriArr[i11]);
                                if (bVar2 != null) {
                                }
                            }
                            j18 = lVar.f3362k;
                            if (j17 >= j18) {
                            }
                        }
                        nVar = nVar2;
                        z12 = fVar.f3030b;
                        T0.e eVar22 = (T0.e) fVar.f3031c;
                        Uri uri422 = (Uri) fVar.f3032d;
                        if (!z12) {
                        }
                    }
                }
                jVar2 = jVar;
                j13 = j12;
                jVar2.f3055r.r(j25, j26, j13, list, jVar2.a(kVar3, j11));
                int g22 = jVar2.f3055r.g();
                k kVar42 = kVar3;
                if (a2 == g22) {
                }
                Uri[] uriArr2 = jVar2.f3044e;
                uri = uriArr2[g22];
                cVar = jVar2.f3046g;
                if (cVar.c(uri)) {
                }
                nVar = nVar2;
                z12 = fVar.f3030b;
                T0.e eVar222 = (T0.e) fVar.f3031c;
                Uri uri4222 = (Uri) fVar.f3032d;
                if (!z12) {
                }
            }
        }
        return false;
    }

    @Override // W0.i
    public final I1.f p(W0.k kVar, long j9, long j10, IOException iOException, int i9) {
        boolean z8;
        I1.f fVar;
        int i10;
        T0.e eVar = (T0.e) kVar;
        boolean z9 = eVar instanceof k;
        if (z9 && !((k) eVar).h() && (iOException instanceof w) && ((i10 = ((w) iOException).f88d) == 410 || i10 == 404)) {
            return W0.n.f7219d;
        }
        long j11 = eVar.f6384v.f2b;
        Uri uri = eVar.f6384v.f3c;
        B b9 = new B(j10);
        AbstractC1527v.Y(eVar.f6382t);
        AbstractC1527v.Y(eVar.f6383u);
        L0.w wVar = new L0.w(iOException, i9);
        j jVar = this.f3166d;
        W0.h g2 = AbstractC1032b.g(jVar.f3055r);
        this.f3178v.getClass();
        I1.f j12 = C1563d.j(g2, wVar);
        if (j12 == null || j12.f3234a != 2) {
            z8 = false;
        } else {
            V0.r rVar = jVar.f3055r;
            z8 = rVar.m(rVar.u(jVar.f3047h.a(eVar.f6379d)), j12.f3235b);
        }
        if (z8) {
            if (z9 && j11 == 0) {
                ArrayList arrayList = this.f3135A;
                AbstractC1506a.i(((k) arrayList.remove(arrayList.size() - 1)) == eVar);
                if (arrayList.isEmpty()) {
                    this.d0 = this.f3165c0;
                } else {
                    ((k) AbstractC1484t.j(arrayList)).f3079W = true;
                }
            }
            fVar = W0.n.f7220e;
        } else {
            long m = C1563d.m(wVar);
            fVar = m != -9223372036854775807L ? new I1.f(0, m, false) : W0.n.f7221f;
        }
        I1.f fVar2 = fVar;
        boolean a2 = fVar2.a();
        this.f3180x.f(b9, eVar.f6378c, this.f3162b, eVar.f6379d, eVar.f6380e, eVar.f6381f, eVar.f6382t, eVar.f6383u, iOException, !a2);
        if (!a2) {
            this.f3142H = null;
        }
        if (z8) {
            if (!this.f3150Q) {
                X x8 = new X();
                x8.f782a = this.f3165c0;
                o(new Y(x8));
                return fVar2;
            }
            this.f3164c.i(this);
        }
        return fVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W0.i
    public final void r(W0.k kVar, long j9, long j10) {
        T0.e eVar = (T0.e) kVar;
        this.f3142H = null;
        j jVar = this.f3166d;
        if (eVar instanceof e) {
            e eVar2 = (e) eVar;
            jVar.m = eVar2.f3026w;
            Uri uri = eVar2.f6377b.f40a;
            byte[] bArr = eVar2.f3028y;
            bArr.getClass();
            x xVar = jVar.f3049j;
            xVar.getClass();
            uri.getClass();
        }
        long j11 = eVar.f6376a;
        Uri uri2 = eVar.f6384v.f3c;
        B b9 = new B(j10);
        this.f3178v.getClass();
        this.f3180x.e(b9, eVar.f6378c, this.f3162b, eVar.f6379d, eVar.f6380e, eVar.f6381f, eVar.f6382t, eVar.f6383u);
        if (this.f3150Q) {
            this.f3164c.i(this);
            return;
        }
        X x8 = new X();
        x8.f782a = this.f3165c0;
        o(new Y(x8));
    }

    @Override // S0.l0
    public final long s() {
        if (this.f3171g0) {
            return Long.MIN_VALUE;
        }
        if (E()) {
            return this.d0;
        }
        long j9 = this.f3165c0;
        k C8 = C();
        if (!C8.f3077U) {
            ArrayList arrayList = this.f3135A;
            C8 = arrayList.size() > 1 ? (k) arrayList.get(arrayList.size() - 2) : null;
        }
        if (C8 != null) {
            j9 = Math.max(j9, C8.f6383u);
        }
        if (this.P) {
            for (q qVar : this.f3143I) {
                j9 = Math.max(j9, qVar.n());
            }
        }
        return j9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v15, types: [I0.q[]] */
    /* JADX WARN: Type inference failed for: r2v1, types: [I0.q[]] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [a1.I] */
    /* JADX WARN: Type inference failed for: r6v4, types: [I0.q, S0.i0] */
    /* JADX WARN: Type inference failed for: r6v5, types: [a1.p] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // a1.s
    public final I w(int i9, int i10) {
        Integer valueOf = Integer.valueOf(i10);
        Set set = f3134l0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.f3145K;
        SparseIntArray sparseIntArray = this.f3146L;
        ?? r62 = 0;
        r62 = 0;
        if (contains) {
            AbstractC1506a.c(set.contains(Integer.valueOf(i10)));
            int i11 = sparseIntArray.get(i10, -1);
            if (i11 != -1) {
                if (hashSet.add(Integer.valueOf(i10))) {
                    this.f3144J[i11] = i9;
                }
                r62 = this.f3144J[i11] == i9 ? this.f3143I[i11] : y(i9, i10);
            }
        } else {
            int i12 = 0;
            while (true) {
                ?? r22 = this.f3143I;
                if (i12 >= r22.length) {
                    break;
                }
                if (this.f3144J[i12] == i9) {
                    r62 = r22[i12];
                    break;
                }
                i12++;
            }
        }
        if (r62 == 0) {
            if (this.f3172h0) {
                return y(i9, i10);
            }
            int length = this.f3143I.length;
            boolean z8 = i10 == 1 || i10 == 2;
            r62 = new q(this.f3167e, this.f3176t, this.f3177u, this.f3141G);
            r62.f6094t = this.f3165c0;
            if (z8) {
                r62.f3133I = this.f3174j0;
                r62.f6100z = true;
            }
            long j9 = this.f3173i0;
            if (r62.f6075F != j9) {
                r62.f6075F = j9;
                r62.f6100z = true;
            }
            if (this.f3175k0 != null) {
                r62.f6072C = r2.f3082x;
            }
            r62.f6082f = this;
            int i13 = length + 1;
            int[] copyOf = Arrays.copyOf(this.f3144J, i13);
            this.f3144J = copyOf;
            copyOf[length] = i9;
            q[] qVarArr = this.f3143I;
            String str = AbstractC1527v.f17731a;
            ?? copyOf2 = Arrays.copyOf(qVarArr, qVarArr.length + 1);
            copyOf2[qVarArr.length] = r62;
            this.f3143I = (q[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f3163b0, i13);
            this.f3163b0 = copyOf3;
            copyOf3[length] = z8;
            this.f3159Z |= z8;
            hashSet.add(Integer.valueOf(i10));
            sparseIntArray.append(i10, length);
            if (D(i10) > D(this.f3148N)) {
                this.f3149O = length;
                this.f3148N = i10;
            }
            this.f3161a0 = Arrays.copyOf(this.f3161a0, i13);
        }
        if (i10 != 5) {
            return r62;
        }
        if (this.f3147M == null) {
            this.f3147M = new p(r62, this.f3181y);
        }
        return this.f3147M;
    }

    @Override // S0.l0
    public final void x(long j9) {
        W0.n nVar = this.f3179w;
        if (nVar.c() || E()) {
            return;
        }
        boolean d4 = nVar.d();
        j jVar = this.f3166d;
        List list = this.f3136B;
        if (d4) {
            this.f3142H.getClass();
            if (jVar.f3051n != null ? false : jVar.f3055r.q(j9, this.f3142H, list)) {
                nVar.b();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && jVar.b((k) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            B(size);
        }
        int size2 = (jVar.f3051n != null || jVar.f3055r.length() < 2) ? list.size() : jVar.f3055r.t(list, j9);
        if (size2 < this.f3135A.size()) {
            B(size2);
        }
    }

    public final t0 z(C1353P[] c1353pArr) {
        for (int i9 = 0; i9 < c1353pArr.length; i9++) {
            C1353P c1353p = c1353pArr[i9];
            C1372o[] c1372oArr = new C1372o[c1353p.f16804a];
            for (int i10 = 0; i10 < c1353p.f16804a; i10++) {
                C1372o c1372o = c1353p.f16807d[i10];
                int c3 = this.f3176t.c(c1372o);
                C1371n a2 = c1372o.a();
                a2.f16919N = c3;
                c1372oArr[i10] = new C1372o(a2);
            }
            c1353pArr[i9] = new C1353P(c1353p.f16805b, c1372oArr);
        }
        return new t0(c1353pArr);
    }

    @Override // a1.s
    public final void h(C c3) {
    }
}
