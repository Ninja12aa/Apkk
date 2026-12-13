package F0;

import C0.Y;
import C0.z0;
import J5.B;
import L0.w;
import S0.C0252b;
import a1.C;
import android.os.SystemClock;
import e1.C0673a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p7.C1073K;
import s1.C1231d;
import v0.AbstractC1341D;
import v0.C1372o;
import x4.AbstractC1451L;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class o implements T0.h {

    /* renamed from: a, reason: collision with root package name */
    public final W0.o f2189a;

    /* renamed from: b, reason: collision with root package name */
    public final B f2190b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f2191c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2192d;

    /* renamed from: e, reason: collision with root package name */
    public final A0.h f2193e;

    /* renamed from: f, reason: collision with root package name */
    public final long f2194f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2195g;

    /* renamed from: h, reason: collision with root package name */
    public final r f2196h;

    /* renamed from: i, reason: collision with root package name */
    public final m[] f2197i;

    /* renamed from: j, reason: collision with root package name */
    public V0.r f2198j;

    /* renamed from: k, reason: collision with root package name */
    public G0.c f2199k;
    public int l;
    public C0252b m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2200n;

    /* JADX WARN: Type inference failed for: r0v0, types: [F0.o, java.lang.Object] */
    public o(D2.p pVar, W0.o oVar, G0.c cVar, B b9, int i9, int[] iArr, V0.r rVar, int i10, A0.h hVar, long j9, int i11, boolean z8, ArrayList arrayList, r rVar2) {
        m[] mVarArr;
        int i12;
        C1372o c1372o;
        G0.m mVar;
        a1.q iVar;
        T0.d dVar;
        ?? obj = new Object();
        obj.f2189a = oVar;
        obj.f2199k = cVar;
        obj.f2190b = b9;
        obj.f2191c = iArr;
        obj.f2198j = rVar;
        obj.f2192d = i10;
        obj.f2193e = hVar;
        obj.l = i9;
        obj.f2194f = j9;
        obj.f2195g = i11;
        r rVar3 = rVar2;
        obj.f2196h = rVar3;
        long d4 = cVar.d(i9);
        ArrayList h9 = obj.h();
        obj.f2197i = new m[rVar.length()];
        int i13 = 0;
        int i14 = 0;
        o oVar2 = obj;
        while (i14 < oVar2.f2197i.length) {
            G0.m mVar2 = (G0.m) h9.get(rVar.f(i14));
            G0.b D8 = b9.D(mVar2.f2352b);
            m[] mVarArr2 = oVar2.f2197i;
            G0.b bVar = D8 == null ? (G0.b) mVar2.f2352b.get(i13) : D8;
            pVar.getClass();
            C1372o c1372o2 = mVar2.f2351a;
            String str = c1372o2.m;
            if (!AbstractC1341D.l(str)) {
                if (str != null && (str.startsWith("video/webm") || str.startsWith("audio/webm") || str.startsWith("application/webm") || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska"))) {
                    i12 = i14;
                    mVar = mVar2;
                    c1372o = c1372o2;
                    mVarArr = mVarArr2;
                    iVar = new C1231d((C1073K) pVar.f1425c, pVar.f1424b ? 1 : 3);
                } else if (Objects.equals(str, "image/jpeg")) {
                    iVar = new C0673a(1);
                } else if (Objects.equals(str, "image/png")) {
                    iVar = new C0673a(1, (byte) 0);
                } else {
                    int i15 = z8 ? 4 : 0;
                    mVarArr = mVarArr2;
                    i12 = i14;
                    c1372o = c1372o2;
                    int i16 = pVar.f1424b ? i15 : i15 | 32;
                    mVar = mVar2;
                    iVar = new u1.i((C1073K) pVar.f1425c, i16, null, null, arrayList, rVar3);
                }
                dVar = new T0.d(iVar, i10, c1372o);
                long j10 = d4;
                mVarArr[i12] = new m(j10, mVar, bVar, dVar, 0L, mVar.d());
                i14 = i12 + 1;
                oVar2 = this;
                rVar3 = rVar2;
                d4 = j10;
                i13 = 0;
            } else if (pVar.f1424b) {
                iVar = new x1.h(((C1073K) pVar.f1425c).h(c1372o2), c1372o2);
            } else {
                dVar = null;
                i12 = i14;
                mVar = mVar2;
                mVarArr = mVarArr2;
                long j102 = d4;
                mVarArr[i12] = new m(j102, mVar, bVar, dVar, 0L, mVar.d());
                i14 = i12 + 1;
                oVar2 = this;
                rVar3 = rVar2;
                d4 = j102;
                i13 = 0;
            }
            i12 = i14;
            mVar = mVar2;
            c1372o = c1372o2;
            mVarArr = mVarArr2;
            dVar = new T0.d(iVar, i10, c1372o);
            long j1022 = d4;
            mVarArr[i12] = new m(j1022, mVar, bVar, dVar, 0L, mVar.d());
            i14 = i12 + 1;
            oVar2 = this;
            rVar3 = rVar2;
            d4 = j1022;
            i13 = 0;
        }
    }

    @Override // T0.h
    public final void a() {
        C0252b c0252b = this.m;
        if (c0252b != null) {
            throw c0252b;
        }
        this.f2189a.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r3 < (((r0.v() + r10) + r8) - 1)) goto L15;
     */
    @Override // T0.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(long j9, z0 z0Var) {
        long j10;
        long j11 = j9;
        m[] mVarArr = this.f2197i;
        int length = mVarArr.length;
        int i9 = 0;
        while (i9 < length) {
            m mVar = mVarArr[i9];
            if (mVar.f2184d != null) {
                long d4 = mVar.d();
                if (d4 != 0) {
                    k kVar = mVar.f2184d;
                    AbstractC1506a.j(kVar);
                    long c3 = kVar.c(j11, mVar.f2185e);
                    long j12 = mVar.f2186f;
                    long j13 = c3 + j12;
                    long f9 = mVar.f(j13);
                    if (f9 < j11) {
                        if (d4 != -1) {
                            AbstractC1506a.j(kVar);
                        }
                        j10 = mVar.f(j13 + 1);
                        return z0Var.a(j11, f9, j10);
                    }
                    j10 = f9;
                    return z0Var.a(j11, f9, j10);
                }
            }
            i9++;
            j11 = j9;
        }
        return j9;
    }

    @Override // T0.h
    public final boolean c(long j9, T0.e eVar, List list) {
        if (this.m != null) {
            return false;
        }
        return this.f2198j.q(j9, eVar, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0232, code lost:
    
        if (r11 != r16) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // T0.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Y y8, long j9, List list, D2.p pVar) {
        long j10;
        long j11;
        List list2;
        T0.k kVar;
        m[] mVarArr;
        long j12;
        long j13;
        long j14;
        boolean z8;
        long j15;
        int i9;
        Object iVar;
        long M8;
        long j16;
        long j17;
        boolean z9;
        if (this.m != null) {
            return;
        }
        long j18 = y8.f785a;
        long j19 = j9 - j18;
        long M9 = AbstractC1527v.M(this.f2199k.b(this.l).f2336b) + AbstractC1527v.M(this.f2199k.f2303a) + j9;
        int i10 = 0;
        r rVar = this.f2196h;
        if (rVar != null) {
            s sVar = rVar.f2215e;
            G0.c cVar = sVar.f2221f;
            j11 = -9223372036854775807L;
            if (!cVar.f2306d) {
                j10 = j18;
                z9 = false;
            } else if (sVar.f2223u) {
                j10 = j18;
                z9 = true;
            } else {
                j10 = j18;
                Map.Entry ceilingEntry = sVar.f2220e.ceilingEntry(Long.valueOf(cVar.f2310h));
                L5.c cVar2 = sVar.f2217b;
                if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= M9) {
                    z9 = false;
                } else {
                    long longValue = ((Long) ceilingEntry.getKey()).longValue();
                    j jVar = (j) cVar2.f4340a;
                    long j20 = jVar.f2169a0;
                    if (j20 == -9223372036854775807L || j20 < longValue) {
                        jVar.f2169a0 = longValue;
                    }
                    z9 = true;
                }
                if (z9 && sVar.f2222t) {
                    sVar.f2223u = true;
                    sVar.f2222t = false;
                    j jVar2 = (j) cVar2.f4340a;
                    jVar2.f2159Q.removeCallbacks(jVar2.f2153J);
                    jVar2.D();
                }
            }
            if (z9) {
                return;
            }
        } else {
            j10 = j18;
            j11 = -9223372036854775807L;
        }
        long M10 = AbstractC1527v.M(AbstractC1527v.z(this.f2194f));
        G0.c cVar3 = this.f2199k;
        long j21 = cVar3.f2303a;
        long M11 = j21 == j11 ? j11 : M10 - AbstractC1527v.M(j21 + cVar3.b(this.l).f2336b);
        if (list.isEmpty()) {
            list2 = list;
            kVar = null;
        } else {
            list2 = list;
            kVar = (T0.k) list2.get(list.size() - 1);
        }
        int length = this.f2198j.length();
        T0.l[] lVarArr = new T0.l[length];
        int i11 = 0;
        while (true) {
            mVarArr = this.f2197i;
            if (i11 >= length) {
                break;
            }
            m mVar = mVarArr[i11];
            int i12 = i10;
            k kVar2 = mVar.f2184d;
            i4.e eVar = T0.l.f6426h;
            if (kVar2 == null) {
                lVarArr[i11] = eVar;
                j16 = M11;
            } else {
                long b9 = mVar.b(M10);
                long c3 = mVar.c(M10);
                if (kVar != null) {
                    j17 = kVar.c();
                    j16 = M11;
                } else {
                    k kVar3 = mVar.f2184d;
                    AbstractC1506a.j(kVar3);
                    j16 = M11;
                    j17 = AbstractC1527v.j(kVar3.c(j9, mVar.f2185e) + mVar.f2186f, b9, c3);
                }
                long j22 = j17;
                if (j22 < b9) {
                    lVarArr[i11] = eVar;
                } else {
                    lVarArr[i11] = new n(i(i11), j22, c3);
                }
            }
            i11++;
            i10 = i12;
            M11 = j16;
        }
        long j23 = M11;
        int i13 = i10;
        if (!this.f2199k.f2306d || mVarArr[i13].d() == 0) {
            j12 = j19;
            j13 = 0;
            j14 = j11;
        } else {
            long e9 = mVarArr[i13].e(mVarArr[i13].c(M10));
            G0.c cVar4 = this.f2199k;
            long j24 = cVar4.f2303a;
            if (j24 == j11) {
                j12 = j19;
                M8 = j11;
            } else {
                j12 = j19;
                M8 = M10 - AbstractC1527v.M(j24 + cVar4.b(this.l).f2336b);
            }
            long min = Math.min(M8, e9) - j10;
            j13 = 0;
            j14 = Math.max(0L, min);
        }
        long j25 = j13;
        this.f2198j.r(j10, j12, j14, list2, lVarArr);
        int l = this.f2198j.l();
        SystemClock.elapsedRealtime();
        m i14 = i(l);
        k kVar4 = i14.f2184d;
        G0.b bVar = i14.f2183c;
        T0.d dVar = i14.f2181a;
        G0.m mVar2 = i14.f2182b;
        if (dVar != null) {
            G0.j jVar3 = dVar.f6375v == null ? mVar2.f2355e : null;
            G0.j f9 = kVar4 == null ? mVar2.f() : null;
            if (jVar3 != null || f9 != null) {
                C1372o j26 = this.f2198j.j();
                int k2 = this.f2198j.k();
                Object o8 = this.f2198j.o();
                if (jVar3 != null) {
                    G0.j a2 = jVar3.a(f9, bVar.f2299a);
                    if (a2 != null) {
                        jVar3 = a2;
                    }
                } else {
                    f9.getClass();
                    jVar3 = f9;
                }
                pVar.f1425c = new T0.j(this.f2193e, t2.c.a(mVar2, bVar.f2299a, jVar3, i13), j26, k2, o8, i14.f2181a);
                return;
            }
        }
        int i15 = i13;
        G0.c cVar5 = this.f2199k;
        boolean z10 = (cVar5.f2306d && this.l == cVar5.m.size() - 1) ? true : i15 == true ? 1 : 0;
        long j27 = i14.f2185e;
        if (z10) {
            z8 = i15;
        }
        z8 = 1;
        if (i14.d() == j25) {
            pVar.f1424b = z8;
            return;
        }
        long b10 = i14.b(M10);
        long c9 = i14.c(M10);
        boolean z11 = z8;
        if (z10) {
            long e10 = i14.e(c9);
            z11 = (z8 ? 1 : 0) & ((e10 - i14.f(c9)) + e10 >= j27 ? (char) 1 : (char) 0);
        }
        long j28 = i14.f2186f;
        if (kVar != null) {
            j15 = kVar.c();
        } else {
            AbstractC1506a.j(kVar4);
            j15 = AbstractC1527v.j(kVar4.c(j9, j27) + j28, b10, c9);
        }
        long j29 = j15;
        if (j29 < b10) {
            this.m = new C0252b();
            return;
        }
        if (j29 > c9 || (this.f2200n && j29 >= c9)) {
            pVar.f1424b = z11;
            return;
        }
        if (z11 && i14.f(j29) >= j27) {
            pVar.f1424b = true;
            return;
        }
        int min2 = (int) Math.min(this.f2195g, (c9 - j29) + 1);
        int i16 = (j27 > j11 ? 1 : (j27 == j11 ? 0 : -1));
        if (i16 != 0) {
            while (min2 > 1 && i14.f((min2 + j29) - 1) >= j27) {
                min2--;
            }
        }
        long j30 = list.isEmpty() ? j9 : j11;
        C1372o j31 = this.f2198j.j();
        int k8 = this.f2198j.k();
        Object o9 = this.f2198j.o();
        long f10 = i14.f(j29);
        AbstractC1506a.j(kVar4);
        G0.j n2 = kVar4.n(j29 - j28);
        A0.h hVar = this.f2193e;
        if (dVar == null) {
            iVar = new T0.m(hVar, t2.c.a(mVar2, bVar.f2299a, n2, i14.g(j29, j23) ? 0 : 8), j31, k8, o9, f10, i14.e(j29), j29, this.f2192d, j31);
        } else {
            G0.j jVar4 = n2;
            int i17 = 1;
            int i18 = 1;
            while (true) {
                if (i17 >= min2) {
                    i9 = i16;
                    break;
                }
                int i19 = min2;
                i9 = i16;
                AbstractC1506a.j(kVar4);
                G0.j a4 = jVar4.a(kVar4.n((j29 + i17) - j28), bVar.f2299a);
                if (a4 == null) {
                    break;
                }
                i18++;
                i17++;
                jVar4 = a4;
                i16 = i9;
                min2 = i19;
            }
            long j32 = (j29 + i18) - 1;
            long e11 = i14.e(j32);
            long j33 = (i9 == 0 || j27 > e11) ? j11 : j27;
            A0.k a6 = t2.c.a(mVar2, bVar.f2299a, jVar4, i14.g(j32, j23) ? 0 : 8);
            long j34 = -mVar2.f2353c;
            if (AbstractC1341D.k(j31.f16970n)) {
                j34 += f10;
            }
            iVar = new T0.i(hVar, a6, j31, k8, o9, f10, e11, j30, j33, j29, i18, j34, i14.f2181a);
        }
        pVar.f1425c = iVar;
    }

    @Override // T0.h
    public final boolean e(T0.e eVar, boolean z8, w wVar, C1563d c1563d) {
        long j9;
        if (z8) {
            r rVar = this.f2196h;
            if (rVar != null) {
                long j10 = rVar.f2214d;
                boolean z9 = j10 != -9223372036854775807L && j10 < eVar.f6382t;
                s sVar = rVar.f2215e;
                if (sVar.f2221f.f2306d) {
                    if (!sVar.f2223u) {
                        if (z9) {
                            if (sVar.f2222t) {
                                sVar.f2223u = true;
                                sVar.f2222t = false;
                                j jVar = (j) sVar.f2217b.f4340a;
                                jVar.f2159Q.removeCallbacks(jVar.f2153J);
                                jVar.D();
                                return true;
                            }
                        }
                    }
                    return true;
                }
            }
            boolean z10 = this.f2199k.f2306d;
            m[] mVarArr = this.f2197i;
            if (!z10 && (eVar instanceof T0.k)) {
                IOException iOException = (IOException) wVar.f4274b;
                if ((iOException instanceof A0.w) && ((A0.w) iOException).f88d == 404) {
                    m mVar = mVarArr[this.f2198j.i(eVar.f6379d)];
                    long d4 = mVar.d();
                    if (d4 != -1 && d4 != 0) {
                        k kVar = mVar.f2184d;
                        AbstractC1506a.j(kVar);
                        if (((T0.k) eVar).c() > ((kVar.v() + mVar.f2186f) + d4) - 1) {
                            this.f2200n = true;
                            return true;
                        }
                    }
                }
            }
            m mVar2 = mVarArr[this.f2198j.i(eVar.f6379d)];
            AbstractC1451L abstractC1451L = mVar2.f2182b.f2352b;
            B b9 = this.f2190b;
            G0.b D8 = b9.D(abstractC1451L);
            G0.b bVar = mVar2.f2183c;
            if (D8 == null || bVar.equals(D8)) {
                V0.r rVar2 = this.f2198j;
                AbstractC1451L abstractC1451L2 = mVar2.f2182b.f2352b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                int length = rVar2.length();
                int i9 = 0;
                for (int i10 = 0; i10 < length; i10++) {
                    if (rVar2.b(i10, elapsedRealtime)) {
                        i9++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i11 = 0; i11 < abstractC1451L2.size(); i11++) {
                    hashSet.add(Integer.valueOf(((G0.b) abstractC1451L2.get(i11)).f2301c));
                }
                int size = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList d7 = b9.d(abstractC1451L2);
                for (int i12 = 0; i12 < d7.size(); i12++) {
                    hashSet2.add(Integer.valueOf(((G0.b) d7.get(i12)).f2301c));
                }
                W0.h hVar = new W0.h(size, size - hashSet2.size(), length, i9);
                if (hVar.a(2) || hVar.a(1)) {
                    c1563d.getClass();
                    I1.f j11 = C1563d.j(hVar, wVar);
                    if (j11 != null) {
                        int i13 = j11.f3234a;
                        if (hVar.a(i13)) {
                            long j12 = j11.f3235b;
                            if (i13 == 2) {
                                V0.r rVar3 = this.f2198j;
                                return rVar3.m(rVar3.i(eVar.f6379d), j12);
                            }
                            if (i13 == 1) {
                                long elapsedRealtime2 = SystemClock.elapsedRealtime() + j12;
                                String str = bVar.f2300b;
                                HashMap hashMap = (HashMap) b9.f3830b;
                                if (hashMap.containsKey(str)) {
                                    Long l = (Long) hashMap.get(str);
                                    String str2 = AbstractC1527v.f17731a;
                                    j9 = Math.max(elapsedRealtime2, l.longValue());
                                } else {
                                    j9 = elapsedRealtime2;
                                }
                                hashMap.put(str, Long.valueOf(j9));
                                int i14 = bVar.f2301c;
                                if (i14 != Integer.MIN_VALUE) {
                                    Integer valueOf = Integer.valueOf(i14);
                                    HashMap hashMap2 = (HashMap) b9.f3831c;
                                    if (hashMap2.containsKey(valueOf)) {
                                        Long l8 = (Long) hashMap2.get(valueOf);
                                        String str3 = AbstractC1527v.f17731a;
                                        elapsedRealtime2 = Math.max(elapsedRealtime2, l8.longValue());
                                    }
                                    hashMap2.put(valueOf, Long.valueOf(elapsedRealtime2));
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // T0.h
    public final int f(List list, long j9) {
        return (this.m != null || this.f2198j.length() < 2) ? list.size() : this.f2198j.t(list, j9);
    }

    @Override // T0.h
    public final void g(T0.e eVar) {
        if (eVar instanceof T0.j) {
            int i9 = this.f2198j.i(((T0.j) eVar).f6379d);
            m[] mVarArr = this.f2197i;
            m mVar = mVarArr[i9];
            if (mVar.f2184d == null) {
                T0.d dVar = mVar.f2181a;
                AbstractC1506a.j(dVar);
                C c3 = dVar.f6374u;
                a1.l lVar = c3 instanceof a1.l ? (a1.l) c3 : null;
                if (lVar != null) {
                    G0.m mVar2 = mVar.f2182b;
                    mVarArr[i9] = new m(mVar.f2185e, mVar2, mVar.f2183c, mVar.f2181a, mVar.f2186f, new l(lVar, mVar2.f2353c, 0));
                }
            }
        }
        r rVar = this.f2196h;
        if (rVar != null) {
            long j9 = rVar.f2214d;
            if (j9 == -9223372036854775807L || eVar.f6383u > j9) {
                rVar.f2214d = eVar.f6383u;
            }
            rVar.f2215e.f2222t = true;
        }
    }

    public final ArrayList h() {
        List list = this.f2199k.b(this.l).f2337c;
        ArrayList arrayList = new ArrayList();
        for (int i9 : this.f2191c) {
            arrayList.addAll(((G0.a) list.get(i9)).f2295c);
        }
        return arrayList;
    }

    public final m i(int i9) {
        m[] mVarArr = this.f2197i;
        m mVar = mVarArr[i9];
        G0.b D8 = this.f2190b.D(mVar.f2182b.f2352b);
        if (D8 == null || D8.equals(mVar.f2183c)) {
            return mVar;
        }
        m mVar2 = new m(mVar.f2185e, mVar.f2182b, D8, mVar.f2181a, mVar.f2186f, mVar.f2184d);
        mVarArr[i9] = mVar2;
        return mVar2;
    }

    @Override // T0.h
    public final void release() {
        for (m mVar : this.f2197i) {
            T0.d dVar = mVar.f2181a;
            if (dVar != null) {
                dVar.f6367a.release();
            }
        }
    }
}
