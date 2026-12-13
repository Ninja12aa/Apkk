package D;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1205a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1206b = false;

    /* renamed from: c, reason: collision with root package name */
    public Object f1207c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1208d;

    /* renamed from: e, reason: collision with root package name */
    public Serializable f1209e;

    /* renamed from: f, reason: collision with root package name */
    public Serializable f1210f;

    /* renamed from: g, reason: collision with root package name */
    public Object f1211g;

    /* renamed from: h, reason: collision with root package name */
    public Object f1212h;

    public void a(f fVar, int i9, ArrayList arrayList, k kVar) {
        m mVar = fVar.f1216d;
        if (mVar.f1230c == null) {
            C.e eVar = (C.e) this.f1207c;
            if (mVar == eVar.f517d || mVar == eVar.f518e) {
                return;
            }
            if (kVar == null) {
                kVar = new k();
                kVar.f1225a = null;
                kVar.f1226b = new ArrayList();
                kVar.f1225a = mVar;
                arrayList.add(kVar);
            }
            mVar.f1230c = kVar;
            kVar.f1226b.add(mVar);
            f fVar2 = mVar.f1235h;
            Iterator it = fVar2.f1223k.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (dVar instanceof f) {
                    a((f) dVar, i9, arrayList, kVar);
                }
            }
            f fVar3 = mVar.f1236i;
            Iterator it2 = fVar3.f1223k.iterator();
            while (it2.hasNext()) {
                d dVar2 = (d) it2.next();
                if (dVar2 instanceof f) {
                    a((f) dVar2, i9, arrayList, kVar);
                }
            }
            if (i9 == 1 && (mVar instanceof l)) {
                Iterator it3 = ((l) mVar).f1227k.f1223k.iterator();
                while (it3.hasNext()) {
                    d dVar3 = (d) it3.next();
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i9, arrayList, kVar);
                    }
                }
            }
            Iterator it4 = fVar2.l.iterator();
            while (it4.hasNext()) {
                a((f) it4.next(), i9, arrayList, kVar);
            }
            Iterator it5 = fVar3.l.iterator();
            while (it5.hasNext()) {
                a((f) it5.next(), i9, arrayList, kVar);
            }
            if (i9 == 1 && (mVar instanceof l)) {
                Iterator it6 = ((l) mVar).f1227k.l.iterator();
                while (it6.hasNext()) {
                    a((f) it6.next(), i9, arrayList, kVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x027a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0283 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(C.e eVar) {
        int i9;
        int i10;
        int i11;
        int i12;
        l lVar;
        float f9;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        float f10;
        int i19;
        int i20;
        int i21;
        int i22;
        l lVar2;
        int i23;
        l lVar3;
        int i24;
        int i25;
        int i26;
        Iterator it = eVar.d0.iterator();
        while (it.hasNext()) {
            C.d dVar = (C.d) it.next();
            int[] iArr = dVar.f516c0;
            int i27 = iArr[0];
            int i28 = iArr[1];
            if (dVar.f506V == 8) {
                dVar.f511a = true;
            } else {
                float f11 = dVar.f526o;
                if (f11 < 1.0f && i27 == 3) {
                    dVar.f523j = 2;
                }
                float f12 = dVar.f529r;
                if (f12 < 1.0f && i28 == 3) {
                    dVar.f524k = 2;
                }
                if (dVar.f497L > 0.0f) {
                    if (i27 == 3 && (i28 == 2 || i28 == 1)) {
                        dVar.f523j = 3;
                    } else if (i28 == 3 && (i27 == 2 || i27 == 1)) {
                        dVar.f524k = 3;
                    } else if (i27 == 3 && i28 == 3) {
                        if (dVar.f523j == 0) {
                            dVar.f523j = 3;
                        }
                        if (dVar.f524k == 0) {
                            dVar.f524k = 3;
                        }
                    }
                }
                C.c cVar = dVar.f537z;
                C.c cVar2 = dVar.f535x;
                if (i27 == 3 && dVar.f523j == 1 && (cVar2.f482d == null || cVar.f482d == null)) {
                    i27 = 2;
                }
                C.c cVar3 = dVar.f486A;
                C.c cVar4 = dVar.f536y;
                if (i28 == 3 && dVar.f524k == 1 && (cVar4.f482d == null || cVar3.f482d == null)) {
                    i28 = 2;
                }
                j jVar = dVar.f517d;
                jVar.f1231d = i27;
                int i29 = dVar.f523j;
                jVar.f1228a = i29;
                l lVar4 = dVar.f518e;
                lVar4.f1231d = i28;
                int i30 = dVar.f524k;
                lVar4.f1228a = i30;
                if (i27 == 4 || i27 == 1) {
                    i9 = 2;
                } else {
                    i9 = 2;
                    if (i27 != 2) {
                        i10 = 1;
                        int[] iArr2 = eVar.f516c0;
                        C.c[] cVarArr = dVar.f491F;
                        if (i27 != 3) {
                            if (i28 != i9 && i28 != i10) {
                                i13 = i28;
                                i14 = 3;
                                i11 = i27;
                                i12 = i10;
                                lVar = lVar4;
                                f9 = f12;
                            } else if (i29 == 3) {
                                if (i28 == i9) {
                                    lVar2 = lVar4;
                                    f(i9, 0, i9, 0, dVar);
                                } else {
                                    lVar2 = lVar4;
                                }
                                int i31 = dVar.i();
                                f(1, (int) ((i31 * dVar.f497L) + 0.5f), 1, i31, dVar);
                                jVar.f1232e.d(dVar.l());
                                lVar2.f1232e.d(dVar.i());
                                dVar.f511a = true;
                            } else {
                                i11 = i27;
                                lVar = lVar4;
                                i12 = 1;
                                if (i29 == 1) {
                                    f(i9, 0, i28, 0, dVar);
                                    jVar.f1232e.m = dVar.l();
                                } else {
                                    f9 = f12;
                                    i13 = i28;
                                    if (i29 == 2) {
                                        int i32 = iArr2[0];
                                        if (i32 == 1 || i32 == 4) {
                                            f(1, (int) ((f11 * eVar.l()) + 0.5f), i13, dVar.i(), dVar);
                                            jVar.f1232e.d(dVar.l());
                                            lVar.f1232e.d(dVar.i());
                                            dVar.f511a = true;
                                        } else {
                                            i14 = 3;
                                            i12 = 1;
                                        }
                                    } else if (cVarArr[0].f482d == null || cVarArr[1].f482d == null) {
                                        f(i9, 0, i13, 0, dVar);
                                        jVar.f1232e.d(dVar.l());
                                        lVar.f1232e.d(dVar.i());
                                        dVar.f511a = true;
                                    }
                                }
                            }
                            if (i13 != i14) {
                                int i33 = i13;
                                i15 = i12;
                                i16 = i11;
                                i17 = i9;
                                i18 = i33;
                                f10 = f9;
                            } else if (i11 != i9 && i11 != i12) {
                                int i34 = i13;
                                i15 = i12;
                                i16 = i11;
                                i17 = i9;
                                i18 = i34;
                                i20 = i14;
                                f10 = f9;
                                i19 = 1;
                                if (i16 != i20) {
                                    if (i29 != i19) {
                                    }
                                    f(i17, 0, i17, 0, dVar);
                                    jVar.f1232e.m = dVar.l();
                                    lVar.f1232e.m = dVar.i();
                                }
                            } else if (i30 == i14) {
                                if (i11 == i9) {
                                    i22 = i12;
                                    f(i9, 0, i9, 0, dVar);
                                } else {
                                    i22 = i12;
                                }
                                int l = dVar.l();
                                float f13 = dVar.f497L;
                                if (dVar.f498M == -1) {
                                    f13 = 1.0f / f13;
                                }
                                f(i22, l, i22, (int) ((l * f13) + 0.5f), dVar);
                                jVar.f1232e.d(dVar.l());
                                lVar.f1232e.d(dVar.i());
                                dVar.f511a = true;
                            } else {
                                int i35 = i13;
                                i15 = i12;
                                int i36 = i9;
                                i18 = i35;
                                if (i30 == 1) {
                                    f(i11, 0, i36, 0, dVar);
                                    lVar.f1232e.m = dVar.i();
                                } else {
                                    int i37 = i11;
                                    i17 = i36;
                                    if (i30 == 2) {
                                        int i38 = iArr2[1];
                                        if (i38 == i15 || i38 == 4) {
                                            f(i37, dVar.l(), i15, (int) ((f9 * eVar.i()) + 0.5f), dVar);
                                            jVar.f1232e.d(dVar.l());
                                            lVar.f1232e.d(dVar.i());
                                            dVar.f511a = true;
                                        } else {
                                            f10 = f9;
                                            i16 = i37;
                                        }
                                    } else {
                                        f10 = f9;
                                        i16 = i37;
                                        if (cVarArr[2].f482d == null || cVarArr[3].f482d == null) {
                                            f(i17, 0, i18, 0, dVar);
                                            jVar.f1232e.d(dVar.l());
                                            lVar.f1232e.d(dVar.i());
                                            dVar.f511a = true;
                                        }
                                    }
                                    if (i16 != i20 && i18 == i20) {
                                        if (i29 != i19 || i30 == i19) {
                                            f(i17, 0, i17, 0, dVar);
                                            jVar.f1232e.m = dVar.l();
                                            lVar.f1232e.m = dVar.i();
                                        } else if (i30 == 2 && i29 == 2 && ((i21 = iArr2[0]) == i15 || i21 == i15)) {
                                            int i39 = iArr2[i19];
                                            if (i39 == i15 || i39 == i15) {
                                                f(i15, (int) ((f11 * eVar.l()) + 0.5f), i15, (int) ((f10 * eVar.i()) + 0.5f), dVar);
                                                jVar.f1232e.d(dVar.l());
                                                lVar.f1232e.d(dVar.i());
                                                dVar.f511a = true;
                                            }
                                        }
                                    }
                                }
                            }
                            i19 = 1;
                            i20 = 3;
                            if (i16 != i20) {
                            }
                        } else {
                            i11 = i27;
                            i12 = i10;
                            lVar = lVar4;
                            f9 = f12;
                            i13 = i28;
                        }
                        i14 = 3;
                        if (i13 != i14) {
                        }
                        i19 = 1;
                        i20 = 3;
                        if (i16 != i20) {
                        }
                    }
                }
                if (i28 != 4) {
                    i10 = 1;
                    if (i28 == 1 || i28 == i9) {
                        i23 = i28;
                        i24 = 1;
                        lVar3 = lVar4;
                    } else {
                        int[] iArr22 = eVar.f516c0;
                        C.c[] cVarArr2 = dVar.f491F;
                        if (i27 != 3) {
                        }
                        i14 = 3;
                        if (i13 != i14) {
                        }
                        i19 = 1;
                        i20 = 3;
                        if (i16 != i20) {
                        }
                    }
                } else {
                    i23 = i28;
                    lVar3 = lVar4;
                    i24 = 1;
                }
                int l8 = dVar.l();
                if (i27 == 4) {
                    l8 = (eVar.l() - cVar2.f483e) - cVar.f483e;
                    i27 = i24;
                }
                int i40 = dVar.i();
                if (i23 == 4) {
                    i25 = (eVar.i() - cVar4.f483e) - cVar3.f483e;
                    i26 = i24;
                } else {
                    i25 = i40;
                    i26 = i23;
                }
                f(i27, l8, i26, i25, dVar);
                jVar.f1232e.d(dVar.l());
                lVar3.f1232e.d(dVar.i());
                dVar.f511a = true;
            }
        }
    }

    public void c() {
        ArrayList arrayList = (ArrayList) this.f1209e;
        arrayList.clear();
        C.e eVar = (C.e) this.f1208d;
        eVar.f517d.f();
        l lVar = eVar.f518e;
        lVar.f();
        arrayList.add(eVar.f517d);
        arrayList.add(lVar);
        Iterator it = eVar.d0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            C.d dVar = (C.d) it.next();
            if (dVar instanceof C.h) {
                h hVar = new h(dVar);
                dVar.f517d.f();
                dVar.f518e.f();
                hVar.f1233f = ((C.h) dVar).f607h0;
                arrayList.add(hVar);
            } else {
                if (dVar.q()) {
                    if (dVar.f513b == null) {
                        dVar.f513b = new c(dVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f513b);
                } else {
                    arrayList.add(dVar.f517d);
                }
                if (dVar.r()) {
                    if (dVar.f515c == null) {
                        dVar.f515c = new c(dVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(dVar.f515c);
                } else {
                    arrayList.add(dVar.f518e);
                }
                if (dVar instanceof C.i) {
                    arrayList.add(new i(dVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((m) it2.next()).f();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            m mVar = (m) it3.next();
            if (mVar.f1229b != eVar) {
                mVar.d();
            }
        }
        ArrayList arrayList2 = (ArrayList) this.f1210f;
        arrayList2.clear();
        C.e eVar2 = (C.e) this.f1207c;
        e(eVar2.f517d, 0, arrayList2);
        e(eVar2.f518e, 1, arrayList2);
        this.f1205a = false;
    }

    public int d(C.e eVar, int i9) {
        ArrayList arrayList;
        int i10;
        int i11;
        long max;
        float f9;
        C.e eVar2 = eVar;
        ArrayList arrayList2 = (ArrayList) this.f1210f;
        int size = arrayList2.size();
        int i12 = 0;
        long j9 = 0;
        while (i12 < size) {
            m mVar = ((k) arrayList2.get(i12)).f1225a;
            if (!(mVar instanceof c) ? !(i9 != 0 ? (mVar instanceof l) : (mVar instanceof j)) : ((c) mVar).f1233f != i9) {
                f fVar = (i9 == 0 ? eVar2.f517d : eVar2.f518e).f1235h;
                f fVar2 = (i9 == 0 ? eVar2.f517d : eVar2.f518e).f1236i;
                boolean contains = mVar.f1235h.l.contains(fVar);
                f fVar3 = mVar.f1236i;
                boolean contains2 = fVar3.l.contains(fVar2);
                long j10 = mVar.j();
                f fVar4 = mVar.f1235h;
                if (contains && contains2) {
                    long b9 = k.b(fVar4, 0L);
                    ArrayList arrayList3 = arrayList2;
                    i10 = size;
                    long a2 = k.a(fVar3, 0L);
                    long j11 = b9 - j10;
                    int i13 = fVar3.f1218f;
                    arrayList = arrayList3;
                    i11 = i12;
                    if (j11 >= (-i13)) {
                        j11 += i13;
                    }
                    long j12 = (-a2) - j10;
                    long j13 = fVar4.f1218f;
                    long j14 = j12 - j13;
                    if (j14 >= j13) {
                        j14 -= j13;
                    }
                    C.d dVar = mVar.f1229b;
                    if (i9 == 0) {
                        f9 = dVar.f503S;
                    } else if (i9 == 1) {
                        f9 = dVar.f504T;
                    } else {
                        dVar.getClass();
                        f9 = -1.0f;
                    }
                    float f10 = f9 > 0.0f ? (long) ((j11 / (1.0f - f9)) + (j14 / f9)) : 0L;
                    max = (fVar4.f1218f + ((((long) ((f10 * f9) + 0.5f)) + j10) + ((long) (((1.0f - f9) * f10) + 0.5f)))) - fVar3.f1218f;
                } else {
                    arrayList = arrayList2;
                    i10 = size;
                    i11 = i12;
                    max = contains ? Math.max(k.b(fVar4, fVar4.f1218f), fVar4.f1218f + j10) : contains2 ? Math.max(-k.a(fVar3, fVar3.f1218f), (-fVar3.f1218f) + j10) : (mVar.j() + fVar4.f1218f) - fVar3.f1218f;
                }
            } else {
                arrayList = arrayList2;
                i10 = size;
                i11 = i12;
                max = 0;
            }
            j9 = Math.max(j9, max);
            i12 = i11 + 1;
            eVar2 = eVar;
            size = i10;
            arrayList2 = arrayList;
        }
        return (int) j9;
    }

    public void e(m mVar, int i9, ArrayList arrayList) {
        f fVar;
        Iterator it = mVar.f1235h.f1223k.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            fVar = mVar.f1236i;
            if (!hasNext) {
                break;
            }
            d dVar = (d) it.next();
            if (dVar instanceof f) {
                a((f) dVar, i9, arrayList, null);
            } else if (dVar instanceof m) {
                a(((m) dVar).f1235h, i9, arrayList, null);
            }
        }
        Iterator it2 = fVar.f1223k.iterator();
        while (it2.hasNext()) {
            d dVar2 = (d) it2.next();
            if (dVar2 instanceof f) {
                a((f) dVar2, i9, arrayList, null);
            } else if (dVar2 instanceof m) {
                a(((m) dVar2).f1236i, i9, arrayList, null);
            }
        }
        if (i9 == 1) {
            Iterator it3 = ((l) mVar).f1227k.f1223k.iterator();
            while (it3.hasNext()) {
                d dVar3 = (d) it3.next();
                if (dVar3 instanceof f) {
                    a((f) dVar3, i9, arrayList, null);
                }
            }
        }
    }

    public void f(int i9, int i10, int i11, int i12, C.d dVar) {
        b bVar = (b) this.f1212h;
        bVar.f1194a = i9;
        bVar.f1195b = i11;
        bVar.f1196c = i10;
        bVar.f1197d = i12;
        ((E.f) this.f1211g).d(dVar, bVar);
        dVar.y(bVar.f1198e);
        dVar.v(bVar.f1199f);
        dVar.f534w = bVar.f1201h;
        int i13 = bVar.f1200g;
        dVar.P = i13;
        dVar.f534w = i13 > 0;
    }

    public void g() {
        a aVar;
        e eVar = this;
        Iterator it = ((C.e) eVar.f1207c).d0.iterator();
        while (it.hasNext()) {
            C.d dVar = (C.d) it.next();
            if (!dVar.f511a) {
                int[] iArr = dVar.f516c0;
                boolean z8 = false;
                int i9 = iArr[0];
                int i10 = iArr[1];
                int i11 = dVar.f523j;
                int i12 = dVar.f524k;
                boolean z9 = i9 == 2 || (i9 == 3 && i11 == 1);
                if (i10 == 2 || (i10 == 3 && i12 == 1)) {
                    z8 = true;
                }
                j jVar = dVar.f517d;
                g gVar = jVar.f1232e;
                boolean z10 = gVar.f1222j;
                l lVar = dVar.f518e;
                g gVar2 = lVar.f1232e;
                boolean z11 = gVar2.f1222j;
                boolean z12 = z9;
                if (z10 && z11) {
                    eVar.f(1, gVar.f1219g, 1, gVar2.f1219g, dVar);
                    dVar.f511a = true;
                } else if (z10 && z8) {
                    f(1, gVar.f1219g, 2, gVar2.f1219g, dVar);
                    if (i10 == 3) {
                        lVar.f1232e.m = dVar.i();
                    } else {
                        lVar.f1232e.d(dVar.i());
                        dVar.f511a = true;
                    }
                } else if (z11 && z12) {
                    f(2, gVar.f1219g, 1, gVar2.f1219g, dVar);
                    if (i9 == 3) {
                        jVar.f1232e.m = dVar.l();
                    } else {
                        jVar.f1232e.d(dVar.l());
                        dVar.f511a = true;
                    }
                }
                if (dVar.f511a && (aVar = lVar.l) != null) {
                    aVar.d(dVar.P);
                }
                eVar = this;
            }
        }
    }
}
