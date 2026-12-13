package D;

import java.util.ArrayList;
import java.util.Iterator;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class c extends m {

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f1204k;
    public int l;

    public c(C.d dVar, int i9) {
        super(dVar);
        C.d dVar2;
        this.f1204k = new ArrayList();
        this.f1233f = i9;
        C.d dVar3 = this.f1229b;
        C.d k2 = dVar3.k(i9);
        while (true) {
            C.d dVar4 = k2;
            dVar2 = dVar3;
            dVar3 = dVar4;
            if (dVar3 == null) {
                break;
            } else {
                k2 = dVar3.k(this.f1233f);
            }
        }
        this.f1229b = dVar2;
        int i10 = this.f1233f;
        m mVar = i10 == 0 ? dVar2.f517d : i10 == 1 ? dVar2.f518e : null;
        ArrayList arrayList = this.f1204k;
        arrayList.add(mVar);
        C.d j9 = dVar2.j(this.f1233f);
        while (j9 != null) {
            int i11 = this.f1233f;
            arrayList.add(i11 == 0 ? j9.f517d : i11 == 1 ? j9.f518e : null);
            j9 = j9.j(this.f1233f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m mVar2 = (m) it.next();
            int i12 = this.f1233f;
            if (i12 == 0) {
                mVar2.f1229b.f513b = this;
            } else if (i12 == 1) {
                mVar2.f1229b.f515c = this;
            }
        }
        if (this.f1233f == 0 && ((C.e) this.f1229b.f494I).f541h0 && arrayList.size() > 1) {
            this.f1229b = ((m) arrayList.get(arrayList.size() - 1)).f1229b;
        }
        this.l = this.f1233f == 0 ? this.f1229b.f508X : this.f1229b.f509Y;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x019f, code lost:
    
        if (r1 != r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01c4, code lost:
    
        r3.d(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01c1, code lost:
    
        r15 = r15 + 1;
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01bf, code lost:
    
        if (r1 != r10) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x03b6, code lost:
    
        r2 = r2 - r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df  */
    @Override // D.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d dVar) {
        int i9;
        int i10;
        boolean z8;
        float f9;
        int i11;
        int i12;
        int i13;
        int i14;
        float f10;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int max;
        int i20;
        boolean z9;
        int i21;
        f fVar = this.f1235h;
        if (fVar.f1222j) {
            f fVar2 = this.f1236i;
            if (fVar2.f1222j) {
                C.d dVar2 = this.f1229b.f494I;
                boolean z10 = (dVar2 == null || !(dVar2 instanceof C.e)) ? false : ((C.e) dVar2).f541h0;
                int i22 = fVar2.f1219g - fVar.f1219g;
                ArrayList arrayList = this.f1204k;
                int size = arrayList.size();
                int i23 = 0;
                while (true) {
                    i9 = -1;
                    i10 = 8;
                    if (i23 >= size) {
                        i23 = -1;
                        break;
                    } else if (((m) arrayList.get(i23)).f1229b.f506V != 8) {
                        break;
                    } else {
                        i23++;
                    }
                }
                int i24 = size - 1;
                int i25 = i24;
                while (true) {
                    if (i25 < 0) {
                        break;
                    }
                    if (((m) arrayList.get(i25)).f1229b.f506V != 8) {
                        i9 = i25;
                        break;
                    }
                    i25--;
                }
                int i26 = 0;
                while (i26 < 2) {
                    f9 = 0.0f;
                    int i27 = 0;
                    i13 = 0;
                    int i28 = 0;
                    int i29 = 0;
                    while (i27 < size) {
                        m mVar = (m) arrayList.get(i27);
                        C.d dVar3 = mVar.f1229b;
                        boolean z11 = z10;
                        if (dVar3.f506V == i10) {
                            i20 = i26;
                        } else {
                            i29++;
                            if (i27 > 0 && i27 >= i23) {
                                i13 += mVar.f1235h.f1218f;
                            }
                            g gVar = mVar.f1232e;
                            int i30 = gVar.f1219g;
                            i20 = i26;
                            boolean z12 = mVar.f1231d != 3;
                            if (z12) {
                                int i31 = this.f1233f;
                                if (i31 == 0 && !dVar3.f517d.f1232e.f1222j) {
                                    return;
                                }
                                if (i31 == 1 && !dVar3.f518e.f1232e.f1222j) {
                                    return;
                                } else {
                                    z9 = z12;
                                }
                            } else {
                                z9 = z12;
                                if (mVar.f1228a == 1 && i20 == 0) {
                                    i21 = gVar.m;
                                    i28++;
                                } else if (gVar.f1222j) {
                                    i21 = i30;
                                }
                                z9 = true;
                                if (z9) {
                                    i28++;
                                    float f11 = dVar3.f510Z[this.f1233f];
                                    if (f11 >= 0.0f) {
                                        f9 += f11;
                                    }
                                } else {
                                    i13 += i21;
                                }
                                if (i27 < i24 && i27 < i9) {
                                    i13 += -mVar.f1236i.f1218f;
                                }
                            }
                            i21 = i30;
                            if (z9) {
                            }
                            if (i27 < i24) {
                                i13 += -mVar.f1236i.f1218f;
                            }
                        }
                        i27++;
                        z10 = z11;
                        i26 = i20;
                        i10 = 8;
                    }
                    z8 = z10;
                    int i32 = i26;
                    if (i13 < i22 || i28 == 0) {
                        i11 = i28;
                        i12 = i29;
                        break;
                    } else {
                        i26 = i32 + 1;
                        z10 = z8;
                        i10 = 8;
                    }
                }
                z8 = z10;
                f9 = 0.0f;
                i11 = 0;
                i12 = 0;
                i13 = 0;
                int i33 = fVar.f1219g;
                if (z8) {
                    i33 = fVar2.f1219g;
                }
                float f12 = 0.5f;
                if (i13 > i22) {
                    i33 = z8 ? i33 + ((int) (((i13 - i22) / 2.0f) + 0.5f)) : i33 - ((int) (((i13 - i22) / 2.0f) + 0.5f));
                }
                if (i11 > 0) {
                    float f13 = i22 - i13;
                    int i34 = (int) ((f13 / i11) + 0.5f);
                    int i35 = 0;
                    int i36 = 0;
                    while (i35 < size) {
                        float f14 = f12;
                        m mVar2 = (m) arrayList.get(i35);
                        int i37 = i33;
                        C.d dVar4 = mVar2.f1229b;
                        int i38 = i11;
                        float f15 = f13;
                        if (dVar4.f506V != 8 && mVar2.f1231d == 3) {
                            g gVar2 = mVar2.f1232e;
                            if (!gVar2.f1222j) {
                                if (f9 > 0.0f) {
                                    i17 = (int) (((dVar4.f510Z[this.f1233f] * f15) / f9) + f14);
                                    i18 = i34;
                                } else {
                                    i17 = i34;
                                    i18 = i17;
                                }
                                if (this.f1233f == 0) {
                                    int i39 = dVar4.f525n;
                                    i19 = i35;
                                    max = Math.max(dVar4.m, mVar2.f1228a == 1 ? Math.min(i17, gVar2.m) : i17);
                                    if (i39 > 0) {
                                        max = Math.min(i39, max);
                                    }
                                } else {
                                    i19 = i35;
                                    int i40 = dVar4.f528q;
                                    max = Math.max(dVar4.f527p, mVar2.f1228a == 1 ? Math.min(i17, gVar2.m) : i17);
                                    if (i40 > 0) {
                                        max = Math.min(i40, max);
                                    }
                                }
                                i35 = i19 + 1;
                                i33 = i37;
                                f12 = f14;
                                i11 = i38;
                                f13 = f15;
                                i34 = i18;
                            }
                        }
                        i18 = i34;
                        i19 = i35;
                        i35 = i19 + 1;
                        i33 = i37;
                        f12 = f14;
                        i11 = i38;
                        f13 = f15;
                        i34 = i18;
                    }
                    i14 = i33;
                    f10 = f12;
                    int i41 = i11;
                    if (i36 > 0) {
                        i11 = i41 - i36;
                        i13 = 0;
                        for (int i42 = 0; i42 < size; i42++) {
                            m mVar3 = (m) arrayList.get(i42);
                            if (mVar3.f1229b.f506V != 8) {
                                if (i42 > 0 && i42 >= i23) {
                                    i13 += mVar3.f1235h.f1218f;
                                }
                                i13 += mVar3.f1232e.f1219g;
                                if (i42 < i24 && i42 < i9) {
                                    i13 += -mVar3.f1236i.f1218f;
                                }
                            }
                        }
                    } else {
                        i11 = i41;
                    }
                    i16 = 2;
                    if (this.l == 2 && i36 == 0) {
                        i15 = 0;
                        this.l = 0;
                    } else {
                        i15 = 0;
                    }
                } else {
                    i14 = i33;
                    f10 = 0.5f;
                    i15 = 0;
                    i16 = 2;
                }
                if (i13 > i22) {
                    this.l = i16;
                }
                if (i12 > 0 && i11 == 0 && i23 == i9) {
                    this.l = i16;
                }
                int i43 = this.l;
                if (i43 == 1) {
                    int i44 = i12 > 1 ? (i22 - i13) / (i12 - 1) : i12 == 1 ? (i22 - i13) / 2 : i15;
                    if (i11 > 0) {
                        i44 = i15;
                    }
                    int i45 = i14;
                    for (int i46 = i15; i46 < size; i46++) {
                        m mVar4 = (m) arrayList.get(z8 ? size - (i46 + 1) : i46);
                        int i47 = mVar4.f1229b.f506V;
                        f fVar3 = mVar4.f1236i;
                        f fVar4 = mVar4.f1235h;
                        if (i47 == 8) {
                            fVar4.d(i45);
                            fVar3.d(i45);
                        } else {
                            if (i46 > 0) {
                                i45 = z8 ? i45 - i44 : i45 + i44;
                            }
                            if (i46 > 0 && i46 >= i23) {
                                i45 = z8 ? i45 - fVar4.f1218f : i45 + fVar4.f1218f;
                            }
                            if (z8) {
                                fVar3.d(i45);
                            } else {
                                fVar4.d(i45);
                            }
                            g gVar3 = mVar4.f1232e;
                            int i48 = gVar3.f1219g;
                            if (mVar4.f1231d == 3 && mVar4.f1228a == 1) {
                                i48 = gVar3.m;
                            }
                            i45 = z8 ? i45 - i48 : i45 + i48;
                            if (z8) {
                                fVar4.d(i45);
                            } else {
                                fVar3.d(i45);
                            }
                            mVar4.f1234g = true;
                            if (i46 < i24 && i46 < i9) {
                                i45 = z8 ? i45 - (-fVar3.f1218f) : i45 + (-fVar3.f1218f);
                            }
                        }
                    }
                    return;
                }
                if (i43 == 0) {
                    int i49 = (i22 - i13) / (i12 + 1);
                    if (i11 > 0) {
                        i49 = i15;
                    }
                    int i50 = i14;
                    for (int i51 = i15; i51 < size; i51++) {
                        m mVar5 = (m) arrayList.get(z8 ? size - (i51 + 1) : i51);
                        int i52 = mVar5.f1229b.f506V;
                        f fVar5 = mVar5.f1236i;
                        f fVar6 = mVar5.f1235h;
                        if (i52 == 8) {
                            fVar6.d(i50);
                            fVar5.d(i50);
                        } else {
                            int i53 = z8 ? i50 - i49 : i50 + i49;
                            if (i51 > 0 && i51 >= i23) {
                                i53 = z8 ? i53 - fVar6.f1218f : i53 + fVar6.f1218f;
                            }
                            if (z8) {
                                fVar5.d(i53);
                            } else {
                                fVar6.d(i53);
                            }
                            g gVar4 = mVar5.f1232e;
                            int i54 = gVar4.f1219g;
                            if (mVar5.f1231d == 3 && mVar5.f1228a == 1) {
                                i54 = Math.min(i54, gVar4.m);
                            }
                            i50 = z8 ? i53 - i54 : i53 + i54;
                            if (z8) {
                                fVar6.d(i50);
                            } else {
                                fVar5.d(i50);
                            }
                            if (i51 < i24 && i51 < i9) {
                                i50 = z8 ? i50 - (-fVar5.f1218f) : i50 + (-fVar5.f1218f);
                            }
                        }
                    }
                    return;
                }
                if (i43 == 2) {
                    float f16 = this.f1233f == 0 ? this.f1229b.f503S : this.f1229b.f504T;
                    if (z8) {
                        f16 = 1.0f - f16;
                    }
                    int i55 = (int) (((i22 - i13) * f16) + f10);
                    if (i55 < 0 || i11 > 0) {
                        i55 = i15;
                    }
                    int i56 = z8 ? i14 - i55 : i14 + i55;
                    for (int i57 = i15; i57 < size; i57++) {
                        m mVar6 = (m) arrayList.get(z8 ? size - (i57 + 1) : i57);
                        int i58 = mVar6.f1229b.f506V;
                        f fVar7 = mVar6.f1236i;
                        f fVar8 = mVar6.f1235h;
                        if (i58 == 8) {
                            fVar8.d(i56);
                            fVar7.d(i56);
                        } else {
                            if (i57 > 0 && i57 >= i23) {
                                i56 = z8 ? i56 - fVar8.f1218f : i56 + fVar8.f1218f;
                            }
                            if (z8) {
                                fVar7.d(i56);
                            } else {
                                fVar8.d(i56);
                            }
                            g gVar5 = mVar6.f1232e;
                            int i59 = gVar5.f1219g;
                            if (mVar6.f1231d == 3 && mVar6.f1228a == 1) {
                                i59 = gVar5.m;
                            }
                            i56 += i59;
                            if (z8) {
                                fVar8.d(i56);
                            } else {
                                fVar7.d(i56);
                            }
                            if (i57 < i24 && i57 < i9) {
                                i56 = z8 ? i56 - (-fVar7.f1218f) : i56 + (-fVar7.f1218f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // D.m
    public final void d() {
        ArrayList arrayList = this.f1204k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        C.d dVar = ((m) arrayList.get(0)).f1229b;
        C.d dVar2 = ((m) arrayList.get(size - 1)).f1229b;
        int i9 = this.f1233f;
        f fVar = this.f1236i;
        f fVar2 = this.f1235h;
        if (i9 == 0) {
            C.c cVar = dVar.f535x;
            C.c cVar2 = dVar2.f537z;
            f i10 = m.i(cVar, 0);
            int c3 = cVar.c();
            C.d m = m();
            if (m != null) {
                c3 = m.f535x.c();
            }
            if (i10 != null) {
                m.b(fVar2, i10, c3);
            }
            f i11 = m.i(cVar2, 0);
            int c9 = cVar2.c();
            C.d n2 = n();
            if (n2 != null) {
                c9 = n2.f537z.c();
            }
            if (i11 != null) {
                m.b(fVar, i11, -c9);
            }
        } else {
            C.c cVar3 = dVar.f536y;
            C.c cVar4 = dVar2.f486A;
            f i12 = m.i(cVar3, 1);
            int c10 = cVar3.c();
            C.d m2 = m();
            if (m2 != null) {
                c10 = m2.f536y.c();
            }
            if (i12 != null) {
                m.b(fVar2, i12, c10);
            }
            f i13 = m.i(cVar4, 1);
            int c11 = cVar4.c();
            C.d n5 = n();
            if (n5 != null) {
                c11 = n5.f486A.c();
            }
            if (i13 != null) {
                m.b(fVar, i13, -c11);
            }
        }
        fVar2.f1213a = this;
        fVar.f1213a = this;
    }

    @Override // D.m
    public final void e() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f1204k;
            if (i9 >= arrayList.size()) {
                return;
            }
            ((m) arrayList.get(i9)).e();
            i9++;
        }
    }

    @Override // D.m
    public final void f() {
        this.f1230c = null;
        Iterator it = this.f1204k.iterator();
        while (it.hasNext()) {
            ((m) it.next()).f();
        }
    }

    @Override // D.m
    public final long j() {
        ArrayList arrayList = this.f1204k;
        int size = arrayList.size();
        long j9 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            j9 = r5.f1236i.f1218f + ((m) arrayList.get(i9)).j() + j9 + r5.f1235h.f1218f;
        }
        return j9;
    }

    @Override // D.m
    public final boolean k() {
        ArrayList arrayList = this.f1204k;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (!((m) arrayList.get(i9)).k()) {
                return false;
            }
        }
        return true;
    }

    public final C.d m() {
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f1204k;
            if (i9 >= arrayList.size()) {
                return null;
            }
            C.d dVar = ((m) arrayList.get(i9)).f1229b;
            if (dVar.f506V != 8) {
                return dVar;
            }
            i9++;
        }
    }

    public final C.d n() {
        ArrayList arrayList = this.f1204k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C.d dVar = ((m) arrayList.get(size)).f1229b;
            if (dVar.f506V != 8) {
                return dVar;
            }
        }
        return null;
    }

    public final String toString() {
        String concat = "ChainRun ".concat(this.f1233f == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.f1204k.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            concat = AbstractC1330t.c(AbstractC1330t.c(concat, "<") + mVar, "> ");
        }
        return concat;
    }
}
