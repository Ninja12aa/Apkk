package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import n.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class b extends n {

    /* renamed from: k, reason: collision with root package name */
    ArrayList f2004k;

    /* renamed from: l, reason: collision with root package name */
    private int f2005l;

    public b(n.e eVar, int i6) {
        super(eVar);
        this.f2004k = new ArrayList();
        this.f2073f = i6;
        q();
    }

    private void q() {
        n.e eVar;
        int S;
        n.e eVar2 = this.f2069b;
        n.e L = eVar2.L(this.f2073f);
        while (true) {
            n.e eVar3 = L;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                L = eVar2.L(this.f2073f);
            }
        }
        this.f2069b = eVar;
        this.f2004k.add(eVar.N(this.f2073f));
        n.e J = eVar.J(this.f2073f);
        while (J != null) {
            this.f2004k.add(J.N(this.f2073f));
            J = J.J(this.f2073f);
        }
        ArrayList arrayList = this.f2004k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            n nVar = (n) obj;
            int i7 = this.f2073f;
            if (i7 == 0) {
                nVar.f2069b.f13772c = this;
            } else if (i7 == 1) {
                nVar.f2069b.f13774d = this;
            }
        }
        if (this.f2073f == 0 && ((n.f) this.f2069b.K()).P1() && this.f2004k.size() > 1) {
            ArrayList arrayList2 = this.f2004k;
            this.f2069b = ((n) arrayList2.get(arrayList2.size() - 1)).f2069b;
        }
        if (this.f2073f == 0) {
            S = this.f2069b.z();
        } else {
            S = this.f2069b.S();
        }
        this.f2005l = S;
    }

    private n.e r() {
        for (int i6 = 0; i6 < this.f2004k.size(); i6++) {
            n nVar = (n) this.f2004k.get(i6);
            if (nVar.f2069b.V() != 8) {
                return nVar.f2069b;
            }
        }
        return null;
    }

    private n.e s() {
        for (int size = this.f2004k.size() - 1; size >= 0; size--) {
            n nVar = (n) this.f2004k.get(size);
            if (nVar.f2069b.V() != 8) {
                return nVar.f2069b;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:290:0x03f6, code lost:
    
        r1 = r1 - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d4, code lost:
    
        if (r3.f2024j != false) goto L56;
     */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Dependency dependency) {
        int i6;
        int i7;
        boolean z6;
        float f6;
        float f7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f8;
        int i12;
        int i13;
        int i14;
        float f9;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z7;
        if (this.f2075h.f2024j && this.f2076i.f2024j) {
            n.e K = this.f2069b.K();
            boolean P1 = K instanceof n.f ? ((n.f) K).P1() : false;
            int i19 = this.f2076i.f2021g - this.f2075h.f2021g;
            int size = this.f2004k.size();
            int i20 = 0;
            while (true) {
                i6 = -1;
                i7 = 8;
                if (i20 >= size) {
                    i20 = -1;
                    break;
                } else if (((n) this.f2004k.get(i20)).f2069b.V() != 8) {
                    break;
                } else {
                    i20++;
                }
            }
            int i21 = size - 1;
            int i22 = i21;
            while (true) {
                if (i22 < 0) {
                    break;
                }
                if (((n) this.f2004k.get(i22)).f2069b.V() != 8) {
                    i6 = i22;
                    break;
                }
                i22--;
            }
            int i23 = 0;
            while (i23 < 2) {
                int i24 = 0;
                i9 = 0;
                i10 = 0;
                int i25 = 0;
                f7 = 0.0f;
                while (i24 < size) {
                    n nVar = (n) this.f2004k.get(i24);
                    if (nVar.f2069b.V() == i7) {
                        z7 = P1;
                    } else {
                        i25++;
                        if (i24 > 0 && i24 >= i20) {
                            i9 += nVar.f2075h.f2020f;
                        }
                        e eVar = nVar.f2072e;
                        int i26 = eVar.f2021g;
                        boolean z8 = nVar.f2071d != e.b.MATCH_CONSTRAINT;
                        if (z8) {
                            int i27 = this.f2073f;
                            if (i27 == 0 && !nVar.f2069b.f13776e.f2072e.f2024j) {
                                return;
                            }
                            if (i27 == 1 && !nVar.f2069b.f13778f.f2072e.f2024j) {
                                return;
                            } else {
                                z7 = P1;
                            }
                        } else {
                            z7 = P1;
                            if (nVar.f2068a == 1 && i23 == 0) {
                                i26 = eVar.f2036m;
                                i10++;
                            }
                            z8 = true;
                        }
                        if (z8) {
                            i9 += i26;
                        } else {
                            i10++;
                            float f10 = nVar.f2069b.D0[this.f2073f];
                            if (f10 >= 0.0f) {
                                f7 += f10;
                            }
                        }
                        if (i24 < i21 && i24 < i6) {
                            i9 += -nVar.f2076i.f2020f;
                        }
                    }
                    i24++;
                    P1 = z7;
                    i7 = 8;
                }
                z6 = P1;
                f6 = 0.0f;
                if (i9 < i19 || i10 == 0) {
                    i8 = i25;
                    break;
                } else {
                    i23++;
                    P1 = z6;
                    i7 = 8;
                }
            }
            z6 = P1;
            f6 = 0.0f;
            f7 = 0.0f;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            int i28 = this.f2075h.f2021g;
            if (z6) {
                i28 = this.f2076i.f2021g;
            }
            float f11 = 0.5f;
            if (i9 > i19) {
                i28 = z6 ? i28 + ((int) (((i9 - i19) / 2.0f) + 0.5f)) : i28 - ((int) (((i9 - i19) / 2.0f) + 0.5f));
            }
            if (i10 > 0) {
                float f12 = i19 - i9;
                int i29 = (int) ((f12 / i10) + 0.5f);
                int i30 = 0;
                int i31 = 0;
                while (i30 < size) {
                    n nVar2 = (n) this.f2004k.get(i30);
                    float f13 = f11;
                    int i32 = i28;
                    if (nVar2.f2069b.V() != 8 && nVar2.f2071d == e.b.MATCH_CONSTRAINT) {
                        e eVar2 = nVar2.f2072e;
                        if (!eVar2.f2024j) {
                            int i33 = f7 > f6 ? (int) (((nVar2.f2069b.D0[this.f2073f] * f12) / f7) + f13) : i29;
                            f9 = f12;
                            if (this.f2073f == 0) {
                                n.e eVar3 = nVar2.f2069b;
                                i15 = i29;
                                i16 = eVar3.A;
                                i17 = eVar3.f13818z;
                            } else {
                                i15 = i29;
                                n.e eVar4 = nVar2.f2069b;
                                i16 = eVar4.D;
                                i17 = eVar4.C;
                            }
                            i18 = i30;
                            int i34 = i31;
                            int max = Math.max(i17, nVar2.f2068a == 1 ? Math.min(i33, eVar2.f2036m) : i33);
                            if (i16 > 0) {
                                max = Math.min(i16, max);
                            }
                            if (max != i33) {
                                i31 = i34 + 1;
                                i33 = max;
                            } else {
                                i31 = i34;
                            }
                            nVar2.f2072e.d(i33);
                            i30 = i18 + 1;
                            f11 = f13;
                            i28 = i32;
                            f12 = f9;
                            i29 = i15;
                        }
                    }
                    f9 = f12;
                    i15 = i29;
                    i18 = i30;
                    i31 = i31;
                    i30 = i18 + 1;
                    f11 = f13;
                    i28 = i32;
                    f12 = f9;
                    i29 = i15;
                }
                i11 = i28;
                f8 = f11;
                int i35 = i31;
                if (i35 > 0) {
                    i10 -= i35;
                    i9 = 0;
                    for (int i36 = 0; i36 < size; i36++) {
                        n nVar3 = (n) this.f2004k.get(i36);
                        if (nVar3.f2069b.V() != 8) {
                            if (i36 > 0 && i36 >= i20) {
                                i9 += nVar3.f2075h.f2020f;
                            }
                            i9 += nVar3.f2072e.f2021g;
                            if (i36 < i21 && i36 < i6) {
                                i9 += -nVar3.f2076i.f2020f;
                            }
                        }
                    }
                }
                i13 = 2;
                if (this.f2005l == 2 && i35 == 0) {
                    i12 = 0;
                    this.f2005l = 0;
                } else {
                    i12 = 0;
                }
            } else {
                i11 = i28;
                f8 = 0.5f;
                i12 = 0;
                i13 = 2;
            }
            if (i9 > i19) {
                this.f2005l = i13;
            }
            if (i8 > 0 && i10 == 0 && i20 == i6) {
                this.f2005l = i13;
            }
            int i37 = this.f2005l;
            if (i37 == 1) {
                if (i8 > 1) {
                    i14 = (i19 - i9) / (i8 - 1);
                } else {
                    i14 = i8 == 1 ? (i19 - i9) / 2 : i12;
                }
                if (i10 > 0) {
                    i14 = i12;
                }
                int i38 = i11;
                while (i12 < size) {
                    n nVar4 = (n) this.f2004k.get(z6 ? size - (i12 + 1) : i12);
                    if (nVar4.f2069b.V() == 8) {
                        nVar4.f2075h.d(i38);
                        nVar4.f2076i.d(i38);
                    } else {
                        if (i12 > 0) {
                            i38 = z6 ? i38 - i14 : i38 + i14;
                        }
                        if (i12 > 0 && i12 >= i20) {
                            if (z6) {
                                i38 -= nVar4.f2075h.f2020f;
                            } else {
                                i38 += nVar4.f2075h.f2020f;
                            }
                        }
                        if (z6) {
                            nVar4.f2076i.d(i38);
                        } else {
                            nVar4.f2075h.d(i38);
                        }
                        e eVar5 = nVar4.f2072e;
                        int i39 = eVar5.f2021g;
                        if (nVar4.f2071d == e.b.MATCH_CONSTRAINT && nVar4.f2068a == 1) {
                            i39 = eVar5.f2036m;
                        }
                        i38 = z6 ? i38 - i39 : i38 + i39;
                        if (z6) {
                            nVar4.f2075h.d(i38);
                        } else {
                            nVar4.f2076i.d(i38);
                        }
                        nVar4.f2074g = true;
                        if (i12 < i21 && i12 < i6) {
                            if (z6) {
                                i38 -= -nVar4.f2076i.f2020f;
                            } else {
                                i38 += -nVar4.f2076i.f2020f;
                            }
                        }
                    }
                    i12++;
                }
                return;
            }
            if (i37 == 0) {
                int i40 = (i19 - i9) / (i8 + 1);
                if (i10 > 0) {
                    i40 = i12;
                }
                int i41 = i11;
                while (i12 < size) {
                    n nVar5 = (n) this.f2004k.get(z6 ? size - (i12 + 1) : i12);
                    if (nVar5.f2069b.V() == 8) {
                        nVar5.f2075h.d(i41);
                        nVar5.f2076i.d(i41);
                    } else {
                        int i42 = z6 ? i41 - i40 : i41 + i40;
                        if (i12 > 0 && i12 >= i20) {
                            if (z6) {
                                i42 -= nVar5.f2075h.f2020f;
                            } else {
                                i42 += nVar5.f2075h.f2020f;
                            }
                        }
                        if (z6) {
                            nVar5.f2076i.d(i42);
                        } else {
                            nVar5.f2075h.d(i42);
                        }
                        e eVar6 = nVar5.f2072e;
                        int i43 = eVar6.f2021g;
                        if (nVar5.f2071d == e.b.MATCH_CONSTRAINT && nVar5.f2068a == 1) {
                            i43 = Math.min(i43, eVar6.f2036m);
                        }
                        i41 = z6 ? i42 - i43 : i42 + i43;
                        if (z6) {
                            nVar5.f2075h.d(i41);
                        } else {
                            nVar5.f2076i.d(i41);
                        }
                        if (i12 < i21 && i12 < i6) {
                            if (z6) {
                                i41 -= -nVar5.f2076i.f2020f;
                            } else {
                                i41 += -nVar5.f2076i.f2020f;
                            }
                        }
                    }
                    i12++;
                }
                return;
            }
            if (i37 == 2) {
                float y6 = this.f2073f == 0 ? this.f2069b.y() : this.f2069b.R();
                if (z6) {
                    y6 = 1.0f - y6;
                }
                int i44 = (int) (((i19 - i9) * y6) + f8);
                if (i44 < 0 || i10 > 0) {
                    i44 = i12;
                }
                int i45 = z6 ? i11 - i44 : i11 + i44;
                while (i12 < size) {
                    n nVar6 = (n) this.f2004k.get(z6 ? size - (i12 + 1) : i12);
                    if (nVar6.f2069b.V() == 8) {
                        nVar6.f2075h.d(i45);
                        nVar6.f2076i.d(i45);
                    } else {
                        if (i12 > 0 && i12 >= i20) {
                            if (z6) {
                                i45 -= nVar6.f2075h.f2020f;
                            } else {
                                i45 += nVar6.f2075h.f2020f;
                            }
                        }
                        if (z6) {
                            nVar6.f2076i.d(i45);
                        } else {
                            nVar6.f2075h.d(i45);
                        }
                        e eVar7 = nVar6.f2072e;
                        int i46 = eVar7.f2021g;
                        if (nVar6.f2071d == e.b.MATCH_CONSTRAINT && nVar6.f2068a == 1) {
                            i46 = eVar7.f2036m;
                        }
                        i45 += i46;
                        if (z6) {
                            nVar6.f2075h.d(i45);
                        } else {
                            nVar6.f2076i.d(i45);
                        }
                        if (i12 < i21 && i12 < i6) {
                            if (z6) {
                                i45 -= -nVar6.f2076i.f2020f;
                            } else {
                                i45 += -nVar6.f2076i.f2020f;
                            }
                        }
                    }
                    i12++;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void d() {
        ArrayList arrayList = this.f2004k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((n) obj).d();
        }
        int size2 = this.f2004k.size();
        if (size2 < 1) {
            return;
        }
        n.e eVar = ((n) this.f2004k.get(0)).f2069b;
        n.e eVar2 = ((n) this.f2004k.get(size2 - 1)).f2069b;
        if (this.f2073f == 0) {
            n.d dVar = eVar.O;
            n.d dVar2 = eVar2.Q;
            d i7 = i(dVar, 0);
            int f6 = dVar.f();
            n.e r6 = r();
            if (r6 != null) {
                f6 = r6.O.f();
            }
            if (i7 != null) {
                b(this.f2075h, i7, f6);
            }
            d i8 = i(dVar2, 0);
            int f7 = dVar2.f();
            n.e s6 = s();
            if (s6 != null) {
                f7 = s6.Q.f();
            }
            if (i8 != null) {
                b(this.f2076i, i8, -f7);
            }
        } else {
            n.d dVar3 = eVar.P;
            n.d dVar4 = eVar2.R;
            d i9 = i(dVar3, 1);
            int f8 = dVar3.f();
            n.e r7 = r();
            if (r7 != null) {
                f8 = r7.P.f();
            }
            if (i9 != null) {
                b(this.f2075h, i9, f8);
            }
            d i10 = i(dVar4, 1);
            int f9 = dVar4.f();
            n.e s7 = s();
            if (s7 != null) {
                f9 = s7.R.f();
            }
            if (i10 != null) {
                b(this.f2076i, i10, -f9);
            }
        }
        this.f2075h.f2015a = this;
        this.f2076i.f2015a = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void e() {
        for (int i6 = 0; i6 < this.f2004k.size(); i6++) {
            ((n) this.f2004k.get(i6)).e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void f() {
        this.f2070c = null;
        ArrayList arrayList = this.f2004k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((n) obj).f();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public long j() {
        int size = this.f2004k.size();
        long j6 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            j6 = j6 + r4.f2075h.f2020f + ((n) this.f2004k.get(i6)).j() + r4.f2076i.f2020f;
        }
        return j6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public boolean m() {
        int size = this.f2004k.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (!((n) this.f2004k.get(i6)).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ChainRun ");
        if (this.f2073f == 0) {
            str = "horizontal : ";
        } else {
            str = "vertical : ";
        }
        sb.append(str);
        ArrayList arrayList = this.f2004k;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            sb.append("<");
            sb.append((n) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
