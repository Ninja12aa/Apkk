package com.genexus.android.core.usercontrols.matrixgrid;

import android.content.Context;
import android.graphics.Rect;
import e3.h;
import k3.d0;
import k3.m;
import k3.n;
import u3.g0;

/* loaded from: classes.dex */
public class c extends com.genexus.android.core.controls.grids.a {
    private Float A;
    private Float B;
    private int C;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private m J;

    /* renamed from: d, reason: collision with root package name */
    private String f7559d;

    /* renamed from: e, reason: collision with root package name */
    private String f7560e;

    /* renamed from: f, reason: collision with root package name */
    private String f7561f;

    /* renamed from: g, reason: collision with root package name */
    private String f7562g;

    /* renamed from: h, reason: collision with root package name */
    private String f7563h;

    /* renamed from: i, reason: collision with root package name */
    private String f7564i;

    /* renamed from: j, reason: collision with root package name */
    private String f7565j;

    /* renamed from: k, reason: collision with root package name */
    private String f7566k;

    /* renamed from: l, reason: collision with root package name */
    private String f7567l;

    /* renamed from: m, reason: collision with root package name */
    private String f7568m;

    /* renamed from: n, reason: collision with root package name */
    private String f7569n;

    /* renamed from: o, reason: collision with root package name */
    private String f7570o;

    /* renamed from: p, reason: collision with root package name */
    private String f7571p;

    /* renamed from: q, reason: collision with root package name */
    private String f7572q;

    /* renamed from: r, reason: collision with root package name */
    private String f7573r;

    /* renamed from: s, reason: collision with root package name */
    private String f7574s;

    /* renamed from: t, reason: collision with root package name */
    private h f7575t;

    /* renamed from: u, reason: collision with root package name */
    private h f7576u;

    /* renamed from: v, reason: collision with root package name */
    private r3.f f7577v;

    /* renamed from: w, reason: collision with root package name */
    private r3.f f7578w;

    /* renamed from: x, reason: collision with root package name */
    private int f7579x;

    /* renamed from: y, reason: collision with root package name */
    private Float f7580y;

    /* renamed from: z, reason: collision with root package name */
    private Float f7581z;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private float f7582a;

        /* renamed from: b, reason: collision with root package name */
        private float f7583b;

        /* JADX INFO: Access modifiers changed from: private */
        public float b() {
            return this.f7582a;
        }

        public float c() {
            return this.f7583b;
        }

        public void d(float f10) {
            this.f7583b = f10;
        }

