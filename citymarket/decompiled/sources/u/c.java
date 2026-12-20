package u;

import java.util.ArrayList;
import java.util.Iterator;
import t.e;

/* loaded from: classes.dex */
public class c extends m {

    /* renamed from: k, reason: collision with root package name */
    ArrayList f34292k;

    /* renamed from: l, reason: collision with root package name */
    private int f34293l;

    public c(t.e eVar, int i10) {
        super(eVar);
        this.f34292k = new ArrayList();
        this.f34343f = i10;
        q();
    }

    private void q() {
        t.e eVar;
        t.e eVar2 = this.f34339b;
        do {
            eVar = eVar2;
            eVar2 = eVar2.F(this.f34343f);
        } while (eVar2 != null);
        this.f34339b = eVar;
        this.f34292k.add(eVar.H(this.f34343f));
        t.e D = eVar.D(this.f34343f);
        while (D != null) {
            this.f34292k.add(D.H(this.f34343f));
            D = D.D(this.f34343f);
        }
        Iterator it = this.f34292k.iterator();
        while (it.hasNext()) {
            m mVar = (m) it.next();
            int i10 = this.f34343f;
            if (i10 == 0) {
                mVar.f34339b.f34145c = this;
            } else if (i10 == 1) {
                mVar.f34339b.f34147d = this;
            }
        }
        if (this.f34343f == 0 && ((t.f) this.f34339b.E()).W0() && this.f34292k.size() > 1) {
            ArrayList arrayList = this.f34292k;
            this.f34339b = ((m) arrayList.get(arrayList.size() - 1)).f34339b;
        }
        this.f34293l = this.f34343f == 0 ? this.f34339b.v() : this.f34339b.J();
    }

    private t.e r() {
        for (int i10 = 0; i10 < this.f34292k.size(); i10++) {
            m mVar = (m) this.f34292k.get(i10);
            if (mVar.f34339b.M() != 8) {
                return mVar.f34339b;
            }
        }
        return null;
    }

