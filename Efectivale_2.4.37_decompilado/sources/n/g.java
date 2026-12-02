package n;

import androidx.constraintlayout.core.LinearSystem;
import java.util.ArrayList;
import java.util.Arrays;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g extends k {

    /* renamed from: x1, reason: collision with root package name */
    private e[] f13869x1;

    /* renamed from: a1, reason: collision with root package name */
    private int f13846a1 = -1;

    /* renamed from: b1, reason: collision with root package name */
    private int f13847b1 = -1;

    /* renamed from: c1, reason: collision with root package name */
    private int f13848c1 = -1;

    /* renamed from: d1, reason: collision with root package name */
    private int f13849d1 = -1;

    /* renamed from: e1, reason: collision with root package name */
    private int f13850e1 = -1;

    /* renamed from: f1, reason: collision with root package name */
    private int f13851f1 = -1;

    /* renamed from: g1, reason: collision with root package name */
    private float f13852g1 = 0.5f;

    /* renamed from: h1, reason: collision with root package name */
    private float f13853h1 = 0.5f;

    /* renamed from: i1, reason: collision with root package name */
    private float f13854i1 = 0.5f;

    /* renamed from: j1, reason: collision with root package name */
    private float f13855j1 = 0.5f;

    /* renamed from: k1, reason: collision with root package name */
    private float f13856k1 = 0.5f;

    /* renamed from: l1, reason: collision with root package name */
    private float f13857l1 = 0.5f;

    /* renamed from: m1, reason: collision with root package name */
    private int f13858m1 = 0;

    /* renamed from: n1, reason: collision with root package name */
    private int f13859n1 = 0;

    /* renamed from: o1, reason: collision with root package name */
    private int f13860o1 = 2;

    /* renamed from: p1, reason: collision with root package name */
    private int f13861p1 = 2;

    /* renamed from: q1, reason: collision with root package name */
    private int f13862q1 = 0;

    /* renamed from: r1, reason: collision with root package name */
    private int f13863r1 = -1;

    /* renamed from: s1, reason: collision with root package name */
    private int f13864s1 = 0;

    /* renamed from: t1, reason: collision with root package name */
    private ArrayList f13865t1 = new ArrayList();

    /* renamed from: u1, reason: collision with root package name */
    private e[] f13866u1 = null;

    /* renamed from: v1, reason: collision with root package name */
    private e[] f13867v1 = null;

    /* renamed from: w1, reason: collision with root package name */
    private int[] f13868w1 = null;

    /* renamed from: y1, reason: collision with root package name */
    private int f13870y1 = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        private int f13871a;

        /* renamed from: d, reason: collision with root package name */
        private d f13874d;

        /* renamed from: e, reason: collision with root package name */
        private d f13875e;

        /* renamed from: f, reason: collision with root package name */
        private d f13876f;

        /* renamed from: g, reason: collision with root package name */
        private d f13877g;

        /* renamed from: h, reason: collision with root package name */
        private int f13878h;

        /* renamed from: i, reason: collision with root package name */
        private int f13879i;

        /* renamed from: j, reason: collision with root package name */
        private int f13880j;

        /* renamed from: k, reason: collision with root package name */
        private int f13881k;

        /* renamed from: q, reason: collision with root package name */
        private int f13887q;

        /* renamed from: b, reason: collision with root package name */
        private e f13872b = null;

        /* renamed from: c, reason: collision with root package name */
        int f13873c = 0;

        /* renamed from: l, reason: collision with root package name */
        private int f13882l = 0;

        /* renamed from: m, reason: collision with root package name */
        private int f13883m = 0;

        /* renamed from: n, reason: collision with root package name */
        private int f13884n = 0;

        /* renamed from: o, reason: collision with root package name */
        private int f13885o = 0;

        /* renamed from: p, reason: collision with root package name */
        private int f13886p = 0;

        public a(int i6, d dVar, d dVar2, d dVar3, d dVar4, int i7) {
            this.f13878h = 0;
            this.f13879i = 0;
            this.f13880j = 0;
            this.f13881k = 0;
            this.f13887q = 0;
            this.f13871a = i6;
            this.f13874d = dVar;
            this.f13875e = dVar2;
            this.f13876f = dVar3;
            this.f13877g = dVar4;
            this.f13878h = g.this.z1();
            this.f13879i = g.this.B1();
            this.f13880j = g.this.A1();
            this.f13881k = g.this.y1();
            this.f13887q = i7;
        }

        private void h() {
            this.f13882l = 0;
            this.f13883m = 0;
            this.f13872b = null;
            this.f13873c = 0;
            int i6 = this.f13885o;
            for (int i7 = 0; i7 < i6 && this.f13884n + i7 < g.this.f13870y1; i7++) {
                e eVar = g.this.f13869x1[this.f13884n + i7];
                if (this.f13871a != 0) {
                    int l22 = g.this.l2(eVar, this.f13887q);
                    int k22 = g.this.k2(eVar, this.f13887q);
                    int i8 = g.this.f13859n1;
                    if (eVar.V() == 8) {
                        i8 = 0;
                    }
                    this.f13883m += k22 + i8;
                    if (this.f13872b == null || this.f13873c < l22) {
                        this.f13872b = eVar;
                        this.f13873c = l22;
                        this.f13882l = l22;
                    }
                } else {
                    int W = eVar.W();
                    int i9 = g.this.f13858m1;
                    if (eVar.V() == 8) {
                        i9 = 0;
                    }
                    this.f13882l += W + i9;
                    int k23 = g.this.k2(eVar, this.f13887q);
                    if (this.f13872b == null || this.f13873c < k23) {
                        this.f13872b = eVar;
                        this.f13873c = k23;
                        this.f13883m = k23;
                    }
                }
            }
        }

        public void b(e eVar) {
            int i6 = 0;
            if (this.f13871a == 0) {
                int l22 = g.this.l2(eVar, this.f13887q);
                if (eVar.A() == e.b.MATCH_CONSTRAINT) {
                    this.f13886p++;
                    l22 = 0;
                }
                int i7 = g.this.f13858m1;
                if (eVar.V() != 8) {
                    i6 = i7;
                }
                this.f13882l += l22 + i6;
                int k22 = g.this.k2(eVar, this.f13887q);
                if (this.f13872b == null || this.f13873c < k22) {
                    this.f13872b = eVar;
                    this.f13873c = k22;
                    this.f13883m = k22;
                }
            } else {
                int l23 = g.this.l2(eVar, this.f13887q);
                int k23 = g.this.k2(eVar, this.f13887q);
                if (eVar.T() == e.b.MATCH_CONSTRAINT) {
                    this.f13886p++;
                    k23 = 0;
                }
                int i8 = g.this.f13859n1;
                if (eVar.V() != 8) {
                    i6 = i8;
                }
                this.f13883m += k23 + i6;
                if (this.f13872b == null || this.f13873c < l23) {
                    this.f13872b = eVar;
                    this.f13873c = l23;
                    this.f13882l = l23;
                }
            }
            this.f13885o++;
        }

        public void c() {
            this.f13873c = 0;
            this.f13872b = null;
            this.f13882l = 0;
            this.f13883m = 0;
            this.f13884n = 0;
            this.f13885o = 0;
            this.f13886p = 0;
        }

        public void d(boolean z6, int i6, boolean z7) {
            boolean z8;
            e eVar;
            int i7;
            int i8;
            char c7;
            float f6;
            float f7;
            int i9;
            int i10;
            int i11 = this.f13885o;
            for (int i12 = 0; i12 < i11 && this.f13884n + i12 < g.this.f13870y1; i12++) {
                e eVar2 = g.this.f13869x1[this.f13884n + i12];
                if (eVar2 != null) {
                    eVar2.u0();
                }
            }
            if (i11 != 0 && this.f13872b != null) {
                if (z7 && i6 == 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                int i13 = -1;
                int i14 = -1;
                for (int i15 = 0; i15 < i11; i15++) {
                    if (z6) {
                        i10 = (i11 - 1) - i15;
                    } else {
                        i10 = i15;
                    }
                    if (this.f13884n + i10 >= g.this.f13870y1) {
                        break;
                    }
                    e eVar3 = g.this.f13869x1[this.f13884n + i10];
                    if (eVar3 != null && eVar3.V() == 0) {
                        if (i13 == -1) {
                            i13 = i15;
                        }
                        i14 = i15;
                    }
                }
                e eVar4 = null;
                if (this.f13871a == 0) {
                    e eVar5 = this.f13872b;
                    eVar5.e1(g.this.f13847b1);
                    int i16 = this.f13879i;
                    if (i6 > 0) {
                        i16 += g.this.f13859n1;
                    }
                    eVar5.P.a(this.f13875e, i16);
                    if (z7) {
                        eVar5.R.a(this.f13877g, this.f13881k);
                    }
                    if (i6 > 0) {
                        this.f13875e.f13754d.R.a(eVar5.P, 0);
                    }
                    char c8 = 3;
                    if (g.this.f13861p1 == 3 && !eVar5.Z()) {
                        for (int i17 = 0; i17 < i11; i17++) {
                            if (z6) {
                                i9 = (i11 - 1) - i17;
                            } else {
                                i9 = i17;
                            }
                            if (this.f13884n + i9 >= g.this.f13870y1) {
                                break;
                            }
                            eVar = g.this.f13869x1[this.f13884n + i9];
                            if (eVar.Z()) {
                                break;
                            }
                        }
                    }
                    eVar = eVar5;
                    int i18 = 0;
                    while (i18 < i11) {
                        if (z6) {
                            i7 = (i11 - 1) - i18;
                        } else {
                            i7 = i18;
                        }
                        if (this.f13884n + i7 < g.this.f13870y1) {
                            e eVar6 = g.this.f13869x1[this.f13884n + i7];
                            if (eVar6 == null) {
                                eVar6 = eVar4;
                                c7 = c8;
                            } else {
                                if (i18 == 0) {
                                    i8 = 1;
                                    eVar6.k(eVar6.O, this.f13874d, this.f13878h);
                                } else {
                                    i8 = 1;
                                }
                                if (i7 == 0) {
                                    int i19 = g.this.f13846a1;
                                    float f8 = g.this.f13852g1;
                                    if (z6) {
                                        f8 = 1.0f - f8;
                                    }
                                    if (this.f13884n == 0 && g.this.f13848c1 != -1) {
                                        i19 = g.this.f13848c1;
                                        if (z6) {
                                            f7 = g.this.f13854i1;
                                            f6 = 1.0f - f7;
                                            f8 = f6;
                                        } else {
                                            f6 = g.this.f13854i1;
                                            f8 = f6;
                                        }
                                    } else if (z7 && g.this.f13850e1 != -1) {
                                        i19 = g.this.f13850e1;
                                        if (z6) {
                                            f7 = g.this.f13856k1;
                                            f6 = 1.0f - f7;
                                            f8 = f6;
                                        } else {
                                            f6 = g.this.f13856k1;
                                            f8 = f6;
                                        }
                                    }
                                    eVar6.N0(i19);
                                    eVar6.M0(f8);
                                }
                                if (i18 == i11 - 1) {
                                    eVar6.k(eVar6.Q, this.f13876f, this.f13880j);
                                }
                                if (eVar4 != null) {
                                    eVar6.O.a(eVar4.Q, g.this.f13858m1);
                                    if (i18 == i13) {
                                        eVar6.O.u(this.f13878h);
                                    }
                                    eVar4.Q.a(eVar6.O, 0);
                                    if (i18 == i14 + 1) {
                                        eVar4.Q.u(this.f13880j);
                                    }
                                }
                                if (eVar6 != eVar5) {
                                    c7 = 3;
                                    if (g.this.f13861p1 != 3 || !eVar.Z() || eVar6 == eVar || !eVar6.Z()) {
                                        int i20 = g.this.f13861p1;
                                        if (i20 != 0) {
                                            if (i20 != i8) {
                                                if (z8) {
                                                    eVar6.P.a(this.f13875e, this.f13879i);
                                                    eVar6.R.a(this.f13877g, this.f13881k);
                                                } else {
                                                    eVar6.P.a(eVar5.P, 0);
                                                    eVar6.R.a(eVar5.R, 0);
                                                }
                                            } else {
                                                eVar6.R.a(eVar5.R, 0);
                                            }
                                        } else {
                                            eVar6.P.a(eVar5.P, 0);
                                        }
                                    } else {
                                        eVar6.S.a(eVar.S, 0);
                                    }
                                } else {
                                    c7 = 3;
                                }
                            }
                            i18++;
                            c8 = c7;
                            eVar4 = eVar6;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                e eVar7 = this.f13872b;
                eVar7.N0(g.this.f13846a1);
                int i21 = this.f13878h;
                if (i6 > 0) {
                    i21 += g.this.f13858m1;
                }
                if (z6) {
                    eVar7.Q.a(this.f13876f, i21);
                    if (z7) {
                        eVar7.O.a(this.f13874d, this.f13880j);
                    }
                    if (i6 > 0) {
                        this.f13876f.f13754d.O.a(eVar7.Q, 0);
                    }
                } else {
                    eVar7.O.a(this.f13874d, i21);
                    if (z7) {
                        eVar7.Q.a(this.f13876f, this.f13880j);
                    }
                    if (i6 > 0) {
                        this.f13874d.f13754d.Q.a(eVar7.O, 0);
                    }
                }
                for (int i22 = 0; i22 < i11 && this.f13884n + i22 < g.this.f13870y1; i22++) {
                    e eVar8 = g.this.f13869x1[this.f13884n + i22];
                    if (eVar8 != null) {
                        if (i22 == 0) {
                            eVar8.k(eVar8.P, this.f13875e, this.f13879i);
                            int i23 = g.this.f13847b1;
                            float f9 = g.this.f13853h1;
                            if (this.f13884n == 0 && g.this.f13849d1 != -1) {
                                i23 = g.this.f13849d1;
                                f9 = g.this.f13855j1;
                            } else if (z7 && g.this.f13851f1 != -1) {
                                i23 = g.this.f13851f1;
                                f9 = g.this.f13857l1;
                            }
                            eVar8.e1(i23);
                            eVar8.d1(f9);
                        }
                        if (i22 == i11 - 1) {
                            eVar8.k(eVar8.R, this.f13877g, this.f13881k);
                        }
                        if (eVar4 != null) {
                            eVar8.P.a(eVar4.R, g.this.f13859n1);
                            if (i22 == i13) {
                                eVar8.P.u(this.f13879i);
                            }
                            eVar4.R.a(eVar8.P, 0);
                            if (i22 == i14 + 1) {
                                eVar4.R.u(this.f13881k);
                            }
                        }
                        if (eVar8 != eVar7) {
                            if (z6) {
                                int i24 = g.this.f13860o1;
                                if (i24 != 0) {
                                    if (i24 != 1) {
                                        if (i24 == 2) {
                                            eVar8.O.a(eVar7.O, 0);
                                            eVar8.Q.a(eVar7.Q, 0);
                                        }
                                    } else {
                                        eVar8.O.a(eVar7.O, 0);
                                    }
                                } else {
                                    eVar8.Q.a(eVar7.Q, 0);
                                }
                            } else {
                                int i25 = g.this.f13860o1;
                                if (i25 != 0) {
                                    if (i25 != 1) {
                                        if (i25 == 2) {
                                            if (z8) {
                                                eVar8.O.a(this.f13874d, this.f13878h);
                                                eVar8.Q.a(this.f13876f, this.f13880j);
                                            } else {
                                                eVar8.O.a(eVar7.O, 0);
                                                eVar8.Q.a(eVar7.Q, 0);
                                            }
                                        }
                                    } else {
                                        eVar8.Q.a(eVar7.Q, 0);
                                    }
                                } else {
                                    eVar8.O.a(eVar7.O, 0);
                                }
                                eVar4 = eVar8;
                            }
                        }
                        eVar4 = eVar8;
                    }
                }
            }
        }

        public int e() {
            if (this.f13871a == 1) {
                return this.f13883m - g.this.f13859n1;
            }
            return this.f13883m;
        }

        public int f() {
            if (this.f13871a == 0) {
                return this.f13882l - g.this.f13858m1;
            }
            return this.f13882l;
        }

        public void g(int i6) {
            int i7 = this.f13886p;
            if (i7 == 0) {
                return;
            }
            int i8 = this.f13885o;
            int i9 = i6 / i7;
            for (int i10 = 0; i10 < i8 && this.f13884n + i10 < g.this.f13870y1; i10++) {
                e eVar = g.this.f13869x1[this.f13884n + i10];
                if (this.f13871a == 0) {
                    if (eVar != null && eVar.A() == e.b.MATCH_CONSTRAINT && eVar.f13815w == 0) {
                        g.this.D1(eVar, e.b.FIXED, i9, eVar.T(), eVar.x());
                    }
                } else if (eVar != null && eVar.T() == e.b.MATCH_CONSTRAINT && eVar.f13817x == 0) {
                    int i11 = i9;
                    g.this.D1(eVar, eVar.A(), eVar.W(), e.b.FIXED, i11);
                    i9 = i11;
                }
            }
            h();
        }

        public void i(int i6) {
            this.f13884n = i6;
        }

        public void j(int i6, d dVar, d dVar2, d dVar3, d dVar4, int i7, int i8, int i9, int i10, int i11) {
            this.f13871a = i6;
            this.f13874d = dVar;
            this.f13875e = dVar2;
            this.f13876f = dVar3;
            this.f13877g = dVar4;
            this.f13878h = i7;
            this.f13879i = i8;
            this.f13880j = i9;
            this.f13881k = i10;
            this.f13887q = i11;
        }
    }

    private void j2(boolean z6) {
        e eVar;
        float f6;
        int i6;
        if (this.f13868w1 != null && this.f13867v1 != null && this.f13866u1 != null) {
            for (int i7 = 0; i7 < this.f13870y1; i7++) {
                this.f13869x1[i7].u0();
            }
            int[] iArr = this.f13868w1;
            int i8 = iArr[0];
            int i9 = iArr[1];
            float f7 = this.f13852g1;
            e eVar2 = null;
            int i10 = 0;
            while (i10 < i8) {
                if (z6) {
                    i6 = (i8 - i10) - 1;
                    f6 = 1.0f - this.f13852g1;
                } else {
                    f6 = f7;
                    i6 = i10;
                }
                e eVar3 = this.f13867v1[i6];
                if (eVar3 != null && eVar3.V() != 8) {
                    if (i10 == 0) {
                        eVar3.k(eVar3.O, this.O, z1());
                        eVar3.N0(this.f13846a1);
                        eVar3.M0(f6);
                    }
                    if (i10 == i8 - 1) {
                        eVar3.k(eVar3.Q, this.Q, A1());
                    }
                    if (i10 > 0 && eVar2 != null) {
                        eVar3.k(eVar3.O, eVar2.Q, this.f13858m1);
                        eVar2.k(eVar2.Q, eVar3.O, 0);
                    }
                    eVar2 = eVar3;
                }
                i10++;
                f7 = f6;
            }
            for (int i11 = 0; i11 < i9; i11++) {
                e eVar4 = this.f13866u1[i11];
                if (eVar4 != null && eVar4.V() != 8) {
                    if (i11 == 0) {
                        eVar4.k(eVar4.P, this.P, B1());
                        eVar4.e1(this.f13847b1);
                        eVar4.d1(this.f13853h1);
                    }
                    if (i11 == i9 - 1) {
                        eVar4.k(eVar4.R, this.R, y1());
                    }
                    if (i11 > 0 && eVar2 != null) {
                        eVar4.k(eVar4.P, eVar2.R, this.f13859n1);
                        eVar2.k(eVar2.R, eVar4.P, 0);
                    }
                    eVar2 = eVar4;
                }
            }
            for (int i12 = 0; i12 < i8; i12++) {
                for (int i13 = 0; i13 < i9; i13++) {
                    int i14 = (i13 * i8) + i12;
                    if (this.f13864s1 == 1) {
                        i14 = (i12 * i9) + i13;
                    }
                    e[] eVarArr = this.f13869x1;
                    if (i14 < eVarArr.length && (eVar = eVarArr[i14]) != null && eVar.V() != 8) {
                        e eVar5 = this.f13867v1[i12];
                        e eVar6 = this.f13866u1[i13];
                        if (eVar != eVar5) {
                            eVar.k(eVar.O, eVar5.O, 0);
                            eVar.k(eVar.Q, eVar5.Q, 0);
                        }
                        if (eVar != eVar6) {
                            eVar.k(eVar.P, eVar6.P, 0);
                            eVar.k(eVar.R, eVar6.R, 0);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int k2(e eVar, int i6) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.T() == e.b.MATCH_CONSTRAINT) {
            int i7 = eVar.f13817x;
            if (i7 == 0) {
                return 0;
            }
            if (i7 == 2) {
                int i8 = (int) (eVar.E * i6);
                if (i8 != eVar.x()) {
                    eVar.Y0(true);
                    D1(eVar, eVar.A(), eVar.W(), e.b.FIXED, i8);
                }
                return i8;
            }
            eVar2 = eVar;
            if (i7 == 1) {
                return eVar2.x();
            }
            if (i7 == 3) {
                return (int) ((eVar2.W() * eVar2.f13778d0) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int l2(e eVar, int i6) {
        e eVar2;
        if (eVar == null) {
            return 0;
        }
        if (eVar.A() == e.b.MATCH_CONSTRAINT) {
            int i7 = eVar.f13815w;
            if (i7 == 0) {
                return 0;
            }
            if (i7 == 2) {
                int i8 = (int) (eVar.B * i6);
                if (i8 != eVar.W()) {
                    eVar.Y0(true);
                    D1(eVar, e.b.FIXED, i8, eVar.T(), eVar.x());
                }
                return i8;
            }
            eVar2 = eVar;
            if (i7 == 1) {
                return eVar2.W();
            }
            if (i7 == 3) {
                return (int) ((eVar2.x() * eVar2.f13778d0) + 0.5f);
            }
        } else {
            eVar2 = eVar;
        }
        return eVar2.W();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x010d -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x010f -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0115 -> B:22:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0117 -> B:22:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m2(e[] eVarArr, int i6, int i7, int i8, int[] iArr) {
        int i9;
        int i10;
        boolean z6;
        e eVar;
        if (i7 == 0) {
            int i11 = this.f13863r1;
            if (i11 <= 0) {
                i11 = 0;
                int i12 = 0;
                for (int i13 = 0; i13 < i6; i13++) {
                    if (i13 > 0) {
                        i12 += this.f13858m1;
                    }
                    e eVar2 = eVarArr[i13];
                    if (eVar2 != null) {
                        i12 += l2(eVar2, i8);
                        if (i12 > i8) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
            }
            i10 = i11;
            i9 = 0;
        } else {
            i9 = this.f13863r1;
            if (i9 <= 0) {
                i9 = 0;
                int i14 = 0;
                for (int i15 = 0; i15 < i6; i15++) {
                    if (i15 > 0) {
                        i14 += this.f13859n1;
                    }
                    e eVar3 = eVarArr[i15];
                    if (eVar3 != null) {
                        i14 += k2(eVar3, i8);
                        if (i14 > i8) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                }
            }
            i10 = 0;
        }
        if (this.f13868w1 == null) {
            this.f13868w1 = new int[2];
        }
        if ((i9 != 0 || i7 != 1) && (i10 != 0 || i7 != 0)) {
            z6 = false;
            while (!z6) {
                if (i7 == 0) {
                    i9 = (int) Math.ceil(i6 / i10);
                } else {
                    i10 = (int) Math.ceil(i6 / i9);
                }
                e[] eVarArr2 = this.f13867v1;
                if (eVarArr2 != null && eVarArr2.length >= i10) {
                    Arrays.fill(eVarArr2, (Object) null);
                } else {
                    this.f13867v1 = new e[i10];
                }
                e[] eVarArr3 = this.f13866u1;
                if (eVarArr3 != null && eVarArr3.length >= i9) {
                    Arrays.fill(eVarArr3, (Object) null);
                } else {
                    this.f13866u1 = new e[i9];
                }
                for (int i16 = 0; i16 < i10; i16++) {
                    for (int i17 = 0; i17 < i9; i17++) {
                        int i18 = (i17 * i10) + i16;
                        if (i7 == 1) {
                            i18 = (i16 * i9) + i17;
                        }
                        if (i18 < eVarArr.length && (eVar = eVarArr[i18]) != null) {
                            int l22 = l2(eVar, i8);
                            e eVar4 = this.f13867v1[i16];
                            if (eVar4 == null || eVar4.W() < l22) {
                                this.f13867v1[i16] = eVar;
                            }
                            int k22 = k2(eVar, i8);
                            e eVar5 = this.f13866u1[i17];
                            if (eVar5 == null || eVar5.x() < k22) {
                                this.f13866u1[i17] = eVar;
                            }
                        }
                    }
                }
                int i19 = 0;
                for (int i20 = 0; i20 < i10; i20++) {
                    e eVar6 = this.f13867v1[i20];
                    if (eVar6 != null) {
                        if (i20 > 0) {
                            i19 += this.f13858m1;
                        }
                        i19 += l2(eVar6, i8);
                    }
                }
                int i21 = 0;
                for (int i22 = 0; i22 < i9; i22++) {
                    e eVar7 = this.f13866u1[i22];
                    if (eVar7 != null) {
                        if (i22 > 0) {
                            i21 += this.f13859n1;
                        }
                        i21 += k2(eVar7, i8);
                    }
                }
                iArr[0] = i19;
                iArr[1] = i21;
                if (i7 == 0) {
                    if (i19 > i8 && i10 > 1) {
                        i10--;
                    }
                } else if (i21 > i8 && i9 > 1) {
                    i9--;
                }
                while (!z6) {
                }
            }
            int[] iArr2 = this.f13868w1;
            iArr2[0] = i10;
            iArr2[1] = i9;
        }
        z6 = true;
        while (!z6) {
        }
        int[] iArr22 = this.f13868w1;
        iArr22[0] = i10;
        iArr22[1] = i9;
    }

    private void n2(e[] eVarArr, int i6, int i7, int i8, int[] iArr) {
        int i9;
        boolean z6;
        g gVar;
        int i10;
        boolean z7;
        d dVar;
        boolean z8;
        int i11;
        g gVar2 = this;
        if (i6 == 0) {
            return;
        }
        gVar2.f13865t1.clear();
        int i12 = i8;
        a aVar = new a(i7, gVar2.O, gVar2.P, gVar2.Q, gVar2.R, i12);
        gVar2.f13865t1.add(aVar);
        if (i7 == 0) {
            i9 = 0;
            int i13 = 0;
            int i14 = 0;
            while (i14 < i6) {
                e eVar = eVarArr[i14];
                int l22 = gVar2.l2(eVar, i12);
                if (eVar.A() == e.b.MATCH_CONSTRAINT) {
                    i9++;
                }
                int i15 = i9;
                if ((i13 == i12 || gVar2.f13858m1 + i13 + l22 > i12) && aVar.f13872b != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (!z8 && i14 > 0 && (i11 = gVar2.f13863r1) > 0 && i14 % i11 == 0) {
                    z8 = true;
                }
                if (z8) {
                    aVar = new a(i7, gVar2.O, gVar2.P, gVar2.Q, gVar2.R, i12);
                    aVar.i(i14);
                    gVar2.f13865t1.add(aVar);
                } else if (i14 > 0) {
                    i13 += gVar2.f13858m1 + l22;
                    aVar.b(eVar);
                    i14++;
                    i9 = i15;
                }
                i13 = l22;
                aVar.b(eVar);
                i14++;
                i9 = i15;
            }
        } else {
            i9 = 0;
            int i16 = 0;
            int i17 = 0;
            while (i17 < i6) {
                e eVar2 = eVarArr[i17];
                int k22 = gVar2.k2(eVar2, i12);
                if (eVar2.T() == e.b.MATCH_CONSTRAINT) {
                    i9++;
                }
                int i18 = i9;
                if ((i16 == i12 || gVar2.f13859n1 + i16 + k22 > i12) && aVar.f13872b != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6 && i17 > 0 && (i10 = gVar2.f13863r1) > 0 && i17 % i10 == 0) {
                    z6 = true;
                }
                if (z6) {
                    aVar = new a(i7, gVar2.O, gVar2.P, gVar2.Q, gVar2.R, i12);
                    gVar = gVar2;
                    aVar.i(i17);
                    gVar.f13865t1.add(aVar);
                } else {
                    gVar = gVar2;
                    if (i17 > 0) {
                        i16 += gVar.f13859n1 + k22;
                        aVar.b(eVar2);
                        i17++;
                        i12 = i8;
                        i9 = i18;
                        gVar2 = gVar;
                    }
                }
                i16 = k22;
                aVar.b(eVar2);
                i17++;
                i12 = i8;
                i9 = i18;
                gVar2 = gVar;
            }
        }
        g gVar3 = gVar2;
        int size = gVar3.f13865t1.size();
        d dVar2 = gVar3.O;
        d dVar3 = gVar3.P;
        d dVar4 = gVar3.Q;
        d dVar5 = gVar3.R;
        int z12 = gVar3.z1();
        int B1 = gVar3.B1();
        int A1 = gVar3.A1();
        int y12 = gVar3.y1();
        e.b A = gVar3.A();
        e.b bVar = e.b.WRAP_CONTENT;
        if (A != bVar && gVar3.T() != bVar) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (i9 > 0 && z7) {
            for (int i19 = 0; i19 < size; i19++) {
                a aVar2 = (a) gVar3.f13865t1.get(i19);
                if (i7 == 0) {
                    aVar2.g(i8 - aVar2.f());
                } else {
                    aVar2.g(i8 - aVar2.e());
                }
            }
        }
        d dVar6 = dVar2;
        int i20 = y12;
        int i21 = 0;
        int i22 = A1;
        int i23 = B1;
        int i24 = z12;
        d dVar7 = dVar5;
        d dVar8 = dVar4;
        d dVar9 = dVar3;
        int i25 = 0;
        for (int i26 = 0; i26 < size; i26++) {
            a aVar3 = (a) gVar3.f13865t1.get(i26);
            if (i7 == 0) {
                if (i26 < size - 1) {
                    dVar7 = ((a) gVar3.f13865t1.get(i26 + 1)).f13872b.P;
                    i20 = 0;
                } else {
                    dVar7 = gVar3.R;
                    i20 = gVar3.y1();
                }
                d dVar10 = aVar3.f13872b.R;
                int i27 = i25;
                aVar3.j(i7, dVar6, dVar9, dVar8, dVar7, i24, i23, i22, i20, i8);
                int max = Math.max(i21, aVar3.f());
                int e6 = aVar3.e() + i27;
                if (i26 > 0) {
                    e6 += gVar3.f13859n1;
                }
                i25 = e6;
                i21 = max;
                dVar9 = dVar10;
                i23 = 0;
            } else {
                int i28 = i21;
                int i29 = i25;
                if (i26 < size - 1) {
                    dVar = ((a) gVar3.f13865t1.get(i26 + 1)).f13872b.O;
                    i22 = 0;
                } else {
                    dVar = gVar3.Q;
                    i22 = gVar3.A1();
                }
                dVar8 = dVar;
                d dVar11 = aVar3.f13872b.Q;
                aVar3.j(i7, dVar6, dVar9, dVar8, dVar7, i24, i23, i22, i20, i8);
                int f6 = aVar3.f() + i28;
                int max2 = Math.max(i29, aVar3.e());
                if (i26 > 0) {
                    f6 += gVar3.f13858m1;
                }
                int i30 = f6;
                i25 = max2;
                i21 = i30;
                i24 = 0;
                dVar6 = dVar11;
            }
        }
        iArr[0] = i21;
        iArr[1] = i25;
    }

    private void o2(e[] eVarArr, int i6, int i7, int i8, int[] iArr) {
        int i9;
        boolean z6;
        g gVar;
        int i10;
        boolean z7;
        boolean z8;
        d dVar;
        boolean z9;
        int i11;
        g gVar2 = this;
        if (i6 == 0) {
            return;
        }
        gVar2.f13865t1.clear();
        int i12 = i8;
        a aVar = new a(i7, gVar2.O, gVar2.P, gVar2.Q, gVar2.R, i12);
        gVar2.f13865t1.add(aVar);
        boolean z10 = true;
        if (i7 == 0) {
            int i13 = 0;
            i9 = 0;
            int i14 = 0;
            int i15 = 0;
            while (i15 < i6) {
                int i16 = i13 + 1;
                e eVar = eVarArr[i15];
                int l22 = gVar2.l2(eVar, i12);
                if (eVar.A() == e.b.MATCH_CONSTRAINT) {
                    i9++;
                }
                int i17 = i9;
                if ((i14 == i12 || gVar2.f13858m1 + i14 + l22 > i12) && aVar.f13872b != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z9 && i15 > 0 && (i11 = gVar2.f13863r1) > 0 && i16 > i11) {
                    z9 = true;
                }
                if (z9) {
                    aVar = new a(i7, gVar2.O, gVar2.P, gVar2.Q, gVar2.R, i12);
                    aVar.i(i15);
                    gVar2.f13865t1.add(aVar);
                    i13 = i16;
                    i14 = l22;
                } else {
                    if (i15 > 0) {
                        i14 += gVar2.f13858m1 + l22;
                    } else {
                        i14 = l22;
                    }
                    i13 = 0;
                }
                aVar.b(eVar);
                i15++;
                i9 = i17;
            }
        } else {
            int i18 = 0;
            i9 = 0;
            int i19 = 0;
            while (i19 < i6) {
                e eVar2 = eVarArr[i19];
                int k22 = gVar2.k2(eVar2, i12);
                if (eVar2.T() == e.b.MATCH_CONSTRAINT) {
                    i9++;
                }
                int i20 = i9;
                if ((i18 == i12 || gVar2.f13859n1 + i18 + k22 > i12) && aVar.f13872b != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6 && i19 > 0 && (i10 = gVar2.f13863r1) > 0 && i10 < 0) {
                    z6 = true;
                }
                if (z6) {
                    aVar = new a(i7, gVar2.O, gVar2.P, gVar2.Q, gVar2.R, i12);
                    gVar = gVar2;
                    aVar.i(i19);
                    gVar.f13865t1.add(aVar);
                } else {
                    gVar = gVar2;
                    if (i19 > 0) {
                        i18 += gVar.f13859n1 + k22;
                        aVar.b(eVar2);
                        i19++;
                        i12 = i8;
                        i9 = i20;
                        gVar2 = gVar;
                    }
                }
                i18 = k22;
                aVar.b(eVar2);
                i19++;
                i12 = i8;
                i9 = i20;
                gVar2 = gVar;
            }
        }
        g gVar3 = gVar2;
        int size = gVar3.f13865t1.size();
        d dVar2 = gVar3.O;
        d dVar3 = gVar3.P;
        d dVar4 = gVar3.Q;
        d dVar5 = gVar3.R;
        int z12 = gVar3.z1();
        int B1 = gVar3.B1();
        int A1 = gVar3.A1();
        int y12 = gVar3.y1();
        e.b A = gVar3.A();
        e.b bVar = e.b.WRAP_CONTENT;
        if (A != bVar && gVar3.T() != bVar) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (i9 > 0 && z7) {
            for (int i21 = 0; i21 < size; i21++) {
                a aVar2 = (a) gVar3.f13865t1.get(i21);
                if (i7 == 0) {
                    aVar2.g(i8 - aVar2.f());
                } else {
                    aVar2.g(i8 - aVar2.e());
                }
            }
        }
        d dVar6 = dVar3;
        int i22 = y12;
        int i23 = 0;
        int i24 = 0;
        int i25 = A1;
        int i26 = B1;
        int i27 = z12;
        d dVar7 = dVar5;
        d dVar8 = dVar4;
        d dVar9 = dVar2;
        int i28 = 0;
        while (i24 < size) {
            a aVar3 = (a) gVar3.f13865t1.get(i24);
            if (i7 == 0) {
                if (i24 < size - 1) {
                    dVar7 = ((a) gVar3.f13865t1.get(i24 + 1)).f13872b.P;
                    i22 = 0;
                } else {
                    dVar7 = gVar3.R;
                    i22 = gVar3.y1();
                }
                z8 = z10;
                d dVar10 = aVar3.f13872b.R;
                int i29 = i23;
                aVar3.j(i7, dVar9, dVar6, dVar8, dVar7, i27, i26, i25, i22, i8);
                int max = Math.max(i28, aVar3.f());
                int e6 = aVar3.e() + i29;
                if (i24 > 0) {
                    e6 += gVar3.f13859n1;
                }
                i23 = e6;
                i28 = max;
                dVar6 = dVar10;
                i26 = 0;
            } else {
                int i30 = i28;
                z8 = z10;
                int i31 = i23;
                if (i24 < size - 1) {
                    dVar = ((a) gVar3.f13865t1.get(i24 + 1)).f13872b.O;
                    i25 = 0;
                } else {
                    dVar = gVar3.Q;
                    i25 = gVar3.A1();
                }
                dVar8 = dVar;
                d dVar11 = aVar3.f13872b.Q;
                aVar3.j(i7, dVar9, dVar6, dVar8, dVar7, i27, i26, i25, i22, i8);
                int f6 = aVar3.f() + i30;
                int max2 = Math.max(i31, aVar3.e());
                if (i24 > 0) {
                    f6 += gVar3.f13858m1;
                }
                int i32 = f6;
                i23 = max2;
                i28 = i32;
                i27 = 0;
                dVar9 = dVar11;
            }
            i24++;
            z10 = z8;
        }
        iArr[0] = i28;
        iArr[z10 ? 1 : 0] = i23;
    }

    private void p2(e[] eVarArr, int i6, int i7, int i8, int[] iArr) {
        a aVar;
        if (i6 == 0) {
            return;
        }
        if (this.f13865t1.size() == 0) {
            aVar = new a(i7, this.O, this.P, this.Q, this.R, i8);
            this.f13865t1.add(aVar);
        } else {
            a aVar2 = (a) this.f13865t1.get(0);
            aVar2.c();
            aVar2.j(i7, this.O, this.P, this.Q, this.R, z1(), B1(), A1(), y1(), i8);
            aVar = aVar2;
        }
        for (int i9 = 0; i9 < i6; i9++) {
            aVar.b(eVarArr[i9]);
        }
        iArr[0] = aVar.f();
        iArr[1] = aVar.e();
    }

    public void A2(float f6) {
        this.f13857l1 = f6;
    }

    public void B2(int i6) {
        this.f13851f1 = i6;
    }

    @Override // n.k
    public void C1(int i6, int i7, int i8, int i9) {
        int i10;
        e[] eVarArr;
        boolean z6;
        if (this.M0 > 0 && !E1()) {
            H1(0, 0);
            G1(false);
            return;
        }
        int z12 = z1();
        int A1 = A1();
        int B1 = B1();
        int y12 = y1();
        int[] iArr = new int[2];
        int i11 = (i7 - z12) - A1;
        int i12 = this.f13864s1;
        if (i12 == 1) {
            i11 = (i9 - B1) - y12;
        }
        int i13 = i11;
        if (i12 == 0) {
            if (this.f13846a1 == -1) {
                this.f13846a1 = 0;
            }
            if (this.f13847b1 == -1) {
                this.f13847b1 = 0;
            }
        } else {
            if (this.f13846a1 == -1) {
                this.f13846a1 = 0;
            }
            if (this.f13847b1 == -1) {
                this.f13847b1 = 0;
            }
        }
        e[] eVarArr2 = this.L0;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i10 = this.M0;
            if (i14 >= i10) {
                break;
            }
            if (this.L0[i14].V() == 8) {
                i15++;
            }
            i14++;
        }
        if (i15 > 0) {
            e[] eVarArr3 = new e[i10 - i15];
            int i16 = 0;
            i10 = 0;
            while (i16 < this.M0) {
                e eVar = this.L0[i16];
                e[] eVarArr4 = eVarArr3;
                if (eVar.V() != 8) {
                    eVarArr4[i10] = eVar;
                    i10++;
                }
                i16++;
                eVarArr3 = eVarArr4;
            }
            eVarArr = eVarArr3;
        } else {
            eVarArr = eVarArr2;
        }
        int i17 = i10;
        this.f13869x1 = eVarArr;
        this.f13870y1 = i17;
        int i18 = this.f13862q1;
        if (i18 != 0) {
            if (i18 != 1) {
                if (i18 != 2) {
                    if (i18 == 3) {
                        o2(eVarArr, i17, this.f13864s1, i13, iArr);
                    }
                } else {
                    m2(eVarArr, i17, this.f13864s1, i13, iArr);
                }
            } else {
                n2(eVarArr, i17, this.f13864s1, i13, iArr);
            }
        } else {
            p2(eVarArr, i17, this.f13864s1, i13, iArr);
        }
        int i19 = iArr[0] + z12 + A1;
        int i20 = iArr[1] + B1 + y12;
        if (i6 == 1073741824) {
            i19 = i7;
        } else if (i6 == Integer.MIN_VALUE) {
            i19 = Math.min(i19, i7);
        } else if (i6 != 0) {
            i19 = 0;
        }
        if (i8 == 1073741824) {
            i20 = i9;
        } else if (i8 == Integer.MIN_VALUE) {
            i20 = Math.min(i20, i9);
        } else if (i8 != 0) {
            i20 = 0;
        }
        H1(i19, i20);
        k1(i19);
        L0(i20);
        if (this.M0 > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        G1(z6);
    }

    public void C2(int i6) {
        this.f13863r1 = i6;
    }

    public void D2(int i6) {
        this.f13864s1 = i6;
    }

    public void E2(int i6) {
        this.f13861p1 = i6;
    }

    public void F2(float f6) {
        this.f13853h1 = f6;
    }

    public void G2(int i6) {
        this.f13859n1 = i6;
    }

    public void H2(int i6) {
        this.f13847b1 = i6;
    }

    public void I2(int i6) {
        this.f13862q1 = i6;
    }

    @Override // n.e
    public void g(LinearSystem linearSystem, boolean z6) {
        boolean z7;
        boolean z8;
        boolean z9;
        super.g(linearSystem, z6);
        if (K() != null && ((f) K()).P1()) {
            z7 = true;
        } else {
            z7 = false;
        }
        int i6 = this.f13862q1;
        if (i6 != 0) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        int size = this.f13865t1.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            a aVar = (a) this.f13865t1.get(i7);
                            if (i7 == size - 1) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            aVar.d(z7, i7, z9);
                        }
                    }
                } else {
                    j2(z7);
                }
            } else {
                int size2 = this.f13865t1.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    a aVar2 = (a) this.f13865t1.get(i8);
                    if (i8 == size2 - 1) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    aVar2.d(z7, i8, z8);
                }
            }
        } else if (this.f13865t1.size() > 0) {
            ((a) this.f13865t1.get(0)).d(z7, 0, true);
        }
        G1(false);
    }

    public void q2(float f6) {
        this.f13854i1 = f6;
    }

    public void r2(int i6) {
        this.f13848c1 = i6;
    }

    public void s2(float f6) {
        this.f13855j1 = f6;
    }

    public void t2(int i6) {
        this.f13849d1 = i6;
    }

    public void u2(int i6) {
        this.f13860o1 = i6;
    }

    public void v2(float f6) {
        this.f13852g1 = f6;
    }

    public void w2(int i6) {
        this.f13858m1 = i6;
    }

    public void x2(int i6) {
        this.f13846a1 = i6;
    }

    public void y2(float f6) {
        this.f13856k1 = f6;
    }

    public void z2(int i6) {
        this.f13850e1 = i6;
    }
}
