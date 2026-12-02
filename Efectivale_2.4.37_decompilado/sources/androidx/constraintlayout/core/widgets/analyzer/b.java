package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
                nVar.f2069b.f13775c = this;
            } else if (i7 == 1) {
                nVar.f2069b.f13777d = this;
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
        boolean z6;
        int i6;
        int i7;
        boolean z7;
        float f6;
        float f7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f8;
        int i12;
        int i13;
        float R;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        float f9;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z8;
        boolean z9;
        if (this.f2075h.f2024j && this.f2076i.f2024j) {
            n.e K = this.f2069b.K();
            if (K instanceof n.f) {
                z6 = ((n.f) K).P1();
            } else {
                z6 = false;
            }
            int i26 = this.f2076i.f2021g - this.f2075h.f2021g;
            int size = this.f2004k.size();
            int i27 = 0;
            while (true) {
                i6 = -1;
                i7 = 8;
                if (i27 < size) {
                    if (((n) this.f2004k.get(i27)).f2069b.V() != 8) {
                        break;
                    } else {
                        i27++;
                    }
                } else {
                    i27 = -1;
                    break;
                }
            }
            int i28 = size - 1;
            int i29 = i28;
            while (true) {
                if (i29 < 0) {
                    break;
                }
                if (((n) this.f2004k.get(i29)).f2069b.V() != 8) {
                    i6 = i29;
                    break;
                }
                i29--;
            }
            int i30 = 0;
            while (i30 < 2) {
                int i31 = 0;
                i9 = 0;
                i10 = 0;
                int i32 = 0;
                f7 = 0.0f;
                while (i31 < size) {
                    n nVar = (n) this.f2004k.get(i31);
                    if (nVar.f2069b.V() == i7) {
                        z9 = z6;
                    } else {
                        i32++;
                        if (i31 > 0 && i31 >= i27) {
                            i9 += nVar.f2075h.f2020f;
                        }
                        e eVar = nVar.f2072e;
                        int i33 = eVar.f2021g;
                        if (nVar.f2071d != e.b.MATCH_CONSTRAINT) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            int i34 = this.f2073f;
                            if (i34 != 0 || nVar.f2069b.f13779e.f2072e.f2024j) {
                                if (i34 != 1 || nVar.f2069b.f13781f.f2072e.f2024j) {
                                    z9 = z6;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else {
                            z9 = z6;
                            if (nVar.f2068a == 1 && i30 == 0) {
                                i33 = eVar.f2036m;
                                i10++;
                            }
                            z8 = true;
                        }
                        if (!z8) {
                            i10++;
                            float f10 = nVar.f2069b.D0[this.f2073f];
                            if (f10 >= 0.0f) {
                                f7 += f10;
                            }
                        } else {
                            i9 += i33;
                        }
                        if (i31 < i28 && i31 < i6) {
                            i9 += -nVar.f2076i.f2020f;
                        }
                    }
                    i31++;
                    z6 = z9;
                    i7 = 8;
                }
                z7 = z6;
                f6 = 0.0f;
                if (i9 >= i26 && i10 != 0) {
                    i30++;
                    z6 = z7;
                    i7 = 8;
                } else {
                    i8 = i32;
                    break;
                }
            }
            z7 = z6;
            f6 = 0.0f;
            f7 = 0.0f;
            i8 = 0;
            i9 = 0;
            i10 = 0;
            int i35 = this.f2075h.f2021g;
            if (z7) {
                i35 = this.f2076i.f2021g;
            }
            float f11 = 0.5f;
            if (i9 > i26) {
                if (z7) {
                    i35 += (int) (((i9 - i26) / 2.0f) + 0.5f);
                } else {
                    i35 -= (int) (((i9 - i26) / 2.0f) + 0.5f);
                }
            }
            if (i10 > 0) {
                float f12 = i26 - i9;
                int i36 = (int) ((f12 / i10) + 0.5f);
                int i37 = 0;
                int i38 = 0;
                while (i37 < size) {
                    n nVar2 = (n) this.f2004k.get(i37);
                    float f13 = f11;
                    int i39 = i35;
                    if (nVar2.f2069b.V() != 8 && nVar2.f2071d == e.b.MATCH_CONSTRAINT) {
                        e eVar2 = nVar2.f2072e;
                        if (!eVar2.f2024j) {
                            if (f7 > f6) {
                                i20 = (int) (((nVar2.f2069b.D0[this.f2073f] * f12) / f7) + f13);
                            } else {
                                i20 = i36;
                            }
                            f9 = f12;
                            if (this.f2073f == 0) {
                                n.e eVar3 = nVar2.f2069b;
                                i21 = i36;
                                i22 = eVar3.A;
                                i23 = eVar3.f13821z;
                            } else {
                                i21 = i36;
                                n.e eVar4 = nVar2.f2069b;
                                i22 = eVar4.D;
                                i23 = eVar4.C;
                            }
                            i24 = i37;
                            int i40 = i38;
                            if (nVar2.f2068a == 1) {
                                i25 = Math.min(i20, eVar2.f2036m);
                            } else {
                                i25 = i20;
                            }
                            int max = Math.max(i23, i25);
                            if (i22 > 0) {
                                max = Math.min(i22, max);
                            }
                            if (max != i20) {
                                i38 = i40 + 1;
                                i20 = max;
                            } else {
                                i38 = i40;
                            }
                            nVar2.f2072e.d(i20);
                            i37 = i24 + 1;
                            f11 = f13;
                            i35 = i39;
                            f12 = f9;
                            i36 = i21;
                        }
                    }
                    f9 = f12;
                    i21 = i36;
                    i24 = i37;
                    i38 = i38;
                    i37 = i24 + 1;
                    f11 = f13;
                    i35 = i39;
                    f12 = f9;
                    i36 = i21;
                }
                i11 = i35;
                f8 = f11;
                int i41 = i38;
                if (i41 > 0) {
                    i10 -= i41;
                    i9 = 0;
                    for (int i42 = 0; i42 < size; i42++) {
                        n nVar3 = (n) this.f2004k.get(i42);
                        if (nVar3.f2069b.V() != 8) {
                            if (i42 > 0 && i42 >= i27) {
                                i9 += nVar3.f2075h.f2020f;
                            }
                            i9 += nVar3.f2072e.f2021g;
                            if (i42 < i28 && i42 < i6) {
                                i9 += -nVar3.f2076i.f2020f;
                            }
                        }
                    }
                }
                i13 = 2;
                if (this.f2005l == 2 && i41 == 0) {
                    i12 = 0;
                    this.f2005l = 0;
                } else {
                    i12 = 0;
                }
            } else {
                i11 = i35;
                f8 = 0.5f;
                i12 = 0;
                i13 = 2;
            }
            if (i9 > i26) {
                this.f2005l = i13;
            }
            if (i8 > 0 && i10 == 0 && i27 == i6) {
                this.f2005l = i13;
            }
            int i43 = this.f2005l;
            if (i43 == 1) {
                if (i8 > 1) {
                    i18 = (i26 - i9) / (i8 - 1);
                } else if (i8 == 1) {
                    i18 = (i26 - i9) / 2;
                } else {
                    i18 = i12;
                }
                if (i10 > 0) {
                    i18 = i12;
                }
                int i44 = i11;
                while (i12 < size) {
                    if (z7) {
                        i19 = size - (i12 + 1);
                    } else {
                        i19 = i12;
                    }
                    n nVar4 = (n) this.f2004k.get(i19);
                    if (nVar4.f2069b.V() == 8) {
                        nVar4.f2075h.d(i44);
                        nVar4.f2076i.d(i44);
                    } else {
                        if (i12 > 0) {
                            if (z7) {
                                i44 -= i18;
                            } else {
                                i44 += i18;
                            }
                        }
                        if (i12 > 0 && i12 >= i27) {
                            if (z7) {
                                i44 -= nVar4.f2075h.f2020f;
                            } else {
                                i44 += nVar4.f2075h.f2020f;
                            }
                        }
                        if (z7) {
                            nVar4.f2076i.d(i44);
                        } else {
                            nVar4.f2075h.d(i44);
                        }
                        e eVar5 = nVar4.f2072e;
                        int i45 = eVar5.f2021g;
                        if (nVar4.f2071d == e.b.MATCH_CONSTRAINT && nVar4.f2068a == 1) {
                            i45 = eVar5.f2036m;
                        }
                        if (z7) {
                            i44 -= i45;
                        } else {
                            i44 += i45;
                        }
                        if (z7) {
                            nVar4.f2075h.d(i44);
                        } else {
                            nVar4.f2076i.d(i44);
                        }
                        nVar4.f2074g = true;
                        if (i12 < i28 && i12 < i6) {
                            if (z7) {
                                i44 -= -nVar4.f2076i.f2020f;
                            } else {
                                i44 += -nVar4.f2076i.f2020f;
                            }
                        }
                    }
                    i12++;
                }
                return;
            }
            if (i43 == 0) {
                int i46 = (i26 - i9) / (i8 + 1);
                if (i10 > 0) {
                    i46 = i12;
                }
                int i47 = i11;
                while (i12 < size) {
                    if (z7) {
                        i16 = size - (i12 + 1);
                    } else {
                        i16 = i12;
                    }
                    n nVar5 = (n) this.f2004k.get(i16);
                    if (nVar5.f2069b.V() == 8) {
                        nVar5.f2075h.d(i47);
                        nVar5.f2076i.d(i47);
                    } else {
                        if (z7) {
                            i17 = i47 - i46;
                        } else {
                            i17 = i47 + i46;
                        }
                        if (i12 > 0 && i12 >= i27) {
                            if (z7) {
                                i17 -= nVar5.f2075h.f2020f;
                            } else {
                                i17 += nVar5.f2075h.f2020f;
                            }
                        }
                        if (z7) {
                            nVar5.f2076i.d(i17);
                        } else {
                            nVar5.f2075h.d(i17);
                        }
                        e eVar6 = nVar5.f2072e;
                        int i48 = eVar6.f2021g;
                        if (nVar5.f2071d == e.b.MATCH_CONSTRAINT && nVar5.f2068a == 1) {
                            i48 = Math.min(i48, eVar6.f2036m);
                        }
                        if (z7) {
                            i47 = i17 - i48;
                        } else {
                            i47 = i17 + i48;
                        }
                        if (z7) {
                            nVar5.f2075h.d(i47);
                        } else {
                            nVar5.f2076i.d(i47);
                        }
                        if (i12 < i28 && i12 < i6) {
                            if (z7) {
                                i47 -= -nVar5.f2076i.f2020f;
                            } else {
                                i47 += -nVar5.f2076i.f2020f;
                            }
                        }
                    }
                    i12++;
                }
                return;
            }
            if (i43 == 2) {
                if (this.f2073f == 0) {
                    R = this.f2069b.y();
                } else {
                    R = this.f2069b.R();
                }
                if (z7) {
                    R = 1.0f - R;
                }
                int i49 = (int) (((i26 - i9) * R) + f8);
                if (i49 < 0 || i10 > 0) {
                    i49 = i12;
                }
                if (z7) {
                    i14 = i11 - i49;
                } else {
                    i14 = i11 + i49;
                }
                while (i12 < size) {
                    if (z7) {
                        i15 = size - (i12 + 1);
                    } else {
                        i15 = i12;
                    }
                    n nVar6 = (n) this.f2004k.get(i15);
                    if (nVar6.f2069b.V() == 8) {
                        nVar6.f2075h.d(i14);
                        nVar6.f2076i.d(i14);
                    } else {
                        if (i12 > 0 && i12 >= i27) {
                            if (z7) {
                                i14 -= nVar6.f2075h.f2020f;
                            } else {
                                i14 += nVar6.f2075h.f2020f;
                            }
                        }
                        if (z7) {
                            nVar6.f2076i.d(i14);
                        } else {
                            nVar6.f2075h.d(i14);
                        }
                        e eVar7 = nVar6.f2072e;
                        int i50 = eVar7.f2021g;
                        if (nVar6.f2071d == e.b.MATCH_CONSTRAINT && nVar6.f2068a == 1) {
                            i50 = eVar7.f2036m;
                        }
                        i14 += i50;
                        if (z7) {
                            nVar6.f2075h.d(i14);
                        } else {
                            nVar6.f2076i.d(i14);
                        }
                        if (i12 < i28 && i12 < i6) {
                            if (z7) {
                                i14 -= -nVar6.f2076i.f2020f;
                            } else {
                                i14 += -nVar6.f2076i.f2020f;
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