    private t.e s() {
        for (int size = this.f34292k.size() - 1; size >= 0; size--) {
            m mVar = (m) this.f34292k.get(size);
            if (mVar.f34339b.M() != 8) {
                return mVar.f34339b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x01a8, code lost:
    
        if (r1 != r7) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01d3, code lost:
    
        r9.f34342e.d(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01d0, code lost:
    
        r13 = r13 + 1;
        r7 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01ce, code lost:
    
        if (r1 != r7) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x03ed, code lost:
    
        r7 = r7 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00eb  */
    @Override // u.m, u.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        float f10;
        boolean z10;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z11;
        int i20;
        float f11;
        int max;
        int i21;
        int i22;
        if (this.f34345h.f34312j && this.f34346i.f34312j) {
            t.e E = this.f34339b.E();
            boolean W0 = (E == null || !(E instanceof t.f)) ? false : ((t.f) E).W0();
            int i23 = this.f34346i.f34309g - this.f34345h.f34309g;
            int size = this.f34292k.size();
            int i24 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i24 >= size) {
                    i24 = -1;
                    break;
                } else if (((m) this.f34292k.get(i24)).f34339b.M() != 8) {
                    break;
                } else {
                    i24++;
                }
            }
            int i25 = size - 1;
            int i26 = i25;
            while (true) {
                if (i26 < 0) {
                    break;
                }
                if (((m) this.f34292k.get(i26)).f34339b.M() != 8) {
                    i10 = i26;
                    break;
                }
                i26--;
            }
            int i27 = 0;
            while (i27 < 2) {
                int i28 = 0;
                i13 = 0;
                i14 = 0;
                int i29 = 0;
                f10 = 0.0f;
                while (i28 < size) {
                    m mVar = (m) this.f34292k.get(i28);
                    if (mVar.f34339b.M() != i11) {
                        i29++;
                        if (i28 > 0 && i28 >= i24) {
                            i13 += mVar.f34345h.f34308f;
                        }
                        g gVar = mVar.f34342e;
                        int i30 = gVar.f34309g;
                        boolean z12 = mVar.f34341d != e.b.MATCH_CONSTRAINT;
                        if (z12) {
                            int i31 = this.f34343f;
                            if (i31 == 0 && !mVar.f34339b.f34149e.f34342e.f34312j) {
                                return;
                            }
                            if (i31 == 1 && !mVar.f34339b.f34151f.f34342e.f34312j) {
                                return;
                            } else {
                                i21 = i30;
                            }
                        } else {
                            i21 = i30;
                            if (mVar.f34338a == 1 && i27 == 0) {
                                i22 = gVar.f34324m;
                                i14++;
                            } else if (gVar.f34312j) {
                                i22 = i21;
                            }
                            z12 = true;
                            if (z12) {
                                i14++;
                                float f12 = mVar.f34339b.f34174q0[this.f34343f];
                                if (f12 >= 0.0f) {
                                    f10 += f12;
                                }
                            } else {
                                i13 += i22;
                            }
                            if (i28 < i25 && i28 < i10) {
                                i13 += -mVar.f34346i.f34308f;
                            }
                        }
                        i22 = i21;
                        if (z12) {
                        }
                        if (i28 < i25) {
                            i13 += -mVar.f34346i.f34308f;
                        }
                    }
                    i28++;
                    i11 = 8;
                }
                if (i13 < i23 || i14 == 0) {
                    i12 = i29;
                    break;
                } else {
                    i27++;
                    i11 = 8;
                }
            }
            i12 = 0;
            i13 = 0;
            i14 = 0;
            f10 = 0.0f;
            int i32 = this.f34345h.f34309g;
            if (W0) {
                i32 = this.f34346i.f34309g;
            }
            if (i13 > i23) {
                int i33 = (int) (((i13 - i23) / 2.0f) + 0.5f);
                i32 = W0 ? i32 + i33 : i32 - i33;
            }
            if (i14 > 0) {
                float f13 = i23 - i13;
                int i34 = (int) ((f13 / i14) + 0.5f);
                int i35 = 0;
                int i36 = 0;
                while (i35 < size) {
                    m mVar2 = (m) this.f34292k.get(i35);
                    int i37 = i34;
                    int i38 = i13;
                    if (mVar2.f34339b.M() != 8 && mVar2.f34341d == e.b.MATCH_CONSTRAINT) {
                        g gVar2 = mVar2.f34342e;
                        if (!gVar2.f34312j) {
                            if (f10 > 0.0f) {
                                i18 = i32;
                                i19 = (int) (((mVar2.f34339b.f34174q0[this.f34343f] * f13) / f10) + 0.5f);
                            } else {
                                i18 = i32;
                                i19 = i37;
                            }
                            if (this.f34343f == 0) {
                                t.e eVar = mVar2.f34339b;
                                f11 = f13;
                                int i39 = eVar.f34171p;
                                z11 = W0;
                                i20 = i12;
                                max = Math.max(eVar.f34169o, mVar2.f34338a == 1 ? Math.min(i19, gVar2.f34324m) : i19);
                                if (i39 > 0) {
                                    max = Math.min(i39, max);
                                }
                            } else {
                                z11 = W0;
                                i20 = i12;
                                f11 = f13;
                                t.e eVar2 = mVar2.f34339b;
                                int i40 = eVar2.f34177s;
                                max = Math.max(eVar2.f34175r, mVar2.f34338a == 1 ? Math.min(i19, gVar2.f34324m) : i19);
                                if (i40 > 0) {
                                    max = Math.min(i40, max);
                                }
                            }
                            i35++;
                            i34 = i37;
                            i13 = i38;
                            i32 = i18;
                            f13 = f11;
                            W0 = z11;
                            i12 = i20;
                        }
                    }
                    z11 = W0;
                    i20 = i12;
                    i18 = i32;
                    f11 = f13;
                    i35++;
                    i34 = i37;
                    i13 = i38;
                    i32 = i18;
                    f13 = f11;
                    W0 = z11;
                    i12 = i20;
                }
                z10 = W0;
                i15 = i12;
                i16 = i32;
                int i41 = i13;
                if (i36 > 0) {
                    i14 -= i36;
                    i13 = 0;
                    for (int i42 = 0; i42 < size; i42++) {
                        m mVar3 = (m) this.f34292k.get(i42);
                        if (mVar3.f34339b.M() != 8) {
                            if (i42 > 0 && i42 >= i24) {
                                i13 += mVar3.f34345h.f34308f;
                            }
                            i13 += mVar3.f34342e.f34309g;
                            if (i42 < i25 && i42 < i10) {
                                i13 += -mVar3.f34346i.f34308f;
                            }
                        }
                    }
                } else {
                    i13 = i41;
                }
                i17 = 2;
                if (this.f34293l == 2 && i36 == 0) {
                    this.f34293l = 0;
                }
            } else {
                z10 = W0;
                i15 = i12;
                i16 = i32;
                i17 = 2;
            }
            if (i13 > i23) {
                this.f34293l = i17;
            }
            if (i15 > 0 && i14 == 0 && i24 == i10) {
                this.f34293l = i17;
            }
            int i43 = this.f34293l;
            int i44 = i15;
            if (i43 == 1) {
                int i45 = i44 > 1 ? (i23 - i13) / (i44 - 1) : i44 == 1 ? (i23 - i13) / 2 : 0;
                if (i14 > 0) {
                    i45 = 0;
                }
                int i46 = i16;
                for (int i47 = 0; i47 < size; i47++) {
                    m mVar4 = (m) this.f34292k.get(z10 ? size - (i47 + 1) : i47);
                    if (mVar4.f34339b.M() == 8) {
                        mVar4.f34345h.d(i46);
                        mVar4.f34346i.d(i46);
                    } else {
                        if (i47 > 0) {
                            i46 = z10 ? i46 - i45 : i46 + i45;
                        }
                        if (i47 > 0 && i47 >= i24) {
                            int i48 = mVar4.f34345h.f34308f;
                            i46 = z10 ? i46 - i48 : i46 + i48;
                        }
                        (z10 ? mVar4.f34346i : mVar4.f34345h).d(i46);
                        g gVar3 = mVar4.f34342e;
                        int i49 = gVar3.f34309g;
                        if (mVar4.f34341d == e.b.MATCH_CONSTRAINT && mVar4.f34338a == 1) {
                            i49 = gVar3.f34324m;
                        }
                        i46 = z10 ? i46 - i49 : i46 + i49;
                        (z10 ? mVar4.f34345h : mVar4.f34346i).d(i46);
                        mVar4.f34344g = true;
                        if (i47 < i25 && i47 < i10) {
                            int i50 = -mVar4.f34346i.f34308f;
                            i46 = z10 ? i46 - i50 : i46 + i50;
                        }
                    }
                }
                return;
            }
            if (i43 == 0) {
                int i51 = (i23 - i13) / (i44 + 1);
                if (i14 > 0) {
                    i51 = 0;
                }
                int i52 = i16;
                for (int i53 = 0; i53 < size; i53++) {
                    m mVar5 = (m) this.f34292k.get(z10 ? size - (i53 + 1) : i53);
                    if (mVar5.f34339b.M() == 8) {
                        mVar5.f34345h.d(i52);
                        mVar5.f34346i.d(i52);
                    } else {
                        int i54 = z10 ? i52 - i51 : i52 + i51;
                        if (i53 > 0 && i53 >= i24) {
                            int i55 = mVar5.f34345h.f34308f;
                            i54 = z10 ? i54 - i55 : i54 + i55;
                        }
                        (z10 ? mVar5.f34346i : mVar5.f34345h).d(i54);
                        g gVar4 = mVar5.f34342e;
                        int i56 = gVar4.f34309g;
                        if (mVar5.f34341d == e.b.MATCH_CONSTRAINT && mVar5.f34338a == 1) {
                            i56 = Math.min(i56, gVar4.f34324m);
                        }
                        i52 = z10 ? i54 - i56 : i54 + i56;
                        (z10 ? mVar5.f34345h : mVar5.f34346i).d(i52);
                        if (i53 < i25 && i53 < i10) {
                            int i57 = -mVar5.f34346i.f34308f;
                            i52 = z10 ? i52 - i57 : i52 + i57;
                        }
                    }
                }
                return;
            }
            if (i43 == 2) {
                float u10 = this.f34343f == 0 ? this.f34339b.u() : this.f34339b.I();
                if (z10) {
                    u10 = 1.0f - u10;
                }
                int i58 = (int) (((i23 - i13) * u10) + 0.5f);
                if (i58 < 0 || i14 > 0) {
                    i58 = 0;
                }
                int i59 = z10 ? i16 - i58 : i16 + i58;
                for (int i60 = 0; i60 < size; i60++) {
                    m mVar6 = (m) this.f34292k.get(z10 ? size - (i60 + 1) : i60);
                    if (mVar6.f34339b.M() == 8) {
                        mVar6.f34345h.d(i59);
                        mVar6.f34346i.d(i59);
                    } else {
                        if (i60 > 0 && i60 >= i24) {
                            int i61 = mVar6.f34345h.f34308f;
                            i59 = z10 ? i59 - i61 : i59 + i61;
                        }
                        (z10 ? mVar6.f34346i : mVar6.f34345h).d(i59);
                        g gVar5 = mVar6.f34342e;
                        int i62 = gVar5.f34309g;
                        if (mVar6.f34341d == e.b.MATCH_CONSTRAINT && mVar6.f34338a == 1) {
                            i62 = gVar5.f34324m;
                        }
                        i59 += i62;
                        (z10 ? mVar6.f34345h : mVar6.f34346i).d(i59);
                        if (i60 < i25 && i60 < i10) {
                            int i63 = -mVar6.f34346i.f34308f;
                            i59 = z10 ? i59 - i63 : i59 + i63;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        if (r1 != null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
    
        b(r5.f34346i, r1, -r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
    
        if (r1 != null) goto L30;
     */
    @Override // u.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void d() {
        f i10;
        int b10;
        Iterator it = this.f34292k.iterator();
        while (it.hasNext()) {
            ((m) it.next()).d();
        }
        int size = this.f34292k.size();
        if (size < 1) {
            return;
        }
        t.e eVar = ((m) this.f34292k.get(0)).f34339b;
        t.e eVar2 = ((m) this.f34292k.get(size - 1)).f34339b;
        if (this.f34343f == 0) {
            t.d dVar = eVar.B;
            t.d dVar2 = eVar2.D;
            f i11 = i(dVar, 0);
            int b11 = dVar.b();
            t.e r10 = r();
            if (r10 != null) {
                b11 = r10.B.b();
            }
            if (i11 != null) {
                b(this.f34345h, i11, b11);
            }
            i10 = i(dVar2, 0);
            b10 = dVar2.b();
            t.e s10 = s();
            if (s10 != null) {
                b10 = s10.D.b();
            }
        } else {
            t.d dVar3 = eVar.C;
            t.d dVar4 = eVar2.E;
            f i12 = i(dVar3, 1);
            int b12 = dVar3.b();
            t.e r11 = r();
            if (r11 != null) {
                b12 = r11.C.b();
            }
            if (i12 != null) {
                b(this.f34345h, i12, b12);
            }
            i10 = i(dVar4, 1);
            b10 = dVar4.b();
            t.e s11 = s();
            if (s11 != null) {
                b10 = s11.E.b();
            }
        }
        this.f34345h.f34303a = this;
        this.f34346i.f34303a = this;
    }

    @Override // u.m
    public void e() {
        for (int i10 = 0; i10 < this.f34292k.size(); i10++) {
            ((m) this.f34292k.get(i10)).e();
        }
    }

    @Override // u.m
    void f() {
        this.f34340c = null;
        Iterator it = this.f34292k.iterator();
        while (it.hasNext()) {
            ((m) it.next()).f();
        }
    }

    @Override // u.m
    public long j() {
        int size = this.f34292k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            j10 = j10 + r4.f34345h.f34308f + ((m) this.f34292k.get(i10)).j() + r4.f34346i.f34308f;
        }
        return j10;
    }

    @Override // u.m
    boolean m() {
        int size = this.f34292k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((m) this.f34292k.get(i10)).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ChainRun ");
        sb2.append(this.f34343f == 0 ? "horizontal : " : "vertical : ");
        String sb3 = sb2.toString();
        Iterator it = this.f34292k.iterator();
        while (it.hasNext()) {
            String str = sb3 + "<";
            sb3 = (str + ((m) it.next())) + "> ";
        }
        return sb3;
    }
}
