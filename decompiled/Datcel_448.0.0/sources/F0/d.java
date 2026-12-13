package F0;

import A0.B;
import C0.Y;
import C0.z0;
import S0.C0264n;
import S0.C0274y;
import S0.G;
import S0.H;
import S0.j0;
import S0.k0;
import S0.l0;
import S0.t0;
import android.util.Pair;
import android.util.SparseArray;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import p7.C1073K;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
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
public final class d implements H, k0 {

    /* renamed from: M, reason: collision with root package name */
    public static final Pattern f2101M = Pattern.compile("CC([1-4])=(.+)");

    /* renamed from: N, reason: collision with root package name */
    public static final Pattern f2102N = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");

    /* renamed from: B, reason: collision with root package name */
    public final H0.f f2104B;

    /* renamed from: C, reason: collision with root package name */
    public final H0.f f2105C;

    /* renamed from: D, reason: collision with root package name */
    public G f2106D;

    /* renamed from: G, reason: collision with root package name */
    public C0264n f2109G;

    /* renamed from: H, reason: collision with root package name */
    public G0.c f2110H;

    /* renamed from: I, reason: collision with root package name */
    public int f2111I;

    /* renamed from: J, reason: collision with root package name */
    public List f2112J;

    /* renamed from: L, reason: collision with root package name */
    public long f2114L;

    /* renamed from: a, reason: collision with root package name */
    public final int f2115a;

    /* renamed from: b, reason: collision with root package name */
    public final D0.k f2116b;

    /* renamed from: c, reason: collision with root package name */
    public final B f2117c;

    /* renamed from: d, reason: collision with root package name */
    public final H0.j f2118d;

    /* renamed from: e, reason: collision with root package name */
    public final C1563d f2119e;

    /* renamed from: f, reason: collision with root package name */
    public final J5.B f2120f;

    /* renamed from: t, reason: collision with root package name */
    public final long f2121t;

    /* renamed from: u, reason: collision with root package name */
    public final W0.o f2122u;

    /* renamed from: v, reason: collision with root package name */
    public final W0.e f2123v;

    /* renamed from: w, reason: collision with root package name */
    public final t0 f2124w;

    /* renamed from: x, reason: collision with root package name */
    public final c[] f2125x;

    /* renamed from: y, reason: collision with root package name */
    public final i4.e f2126y;

    /* renamed from: z, reason: collision with root package name */
    public final s f2127z;

    /* renamed from: K, reason: collision with root package name */
    public boolean f2113K = true;

    /* renamed from: E, reason: collision with root package name */
    public T0.g[] f2107E = new T0.g[0];

    /* renamed from: F, reason: collision with root package name */
    public p[] f2108F = new p[0];

    /* renamed from: A, reason: collision with root package name */
    public final IdentityHashMap f2103A = new IdentityHashMap();

