package t;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import t.d;
import u.l;
import u.m;

/* loaded from: classes.dex */
public class e {

    /* renamed from: v0, reason: collision with root package name */
    public static float f34140v0 = 0.5f;
    d I;
    public d[] J;
    protected ArrayList K;
    private boolean[] L;
    public b[] M;
    public e N;
    int O;
    int P;
    public float Q;
    protected int R;
    protected int S;
    protected int T;
    int U;
    int V;
    protected int W;
    protected int X;
    int Y;
    protected int Z;

    /* renamed from: a0, reason: collision with root package name */
    protected int f34142a0;

    /* renamed from: b0, reason: collision with root package name */
    float f34144b0;

    /* renamed from: c, reason: collision with root package name */
    public u.c f34145c;

    /* renamed from: c0, reason: collision with root package name */
    float f34146c0;

    /* renamed from: d, reason: collision with root package name */
    public u.c f34147d;

    /* renamed from: d0, reason: collision with root package name */
    private Object f34148d0;

    /* renamed from: e0, reason: collision with root package name */
    private int f34150e0;

    /* renamed from: f0, reason: collision with root package name */
    private int f34152f0;

    /* renamed from: g0, reason: collision with root package name */
    private String f34154g0;

    /* renamed from: h0, reason: collision with root package name */
    private String f34156h0;

    /* renamed from: i0, reason: collision with root package name */
    boolean f34158i0;

    /* renamed from: j0, reason: collision with root package name */
    boolean f34160j0;

    /* renamed from: k0, reason: collision with root package name */
    boolean f34162k0;

    /* renamed from: l0, reason: collision with root package name */
    boolean f34164l0;

    /* renamed from: m0, reason: collision with root package name */
    int f34166m0;

    /* renamed from: n0, reason: collision with root package name */
    int f34168n0;

    /* renamed from: o0, reason: collision with root package name */
    boolean f34170o0;

    /* renamed from: p0, reason: collision with root package name */
    boolean f34172p0;

    /* renamed from: q0, reason: collision with root package name */
    public float[] f34174q0;

    /* renamed from: r0, reason: collision with root package name */
    protected e[] f34176r0;

    /* renamed from: s0, reason: collision with root package name */
    protected e[] f34178s0;

    /* renamed from: t0, reason: collision with root package name */
    e f34180t0;

    /* renamed from: u0, reason: collision with root package name */
    e f34182u0;

    /* renamed from: z, reason: collision with root package name */
    private boolean f34187z;

    /* renamed from: a, reason: collision with root package name */
    public boolean f34141a = false;

    /* renamed from: b, reason: collision with root package name */
    public m[] f34143b = new m[2];

    /* renamed from: e, reason: collision with root package name */
    public u.j f34149e = new u.j(this);

    /* renamed from: f, reason: collision with root package name */
    public l f34151f = new l(this);

    /* renamed from: g, reason: collision with root package name */
    public boolean[] f34153g = {true, true};

    /* renamed from: h, reason: collision with root package name */
    public int[] f34155h = {0, 0, 0, 0};

    /* renamed from: i, reason: collision with root package name */
    boolean f34157i = false;

    /* renamed from: j, reason: collision with root package name */
    public int f34159j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f34161k = -1;

    /* renamed from: l, reason: collision with root package name */
    public int f34163l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f34165m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int[] f34167n = new int[2];

    /* renamed from: o, reason: collision with root package name */
    public int f34169o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f34171p = 0;

    /* renamed from: q, reason: collision with root package name */
    public float f34173q = 1.0f;

    /* renamed from: r, reason: collision with root package name */
    public int f34175r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f34177s = 0;

    /* renamed from: t, reason: collision with root package name */
    public float f34179t = 1.0f;

    /* renamed from: u, reason: collision with root package name */
    int f34181u = -1;

    /* renamed from: v, reason: collision with root package name */
    float f34183v = 1.0f;

    /* renamed from: w, reason: collision with root package name */
    private int[] f34184w = {Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER};

    /* renamed from: x, reason: collision with root package name */
    private float f34185x = 0.0f;

    /* renamed from: y, reason: collision with root package name */
    private boolean f34186y = false;
    private boolean A = false;
    public d B = new d(this, d.b.LEFT);
    public d C = new d(this, d.b.TOP);
    public d D = new d(this, d.b.RIGHT);
    public d E = new d(this, d.b.BOTTOM);
    d F = new d(this, d.b.BASELINE);
    d G = new d(this, d.b.CENTER_X);
    d H = new d(this, d.b.CENTER_Y);

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34188a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f34189b;

