package c1;

import B2.v;
import C0.C0010c;
import Y0.j;
import a1.C0355g;
import a1.I;
import a1.n;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import p7.C1073K;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import x4.C1448I;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class b implements q {

    /* renamed from: a, reason: collision with root package name */
    public final C1521p f9709a;

    /* renamed from: b, reason: collision with root package name */
    public final j f9710b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9711c;

    /* renamed from: d, reason: collision with root package name */
    public final C1073K f9712d;

    /* renamed from: e, reason: collision with root package name */
    public int f9713e;

    /* renamed from: f, reason: collision with root package name */
    public s f9714f;

    /* renamed from: g, reason: collision with root package name */
    public c f9715g;

    /* renamed from: h, reason: collision with root package name */
    public long f9716h;

    /* renamed from: i, reason: collision with root package name */
    public e[] f9717i;

    /* renamed from: j, reason: collision with root package name */
    public long f9718j;

    /* renamed from: k, reason: collision with root package name */
    public e f9719k;
    public int l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public long f9720n;

    /* renamed from: o, reason: collision with root package name */
    public int f9721o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9722p;

    public b(int i9, C1073K c1073k) {
        this.f9712d = c1073k;
        this.f9711c = (i9 & 1) == 0;
        this.f9709a = new C1521p(12);
        this.f9710b = new j();
        this.f9714f = new C0355g(1);
        this.f9717i = new e[0];
        this.m = -1L;
        this.f9720n = -1L;
        this.l = -1;
        this.f9716h = -9223372036854775807L;
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        this.f9718j = -1L;
        this.f9719k = null;
        for (e eVar : this.f9717i) {
            if (eVar.f9742k == 0) {
                eVar.f9740i = 0;
            } else {
                eVar.f9740i = eVar.f9743n[AbstractC1527v.e(eVar.m, j9, true)];
            }
        }
        if (j9 != 0) {
            this.f9713e = 6;
        } else if (this.f9717i.length == 0) {
            this.f9713e = 0;
        } else {
            this.f9713e = 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010d  */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(r rVar, u uVar) {
        boolean z8;
        e eVar;
        long j9;
        int i9;
        e eVar2;
        long j10 = this.f9718j;
        int i10 = 0;
        if (j10 != -1) {
            long j11 = ((n) rVar).f8368d;
            if (j10 < j11 || j10 > 262144 + j11) {
                uVar.f8384a = j10;
                z8 = true;
                this.f9718j = -1L;
                if (!z8) {
                    return 1;
                }
                int i11 = this.f9713e;
                e eVar3 = null;
                int i12 = 4;
                j jVar = this.f9710b;
                C1521p c1521p = this.f9709a;
                switch (i11) {
                    case 0:
                        if (!i(rVar)) {
                            throw C1342E.a(null, "AVI Header List not found");
                        }
                        ((n) rVar).k(12, false);
                        this.f9713e = 1;
                        return 0;
                    case 1:
                        ((n) rVar).d(c1521p.f17717a, 0, 12, false);
                        c1521p.J(0);
                        jVar.getClass();
                        jVar.f7687a = c1521p.m();
                        jVar.f7688b = c1521p.m();
                        jVar.f7689c = 0;
                        if (jVar.f7687a != 1414744396) {
                            throw C1342E.a(null, "LIST expected, found: " + jVar.f7687a);
                        }
                        int m = c1521p.m();
                        jVar.f7689c = m;
                        if (m == 1819436136) {
                            this.l = jVar.f7688b;
                            this.f9713e = 2;
                            return 0;
                        }
                        throw C1342E.a(null, "hdrl expected, found: " + jVar.f7689c);
                    case 2:
                        int i13 = this.l - 4;
                        C1521p c1521p2 = new C1521p(i13);
                        ((n) rVar).d(c1521p2.f17717a, 0, i13, false);
                        f b9 = f.b(1819436136, c1521p2);
                        int i14 = b9.f9745b;
                        if (i14 != 1819436136) {
                            throw C1342E.a(null, "Unexpected header list type " + i14);
                        }
                        c cVar = (c) b9.a(c.class);
                        if (cVar == null) {
                            throw C1342E.a(null, "AviHeader not found");
                        }
                        this.f9715g = cVar;
                        this.f9716h = cVar.f9725c * cVar.f9723a;
                        ArrayList arrayList = new ArrayList();
                        C1448I listIterator = b9.f9744a.listIterator(0);
                        int i15 = 0;
                        while (listIterator.hasNext()) {
                            InterfaceC0518a interfaceC0518a = (InterfaceC0518a) listIterator.next();
                            if (interfaceC0518a.getType() == 1819440243) {
                                f fVar = (f) interfaceC0518a;
                                int i16 = i15 + 1;
                                d dVar = (d) fVar.a(d.class);
                                g gVar = (g) fVar.a(g.class);
                                if (dVar == null) {
                                    AbstractC1506a.A("AviExtractor", "Missing Stream Header");
                                } else if (gVar == null) {
                                    AbstractC1506a.A("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j12 = dVar.f9728c;
                                    String str = AbstractC1527v.f17731a;
                                    long U8 = AbstractC1527v.U(dVar.f9729d, dVar.f9727b * 1000000, j12, RoundingMode.DOWN);
                                    C1372o c1372o = gVar.f9746a;
                                    C1371n a2 = c1372o.a();
                                    a2.f16920a = Integer.toString(i15);
                                    int i17 = dVar.f9730e;
                                    if (i17 != 0) {
                                        a2.f16931n = i17;
                                    }
                                    h hVar = (h) fVar.a(h.class);
                                    if (hVar != null) {
                                        a2.f16921b = hVar.f9747a;
                                    }
                                    int h9 = AbstractC1341D.h(c1372o.f16970n);
                                    if (h9 == 1 || h9 == 2) {
                                        I w9 = this.f9714f.w(i15, h9);
                                        v.p(a2, w9);
                                        this.f9716h = Math.max(this.f9716h, U8);
                                        eVar = new e(i15, dVar, w9);
                                        if (eVar != null) {
                                            arrayList.add(eVar);
                                        }
                                        i15 = i16;
                                    }
                                }
                                eVar = null;
                                if (eVar != null) {
                                }
                                i15 = i16;
                            }
                        }
                        this.f9717i = (e[]) arrayList.toArray(new e[0]);
                        this.f9714f.j();
                        this.f9713e = 3;
                        return 0;
                    case 3:
                        long j13 = this.m;
                        if (j13 != -1 && ((n) rVar).f8368d != j13) {
                            this.f9718j = j13;
                            return 0;
                        }
                        ((n) rVar).t(c1521p.f17717a, 0, 12, false);
                        n nVar = (n) rVar;
                        nVar.f8370f = 0;
                        c1521p.J(0);
                        jVar.getClass();
                        jVar.f7687a = c1521p.m();
                        jVar.f7688b = c1521p.m();
                        jVar.f7689c = 0;
                        int m2 = c1521p.m();
                        int i18 = jVar.f7687a;
                        if (i18 == 1179011410) {
                            nVar.k(12, false);
                            return 0;
                        }
                        if (i18 != 1414744396 || m2 != 1769369453) {
                            this.f9718j = nVar.f8368d + jVar.f7688b + 8;
                            return 0;
                        }
                        long j14 = nVar.f8368d;
                        this.m = j14;
                        this.f9720n = j14 + jVar.f7688b + 8;
                        if (!this.f9722p) {
                            c cVar2 = this.f9715g;
                            cVar2.getClass();
                            if ((cVar2.f9724b & 16) == 16) {
                                this.f9713e = 4;
                                this.f9718j = this.f9720n;
                                return 0;
                            }
                            this.f9714f.h(new a1.v(this.f9716h));
                            this.f9722p = true;
                        }
                        this.f9718j = nVar.f8368d + 12;
                        this.f9713e = 6;
                        return 0;
                    case 4:
                        ((n) rVar).d(c1521p.f17717a, 0, 8, false);
                        c1521p.J(0);
                        int m8 = c1521p.m();
                        int m9 = c1521p.m();
                        if (m8 != 829973609) {
                            this.f9718j = ((n) rVar).f8368d + m9;
                            return 0;
                        }
                        this.f9713e = 5;
                        this.f9721o = m9;
                        return 0;
                    case 5:
                        C1521p c1521p3 = new C1521p(this.f9721o);
                        ((n) rVar).d(c1521p3.f17717a, 0, this.f9721o, false);
                        if (c1521p3.a() < 16) {
                            j9 = 0;
                        } else {
                            int i19 = c1521p3.f17718b;
                            c1521p3.K(8);
                            long m10 = c1521p3.m();
                            long j15 = this.m;
                            j9 = m10 > j15 ? 0L : j15 + 8;
                            c1521p3.J(i19);
                        }
                        while (c1521p3.a() >= 16) {
                            int m11 = c1521p3.m();
                            int m12 = c1521p3.m();
                            int i20 = i10;
                            long m13 = c1521p3.m() + j9;
                            c1521p3.K(i12);
                            e[] eVarArr = this.f9717i;
                            int length = eVarArr.length;
                            int i21 = i20;
                            while (true) {
                                if (i21 < length) {
                                    eVar2 = eVarArr[i21];
                                    if (eVar2.f9734c != m11 && eVar2.f9735d != m11) {
                                        i21++;
                                    }
                                } else {
                                    eVar2 = null;
                                }
                            }
                            if (eVar2 != null) {
                                int i22 = (m12 & 16) == 16 ? 1 : i20;
                                if (eVar2.l == -1) {
                                    eVar2.l = m13;
                                }
                                if (i22 != 0) {
                                    if (eVar2.f9742k == eVar2.f9743n.length) {
                                        long[] jArr = eVar2.m;
                                        eVar2.m = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr = eVar2.f9743n;
                                        eVar2.f9743n = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                                    }
                                    long[] jArr2 = eVar2.m;
                                    int i23 = eVar2.f9742k;
                                    jArr2[i23] = m13;
                                    eVar2.f9743n[i23] = eVar2.f9741j;
                                    eVar2.f9742k = i23 + 1;
                                }
                                eVar2.f9741j++;
                            }
                            i10 = i20;
                            i12 = 4;
                        }
                        int i24 = i10;
                        e[] eVarArr2 = this.f9717i;
                        int length2 = eVarArr2.length;
                        for (int i25 = i24; i25 < length2; i25++) {
                            e eVar4 = eVarArr2[i25];
                            eVar4.m = Arrays.copyOf(eVar4.m, eVar4.f9742k);
                            eVar4.f9743n = Arrays.copyOf(eVar4.f9743n, eVar4.f9742k);
                            if ((eVar4.f9734c & 1651965952) == 1651965952 && eVar4.f9732a.f9731f != 0 && (i9 = eVar4.f9742k) > 0) {
                                eVar4.f9737f = i9;
                            }
                        }
                        this.f9722p = true;
                        if (this.f9717i.length == 0) {
                            this.f9714f.h(new a1.v(this.f9716h));
                        } else {
                            this.f9714f.h(new a1.v(this, this.f9716h, 2));
                        }
                        this.f9713e = 6;
                        this.f9718j = this.m;
                        return i24;
                    case 6:
                        if (((n) rVar).f8368d >= this.f9720n) {
                            return -1;
                        }
                        e eVar5 = this.f9719k;
                        if (eVar5 != null) {
                            int i26 = eVar5.f9739h;
                            int a4 = i26 - eVar5.f9733b.a(rVar, i26, false);
                            eVar5.f9739h = a4;
                            boolean z9 = a4 == 0;
                            if (z9) {
                                if (eVar5.f9738g > 0) {
                                    int i27 = eVar5.f9740i;
                                    eVar5.f9733b.b((eVar5.f9736e * i27) / eVar5.f9737f, Arrays.binarySearch(eVar5.f9743n, i27) >= 0 ? 1 : 0, eVar5.f9738g, 0, null);
                                }
                                eVar5.f9740i++;
                            }
                            if (z9) {
                                this.f9719k = null;
                            }
                            return 0;
                        }
                        n nVar2 = (n) rVar;
                        if ((nVar2.f8368d & 1) == 1) {
                            nVar2.k(1, false);
                        }
                        nVar2.t(c1521p.f17717a, 0, 12, false);
                        c1521p.J(0);
                        int m14 = c1521p.m();
                        if (m14 == 1414744396) {
                            c1521p.J(8);
                            nVar2.k(c1521p.m() == 1769369453 ? 12 : 8, false);
                            nVar2.f8370f = 0;
                            return 0;
                        }
                        int m15 = c1521p.m();
                        if (m14 == 1263424842) {
                            this.f9718j = nVar2.f8368d + m15 + 8;
                            return 0;
                        }
                        nVar2.k(8, false);
                        nVar2.f8370f = 0;
                        for (e eVar6 : this.f9717i) {
                            if (eVar6.f9734c == m14 || eVar6.f9735d == m14) {
                                eVar3 = eVar6;
                                if (eVar3 != null) {
                                    this.f9718j = nVar2.f8368d + m15;
                                    return 0;
                                }
                                eVar3.f9738g = m15;
                                eVar3.f9739h = m15;
                                this.f9719k = eVar3;
                                return 0;
                            }
                        }
                        if (eVar3 != null) {
                        }
                        break;
                    default:
                        throw new AssertionError();
                }
            } else {
                ((n) rVar).k((int) (j10 - j11), false);
            }
        }
        z8 = false;
        this.f9718j = -1L;
        if (!z8) {
        }
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        C1521p c1521p = this.f9709a;
        ((n) rVar).t(c1521p.f17717a, 0, 12, false);
        c1521p.J(0);
        if (c1521p.m() == 1179011410) {
            c1521p.K(4);
            if (c1521p.m() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // a1.q
    public final void l(s sVar) {
        this.f9713e = 0;
        if (this.f9711c) {
            sVar = new C0010c(sVar, this.f9712d);
        }
        this.f9714f = sVar;
        this.f9718j = -1L;
    }

    @Override // a1.q
    public final void release() {
    }
}
