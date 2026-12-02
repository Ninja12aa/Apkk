package n;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.analyzer.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import n.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e {
    public static float K0 = 0.5f;
    int A0;
    boolean B0;
    boolean C0;
    public float[] D0;
    protected e[] E0;
    protected e[] F0;
    e G0;
    e H0;
    public int I0;
    public int J0;
    private boolean K;
    public d V;
    public d[] W;
    protected ArrayList X;
    private boolean[] Y;
    public b[] Z;

    /* renamed from: a0, reason: collision with root package name */
    public e f13772a0;

    /* renamed from: b0, reason: collision with root package name */
    int f13774b0;

    /* renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.b f13775c;

    /* renamed from: c0, reason: collision with root package name */
    int f13776c0;

    /* renamed from: d, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.b f13777d;

    /* renamed from: d0, reason: collision with root package name */
    public float f13778d0;

    /* renamed from: e0, reason: collision with root package name */
    protected int f13780e0;

    /* renamed from: f0, reason: collision with root package name */
    protected int f13782f0;

    /* renamed from: g0, reason: collision with root package name */
    protected int f13784g0;

    /* renamed from: h0, reason: collision with root package name */
    int f13786h0;

    /* renamed from: i0, reason: collision with root package name */
    int f13788i0;

    /* renamed from: j0, reason: collision with root package name */
    protected int f13790j0;

    /* renamed from: k0, reason: collision with root package name */
    protected int f13792k0;

    /* renamed from: l0, reason: collision with root package name */
    int f13794l0;

    /* renamed from: m0, reason: collision with root package name */
    protected int f13796m0;

    /* renamed from: n0, reason: collision with root package name */
    protected int f13798n0;

    /* renamed from: o, reason: collision with root package name */
    public String f13799o;

    /* renamed from: o0, reason: collision with root package name */
    float f13800o0;

    /* renamed from: p0, reason: collision with root package name */
    float f13802p0;

    /* renamed from: q0, reason: collision with root package name */
    private Object f13804q0;

    /* renamed from: r0, reason: collision with root package name */
    private int f13806r0;

    /* renamed from: s0, reason: collision with root package name */
    private int f13808s0;

    /* renamed from: t0, reason: collision with root package name */
    private boolean f13810t0;

    /* renamed from: u0, reason: collision with root package name */
    private String f13812u0;

    /* renamed from: v0, reason: collision with root package name */
    private String f13814v0;

    /* renamed from: w0, reason: collision with root package name */
    boolean f13816w0;

    /* renamed from: x0, reason: collision with root package name */
    boolean f13818x0;

    /* renamed from: y0, reason: collision with root package name */
    boolean f13820y0;

    /* renamed from: z0, reason: collision with root package name */
    int f13822z0;

    /* renamed from: a, reason: collision with root package name */
    public boolean f13771a = false;

    /* renamed from: b, reason: collision with root package name */
    public n[] f13773b = new n[2];

    /* renamed from: e, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.j f13779e = null;

    /* renamed from: f, reason: collision with root package name */
    public androidx.constraintlayout.core.widgets.analyzer.l f13781f = null;

    /* renamed from: g, reason: collision with root package name */
    public boolean[] f13783g = {true, true};

    /* renamed from: h, reason: collision with root package name */
    boolean f13785h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13787i = true;

    /* renamed from: j, reason: collision with root package name */
    private boolean f13789j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13791k = true;

    /* renamed from: l, reason: collision with root package name */
    private int f13793l = -1;

    /* renamed from: m, reason: collision with root package name */
    private int f13795m = -1;

    /* renamed from: n, reason: collision with root package name */
    public m.a f13797n = new m.a(this);

    /* renamed from: p, reason: collision with root package name */
    private boolean f13801p = false;

    /* renamed from: q, reason: collision with root package name */
    private boolean f13803q = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f13805r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f13807s = false;

    /* renamed from: t, reason: collision with root package name */
    public int f13809t = -1;

    /* renamed from: u, reason: collision with root package name */
    public int f13811u = -1;

    /* renamed from: v, reason: collision with root package name */
    private int f13813v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f13815w = 0;

    /* renamed from: x, reason: collision with root package name */
    public int f13817x = 0;

    /* renamed from: y, reason: collision with root package name */
    public int[] f13819y = new int[2];

    /* renamed from: z, reason: collision with root package name */
    public int f13821z = 0;
    public int A = 0;
    public float B = 1.0f;
    public int C = 0;
    public int D = 0;
    public float E = 1.0f;
    int F = -1;
    float G = 1.0f;
    private int[] H = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    private float I = 0.0f;
    private boolean J = false;
    private boolean L = false;
    private int M = 0;
    private int N = 0;
    public d O = new d(this, d.b.LEFT);
    public d P = new d(this, d.b.TOP);
    public d Q = new d(this, d.b.RIGHT);
    public d R = new d(this, d.b.BOTTOM);
    public d S = new d(this, d.b.BASELINE);
    d T = new d(this, d.b.CENTER_X);
    d U = new d(this, d.b.CENTER_Y);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13823a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f13824b;

        static {
            int[] iArr = new int[b.values().length];
            f13824b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13824b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13824b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13824b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[d.b.values().length];
            f13823a = iArr2;
            try {
                iArr2[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13823a[d.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13823a[d.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13823a[d.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13823a[d.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13823a[d.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13823a[d.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13823a[d.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13823a[d.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.CENTER);
        this.V = dVar;
        this.W = new d[]{this.O, this.Q, this.P, this.R, this.S, dVar};
        this.X = new ArrayList();
        this.Y = new boolean[2];
        b bVar = b.FIXED;
        this.Z = new b[]{bVar, bVar};
        this.f13772a0 = null;
        this.f13774b0 = 0;
        this.f13776c0 = 0;
        this.f13778d0 = 0.0f;
        this.f13780e0 = -1;
        this.f13782f0 = 0;
        this.f13784g0 = 0;
        this.f13786h0 = 0;
        this.f13788i0 = 0;
        this.f13790j0 = 0;
        this.f13792k0 = 0;
        this.f13794l0 = 0;
        float f6 = K0;
        this.f13800o0 = f6;
        this.f13802p0 = f6;
        this.f13806r0 = 0;
        this.f13808s0 = 0;
        this.f13810t0 = false;
        this.f13812u0 = null;
        this.f13814v0 = null;
        this.f13820y0 = false;
        this.f13822z0 = 0;
        this.A0 = 0;
        this.D0 = new float[]{-1.0f, -1.0f};
        this.E0 = new e[]{null, null};
        this.F0 = new e[]{null, null};
        this.G0 = null;
        this.H0 = null;
        this.I0 = -1;
        this.J0 = -1;
        d();
    }

    private void P(StringBuilder sb, String str, int i6, int i7, int i8, int i9, int i10, int i11, float f6, float f7) {
        sb.append(str);
        sb.append(" :  {\n");
        y0(sb, "      size", i6, 0);
        y0(sb, "      min", i7, 0);
        y0(sb, "      max", i8, Integer.MAX_VALUE);
        y0(sb, "      matchMin", i10, 0);
        y0(sb, "      matchDef", i11, 0);
        x0(sb, "      matchPercent", f6, 1.0f);
        sb.append("    },\n");
    }

    private void Q(StringBuilder sb, String str, d dVar) {
        if (dVar.f13756f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(dVar.f13756f);
        sb.append("'");
        if (dVar.f13758h != Integer.MIN_VALUE || dVar.f13757g != 0) {
            sb.append(",");
            sb.append(dVar.f13757g);
            if (dVar.f13758h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(dVar.f13758h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    private void d() {
        this.X.add(this.O);
        this.X.add(this.P);
        this.X.add(this.Q);
        this.X.add(this.R);
        this.X.add(this.T);
        this.X.add(this.U);
        this.X.add(this.V);
        this.X.add(this.S);
    }

    private boolean f0(int i6) {
        d dVar;
        d dVar2;
        int i7 = i6 * 2;
        d[] dVarArr = this.W;
        d dVar3 = dVarArr[i7];
        d dVar4 = dVar3.f13756f;
        if (dVar4 != null && dVar4.f13756f != dVar3 && (dVar2 = (dVar = dVarArr[i7 + 1]).f13756f) != null && dVar2.f13756f == dVar) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0557 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x051f A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void i(LinearSystem linearSystem, boolean z6, boolean z7, boolean z8, boolean z9, androidx.constraintlayout.core.f fVar, androidx.constraintlayout.core.f fVar2, b bVar, boolean z10, d dVar, d dVar2, int i6, int i7, int i8, int i9, float f6, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i10, int i11, int i12, int i13, float f7, boolean z16) {
        int i14;
        boolean z17;
        int i15;
        int i16;
        int i17;
        androidx.constraintlayout.core.f fVar3;
        int i18;
        int i19;
        androidx.constraintlayout.core.f fVar4;
        int i20;
        androidx.constraintlayout.core.f fVar5;
        int i21;
        boolean z18;
        boolean z19;
        int i22;
        androidx.constraintlayout.core.f q6;
        androidx.constraintlayout.core.f q7;
        androidx.constraintlayout.core.f fVar6;
        int i23;
        char c7;
        int i24;
        d dVar3;
        boolean z20;
        androidx.constraintlayout.core.f fVar7;
        androidx.constraintlayout.core.f fVar8;
        androidx.constraintlayout.core.f fVar9;
        androidx.constraintlayout.core.f fVar10;
        boolean z21;
        boolean z22;
        int i25;
        int i26;
        int i27;
        boolean z23;
        boolean z24;
        e eVar;
        androidx.constraintlayout.core.f fVar11;
        androidx.constraintlayout.core.f fVar12;
        e eVar2;
        e eVar3;
        boolean z25;
        int i28;
        boolean z26;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        boolean z27;
        boolean z28;
        e eVar4;
        int i37;
        e eVar5;
        LinearSystem linearSystem2 = linearSystem;
        androidx.constraintlayout.core.f q8 = linearSystem2.q(dVar);
        androidx.constraintlayout.core.f q9 = linearSystem2.q(dVar2);
        androidx.constraintlayout.core.f q10 = linearSystem2.q(dVar.j());
        androidx.constraintlayout.core.f q11 = linearSystem2.q(dVar2.j());
        LinearSystem.w();
        boolean o6 = dVar.o();
        boolean o7 = dVar2.o();
        boolean o8 = this.V.o();
        int i38 = o7 ? (o6 ? 1 : 0) + 1 : o6 ? 1 : 0;
        if (o8) {
            i38++;
        }
        int i39 = z11 ? 3 : i10;
        int i40 = a.f13824b[bVar.ordinal()];
        if (i40 == 1 || i40 == 2 || i40 == 3 || i40 != 4) {
            i14 = i39;
        } else {
            i14 = i39;
            if (i14 != 4) {
                z17 = true;
                i15 = this.f13793l;
                if (i15 != -1 && z6) {
                    this.f13793l = -1;
                    i7 = i15;
                    z17 = false;
                }
                i16 = this.f13795m;
                if (i16 != -1 || z6) {
                    i16 = i7;
                } else {
                    this.f13795m = -1;
                    z17 = false;
                }
                int i41 = i16;
                if (this.f13808s0 != 8) {
                    i17 = 0;
                    z17 = false;
                } else {
                    i17 = i41;
                }
                if (z16) {
                    fVar3 = q11;
                    i18 = 8;
                } else {
                    if (!o6 && !o7 && !o8) {
                        linearSystem2.f(q8, i6);
                    } else if (o6 && !o7) {
                        fVar3 = q11;
                        i18 = 8;
                        linearSystem2.e(q8, q10, dVar.f(), 8);
                    }
                    fVar3 = q11;
                    i18 = 8;
                }
                if (z17) {
                    if (z10) {
                        linearSystem2.e(q9, q8, 0, 3);
                        if (i8 > 0) {
                            linearSystem2.h(q9, q8, i8, 8);
                        }
                        if (i9 < Integer.MAX_VALUE) {
                            linearSystem2.j(q9, q8, i9, 8);
                        }
                    } else {
                        linearSystem2.e(q9, q8, i17, i18);
                    }
                    i22 = i13;
                    fVar4 = q9;
                    i20 = i38;
                    z18 = z17;
                    fVar5 = fVar3;
                    z19 = z9;
                } else {
                    if (i38 == 2 || z11 || !(i14 == 1 || i14 == 0)) {
                        int i42 = i12 == -2 ? i17 : i12;
                        int i43 = i13 == -2 ? i17 : i13;
                        if (i17 > 0 && i14 != 1) {
                            i17 = 0;
                        }
                        if (i42 > 0) {
                            linearSystem2.h(q9, q8, i42, 8);
                            i17 = Math.max(i17, i42);
                        }
                        if (i43 > 0) {
                            if (!z7 || i14 != 1) {
                                linearSystem2.j(q9, q8, i43, 8);
                            }
                            i17 = Math.min(i17, i43);
                        }
                        if (i14 == 1) {
                            if (z7) {
                                linearSystem2.e(q9, q8, i17, 8);
                            } else if (z13) {
                                linearSystem2.e(q9, q8, i17, 5);
                                linearSystem2.j(q9, q8, i17, 8);
                            } else {
                                linearSystem2.e(q9, q8, i17, 5);
                                linearSystem2.j(q9, q8, i17, 8);
                            }
                            fVar4 = q9;
                            z18 = z17;
                            fVar5 = fVar3;
                            z19 = z9;
                            i21 = i42;
                            i22 = i43;
                            i20 = i38;
                        } else {
                            if (i14 == 2) {
                                d.b k6 = dVar.k();
                                d.b bVar2 = d.b.TOP;
                                if (k6 != bVar2 && dVar.k() != d.b.BOTTOM) {
                                    q6 = linearSystem2.q(this.f13772a0.o(d.b.LEFT));
                                    q7 = linearSystem2.q(this.f13772a0.o(d.b.RIGHT));
                                } else {
                                    q6 = linearSystem2.q(this.f13772a0.o(bVar2));
                                    q7 = linearSystem2.q(this.f13772a0.o(d.b.BOTTOM));
                                }
                                androidx.constraintlayout.core.f fVar13 = q7;
                                fVar4 = q9;
                                i19 = i43;
                                i20 = i38;
                                fVar5 = fVar3;
                                linearSystem2.d(linearSystem2.r().k(fVar4, q8, fVar13, q6, f7));
                                if (z7) {
                                    z17 = false;
                                }
                                i21 = i42;
                                z18 = z17;
                                z19 = z9;
                            } else {
                                i19 = i43;
                                fVar4 = q9;
                                i20 = i38;
                                fVar5 = fVar3;
                                i21 = i42;
                                z18 = z17;
                                z19 = true;
                            }
                            i22 = i19;
                        }
                        if (!z16) {
                            fVar6 = fVar2;
                            i23 = 8;
                            c7 = 1;
                            i24 = 2;
                        } else if (z13) {
                            fVar6 = fVar2;
                            i24 = 2;
                            i23 = 8;
                            c7 = 1;
                        } else {
                            if (o6 || o7 || o8) {
                                if (o6 && !o7) {
                                    i37 = (z7 && (dVar.f13756f.f13754d instanceof n.a)) ? 8 : 5;
                                    z26 = z7;
                                    fVar11 = fVar5;
                                    if (z26) {
                                    }
                                } else if (!o6 && o7) {
                                    linearSystem2.e(fVar4, fVar5, -dVar2.f(), 8);
                                    if (z7) {
                                        if (this.f13789j && q8.f1957j && (eVar4 = this.f13772a0) != null) {
                                            f fVar14 = (f) eVar4;
                                            if (z6) {
                                                fVar14.z1(dVar);
                                            } else {
                                                fVar14.E1(dVar);
                                            }
                                        } else {
                                            i31 = 5;
                                            linearSystem2.h(q8, fVar, 0, 5);
                                            fVar11 = fVar5;
                                            z26 = z7;
                                            i37 = i31;
                                            if (z26) {
                                            }
                                        }
                                    }
                                } else if (o6 && o7) {
                                    e eVar6 = dVar.f13756f.f13754d;
                                    e eVar7 = dVar2.f13756f.f13754d;
                                    e K = K();
                                    int i44 = 6;
                                    if (z18) {
                                        if (i14 == 0) {
                                            if (i22 != 0 || i21 != 0) {
                                                i35 = 5;
                                                i36 = 5;
                                                z27 = true;
                                                z28 = false;
                                                z21 = true;
                                            } else if (q10.f1957j && fVar5.f1957j) {
                                                linearSystem2.e(q8, q10, dVar.f(), 8);
                                                linearSystem2.e(fVar4, fVar5, -dVar2.f(), 8);
                                                return;
                                            } else {
                                                i35 = 8;
                                                i36 = 8;
                                                z27 = false;
                                                z28 = true;
                                                z21 = false;
                                            }
                                            if ((eVar6 instanceof n.a) || (eVar7 instanceof n.a)) {
                                                androidx.constraintlayout.core.f fVar15 = fVar5;
                                                fVar7 = q8;
                                                fVar8 = fVar15;
                                                z22 = z27;
                                                z23 = z28;
                                                z20 = true;
                                                i27 = 4;
                                            } else {
                                                androidx.constraintlayout.core.f fVar16 = fVar5;
                                                fVar7 = q8;
                                                fVar8 = fVar16;
                                                i27 = i36;
                                                z22 = z27;
                                                z23 = z28;
                                                z20 = true;
                                            }
                                            i26 = i35;
                                            fVar9 = q10;
                                            i25 = 6;
                                        } else {
                                            if (i14 == 2) {
                                                if ((eVar6 instanceof n.a) || (eVar7 instanceof n.a)) {
                                                    androidx.constraintlayout.core.f fVar17 = fVar5;
                                                    fVar7 = q8;
                                                    fVar8 = fVar17;
                                                    fVar9 = q10;
                                                    i25 = 6;
                                                    z20 = true;
                                                    i27 = 4;
                                                } else {
                                                    androidx.constraintlayout.core.f fVar18 = fVar5;
                                                    fVar7 = q8;
                                                    fVar8 = fVar18;
                                                    fVar9 = q10;
                                                    i25 = 6;
                                                    z20 = true;
                                                    i27 = 5;
                                                }
                                                i26 = 5;
                                            } else if (i14 == 1) {
                                                androidx.constraintlayout.core.f fVar19 = fVar5;
                                                fVar7 = q8;
                                                fVar8 = fVar19;
                                                fVar9 = q10;
                                                i25 = 6;
                                                z20 = true;
                                                i27 = 4;
                                                i26 = 8;
                                            } else if (i14 != 3) {
                                                z20 = true;
                                                androidx.constraintlayout.core.f fVar20 = fVar5;
                                                fVar7 = q8;
                                                fVar8 = fVar20;
                                                linearSystem2 = linearSystem;
                                                fVar9 = q10;
                                                i25 = 6;
                                                i27 = 4;
                                                i26 = 5;
                                                z21 = false;
                                                z22 = false;
                                                z23 = false;
                                            } else if (this.F == -1) {
                                                if (z14) {
                                                    androidx.constraintlayout.core.f fVar21 = fVar5;
                                                    fVar7 = q8;
                                                    fVar8 = fVar21;
                                                    linearSystem2 = linearSystem;
                                                    fVar9 = q10;
                                                    z20 = true;
                                                    i25 = z7 ? 5 : 4;
                                                } else {
                                                    androidx.constraintlayout.core.f fVar22 = fVar5;
                                                    fVar7 = q8;
                                                    fVar8 = fVar22;
                                                    linearSystem2 = linearSystem;
                                                    fVar9 = q10;
                                                    z20 = true;
                                                    i25 = 8;
                                                }
                                                i27 = 5;
                                                i26 = 8;
                                                z21 = true;
                                                z22 = true;
                                                z23 = true;
                                            } else {
                                                if (z11) {
                                                    if (i11 != 2) {
                                                        z20 = true;
                                                        if (i11 != 1) {
                                                            i33 = 8;
                                                            i34 = 5;
                                                            androidx.constraintlayout.core.f fVar23 = fVar5;
                                                            fVar7 = q8;
                                                            fVar8 = fVar23;
                                                            i26 = i33;
                                                            i27 = i34;
                                                            z21 = z20;
                                                            z22 = z21;
                                                            z23 = z22;
                                                            fVar9 = q10;
                                                            i25 = 6;
                                                        }
                                                    } else {
                                                        z20 = true;
                                                    }
                                                    i33 = 5;
                                                    i34 = 4;
                                                    androidx.constraintlayout.core.f fVar232 = fVar5;
                                                    fVar7 = q8;
                                                    fVar8 = fVar232;
                                                    i26 = i33;
                                                    i27 = i34;
                                                    z21 = z20;
                                                    z22 = z21;
                                                    z23 = z22;
                                                    fVar9 = q10;
                                                    i25 = 6;
                                                } else {
                                                    z20 = true;
                                                    if (i22 > 0) {
                                                        androidx.constraintlayout.core.f fVar24 = fVar5;
                                                        fVar7 = q8;
                                                        fVar8 = fVar24;
                                                        linearSystem2 = linearSystem;
                                                        z21 = true;
                                                        z22 = true;
                                                        z23 = true;
                                                        fVar9 = q10;
                                                        i25 = 6;
                                                        i27 = 5;
                                                    } else if (i22 != 0 || i21 != 0) {
                                                        androidx.constraintlayout.core.f fVar25 = fVar5;
                                                        fVar7 = q8;
                                                        fVar8 = fVar25;
                                                        linearSystem2 = linearSystem;
                                                        z21 = true;
                                                        z22 = true;
                                                        z23 = true;
                                                        fVar9 = q10;
                                                        i25 = 6;
                                                        i27 = 4;
                                                    } else if (z14) {
                                                        androidx.constraintlayout.core.f fVar26 = fVar5;
                                                        fVar7 = q8;
                                                        fVar8 = fVar26;
                                                        i26 = (eVar6 == K || eVar7 == K) ? 5 : 4;
                                                        z21 = true;
                                                        z22 = true;
                                                        z23 = true;
                                                        fVar9 = q10;
                                                        i25 = 6;
                                                        i27 = 4;
                                                    } else {
                                                        androidx.constraintlayout.core.f fVar27 = fVar5;
                                                        fVar7 = q8;
                                                        fVar8 = fVar27;
                                                        linearSystem2 = linearSystem;
                                                        z21 = true;
                                                        z22 = true;
                                                        z23 = true;
                                                        fVar9 = q10;
                                                        i25 = 6;
                                                        i27 = 8;
                                                    }
                                                    i26 = 5;
                                                }
                                                linearSystem2 = linearSystem;
                                            }
                                            z21 = true;
                                            z22 = true;
                                            z23 = false;
                                        }
                                        fVar10 = fVar2;
                                    } else {
                                        z20 = true;
                                        if (q10.f1957j && fVar5.f1957j) {
                                            androidx.constraintlayout.core.f fVar28 = fVar5;
                                            linearSystem.c(q8, q10, dVar.f(), f6, fVar28, fVar4, dVar2.f(), 8);
                                            if (z7 && z19) {
                                                int f8 = dVar2.f13756f != null ? dVar2.f() : 0;
                                                if (fVar28 != fVar2) {
                                                    linearSystem.h(fVar2, fVar4, f8, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        androidx.constraintlayout.core.f fVar29 = fVar5;
                                        fVar7 = q8;
                                        fVar8 = fVar29;
                                        linearSystem2 = linearSystem;
                                        fVar9 = q10;
                                        fVar10 = fVar2;
                                        z21 = true;
                                        z22 = true;
                                        i25 = 6;
                                        i26 = 5;
                                        i27 = 4;
                                        z23 = false;
                                    }
                                    if (z21 && fVar9 == fVar8 && eVar6 != K) {
                                        z21 = false;
                                        z24 = false;
                                    } else {
                                        z24 = z20;
                                    }
                                    if (z22) {
                                        if (z18 || z12 || z14 || fVar9 != fVar || fVar8 != fVar10) {
                                            z25 = z20;
                                            i32 = i25;
                                            z26 = z7;
                                        } else {
                                            z25 = z20;
                                            i32 = 8;
                                            z26 = false;
                                            i26 = 8;
                                            z24 = false;
                                        }
                                        androidx.constraintlayout.core.f fVar30 = fVar7;
                                        eVar = eVar6;
                                        eVar2 = eVar7;
                                        eVar3 = K;
                                        i28 = 8;
                                        androidx.constraintlayout.core.f fVar31 = fVar4;
                                        linearSystem2.c(fVar30, fVar9, dVar.f(), f6, fVar8, fVar31, dVar2.f(), i32);
                                        androidx.constraintlayout.core.f fVar32 = fVar8;
                                        fVar12 = fVar30;
                                        fVar11 = fVar32;
                                        fVar4 = fVar31;
                                    } else {
                                        androidx.constraintlayout.core.f fVar33 = fVar7;
                                        eVar = eVar6;
                                        fVar11 = fVar8;
                                        fVar12 = fVar33;
                                        eVar2 = eVar7;
                                        eVar3 = K;
                                        z25 = z20;
                                        i28 = 8;
                                        z26 = z7;
                                    }
                                    if (this.f13808s0 != i28 || dVar2.m()) {
                                        if (z21) {
                                            int i45 = (!z26 || fVar9 == fVar11 || z18 || !((eVar instanceof n.a) || (eVar2 instanceof n.a))) ? i26 : 6;
                                            linearSystem2.h(fVar12, fVar9, dVar.f(), i45);
                                            linearSystem2.j(fVar4, fVar11, -dVar2.f(), i45);
                                            i26 = i45;
                                        }
                                        if (!z26 || !z15 || (eVar instanceof n.a) || (eVar2 instanceof n.a) || eVar2 == eVar3) {
                                            i29 = i27;
                                            i30 = i26;
                                            z25 = z24;
                                        } else {
                                            i29 = 6;
                                            i30 = 6;
                                        }
                                        if (z25) {
                                            if (z23 && (!z14 || z8)) {
                                                if (eVar != eVar3 && eVar2 != eVar3) {
                                                    i44 = i29;
                                                }
                                                if ((eVar instanceof h) || (eVar2 instanceof h)) {
                                                    i44 = 5;
                                                }
                                                if ((eVar instanceof n.a) || (eVar2 instanceof n.a)) {
                                                    i44 = 5;
                                                }
                                                i29 = Math.max(z14 ? 5 : i44, i29);
                                            }
                                            if (z26) {
                                                i29 = Math.min(i30, i29);
                                                if (z11 && !z14 && (eVar == eVar3 || eVar2 == eVar3)) {
                                                    i29 = 4;
                                                }
                                            }
                                            linearSystem2.e(fVar12, fVar9, dVar.f(), i29);
                                            linearSystem2.e(fVar4, fVar11, -dVar2.f(), i29);
                                        }
                                        if (z26) {
                                            int f9 = fVar == fVar9 ? dVar.f() : 0;
                                            if (fVar9 != fVar) {
                                                linearSystem2.h(fVar12, fVar, f9, 5);
                                            }
                                        }
                                        if (z26 && z18 && i8 == 0 && i21 == 0) {
                                            if (z18 && i14 == 3) {
                                                linearSystem2.h(fVar4, fVar12, 0, i28);
                                            } else {
                                                i31 = 5;
                                                linearSystem2.h(fVar4, fVar12, 0, 5);
                                                i37 = i31;
                                                if (z26 && z19) {
                                                    int f10 = dVar2.f13756f != null ? dVar2.f() : 0;
                                                    if (fVar11 != fVar2) {
                                                        if (this.f13789j && fVar4.f1957j && (eVar5 = this.f13772a0) != null) {
                                                            f fVar34 = (f) eVar5;
                                                            if (z6) {
                                                                fVar34.y1(dVar2);
                                                                return;
                                                            } else {
                                                                fVar34.D1(dVar2);
                                                                return;
                                                            }
                                                        }
                                                        linearSystem2.h(fVar2, fVar4, f10, i37);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        i31 = 5;
                                        i37 = i31;
                                        if (z26) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    }
                                    return;
                                }
                            }
                            fVar11 = fVar5;
                            i31 = 5;
                            z26 = z7;
                            i37 = i31;
                            if (z26) {
                            }
                        }
                        if (i20 < i24 && z7 && z19) {
                            linearSystem2.h(q8, fVar, 0, i23);
                            char c8 = (z6 || this.S.f13756f == null) ? c7 : (char) 0;
                            if (!z6 && (dVar3 = this.S.f13756f) != null) {
                                e eVar8 = dVar3.f13754d;
                                if (eVar8.f13778d0 != 0.0f) {
                                    b[] bVarArr = eVar8.Z;
                                    b bVar3 = bVarArr[0];
                                    b bVar4 = b.MATCH_CONSTRAINT;
                                    if (bVar3 == bVar4 && bVarArr[c7] == bVar4) {
                                        c8 = c7;
                                    }
                                }
                                c8 = 0;
                            }
                            if (c8 != 0) {
                                linearSystem2.h(fVar6, fVar4, 0, i23);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    int max = Math.max(i12, i17);
                    if (i13 > 0) {
                        max = Math.min(i13, max);
                    }
                    linearSystem2.e(q9, q8, max, 8);
                    z19 = z9;
                    i22 = i13;
                    fVar4 = q9;
                    i20 = i38;
                    fVar5 = fVar3;
                    z18 = false;
                }
                i21 = i12;
                if (!z16) {
                }
                if (i20 < i24) {
                    return;
                } else {
                    return;
                }
            }
        }
        z17 = false;
        i15 = this.f13793l;
        if (i15 != -1) {
            this.f13793l = -1;
            i7 = i15;
            z17 = false;
        }
        i16 = this.f13795m;
        if (i16 != -1) {
        }
        i16 = i7;
        int i412 = i16;
        if (this.f13808s0 != 8) {
        }
        if (z16) {
        }
        if (z17) {
        }
        i21 = i12;
        if (!z16) {
        }
        if (i20 < i24) {
        }
    }

    private void x0(StringBuilder sb, String str, float f6, float f7) {
        if (f6 == f7) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f6);
        sb.append(",\n");
    }

    private void y0(StringBuilder sb, String str, int i6, int i7) {
        if (i6 == i7) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i6);
        sb.append(",\n");
    }

    private void z0(StringBuilder sb, String str, float f6, int i6) {
        if (f6 == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f6);
        sb.append(",");
        sb.append(i6);
        sb.append("");
        sb.append("],\n");
    }

    public b A() {
        return this.Z[0];
    }

    public void A0(int i6) {
        boolean z6;
        this.f13794l0 = i6;
        if (i6 > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.J = z6;
    }

    public int B() {
        int i6;
        d dVar = this.O;
        if (dVar != null) {
            i6 = dVar.f13757g;
        } else {
            i6 = 0;
        }
        d dVar2 = this.Q;
        if (dVar2 != null) {
            return i6 + dVar2.f13757g;
        }
        return i6;
    }

    public void B0(Object obj) {
        this.f13804q0 = obj;
    }

    public int C() {
        return this.M;
    }

    public void C0(String str) {
        this.f13812u0 = str;
    }

    public int D() {
        return this.N;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0086 -> B:31:0x0087). Please report as a decompilation issue!!! */
    public void D0(String str) {
        float f6;
        int i6 = 0;
        if (str != null && str.length() != 0) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i7 = 0;
            int i8 = -1;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (!substring.equalsIgnoreCase("W")) {
                    if (substring.equalsIgnoreCase("H")) {
                        i7 = 1;
                    } else {
                        i7 = -1;
                    }
                }
                i8 = i7;
                i7 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 >= 0 && indexOf2 < length - 1) {
                String substring2 = str.substring(i7, indexOf2);
                String substring3 = str.substring(indexOf2 + 1);
                if (substring2.length() > 0 && substring3.length() > 0) {
                    float parseFloat = Float.parseFloat(substring2);
                    float parseFloat2 = Float.parseFloat(substring3);
                    if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                        if (i8 == 1) {
                            f6 = Math.abs(parseFloat2 / parseFloat);
                        } else {
                            f6 = Math.abs(parseFloat / parseFloat2);
                        }
                    }
                }
                f6 = i6;
            } else {
                String substring4 = str.substring(i7);
                if (substring4.length() > 0) {
                    f6 = Float.parseFloat(substring4);
                }
                f6 = i6;
            }
            i6 = (f6 > i6 ? 1 : (f6 == i6 ? 0 : -1));
            if (i6 > 0) {
                this.f13778d0 = f6;
                this.f13780e0 = i8;
                return;
            }
            return;
        }
        this.f13778d0 = 0.0f;
    }

    public int E(int i6) {
        if (i6 == 0) {
            return W();
        }
        if (i6 == 1) {
            return x();
        }
        return 0;
    }

    public void E0(int i6) {
        if (!this.J) {
            return;
        }
        int i7 = i6 - this.f13794l0;
        int i8 = this.f13776c0 + i7;
        this.f13784g0 = i7;
        this.P.t(i7);
        this.R.t(i8);
        this.S.t(i6);
        this.f13803q = true;
    }

    public int F() {
        return this.H[1];
    }

    public void F0(int i6, int i7) {
        if (this.f13801p) {
            return;
        }
        this.O.t(i6);
        this.Q.t(i7);
        this.f13782f0 = i6;
        this.f13774b0 = i7 - i6;
        this.f13801p = true;
    }

    public int G() {
        return this.H[0];
    }

    public void G0(int i6) {
        this.O.t(i6);
        this.f13782f0 = i6;
    }

    public int H() {
        return this.f13798n0;
    }

    public void H0(int i6) {
        this.P.t(i6);
        this.f13784g0 = i6;
    }

    public int I() {
        return this.f13796m0;
    }

    public void I0(int i6, int i7) {
        if (this.f13803q) {
            return;
        }
        this.P.t(i6);
        this.R.t(i7);
        this.f13784g0 = i6;
        this.f13776c0 = i7 - i6;
        if (this.J) {
            this.S.t(i6 + this.f13794l0);
        }
        this.f13803q = true;
    }

    public e J(int i6) {
        d dVar;
        d dVar2;
        if (i6 == 0) {
            d dVar3 = this.Q;
            d dVar4 = dVar3.f13756f;
            if (dVar4 != null && dVar4.f13756f == dVar3) {
                return dVar4.f13754d;
            }
            return null;
        }
        if (i6 == 1 && (dVar2 = (dVar = this.R).f13756f) != null && dVar2.f13756f == dVar) {
            return dVar2.f13754d;
        }
        return null;
    }

    public void J0(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12 = i8 - i6;
        int i13 = i9 - i7;
        this.f13782f0 = i6;
        this.f13784g0 = i7;
        if (this.f13808s0 == 8) {
            this.f13774b0 = 0;
            this.f13776c0 = 0;
            return;
        }
        b[] bVarArr = this.Z;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i12 < (i11 = this.f13774b0)) {
            i12 = i11;
        }
        if (bVarArr[1] == bVar2 && i13 < (i10 = this.f13776c0)) {
            i13 = i10;
        }
        this.f13774b0 = i12;
        this.f13776c0 = i13;
        int i14 = this.f13798n0;
        if (i13 < i14) {
            this.f13776c0 = i14;
        }
        int i15 = this.f13796m0;
        if (i12 < i15) {
            this.f13774b0 = i15;
        }
        int i16 = this.A;
        if (i16 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.f13774b0 = Math.min(this.f13774b0, i16);
        }
        int i17 = this.D;
        if (i17 > 0 && this.Z[1] == b.MATCH_CONSTRAINT) {
            this.f13776c0 = Math.min(this.f13776c0, i17);
        }
        int i18 = this.f13774b0;
        if (i12 != i18) {
            this.f13793l = i18;
        }
        int i19 = this.f13776c0;
        if (i13 != i19) {
            this.f13795m = i19;
        }
    }

    public e K() {
        return this.f13772a0;
    }

    public void K0(boolean z6) {
        this.J = z6;
    }

    public e L(int i6) {
        d dVar;
        d dVar2;
        if (i6 == 0) {
            d dVar3 = this.O;
            d dVar4 = dVar3.f13756f;
            if (dVar4 != null && dVar4.f13756f == dVar3) {
                return dVar4.f13754d;
            }
            return null;
        }
        if (i6 == 1 && (dVar2 = (dVar = this.P).f13756f) != null && dVar2.f13756f == dVar) {
            return dVar2.f13754d;
        }
        return null;
    }

    public void L0(int i6) {
        this.f13776c0 = i6;
        int i7 = this.f13798n0;
        if (i6 < i7) {
            this.f13776c0 = i7;
        }
    }

    public int M() {
        return X() + this.f13774b0;
    }

    public void M0(float f6) {
        this.f13800o0 = f6;
    }

    public n N(int i6) {
        if (i6 == 0) {
            return this.f13779e;
        }
        if (i6 == 1) {
            return this.f13781f;
        }
        return null;
    }

    public void N0(int i6) {
        this.f13822z0 = i6;
    }

    public void O(StringBuilder sb) {
        sb.append("  " + this.f13799o + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.f13774b0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.f13776c0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f13782f0);
        sb.append("\n");
        sb.append("    actualTop:" + this.f13784g0);
        sb.append("\n");
        Q(sb, "left", this.O);
        Q(sb, "top", this.P);
        Q(sb, "right", this.Q);
        Q(sb, "bottom", this.R);
        Q(sb, "baseline", this.S);
        Q(sb, "centerX", this.T);
        Q(sb, "centerY", this.U);
        P(sb, "    width", this.f13774b0, this.f13796m0, this.H[0], this.f13793l, this.f13821z, this.f13815w, this.B, this.D0[0]);
        P(sb, "    height", this.f13776c0, this.f13798n0, this.H[1], this.f13795m, this.C, this.f13817x, this.E, this.D0[1]);
        z0(sb, "    dimensionRatio", this.f13778d0, this.f13780e0);
        x0(sb, "    horizontalBias", this.f13800o0, K0);
        x0(sb, "    verticalBias", this.f13802p0, K0);
        y0(sb, "    horizontalChainStyle", this.f13822z0, 0);
        y0(sb, "    verticalChainStyle", this.A0, 0);
        sb.append("  }");
    }

    public void O0(int i6, int i7) {
        this.f13782f0 = i6;
        int i8 = i7 - i6;
        this.f13774b0 = i8;
        int i9 = this.f13796m0;
        if (i8 < i9) {
            this.f13774b0 = i9;
        }
    }

    public void P0(b bVar) {
        this.Z[0] = bVar;
    }

    public void Q0(int i6, int i7, int i8, float f6) {
        this.f13815w = i6;
        this.f13821z = i7;
        if (i8 == Integer.MAX_VALUE) {
            i8 = 0;
        }
        this.A = i8;
        this.B = f6;
        if (f6 > 0.0f && f6 < 1.0f && i6 == 0) {
            this.f13815w = 2;
        }
    }

    public float R() {
        return this.f13802p0;
    }

    public void R0(float f6) {
        this.D0[0] = f6;
    }

    public int S() {
        return this.A0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void S0(int i6, boolean z6) {
        this.Y[i6] = z6;
    }

    public b T() {
        return this.Z[1];
    }

    public void T0(boolean z6) {
        this.K = z6;
    }

    public int U() {
        int i6;
        if (this.O != null) {
            i6 = this.P.f13757g;
        } else {
            i6 = 0;
        }
        if (this.Q != null) {
            return i6 + this.R.f13757g;
        }
        return i6;
    }

    public void U0(boolean z6) {
        this.L = z6;
    }

    public int V() {
        return this.f13808s0;
    }

    public void V0(int i6, int i7) {
        this.M = i6;
        this.N = i7;
        Y0(false);
    }

    public int W() {
        if (this.f13808s0 == 8) {
            return 0;
        }
        return this.f13774b0;
    }

    public void W0(int i6) {
        this.H[1] = i6;
    }

    public int X() {
        e eVar = this.f13772a0;
        if (eVar != null && (eVar instanceof f)) {
            return ((f) eVar).S0 + this.f13782f0;
        }
        return this.f13782f0;
    }

    public void X0(int i6) {
        this.H[0] = i6;
    }

    public int Y() {
        e eVar = this.f13772a0;
        if (eVar != null && (eVar instanceof f)) {
            return ((f) eVar).T0 + this.f13784g0;
        }
        return this.f13784g0;
    }

    public void Y0(boolean z6) {
        this.f13787i = z6;
    }

    public boolean Z() {
        return this.J;
    }

    public void Z0(int i6) {
        if (i6 < 0) {
            this.f13798n0 = 0;
        } else {
            this.f13798n0 = i6;
        }
    }

    public boolean a0(int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        if (i6 == 0) {
            if (this.O.f13756f != null) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (this.Q.f13756f != null) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            if (i10 + i11 >= 2) {
                return false;
            }
            return true;
        }
        if (this.P.f13756f != null) {
            i7 = 1;
        } else {
            i7 = 0;
        }
        if (this.R.f13756f != null) {
            i8 = 1;
        } else {
            i8 = 0;
        }
        int i12 = i7 + i8;
        if (this.S.f13756f != null) {
            i9 = 1;
        } else {
            i9 = 0;
        }
        if (i12 + i9 >= 2) {
            return false;
        }
        return true;
    }

    public void a1(int i6) {
        if (i6 < 0) {
            this.f13796m0 = 0;
        } else {
            this.f13796m0 = i6;
        }
    }

    public boolean b0() {
        int size = this.X.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((d) this.X.get(i6)).m()) {
                return true;
            }
        }
        return false;
    }

    public void b1(int i6, int i7) {
        this.f13782f0 = i6;
        this.f13784g0 = i7;
    }

    public boolean c0() {
        if (this.f13793l == -1 && this.f13795m == -1) {
            return false;
        }
        return true;
    }

    public void c1(e eVar) {
        this.f13772a0 = eVar;
    }

    public boolean d0(int i6, int i7) {
        d dVar;
        d dVar2;
        if (i6 == 0) {
            d dVar3 = this.O.f13756f;
            if (dVar3 != null && dVar3.n() && (dVar2 = this.Q.f13756f) != null && dVar2.n() && (this.Q.f13756f.e() - this.Q.f()) - (this.O.f13756f.e() + this.O.f()) >= i7) {
                return true;
            }
            return false;
        }
        d dVar4 = this.P.f13756f;
        if (dVar4 != null && dVar4.n() && (dVar = this.R.f13756f) != null && dVar.n() && (this.R.f13756f.e() - this.R.f()) - (this.P.f13756f.e() + this.P.f()) >= i7) {
            return true;
        }
        return false;
    }

    public void d1(float f6) {
        this.f13802p0 = f6;
    }

    public void e(f fVar, LinearSystem linearSystem, HashSet hashSet, int i6, boolean z6) {
        if (z6) {
            if (hashSet.contains(this)) {
                j.a(fVar, linearSystem, this);
                hashSet.remove(this);
                g(linearSystem, fVar.T1(64));
            } else {
                return;
            }
        }
        if (i6 == 0) {
            HashSet d6 = this.O.d();
            if (d6 != null) {
                Iterator it = d6.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).f13754d.e(fVar, linearSystem, hashSet, i6, true);
                }
            }
            HashSet d7 = this.Q.d();
            if (d7 != null) {
                Iterator it2 = d7.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).f13754d.e(fVar, linearSystem, hashSet, i6, true);
                }
                return;
            }
            return;
        }
        HashSet d8 = this.P.d();
        if (d8 != null) {
            Iterator it3 = d8.iterator();
            while (it3.hasNext()) {
                ((d) it3.next()).f13754d.e(fVar, linearSystem, hashSet, i6, true);
            }
        }
        HashSet d9 = this.R.d();
        if (d9 != null) {
            Iterator it4 = d9.iterator();
            while (it4.hasNext()) {
                ((d) it4.next()).f13754d.e(fVar, linearSystem, hashSet, i6, true);
            }
        }
        HashSet d10 = this.S.d();
        if (d10 != null) {
            Iterator it5 = d10.iterator();
            while (it5.hasNext()) {
                ((d) it5.next()).f13754d.e(fVar, linearSystem, hashSet, i6, true);
            }
        }
    }

    public void e0(d.b bVar, e eVar, d.b bVar2, int i6, int i7) {
        o(bVar).b(eVar.o(bVar2), i6, i7, true);
    }

    public void e1(int i6) {
        this.A0 = i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        if (!(this instanceof k) && !(this instanceof h)) {
            return false;
        }
        return true;
    }

    public void f1(int i6, int i7) {
        this.f13784g0 = i6;
        int i8 = i7 - i6;
        this.f13776c0 = i8;
        int i9 = this.f13798n0;
        if (i8 < i9) {
            this.f13776c0 = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r13 != 3) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0210  */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void g(LinearSystem linearSystem, boolean z6) {
        boolean z7;
        boolean z8;
        boolean z9;
        e eVar;
        e eVar2;
        boolean z10;
        boolean z11;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f6;
        int i11;
        androidx.constraintlayout.core.f fVar;
        int i12;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        b bVar;
        boolean z14;
        int i15;
        boolean z15;
        boolean z16;
        androidx.constraintlayout.core.f fVar2;
        boolean z17;
        b bVar2;
        boolean z18;
        b bVar3;
        androidx.constraintlayout.core.f fVar3;
        androidx.constraintlayout.core.f fVar4;
        androidx.constraintlayout.core.f fVar5;
        int i16;
        boolean z19;
        androidx.constraintlayout.core.f fVar6;
        androidx.constraintlayout.core.f fVar7;
        androidx.constraintlayout.core.f fVar8;
        int i17;
        int i18;
        ?? r21;
        int i19;
        e eVar3;
        androidx.constraintlayout.core.f fVar9;
        androidx.constraintlayout.core.f fVar10;
        LinearSystem linearSystem2;
        androidx.constraintlayout.core.widgets.analyzer.l lVar;
        androidx.constraintlayout.core.widgets.analyzer.d dVar;
        e eVar4;
        boolean z20;
        androidx.constraintlayout.core.widgets.analyzer.j jVar;
        androidx.constraintlayout.core.widgets.analyzer.d dVar2;
        int i20;
        int i21;
        boolean i02;
        boolean k02;
        androidx.constraintlayout.core.widgets.analyzer.j jVar2;
        androidx.constraintlayout.core.widgets.analyzer.l lVar2;
        androidx.constraintlayout.core.widgets.analyzer.d dVar3;
        boolean[] zArr;
        LinearSystem linearSystem3 = linearSystem;
        androidx.constraintlayout.core.f q6 = linearSystem3.q(this.O);
        androidx.constraintlayout.core.f q7 = linearSystem3.q(this.Q);
        androidx.constraintlayout.core.f q8 = linearSystem3.q(this.P);
        androidx.constraintlayout.core.f q9 = linearSystem3.q(this.R);
        androidx.constraintlayout.core.f q10 = linearSystem3.q(this.S);
        e eVar5 = this.f13772a0;
        if (eVar5 != null) {
            z8 = eVar5 != null && eVar5.Z[0] == b.WRAP_CONTENT;
            z7 = eVar5 != null && eVar5.Z[1] == b.WRAP_CONTENT;
            int i22 = this.f13813v;
            if (i22 == 1) {
                z7 = false;
            } else if (i22 == 2) {
                z8 = false;
            }
            if (this.f13808s0 == 8 && !this.f13810t0 && !b0()) {
                zArr = this.Y;
                if (!zArr[0] && !zArr[1]) {
                    return;
                }
            }
            z9 = this.f13801p;
            if (!z9 || this.f13803q) {
                if (z9) {
                    linearSystem3.f(q6, this.f13782f0);
                    linearSystem3.f(q7, this.f13782f0 + this.f13774b0);
                    if (z8 && (eVar2 = this.f13772a0) != null) {
                        if (this.f13791k) {
                            f fVar11 = (f) eVar2;
                            fVar11.z1(this.O);
                            fVar11.y1(this.Q);
                        } else {
                            linearSystem3.h(linearSystem3.q(eVar2.Q), q7, 0, 5);
                        }
                    }
                }
                if (this.f13803q) {
                    linearSystem3.f(q8, this.f13784g0);
                    linearSystem3.f(q9, this.f13784g0 + this.f13776c0);
                    if (this.S.m()) {
                        linearSystem3.f(q10, this.f13784g0 + this.f13794l0);
                    }
                    if (z7 && (eVar = this.f13772a0) != null) {
                        if (this.f13791k) {
                            f fVar12 = (f) eVar;
                            fVar12.E1(this.P);
                            fVar12.D1(this.R);
                        } else {
                            linearSystem3.h(linearSystem3.q(eVar.R), q9, 0, 5);
                        }
                    }
                }
                if (this.f13801p && this.f13803q) {
                    this.f13801p = false;
                    this.f13803q = false;
                    return;
                }
            }
            boolean z21 = LinearSystem.f1896r;
            if (z6 && (jVar2 = this.f13779e) != null && (lVar2 = this.f13781f) != null) {
                dVar3 = jVar2.f2075h;
                if (dVar3.f2024j && jVar2.f2076i.f2024j && lVar2.f2075h.f2024j && lVar2.f2076i.f2024j) {
                    linearSystem3.f(q6, dVar3.f2021g);
                    linearSystem3.f(q7, this.f13779e.f2076i.f2021g);
                    linearSystem3.f(q8, this.f13781f.f2075h.f2021g);
                    linearSystem3.f(q9, this.f13781f.f2076i.f2021g);
                    linearSystem3.f(q10, this.f13781f.f2050k.f2021g);
                    if (this.f13772a0 != null) {
                        if (z8 && this.f13783g[0] && !i0()) {
                            linearSystem3.h(linearSystem3.q(this.f13772a0.Q), q7, 0, 8);
                        }
                        if (z7 && this.f13783g[1] && !k0()) {
                            linearSystem3.h(linearSystem3.q(this.f13772a0.R), q9, 0, 8);
                        }
                    }
                    this.f13801p = false;
                    this.f13803q = false;
                    return;
                }
            }
            if (this.f13772a0 == null) {
                if (f0(0)) {
                    ((f) this.f13772a0).v1(this, 0);
                    i02 = true;
                } else {
                    i02 = i0();
                }
                if (f0(1)) {
                    ((f) this.f13772a0).v1(this, 1);
                    k02 = true;
                } else {
                    k02 = k0();
                }
                if (!i02 && z8 && this.f13808s0 != 8 && this.O.f13756f == null && this.Q.f13756f == null) {
                    linearSystem3.h(linearSystem3.q(this.f13772a0.Q), q7, 0, 1);
                }
                if (!k02 && z7 && this.f13808s0 != 8 && this.P.f13756f == null && this.R.f13756f == null && this.S == null) {
                    linearSystem3.h(linearSystem3.q(this.f13772a0.R), q9, 0, 1);
                }
                z10 = i02;
                z11 = k02;
            } else {
                z10 = false;
                z11 = false;
            }
            i6 = this.f13774b0;
            i7 = this.f13796m0;
            if (i6 >= i7) {
                i7 = i6;
            }
            i8 = this.f13776c0;
            i9 = this.f13798n0;
            if (i8 >= i9) {
                i9 = i8;
            }
            b[] bVarArr = this.Z;
            b bVar4 = bVarArr[0];
            b bVar5 = b.MATCH_CONSTRAINT;
            boolean z22 = bVar4 == bVar5;
            b bVar6 = bVarArr[1];
            boolean z23 = bVar6 == bVar5;
            int i23 = this.f13780e0;
            this.F = i23;
            i10 = i7;
            f6 = this.f13778d0;
            this.G = f6;
            int i24 = this.f13815w;
            int i25 = this.f13817x;
            if (f6 <= 0.0f) {
                i11 = i9;
                if (this.f13808s0 != 8) {
                    i12 = (bVar4 == bVar5 && i24 == 0) ? 3 : i24;
                    int i26 = (bVar6 == bVar5 && i25 == 0) ? 3 : i25;
                    if (bVar4 == bVar5 && bVar6 == bVar5) {
                        fVar = q7;
                        i21 = 3;
                        if (i12 == 3 && i26 == 3) {
                            o1(z8, z7, z22, z23);
                            i13 = i26;
                            z12 = true;
                            int[] iArr = this.f13819y;
                            iArr[0] = i12;
                            iArr[1] = i13;
                            this.f13785h = z12;
                            if (z12) {
                                i14 = -1;
                            } else {
                                int i27 = this.F;
                                i14 = -1;
                                if (i27 == 0 || i27 == -1) {
                                    z13 = true;
                                    boolean z24 = !z12 && ((i20 = this.F) == 1 || i20 == i14);
                                    b bVar7 = this.Z[0];
                                    bVar = b.WRAP_CONTENT;
                                    z14 = bVar7 != bVar && (this instanceof f);
                                    i15 = z14 ? 0 : i10;
                                    z15 = !this.V.o();
                                    boolean[] zArr2 = this.Y;
                                    z16 = zArr2[0];
                                    boolean z25 = zArr2[1];
                                    if (this.f13809t != 2 && !this.f13801p) {
                                        if (z6 && (jVar = this.f13779e) != null) {
                                            dVar2 = jVar.f2075h;
                                            if (dVar2.f2024j && jVar.f2076i.f2024j) {
                                                if (z6) {
                                                    linearSystem3.f(q6, dVar2.f2021g);
                                                    androidx.constraintlayout.core.f fVar13 = fVar;
                                                    linearSystem3.f(fVar13, this.f13779e.f2076i.f2021g);
                                                    if (this.f13772a0 != null && z8 && this.f13783g[0] && !i0()) {
                                                        linearSystem3.h(linearSystem3.q(this.f13772a0.Q), fVar13, 0, 8);
                                                    }
                                                    fVar2 = q6;
                                                    z17 = z12;
                                                    bVar2 = bVar;
                                                    z18 = z7;
                                                    fVar = fVar13;
                                                    i16 = i12;
                                                    z19 = z8;
                                                    bVar3 = bVar5;
                                                    fVar5 = q8;
                                                    fVar4 = q9;
                                                    fVar3 = q10;
                                                    if (z6 && (lVar = this.f13781f) != null) {
                                                        dVar = lVar.f2075h;
                                                        if (dVar.f2024j && lVar.f2076i.f2024j) {
                                                            int i28 = dVar.f2021g;
                                                            fVar6 = fVar5;
                                                            linearSystem3.f(fVar6, i28);
                                                            fVar7 = fVar4;
                                                            linearSystem3.f(fVar7, this.f13781f.f2076i.f2021g);
                                                            fVar8 = fVar3;
                                                            linearSystem3.f(fVar8, this.f13781f.f2050k.f2021g);
                                                            eVar4 = this.f13772a0;
                                                            if (eVar4 == null && !z11 && z18) {
                                                                z20 = true;
                                                                z20 = true;
                                                                if (this.f13783g[1]) {
                                                                    i17 = 0;
                                                                    i18 = 8;
                                                                    linearSystem3.h(linearSystem3.q(eVar4.R), fVar7, 0, 8);
                                                                } else {
                                                                    i17 = 0;
                                                                    i18 = 8;
                                                                }
                                                            } else {
                                                                i17 = 0;
                                                                i18 = 8;
                                                                z20 = true;
                                                            }
                                                            i19 = i17;
                                                            r21 = z20;
                                                            if ((this.f13811u != 2 ? i17 : i19) != 0 || this.f13803q) {
                                                                eVar3 = this;
                                                                fVar9 = fVar6;
                                                                fVar10 = fVar7;
                                                            } else {
                                                                boolean z26 = (this.Z[r21] == bVar2 && (this instanceof f)) ? r21 : i17;
                                                                int i29 = z26 ? i17 : i11;
                                                                e eVar6 = this.f13772a0;
                                                                androidx.constraintlayout.core.f q11 = eVar6 != null ? linearSystem3.q(eVar6.R) : null;
                                                                e eVar7 = this.f13772a0;
                                                                androidx.constraintlayout.core.f q12 = eVar7 != null ? linearSystem3.q(eVar7.P) : null;
                                                                if (this.f13794l0 > 0 || this.f13808s0 == i18) {
                                                                    d dVar4 = this.S;
                                                                    if (dVar4.f13756f != null) {
                                                                        linearSystem3.e(fVar8, fVar6, p(), i18);
                                                                        linearSystem3.e(fVar8, linearSystem3.q(this.S.f13756f), this.S.f(), i18);
                                                                        if (z18) {
                                                                            linearSystem3.h(q11, linearSystem3.q(this.R), i17, 5);
                                                                        }
                                                                        z15 = i17;
                                                                    } else if (this.f13808s0 == i18) {
                                                                        linearSystem3.e(fVar8, fVar6, dVar4.f(), i18);
                                                                    } else {
                                                                        linearSystem3.e(fVar8, fVar6, p(), i18);
                                                                    }
                                                                }
                                                                boolean z27 = this.f13783g[r21];
                                                                b[] bVarArr2 = this.Z;
                                                                int i30 = i17;
                                                                fVar9 = fVar6;
                                                                fVar10 = fVar7;
                                                                i(linearSystem, false, z18, z19, z27, q12, q11, bVarArr2[r21], z26, this.P, this.R, this.f13784g0, i29, this.f13798n0, this.H[r21], this.f13802p0, z24, bVarArr2[i30] == bVar3 ? r21 : i30, z11, z10, z25, i13, i16, this.C, this.D, this.E, z15);
                                                                eVar3 = this;
                                                            }
                                                            if (z17) {
                                                                if (eVar3.F == 1) {
                                                                    linearSystem.k(fVar10, fVar9, fVar, fVar2, eVar3.G, 8);
                                                                } else {
                                                                    linearSystem.k(fVar, fVar2, fVar10, fVar9, eVar3.G, 8);
                                                                    linearSystem2 = linearSystem;
                                                                    if (eVar3.V.o()) {
                                                                        linearSystem2.b(eVar3, eVar3.V.j().h(), (float) Math.toRadians(eVar3.I + 90.0f), eVar3.V.f());
                                                                    }
                                                                    eVar3.f13801p = false;
                                                                    eVar3.f13803q = false;
                                                                }
                                                            }
                                                            linearSystem2 = linearSystem;
                                                            if (eVar3.V.o()) {
                                                            }
                                                            eVar3.f13801p = false;
                                                            eVar3.f13803q = false;
                                                        }
                                                    }
                                                    fVar6 = fVar5;
                                                    fVar7 = fVar4;
                                                    fVar8 = fVar3;
                                                    i17 = 0;
                                                    i18 = 8;
                                                    r21 = 1;
                                                    i19 = 1;
                                                    if ((this.f13811u != 2 ? i17 : i19) != 0) {
                                                    }
                                                    eVar3 = this;
                                                    fVar9 = fVar6;
                                                    fVar10 = fVar7;
                                                    if (z17) {
                                                    }
                                                    linearSystem2 = linearSystem;
                                                    if (eVar3.V.o()) {
                                                    }
                                                    eVar3.f13801p = false;
                                                    eVar3.f13803q = false;
                                                }
                                            }
                                        }
                                        androidx.constraintlayout.core.f fVar14 = fVar;
                                        e eVar8 = this.f13772a0;
                                        androidx.constraintlayout.core.f q13 = eVar8 == null ? linearSystem3.q(eVar8.Q) : null;
                                        e eVar9 = this.f13772a0;
                                        androidx.constraintlayout.core.f q14 = eVar9 == null ? linearSystem3.q(eVar9.O) : null;
                                        boolean z28 = this.f13783g[0];
                                        b[] bVarArr3 = this.Z;
                                        fVar = fVar14;
                                        b bVar8 = bVarArr3[0];
                                        d dVar5 = this.O;
                                        androidx.constraintlayout.core.f fVar15 = q14;
                                        d dVar6 = this.Q;
                                        z17 = z12;
                                        z19 = z8;
                                        int i31 = this.f13782f0;
                                        int i32 = this.f13796m0;
                                        int i33 = this.H[0];
                                        float f7 = this.f13800o0;
                                        boolean z29 = bVarArr3[1] != bVar5;
                                        fVar2 = q6;
                                        boolean z30 = z7;
                                        androidx.constraintlayout.core.f fVar16 = q13;
                                        z18 = z30;
                                        i16 = i12;
                                        bVar3 = bVar5;
                                        fVar5 = q8;
                                        fVar4 = q9;
                                        fVar3 = q10;
                                        bVar2 = bVar;
                                        linearSystem3 = linearSystem;
                                        i(linearSystem3, true, z19, z18, z28, fVar15, fVar16, bVar8, z14, dVar5, dVar6, i31, i15, i32, i33, f7, z13, z29, z10, z11, z16, i16, i13, this.f13821z, this.A, this.B, z15);
                                        if (z6) {
                                            dVar = lVar.f2075h;
                                            if (dVar.f2024j) {
                                                int i282 = dVar.f2021g;
                                                fVar6 = fVar5;
                                                linearSystem3.f(fVar6, i282);
                                                fVar7 = fVar4;
                                                linearSystem3.f(fVar7, this.f13781f.f2076i.f2021g);
                                                fVar8 = fVar3;
                                                linearSystem3.f(fVar8, this.f13781f.f2050k.f2021g);
                                                eVar4 = this.f13772a0;
                                                if (eVar4 == null) {
                                                }
                                                i17 = 0;
                                                i18 = 8;
                                                z20 = true;
                                                i19 = i17;
                                                r21 = z20;
                                                if ((this.f13811u != 2 ? i17 : i19) != 0) {
                                                }
                                                eVar3 = this;
                                                fVar9 = fVar6;
                                                fVar10 = fVar7;
                                                if (z17) {
                                                }
                                                linearSystem2 = linearSystem;
                                                if (eVar3.V.o()) {
                                                }
                                                eVar3.f13801p = false;
                                                eVar3.f13803q = false;
                                            }
                                        }
                                        fVar6 = fVar5;
                                        fVar7 = fVar4;
                                        fVar8 = fVar3;
                                        i17 = 0;
                                        i18 = 8;
                                        r21 = 1;
                                        i19 = 1;
                                        if ((this.f13811u != 2 ? i17 : i19) != 0) {
                                        }
                                        eVar3 = this;
                                        fVar9 = fVar6;
                                        fVar10 = fVar7;
                                        if (z17) {
                                        }
                                        linearSystem2 = linearSystem;
                                        if (eVar3.V.o()) {
                                        }
                                        eVar3.f13801p = false;
                                        eVar3.f13803q = false;
                                    }
                                    fVar2 = q6;
                                    z17 = z12;
                                    bVar2 = bVar;
                                    z18 = z7;
                                    i16 = i12;
                                    z19 = z8;
                                    bVar3 = bVar5;
                                    fVar5 = q8;
                                    fVar4 = q9;
                                    fVar3 = q10;
                                    if (z6) {
                                    }
                                    fVar6 = fVar5;
                                    fVar7 = fVar4;
                                    fVar8 = fVar3;
                                    i17 = 0;
                                    i18 = 8;
                                    r21 = 1;
                                    i19 = 1;
                                    if ((this.f13811u != 2 ? i17 : i19) != 0) {
                                    }
                                    eVar3 = this;
                                    fVar9 = fVar6;
                                    fVar10 = fVar7;
                                    if (z17) {
                                    }
                                    linearSystem2 = linearSystem;
                                    if (eVar3.V.o()) {
                                    }
                                    eVar3.f13801p = false;
                                    eVar3.f13803q = false;
                                }
                            }
                            z13 = false;
                            if (z12) {
                            }
                            b bVar72 = this.Z[0];
                            bVar = b.WRAP_CONTENT;
                            if (bVar72 != bVar) {
                            }
                            if (z14) {
                            }
                            z15 = !this.V.o();
                            boolean[] zArr22 = this.Y;
                            z16 = zArr22[0];
                            boolean z252 = zArr22[1];
                            if (this.f13809t != 2) {
                                if (z6) {
                                    dVar2 = jVar.f2075h;
                                    if (dVar2.f2024j) {
                                        if (z6) {
                                        }
                                    }
                                }
                                androidx.constraintlayout.core.f fVar142 = fVar;
                                e eVar82 = this.f13772a0;
                                if (eVar82 == null) {
                                }
                                e eVar92 = this.f13772a0;
                                if (eVar92 == null) {
                                }
                                boolean z282 = this.f13783g[0];
                                b[] bVarArr32 = this.Z;
                                fVar = fVar142;
                                b bVar82 = bVarArr32[0];
                                d dVar52 = this.O;
                                androidx.constraintlayout.core.f fVar152 = q14;
                                d dVar62 = this.Q;
                                z17 = z12;
                                z19 = z8;
                                int i312 = this.f13782f0;
                                int i322 = this.f13796m0;
                                int i332 = this.H[0];
                                float f72 = this.f13800o0;
                                if (bVarArr32[1] != bVar5) {
                                }
                                fVar2 = q6;
                                boolean z302 = z7;
                                androidx.constraintlayout.core.f fVar162 = q13;
                                z18 = z302;
                                i16 = i12;
                                bVar3 = bVar5;
                                fVar5 = q8;
                                fVar4 = q9;
                                fVar3 = q10;
                                bVar2 = bVar;
                                linearSystem3 = linearSystem;
                                i(linearSystem3, true, z19, z18, z282, fVar152, fVar162, bVar82, z14, dVar52, dVar62, i312, i15, i322, i332, f72, z13, z29, z10, z11, z16, i16, i13, this.f13821z, this.A, this.B, z15);
                                if (z6) {
                                }
                                fVar6 = fVar5;
                                fVar7 = fVar4;
                                fVar8 = fVar3;
                                i17 = 0;
                                i18 = 8;
                                r21 = 1;
                                i19 = 1;
                                if ((this.f13811u != 2 ? i17 : i19) != 0) {
                                }
                                eVar3 = this;
                                fVar9 = fVar6;
                                fVar10 = fVar7;
                                if (z17) {
                                }
                                linearSystem2 = linearSystem;
                                if (eVar3.V.o()) {
                                }
                                eVar3.f13801p = false;
                                eVar3.f13803q = false;
                            }
                            fVar2 = q6;
                            z17 = z12;
                            bVar2 = bVar;
                            z18 = z7;
                            i16 = i12;
                            z19 = z8;
                            bVar3 = bVar5;
                            fVar5 = q8;
                            fVar4 = q9;
                            fVar3 = q10;
                            if (z6) {
                            }
                            fVar6 = fVar5;
                            fVar7 = fVar4;
                            fVar8 = fVar3;
                            i17 = 0;
                            i18 = 8;
                            r21 = 1;
                            i19 = 1;
                            if ((this.f13811u != 2 ? i17 : i19) != 0) {
                            }
                            eVar3 = this;
                            fVar9 = fVar6;
                            fVar10 = fVar7;
                            if (z17) {
                            }
                            linearSystem2 = linearSystem;
                            if (eVar3.V.o()) {
                            }
                            eVar3.f13801p = false;
                            eVar3.f13803q = false;
                        }
                    } else {
                        fVar = q7;
                        i21 = 3;
                    }
                    if (bVar4 == bVar5 && i12 == i21) {
                        this.F = 0;
                        i10 = (int) (i8 * f6);
                        if (bVar6 == bVar5) {
                            i13 = i26;
                            z12 = true;
                            int[] iArr2 = this.f13819y;
                            iArr2[0] = i12;
                            iArr2[1] = i13;
                            this.f13785h = z12;
                            if (z12) {
                            }
                            z13 = false;
                            if (z12) {
                            }
                            b bVar722 = this.Z[0];
                            bVar = b.WRAP_CONTENT;
                            if (bVar722 != bVar) {
                            }
                            if (z14) {
                            }
                            z15 = !this.V.o();
                            boolean[] zArr222 = this.Y;
                            z16 = zArr222[0];
                            boolean z2522 = zArr222[1];
                            if (this.f13809t != 2) {
                            }
                            fVar2 = q6;
                            z17 = z12;
                            bVar2 = bVar;
                            z18 = z7;
                            i16 = i12;
                            z19 = z8;
                            bVar3 = bVar5;
                            fVar5 = q8;
                            fVar4 = q9;
                            fVar3 = q10;
                            if (z6) {
                            }
                            fVar6 = fVar5;
                            fVar7 = fVar4;
                            fVar8 = fVar3;
                            i17 = 0;
                            i18 = 8;
                            r21 = 1;
                            i19 = 1;
                            if ((this.f13811u != 2 ? i17 : i19) != 0) {
                            }
                            eVar3 = this;
                            fVar9 = fVar6;
                            fVar10 = fVar7;
                            if (z17) {
                            }
                            linearSystem2 = linearSystem;
                            if (eVar3.V.o()) {
                            }
                            eVar3.f13801p = false;
                            eVar3.f13803q = false;
                        }
                        i12 = 4;
                        i13 = i26;
                    } else {
                        if (bVar6 == bVar5 && i26 == i21) {
                            this.F = 1;
                            if (i23 == -1) {
                                this.G = 1.0f / f6;
                            }
                            i11 = (int) (this.G * i6);
                            if (bVar4 != bVar5) {
                                i13 = 4;
                            }
                        }
                        i13 = i26;
                        z12 = true;
                        int[] iArr22 = this.f13819y;
                        iArr22[0] = i12;
                        iArr22[1] = i13;
                        this.f13785h = z12;
                        if (z12) {
                        }
                        z13 = false;
                        if (z12) {
                        }
                        b bVar7222 = this.Z[0];
                        bVar = b.WRAP_CONTENT;
                        if (bVar7222 != bVar) {
                        }
                        if (z14) {
                        }
                        z15 = !this.V.o();
                        boolean[] zArr2222 = this.Y;
                        z16 = zArr2222[0];
                        boolean z25222 = zArr2222[1];
                        if (this.f13809t != 2) {
                        }
                        fVar2 = q6;
                        z17 = z12;
                        bVar2 = bVar;
                        z18 = z7;
                        i16 = i12;
                        z19 = z8;
                        bVar3 = bVar5;
                        fVar5 = q8;
                        fVar4 = q9;
                        fVar3 = q10;
                        if (z6) {
                        }
                        fVar6 = fVar5;
                        fVar7 = fVar4;
                        fVar8 = fVar3;
                        i17 = 0;
                        i18 = 8;
                        r21 = 1;
                        i19 = 1;
                        if ((this.f13811u != 2 ? i17 : i19) != 0) {
                        }
                        eVar3 = this;
                        fVar9 = fVar6;
                        fVar10 = fVar7;
                        if (z17) {
                        }
                        linearSystem2 = linearSystem;
                        if (eVar3.V.o()) {
                        }
                        eVar3.f13801p = false;
                        eVar3.f13803q = false;
                    }
                    z12 = false;
                    int[] iArr222 = this.f13819y;
                    iArr222[0] = i12;
                    iArr222[1] = i13;
                    this.f13785h = z12;
                    if (z12) {
                    }
                    z13 = false;
                    if (z12) {
                    }
                    b bVar72222 = this.Z[0];
                    bVar = b.WRAP_CONTENT;
                    if (bVar72222 != bVar) {
                    }
                    if (z14) {
                    }
                    z15 = !this.V.o();
                    boolean[] zArr22222 = this.Y;
                    z16 = zArr22222[0];
                    boolean z252222 = zArr22222[1];
                    if (this.f13809t != 2) {
                    }
                    fVar2 = q6;
                    z17 = z12;
                    bVar2 = bVar;
                    z18 = z7;
                    i16 = i12;
                    z19 = z8;
                    bVar3 = bVar5;
                    fVar5 = q8;
                    fVar4 = q9;
                    fVar3 = q10;
                    if (z6) {
                    }
                    fVar6 = fVar5;
                    fVar7 = fVar4;
                    fVar8 = fVar3;
                    i17 = 0;
                    i18 = 8;
                    r21 = 1;
                    i19 = 1;
                    if ((this.f13811u != 2 ? i17 : i19) != 0) {
                    }
                    eVar3 = this;
                    fVar9 = fVar6;
                    fVar10 = fVar7;
                    if (z17) {
                    }
                    linearSystem2 = linearSystem;
                    if (eVar3.V.o()) {
                    }
                    eVar3.f13801p = false;
                    eVar3.f13803q = false;
                }
            } else {
                i11 = i9;
            }
            fVar = q7;
            i12 = i24;
            i13 = i25;
            z12 = false;
            int[] iArr2222 = this.f13819y;
            iArr2222[0] = i12;
            iArr2222[1] = i13;
            this.f13785h = z12;
            if (z12) {
            }
            z13 = false;
            if (z12) {
            }
            b bVar722222 = this.Z[0];
            bVar = b.WRAP_CONTENT;
            if (bVar722222 != bVar) {
            }
            if (z14) {
            }
            z15 = !this.V.o();
            boolean[] zArr222222 = this.Y;
            z16 = zArr222222[0];
            boolean z2522222 = zArr222222[1];
            if (this.f13809t != 2) {
            }
            fVar2 = q6;
            z17 = z12;
            bVar2 = bVar;
            z18 = z7;
            i16 = i12;
            z19 = z8;
            bVar3 = bVar5;
            fVar5 = q8;
            fVar4 = q9;
            fVar3 = q10;
            if (z6) {
            }
            fVar6 = fVar5;
            fVar7 = fVar4;
            fVar8 = fVar3;
            i17 = 0;
            i18 = 8;
            r21 = 1;
            i19 = 1;
            if ((this.f13811u != 2 ? i17 : i19) != 0) {
            }
            eVar3 = this;
            fVar9 = fVar6;
            fVar10 = fVar7;
            if (z17) {
            }
            linearSystem2 = linearSystem;
            if (eVar3.V.o()) {
            }
            eVar3.f13801p = false;
            eVar3.f13803q = false;
        }
        z7 = false;
        z8 = false;
        if (this.f13808s0 == 8) {
            zArr = this.Y;
            if (!zArr[0]) {
                return;
            }
        }
        z9 = this.f13801p;
        if (!z9) {
        }
        if (z9) {
        }
        if (this.f13803q) {
        }
        if (this.f13801p) {
            this.f13801p = false;
            this.f13803q = false;
            return;
        }
        boolean z212 = LinearSystem.f1896r;
        if (z6) {
            dVar3 = jVar2.f2075h;
            if (dVar3.f2024j) {
                linearSystem3.f(q6, dVar3.f2021g);
                linearSystem3.f(q7, this.f13779e.f2076i.f2021g);
                linearSystem3.f(q8, this.f13781f.f2075h.f2021g);
                linearSystem3.f(q9, this.f13781f.f2076i.f2021g);
                linearSystem3.f(q10, this.f13781f.f2050k.f2021g);
                if (this.f13772a0 != null) {
                }
                this.f13801p = false;
                this.f13803q = false;
                return;
            }
        }
        if (this.f13772a0 == null) {
        }
        i6 = this.f13774b0;
        i7 = this.f13796m0;
        if (i6 >= i7) {
        }
        i8 = this.f13776c0;
        i9 = this.f13798n0;
        if (i8 >= i9) {
        }
        b[] bVarArr4 = this.Z;
        b bVar42 = bVarArr4[0];
        b bVar52 = b.MATCH_CONSTRAINT;
        if (bVar42 == bVar52) {
        }
        b bVar62 = bVarArr4[1];
        if (bVar62 == bVar52) {
        }
        int i232 = this.f13780e0;
        this.F = i232;
        i10 = i7;
        f6 = this.f13778d0;
        this.G = f6;
        int i242 = this.f13815w;
        int i252 = this.f13817x;
        if (f6 <= 0.0f) {
        }
        fVar = q7;
        i12 = i242;
        i13 = i252;
        z12 = false;
        int[] iArr22222 = this.f13819y;
        iArr22222[0] = i12;
        iArr22222[1] = i13;
        this.f13785h = z12;
        if (z12) {
        }
        z13 = false;
        if (z12) {
        }
        b bVar7222222 = this.Z[0];
        bVar = b.WRAP_CONTENT;
        if (bVar7222222 != bVar) {
        }
        if (z14) {
        }
        z15 = !this.V.o();
        boolean[] zArr2222222 = this.Y;
        z16 = zArr2222222[0];
        boolean z25222222 = zArr2222222[1];
        if (this.f13809t != 2) {
        }
        fVar2 = q6;
        z17 = z12;
        bVar2 = bVar;
        z18 = z7;
        i16 = i12;
        z19 = z8;
        bVar3 = bVar52;
        fVar5 = q8;
        fVar4 = q9;
        fVar3 = q10;
        if (z6) {
        }
        fVar6 = fVar5;
        fVar7 = fVar4;
        fVar8 = fVar3;
        i17 = 0;
        i18 = 8;
        r21 = 1;
        i19 = 1;
        if ((this.f13811u != 2 ? i17 : i19) != 0) {
        }
        eVar3 = this;
        fVar9 = fVar6;
        fVar10 = fVar7;
        if (z17) {
        }
        linearSystem2 = linearSystem;
        if (eVar3.V.o()) {
        }
        eVar3.f13801p = false;
        eVar3.f13803q = false;
    }

    public boolean g0() {
        return this.f13805r;
    }

    public void g1(b bVar) {
        this.Z[1] = bVar;
    }

    public boolean h() {
        if (this.f13808s0 != 8) {
            return true;
        }
        return false;
    }

    public boolean h0(int i6) {
        return this.Y[i6];
    }

    public void h1(int i6, int i7, int i8, float f6) {
        this.f13817x = i6;
        this.C = i7;
        if (i8 == Integer.MAX_VALUE) {
            i8 = 0;
        }
        this.D = i8;
        this.E = f6;
        if (f6 > 0.0f && f6 < 1.0f && i6 == 0) {
            this.f13817x = 2;
        }
    }

    public boolean i0() {
        d dVar = this.O;
        d dVar2 = dVar.f13756f;
        if (dVar2 == null || dVar2.f13756f != dVar) {
            d dVar3 = this.Q;
            d dVar4 = dVar3.f13756f;
            if (dVar4 != null && dVar4.f13756f == dVar3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void i1(float f6) {
        this.D0[1] = f6;
    }

    public void j(d.b bVar, e eVar, d.b bVar2, int i6) {
        d.b bVar3;
        d.b bVar4;
        boolean z6;
        d.b bVar5 = d.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 == bVar5) {
                d.b bVar6 = d.b.LEFT;
                d o6 = o(bVar6);
                d.b bVar7 = d.b.RIGHT;
                d o7 = o(bVar7);
                d.b bVar8 = d.b.TOP;
                d o8 = o(bVar8);
                d.b bVar9 = d.b.BOTTOM;
                d o9 = o(bVar9);
                boolean z7 = true;
                if ((o6 != null && o6.o()) || (o7 != null && o7.o())) {
                    z6 = false;
                } else {
                    j(bVar6, eVar, bVar6, 0);
                    j(bVar7, eVar, bVar7, 0);
                    z6 = true;
                }
                if ((o8 != null && o8.o()) || (o9 != null && o9.o())) {
                    z7 = false;
                } else {
                    j(bVar8, eVar, bVar8, 0);
                    j(bVar9, eVar, bVar9, 0);
                }
                if (z6 && z7) {
                    o(bVar5).a(eVar.o(bVar5), 0);
                    return;
                }
                if (z6) {
                    d.b bVar10 = d.b.CENTER_X;
                    o(bVar10).a(eVar.o(bVar10), 0);
                    return;
                } else {
                    if (z7) {
                        d.b bVar11 = d.b.CENTER_Y;
                        o(bVar11).a(eVar.o(bVar11), 0);
                        return;
                    }
                    return;
                }
            }
            d.b bVar12 = d.b.LEFT;
            if (bVar2 != bVar12 && bVar2 != d.b.RIGHT) {
                d.b bVar13 = d.b.TOP;
                if (bVar2 == bVar13 || bVar2 == d.b.BOTTOM) {
                    j(bVar13, eVar, bVar2, 0);
                    j(d.b.BOTTOM, eVar, bVar2, 0);
                    o(bVar5).a(eVar.o(bVar2), 0);
                    return;
                }
                return;
            }
            j(bVar12, eVar, bVar2, 0);
            j(d.b.RIGHT, eVar, bVar2, 0);
            o(bVar5).a(eVar.o(bVar2), 0);
            return;
        }
        d.b bVar14 = d.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = d.b.LEFT) || bVar2 == d.b.RIGHT)) {
            d o10 = o(bVar4);
            d o11 = eVar.o(bVar2);
            d o12 = o(d.b.RIGHT);
            o10.a(o11, 0);
            o12.a(o11, 0);
            o(bVar14).a(o11, 0);
            return;
        }
        d.b bVar15 = d.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = d.b.TOP) || bVar2 == d.b.BOTTOM)) {
            d o13 = eVar.o(bVar2);
            o(bVar3).a(o13, 0);
            o(d.b.BOTTOM).a(o13, 0);
            o(bVar15).a(o13, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            d.b bVar16 = d.b.LEFT;
            o(bVar16).a(eVar.o(bVar16), 0);
            d.b bVar17 = d.b.RIGHT;
            o(bVar17).a(eVar.o(bVar17), 0);
            o(bVar14).a(eVar.o(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            d.b bVar18 = d.b.TOP;
            o(bVar18).a(eVar.o(bVar18), 0);
            d.b bVar19 = d.b.BOTTOM;
            o(bVar19).a(eVar.o(bVar19), 0);
            o(bVar15).a(eVar.o(bVar2), 0);
            return;
        }
        d o14 = o(bVar);
        d o15 = eVar.o(bVar2);
        if (o14.p(o15)) {
            d.b bVar20 = d.b.BASELINE;
            if (bVar == bVar20) {
                d o16 = o(d.b.TOP);
                d o17 = o(d.b.BOTTOM);
                if (o16 != null) {
                    o16.q();
                }
                if (o17 != null) {
                    o17.q();
                }
            } else if (bVar != d.b.TOP && bVar != d.b.BOTTOM) {
                if (bVar == d.b.LEFT || bVar == d.b.RIGHT) {
                    d o18 = o(bVar5);
                    if (o18.j() != o15) {
                        o18.q();
                    }
                    d g6 = o(bVar).g();
                    d o19 = o(bVar14);
                    if (o19.o()) {
                        g6.q();
                        o19.q();
                    }
                }
            } else {
                d o20 = o(bVar20);
                if (o20 != null) {
                    o20.q();
                }
                d o21 = o(bVar5);
                if (o21.j() != o15) {
                    o21.q();
                }
                d g7 = o(bVar).g();
                d o22 = o(bVar15);
                if (o22.o()) {
                    g7.q();
                    o22.q();
                }
            }
            o14.a(o15, i6);
        }
    }

    public boolean j0() {
        return this.K;
    }

    public void j1(int i6) {
        this.f13808s0 = i6;
    }

    public void k(d dVar, d dVar2, int i6) {
        if (dVar.h() == this) {
            j(dVar.k(), dVar2.h(), dVar2.k(), i6);
        }
    }

    public boolean k0() {
        d dVar = this.P;
        d dVar2 = dVar.f13756f;
        if (dVar2 == null || dVar2.f13756f != dVar) {
            d dVar3 = this.R;
            d dVar4 = dVar3.f13756f;
            if (dVar4 != null && dVar4.f13756f == dVar3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void k1(int i6) {
        this.f13774b0 = i6;
        int i7 = this.f13796m0;
        if (i6 < i7) {
            this.f13774b0 = i7;
        }
    }

    public void l(e eVar, float f6, int i6) {
        d.b bVar = d.b.CENTER;
        e0(bVar, eVar, bVar, i6, 0);
        this.I = f6;
    }

    public boolean l0() {
        return this.L;
    }

    public void l1(int i6) {
        if (i6 >= 0 && i6 <= 3) {
            this.f13813v = i6;
        }
    }

    public void m(LinearSystem linearSystem) {
        linearSystem.q(this.O);
        linearSystem.q(this.P);
        linearSystem.q(this.Q);
        linearSystem.q(this.R);
        if (this.f13794l0 > 0) {
            linearSystem.q(this.S);
        }
    }

    public boolean m0() {
        if (this.f13787i && this.f13808s0 != 8) {
            return true;
        }
        return false;
    }

    public void m1(int i6) {
        this.f13782f0 = i6;
    }

    public void n() {
        if (this.f13779e == null) {
            this.f13779e = new androidx.constraintlayout.core.widgets.analyzer.j(this);
        }
        if (this.f13781f == null) {
            this.f13781f = new androidx.constraintlayout.core.widgets.analyzer.l(this);
        }
    }

    public boolean n0() {
        if (!this.f13801p) {
            if (!this.O.n() || !this.Q.n()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void n1(int i6) {
        this.f13784g0 = i6;
    }

    public d o(d.b bVar) {
        switch (a.f13823a[bVar.ordinal()]) {
            case 1:
                return this.O;
            case 2:
                return this.P;
            case 3:
                return this.Q;
            case 4:
                return this.R;
            case 5:
                return this.S;
            case 6:
                return this.V;
            case 7:
                return this.T;
            case 8:
                return this.U;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public boolean o0() {
        if (!this.f13803q) {
            if (!this.P.n() || !this.R.n()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void o1(boolean z6, boolean z7, boolean z8, boolean z9) {
        if (this.F == -1) {
            if (z8 && !z9) {
                this.F = 0;
            } else if (!z8 && z9) {
                this.F = 1;
                if (this.f13780e0 == -1) {
                    this.G = 1.0f / this.G;
                }
            }
        }
        if (this.F == 0 && (!this.P.o() || !this.R.o())) {
            this.F = 1;
        } else if (this.F == 1 && (!this.O.o() || !this.Q.o())) {
            this.F = 0;
        }
        if (this.F == -1 && (!this.P.o() || !this.R.o() || !this.O.o() || !this.Q.o())) {
            if (this.P.o() && this.R.o()) {
                this.F = 0;
            } else if (this.O.o() && this.Q.o()) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
        if (this.F == -1) {
            int i6 = this.f13821z;
            if (i6 > 0 && this.C == 0) {
                this.F = 0;
            } else if (i6 == 0 && this.C > 0) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
    }

    public int p() {
        return this.f13794l0;
    }

    public boolean p0() {
        return this.f13807s;
    }

    public void p1(boolean z6, boolean z7) {
        int i6;
        int i7;
        boolean k6 = z6 & this.f13779e.k();
        boolean k7 = z7 & this.f13781f.k();
        androidx.constraintlayout.core.widgets.analyzer.j jVar = this.f13779e;
        int i8 = jVar.f2075h.f2021g;
        androidx.constraintlayout.core.widgets.analyzer.l lVar = this.f13781f;
        int i9 = lVar.f2075h.f2021g;
        int i10 = jVar.f2076i.f2021g;
        int i11 = lVar.f2076i.f2021g;
        int i12 = i11 - i9;
        if (i10 - i8 < 0 || i12 < 0 || i8 == Integer.MIN_VALUE || i8 == Integer.MAX_VALUE || i9 == Integer.MIN_VALUE || i9 == Integer.MAX_VALUE || i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE) {
            i10 = 0;
            i8 = 0;
            i11 = 0;
            i9 = 0;
        }
        int i13 = i10 - i8;
        int i14 = i11 - i9;
        if (k6) {
            this.f13782f0 = i8;
        }
        if (k7) {
            this.f13784g0 = i9;
        }
        if (this.f13808s0 == 8) {
            this.f13774b0 = 0;
            this.f13776c0 = 0;
            return;
        }
        if (k6) {
            if (this.Z[0] == b.FIXED && i13 < (i7 = this.f13774b0)) {
                i13 = i7;
            }
            this.f13774b0 = i13;
            int i15 = this.f13796m0;
            if (i13 < i15) {
                this.f13774b0 = i15;
            }
        }
        if (k7) {
            if (this.Z[1] == b.FIXED && i14 < (i6 = this.f13776c0)) {
                i14 = i6;
            }
            this.f13776c0 = i14;
            int i16 = this.f13798n0;
            if (i14 < i16) {
                this.f13776c0 = i16;
            }
        }
    }

    public float q(int i6) {
        if (i6 == 0) {
            return this.f13800o0;
        }
        if (i6 == 1) {
            return this.f13802p0;
        }
        return -1.0f;
    }

    public void q0() {
        this.f13805r = true;
    }

    public void q1(LinearSystem linearSystem, boolean z6) {
        androidx.constraintlayout.core.widgets.analyzer.l lVar;
        androidx.constraintlayout.core.widgets.analyzer.j jVar;
        int x6 = linearSystem.x(this.O);
        int x7 = linearSystem.x(this.P);
        int x8 = linearSystem.x(this.Q);
        int x9 = linearSystem.x(this.R);
        if (z6 && (jVar = this.f13779e) != null) {
            androidx.constraintlayout.core.widgets.analyzer.d dVar = jVar.f2075h;
            if (dVar.f2024j) {
                androidx.constraintlayout.core.widgets.analyzer.d dVar2 = jVar.f2076i;
                if (dVar2.f2024j) {
                    x6 = dVar.f2021g;
                    x8 = dVar2.f2021g;
                }
            }
        }
        if (z6 && (lVar = this.f13781f) != null) {
            androidx.constraintlayout.core.widgets.analyzer.d dVar3 = lVar.f2075h;
            if (dVar3.f2024j) {
                androidx.constraintlayout.core.widgets.analyzer.d dVar4 = lVar.f2076i;
                if (dVar4.f2024j) {
                    x7 = dVar3.f2021g;
                    x9 = dVar4.f2021g;
                }
            }
        }
        int i6 = x9 - x7;
        if (x8 - x6 < 0 || i6 < 0 || x6 == Integer.MIN_VALUE || x6 == Integer.MAX_VALUE || x7 == Integer.MIN_VALUE || x7 == Integer.MAX_VALUE || x8 == Integer.MIN_VALUE || x8 == Integer.MAX_VALUE || x9 == Integer.MIN_VALUE || x9 == Integer.MAX_VALUE) {
            x6 = 0;
            x9 = 0;
            x7 = 0;
            x8 = 0;
        }
        J0(x6, x7, x8, x9);
    }

    public int r() {
        return Y() + this.f13776c0;
    }

    public void r0() {
        this.f13807s = true;
    }

    public Object s() {
        return this.f13804q0;
    }

    public boolean s0() {
        b[] bVarArr = this.Z;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        if (bVar != bVar2 || bVarArr[1] != bVar2) {
            return false;
        }
        return true;
    }

    public String t() {
        return this.f13812u0;
    }

    public void t0() {
        this.O.q();
        this.P.q();
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.f13772a0 = null;
        this.I = 0.0f;
        this.f13774b0 = 0;
        this.f13776c0 = 0;
        this.f13778d0 = 0.0f;
        this.f13780e0 = -1;
        this.f13782f0 = 0;
        this.f13784g0 = 0;
        this.f13790j0 = 0;
        this.f13792k0 = 0;
        this.f13794l0 = 0;
        this.f13796m0 = 0;
        this.f13798n0 = 0;
        float f6 = K0;
        this.f13800o0 = f6;
        this.f13802p0 = f6;
        b[] bVarArr = this.Z;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f13804q0 = null;
        this.f13806r0 = 0;
        this.f13808s0 = 0;
        this.f13814v0 = null;
        this.f13816w0 = false;
        this.f13818x0 = false;
        this.f13822z0 = 0;
        this.A0 = 0;
        this.B0 = false;
        this.C0 = false;
        float[] fArr = this.D0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f13809t = -1;
        this.f13811u = -1;
        int[] iArr = this.H;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f13815w = 0;
        this.f13817x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.f13821z = 0;
        this.C = 0;
        this.f13785h = false;
        this.F = -1;
        this.G = 1.0f;
        this.f13820y0 = false;
        boolean[] zArr = this.f13783g;
        zArr[0] = true;
        zArr[1] = true;
        this.L = false;
        boolean[] zArr2 = this.Y;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f13787i = true;
        int[] iArr2 = this.f13819y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f13793l = -1;
        this.f13795m = -1;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f13814v0 == null) {
            str = "";
        } else {
            str = "type: " + this.f13814v0 + " ";
        }
        sb.append(str);
        if (this.f13812u0 != null) {
            str2 = "id: " + this.f13812u0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f13782f0);
        sb.append(", ");
        sb.append(this.f13784g0);
        sb.append(") - (");
        sb.append(this.f13774b0);
        sb.append(" x ");
        sb.append(this.f13776c0);
        sb.append(")");
        return sb.toString();
    }

    public b u(int i6) {
        if (i6 == 0) {
            return A();
        }
        if (i6 == 1) {
            return T();
        }
        return null;
    }

    public void u0() {
        e K = K();
        if (K == null || !(K instanceof f) || !((f) K()).L1()) {
            int size = this.X.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((d) this.X.get(i6)).q();
            }
        }
    }

    public float v() {
        return this.f13778d0;
    }

    public void v0() {
        this.f13801p = false;
        this.f13803q = false;
        this.f13805r = false;
        this.f13807s = false;
        int size = this.X.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((d) this.X.get(i6)).r();
        }
    }

    public int w() {
        return this.f13780e0;
    }

    public void w0(androidx.constraintlayout.core.b bVar) {
        this.O.s(bVar);
        this.P.s(bVar);
        this.Q.s(bVar);
        this.R.s(bVar);
        this.S.s(bVar);
        this.V.s(bVar);
        this.T.s(bVar);
        this.U.s(bVar);
    }

    public int x() {
        if (this.f13808s0 == 8) {
            return 0;
        }
        return this.f13776c0;
    }

    public float y() {
        return this.f13800o0;
    }

    public int z() {
        return this.f13822z0;
    }
}
