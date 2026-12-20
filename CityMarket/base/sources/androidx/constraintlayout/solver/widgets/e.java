package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: Flow.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends h {

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public ConstraintWidget[] f14246O0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f14248r0 = -1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f14249s0 = -1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f14250t0 = -1;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f14251u0 = -1;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f14252v0 = -1;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f14253w0 = -1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public float f14254x0 = 0.5f;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public float f14255y0 = 0.5f;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public float f14256z0 = 0.5f;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public float f14232A0 = 0.5f;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public float f14233B0 = 0.5f;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public float f14234C0 = 0.5f;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public int f14235D0 = 0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public int f14236E0 = 0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f14237F0 = 2;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f14238G0 = 2;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f14239H0 = 0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public int f14240I0 = -1;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public int f14241J0 = 0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final ArrayList<a> f14242K0 = new ArrayList<>();

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public ConstraintWidget[] f14243L0 = null;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public ConstraintWidget[] f14244M0 = null;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public int[] f14245N0 = null;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public int f14247P0 = 0;

    /* JADX INFO: compiled from: Flow.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14257a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ConstraintAnchor f14260d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ConstraintAnchor f14261e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ConstraintAnchor f14262f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ConstraintAnchor f14263g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f14264h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f14265i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f14266j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f14267k;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f14273q;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConstraintWidget f14258b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14259c = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f14268l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f14269m = 0;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f14270n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f14271o = 0;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f14272p = 0;

        public a(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11) {
            this.f14264h = 0;
            this.f14265i = 0;
            this.f14266j = 0;
            this.f14267k = 0;
            this.f14273q = 0;
            this.f14257a = i10;
            this.f14260d = constraintAnchor;
            this.f14261e = constraintAnchor2;
            this.f14262f = constraintAnchor3;
            this.f14263g = constraintAnchor4;
            this.f14264h = e.this.f14286k0;
            this.f14265i = e.this.f14282g0;
            this.f14266j = e.this.f14287l0;
            this.f14267k = e.this.f14283h0;
            this.f14273q = i11;
        }

        public final void a(ConstraintWidget constraintWidget) {
            int i10 = this.f14257a;
            e eVar = e.this;
            if (i10 == 0) {
                int iG = eVar.G(constraintWidget, this.f14273q);
                if (constraintWidget.f14095J[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f14272p++;
                    iG = 0;
                }
                this.f14268l = iG + (constraintWidget.f14109X != 8 ? eVar.f14235D0 : 0) + this.f14268l;
                int iF = eVar.F(constraintWidget, this.f14273q);
                if (this.f14258b == null || this.f14259c < iF) {
                    this.f14258b = constraintWidget;
                    this.f14259c = iF;
                    this.f14269m = iF;
                }
            } else {
                int iG2 = eVar.G(constraintWidget, this.f14273q);
                int iF2 = eVar.F(constraintWidget, this.f14273q);
                if (constraintWidget.f14095J[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f14272p++;
                    iF2 = 0;
                }
                this.f14269m = iF2 + (constraintWidget.f14109X != 8 ? eVar.f14236E0 : 0) + this.f14269m;
                if (this.f14258b == null || this.f14259c < iG2) {
                    this.f14258b = constraintWidget;
                    this.f14259c = iG2;
                    this.f14268l = iG2;
                }
            }
            this.f14271o++;
        }

        public final void b(int i10, boolean z10, boolean z11) {
            e eVar;
            int i11;
            ConstraintWidget constraintWidget;
            char c10;
            int i12;
            int i13;
            int i14;
            int i15 = this.f14271o;
            int i16 = 0;
            while (true) {
                eVar = e.this;
                if (i16 >= i15 || (i14 = this.f14270n + i16) >= eVar.f14247P0) {
                    break;
                }
                ConstraintWidget constraintWidget2 = eVar.f14246O0[i14];
                if (constraintWidget2 != null) {
                    constraintWidget2.u();
                }
                i16++;
            }
            if (i15 == 0 || this.f14258b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i17 = -1;
            int i18 = -1;
            for (int i19 = 0; i19 < i15; i19++) {
                int i20 = this.f14270n + (z10 ? (i15 - 1) - i19 : i19);
                if (i20 >= eVar.f14247P0) {
                    break;
                }
                if (eVar.f14246O0[i20].f14109X == 0) {
                    if (i17 == -1) {
                        i17 = i19;
                    }
                    i18 = i19;
                }
            }
            if (this.f14257a != 0) {
                ConstraintWidget constraintWidget3 = this.f14258b;
                constraintWidget3.f14111Z = eVar.f14248r0;
                int i21 = this.f14264h;
                if (i10 > 0) {
                    i21 += eVar.f14235D0;
                }
                ConstraintAnchor constraintAnchor = constraintWidget3.f14140y;
                ConstraintAnchor constraintAnchor2 = constraintWidget3.f14086A;
                if (z10) {
                    constraintAnchor2.a(this.f14262f, i21);
                    if (z11) {
                        constraintAnchor.a(this.f14260d, this.f14266j);
                    }
                    if (i10 > 0) {
                        this.f14262f.f14079b.f14140y.a(constraintAnchor2, 0);
                    }
                } else {
                    constraintAnchor.a(this.f14260d, i21);
                    if (z11) {
                        constraintAnchor2.a(this.f14262f, this.f14266j);
                    }
                    if (i10 > 0) {
                        this.f14260d.f14079b.f14086A.a(constraintAnchor, 0);
                    }
                }
                int i22 = 0;
                ConstraintWidget constraintWidget4 = null;
                while (i22 < i15) {
                    int i23 = this.f14270n + i22;
                    if (i23 >= eVar.f14247P0) {
                        return;
                    }
                    ConstraintWidget constraintWidget5 = eVar.f14246O0[i23];
                    if (i22 == 0) {
                        constraintWidget5.f(constraintWidget5.f14141z, this.f14261e, this.f14265i);
                        int i24 = eVar.f14249s0;
                        float f10 = eVar.f14255y0;
                        if (this.f14270n == 0) {
                            int i25 = eVar.f14251u0;
                            i11 = -1;
                            if (i25 != -1) {
                                f10 = eVar.f14232A0;
                            }
                            i24 = i25;
                            constraintWidget5.f14113a0 = i24;
                            constraintWidget5.f14107V = f10;
                        } else {
                            i11 = -1;
                        }
                        if (z11 && (i25 = eVar.f14253w0) != i11) {
                            f10 = eVar.f14234C0;
                            i24 = i25;
                        }
                        constraintWidget5.f14113a0 = i24;
                        constraintWidget5.f14107V = f10;
                    }
                    if (i22 == i15 - 1) {
                        constraintWidget5.f(constraintWidget5.f14087B, this.f14263g, this.f14267k);
                    }
                    if (constraintWidget4 != null) {
                        ConstraintAnchor constraintAnchor3 = constraintWidget5.f14141z;
                        int i26 = eVar.f14236E0;
                        ConstraintAnchor constraintAnchor4 = constraintWidget4.f14087B;
                        constraintAnchor3.a(constraintAnchor4, i26);
                        ConstraintAnchor constraintAnchor5 = constraintWidget5.f14141z;
                        if (i22 == i17) {
                            int i27 = this.f14265i;
                            if (constraintAnchor5.f()) {
                                constraintAnchor5.f14083f = i27;
                            }
                        }
                        constraintAnchor4.a(constraintAnchor5, 0);
                        if (i22 == i18 + 1) {
                            int i28 = this.f14267k;
                            if (constraintAnchor4.f()) {
                                constraintAnchor4.f14083f = i28;
                            }
                        }
                    }
                    if (constraintWidget5 != constraintWidget3) {
                        if (z10) {
                            int i29 = eVar.f14237F0;
                            if (i29 == 0) {
                                constraintWidget5.f14086A.a(constraintAnchor2, 0);
                            } else if (i29 == 1) {
                                constraintWidget5.f14140y.a(constraintAnchor, 0);
                            } else if (i29 == 2) {
                                constraintWidget5.f14140y.a(constraintAnchor, 0);
                                constraintWidget5.f14086A.a(constraintAnchor2, 0);
                            }
                        } else {
                            int i30 = eVar.f14237F0;
                            if (i30 == 0) {
                                constraintWidget5.f14140y.a(constraintAnchor, 0);
                            } else if (i30 == 1) {
                                constraintWidget5.f14086A.a(constraintAnchor2, 0);
                            } else if (i30 == 2) {
                                if (z12) {
                                    constraintWidget5.f14140y.a(this.f14260d, this.f14264h);
                                    constraintWidget5.f14086A.a(this.f14262f, this.f14266j);
                                } else {
                                    constraintWidget5.f14140y.a(constraintAnchor, 0);
                                    constraintWidget5.f14086A.a(constraintAnchor2, 0);
                                }
                            }
                        }
                    }
                    i22++;
                    constraintWidget4 = constraintWidget5;
                }
                return;
            }
            ConstraintWidget constraintWidget6 = this.f14258b;
            constraintWidget6.f14113a0 = eVar.f14249s0;
            int i31 = this.f14265i;
            if (i10 > 0) {
                i31 += eVar.f14236E0;
            }
            ConstraintAnchor constraintAnchor6 = this.f14261e;
            ConstraintAnchor constraintAnchor7 = constraintWidget6.f14141z;
            constraintAnchor7.a(constraintAnchor6, i31);
            ConstraintAnchor constraintAnchor8 = constraintWidget6.f14087B;
            if (z11) {
                constraintAnchor8.a(this.f14263g, this.f14267k);
            }
            if (i10 > 0) {
                this.f14261e.f14079b.f14087B.a(constraintAnchor7, 0);
            }
            if (eVar.f14238G0 != 3 || constraintWidget6.f14138w) {
                constraintWidget = constraintWidget6;
                break;
            }
            int i32 = 0;
            while (true) {
                if (i32 < i15) {
                    int i33 = this.f14270n + (z10 ? (i15 - 1) - i32 : i32);
                    if (i33 < eVar.f14247P0) {
                        constraintWidget = eVar.f14246O0[i33];
                        if (constraintWidget.f14138w) {
                            break;
                        } else {
                            i32++;
                        }
                    }
                }
                constraintWidget = constraintWidget6;
                break;
            }
            int i34 = 0;
            ConstraintWidget constraintWidget7 = null;
            while (i34 < i15) {
                int i35 = z10 ? (i15 - 1) - i34 : i34;
                int i36 = this.f14270n + i35;
                if (i36 >= eVar.f14247P0) {
                    return;
                }
                ConstraintWidget constraintWidget8 = eVar.f14246O0[i36];
                if (i34 == 0) {
                    constraintWidget8.f(constraintWidget8.f14140y, this.f14260d, this.f14264h);
                }
                if (i35 == 0) {
                    int i37 = eVar.f14248r0;
                    float f11 = eVar.f14254x0;
                    if (this.f14270n == 0) {
                        int i38 = eVar.f14250t0;
                        i12 = -1;
                        if (i38 != -1) {
                            f11 = eVar.f14256z0;
                        }
                        i13 = i38;
                        constraintWidget8.f14111Z = i13;
                        constraintWidget8.f14106U = f11;
                    } else {
                        i12 = -1;
                    }
                    if (!z11 || (i38 = eVar.f14252v0) == i12) {
                        i13 = i37;
                    } else {
                        f11 = eVar.f14233B0;
                        i13 = i38;
                    }
                    constraintWidget8.f14111Z = i13;
                    constraintWidget8.f14106U = f11;
                }
                if (i34 == i15 - 1) {
                    constraintWidget8.f(constraintWidget8.f14086A, this.f14262f, this.f14266j);
                }
                if (constraintWidget7 != null) {
                    ConstraintAnchor constraintAnchor9 = constraintWidget8.f14140y;
                    int i39 = eVar.f14235D0;
                    ConstraintAnchor constraintAnchor10 = constraintWidget7.f14086A;
                    constraintAnchor9.a(constraintAnchor10, i39);
                    ConstraintAnchor constraintAnchor11 = constraintWidget8.f14140y;
                    if (i34 == i17) {
                        int i40 = this.f14264h;
                        if (constraintAnchor11.f()) {
                            constraintAnchor11.f14083f = i40;
                        }
                    }
                    constraintAnchor10.a(constraintAnchor11, 0);
                    if (i34 == i18 + 1) {
                        int i41 = this.f14266j;
                        if (constraintAnchor10.f()) {
                            constraintAnchor10.f14083f = i41;
                        }
                    }
                }
                if (constraintWidget8 != constraintWidget6) {
                    int i42 = eVar.f14238G0;
                    c10 = 3;
                    if (i42 == 3 && constraintWidget.f14138w && constraintWidget8 != constraintWidget && constraintWidget8.f14138w) {
                        constraintWidget8.f14088C.a(constraintWidget.f14088C, 0);
                    } else if (i42 == 0) {
                        constraintWidget8.f14141z.a(constraintAnchor7, 0);
                    } else if (i42 == 1) {
                        constraintWidget8.f14087B.a(constraintAnchor8, 0);
                    } else if (z12) {
                        constraintWidget8.f14141z.a(this.f14261e, this.f14265i);
                        constraintWidget8.f14087B.a(this.f14263g, this.f14267k);
                    } else {
                        constraintWidget8.f14141z.a(constraintAnchor7, 0);
                        constraintWidget8.f14087B.a(constraintAnchor8, 0);
                    }
                } else {
                    c10 = 3;
                }
                i34++;
                constraintWidget7 = constraintWidget8;
            }
        }

        public final int c() {
            return this.f14257a == 1 ? this.f14269m - e.this.f14236E0 : this.f14269m;
        }

        public final int d() {
            return this.f14257a == 0 ? this.f14268l - e.this.f14235D0 : this.f14268l;
        }

        public final void e(int i10) {
            int i11 = this.f14272p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f14271o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12; i14++) {
                int i15 = this.f14270n;
                int i16 = i15 + i14;
                e eVar = e.this;
                if (i16 >= eVar.f14247P0) {
                    break;
                }
                ConstraintWidget constraintWidget = eVar.f14246O0[i15 + i14];
                if (this.f14257a == 0) {
                    if (constraintWidget != null) {
                        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f14095J;
                        if (dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f14125j == 0) {
                            eVar.E(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i13, dimensionBehaviourArr[1], constraintWidget.j());
                        }
                    }
                } else if (constraintWidget != null) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = constraintWidget.f14095J;
                    if (dimensionBehaviourArr2[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f14126k == 0) {
                        eVar.E(constraintWidget, dimensionBehaviourArr2[0], constraintWidget.m(), ConstraintWidget.DimensionBehaviour.FIXED, i13);
                    }
                }
            }
            this.f14268l = 0;
            this.f14269m = 0;
            this.f14258b = null;
            this.f14259c = 0;
            int i17 = this.f14271o;
            for (int i18 = 0; i18 < i17; i18++) {
                int i19 = this.f14270n + i18;
                e eVar2 = e.this;
                if (i19 >= eVar2.f14247P0) {
                    return;
                }
                ConstraintWidget constraintWidget2 = eVar2.f14246O0[i19];
                if (this.f14257a == 0) {
                    int iM = constraintWidget2.m();
                    int i20 = eVar2.f14235D0;
                    if (constraintWidget2.f14109X == 8) {
                        i20 = 0;
                    }
                    this.f14268l = iM + i20 + this.f14268l;
                    int iF = eVar2.F(constraintWidget2, this.f14273q);
                    if (this.f14258b == null || this.f14259c < iF) {
                        this.f14258b = constraintWidget2;
                        this.f14259c = iF;
                        this.f14269m = iF;
                    }
                } else {
                    int iG = eVar2.G(constraintWidget2, this.f14273q);
                    int iF2 = eVar2.F(constraintWidget2, this.f14273q);
                    int i21 = eVar2.f14236E0;
                    if (constraintWidget2.f14109X == 8) {
                        i21 = 0;
                    }
                    this.f14269m = iF2 + i21 + this.f14269m;
                    if (this.f14258b == null || this.f14259c < iG) {
                        this.f14258b = constraintWidget2;
                        this.f14259c = iG;
                        this.f14268l = iG;
                    }
                }
            }
        }

        public final void f(int i10, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i11, int i12, int i13, int i14, int i15) {
            this.f14257a = i10;
            this.f14260d = constraintAnchor;
            this.f14261e = constraintAnchor2;
            this.f14262f = constraintAnchor3;
            this.f14263g = constraintAnchor4;
            this.f14264h = i11;
            this.f14265i = i12;
            this.f14266j = i13;
            this.f14267k = i14;
            this.f14273q = i15;
        }
    }

    /* JADX WARN: Code duplicated, block: B:187:0x024e  */
    /* JADX WARN: Code duplicated, block: B:305:0x053d  */
    /* JADX WARN: Code duplicated, block: B:307:0x0542 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:308:0x0544  */
    /* JADX WARN: Code duplicated, block: B:309:0x054b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x054e  */
    /* JADX WARN: Code duplicated, block: B:313:0x0553  */
    /* JADX WARN: Code duplicated, block: B:314:0x0556 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:315:0x0558  */
    /* JADX WARN: Code duplicated, block: B:316:0x055f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x0562  */
    /* JADX WARN: Code duplicated, block: B:321:0x0571  */
    /* JADX WARN: Code duplicated, block: B:322:0x0573  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.constraintlayout.solver.widgets.h
    public final void D(int i10, int i11, int i12, int i13) {
        int i14;
        int[] iArr;
        int i15;
        int i16;
        int i17;
        int i18;
        a aVar;
        int i19;
        char c10;
        int iMin;
        int iMin2;
        boolean z10;
        int i20;
        int i21;
        int i22;
        int i23;
        ConstraintWidget constraintWidget;
        int i24;
        int i25;
        int i26;
        int iCeil;
        int iCeil2;
        ConstraintWidget constraintWidget2;
        if (this.f31001f0 > 0) {
            ConstraintWidget constraintWidget3 = this.f14096K;
            BasicMeasure.b bVar = constraintWidget3 != null ? ((d) constraintWidget3).f14220h0 : null;
            if (bVar == null) {
                this.f14289n0 = 0;
                this.f14290o0 = 0;
                this.f14288m0 = false;
                return;
            }
            for (int i27 = 0; i27 < this.f31001f0; i27++) {
                ConstraintWidget constraintWidget4 = this.f31000e0[i27];
                if (constraintWidget4 != null && !(constraintWidget4 instanceof f)) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourI = constraintWidget4.i(0);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourI2 = constraintWidget4.i(1);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviourI != dimensionBehaviour || constraintWidget4.f14125j == 1 || dimensionBehaviourI2 != dimensionBehaviour || constraintWidget4.f14126k == 1) {
                        if (dimensionBehaviourI == dimensionBehaviour) {
                            dimensionBehaviourI = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        }
                        if (dimensionBehaviourI2 == dimensionBehaviour) {
                            dimensionBehaviourI2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                        }
                        BasicMeasure.a aVar2 = this.f14291p0;
                        aVar2.f14150a = dimensionBehaviourI;
                        aVar2.f14151b = dimensionBehaviourI2;
                        aVar2.f14152c = constraintWidget4.m();
                        aVar2.f14153d = constraintWidget4.j();
                        ((ConstraintLayout.c) bVar).a(constraintWidget4, aVar2);
                        constraintWidget4.z(aVar2.f14154e);
                        constraintWidget4.w(aVar2.f14155f);
                        int i28 = aVar2.f14156g;
                        constraintWidget4.f14103R = i28;
                        constraintWidget4.f14138w = i28 > 0;
                    }
                }
            }
        }
        int i29 = this.f14286k0;
        int i30 = this.f14287l0;
        int i31 = this.f14282g0;
        int i32 = this.f14283h0;
        int[] iArr2 = new int[2];
        int i33 = (i11 - i29) - i30;
        int i34 = this.f14241J0;
        if (i34 == 1) {
            i33 = (i13 - i31) - i32;
        }
        if (i34 == 0) {
            if (this.f14248r0 == -1) {
                this.f14248r0 = 0;
            }
            if (this.f14249s0 == -1) {
                this.f14249s0 = 0;
            }
        } else {
            if (this.f14248r0 == -1) {
                this.f14248r0 = 0;
            }
            if (this.f14249s0 == -1) {
                this.f14249s0 = 0;
            }
        }
        ConstraintWidget[] constraintWidgetArr = this.f31000e0;
        int i35 = 0;
        int i36 = 0;
        while (true) {
            i14 = this.f31001f0;
            if (i35 >= i14) {
                break;
            }
            if (this.f31000e0[i35].f14109X == 8) {
                i36++;
            }
            i35++;
        }
        if (i36 > 0) {
            constraintWidgetArr = new ConstraintWidget[i14 - i36];
            int i37 = 0;
            i14 = 0;
            while (i37 < this.f31001f0) {
                ConstraintWidget constraintWidget5 = this.f31000e0[i37];
                int i38 = i32;
                if (constraintWidget5.f14109X != 8) {
                    constraintWidgetArr[i14] = constraintWidget5;
                    i14++;
                }
                i37++;
                i32 = i38;
            }
        }
        int i39 = i32;
        int i40 = i14;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidgetArr;
        this.f14246O0 = constraintWidgetArr2;
        this.f14247P0 = i40;
        int i41 = this.f14239H0;
        ArrayList<a> arrayList = this.f14242K0;
        if (i41 == 0) {
            int i42 = i33;
            iArr = iArr2;
            i15 = i31;
            i16 = i30;
            i17 = i29;
            i18 = i39;
            int i43 = this.f14241J0;
            if (i40 != 0) {
                if (arrayList.size() == 0) {
                    aVar = new a(i43, this.f14140y, this.f14141z, this.f14086A, this.f14087B, i42);
                    arrayList.add(aVar);
                } else {
                    aVar = arrayList.get(0);
                    aVar.f14259c = 0;
                    aVar.f14258b = null;
                    aVar.f14268l = 0;
                    aVar.f14269m = 0;
                    aVar.f14270n = 0;
                    aVar.f14271o = 0;
                    aVar.f14272p = 0;
                    aVar.f(i43, this.f14140y, this.f14141z, this.f14086A, this.f14087B, this.f14286k0, this.f14282g0, this.f14287l0, this.f14283h0, i42);
                }
                for (int i44 = 0; i44 < i40; i44++) {
                    aVar.a(constraintWidgetArr2[i44]);
                }
                i19 = 0;
                iArr[0] = aVar.d();
                c10 = 1;
                iArr[1] = aVar.c();
            }
            iMin = iArr[i19] + i17 + i16;
            iMin2 = iArr[c10] + i15 + i18;
            if (i10 == 1073741824) {
                iMin = i11;
            } else {
                if (i10 == Integer.MIN_VALUE) {
                    if (i10 == 0) {
                        iMin = i19;
                    }
                    if (i12 == 1073741824) {
                        iMin2 = i13;
                    } else if (i12 == -2147483648) {
                        iMin2 = Math.min(iMin2, i13);
                    } else if (i12 != 0) {
                        iMin2 = i19;
                    }
                    this.f14289n0 = iMin;
                    this.f14290o0 = iMin2;
                    z(iMin);
                    w(iMin2);
                    if (this.f31001f0 > 0) {
                        z10 = c10;
                    } else {
                        z10 = i19;
                    }
                    this.f14288m0 = z10;
                }
                iMin = Math.min(iMin, i11);
            }
            if (i12 == 1073741824) {
                iMin2 = i13;
            } else if (i12 == -2147483648) {
                iMin2 = Math.min(iMin2, i13);
            } else if (i12 != 0) {
                iMin2 = i19;
            }
            this.f14289n0 = iMin;
            this.f14290o0 = iMin2;
            z(iMin);
            w(iMin2);
            if (this.f31001f0 > 0) {
                z10 = c10;
            } else {
                z10 = i19;
            }
            this.f14288m0 = z10;
        }
        if (i41 == 1) {
            i20 = i31;
            i21 = i30;
            int i45 = this.f14241J0;
            if (i40 == 0) {
                iArr = iArr2;
                i17 = i29;
                i18 = i39;
                i16 = i21;
                i15 = i20;
            } else {
                arrayList.clear();
                int i46 = i33;
                iArr = iArr2;
                i18 = i39;
                i15 = i20;
                i16 = i21;
                a aVar3 = new a(i45, this.f14140y, this.f14141z, this.f14086A, this.f14087B, i46);
                arrayList.add(aVar3);
                if (i45 == 0) {
                    i22 = 0;
                    int i47 = 0;
                    int i48 = 0;
                    while (i48 < i40) {
                        ConstraintWidget constraintWidget6 = constraintWidgetArr2[i48];
                        int i49 = i46;
                        int iG = G(constraintWidget6, i49);
                        if (constraintWidget6.f14095J[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            i22++;
                        }
                        int i50 = i22;
                        boolean z11 = (i47 == i49 || (this.f14235D0 + i47) + iG > i49) && aVar3.f14258b != null;
                        if (!z11 && i48 > 0 && (i26 = this.f14240I0) > 0 && i48 % i26 == 0) {
                            z11 = true;
                        }
                        if (z11) {
                            i46 = i49;
                            constraintWidget = constraintWidget6;
                            i24 = i29;
                            i25 = i48;
                            aVar3 = new a(i45, this.f14140y, this.f14141z, this.f14086A, this.f14087B, i46);
                            aVar3.f14270n = i25;
                            arrayList.add(aVar3);
                        } else {
                            i46 = i49;
                            constraintWidget = constraintWidget6;
                            i24 = i29;
                            i25 = i48;
                            if (i25 > 0) {
                                i47 = this.f14235D0 + iG + i47;
                            }
                            aVar3.a(constraintWidget);
                            i48 = i25 + 1;
                            i22 = i50;
                            i29 = i24;
                        }
                        i47 = iG;
                        aVar3.a(constraintWidget);
                        i48 = i25 + 1;
                        i22 = i50;
                        i29 = i24;
                    }
                    i17 = i29;
                } else {
                    i17 = i29;
                    i22 = 0;
                    int i51 = 0;
                    int i52 = 0;
                    while (i52 < i40) {
                        ConstraintWidget constraintWidget7 = constraintWidgetArr2[i52];
                        int i53 = i46;
                        int iF = F(constraintWidget7, i53);
                        if (constraintWidget7.f14095J[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            i22++;
                        }
                        int i54 = i22;
                        boolean z12 = (i51 == i53 || (this.f14236E0 + i51) + iF > i53) && aVar3.f14258b != null;
                        if (!z12 && i52 > 0 && (i23 = this.f14240I0) > 0 && i52 % i23 == 0) {
                            z12 = true;
                        }
                        if (z12) {
                            i46 = i53;
                            aVar3 = new a(i45, this.f14140y, this.f14141z, this.f14086A, this.f14087B, i53);
                            aVar3.f14270n = i52;
                            arrayList.add(aVar3);
                        } else {
                            i46 = i53;
                            if (i52 > 0) {
                                i51 = this.f14236E0 + iF + i51;
                            }
                            aVar3.a(constraintWidget7);
                            i52++;
                            i22 = i54;
                        }
                        i51 = iF;
                        aVar3.a(constraintWidget7);
                        i52++;
                        i22 = i54;
                    }
                }
                int size = arrayList.size();
                int i55 = this.f14286k0;
                int i56 = this.f14282g0;
                int i57 = this.f14287l0;
                int i58 = this.f14283h0;
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f14095J;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z13 = dimensionBehaviour2 == dimensionBehaviour3 || dimensionBehaviourArr[1] == dimensionBehaviour3;
                if (i22 > 0 && z13) {
                    for (int i59 = 0; i59 < size; i59++) {
                        a aVar4 = arrayList.get(i59);
                        if (i45 == 0) {
                            aVar4.e(i46 - aVar4.d());
                        } else {
                            aVar4.e(i46 - aVar4.c());
                        }
                    }
                }
                ConstraintAnchor constraintAnchor = this.f14087B;
                ConstraintAnchor constraintAnchor2 = this.f14086A;
                ConstraintAnchor constraintAnchor3 = this.f14140y;
                ConstraintAnchor constraintAnchor4 = this.f14141z;
                ConstraintAnchor constraintAnchor5 = constraintAnchor;
                ConstraintAnchor constraintAnchor6 = constraintAnchor2;
                int i60 = 0;
                int i61 = 0;
                int i62 = 0;
                while (i60 < size) {
                    ConstraintAnchor constraintAnchor7 = constraintAnchor;
                    a aVar5 = arrayList.get(i60);
                    if (i45 == 0) {
                        if (i60 < size - 1) {
                            constraintAnchor5 = arrayList.get(i60 + 1).f14258b.f14141z;
                            i58 = 0;
                        } else {
                            i58 = this.f14283h0;
                            constraintAnchor5 = constraintAnchor7;
                        }
                        ConstraintAnchor constraintAnchor8 = aVar5.f14258b.f14087B;
                        aVar5.f(i45, constraintAnchor3, constraintAnchor4, constraintAnchor6, constraintAnchor5, i55, i56, i57, i58, i46);
                        int iMax = Math.max(i61, aVar5.d());
                        int iC = aVar5.c() + i62;
                        if (i60 > 0) {
                            iC += this.f14236E0;
                        }
                        i62 = iC;
                        i61 = iMax;
                        constraintAnchor4 = constraintAnchor8;
                        i56 = 0;
                    } else {
                        constraintAnchor2 = constraintAnchor2;
                        if (i60 < size - 1) {
                            constraintAnchor6 = arrayList.get(i60 + 1).f14258b.f14140y;
                            i57 = 0;
                        } else {
                            i57 = this.f14287l0;
                            constraintAnchor6 = constraintAnchor2;
                        }
                        ConstraintAnchor constraintAnchor9 = aVar5.f14258b.f14086A;
                        aVar5.f(i45, constraintAnchor3, constraintAnchor4, constraintAnchor6, constraintAnchor5, i55, i56, i57, i58, i46);
                        int iD = aVar5.d() + i61;
                        int iMax2 = Math.max(i62, aVar5.c());
                        if (i60 > 0) {
                            iD += this.f14235D0;
                        }
                        i62 = iMax2;
                        i61 = iD;
                        constraintAnchor3 = constraintAnchor9;
                        i55 = 0;
                    }
                    i60++;
                    constraintAnchor = constraintAnchor7;
                    constraintAnchor2 = constraintAnchor2;
                }
                iArr[0] = i61;
                iArr[1] = i62;
            }
        } else if (i41 != 2) {
            iArr = iArr2;
            i15 = i31;
            i16 = i30;
            i17 = i29;
            i18 = i39;
        } else {
            int i63 = this.f14241J0;
            if (i63 == 0) {
                int i64 = this.f14240I0;
                if (i64 <= 0) {
                    int i65 = 0;
                    int i66 = 0;
                    iCeil2 = 0;
                    while (true) {
                        i20 = i31;
                        if (i65 >= i40) {
                            break;
                        }
                        if (i65 > 0) {
                            i66 += this.f14235D0;
                        }
                        ConstraintWidget constraintWidget8 = constraintWidgetArr2[i65];
                        if (constraintWidget8 != null) {
                            int iG2 = G(constraintWidget8, i33) + i66;
                            if (iG2 > i33) {
                                break;
                            }
                            iCeil2++;
                            i66 = iG2;
                        }
                        i65++;
                        i31 = i20;
                    }
                } else {
                    i20 = i31;
                    iCeil2 = i64;
                }
                iCeil = 0;
            } else {
                i20 = i31;
                iCeil = this.f14240I0;
                if (iCeil <= 0) {
                    int i67 = 0;
                    int i68 = 0;
                    for (int i69 = 0; i69 < i40; i69++) {
                        if (i69 > 0) {
                            i67 += this.f14236E0;
                        }
                        ConstraintWidget constraintWidget9 = constraintWidgetArr2[i69];
                        if (constraintWidget9 != null) {
                            int iF2 = F(constraintWidget9, i33) + i67;
                            if (iF2 > i33) {
                                break;
                            }
                            i68++;
                            i67 = iF2;
                        }
                    }
                    iCeil = i68;
                }
                iCeil2 = 0;
            }
            if (this.f14245N0 == null) {
                this.f14245N0 = new int[2];
            }
            boolean z14 = (iCeil == 0 && i63 == 1) || (iCeil2 == 0 && i63 == 0);
            while (!z14) {
                if (i63 == 0) {
                    iCeil = (int) Math.ceil(i40 / iCeil2);
                } else {
                    iCeil2 = (int) Math.ceil(i40 / iCeil);
                }
                ConstraintWidget[] constraintWidgetArr3 = this.f14244M0;
                if (constraintWidgetArr3 == null || constraintWidgetArr3.length < iCeil2) {
                    this.f14244M0 = new ConstraintWidget[iCeil2];
                } else {
                    Arrays.fill(constraintWidgetArr3, (Object) null);
                }
                ConstraintWidget[] constraintWidgetArr4 = this.f14243L0;
                if (constraintWidgetArr4 == null || constraintWidgetArr4.length < iCeil) {
                    this.f14243L0 = new ConstraintWidget[iCeil];
                } else {
                    Arrays.fill(constraintWidgetArr4, (Object) null);
                }
                for (int i70 = 0; i70 < iCeil2; i70++) {
                    int i71 = 0;
                    while (i71 < iCeil) {
                        int i72 = (i71 * iCeil2) + i70;
                        boolean z15 = z14;
                        if (i63 == 1) {
                            i72 = (i70 * iCeil) + i71;
                        }
                        int i73 = i72;
                        if (i73 < constraintWidgetArr2.length && (constraintWidget2 = constraintWidgetArr2[i73]) != null) {
                            int iG3 = G(constraintWidget2, i33);
                            ConstraintWidget constraintWidget10 = this.f14244M0[i70];
                            if (constraintWidget10 == null || constraintWidget10.m() < iG3) {
                                this.f14244M0[i70] = constraintWidget2;
                            }
                            int iF3 = F(constraintWidget2, i33);
                            ConstraintWidget constraintWidget11 = this.f14243L0[i71];
                            if (constraintWidget11 == null || constraintWidget11.j() < iF3) {
                                this.f14243L0[i71] = constraintWidget2;
                            }
                        }
                        i71++;
                        z14 = z15;
                    }
                }
                boolean z16 = z14;
                int iG4 = 0;
                for (int i74 = 0; i74 < iCeil2; i74++) {
                    ConstraintWidget constraintWidget12 = this.f14244M0[i74];
                    if (constraintWidget12 != null) {
                        if (i74 > 0) {
                            iG4 += this.f14235D0;
                        }
                        iG4 = G(constraintWidget12, i33) + iG4;
                    }
                }
                int iF4 = 0;
                for (int i75 = 0; i75 < iCeil; i75++) {
                    ConstraintWidget constraintWidget13 = this.f14243L0[i75];
                    if (constraintWidget13 != null) {
                        if (i75 > 0) {
                            iF4 += this.f14236E0;
                        }
                        iF4 = F(constraintWidget13, i33) + iF4;
                    }
                }
                iArr2[0] = iG4;
                iArr2[1] = iF4;
                if (i63 == 0) {
                    if (iG4 <= i33 || iCeil2 <= 1) {
                        z16 = true;
                    } else {
                        iCeil2--;
                    }
                } else if (iF4 <= i33 || iCeil <= 1) {
                    z16 = true;
                } else {
                    iCeil--;
                }
                i30 = i30;
                z14 = z16;
            }
            i21 = i30;
            int[] iArr3 = this.f14245N0;
            iArr3[0] = iCeil2;
            iArr3[1] = iCeil;
            iArr = iArr2;
            i17 = i29;
            i18 = i39;
            i16 = i21;
            i15 = i20;
        }
        i19 = 0;
        c10 = 1;
        iMin = iArr[i19] + i17 + i16;
        iMin2 = iArr[c10] + i15 + i18;
        if (i10 == 1073741824) {
            iMin = i11;
        } else {
            if (i10 == Integer.MIN_VALUE) {
                if (i10 == 0) {
                    iMin = i19;
                }
                if (i12 == 1073741824) {
                    iMin2 = i13;
                } else if (i12 == -2147483648) {
                    iMin2 = Math.min(iMin2, i13);
                } else if (i12 != 0) {
                    iMin2 = i19;
                }
                this.f14289n0 = iMin;
                this.f14290o0 = iMin2;
                z(iMin);
                w(iMin2);
                if (this.f31001f0 > 0) {
                    z10 = c10;
                } else {
                    z10 = i19;
                }
                this.f14288m0 = z10;
            }
            iMin = Math.min(iMin, i11);
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == -2147483648) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = i19;
        }
        this.f14289n0 = iMin;
        this.f14290o0 = iMin2;
        z(iMin);
        w(iMin2);
        if (this.f31001f0 > 0) {
            z10 = c10;
        } else {
            z10 = i19;
        }
        this.f14288m0 = z10;
    }

    public final int F(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget == null) {
            return 0;
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f14095J;
        if (dimensionBehaviourArr[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f14126k;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.f14133r * i10);
                if (i12 != constraintWidget.j()) {
                    E(constraintWidget, dimensionBehaviourArr[0], constraintWidget.m(), ConstraintWidget.DimensionBehaviour.FIXED, i12);
                }
                return i12;
            }
            if (i11 == 1) {
                return constraintWidget.j();
            }
            if (i11 == 3) {
                return (int) ((constraintWidget.m() * constraintWidget.f14099N) + 0.5f);
            }
        }
        return constraintWidget.j();
    }

    public final int G(ConstraintWidget constraintWidget, int i10) {
        if (constraintWidget == null) {
            return 0;
        }
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f14095J;
        if (dimensionBehaviourArr[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i11 = constraintWidget.f14125j;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (constraintWidget.f14130o * i10);
                if (i12 != constraintWidget.m()) {
                    E(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i12, dimensionBehaviourArr[1], constraintWidget.j());
                }
                return i12;
            }
            if (i11 == 1) {
                return constraintWidget.m();
            }
            if (i11 == 3) {
                return (int) ((constraintWidget.j() * constraintWidget.f14099N) + 0.5f);
            }
        }
        return constraintWidget.m();
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    public final void b(androidx.constraintlayout.solver.c cVar) {
        ConstraintWidget constraintWidget;
        super.b(cVar);
        ConstraintWidget constraintWidget2 = this.f14096K;
        boolean z10 = constraintWidget2 != null ? ((d) constraintWidget2).f14221i0 : false;
        int i10 = this.f14239H0;
        ArrayList<a> arrayList = this.f14242K0;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    arrayList.get(i11).b(i11, z10, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2 && this.f14245N0 != null && this.f14244M0 != null && this.f14243L0 != null) {
                for (int i12 = 0; i12 < this.f14247P0; i12++) {
                    this.f14246O0[i12].u();
                }
                int[] iArr = this.f14245N0;
                int i13 = iArr[0];
                int i14 = iArr[1];
                ConstraintWidget constraintWidget3 = null;
                for (int i15 = 0; i15 < i13; i15++) {
                    ConstraintWidget constraintWidget4 = this.f14244M0[z10 ? (i13 - i15) - 1 : i15];
                    if (constraintWidget4 != null && constraintWidget4.f14109X != 8) {
                        ConstraintAnchor constraintAnchor = constraintWidget4.f14140y;
                        if (i15 == 0) {
                            constraintWidget4.f(constraintAnchor, this.f14140y, this.f14286k0);
                            constraintWidget4.f14111Z = this.f14248r0;
                            constraintWidget4.f14106U = this.f14254x0;
                        }
                        if (i15 == i13 - 1) {
                            constraintWidget4.f(constraintWidget4.f14086A, this.f14086A, this.f14287l0);
                        }
                        if (i15 > 0) {
                            constraintWidget4.f(constraintAnchor, constraintWidget3.f14086A, this.f14235D0);
                            constraintWidget3.f(constraintWidget3.f14086A, constraintAnchor, 0);
                        }
                        constraintWidget3 = constraintWidget4;
                    }
                }
                for (int i16 = 0; i16 < i14; i16++) {
                    ConstraintWidget constraintWidget5 = this.f14243L0[i16];
                    if (constraintWidget5 != null && constraintWidget5.f14109X != 8) {
                        ConstraintAnchor constraintAnchor2 = constraintWidget5.f14141z;
                        if (i16 == 0) {
                            constraintWidget5.f(constraintAnchor2, this.f14141z, this.f14282g0);
                            constraintWidget5.f14113a0 = this.f14249s0;
                            constraintWidget5.f14107V = this.f14255y0;
                        }
                        if (i16 == i14 - 1) {
                            constraintWidget5.f(constraintWidget5.f14087B, this.f14087B, this.f14283h0);
                        }
                        if (i16 > 0) {
                            constraintWidget5.f(constraintAnchor2, constraintWidget3.f14087B, this.f14236E0);
                            constraintWidget3.f(constraintWidget3.f14087B, constraintAnchor2, 0);
                        }
                        constraintWidget3 = constraintWidget5;
                    }
                }
                for (int i17 = 0; i17 < i13; i17++) {
                    for (int i18 = 0; i18 < i14; i18++) {
                        int i19 = (i18 * i13) + i17;
                        if (this.f14241J0 == 1) {
                            i19 = (i17 * i14) + i18;
                        }
                        ConstraintWidget[] constraintWidgetArr = this.f14246O0;
                        if (i19 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i19]) != null && constraintWidget.f14109X != 8) {
                            ConstraintWidget constraintWidget6 = this.f14244M0[i17];
                            ConstraintWidget constraintWidget7 = this.f14243L0[i18];
                            if (constraintWidget != constraintWidget6) {
                                constraintWidget.f(constraintWidget.f14140y, constraintWidget6.f14140y, 0);
                                constraintWidget.f(constraintWidget.f14086A, constraintWidget6.f14086A, 0);
                            }
                            if (constraintWidget != constraintWidget7) {
                                constraintWidget.f(constraintWidget.f14141z, constraintWidget7.f14141z, 0);
                                constraintWidget.f(constraintWidget.f14087B, constraintWidget7.f14087B, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            arrayList.get(0).b(0, z10, true);
        }
        this.f14288m0 = false;
    }
}
