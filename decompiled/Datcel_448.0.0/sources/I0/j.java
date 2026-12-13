package I0;

import A0.B;
import E0.x;
import S0.C0252b;
import android.net.Uri;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.apache.tika.utils.StringUtils;
import v0.C1353P;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final c f3040a;

    /* renamed from: b, reason: collision with root package name */
    public final A0.h f3041b;

    /* renamed from: c, reason: collision with root package name */
    public final A0.h f3042c;

    /* renamed from: d, reason: collision with root package name */
    public final D0.n f3043d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri[] f3044e;

    /* renamed from: f, reason: collision with root package name */
    public final C1372o[] f3045f;

    /* renamed from: g, reason: collision with root package name */
    public final J0.c f3046g;

    /* renamed from: h, reason: collision with root package name */
    public final C1353P f3047h;

    /* renamed from: i, reason: collision with root package name */
    public final List f3048i;

    /* renamed from: k, reason: collision with root package name */
    public final D0.o f3050k;
    public boolean l;

    /* renamed from: n, reason: collision with root package name */
    public C0252b f3051n;

    /* renamed from: o, reason: collision with root package name */
    public Uri f3052o;

    /* renamed from: p, reason: collision with root package name */
    public Uri f3053p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3054q;

    /* renamed from: r, reason: collision with root package name */
    public V0.r f3055r;

    /* renamed from: j, reason: collision with root package name */
    public final x f3049j = new x(2);
    public byte[] m = AbstractC1527v.f17732b;

    /* renamed from: s, reason: collision with root package name */
    public long f3056s = -9223372036854775807L;

    public j(c cVar, J0.c cVar2, Uri[] uriArr, C1372o[] c1372oArr, D0.n nVar, B b9, D0.n nVar2, List list, D0.o oVar) {
        this.f3040a = cVar;
        this.f3046g = cVar2;
        this.f3044e = uriArr;
        this.f3045f = c1372oArr;
        this.f3043d = nVar2;
        this.f3048i = list;
        this.f3050k = oVar;
        A0.h t5 = ((A0.g) nVar.f1314b).t();
        this.f3041b = t5;
        if (b9 != null) {
            t5.i(b9);
        }
        this.f3042c = ((A0.g) nVar.f1314b).t();
        this.f3047h = new C1353P(StringUtils.EMPTY, c1372oArr);
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < uriArr.length; i9++) {
            if ((c1372oArr[i9].f16964f & 16384) == 0) {
                arrayList.add(Integer.valueOf(i9));
            }
        }
        C1353P c1353p = this.f3047h;
        int[] a02 = D3.c.a0(arrayList);
        h hVar = new h(c1353p, a02);
        hVar.f3035g = hVar.i(c1353p.f16807d[a02[0]]);
        this.f3055r = hVar;
    }

    public static i d(J0.l lVar, long j9, int i9) {
        int i10 = (int) (j9 - lVar.f3362k);
        AbstractC1451L abstractC1451L = lVar.f3367r;
        int size = abstractC1451L.size();
        AbstractC1451L abstractC1451L2 = lVar.f3368s;
        if (i10 == size) {
            if (i9 == -1) {
                i9 = 0;
            }
            if (i9 < abstractC1451L2.size()) {
                return new i((J0.j) abstractC1451L2.get(i9), j9, i9);
            }
            return null;
        }
        J0.i iVar = (J0.i) abstractC1451L.get(i10);
        if (i9 == -1) {
            return new i(iVar, j9, -1);
        }
        if (i9 < iVar.f3338z.size()) {
            return new i((J0.j) iVar.f3338z.get(i9), j9, i9);
        }
        int i11 = i10 + 1;
        if (i11 < abstractC1451L.size()) {
            return new i((J0.j) abstractC1451L.get(i11), j9 + 1, -1);
        }
        if (abstractC1451L2.isEmpty()) {
            return null;
        }
        return new i((J0.j) abstractC1451L2.get(0), j9 + 1, 0);
    }

    public final T0.l[] a(k kVar, long j9) {
        int i9;
        List list;
        j jVar = this;
        k kVar2 = kVar;
        int a2 = kVar2 == null ? -1 : jVar.f3047h.a(kVar2.f6379d);
        int length = jVar.f3055r.length();
        T0.l[] lVarArr = new T0.l[length];
        boolean z8 = false;
        int i10 = 0;
        while (i10 < length) {
            int f9 = jVar.f3055r.f(i10);
            Uri uri = jVar.f3044e[f9];
            J0.c cVar = jVar.f3046g;
            if (cVar.c(uri)) {
                J0.l a4 = cVar.a(z8, uri);
                a4.getClass();
                long j10 = a4.f3359h - cVar.f3284A;
                Pair c3 = jVar.c(kVar2, f9 != a2 ? true : z8, a4, j10, j9);
                long longValue = ((Long) c3.first).longValue();
                int intValue = ((Integer) c3.second).intValue();
                i9 = i10;
                int i11 = (int) (longValue - a4.f3362k);
                if (i11 >= 0) {
                    AbstractC1451L abstractC1451L = a4.f3367r;
                    if (abstractC1451L.size() >= i11) {
                        ArrayList arrayList = new ArrayList();
                        if (i11 < abstractC1451L.size()) {
                            if (intValue != -1) {
                                J0.i iVar = (J0.i) abstractC1451L.get(i11);
                                if (intValue == 0) {
                                    arrayList.add(iVar);
                                } else if (intValue < iVar.f3338z.size()) {
                                    AbstractC1451L abstractC1451L2 = iVar.f3338z;
                                    arrayList.addAll(abstractC1451L2.subList(intValue, abstractC1451L2.size()));
                                }
                                i11++;
                            }
                            arrayList.addAll(abstractC1451L.subList(i11, abstractC1451L.size()));
                            intValue = 0;
                        }
                        if (a4.f3363n != -9223372036854775807L) {
                            if (intValue == -1) {
                                intValue = 0;
                            }
                            AbstractC1451L abstractC1451L3 = a4.f3368s;
                            if (intValue < abstractC1451L3.size()) {
                                arrayList.addAll(abstractC1451L3.subList(intValue, abstractC1451L3.size()));
                            }
                        }
                        list = Collections.unmodifiableList(arrayList);
                        lVarArr[i9] = new g(list, j10);
                    }
                }
                C1448I c1448i = AbstractC1451L.f17499b;
                list = i0.f17552e;
                lVarArr[i9] = new g(list, j10);
            } else {
                lVarArr[i10] = T0.l.f6426h;
                i9 = i10;
            }
            i10 = i9 + 1;
            jVar = this;
            kVar2 = kVar;
            z8 = false;
        }
        return lVarArr;
    }

    public final int b(k kVar) {
        if (kVar.f3059B == -1) {
            return 1;
        }
        J0.l a2 = this.f3046g.a(false, this.f3044e[this.f3047h.a(kVar.f6379d)]);
        a2.getClass();
        int i9 = (int) (kVar.f6425w - a2.f3362k);
        if (i9 < 0) {
            return 1;
        }
        AbstractC1451L abstractC1451L = a2.f3367r;
        AbstractC1451L abstractC1451L2 = i9 < abstractC1451L.size() ? ((J0.i) abstractC1451L.get(i9)).f3338z : a2.f3368s;
        int size = abstractC1451L2.size();
        int i10 = kVar.f3059B;
        if (i10 >= size) {
            return 2;
        }
        J0.g gVar = (J0.g) abstractC1451L2.get(i10);
        if (gVar.f3333z) {
            return 0;
        }
        return Objects.equals(Uri.parse(AbstractC1506a.x(a2.f3391a, gVar.f3339a)), kVar.f6377b.f40a) ? 1 : 2;
    }

    public final Pair c(k kVar, boolean z8, J0.l lVar, long j9, long j10) {
        boolean z9 = true;
        if (kVar != null && !z8) {
            boolean z10 = kVar.f3077U;
            long j11 = kVar.f6425w;
            int i9 = kVar.f3059B;
            if (!z10) {
                return new Pair(Long.valueOf(j11), Integer.valueOf(i9));
            }
            if (i9 == -1) {
                j11 = kVar.c();
            }
            return new Pair(Long.valueOf(j11), Integer.valueOf(i9 != -1 ? i9 + 1 : -1));
        }
        long j12 = lVar.f3370u + j9;
        if (kVar != null && !this.f3054q) {
            j10 = kVar.f6382t;
        }
        boolean z11 = lVar.f3364o;
        long j13 = lVar.f3362k;
        AbstractC1451L abstractC1451L = lVar.f3367r;
        if (!z11 && j10 >= j12) {
            return new Pair(Long.valueOf(j13 + abstractC1451L.size()), -1);
        }
        long j14 = j10 - j9;
        Long valueOf = Long.valueOf(j14);
        int i10 = 0;
        if (this.f3046g.f3297z && kVar != null) {
            z9 = false;
        }
        int c3 = AbstractC1527v.c(abstractC1451L, valueOf, z9);
        long j15 = c3 + j13;
        if (c3 >= 0) {
            J0.i iVar = (J0.i) abstractC1451L.get(c3);
            long j16 = iVar.f3343e + iVar.f3341c;
            AbstractC1451L abstractC1451L2 = lVar.f3368s;
            AbstractC1451L abstractC1451L3 = j14 < j16 ? iVar.f3338z : abstractC1451L2;
            while (true) {
                if (i10 >= abstractC1451L3.size()) {
                    break;
                }
                J0.g gVar = (J0.g) abstractC1451L3.get(i10);
                if (j14 >= gVar.f3343e + gVar.f3341c) {
                    i10++;
                } else if (gVar.f3332y) {
                    j15 += abstractC1451L3 == abstractC1451L2 ? 1L : 0L;
                    r1 = i10;
                }
            }
        }
        return new Pair(Long.valueOf(j15), Integer.valueOf(r1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e e(Uri uri, int i9, boolean z8) {
        if (uri == null) {
            return null;
        }
        x xVar = this.f3049j;
        byte[] bArr = (byte[]) ((d) xVar.f2012b).remove(uri);
        if (bArr != null) {
            return null;
        }
        A0.k kVar = new A0.k(uri, 1, null, Collections.EMPTY_MAP, 0L, -1L, null, 1);
        C1372o c1372o = this.f3045f[i9];
        int k2 = this.f3055r.k();
        Object o8 = this.f3055r.o();
        byte[] bArr2 = this.m;
        e eVar = new e(this.f3042c, kVar, 3, c1372o, k2, o8, -9223372036854775807L, -9223372036854775807L);
        if (bArr2 == null) {
            bArr2 = AbstractC1527v.f17732b;
        }
        eVar.f3026w = bArr2;
        return eVar;
    }
}