        static {
            int[] iArr = new int[b.values().length];
            f34189b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34189b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34189b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f34189b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f34188a = iArr2;
            try {
                iArr2[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f34188a[d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f34188a[d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f34188a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f34188a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f34188a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f34188a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f34188a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f34188a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.CENTER);
        this.I = dVar;
        this.J = new d[]{this.B, this.D, this.C, this.E, this.F, dVar};
        this.K = new ArrayList();
        this.L = new boolean[2];
        b bVar = b.FIXED;
        this.M = new b[]{bVar, bVar};
        this.N = null;
        this.O = 0;
        this.P = 0;
        this.Q = 0.0f;
        this.R = -1;
        this.S = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        float f10 = f34140v0;
        this.f34144b0 = f10;
        this.f34146c0 = f10;
        this.f34150e0 = 0;
        this.f34152f0 = 0;
        this.f34154g0 = null;
        this.f34156h0 = null;
        this.f34162k0 = false;
        this.f34164l0 = false;
        this.f34166m0 = 0;
        this.f34168n0 = 0;
        this.f34174q0 = new float[]{-1.0f, -1.0f};
        this.f34176r0 = new e[]{null, null};
        this.f34178s0 = new e[]{null, null};
        this.f34180t0 = null;
        this.f34182u0 = null;
        d();
    }

    private boolean S(int i10) {
        d dVar;
        d dVar2;
        int i11 = i10 * 2;
        d[] dVarArr = this.J;
        d dVar3 = dVarArr[i11];
        d dVar4 = dVar3.f34125d;
        return (dVar4 == null || dVar4.f34125d == dVar3 || (dVar2 = (dVar = dVarArr[i11 + 1]).f34125d) == null || dVar2.f34125d != dVar) ? false : true;
    }

    private void d() {
        this.K.add(this.B);
        this.K.add(this.C);
        this.K.add(this.D);
        this.K.add(this.E);
        this.K.add(this.G);
        this.K.add(this.H);
        this.K.add(this.I);
        this.K.add(this.F);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0301 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h(s.d dVar, boolean z10, boolean z11, boolean z12, boolean z13, s.i iVar, s.i iVar2, b bVar, boolean z14, d dVar2, d dVar3, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, int i14, int i15, int i16, int i17, float f11, boolean z19) {
        int i18;
        boolean z20;
        int i19;
        s.i iVar3;
        int i20;
        int i21;
        s.i iVar4;
        s.i iVar5;
        s.i iVar6;
        int i22;
        int i23;
        boolean z21;
        boolean z22;
        s.i q10;
        e eVar;
        d.b bVar2;
        s.i iVar7;
        s.i iVar8;
        s.i iVar9;
        s.i iVar10;
        int i24;
        int i25;
        char c10;
        int i26;
        d dVar4;
        int i27;
        boolean z23;
        int i28;
        boolean z24;
        boolean z25;
        int i29;
        boolean z26;
        boolean z27;
        s.i iVar11;
        e eVar2;
        e eVar3;
        s.i iVar12;
        int i30;
        int i31;
        e eVar4;
        s.i iVar13;
        e eVar5;
        s.i iVar14;
        int i32;
        int i33;
        boolean z28;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        boolean z29;
        s.i iVar15;
        int i42;
        s.i q11 = dVar.q(dVar2);
        s.i q12 = dVar.q(dVar3);
        s.i q13 = dVar.q(dVar2.f());
        s.i q14 = dVar.q(dVar3.f());
        s.d.x();
        boolean i43 = dVar2.i();
        boolean i44 = dVar3.i();
        boolean i45 = this.I.i();
        int i46 = i44 ? (i43 ? 1 : 0) + 1 : i43 ? 1 : 0;
        if (i45) {
            i46++;
        }
        int i47 = z15 ? 3 : i14;
        int i48 = a.f34189b[bVar.ordinal()];
        if (i48 == 1 || i48 == 2 || i48 == 3 || i48 != 4) {
            i18 = i47;
        } else {
            i18 = i47;
            if (i18 != 4) {
                z20 = true;
                if (this.f34152f0 != 8) {
                    i19 = 0;
                    z20 = false;
                } else {
                    i19 = i11;
                }
                if (z19) {
                    if (!i43 && !i44 && !i45) {
                        dVar.f(q11, i10);
                    } else if (i43 && !i44) {
                        iVar3 = q14;
                        i20 = 8;
                        dVar.e(q11, q13, dVar2.b(), 8);
                        if (!z20) {
                            if (z14) {
                                dVar.e(q12, q11, 0, 3);
                                if (i12 > 0) {
                                    dVar.h(q12, q11, i12, 8);
                                }
                                if (i13 < Integer.MAX_VALUE) {
                                    dVar.j(q12, q11, i13, 8);
                                }
                            } else {
                                dVar.e(q12, q11, i19, i20);
                            }
                            i23 = i16;
                            i21 = i17;
                            iVar4 = q13;
                            iVar5 = q12;
                        } else {
                            if (i46 != 2 && !z15 && (i18 == 1 || i18 == 0)) {
                                int max = Math.max(i16, i19);
                                if (i17 > 0) {
                                    max = Math.min(i17, max);
                                }
                                dVar.e(q12, q11, max, 8);
                                z22 = z13;
                                i23 = i16;
                                i21 = i17;
                                iVar4 = q13;
                                iVar5 = q12;
                                iVar6 = iVar3;
                                z21 = false;
                                i22 = i46;
                                if (!z19) {
                                }
                                if (i26 < i25) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                            int i49 = i16 == -2 ? i19 : i16;
                            i21 = i17 == -2 ? i19 : i17;
                            if (i19 > 0 && i18 != 1) {
                                i19 = 0;
                            }
                            if (i49 > 0) {
                                dVar.h(q12, q11, i49, 8);
                                i19 = Math.max(i19, i49);
                            }
                            if (i21 > 0) {
                                if (!z11 || i18 != 1) {
                                    dVar.j(q12, q11, i21, 8);
                                }
                                i19 = Math.min(i19, i21);
                            }
                            if (i18 != 1) {
                                if (i18 == 2) {
                                    d.b g10 = dVar2.g();
                                    d.b bVar3 = d.b.TOP;
                                    if (g10 == bVar3 || dVar2.g() == d.b.BOTTOM) {
                                        q10 = dVar.q(this.N.k(bVar3));
                                        eVar = this.N;
                                        bVar2 = d.b.BOTTOM;
                                    } else {
                                        q10 = dVar.q(this.N.k(d.b.LEFT));
                                        eVar = this.N;
                                        bVar2 = d.b.RIGHT;
                                    }
                                    int i50 = i49;
                                    iVar6 = iVar3;
                                    iVar4 = q13;
                                    i22 = i46;
                                    iVar5 = q12;
                                    dVar.d(dVar.r().k(q12, q11, dVar.q(eVar.k(bVar2)), q10, f11));
                                    z22 = z13;
                                    i23 = i50;
                                    z21 = false;
                                } else {
                                    iVar4 = q13;
                                    iVar5 = q12;
                                    int i51 = i49;
                                    iVar6 = iVar3;
                                    i22 = i46;
                                    i23 = i51;
                                    z21 = z20;
                                    z22 = true;
                                }
                                if (!z19) {
                                    iVar7 = iVar2;
                                    iVar8 = iVar5;
                                    iVar9 = q11;
                                    iVar10 = iVar;
                                    i24 = 8;
                                    i25 = 2;
                                    c10 = 1;
                                    i26 = i22;
                                } else {
                                    if (!z16) {
                                        if ((i43 || i44 || i45) && (!i43 || i44)) {
                                            if (!i43 && i44) {
                                                dVar.e(iVar5, iVar6, -dVar3.b(), 8);
                                                if (z11) {
                                                    dVar.h(q11, iVar, 0, 5);
                                                }
                                            } else if (i43 && i44) {
                                                e eVar6 = dVar2.f34125d.f34123b;
                                                e eVar7 = dVar3.f34125d.f34123b;
                                                e E = E();
                                                int i52 = 6;
                                                if (z21) {
                                                    if (i18 == 0) {
                                                        if (i21 == 0 && i23 == 0) {
                                                            i40 = 8;
                                                            i41 = 8;
                                                            z29 = false;
                                                            z24 = true;
                                                        } else {
                                                            i40 = 5;
                                                            i41 = 5;
                                                            z29 = true;
                                                            z24 = false;
                                                        }
                                                        if ((eVar6 instanceof t.a) || (eVar7 instanceof t.a)) {
                                                            i29 = i40;
                                                            z25 = z29;
                                                            i27 = 6;
                                                            z23 = false;
                                                            i28 = 4;
                                                        } else {
                                                            i29 = i40;
                                                            z25 = z29;
                                                            i27 = 6;
                                                            z23 = false;
                                                            i28 = i41;
                                                        }
                                                    } else {
                                                        if (i18 == 1) {
                                                            i27 = 6;
                                                            z23 = true;
                                                            i28 = 4;
                                                            z24 = false;
                                                        } else if (i18 != 3) {
                                                            i27 = 6;
                                                            z23 = false;
                                                            i28 = 4;
                                                            z24 = false;
                                                            z25 = false;
                                                            i29 = 5;
                                                        } else if (this.f34181u == -1) {
                                                            i27 = z17 ? z11 ? 5 : 4 : 8;
                                                            z23 = true;
                                                            i28 = 5;
                                                            z24 = true;
                                                        } else {
                                                            if (z15) {
                                                                if (i15 != 2 && i15 != 1) {
                                                                    i38 = 8;
                                                                    i39 = 5;
                                                                    i29 = i38;
                                                                    i28 = i39;
                                                                    i27 = 6;
                                                                    z23 = true;
                                                                }
                                                                i38 = 5;
                                                                i39 = 4;
                                                                i29 = i38;
                                                                i28 = i39;
                                                                i27 = 6;
                                                                z23 = true;
                                                            } else {
                                                                if (i21 > 0) {
                                                                    i27 = 6;
                                                                    z23 = true;
                                                                    i28 = 5;
                                                                } else if (i21 != 0 || i23 != 0) {
                                                                    i27 = 6;
                                                                    z23 = true;
                                                                    i28 = 4;
                                                                } else if (z17) {
                                                                    i29 = (eVar6 == E || eVar7 == E) ? 5 : 4;
                                                                    i27 = 6;
                                                                    z23 = true;
                                                                    i28 = 4;
                                                                } else {
                                                                    i27 = 6;
                                                                    z23 = true;
                                                                    i28 = 8;
                                                                }
                                                                z24 = true;
                                                            }
                                                            z24 = true;
                                                            z25 = true;
                                                        }
                                                        z25 = true;
                                                        i29 = 8;
                                                    }
                                                    if (z23 || iVar4 != iVar6 || eVar6 == E) {
                                                        z26 = z23;
                                                        z27 = true;
                                                    } else {
                                                        z26 = false;
                                                        z27 = false;
                                                    }
                                                    if (z25) {
                                                        iVar11 = iVar5;
                                                        eVar2 = E;
                                                        eVar3 = eVar6;
                                                        iVar12 = q11;
                                                        i30 = i18;
                                                        i31 = 8;
                                                        eVar4 = eVar7;
                                                    } else {
                                                        iVar11 = iVar5;
                                                        eVar2 = E;
                                                        i30 = i18;
                                                        eVar4 = eVar7;
                                                        i31 = 8;
                                                        eVar3 = eVar6;
                                                        iVar12 = q11;
                                                        dVar.c(q11, iVar4, dVar2.b(), f10, iVar6, iVar11, dVar3.b(), this.f34152f0 == 8 ? 4 : i27);
                                                    }
                                                    if (this.f34152f0 != i31) {
                                                        return;
                                                    }
                                                    if (z26) {
                                                        if (!z11 || iVar4 == iVar6 || z21) {
                                                            eVar5 = eVar3;
                                                        } else {
                                                            eVar5 = eVar3;
                                                            if ((eVar5 instanceof t.a) || (eVar4 instanceof t.a)) {
                                                                i37 = 6;
                                                                iVar14 = iVar12;
                                                                dVar.h(iVar14, iVar4, dVar2.b(), i37);
                                                                iVar13 = iVar11;
                                                                dVar.j(iVar13, iVar6, -dVar3.b(), i37);
                                                                i29 = i37;
                                                            }
                                                        }
                                                        i37 = i29;
                                                        iVar14 = iVar12;
                                                        dVar.h(iVar14, iVar4, dVar2.b(), i37);
                                                        iVar13 = iVar11;
                                                        dVar.j(iVar13, iVar6, -dVar3.b(), i37);
                                                        i29 = i37;
                                                    } else {
                                                        iVar13 = iVar11;
                                                        eVar5 = eVar3;
                                                        iVar14 = iVar12;
                                                    }
                                                    if (!z11 || !z18 || (eVar5 instanceof t.a) || (eVar4 instanceof t.a)) {
                                                        i32 = i28;
                                                        i33 = i29;
                                                        z28 = z27;
                                                    } else {
                                                        z28 = true;
                                                        i32 = 6;
                                                        i33 = 6;
                                                    }
                                                    if (z28) {
                                                        if (!z24 || (z17 && !z12)) {
                                                            i36 = i32;
                                                        } else {
                                                            if (eVar5 != eVar2 && eVar4 != eVar2) {
                                                                i52 = i32;
                                                            }
                                                            if ((eVar5 instanceof g) || (eVar4 instanceof g)) {
                                                                i52 = 5;
                                                            }
                                                            if ((eVar5 instanceof t.a) || (eVar4 instanceof t.a)) {
                                                                i52 = 5;
                                                            }
                                                            i36 = Math.max(z17 ? 5 : i52, i32);
                                                        }
                                                        if (z11) {
                                                            i36 = Math.min(i33, i36);
                                                            if (z15 && !z17 && (eVar5 == eVar2 || eVar4 == eVar2)) {
                                                                i36 = 4;
                                                            }
                                                        }
                                                        dVar.e(iVar14, iVar4, dVar2.b(), i36);
                                                        dVar.e(iVar13, iVar6, -dVar3.b(), i36);
                                                    }
                                                    if (z11) {
                                                        i34 = 8;
                                                        int b10 = iVar == iVar4 ? dVar2.b() : 0;
                                                        if (iVar4 != iVar) {
                                                            dVar.h(iVar14, iVar, b10, 5);
                                                        }
                                                    } else {
                                                        i34 = 8;
                                                    }
                                                    if (z11 && z21 && i12 == 0 && i23 == 0) {
                                                        if (z21 && i30 == 3) {
                                                            i35 = 0;
                                                        } else {
                                                            i35 = 0;
                                                            i34 = 5;
                                                        }
                                                        dVar.h(iVar13, iVar14, i35, i34);
                                                    }
                                                    if (z11 || !z22) {
                                                        return;
                                                    }
                                                    if (dVar3.f34125d != null) {
                                                        i42 = dVar3.b();
                                                        iVar15 = iVar2;
                                                    } else {
                                                        iVar15 = iVar2;
                                                        i42 = 0;
                                                    }
                                                    if (iVar6 != iVar15) {
                                                        dVar.h(iVar15, iVar13, i42, 5);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                i27 = 6;
                                                z23 = true;
                                                i28 = 4;
                                                z24 = false;
                                                z25 = true;
                                                i29 = 5;
                                                if (z23) {
                                                }
                                                z26 = z23;
                                                z27 = true;
                                                if (z25) {
                                                }
                                                if (this.f34152f0 != i31) {
                                                }
                                            }
                                        }
                                        iVar13 = iVar5;
                                        if (z11) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    iVar7 = iVar2;
                                    iVar8 = iVar5;
                                    iVar9 = q11;
                                    iVar10 = iVar;
                                    i26 = i22;
                                    i24 = 8;
                                    i25 = 2;
                                    c10 = 1;
                                }
                                if (i26 < i25 && z11 && z22) {
                                    dVar.h(iVar9, iVar10, 0, i24);
                                    boolean z30 = z10 || this.F.f34125d == null;
                                    if (!z10 && (dVar4 = this.F.f34125d) != null) {
                                        e eVar8 = dVar4.f34123b;
                                        if (eVar8.Q == 0.0f) {
                                            return;
                                        }
                                        b[] bVarArr = eVar8.M;
                                        b bVar4 = bVarArr[0];
                                        b bVar5 = b.MATCH_CONSTRAINT;
                                        if (bVar4 != bVar5 || bVarArr[c10] != bVar5) {
                                            return;
                                        }
                                    } else if (!z30) {
                                        return;
                                    }
                                    dVar.h(iVar7, iVar8, 0, i24);
                                    return;
                                }
                                return;
                            }
                            if (z11) {
                                dVar.e(q12, q11, i19, 8);
                            } else {
                                dVar.e(q12, q11, i19, 5);
                                dVar.j(q12, q11, i19, 8);
                            }
                            iVar4 = q13;
                            iVar5 = q12;
                            i23 = i49;
                        }
                        z21 = z20;
                        iVar6 = iVar3;
                        z22 = z13;
                        i22 = i46;
                        if (!z19) {
                        }
                        if (i26 < i25) {
                        }
                    }
                }
                iVar3 = q14;
                i20 = 8;
                if (!z20) {
                }
                z21 = z20;
                iVar6 = iVar3;
                z22 = z13;
                i22 = i46;
                if (!z19) {
                }
                if (i26 < i25) {
                }
            }
        }
        z20 = false;
        if (this.f34152f0 != 8) {
        }
        if (z19) {
        }
        iVar3 = q14;
        i20 = 8;
        if (!z20) {
        }
        z21 = z20;
        iVar6 = iVar3;
        z22 = z13;
        i22 = i46;
        if (!z19) {
        }
        if (i26 < i25) {
        }
    }

    public int A() {
        return this.f34184w[0];
    }

    public void A0(int i10) {
        this.O = i10;
        int i11 = this.Z;
        if (i10 < i11) {
            this.O = i11;
        }
    }

    public int B() {
        return this.f34142a0;
    }

    public void B0(int i10) {
        this.S = i10;
    }

    public int C() {
        return this.Z;
    }

    public void C0(int i10) {
        this.T = i10;
    }

    public e D(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.E).f34125d) != null && dVar2.f34125d == dVar) {
                return dVar2.f34123b;
            }
            return null;
        }
        d dVar3 = this.D;
        d dVar4 = dVar3.f34125d;
        if (dVar4 == null || dVar4.f34125d != dVar3) {
            return null;
        }
        return dVar4.f34123b;
    }

    public void D0(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.f34181u == -1) {
            if (z12 && !z13) {
                this.f34181u = 0;
            } else if (!z12 && z13) {
                this.f34181u = 1;
                if (this.R == -1) {
                    this.f34183v = 1.0f / this.f34183v;
                }
            }
        }
        if (this.f34181u == 0 && (!this.C.i() || !this.E.i())) {
            this.f34181u = 1;
        } else if (this.f34181u == 1 && (!this.B.i() || !this.D.i())) {
            this.f34181u = 0;
        }
        if (this.f34181u == -1 && (!this.C.i() || !this.E.i() || !this.B.i() || !this.D.i())) {
            if (this.C.i() && this.E.i()) {
                this.f34181u = 0;
            } else if (this.B.i() && this.D.i()) {
                this.f34183v = 1.0f / this.f34183v;
                this.f34181u = 1;
            }
        }
        if (this.f34181u == -1) {
            int i10 = this.f34169o;
            if (i10 > 0 && this.f34175r == 0) {
                this.f34181u = 0;
            } else {
                if (i10 != 0 || this.f34175r <= 0) {
                    return;
                }
                this.f34183v = 1.0f / this.f34183v;
                this.f34181u = 1;
            }
        }
    }

    public e E() {
        return this.N;
    }

    public void E0(boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean k10 = z10 & this.f34149e.k();
        boolean k11 = z11 & this.f34151f.k();
        u.j jVar = this.f34149e;
        int i12 = jVar.f34345h.f34309g;
        l lVar = this.f34151f;
        int i13 = lVar.f34345h.f34309g;
        int i14 = jVar.f34346i.f34309g;
        int i15 = lVar.f34346i.f34309g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (k10) {
            this.S = i12;
        }
        if (k11) {
            this.T = i13;
        }
        if (this.f34152f0 == 8) {
            this.O = 0;
            this.P = 0;
            return;
        }
        if (k10) {
            if (this.M[0] == b.FIXED && i17 < (i11 = this.O)) {
                i17 = i11;
            }
            this.O = i17;
            int i19 = this.Z;
            if (i17 < i19) {
                this.O = i19;
            }
        }
        if (k11) {
            if (this.M[1] == b.FIXED && i18 < (i10 = this.P)) {
                i18 = i10;
            }
            this.P = i18;
            int i20 = this.f34142a0;
            if (i18 < i20) {
                this.P = i20;
            }
        }
    }

    public e F(int i10) {
        d dVar;
        d dVar2;
        if (i10 != 0) {
            if (i10 == 1 && (dVar2 = (dVar = this.C).f34125d) != null && dVar2.f34125d == dVar) {
                return dVar2.f34123b;
            }
            return null;
        }
        d dVar3 = this.B;
        d dVar4 = dVar3.f34125d;
        if (dVar4 == null || dVar4.f34125d != dVar3) {
            return null;
        }
        return dVar4.f34123b;
    }

    public void F0(s.d dVar) {
        int y10 = dVar.y(this.B);
        int y11 = dVar.y(this.C);
        int y12 = dVar.y(this.D);
        int y13 = dVar.y(this.E);
        u.j jVar = this.f34149e;
        u.f fVar = jVar.f34345h;
        if (fVar.f34312j) {
            u.f fVar2 = jVar.f34346i;
            if (fVar2.f34312j) {
                y10 = fVar.f34309g;
                y12 = fVar2.f34309g;
            }
        }
        l lVar = this.f34151f;
        u.f fVar3 = lVar.f34345h;
        if (fVar3.f34312j) {
            u.f fVar4 = lVar.f34346i;
            if (fVar4.f34312j) {
                y11 = fVar3.f34309g;
                y13 = fVar4.f34309g;
            }
        }
        int i10 = y13 - y11;
        if (y12 - y10 < 0 || i10 < 0 || y10 == Integer.MIN_VALUE || y10 == Integer.MAX_VALUE || y11 == Integer.MIN_VALUE || y11 == Integer.MAX_VALUE || y12 == Integer.MIN_VALUE || y12 == Integer.MAX_VALUE || y13 == Integer.MIN_VALUE || y13 == Integer.MAX_VALUE) {
            y10 = 0;
            y13 = 0;
            y11 = 0;
            y12 = 0;
        }
        c0(y10, y11, y12, y13);
    }

    public int G() {
        return O() + this.O;
    }

    public m H(int i10) {
        if (i10 == 0) {
            return this.f34149e;
        }
        if (i10 == 1) {
            return this.f34151f;
        }
        return null;
    }

    public float I() {
        return this.f34146c0;
    }

    public int J() {
        return this.f34168n0;
    }

    public b K() {
        return this.M[1];
    }

    public int L() {
        int i10 = this.B != null ? this.C.f34126e : 0;
        return this.D != null ? i10 + this.E.f34126e : i10;
    }

    public int M() {
        return this.f34152f0;
    }

    public int N() {
        if (this.f34152f0 == 8) {
            return 0;
        }
        return this.O;
    }

    public int O() {
        e eVar = this.N;
        return (eVar == null || !(eVar instanceof f)) ? this.S : ((f) eVar).C0 + this.S;
    }

    public int P() {
        e eVar = this.N;
        return (eVar == null || !(eVar instanceof f)) ? this.T : ((f) eVar).D0 + this.T;
    }

    public boolean Q() {
        return this.f34186y;
    }

    public void R(d.b bVar, e eVar, d.b bVar2, int i10, int i11) {
        k(bVar).a(eVar.k(bVar2), i10, i11, true);
    }

    public boolean T() {
        d dVar = this.B;
        d dVar2 = dVar.f34125d;
        if (dVar2 != null && dVar2.f34125d == dVar) {
            return true;
        }
        d dVar3 = this.D;
        d dVar4 = dVar3.f34125d;
        return dVar4 != null && dVar4.f34125d == dVar3;
    }

    public boolean U() {
        return this.f34187z;
    }

    public boolean V() {
        d dVar = this.C;
        d dVar2 = dVar.f34125d;
        if (dVar2 != null && dVar2.f34125d == dVar) {
            return true;
        }
        d dVar3 = this.E;
        d dVar4 = dVar3.f34125d;
        return dVar4 != null && dVar4.f34125d == dVar3;
    }

    public void W() {
        this.B.k();
        this.C.k();
        this.D.k();
        this.E.k();
        this.F.k();
        this.G.k();
        this.H.k();
        this.I.k();
        this.N = null;
        this.f34185x = 0.0f;
        this.O = 0;
        this.P = 0;
        this.Q = 0.0f;
        this.R = -1;
        this.S = 0;
        this.T = 0;
        this.W = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        this.f34142a0 = 0;
        float f10 = f34140v0;
        this.f34144b0 = f10;
        this.f34146c0 = f10;
        b[] bVarArr = this.M;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f34148d0 = null;
        this.f34150e0 = 0;
        this.f34152f0 = 0;
        this.f34156h0 = null;
        this.f34158i0 = false;
        this.f34160j0 = false;
        this.f34166m0 = 0;
        this.f34168n0 = 0;
        this.f34170o0 = false;
        this.f34172p0 = false;
        float[] fArr = this.f34174q0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f34159j = -1;
        this.f34161k = -1;
        int[] iArr = this.f34184w;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f34163l = 0;
        this.f34165m = 0;
        this.f34173q = 1.0f;
        this.f34179t = 1.0f;
        this.f34171p = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f34177s = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.f34169o = 0;
        this.f34175r = 0;
        this.f34157i = false;
        this.f34181u = -1;
        this.f34183v = 1.0f;
        this.f34162k0 = false;
        this.f34164l0 = false;
        boolean[] zArr = this.f34153g;
        zArr[0] = true;
        zArr[1] = true;
        this.A = false;
        boolean[] zArr2 = this.L;
        zArr2[0] = false;
        zArr2[1] = false;
    }

    public void X(s.c cVar) {
        this.B.l(cVar);
        this.C.l(cVar);
        this.D.l(cVar);
        this.E.l(cVar);
        this.F.l(cVar);
        this.I.l(cVar);
        this.G.l(cVar);
        this.H.l(cVar);
    }

    public void Y(int i10) {
        this.Y = i10;
        this.f34186y = i10 > 0;
    }

    public void Z(Object obj) {
        this.f34148d0 = obj;
    }

    public void a0(String str) {
        this.f34154g0 = str;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0087 -> B:31:0x0088). Please report as a decompilation issue!!! */
    public void b0(String str) {
        float f10;
        int i10 = 0;
        if (str == null || str.length() == 0) {
            this.Q = 0.0f;
            return;
        }
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i11 = -1;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            i11 = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase("H") ? 1 : -1;
            r3 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 < 0 || indexOf2 >= length - 1) {
            String substring2 = str.substring(r3);
            if (substring2.length() > 0) {
                f10 = Float.parseFloat(substring2);
            }
            f10 = 0.0f;
        } else {
            String substring3 = str.substring(r3, indexOf2);
            String substring4 = str.substring(indexOf2 + 1);
            if (substring3.length() > 0 && substring4.length() > 0) {
                float parseFloat = Float.parseFloat(substring3);
                float parseFloat2 = Float.parseFloat(substring4);
                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                    f10 = i11 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                }
            }
            f10 = 0.0f;
        }
        i10 = (f10 > i10 ? 1 : (f10 == i10 ? 0 : -1));
        if (i10 > 0) {
            this.Q = f10;
            this.R = i11;
        }
    }

    public void c0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.S = i10;
        this.T = i11;
        if (this.f34152f0 == 8) {
            this.O = 0;
            this.P = 0;
            return;
        }
        b[] bVarArr = this.M;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i16 < (i15 = this.O)) {
            i16 = i15;
        }
        if (bVarArr[1] == bVar2 && i17 < (i14 = this.P)) {
            i17 = i14;
        }
        this.O = i16;
        this.P = i17;
        int i18 = this.f34142a0;
        if (i17 < i18) {
            this.P = i18;
        }
        int i19 = this.Z;
        if (i16 < i19) {
            this.O = i19;
        }
    }

    public void d0(boolean z10) {
        this.f34186y = z10;
    }

    boolean e() {
        return this instanceof g;
    }

    public void e0(int i10) {
        this.P = i10;
        int i11 = this.f34142a0;
        if (i10 < i11) {
            this.P = i11;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(s.d dVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z14;
        boolean z15;
        boolean z16;
        b bVar;
        boolean z17;
        s.i iVar;
        s.i iVar2;
        s.i iVar3;
        s.i iVar4;
        s.i iVar5;
        boolean z18;
        u.f fVar;
        s.d dVar2;
        s.i iVar6;
        s.i iVar7;
        s.i iVar8;
        int i14;
        int i15;
        int i16;
        boolean z19;
        boolean z20;
        d dVar3;
        boolean z21;
        s.i iVar9;
        s.i iVar10;
        int i17;
        e eVar;
        s.d dVar4;
        s.i iVar11;
        s.i iVar12;
        s.i iVar13;
        s.i iVar14;
        int i18;
        boolean T;
        boolean V;
        e eVar2 = this;
        s.i q10 = dVar.q(eVar2.B);
        s.i q11 = dVar.q(eVar2.D);
        s.i q12 = dVar.q(eVar2.C);
        s.i q13 = dVar.q(eVar2.E);
        s.i q14 = dVar.q(eVar2.F);
        boolean z22 = s.d.f33535r;
        u.j jVar = eVar2.f34149e;
        u.f fVar2 = jVar.f34345h;
        if (fVar2.f34312j && jVar.f34346i.f34312j) {
            l lVar = eVar2.f34151f;
            if (lVar.f34345h.f34312j && lVar.f34346i.f34312j) {
                dVar.f(q10, fVar2.f34309g);
                dVar.f(q11, eVar2.f34149e.f34346i.f34309g);
                dVar.f(q12, eVar2.f34151f.f34345h.f34309g);
                dVar.f(q13, eVar2.f34151f.f34346i.f34309g);
                dVar.f(q14, eVar2.f34151f.f34335k.f34309g);
                e eVar3 = eVar2.N;
                if (eVar3 != null) {
                    boolean z23 = eVar3 != null && eVar3.M[0] == b.WRAP_CONTENT;
                    boolean z24 = eVar3 != null && eVar3.M[1] == b.WRAP_CONTENT;
                    if (z23 && eVar2.f34153g[0] && !T()) {
                        dVar.h(dVar.q(eVar2.N.D), q11, 0, 8);
                    }
                    if (z24 && eVar2.f34153g[1] && !V()) {
                        dVar.h(dVar.q(eVar2.N.E), q13, 0, 8);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        e eVar4 = eVar2.N;
        if (eVar4 != null) {
            boolean z25 = eVar4 != null && eVar4.M[0] == b.WRAP_CONTENT;
            z10 = eVar4 != null && eVar4.M[1] == b.WRAP_CONTENT;
            if (eVar2.S(0)) {
                ((f) eVar2.N).J0(eVar2, 0);
                T = true;
            } else {
                T = T();
            }
            if (eVar2.S(1)) {
                ((f) eVar2.N).J0(eVar2, 1);
                V = true;
            } else {
                V = V();
            }
            if (!T && z25 && eVar2.f34152f0 != 8 && eVar2.B.f34125d == null && eVar2.D.f34125d == null) {
                dVar.h(dVar.q(eVar2.N.D), q11, 0, 1);
            }
            if (!V && z10 && eVar2.f34152f0 != 8 && eVar2.C.f34125d == null && eVar2.E.f34125d == null && eVar2.F == null) {
                dVar.h(dVar.q(eVar2.N.E), q13, 0, 1);
            }
            z11 = z25;
            z13 = T;
            z12 = V;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            z13 = false;
        }
        int i19 = eVar2.O;
        int i20 = eVar2.Z;
        if (i19 >= i20) {
            i20 = i19;
        }
        int i21 = eVar2.P;
        int i22 = eVar2.f34142a0;
        if (i21 >= i22) {
            i22 = i21;
        }
        b[] bVarArr = eVar2.M;
        b bVar2 = bVarArr[0];
        b bVar3 = b.MATCH_CONSTRAINT;
        boolean z26 = bVar2 != bVar3;
        b bVar4 = bVarArr[1];
        boolean z27 = bVar4 != bVar3;
        int i23 = eVar2.R;
        eVar2.f34181u = i23;
        int i24 = i20;
        float f10 = eVar2.Q;
        eVar2.f34183v = f10;
        int i25 = i22;
        int i26 = eVar2.f34163l;
        int i27 = eVar2.f34165m;
        if (f10 <= 0.0f || eVar2.f34152f0 == 8) {
            i10 = i27;
            i11 = i26;
            i12 = i24;
            i13 = i25;
            z14 = false;
        } else {
            if (bVar2 == bVar3 && i26 == 0) {
                i26 = 3;
            }
            if (bVar4 == bVar3 && i27 == 0) {
                i27 = 3;
            }
            if (bVar2 == bVar3 && bVar4 == bVar3 && i26 == 3 && i27 == 3) {
                eVar2.D0(z11, z10, z26, z27);
            } else if (bVar2 == bVar3 && i26 == 3) {
                eVar2.f34181u = 0;
                i12 = (int) (f10 * i21);
                i10 = i27;
                if (bVar4 != bVar3) {
                    i13 = i25;
                    z14 = false;
                    i11 = 4;
                } else {
                    i11 = i26;
                    i13 = i25;
                    z14 = true;
                }
            } else if (bVar4 == bVar3 && i27 == 3) {
                eVar2.f34181u = 1;
                if (i23 == -1) {
                    eVar2.f34183v = 1.0f / f10;
                }
                i13 = (int) (eVar2.f34183v * i19);
                if (bVar2 != bVar3) {
                    i11 = i26;
                    i12 = i24;
                    z14 = false;
                    i10 = 4;
                } else {
                    i10 = i27;
                    i11 = i26;
                    i12 = i24;
                    z14 = true;
                }
            }
            i10 = i27;
            i11 = i26;
            i12 = i24;
            i13 = i25;
            z14 = true;
        }
        int[] iArr = eVar2.f34167n;
        iArr[0] = i11;
        iArr[1] = i10;
        eVar2.f34157i = z14;
        if (z14 && ((i18 = eVar2.f34181u) == 0 || i18 == -1)) {
            z15 = true;
            b bVar5 = eVar2.M[0];
            b bVar6 = b.WRAP_CONTENT;
            boolean z28 = bVar5 != bVar6 && (eVar2 instanceof f);
            int i28 = !z28 ? 0 : i12;
            boolean z29 = !eVar2.I.i();
            boolean[] zArr = eVar2.L;
            boolean z30 = zArr[0];
            boolean z31 = zArr[1];
            if (eVar2.f34159j == 2) {
                u.j jVar2 = eVar2.f34149e;
                u.f fVar3 = jVar2.f34345h;
                if (fVar3.f34312j && jVar2.f34346i.f34312j) {
                    dVar.f(q10, fVar3.f34309g);
                    dVar.f(q11, eVar2.f34149e.f34346i.f34309g);
                    if (eVar2.N != null && z11 && eVar2.f34153g[0] && !T()) {
                        dVar.h(dVar.q(eVar2.N.D), q11, 0, 8);
                    }
                    z16 = z10;
                    bVar = bVar6;
                    z17 = z14;
                    z18 = z11;
                    iVar4 = q11;
                    iVar5 = q10;
                    iVar = q14;
                    iVar2 = q13;
                    iVar3 = q12;
                    l lVar2 = eVar2.f34151f;
                    fVar = lVar2.f34345h;
                    if (fVar.f34312j || !lVar2.f34346i.f34312j) {
                        dVar2 = dVar;
                        iVar6 = iVar;
                        iVar7 = iVar2;
                        iVar8 = iVar3;
                        i14 = 8;
                        i15 = 0;
                        i16 = 1;
                        z19 = true;
                    } else {
                        dVar2 = dVar;
                        iVar8 = iVar3;
                        dVar2.f(iVar8, fVar.f34309g);
                        iVar7 = iVar2;
                        dVar2.f(iVar7, eVar2.f34151f.f34346i.f34309g);
                        iVar6 = iVar;
                        dVar2.f(iVar6, eVar2.f34151f.f34335k.f34309g);
                        e eVar5 = eVar2.N;
                        if (eVar5 == null || z12 || !z16) {
                            i14 = 8;
                            i15 = 0;
                            i16 = 1;
                        } else {
                            i16 = 1;
                            if (eVar2.f34153g[1]) {
                                i14 = 8;
                                i15 = 0;
                                dVar2.h(dVar2.q(eVar5.E), iVar7, 0, 8);
                            } else {
                                i14 = 8;
                                i15 = 0;
                            }
                        }
                        z19 = false;
                    }
                    if (eVar2.f34161k != 2 && z19) {
                        z20 = eVar2.M[i16] != bVar && (eVar2 instanceof f);
                        if (z20) {
                            i13 = 0;
                        }
                        boolean z32 = !z17 && ((i17 = eVar2.f34181u) == i16 || i17 == -1);
                        e eVar6 = eVar2.N;
                        s.i q15 = eVar6 == null ? dVar2.q(eVar6.E) : null;
                        e eVar7 = eVar2.N;
                        s.i q16 = eVar7 != null ? dVar2.q(eVar7.C) : null;
                        if (eVar2.Y <= 0 || eVar2.f34152f0 == i14) {
                            dVar2.e(iVar6, iVar8, l(), i14);
                            dVar3 = eVar2.F.f34125d;
                            if (dVar3 == null) {
                                dVar2.e(iVar6, dVar2.q(dVar3), i15, i14);
                                if (z16) {
                                    dVar2.h(q15, dVar2.q(eVar2.E), i15, 5);
                                }
                                z21 = false;
                                boolean z33 = z18;
                                iVar9 = iVar7;
                                iVar10 = iVar8;
                                h(dVar, false, z16, z33, eVar2.f34153g[i16], q16, q15, eVar2.M[i16], z20, eVar2.C, eVar2.E, eVar2.T, i13, eVar2.f34142a0, eVar2.f34184w[i16], eVar2.f34146c0, z32, z12, z13, z31, i10, i11, eVar2.f34175r, eVar2.f34177s, eVar2.f34179t, z21);
                            } else if (eVar2.f34152f0 == i14) {
                                dVar2.e(iVar6, iVar8, i15, i14);
                            }
                        }
                        z21 = z29;
                        boolean z332 = z18;
                        iVar9 = iVar7;
                        iVar10 = iVar8;
                        h(dVar, false, z16, z332, eVar2.f34153g[i16], q16, q15, eVar2.M[i16], z20, eVar2.C, eVar2.E, eVar2.T, i13, eVar2.f34142a0, eVar2.f34184w[i16], eVar2.f34146c0, z32, z12, z13, z31, i10, i11, eVar2.f34175r, eVar2.f34177s, eVar2.f34179t, z21);
                    } else {
                        iVar9 = iVar7;
                        iVar10 = iVar8;
                    }
                    if (z17) {
                        eVar = this;
                        int i29 = eVar.f34181u;
                        float f11 = eVar.f34183v;
                        if (i29 == 1) {
                            dVar4 = dVar;
                            iVar11 = iVar9;
                            iVar12 = iVar10;
                            iVar13 = iVar4;
                            iVar14 = iVar5;
                        } else {
                            dVar4 = dVar;
                            iVar11 = iVar4;
                            iVar12 = iVar5;
                            iVar13 = iVar9;
                            iVar14 = iVar10;
                        }
                        dVar4.k(iVar11, iVar12, iVar13, iVar14, f11, 8);
                    } else {
                        eVar = this;
                    }
                    if (eVar.I.i()) {
                        dVar.b(eVar, eVar.I.f().d(), (float) Math.toRadians(eVar.f34185x + 90.0f), eVar.I.b());
                        return;
                    }
                    return;
                }
                e eVar8 = eVar2.N;
                s.i q17 = eVar8 != null ? dVar.q(eVar8.D) : null;
                e eVar9 = eVar2.N;
                z18 = z11;
                iVar4 = q11;
                iVar5 = q10;
                z16 = z10;
                iVar = q14;
                iVar2 = q13;
                iVar3 = q12;
                bVar = bVar6;
                z17 = z14;
                h(dVar, true, z18, z16, eVar2.f34153g[0], eVar9 != null ? dVar.q(eVar9.B) : null, q17, eVar2.M[0], z28, eVar2.B, eVar2.D, eVar2.S, i28, eVar2.Z, eVar2.f34184w[0], eVar2.f34144b0, z15, z13, z12, z30, i11, i10, eVar2.f34169o, eVar2.f34171p, eVar2.f34173q, z29);
            } else {
                z16 = z10;
                bVar = bVar6;
                z17 = z14;
                iVar = q14;
                iVar2 = q13;
                iVar3 = q12;
                iVar4 = q11;
                iVar5 = q10;
                z18 = z11;
            }
            eVar2 = this;
            l lVar22 = eVar2.f34151f;
            fVar = lVar22.f34345h;
            if (fVar.f34312j) {
            }
            dVar2 = dVar;
            iVar6 = iVar;
            iVar7 = iVar2;
            iVar8 = iVar3;
            i14 = 8;
            i15 = 0;
            i16 = 1;
            z19 = true;
            if (eVar2.f34161k != 2) {
                if (eVar2.M[i16] != bVar) {
                }
                if (z20) {
                }
                if (z17) {
                }
                e eVar62 = eVar2.N;
                if (eVar62 == null) {
                }
                e eVar72 = eVar2.N;
                if (eVar72 != null) {
                }
                if (eVar2.Y <= 0) {
                }
                dVar2.e(iVar6, iVar8, l(), i14);
                dVar3 = eVar2.F.f34125d;
                if (dVar3 == null) {
                }
            }
            iVar9 = iVar7;
            iVar10 = iVar8;
            if (z17) {
            }
            if (eVar.I.i()) {
            }
        }
        z15 = false;
        b bVar52 = eVar2.M[0];
        b bVar62 = b.WRAP_CONTENT;
        if (bVar52 != bVar62) {
        }
        if (!z28) {
        }
        boolean z292 = !eVar2.I.i();
        boolean[] zArr2 = eVar2.L;
        boolean z302 = zArr2[0];
        boolean z312 = zArr2[1];
        if (eVar2.f34159j == 2) {
        }
        eVar2 = this;
        l lVar222 = eVar2.f34151f;
        fVar = lVar222.f34345h;
        if (fVar.f34312j) {
        }
        dVar2 = dVar;
        iVar6 = iVar;
        iVar7 = iVar2;
        iVar8 = iVar3;
        i14 = 8;
        i15 = 0;
        i16 = 1;
        z19 = true;
        if (eVar2.f34161k != 2) {
        }
        iVar9 = iVar7;
        iVar10 = iVar8;
        if (z17) {
        }
        if (eVar.I.i()) {
        }
    }

    public void f0(float f10) {
        this.f34144b0 = f10;
    }

    public boolean g() {
        return this.f34152f0 != 8;
    }

    public void g0(int i10) {
        this.f34166m0 = i10;
    }

    public void h0(int i10, int i11) {
        this.S = i10;
        int i12 = i11 - i10;
        this.O = i12;
        int i13 = this.Z;
        if (i12 < i13) {
            this.O = i13;
        }
    }

    public void i(e eVar, float f10, int i10) {
        d.b bVar = d.b.CENTER;
        R(bVar, eVar, bVar, i10, 0);
        this.f34185x = f10;
    }

    public void i0(b bVar) {
        this.M[0] = bVar;
    }

    public void j(s.d dVar) {
        dVar.q(this.B);
        dVar.q(this.C);
        dVar.q(this.D);
        dVar.q(this.E);
        if (this.Y > 0) {
            dVar.q(this.F);
        }
    }

    public void j0(int i10, int i11, int i12, float f10) {
        this.f34163l = i10;
        this.f34169o = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.f34171p = i12;
        this.f34173q = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f34163l = 2;
    }

    public d k(d.b bVar) {
        switch (a.f34188a[bVar.ordinal()]) {
            case 1:
                return this.B;
            case 2:
                return this.C;
            case 3:
                return this.D;
            case 4:
                return this.E;
            case 5:
                return this.F;
            case 6:
                return this.I;
            case 7:
                return this.G;
            case 8:
                return this.H;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public void k0(float f10) {
        this.f34174q0[0] = f10;
    }

    public int l() {
        return this.Y;
    }

    protected void l0(int i10, boolean z10) {
        this.L[i10] = z10;
    }

    public float m(int i10) {
        if (i10 == 0) {
            return this.f34144b0;
        }
        if (i10 == 1) {
            return this.f34146c0;
        }
        return -1.0f;
    }

    public void m0(boolean z10) {
        this.f34187z = z10;
    }

    public int n() {
        return P() + this.P;
    }

    public void n0(int i10) {
        this.f34184w[1] = i10;
    }

    public Object o() {
        return this.f34148d0;
    }

    public void o0(int i10) {
        this.f34184w[0] = i10;
    }

    public String p() {
        return this.f34154g0;
    }

    public void p0(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f34142a0 = i10;
    }

    public b q(int i10) {
        if (i10 == 0) {
            return w();
        }
        if (i10 == 1) {
            return K();
        }
        return null;
    }

    public void q0(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.Z = i10;
    }

    public float r() {
        return this.Q;
    }

    public void r0(int i10, int i11) {
        this.S = i10;
        this.T = i11;
    }

    public int s() {
        return this.R;
    }

    public void s0(e eVar) {
        this.N = eVar;
    }

    public int t() {
        if (this.f34152f0 == 8) {
            return 0;
        }
        return this.P;
    }

    public void t0(float f10) {
        this.f34146c0 = f10;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (this.f34156h0 != null) {
            str = "type: " + this.f34156h0 + " ";
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.f34154g0 != null) {
            str2 = "id: " + this.f34154g0 + " ";
        }
        sb2.append(str2);
        sb2.append("(");
        sb2.append(this.S);
        sb2.append(", ");
        sb2.append(this.T);
        sb2.append(") - (");
        sb2.append(this.O);
        sb2.append(" x ");
        sb2.append(this.P);
        sb2.append(")");
        return sb2.toString();
    }

    public float u() {
        return this.f34144b0;
    }

    public void u0(int i10) {
        this.f34168n0 = i10;
    }

    public int v() {
        return this.f34166m0;
    }

    public void v0(int i10, int i11) {
        this.T = i10;
        int i12 = i11 - i10;
        this.P = i12;
        int i13 = this.f34142a0;
        if (i12 < i13) {
            this.P = i13;
        }
    }

    public b w() {
        return this.M[0];
    }

    public void w0(b bVar) {
        this.M[1] = bVar;
    }

    public int x() {
        d dVar = this.B;
        int i10 = dVar != null ? dVar.f34126e : 0;
        d dVar2 = this.D;
        return dVar2 != null ? i10 + dVar2.f34126e : i10;
    }

    public void x0(int i10, int i11, int i12, float f10) {
        this.f34165m = i10;
        this.f34175r = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.f34177s = i12;
        this.f34179t = f10;
        if (f10 <= 0.0f || f10 >= 1.0f || i10 != 0) {
            return;
        }
        this.f34165m = 2;
    }

    public int y(int i10) {
        if (i10 == 0) {
            return N();
        }
        if (i10 == 1) {
            return t();
        }
        return 0;
    }

    public void y0(float f10) {
        this.f34174q0[1] = f10;
    }

    public int z() {
        return this.f34184w[1];
    }

    public void z0(int i10) {
        this.f34152f0 = i10;
    }
}