    public d(int i9, G0.c cVar, J5.B b9, int i10, D0.k kVar, B b10, H0.j jVar, H0.f fVar, C1563d c1563d, H0.f fVar2, long j9, W0.o oVar, W0.e eVar, i4.e eVar2, L5.c cVar2, D0.o oVar2) {
        int i11;
        int i12;
        int[][] iArr;
        boolean[] zArr;
        C1372o[][] c1372oArr;
        C1372o[] c1372oArr2;
        G0.f d4;
        Integer num;
        this.f2115a = i9;
        this.f2110H = cVar;
        this.f2120f = b9;
        this.f2111I = i10;
        this.f2116b = kVar;
        this.f2117c = b10;
        this.f2118d = jVar;
        this.f2105C = fVar;
        this.f2119e = c1563d;
        this.f2104B = fVar2;
        this.f2121t = j9;
        this.f2122u = oVar;
        this.f2123v = eVar;
        this.f2126y = eVar2;
        boolean z8 = true;
        this.f2127z = new s(cVar, cVar2, eVar);
        int i13 = 0;
        eVar2.getClass();
        C1448I c1448i = AbstractC1451L.f17499b;
        i0 i0Var = i0.f17552e;
        this.f2109G = new C0264n(i0Var, i0Var);
        G0.h b11 = cVar.b(i10);
        List list = b11.f2338d;
        this.f2112J = list;
        List list2 = b11.f2337c;
        int size = list2.size();
        HashMap hashMap = new HashMap(AbstractC1484t.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i14 = 0; i14 < size; i14++) {
            hashMap.put(Long.valueOf(((G0.a) list2.get(i14)).f2293a), Integer.valueOf(i14));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i14));
            arrayList.add(arrayList2);
            sparseArray.put(i14, arrayList2);
        }
        int i15 = 0;
        while (i15 < size) {
            G0.a aVar = (G0.a) list2.get(i15);
            G0.f d7 = d("http://dashif.org/guidelines/trickmode", aVar.f2297e);
            boolean z9 = z8;
            List list3 = aVar.f2298f;
            d7 = d7 == null ? d("http://dashif.org/guidelines/trickmode", list3) : d7;
            int intValue = (d7 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(d7.f2329b)))) == null || !a(aVar, (G0.a) list2.get(num.intValue()))) ? i15 : num.intValue();
            if (intValue == i15 && (d4 = d("urn:mpeg:dash:adaptation-set-switching:2016", list3)) != null) {
                String str = AbstractC1527v.f17731a;
                String[] split = d4.f2329b.split(",", -1);
                int length = split.length;
                for (int i16 = i13; i16 < length; i16++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i16])));
                    if (num2 != null && a(aVar, (G0.a) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i15) {
                List list4 = (List) sparseArray.get(i15);
                List list5 = (List) sparseArray.get(intValue);
                list5.addAll(list4);
                sparseArray.put(i15, list5);
                arrayList.remove(list4);
            }
            i15++;
            z8 = z9;
            i13 = 0;
        }
        boolean z10 = z8;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i17 = 0; i17 < size2; i17++) {
            int[] a02 = D3.c.a0((Collection) arrayList.get(i17));
            iArr2[i17] = a02;
            Arrays.sort(a02);
        }
        boolean[] zArr2 = new boolean[size2];
        C1372o[][] c1372oArr3 = new C1372o[size2][];
        int i18 = 0;
        int i19 = 0;
        while (i18 < size2) {
            int[] iArr3 = iArr2[i18];
            int length2 = iArr3.length;
            int i20 = 0;
            while (true) {
                if (i20 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list6 = ((G0.a) list2.get(iArr3[i20])).f2295c;
                iArr = iArr2;
                for (int i21 = 0; i21 < list6.size(); i21++) {
                    if (!((G0.m) list6.get(i21)).f2354d.isEmpty()) {
                        zArr2[i18] = z10;
                        i19++;
                        break;
                    }
                }
                i20++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i18];
            int length3 = iArr4.length;
            int i22 = 0;
            while (true) {
                if (i22 >= length3) {
                    zArr = zArr2;
                    c1372oArr = c1372oArr3;
                    c1372oArr2 = new C1372o[0];
                    break;
                }
                int i23 = iArr4[i22];
                G0.a aVar2 = (G0.a) list2.get(i23);
                List list7 = ((G0.a) list2.get(i23)).f2296d;
                int[] iArr5 = iArr4;
                int i24 = 0;
                while (i24 < list7.size()) {
                    G0.f fVar3 = (G0.f) list7.get(i24);
                    zArr = zArr2;
                    c1372oArr = c1372oArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(fVar3.f2328a)) {
                        C1371n c1371n = new C1371n();
                        c1371n.m = AbstractC1341D.n("application/cea-608");
                        c1371n.f16920a = U4.e.j(new StringBuilder(), aVar2.f2293a, ":cea608");
                        c1372oArr2 = h(fVar3, f2101M, new C1372o(c1371n));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(fVar3.f2328a)) {
                        C1371n c1371n2 = new C1371n();
                        c1371n2.m = AbstractC1341D.n("application/cea-708");
                        c1371n2.f16920a = U4.e.j(new StringBuilder(), aVar2.f2293a, ":cea708");
                        c1372oArr2 = h(fVar3, f2102N, new C1372o(c1371n2));
                        break;
                    }
                    i24++;
                    c1372oArr3 = c1372oArr;
                    zArr2 = zArr;
                }
                i22++;
                iArr4 = iArr5;
            }
            c1372oArr[i18] = c1372oArr2;
            if (c1372oArr2.length != 0) {
                i19++;
            }
            i18++;
            c1372oArr3 = c1372oArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        C1372o[][] c1372oArr4 = c1372oArr3;
        int size3 = list.size() + i19 + size2;
        C1353P[] c1353pArr = new C1353P[size3];
        c[] cVarArr = new c[size3];
        int i25 = 0;
        int i26 = 0;
        while (i25 < size2) {
            int[] iArr7 = iArr6[i25];
            ArrayList arrayList3 = new ArrayList();
            for (int i27 : iArr7) {
                arrayList3.addAll(((G0.a) list2.get(i27)).f2295c);
            }
            int size4 = arrayList3.size();
            C1372o[] c1372oArr5 = new C1372o[size4];
            int i28 = 0;
            while (i28 < size4) {
                int i29 = size2;
                C1372o c1372o = ((G0.m) arrayList3.get(i28)).f2351a;
                int i30 = i26;
                C1371n a2 = c1372o.a();
                a2.f16919N = jVar.c(c1372o);
                c1372oArr5[i28] = new C1372o(a2);
                i28++;
                size2 = i29;
                i26 = i30;
            }
            int i31 = size2;
            int i32 = i26;
            G0.a aVar3 = (G0.a) list2.get(iArr7[0]);
            long j10 = aVar3.f2293a;
            String l = j10 != -1 ? Long.toString(j10) : h.e.i(i25, "unset:");
            int i33 = i32 + 1;
            if (zArr3[i25]) {
                i11 = i32 + 2;
            } else {
                i11 = i33;
                i33 = -1;
            }
            if (c1372oArr4[i25].length != 0) {
                i12 = i11 + 1;
            } else {
                i12 = i11;
                i11 = -1;
            }
            g(kVar, c1372oArr5);
            List list8 = list2;
            c1353pArr[i32] = new C1353P(l, c1372oArr5);
            C1448I c1448i2 = AbstractC1451L.f17499b;
            i0 i0Var2 = i0.f17552e;
            int i34 = i32;
            cVarArr[i34] = new c(aVar3.f2294b, 0, iArr7, i32, i33, i11, -1, i0Var2);
            int i35 = -1;
            if (i33 != -1) {
                String c3 = AbstractC1330t.c(l, ":emsg");
                C1371n c1371n3 = new C1371n();
                c1371n3.f16920a = c3;
                c1371n3.m = AbstractC1341D.n("application/x-emsg");
                c1353pArr[i33] = new C1353P(c3, new C1372o(c1371n3));
                c cVar3 = new c(5, 1, iArr7, i34, -1, -1, -1, i0Var2);
                i34 = i34;
                cVarArr[i33] = cVar3;
                i35 = -1;
            }
            if (i11 != i35) {
                String c9 = AbstractC1330t.c(l, ":cc");
                cVarArr[i11] = new c(3, 1, iArr7, i34, -1, -1, -1, AbstractC1451L.E(c1372oArr4[i25]));
                g(kVar, c1372oArr4[i25]);
                c1353pArr[i11] = new C1353P(c9, c1372oArr4[i25]);
            }
            i25++;
            size2 = i31;
            i26 = i12;
            list2 = list8;
        }
        int i36 = 0;
        while (i36 < list.size()) {
            G0.g gVar = (G0.g) list.get(i36);
            C1371n c1371n4 = new C1371n();
            c1371n4.f16920a = gVar.a();
            c1371n4.m = AbstractC1341D.n("application/x-emsg");
            c1353pArr[i26] = new C1353P(gVar.a() + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + i36, new C1372o(c1371n4));
            C1448I c1448i3 = AbstractC1451L.f17499b;
            cVarArr[i26] = new c(5, 2, new int[0], -1, -1, -1, i36, i0.f17552e);
            i36++;
            i26++;
        }
        Pair create = Pair.create(new t0(c1353pArr), cVarArr);
        this.f2124w = (t0) create.first;
        this.f2125x = (c[]) create.second;
    }

    public static boolean a(G0.a aVar, G0.a aVar2) {
        if (aVar.f2294b == aVar2.f2294b) {
            List list = aVar.f2295c;
            if (list.isEmpty()) {
                return true;
            }
            List list2 = aVar2.f2295c;
            if (list2.isEmpty()) {
                return true;
            }
            C1372o c1372o = ((G0.m) list.get(0)).f2351a;
            C1372o c1372o2 = ((G0.m) list2.get(0)).f2351a;
            int i9 = c1372o.f16964f & (-16385);
            int i10 = c1372o2.f16964f & (-16385);
            if (Objects.equals(c1372o.f16962d, c1372o2.f16962d) && i9 == i10) {
                return true;
            }
        }
        return false;
    }

    public static G0.f d(String str, List list) {
        for (int i9 = 0; i9 < list.size(); i9++) {
            G0.f fVar = (G0.f) list.get(i9);
            if (str.equals(fVar.f2328a)) {
                return fVar;
            }
        }
        return null;
    }

    public static void g(D0.k kVar, C1372o[] c1372oArr) {
        for (int i9 = 0; i9 < c1372oArr.length; i9++) {
            C1372o c1372o = c1372oArr[i9];
            D2.p pVar = (D2.p) kVar.f1286c;
            if (pVar.f1424b && ((C1073K) pVar.f1425c).e(c1372o)) {
                C1371n a2 = c1372o.a();
                a2.m = AbstractC1341D.n("application/x-media3-cues");
                a2.f16916K = ((C1073K) pVar.f1425c).c(c1372o);
                StringBuilder sb = new StringBuilder();
                sb.append(c1372o.f16970n);
                String str = c1372o.f16969k;
                sb.append(str != null ? StringUtils.SPACE.concat(str) : StringUtils.EMPTY);
                a2.f16929j = sb.toString();
                a2.f16935r = Long.MAX_VALUE;
                c1372o = new C1372o(a2);
            }
            c1372oArr[i9] = c1372o;
        }
    }

    public static C1372o[] h(G0.f fVar, Pattern pattern, C1372o c1372o) {
        String str = fVar.f2329b;
        if (str == null) {
            return new C1372o[]{c1372o};
        }
        String str2 = AbstractC1527v.f17731a;
        String[] split = str.split(";", -1);
        C1372o[] c1372oArr = new C1372o[split.length];
        for (int i9 = 0; i9 < split.length; i9++) {
            Matcher matcher = pattern.matcher(split[i9]);
            if (!matcher.matches()) {
                return new C1372o[]{c1372o};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            C1371n a2 = c1372o.a();
            a2.f16920a = c1372o.f16959a + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + parseInt;
            a2.f16915J = parseInt;
            a2.f16923d = matcher.group(2);
            c1372oArr[i9] = new C1372o(a2);
        }
        return c1372oArr;
    }

    @Override // S0.H
    public final long b(long j9, z0 z0Var) {
        for (T0.g gVar : this.f2107E) {
            if (gVar.f6402a == 2) {
                return gVar.f6406e.b(j9, z0Var);
            }
        }
        return j9;
    }

    @Override // S0.l0
    public final boolean c() {
        return this.f2109G.c();
    }

    public final int e(int[] iArr, int i9) {
        int i10 = iArr[i9];
        if (i10 != -1) {
            c[] cVarArr = this.f2125x;
            int i11 = cVarArr[i10].f2097e;
            for (int i12 = 0; i12 < iArr.length; i12++) {
                int i13 = iArr[i12];
                if (i13 == i11 && cVarArr[i13].f2095c == 0) {
                    return i12;
                }
            }
        }
        return -1;
    }

    @Override // S0.k0
    public final void i(l0 l0Var) {
        this.f2106D.i(this);
    }

    @Override // S0.H
    public final void k(G g2, long j9) {
        this.f2106D = g2;
        g2.f(this);
    }

    @Override // S0.l0
    public final long l() {
        return this.f2109G.l();
    }

    @Override // S0.H
    public final long m() {
        T0.g[] gVarArr = this.f2107E;
        int length = gVarArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            T0.g gVar = gVarArr[i9];
            gVar.getClass();
            try {
                if (gVar.f6400K) {
                    return this.f2114L;
                }
            } finally {
                gVar.f6400K = false;
            }
        }
        return -9223372036854775807L;
    }

    @Override // S0.H
    public final t0 n() {
        return this.f2124w;
    }

    @Override // S0.l0
    public final boolean o(Y y8) {
        return this.f2109G.o(y8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // S0.H
    public final long q(V0.r[] rVarArr, boolean[] zArr, j0[] j0VarArr, boolean[] zArr2, long j9) {
        int i9;
        int[] iArr;
        boolean z8;
        int[] iArr2;
        int i10;
        int i11;
        int i12;
        C1353P c1353p;
        i0 i0Var;
        int i13;
        r rVar;
        boolean z9;
        V0.r[] rVarArr2 = rVarArr;
        boolean z10 = true;
        int[] iArr3 = new int[rVarArr2.length];
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i9 = -1;
            if (i15 >= rVarArr2.length) {
                break;
            }
            V0.r rVar2 = rVarArr2[i15];
            if (rVar2 != null) {
                iArr3[i15] = this.f2124w.b(rVar2.h());
            } else {
                iArr3[i15] = -1;
            }
            i15++;
        }
        for (int i16 = 0; i16 < rVarArr2.length; i16++) {
            if (rVarArr2[i16] == null || !zArr[i16]) {
                j0 j0Var = j0VarArr[i16];
                if (j0Var instanceof T0.g) {
                    ((T0.g) j0Var).C(this);
                } else if (j0Var instanceof T0.f) {
                    T0.f fVar = (T0.f) j0Var;
                    T0.g gVar = fVar.f6389e;
                    boolean[] zArr3 = gVar.f6405d;
                    int i17 = fVar.f6387c;
                    AbstractC1506a.i(zArr3[i17]);
                    gVar.f6405d[i17] = false;
                }
                j0VarArr[i16] = null;
            }
        }
        for (int i18 = 0; i18 < rVarArr2.length; i18++) {
            j0 j0Var2 = j0VarArr[i18];
            if ((j0Var2 instanceof C0274y) || (j0Var2 instanceof T0.f)) {
                int e9 = e(iArr3, i18);
                if (e9 == -1) {
                    z9 = j0VarArr[i18] instanceof C0274y;
                } else {
                    j0 j0Var3 = j0VarArr[i18];
                    z9 = (j0Var3 instanceof T0.f) && ((T0.f) j0Var3).f6385a == j0VarArr[e9];
                }
                if (!z9) {
                    j0 j0Var4 = j0VarArr[i18];
                    if (j0Var4 instanceof T0.f) {
                        T0.f fVar2 = (T0.f) j0Var4;
                        T0.g gVar2 = fVar2.f6389e;
                        boolean[] zArr4 = gVar2.f6405d;
                        int i19 = fVar2.f6387c;
                        AbstractC1506a.i(zArr4[i19]);
                        gVar2.f6405d[i19] = false;
                    }
                    j0VarArr[i18] = null;
                }
            }
        }
        int i20 = 0;
        while (i20 < rVarArr2.length) {
            V0.r rVar3 = rVarArr2[i20];
            if (rVar3 == null) {
                z8 = z10 ? 1 : 0;
                iArr2 = iArr3;
                i10 = i14;
                i11 = i20;
            } else {
                j0 j0Var5 = j0VarArr[i20];
                if (j0Var5 == null) {
                    zArr2[i20] = z10;
                    c cVar = this.f2125x[iArr3[i20]];
                    int i21 = cVar.f2095c;
                    if (i21 == 0) {
                        int i22 = cVar.f2098f;
                        boolean z11 = i22 != i9 ? z10 ? 1 : 0 : i14;
                        if (z11 != 0) {
                            c1353p = this.f2124w.a(i22);
                            i12 = z10 ? 1 : 0;
                        } else {
                            i12 = i14;
                            c1353p = null;
                        }
                        int i23 = cVar.f2099g;
                        if (i23 != i9) {
                            i0Var = this.f2125x[i23].f2100h;
                        } else {
                            C1448I c1448i = AbstractC1451L.f17499b;
                            i0Var = i0.f17552e;
                        }
                        int i24 = i0Var.f17554d + i12;
                        int i25 = i20;
                        C1372o[] c1372oArr = new C1372o[i24];
                        int[] iArr4 = new int[i24];
                        if (z11 != 0) {
                            c1372oArr[i14] = c1353p.f16807d[i14];
                            iArr4[i14] = 5;
                            i13 = z10 ? 1 : 0;
                        } else {
                            i13 = i14;
                        }
                        ArrayList arrayList = new ArrayList();
                        for (int i26 = i14; i26 < i0Var.f17554d; i26 += z10 ? 1 : 0) {
                            C1372o c1372o = (C1372o) i0Var.get(i26);
                            c1372oArr[i13] = c1372o;
                            iArr4[i13] = 3;
                            arrayList.add(c1372o);
                            i13 += z10 ? 1 : 0;
                        }
                        if (!this.f2110H.f2306d || z11 == 0) {
                            rVar = null;
                        } else {
                            s sVar = this.f2127z;
                            rVar = new r(sVar, sVar.f2216a);
                        }
                        D0.k kVar = this.f2116b;
                        W0.o oVar = this.f2122u;
                        G0.c cVar2 = this.f2110H;
                        J5.B b9 = this.f2120f;
                        int i27 = this.f2111I;
                        int[] iArr5 = cVar.f2093a;
                        int i28 = cVar.f2094b;
                        iArr2 = iArr3;
                        long j10 = this.f2121t;
                        B b10 = this.f2117c;
                        A0.h t5 = ((A0.g) kVar.f1285b).t();
                        if (b10 != null) {
                            t5.i(b10);
                        }
                        r rVar4 = rVar;
                        z8 = true;
                        i10 = 0;
                        i11 = i25;
                        T0.g gVar3 = new T0.g(cVar.f2094b, iArr4, c1372oArr, new o((D2.p) kVar.f1286c, oVar, cVar2, b9, i27, iArr5, rVar3, i28, t5, j10, kVar.f1284a, z11, arrayList, rVar), this, this.f2123v, j9, this.f2118d, this.f2105C, this.f2119e, this.f2104B, this.f2113K);
                        synchronized (this) {
                            this.f2103A.put(gVar3, rVar4);
                        }
                        j0VarArr[i11] = gVar3;
                    } else {
                        z8 = z10 ? 1 : 0;
                        iArr2 = iArr3;
                        i10 = i14;
                        i11 = i20;
                        if (i21 == 2) {
                            j0VarArr[i11] = new p((G0.g) this.f2112J.get(cVar.f2096d), rVar3.h().f16807d[i10], this.f2110H.f2306d);
                        }
                    }
                } else {
                    z8 = z10 ? 1 : 0;
                    iArr2 = iArr3;
                    i10 = i14;
                    i11 = i20;
                    if (j0Var5 instanceof T0.g) {
                        ((o) ((T0.g) j0Var5).f6406e).f2198j = rVar3;
                    }
                }
            }
            i20 = i11 + 1;
            z10 = z8;
            i14 = i10;
            iArr3 = iArr2;
            i9 = -1;
            rVarArr2 = rVarArr;
        }
        boolean z12 = z10 ? 1 : 0;
        int[] iArr6 = iArr3;
        boolean z13 = i14;
        while (i14 < rVarArr.length) {
            if (j0VarArr[i14] == null && rVarArr[i14] != null) {
                c cVar3 = this.f2125x[iArr6[i14]];
                if (cVar3.f2095c == z12) {
                    iArr = iArr6;
                    int e10 = e(iArr, i14);
                    if (e10 == -1) {
                        j0VarArr[i14] = new C0274y();
                    } else {
                        T0.g gVar4 = (T0.g) j0VarArr[e10];
                        int i29 = cVar3.f2094b;
                        int i30 = z13 ? 1 : 0;
                        while (true) {
                            S0.i0[] i0VarArr = gVar4.f6390A;
                            if (i30 >= i0VarArr.length) {
                                throw new IllegalStateException();
                            }
                            if (gVar4.f6403b[i30] == i29) {
                                boolean[] zArr5 = gVar4.f6405d;
                                AbstractC1506a.i((zArr5[i30] ? 1 : 0) ^ (z12 ? 1 : 0));
                                zArr5[i30] = z12;
                                i0VarArr[i30].D(j9, z12);
                                j0VarArr[i14] = new T0.f(gVar4, gVar4, i0VarArr[i30], i30);
                                break;
                            }
                            i30 += z12 ? 1 : 0;
                        }
                    }
                    i14 += z12 ? 1 : 0;
                    iArr6 = iArr;
                }
            }
            iArr = iArr6;
            i14 += z12 ? 1 : 0;
            iArr6 = iArr;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = j0VarArr.length;
        for (int i31 = z13 ? 1 : 0; i31 < length; i31 += z12 ? 1 : 0) {
            j0 j0Var6 = j0VarArr[i31];
            if (j0Var6 instanceof T0.g) {
                arrayList2.add((T0.g) j0Var6);
            } else if (j0Var6 instanceof p) {
                arrayList3.add((p) j0Var6);
            }
        }
        T0.g[] gVarArr = new T0.g[arrayList2.size()];
        this.f2107E = gVarArr;
        arrayList2.toArray(gVarArr);
        p[] pVarArr = new p[arrayList3.size()];
        this.f2108F = pVarArr;
        arrayList3.toArray(pVarArr);
        i4.e eVar = this.f2126y;
        AbstractList u6 = AbstractC1484t.u(arrayList2, new D4.B(z12 ? 1 : 0));
        eVar.getClass();
        this.f2109G = new C0264n(arrayList2, u6);
        if (this.f2113K) {
            this.f2113K = z13;
            this.f2114L = j9;
        }
        return j9;
    }

    @Override // S0.l0
    public final long s() {
        return this.f2109G.s();
    }

    @Override // S0.H
    public final void t() {
        this.f2122u.a();
    }

    @Override // S0.H
    public final long u(long j9) {
        for (T0.g gVar : this.f2107E) {
            gVar.D(j9);
        }
        for (p pVar : this.f2108F) {
            int a2 = AbstractC1527v.a(pVar.f2203c, j9, true);
            pVar.f2207t = a2;
            pVar.f2208u = (pVar.f2204d && a2 == pVar.f2203c.length) ? j9 : -9223372036854775807L;
        }
        return j9;
    }

    @Override // S0.H
    public final void v(long j9) {
        for (T0.g gVar : this.f2107E) {
            gVar.v(j9);
        }
    }

    @Override // S0.l0
    public final void x(long j9) {
        int i9;
        T0.g[] gVarArr = this.f2107E;
        int length = gVarArr.length;
        int i10 = 0;
        while (i10 < length) {
            T0.g gVar = gVarArr[i10];
            if (!gVar.f6410v.d()) {
                long d4 = this.f2110H.d(this.f2111I);
                AbstractC1506a.i(!gVar.f6410v.d());
                if (!gVar.z() && d4 != -9223372036854775807L && !gVar.f6412x.isEmpty()) {
                    T0.a w9 = gVar.w();
                    long j10 = w9.f6355y;
                    if (j10 == -9223372036854775807L) {
                        j10 = w9.f6383u;
                    }
                    if (j10 > d4) {
                        S0.i0 i0Var = gVar.f6414z;
                        long n2 = i0Var.n();
                        if (n2 > d4) {
                            i0Var.i(Math.max(d4, i0Var.o() + 1));
                            S0.i0[] i0VarArr = gVar.f6390A;
                            int length2 = i0VarArr.length;
                            int i11 = 0;
                            while (i11 < length2) {
                                S0.i0 i0Var2 = i0VarArr[i11];
                                i0Var2.i(Math.max(d4, i0Var2.o() + 1));
                                i11++;
                                i10 = i10;
                            }
                            i9 = i10;
                            gVar.f6408t.i(gVar.f6402a, d4, n2);
                            i10 = i9 + 1;
                        }
                    }
                }
            }
            i9 = i10;
            i10 = i9 + 1;
        }
        this.f2109G.x(j9);
    }
}
