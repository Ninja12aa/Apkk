package I0;

import A0.B;
import C0.X;
import C0.Y;
import C0.z0;
import L0.w;
import S0.C0264n;
import S0.G;
import S0.H;
import S0.j0;
import S0.t0;
import android.net.Uri;
import android.util.SparseArray;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import o4.AbstractC1032b;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1342E;
import v0.C1353P;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class l implements H, J0.t {

    /* renamed from: A, reason: collision with root package name */
    public final int f3085A;

    /* renamed from: B, reason: collision with root package name */
    public final D0.o f3086B;

    /* renamed from: C, reason: collision with root package name */
    public final L5.c f3087C = new L5.c(this);

    /* renamed from: D, reason: collision with root package name */
    public G f3088D;

    /* renamed from: E, reason: collision with root package name */
    public int f3089E;

    /* renamed from: F, reason: collision with root package name */
    public t0 f3090F;

    /* renamed from: G, reason: collision with root package name */
    public r[] f3091G;

    /* renamed from: H, reason: collision with root package name */
    public r[] f3092H;

    /* renamed from: I, reason: collision with root package name */
    public int f3093I;

    /* renamed from: J, reason: collision with root package name */
    public C0264n f3094J;

    /* renamed from: a, reason: collision with root package name */
    public final c f3095a;

    /* renamed from: b, reason: collision with root package name */
    public final J0.c f3096b;

    /* renamed from: c, reason: collision with root package name */
    public final D0.n f3097c;

    /* renamed from: d, reason: collision with root package name */
    public final B f3098d;

    /* renamed from: e, reason: collision with root package name */
    public final H0.j f3099e;

    /* renamed from: f, reason: collision with root package name */
    public final H0.f f3100f;

    /* renamed from: t, reason: collision with root package name */
    public final C1563d f3101t;

    /* renamed from: u, reason: collision with root package name */
    public final H0.f f3102u;

    /* renamed from: v, reason: collision with root package name */
    public final W0.e f3103v;

    /* renamed from: w, reason: collision with root package name */
    public final IdentityHashMap f3104w;

    /* renamed from: x, reason: collision with root package name */
    public final D0.n f3105x;

    /* renamed from: y, reason: collision with root package name */
    public final i4.e f3106y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f3107z;

    public l(c cVar, J0.c cVar2, D0.n nVar, B b9, H0.j jVar, H0.f fVar, C1563d c1563d, H0.f fVar2, W0.e eVar, i4.e eVar2, boolean z8, int i9, D0.o oVar) {
        this.f3095a = cVar;
        this.f3096b = cVar2;
        this.f3097c = nVar;
        this.f3098d = b9;
        this.f3099e = jVar;
        this.f3100f = fVar;
        this.f3101t = c1563d;
        this.f3102u = fVar2;
        this.f3103v = eVar;
        this.f3106y = eVar2;
        this.f3107z = z8;
        this.f3085A = i9;
        this.f3086B = oVar;
        eVar2.getClass();
        C1448I c1448i = AbstractC1451L.f17499b;
        i0 i0Var = i0.f17552e;
        this.f3094J = new C0264n(i0Var, i0Var);
        this.f3104w = new IdentityHashMap();
        this.f3105x = new D0.n(6);
        this.f3091G = new r[0];
        this.f3092H = new r[0];
    }

    public static C1372o f(C1372o c1372o, C1372o c1372o2, boolean z8) {
        C1340C c1340c;
        int i9;
        String str;
        String str2;
        AbstractC1451L abstractC1451L;
        int i10;
        int i11;
        String str3;
        C1448I c1448i = AbstractC1451L.f17499b;
        i0 i0Var = i0.f17552e;
        if (c1372o2 != null) {
            str2 = c1372o2.f16969k;
            c1340c = c1372o2.l;
            i10 = c1372o2.f16949F;
            i9 = c1372o2.f16963e;
            i11 = c1372o2.f16964f;
            str = c1372o2.f16962d;
            str3 = c1372o2.f16960b;
            abstractC1451L = c1372o2.f16961c;
        } else {
            String u6 = AbstractC1527v.u(1, c1372o.f16969k);
            c1340c = c1372o.l;
            if (z8) {
                i10 = c1372o.f16949F;
                i9 = c1372o.f16963e;
                i11 = c1372o.f16964f;
                str = c1372o.f16962d;
                str3 = c1372o.f16960b;
                str2 = u6;
                abstractC1451L = c1372o.f16961c;
            } else {
                i9 = 0;
                str = null;
                str2 = u6;
                abstractC1451L = i0Var;
                i10 = -1;
                i11 = 0;
                str3 = null;
            }
        }
        String d4 = AbstractC1341D.d(str2);
        int i12 = z8 ? c1372o.f16966h : -1;
        int i13 = z8 ? c1372o.f16967i : -1;
        C1371n c1371n = new C1371n();
        c1371n.f16920a = c1372o.f16959a;
        c1371n.f16921b = str3;
        c1371n.f16922c = AbstractC1451L.D(abstractC1451L);
        c1371n.l = AbstractC1341D.n(c1372o.m);
        c1371n.m = AbstractC1341D.n(d4);
        c1371n.f16929j = str2;
        c1371n.f16930k = c1340c;
        c1371n.f16927h = i12;
        c1371n.f16928i = i13;
        c1371n.f16910E = i10;
        c1371n.f16924e = i9;
        c1371n.f16925f = i11;
        c1371n.f16923d = str;
        return new C1372o(c1371n);
    }

    @Override // J0.t
    public final void a() {
        long j9;
        for (r rVar : this.f3091G) {
            ArrayList arrayList = rVar.f3135A;
            if (!arrayList.isEmpty()) {
                k kVar = (k) AbstractC1484t.j(arrayList);
                j jVar = rVar.f3166d;
                int b9 = jVar.b(kVar);
                if (b9 == 1) {
                    if (!kVar.h()) {
                        int i9 = kVar.f3059B;
                        AbstractC1506a.i(i9 != -1);
                        J0.l a2 = jVar.f3046g.a(false, jVar.f3044e[jVar.f3047h.a(kVar.f6379d)]);
                        a2.getClass();
                        int i10 = (int) (kVar.f6425w - a2.f3362k);
                        if (i10 < 0) {
                            j9 = 0;
                        } else {
                            AbstractC1451L abstractC1451L = a2.f3367r;
                            j9 = ((J0.g) (i10 < abstractC1451L.size() ? ((J0.i) abstractC1451L.get(i10)).f3338z : a2.f3368s).get(i9)).f3341c;
                        }
                        kVar.f3080X = j9;
                    }
                } else if (b9 == 0) {
                    rVar.f3139E.post(new A6.l(13, rVar, kVar));
                } else if (b9 == 2 && !rVar.f3171g0) {
                    W0.n nVar = rVar.f3179w;
                    if (nVar.d()) {
                        nVar.b();
                    }
                }
            }
        }
        this.f3088D.i(this);
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        r[] rVarArr = this.f3092H;
        int length = rVarArr.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                break;
            }
            r rVar = rVarArr[i9];
            if (rVar.f3148N == 2) {
                j jVar = rVar.f3166d;
                int l = jVar.f3055r.l();
                Uri[] uriArr = jVar.f3044e;
                int length2 = uriArr.length;
                J0.c cVar = jVar.f3046g;
                J0.l a2 = (l >= length2 || l == -1) ? null : cVar.a(true, uriArr[jVar.f3055r.g()]);
                if (a2 != null) {
                    AbstractC1451L abstractC1451L = a2.f3367r;
                    if (!abstractC1451L.isEmpty()) {
                        long j10 = a2.f3359h - cVar.f3284A;
                        long j11 = j9 - j10;
                        int c3 = AbstractC1527v.c(abstractC1451L, Long.valueOf(j11), true);
                        long j12 = ((J0.i) abstractC1451L.get(c3)).f3343e;
                        return z0Var.a(j11, j12, (!a2.f3393c || c3 == abstractC1451L.size() - 1) ? j12 : ((J0.i) abstractC1451L.get(c3 + 1)).f3343e) + j10;
                    }
                }
            } else {
                i9++;
            }
        }
        return j9;
    }

    @Override // S0.l0
    public final boolean c() {
        return this.f3094J.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if ((((J0.b) r9.f3046g.f3288d.get(r18)) == null ? !J0.b.a(r4, r13) : false) == false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0056 A[SYNTHETIC] */
    @Override // J0.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(Uri uri, w wVar, boolean z8) {
        long j9;
        int i9;
        boolean z9;
        int u6;
        boolean z10 = true;
        for (r rVar : this.f3091G) {
            j jVar = rVar.f3166d;
            Uri[] uriArr = jVar.f3044e;
            if (AbstractC1527v.l(uriArr, uri)) {
                if (!z8) {
                    W0.h g2 = AbstractC1032b.g(jVar.f3055r);
                    rVar.f3178v.getClass();
                    I1.f j10 = C1563d.j(g2, wVar);
                    if (j10 != null && j10.f3234a == 2) {
                        j9 = j10.f3235b;
                        i9 = 0;
                        while (true) {
                            if (i9 < uriArr.length) {
                                i9 = -1;
                                break;
                            }
                            if (uriArr[i9].equals(uri)) {
                                break;
                            }
                            i9++;
                        }
                        if (i9 != -1 && (u6 = jVar.f3055r.u(i9)) != -1) {
                            jVar.f3052o = uri;
                            if (j9 != -9223372036854775807L && jVar.f3055r.m(u6, j9)) {
                            }
                            z9 = false;
                        }
                        z9 = true;
                    }
                }
                j9 = -9223372036854775807L;
                i9 = 0;
                while (true) {
                    if (i9 < uriArr.length) {
                    }
                    i9++;
                }
                if (i9 != -1) {
                    jVar.f3052o = uri;
                    if (j9 != -9223372036854775807L) {
                    }
                    z9 = false;
                }
                z9 = true;
            } else {
                z9 = true;
            }
            z10 &= z9;
        }
        this.f3088D.i(this);
        return z10;
    }

    public final r e(String str, int i9, Uri[] uriArr, C1372o[] c1372oArr, C1372o c1372o, List list, Map map, long j9) {
        j jVar = new j(this.f3095a, this.f3096b, uriArr, c1372oArr, this.f3097c, this.f3098d, this.f3105x, list, this.f3086B);
        H0.f fVar = this.f3102u;
        return new r(str, i9, this.f3087C, jVar, map, this.f3103v, j9, c1372o, this.f3099e, this.f3100f, this.f3101t, fVar, this.f3085A);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ad, code lost:
    
        if (r5[r0] != 1) goto L38;
     */
    @Override // S0.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(G g2, long j9) {
        boolean z8;
        List list;
        HashSet hashSet;
        int i9;
        ArrayList arrayList;
        ArrayList arrayList2;
        int i10;
        HashSet hashSet2;
        int i11;
        boolean z9;
        int i12;
        boolean z10;
        boolean z11;
        Uri[] uriArr;
        boolean z12;
        int i13;
        this.f3088D = g2;
        J0.c cVar = this.f3096b;
        cVar.getClass();
        cVar.f3289e.add(this);
        J0.o oVar = cVar.f3294w;
        oVar.getClass();
        Map map = Collections.EMPTY_MAP;
        List list2 = oVar.f3384e;
        boolean isEmpty = list2.isEmpty();
        this.f3089E = 0;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        c cVar2 = this.f3095a;
        boolean z13 = this.f3107z;
        List list3 = oVar.f3386g;
        if (isEmpty) {
            z8 = z13;
            list = list3;
        } else {
            int size = list2.size();
            int[] iArr = new int[size];
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            while (i14 < list2.size()) {
                C1372o c1372o = ((J0.n) list2.get(i14)).f3377b;
                if (c1372o.f16978v <= 0) {
                    String str = c1372o.f16969k;
                    if (AbstractC1527v.u(2, str) == null) {
                        i13 = 1;
                        if (AbstractC1527v.u(1, str) != null) {
                            iArr[i14] = 1;
                            i16++;
                        } else {
                            iArr[i14] = -1;
                        }
                        i14 += i13;
                    }
                }
                i13 = 1;
                iArr[i14] = 2;
                i15++;
                i14 += i13;
            }
            if (i15 > 0) {
                z9 = false;
                i12 = i15;
                z11 = true;
                z10 = z13;
            } else if (i16 < size) {
                i12 = size - i16;
                z10 = z13;
                z9 = true;
                z11 = false;
            } else {
                z9 = false;
                i12 = size;
                z10 = z13;
                z11 = false;
            }
            Uri[] uriArr2 = new Uri[i12];
            C1372o[] c1372oArr = new C1372o[i12];
            int[] iArr2 = new int[i12];
            int i17 = 0;
            int i18 = 0;
            boolean z14 = z11;
            while (i17 < list2.size()) {
                if (z14) {
                    uriArr = uriArr2;
                    if (iArr[i17] != 2) {
                        z12 = true;
                        i17++;
                        uriArr2 = uriArr;
                    }
                } else {
                    uriArr = uriArr2;
                }
                if (z9) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                J0.n nVar = (J0.n) list2.get(i17);
                uriArr[i18] = nVar.f3376a;
                c1372oArr[i18] = nVar.f3377b;
                iArr2[i18] = i17;
                i18++;
                i17++;
                uriArr2 = uriArr;
            }
            Uri[] uriArr3 = uriArr2;
            String str2 = c1372oArr[0].f16969k;
            int t5 = AbstractC1527v.t(2, str2);
            int t6 = AbstractC1527v.t(1, str2);
            boolean z15 = (t6 == 1 || (t6 == 0 && list3.isEmpty())) && t5 <= 1 && t6 + t5 > 0;
            int i19 = (z14 || t6 <= 0) ? 0 : 1;
            z8 = z10;
            list = list3;
            r e9 = e("main", i19, uriArr3, c1372oArr, oVar.f3389j, oVar.f3390k, map, j9);
            arrayList3.add(e9);
            arrayList4.add(iArr2);
            if (z8 && z15) {
                ArrayList arrayList5 = new ArrayList();
                C1372o c1372o2 = oVar.f3389j;
                if (t5 > 0) {
                    C1372o[] c1372oArr2 = new C1372o[i12];
                    int i20 = 0;
                    while (i20 < i12) {
                        C1372o c1372o3 = c1372oArr[i20];
                        String u6 = AbstractC1527v.u(2, c1372o3.f16969k);
                        String d4 = AbstractC1341D.d(u6);
                        C1371n c1371n = new C1371n();
                        c1371n.f16920a = c1372o3.f16959a;
                        c1371n.f16921b = c1372o3.f16960b;
                        c1371n.f16922c = AbstractC1451L.D(c1372o3.f16961c);
                        c1371n.l = AbstractC1341D.n(c1372o3.m);
                        c1371n.m = AbstractC1341D.n(d4);
                        c1371n.f16929j = u6;
                        c1371n.f16930k = c1372o3.l;
                        c1371n.f16927h = c1372o3.f16966h;
                        c1371n.f16928i = c1372o3.f16967i;
                        c1371n.f16937t = c1372o3.f16977u;
                        c1371n.f16938u = c1372o3.f16978v;
                        c1371n.f16941x = c1372o3.f16981y;
                        c1371n.f16924e = c1372o3.f16963e;
                        c1371n.f16925f = c1372o3.f16964f;
                        c1372oArr2[i20] = new C1372o(c1371n);
                        i20++;
                        c1372oArr = c1372oArr;
                    }
                    C1372o[] c1372oArr3 = c1372oArr;
                    arrayList5.add(new C1353P("main", c1372oArr2));
                    if (t6 > 0 && (c1372o2 != null || list.isEmpty())) {
                        arrayList5.add(new C1353P("main:audio", f(c1372oArr3[0], c1372o2, false)));
                    }
                    List list4 = oVar.f3390k;
                    if (list4 != null) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            arrayList5.add(new C1353P(h.e.i(i21, "main:cc:"), cVar2.b((C1372o) list4.get(i21))));
                        }
                    }
                } else {
                    C1372o[] c1372oArr4 = new C1372o[i12];
                    for (int i22 = 0; i22 < i12; i22++) {
                        c1372oArr4[i22] = f(c1372oArr[i22], c1372o2, true);
                    }
                    arrayList5.add(new C1353P("main", c1372oArr4));
                }
                C1371n c1371n2 = new C1371n();
                c1371n2.f16920a = "ID3";
                c1371n2.m = AbstractC1341D.n("application/id3");
                C1353P c1353p = new C1353P("main:id3", new C1372o(c1371n2));
                arrayList5.add(c1353p);
                e9.H((C1353P[]) arrayList5.toArray(new C1353P[0]), arrayList5.indexOf(c1353p));
            }
        }
        ArrayList arrayList6 = new ArrayList(list.size());
        ArrayList arrayList7 = new ArrayList(list.size());
        ArrayList arrayList8 = new ArrayList(list.size());
        HashSet hashSet3 = new HashSet();
        int i23 = 0;
        while (i23 < list.size()) {
            List list5 = list;
            String str3 = ((J0.m) list5.get(i23)).f3375c;
            if (hashSet3.add(str3)) {
                arrayList6.clear();
                arrayList7.clear();
                arrayList8.clear();
                int i24 = 0;
                boolean z16 = true;
                while (i24 < list5.size()) {
                    if (str3.equals(((J0.m) list5.get(i24)).f3375c)) {
                        J0.m mVar = (J0.m) list5.get(i24);
                        arrayList8.add(Integer.valueOf(i24));
                        arrayList6.add(mVar.f3373a);
                        C1372o c1372o4 = mVar.f3374b;
                        arrayList7.add(c1372o4);
                        i11 = 1;
                        z16 &= AbstractC1527v.t(1, c1372o4.f16969k) == 1;
                    } else {
                        i11 = 1;
                    }
                    i24 += i11;
                }
                String concat = "audio:".concat(str3);
                String str4 = AbstractC1527v.f17731a;
                list = list5;
                arrayList2 = arrayList8;
                i10 = i23;
                hashSet2 = hashSet3;
                r e10 = e(concat, 1, (Uri[]) arrayList6.toArray(new Uri[0]), (C1372o[]) arrayList7.toArray(new C1372o[0]), null, Collections.EMPTY_LIST, map, j9);
                arrayList4.add(D3.c.a0(arrayList2));
                arrayList3.add(e10);
                if (z8 && z16) {
                    e10.H(new C1353P[]{new C1353P(concat, (C1372o[]) arrayList7.toArray(new C1372o[0]))}, new int[0]);
                }
            } else {
                arrayList2 = arrayList8;
                hashSet2 = hashSet3;
                i10 = i23;
                list = list5;
            }
            i23 = i10 + 1;
            arrayList8 = arrayList2;
            hashSet3 = hashSet2;
        }
        this.f3093I = arrayList3.size();
        List list6 = oVar.f3387h;
        ArrayList arrayList9 = new ArrayList(list6.size());
        ArrayList arrayList10 = new ArrayList(list6.size());
        ArrayList arrayList11 = new ArrayList(list6.size());
        HashSet hashSet4 = new HashSet();
        int i25 = 0;
        while (i25 < list6.size()) {
            String str5 = ((J0.m) list6.get(i25)).f3375c;
            if (hashSet4.add(str5)) {
                arrayList9.clear();
                arrayList10.clear();
                arrayList11.clear();
                for (int i26 = 0; i26 < list6.size(); i26++) {
                    if (str5.equals(((J0.m) list6.get(i26)).f3375c)) {
                        J0.m mVar2 = (J0.m) list6.get(i26);
                        arrayList11.add(Integer.valueOf(i26));
                        arrayList9.add(mVar2.f3373a);
                        arrayList10.add(mVar2.f3374b);
                    }
                }
                String concat2 = "subtitle:".concat(str5);
                C1372o[] c1372oArr5 = (C1372o[]) arrayList10.toArray(new C1372o[0]);
                String str6 = AbstractC1527v.f17731a;
                Uri[] uriArr4 = (Uri[]) arrayList9.toArray(new Uri[0]);
                C1448I c1448i = AbstractC1451L.f17499b;
                hashSet = hashSet4;
                i9 = i25;
                arrayList = arrayList11;
                r e11 = e(concat2, 3, uriArr4, c1372oArr5, null, i0.f17552e, map, j9);
                arrayList4.add(D3.c.a0(arrayList));
                arrayList3.add(e11);
                int length = c1372oArr5.length;
                C1372o[] c1372oArr6 = new C1372o[length];
                for (int i27 = 0; i27 < length; i27++) {
                    c1372oArr6[i27] = cVar2.b(c1372oArr5[i27]);
                }
                e11.H(new C1353P[]{new C1353P(concat2, c1372oArr6)}, new int[0]);
            } else {
                arrayList = arrayList11;
                hashSet = hashSet4;
                i9 = i25;
            }
            i25 = i9 + 1;
            arrayList11 = arrayList;
            hashSet4 = hashSet;
        }
        this.f3091G = (r[]) arrayList3.toArray(new r[0]);
        this.f3089E = this.f3091G.length;
        for (int i28 = 0; i28 < this.f3093I; i28++) {
            this.f3091G[i28].f3166d.l = true;
        }
        for (r rVar : this.f3091G) {
            if (!rVar.f3150Q) {
                X x8 = new X();
                x8.f782a = rVar.f3165c0;
                rVar.o(new Y(x8));
            }
        }
        this.f3092H = this.f3091G;
    }

    @Override // S0.l0
    public final long l() {
        return this.f3094J.l();
    }

    @Override // S0.H
    public final long m() {
        return -9223372036854775807L;
    }

    @Override // S0.H
    public final t0 n() {
        t0 t0Var = this.f3090F;
        t0Var.getClass();
        return t0Var;
    }

    @Override // S0.l0
    public final boolean o(Y y8) {
        if (this.f3090F != null) {
            return this.f3094J.o(y8);
        }
        for (r rVar : this.f3091G) {
            if (!rVar.f3150Q) {
                X x8 = new X();
                x8.f782a = rVar.f3165c0;
                rVar.o(new Y(x8));
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0289  */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // S0.H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long q(V0.r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        IdentityHashMap identityHashMap;
        j0[] j0VarArr2;
        J0.c cVar;
        int[] iArr;
        Uri[] uriArr;
        boolean z8;
        int[] iArr2;
        int i9;
        int i10;
        j0[] j0VarArr3;
        int i11;
        j jVar;
        r[] rVarArr2;
        r rVar;
        boolean z9;
        boolean z10;
        int i12;
        ?? r9;
        int i13;
        int i14;
        int i15;
        int[] iArr3 = new int[rVarArr.length];
        int[] iArr4 = new int[rVarArr.length];
        int i16 = 0;
        while (true) {
            int length = rVarArr.length;
            identityHashMap = this.f3104w;
            if (i16 >= length) {
                break;
            }
            j0 j0Var = j0VarArr[i16];
            iArr3[i16] = j0Var == null ? -1 : ((Integer) identityHashMap.get(j0Var)).intValue();
            iArr4[i16] = -1;
            V0.r rVar2 = rVarArr[i16];
            if (rVar2 != null) {
                C1353P h9 = rVar2.h();
                int i17 = 0;
                while (true) {
                    r[] rVarArr3 = this.f3091G;
                    if (i17 < rVarArr3.length) {
                        r rVar3 = rVarArr3[i17];
                        rVar3.f();
                        if (rVar3.f3155V.b(h9) != -1) {
                            iArr4[i16] = i17;
                            break;
                        }
                        i17++;
                    }
                }
            }
            i16++;
        }
        identityHashMap.clear();
        int length2 = rVarArr.length;
        j0[] j0VarArr4 = new j0[length2];
        int length3 = rVarArr.length;
        j0[] j0VarArr5 = new j0[length3];
        int length4 = rVarArr.length;
        V0.r[] rVarArr4 = new V0.r[length4];
        boolean z11 = false;
        r[] rVarArr5 = new r[this.f3091G.length];
        int i18 = length3;
        int i19 = 0;
        int i20 = 0;
        boolean z12 = false;
        while (i19 < this.f3091G.length) {
            int i21 = length2;
            ?? r72 = z11;
            while (true) {
                j0VarArr2 = j0VarArr4;
                if (r72 >= rVarArr.length) {
                    break;
                }
                j0VarArr5[r72] = iArr3[r72] == i19 ? j0VarArr[r72] : null;
                rVarArr4[r72] = iArr4[r72] == i19 ? rVarArr[r72] : null;
                j0VarArr4 = j0VarArr2;
                r72++;
            }
            r rVar4 = this.f3091G[i19];
            rVar4.f();
            int i22 = rVar4.f3151R;
            int i23 = i19;
            ?? r62 = z11;
            while (r62 < length4) {
                n nVar = (n) j0VarArr5[r62];
                if (nVar == null || (rVarArr4[r62] != null && zArr[r62])) {
                    i14 = r62;
                    i15 = i22;
                } else {
                    i14 = r62;
                    rVar4.f3151R--;
                    i15 = i22;
                    if (nVar.f3122c != -1) {
                        r rVar5 = nVar.f3121b;
                        rVar5.f();
                        rVar5.f3157X.getClass();
                        int i24 = rVar5.f3157X[nVar.f3120a];
                        AbstractC1506a.i(rVar5.f3161a0[i24]);
                        rVar5.f3161a0[i24] = z11;
                        nVar.f3122c = -1;
                    }
                    j0VarArr5[i14] = null;
                }
                i22 = i15;
                r62 = i14 + 1;
            }
            boolean z13 = true;
            boolean z14 = (z12 || (!rVar4.f3170f0 ? j9 == rVar4.f3165c0 : i22 != 0)) ? true : z11;
            j jVar2 = rVar4.f3166d;
            V0.r rVar6 = jVar2.f3055r;
            boolean z15 = z14;
            ?? r27 = j0VarArr5;
            V0.r[] rVarArr6 = rVarArr4;
            ?? r63 = z11;
            V0.r rVar7 = rVar6;
            while (true) {
                cVar = jVar2.f3046g;
                iArr = iArr3;
                uriArr = jVar2.f3044e;
                if (r63 >= length4) {
                    break;
                }
                int i25 = r63;
                V0.r rVar8 = rVarArr6[i25];
                if (rVar8 == null) {
                    i13 = length4;
                } else {
                    i13 = length4;
                    int b9 = rVar4.f3155V.b(rVar8.h());
                    if (b9 == rVar4.f3158Y) {
                        J0.b bVar = (J0.b) cVar.f3288d.get(uriArr[jVar2.f3055r.g()]);
                        if (bVar != null) {
                            bVar.f3281x = z11;
                        }
                        jVar2.f3055r = rVar8;
                        rVar7 = rVar8;
                    }
                    if (r27[i25] == 0) {
                        rVar4.f3151R++;
                        n nVar2 = new n(rVar4, b9);
                        r27[i25] = nVar2;
                        zArr2[i25] = z13;
                        if (rVar4.f3157X != null) {
                            nVar2.b();
                            if (!z15) {
                                q qVar = rVar4.f3143I[rVar4.f3157X[b9]];
                                z15 = (qVar.q() == 0 || qVar.D(j9, z13)) ? false : true;
                            }
                        }
                    }
                }
                iArr3 = iArr;
                length4 = i13;
                z11 = false;
                z13 = true;
                r63 = i25 + 1;
            }
            int i26 = length4;
            int i27 = rVar4.f3151R;
            ArrayList arrayList = rVar4.f3135A;
            if (i27 == 0) {
                J0.b bVar2 = (J0.b) cVar.f3288d.get(uriArr[jVar2.f3055r.g()]);
                if (bVar2 != null) {
                    bVar2.f3281x = false;
                }
                jVar2.f3051n = null;
                rVar4.f3153T = null;
                rVar4.f3168e0 = true;
                arrayList.clear();
                W0.n nVar3 = rVar4.f3179w;
                if (nVar3.d()) {
                    if (rVar4.P) {
                        for (q qVar2 : rVar4.f3143I) {
                            qVar2.h();
                        }
                    }
                    nVar3.b();
                } else {
                    rVar4.I();
                }
                iArr2 = iArr4;
                i12 = i18;
                i10 = i21;
                j0VarArr3 = j0VarArr2;
                i11 = i23;
                jVar = jVar2;
                rVarArr2 = rVarArr5;
                rVar = rVar4;
            } else {
                if (arrayList.isEmpty() || Objects.equals(rVar7, rVar6)) {
                    z8 = true;
                    iArr2 = iArr4;
                    i9 = i18;
                    i10 = i21;
                    j0VarArr3 = j0VarArr2;
                    i11 = i23;
                    jVar = jVar2;
                    rVarArr2 = rVarArr5;
                    rVar = rVar4;
                } else {
                    if (rVar4.f3170f0) {
                        iArr2 = iArr4;
                        i9 = i18;
                        i10 = i21;
                        j0VarArr3 = j0VarArr2;
                        i11 = i23;
                        jVar = jVar2;
                        rVarArr2 = rVarArr5;
                        rVar = rVar4;
                        z8 = true;
                    } else {
                        long j10 = j9 < 0 ? -j9 : 0L;
                        k C8 = rVar4.C();
                        V0.r rVar9 = rVar7;
                        iArr2 = iArr4;
                        i9 = i18;
                        i10 = i21;
                        j0VarArr3 = j0VarArr2;
                        i11 = i23;
                        jVar = jVar2;
                        rVarArr2 = rVarArr5;
                        rVar = rVar4;
                        rVar9.r(j9, j10, -9223372036854775807L, rVar4.f3136B, jVar2.a(C8, j9));
                        if (rVar9.g() != jVar.f3047h.a(C8.f6379d)) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                    }
                    rVar.f3168e0 = z8;
                    z9 = z8;
                    z10 = z9;
                    if (z10) {
                        i12 = i9;
                    } else {
                        rVar.J(j9, z9);
                        i12 = i9;
                        int i28 = 0;
                        while (i28 < i12) {
                            if (r27[i28] != 0) {
                                zArr2[i28] = z8;
                            }
                            i28++;
                            z8 = true;
                        }
                    }
                    z15 = z10;
                }
                z9 = z12;
                z10 = z15;
                if (z10) {
                }
                z15 = z10;
            }
            ArrayList arrayList2 = rVar.f3140F;
            arrayList2.clear();
            for (int i29 = 0; i29 < i12; i29++) {
                ?? r82 = r27[i29];
                if (r82 != 0) {
                    arrayList2.add((n) r82);
                }
            }
            rVar.f3170f0 = true;
            int i30 = 0;
            boolean z16 = false;
            while (i30 < rVarArr.length) {
                ?? r83 = r27[i30];
                int i31 = i11;
                if (iArr2[i30] == i31) {
                    r83.getClass();
                    r9 = j0VarArr3;
                    r9[i30] = r83;
                    identityHashMap.put(r83, Integer.valueOf(i31));
                    z16 = true;
                } else {
                    r9 = j0VarArr3;
                    if (iArr[i30] == i31) {
                        AbstractC1506a.i(r83 == 0);
                    }
                }
                i30++;
                j0VarArr3 = r9;
                i11 = i31;
            }
            j0[] j0VarArr6 = j0VarArr3;
            int i32 = i11;
            int i33 = i20;
            if (z16) {
                rVarArr2[i33] = rVar;
                i20 = i33 + 1;
                if (i33 == 0) {
                    jVar.l = true;
                    if (!z15) {
                        r[] rVarArr7 = this.f3092H;
                        if (rVarArr7.length != 0 && rVar == rVarArr7[0]) {
                        }
                    }
                    ((SparseArray) this.f3105x.f1314b).clear();
                    z12 = true;
                } else {
                    jVar.l = i32 < this.f3093I;
                }
            }
            i19 = i32 + 1;
            rVarArr5 = rVarArr2;
            iArr4 = iArr2;
            rVarArr4 = rVarArr6;
            iArr3 = iArr;
            length4 = i26;
            length2 = i10;
            z11 = false;
            i18 = i12;
            j0VarArr4 = j0VarArr6;
            j0VarArr5 = r27;
        }
        boolean z17 = z11;
        System.arraycopy(j0VarArr4, z17 ? 1 : 0, j0VarArr, z17 ? 1 : 0, length2);
        r[] rVarArr8 = (r[]) AbstractC1527v.O(i20, rVarArr5);
        this.f3092H = rVarArr8;
        i0 E8 = AbstractC1451L.E(rVarArr8);
        AbstractList u6 = AbstractC1484t.u(E8, new D4.B(8));
        this.f3106y.getClass();
        this.f3094J = new C0264n(E8, u6);
        return j9;
    }

    @Override // S0.l0
    public final long s() {
        return this.f3094J.s();
    }

    @Override // S0.H
    public final void t() {
        for (r rVar : this.f3091G) {
            rVar.G();
            if (rVar.f3171g0 && !rVar.f3150Q) {
                throw C1342E.a(null, "Loading finished before preparation is complete.");
            }
        }
    }

    @Override // S0.H
    public final long u(long j9) {
        r[] rVarArr = this.f3092H;
        if (rVarArr.length > 0) {
            boolean J8 = rVarArr[0].J(j9, false);
            int i9 = 1;
            while (true) {
                r[] rVarArr2 = this.f3092H;
                if (i9 >= rVarArr2.length) {
                    break;
                }
                rVarArr2[i9].J(j9, J8);
                i9++;
            }
            if (J8) {
                ((SparseArray) this.f3105x.f1314b).clear();
            }
        }
        return j9;
    }

    @Override // S0.H
    public final void v(long j9) {
        for (r rVar : this.f3092H) {
            if (rVar.P && !rVar.E()) {
                int length = rVar.f3143I.length;
                for (int i9 = 0; i9 < length; i9++) {
                    rVar.f3143I[i9].g(j9, rVar.f3161a0[i9]);
                }
            }
        }
    }

    @Override // S0.l0
    public final void x(long j9) {
        this.f3094J.x(j9);
    }
}