        public void e(float f10) {
            this.f7582a = f10;
        }
    }

    /* renamed from: com.genexus.android.core.usercontrols.matrixgrid.c$c, reason: collision with other inner class name */
    private class C0122c {

        /* renamed from: a, reason: collision with root package name */
        private float f7584a;

        /* renamed from: b, reason: collision with root package name */
        private float f7585b;

        /* renamed from: c, reason: collision with root package name */
        private float f7586c;

        /* renamed from: d, reason: collision with root package name */
        private int f7587d;

        /* renamed from: e, reason: collision with root package name */
        private float f7588e;

        /* renamed from: f, reason: collision with root package name */
        private float f7589f;

        private C0122c() {
            this.f7589f = -1.0f;
        }

        public b a(Object obj, Object obj2) {
            float floatValue = ((Float) obj).floatValue();
            float floatValue2 = ((Float) obj2).floatValue();
            b bVar = new b();
            float f10 = this.f7585b;
            float f11 = this.f7584a;
            float f12 = (f10 - f11) / (this.f7587d - 1);
            float f13 = floatValue - f11;
            float f14 = floatValue2 - floatValue;
            float f15 = 0.0f;
            if (f14 == 0.0f) {
                f14 = f12;
            }
            float f16 = c.this.L() ? (this.f7589f / this.f7586c) * f12 : -1.0f;
            float f17 = this.f7586c;
            if (c.this.L() && Math.abs(f16 - f13) < 1.0E-7d) {
                f17 = this.f7588e;
            }
            if (c.this.L() && f16 < f13) {
                f15 = this.f7588e - this.f7586c;
            }
            bVar.e(((f13 * this.f7586c) / f12) + f15);
            bVar.d((f14 * f17) / f12);
            return bVar;
        }

        public void b(float f10, float f11, float f12, float f13, float f14, int i10, float f15) {
            this.f7584a = f10;
            this.f7585b = f11;
            this.f7586c = f12;
            this.f7587d = i10;
            this.f7588e = f13;
            this.f7589f = f14;
        }
    }

    public c(Context context, n nVar) {
        super(context, nVar);
        this.f7579x = -1;
    }

    private C0122c h() {
        return new C0122c();
    }

    private C0122c i() {
        return new C0122c();
    }

    private static float j(String str) {
        return g0.f34473r.getDate(str).getTime() / 1000;
    }

    private int n() {
        return this.f7577v.size();
    }

    private float o() {
        if (this.f7581z == null) {
            this.f7581z = Float.valueOf(A(((r3.b) this.f7577v.get(r0.size() - 1)).k(this.f7569n)));
        }
        return this.f7581z.floatValue();
    }

    private float p() {
        if (this.B == null) {
            this.B = Float.valueOf(H(((r3.b) this.f7578w.get(r0.size() - 1)).k(this.f7572q)));
        }
        return this.B.floatValue();
    }

    private float q() {
        if (this.f7580y == null) {
            this.f7580y = Float.valueOf(A(((r3.b) this.f7577v.get(0)).k(this.f7569n)));
        }
        return this.f7580y.floatValue();
    }

    private float r() {
        if (this.A == null) {
            this.A = Float.valueOf(H(((r3.b) this.f7578w.get(0)).k(this.f7572q)));
        }
        return this.A.floatValue();
    }

    private int s() {
        return this.f7578w.size();
    }

    public float A(String str) {
        return (this.f7575t.getType().equals("date") || this.f7575t.getType().equals("datetime")) ? j(str) : Float.parseFloat(str);
    }

    String B() {
        return this.f7561f;
    }

    String C() {
        return this.f7562g;
    }

    String D() {
        return this.f7570o;
    }

    public String E() {
        return this.f7571p;
    }

    public r3.f F() {
        return this.f7578w;
    }

    public int G() {
        return this.G;
    }

    public float H(String str) {
        return (this.f7576u.getType().equals("date") || this.f7576u.getType().equals("datetime")) ? j(str) : Float.parseFloat(str);
    }

    String I() {
        return this.f7560e;
    }

    String J() {
        return this.f7573r;
    }

    public String K() {
        return this.f7574s;
    }

    public boolean L() {
        return this.f7579x != -1;
    }

    public boolean M(int i10) {
        return L() && this.f7579x == i10;
    }

    public void N(d5.c cVar, d0 d0Var) {
        m mVar;
        r3.b g10 = ((d5.e) cVar).g();
        if (g10 == null || (mVar = this.J) == null) {
            return;
        }
        String k10 = mVar.k("@MatrixGridXAxisSDT");
        this.f7577v = (r3.f) g10.a(k10);
        h a10 = g10.getDefinition().a(k10.replace("&", ""));
        if (a10 != null) {
            this.f7575t = ((q3.c) a10.a1(q3.c.class)).h(this.f7569n);
        }
        String k11 = this.J.k("@MatrixGridYAxisSDT");
        this.f7578w = (r3.f) g10.a(k11);
        h a11 = g10.getDefinition().a(k11.replace("&", ""));
        if (a11 != null) {
            this.f7576u = ((q3.c) a11.a1(q3.c.class)).h(this.f7572q);
        }
        this.f7579x = -1;
        for (int i10 = 0; i10 < this.f7578w.size(); i10++) {
            if (((r3.b) this.f7578w.get(i10)).R(this.f7563h)) {
                this.f7579x = i10;
            }
        }
        this.C = d0.b(d0Var.c(), this.f7564i);
        this.D = d0.b(d0Var.a(), this.f7565j);
        this.E = d0.b(d0Var.a(), this.f7566k);
        this.F = d0.b(d0Var.a(), this.f7567l);
        this.G = d0.b(d0Var.c(), this.f7568m);
        this.H = this.C * y().size();
        this.I = (this.D * F().size()) + (L() ? t() : 0);
        this.f7580y = null;
        this.f7581z = null;
        this.A = null;
        this.B = null;
    }

    @Override // com.genexus.android.core.controls.grids.a
    protected void f(n nVar, m mVar) {
        this.J = mVar;
        this.f7564i = mVar.k("@MatrixGridCellWidth");
        this.f7565j = mVar.k("@MatrixGridCellHeight");
        this.f7566k = mVar.k("@MatrixGridSelectedCellHeight");
        this.f7567l = mVar.k("@MatrixGridxAxisHeight");
        this.f7568m = mVar.k("@MatrixGridyAxisWidth");
        this.f7569n = mVar.k("@MatrixGridXAxisIdField").replace("item(0).", "");
        this.f7570o = mVar.k("@MatrixGridXAxisDescField").replace("item(0).", "");
        this.f7571p = mVar.k("@MatrixGridXAxisTitleField").replace("item(0).", "");
        this.f7572q = mVar.k("@MatrixGridYAxisIdField").replace("item(0).", "");
        this.f7573r = mVar.k("@MatrixGridYAxisDescField").replace("item(0).", "");
        this.f7574s = mVar.k("@MatrixGridYAxisTitleField").replace("item(0).", "");
        this.f7563h = mVar.k("@MatrixGridYAxisSelectionFlagField").replace("item(0).", "");
        this.f7561f = d("@MatrixGridXDataFromAttribute", "@MatrixGridXDataFromFieldSpecifier");
        this.f7562g = d("@MatrixGridXDataToAttribute", "@MatrixGridXDataToFieldSpecifier");
        this.f7559d = d("@MatrixGridYDataFromAttribute", "@MatrixGridYDataFromFieldSpecifier");
        this.f7560e = d("@MatrixGridYDataToAttribute", "@MatrixGridYDataToFieldSpecifier");
    }

    public Rect g(float f10, float f11, float f12, float f13, float f14) {
        C0122c h10 = h();
        float q10 = q();
        float o10 = o();
        int i10 = this.C;
        h10.b(q10, o10, i10, i10, -1.0f, n(), 0.0f);
        b a10 = h10.a(Float.valueOf(f10), Float.valueOf(f11));
        C0122c i11 = i();
        i11.b(r(), p(), this.D, this.E, f14, s(), 0.0f);
        b a11 = i11.a(Float.valueOf(f12), Float.valueOf(f13));
        return new Rect((int) a10.b(), (int) a11.b(), (int) (a10.b() + a10.c()), (int) (a11.b() + a11.c()));
    }

    String k() {
        return this.f7559d;
    }

    public int l() {
        return this.D;
    }

    public int m() {
        return this.C;
    }

    public int t() {
        return this.E - this.D;
    }

    public int u() {
        return this.E;
    }

    public int v() {
        return this.f7579x;
    }

    public int w() {
        return this.I;
    }

    public int x() {
        return this.H;
    }

    public r3.f y() {
        return this.f7577v;
    }

    public int z() {
        return this.F;
    }
}
