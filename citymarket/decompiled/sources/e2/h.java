package e2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import com.medallia.digital.mobilesdk.j3;
import e2.b;
import e2.e;
import e2.g;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;
import org.apache.commons.io.FileUtils;

/* loaded from: classes.dex */
class h {

    /* renamed from: i, reason: collision with root package name */
    private static HashSet f26881i;

    /* renamed from: a, reason: collision with root package name */
    private Canvas f26882a;

    /* renamed from: b, reason: collision with root package name */
    private float f26883b;

    /* renamed from: c, reason: collision with root package name */
    private e2.g f26884c;

    /* renamed from: d, reason: collision with root package name */
    private C0199h f26885d;

    /* renamed from: e, reason: collision with root package name */
    private Stack f26886e;

    /* renamed from: f, reason: collision with root package name */
    private Stack f26887f;

    /* renamed from: g, reason: collision with root package name */
    private Stack f26888g;

    /* renamed from: h, reason: collision with root package name */
    private b.q f26889h = null;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26890a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f26891b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f26892c;

        static {
            int[] iArr = new int[g.e0.d.values().length];
            f26892c = iArr;
            try {
                iArr[g.e0.d.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26892c[g.e0.d.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26892c[g.e0.d.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[g.e0.c.values().length];
            f26891b = iArr2;
            try {
                iArr2[g.e0.c.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26891b[g.e0.c.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26891b[g.e0.c.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[e.a.values().length];
            f26890a = iArr3;
            try {
                iArr3[e.a.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26890a[e.a.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26890a[e.a.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26890a[e.a.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26890a[e.a.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26890a[e.a.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26890a[e.a.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26890a[e.a.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private class b implements g.x {

        /* renamed from: b, reason: collision with root package name */
        private float f26894b;

        /* renamed from: c, reason: collision with root package name */
        private float f26895c;

        /* renamed from: h, reason: collision with root package name */
        private boolean f26900h;

        /* renamed from: a, reason: collision with root package name */
        private List f26893a = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        private c f26896d = null;

        /* renamed from: e, reason: collision with root package name */
        private boolean f26897e = false;

        /* renamed from: f, reason: collision with root package name */
        private boolean f26898f = true;

        /* renamed from: g, reason: collision with root package name */
        private int f26899g = -1;

        b(g.w wVar) {
            if (wVar == null) {
                return;
            }
            wVar.h(this);
            if (this.f26900h) {
                this.f26896d.b((c) this.f26893a.get(this.f26899g));
                this.f26893a.set(this.f26899g, this.f26896d);
                this.f26900h = false;
            }
            c cVar = this.f26896d;
            if (cVar != null) {
                this.f26893a.add(cVar);
            }
        }

        @Override // e2.g.x
        public void a(float f10, float f11, float f12, float f13) {
            this.f26896d.a(f10, f11);
            this.f26893a.add(this.f26896d);
            this.f26896d = h.this.new c(f12, f13, f12 - f10, f13 - f11);
            this.f26900h = false;
        }

        @Override // e2.g.x
        public void b(float f10, float f11) {
            if (this.f26900h) {
                this.f26896d.b((c) this.f26893a.get(this.f26899g));
                this.f26893a.set(this.f26899g, this.f26896d);
                this.f26900h = false;
            }
            c cVar = this.f26896d;
            if (cVar != null) {
                this.f26893a.add(cVar);
            }
            this.f26894b = f10;
            this.f26895c = f11;
            this.f26896d = h.this.new c(f10, f11, 0.0f, 0.0f);
            this.f26899g = this.f26893a.size();
        }

        @Override // e2.g.x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            if (this.f26898f || this.f26897e) {
                this.f26896d.a(f10, f11);
                this.f26893a.add(this.f26896d);
                this.f26897e = false;
            }
            this.f26896d = h.this.new c(f14, f15, f14 - f12, f15 - f13);
            this.f26900h = false;
        }

        @Override // e2.g.x
        public void close() {
            this.f26893a.add(this.f26896d);
            e(this.f26894b, this.f26895c);
            this.f26900h = true;
        }

        @Override // e2.g.x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            this.f26897e = true;
            this.f26898f = false;
            c cVar = this.f26896d;
            h.h(cVar.f26902a, cVar.f26903b, f10, f11, f12, z10, z11, f13, f14, this);
            this.f26898f = true;
            this.f26900h = false;
        }

        @Override // e2.g.x
        public void e(float f10, float f11) {
            this.f26896d.a(f10, f11);
            this.f26893a.add(this.f26896d);
            h hVar = h.this;
            c cVar = this.f26896d;
            this.f26896d = hVar.new c(f10, f11, f10 - cVar.f26902a, f11 - cVar.f26903b);
            this.f26900h = false;
        }

        List f() {
            return this.f26893a;
        }
    }

    private class c {

        /* renamed from: a, reason: collision with root package name */
        float f26902a;

        /* renamed from: b, reason: collision with root package name */
        float f26903b;

        /* renamed from: c, reason: collision with root package name */
        float f26904c;

        /* renamed from: d, reason: collision with root package name */
        float f26905d;

        /* renamed from: e, reason: collision with root package name */
        boolean f26906e = false;

        c(float f10, float f11, float f12, float f13) {
            this.f26904c = 0.0f;
            this.f26905d = 0.0f;
            this.f26902a = f10;
            this.f26903b = f11;
            double sqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (sqrt != 0.0d) {
                this.f26904c = (float) (f12 / sqrt);
                this.f26905d = (float) (f13 / sqrt);
            }
        }

        void a(float f10, float f11) {
            float f12 = f10 - this.f26902a;
            float f13 = f11 - this.f26903b;
            double sqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (sqrt != 0.0d) {
                f12 = (float) (f12 / sqrt);
                f13 = (float) (f13 / sqrt);
            }
            float f14 = this.f26904c;
            if (f12 == (-f14) && f13 == (-this.f26905d)) {
                this.f26906e = true;
                this.f26904c = -f13;
            } else {
                this.f26904c = f14 + f12;
                f12 = this.f26905d + f13;
            }
            this.f26905d = f12;
        }

        void b(c cVar) {
            float f10 = cVar.f26904c;
            float f11 = this.f26904c;
            if (f10 == (-f11)) {
                float f12 = cVar.f26905d;
                if (f12 == (-this.f26905d)) {
                    this.f26906e = true;
                    this.f26904c = -f12;
                    this.f26905d = cVar.f26904c;
                    return;
                }
            }
            this.f26904c = f11 + f10;
            this.f26905d += cVar.f26905d;
        }

        public String toString() {
            return "(" + this.f26902a + "," + this.f26903b + " " + this.f26904c + "," + this.f26905d + ")";
        }
    }

    private class d implements g.x {

        /* renamed from: a, reason: collision with root package name */
        Path f26908a = new Path();

        /* renamed from: b, reason: collision with root package name */
        float f26909b;

        /* renamed from: c, reason: collision with root package name */
        float f26910c;

        d(g.w wVar) {
            if (wVar == null) {
                return;
            }
            wVar.h(this);
        }

        @Override // e2.g.x
        public void a(float f10, float f11, float f12, float f13) {
            this.f26908a.quadTo(f10, f11, f12, f13);
            this.f26909b = f12;
            this.f26910c = f13;
        }

        @Override // e2.g.x
        public void b(float f10, float f11) {
            this.f26908a.moveTo(f10, f11);
            this.f26909b = f10;
            this.f26910c = f11;
        }

        @Override // e2.g.x
        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f26908a.cubicTo(f10, f11, f12, f13, f14, f15);
            this.f26909b = f14;
            this.f26910c = f15;
        }

        @Override // e2.g.x
        public void close() {
            this.f26908a.close();
        }

        @Override // e2.g.x
        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            h.h(this.f26909b, this.f26910c, f10, f11, f12, z10, z11, f13, f14, this);
            this.f26909b = f13;
            this.f26910c = f14;
        }

        @Override // e2.g.x
        public void e(float f10, float f11) {
            this.f26908a.lineTo(f10, f11);
            this.f26909b = f10;
            this.f26910c = f11;
        }

        Path f() {
            return this.f26908a;
        }
    }

    private class e extends f {

        /* renamed from: e, reason: collision with root package name */
        private Path f26912e;

        e(Path path, float f10, float f11) {
            super(f10, f11);
            this.f26912e = path;
        }

        @Override // e2.h.f, e2.h.j
        public void b(String str) {
            if (h.this.Y0()) {
                if (h.this.f26885d.f26922b) {
                    h.this.f26882a.drawTextOnPath(str, this.f26912e, this.f26914b, this.f26915c, h.this.f26885d.f26924d);
                }
                if (h.this.f26885d.f26923c) {
                    h.this.f26882a.drawTextOnPath(str, this.f26912e, this.f26914b, this.f26915c, h.this.f26885d.f26925e);
                }
            }
            this.f26914b += h.this.f26885d.f26924d.measureText(str);
        }
    }

    private class f extends j {

        /* renamed from: b, reason: collision with root package name */
        float f26914b;

        /* renamed from: c, reason: collision with root package name */
        float f26915c;

        f(float f10, float f11) {
            super(h.this, null);
            this.f26914b = f10;
            this.f26915c = f11;
        }

        @Override // e2.h.j
        public void b(String str) {
            h.y("TextSequence render", new Object[0]);
            if (h.this.Y0()) {
                if (h.this.f26885d.f26922b) {
                    h.this.f26882a.drawText(str, this.f26914b, this.f26915c, h.this.f26885d.f26924d);
                }
                if (h.this.f26885d.f26923c) {
                    h.this.f26882a.drawText(str, this.f26914b, this.f26915c, h.this.f26885d.f26925e);
                }
            }
            this.f26914b += h.this.f26885d.f26924d.measureText(str);
        }
    }

    private class g extends j {

        /* renamed from: b, reason: collision with root package name */
        float f26917b;

        /* renamed from: c, reason: collision with root package name */
        float f26918c;

        /* renamed from: d, reason: collision with root package name */
        Path f26919d;

        g(float f10, float f11, Path path) {
            super(h.this, null);
            this.f26917b = f10;
            this.f26918c = f11;
            this.f26919d = path;
        }

        @Override // e2.h.j
        public boolean a(g.y0 y0Var) {
            if (!(y0Var instanceof g.z0)) {
                return true;
            }
            h.Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // e2.h.j
        public void b(String str) {
            if (h.this.Y0()) {
                Path path = new Path();
                h.this.f26885d.f26924d.getTextPath(str, 0, str.length(), this.f26917b, this.f26918c, path);
                this.f26919d.addPath(path);
            }
            this.f26917b += h.this.f26885d.f26924d.measureText(str);
        }
    }

    /* renamed from: e2.h$h, reason: collision with other inner class name */
    private class C0199h {

        /* renamed from: a, reason: collision with root package name */
        g.e0 f26921a;

        /* renamed from: b, reason: collision with root package name */
        boolean f26922b;

        /* renamed from: c, reason: collision with root package name */
        boolean f26923c;

        /* renamed from: d, reason: collision with root package name */
        Paint f26924d;

        /* renamed from: e, reason: collision with root package name */
        Paint f26925e;

        /* renamed from: f, reason: collision with root package name */
        g.b f26926f;

        /* renamed from: g, reason: collision with root package name */
        g.b f26927g;

        /* renamed from: h, reason: collision with root package name */
        boolean f26928h;

        C0199h() {
            Paint paint = new Paint();
            this.f26924d = paint;
            paint.setFlags(193);
            this.f26924d.setHinting(0);
            this.f26924d.setStyle(Paint.Style.FILL);
            Paint paint2 = this.f26924d;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.f26925e = paint3;
            paint3.setFlags(193);
            this.f26925e.setHinting(0);
            this.f26925e.setStyle(Paint.Style.STROKE);
            this.f26925e.setTypeface(typeface);
            this.f26921a = g.e0.a();
        }

        C0199h(C0199h c0199h) {
            this.f26922b = c0199h.f26922b;
            this.f26923c = c0199h.f26923c;
            this.f26924d = new Paint(c0199h.f26924d);
            this.f26925e = new Paint(c0199h.f26925e);
            g.b bVar = c0199h.f26926f;
            if (bVar != null) {
                this.f26926f = new g.b(bVar);
            }
            g.b bVar2 = c0199h.f26927g;
            if (bVar2 != null) {
                this.f26927g = new g.b(bVar2);
            }
            this.f26928h = c0199h.f26928h;
            try {
                this.f26921a = (g.e0) c0199h.f26921a.clone();
            } catch (CloneNotSupportedException e10) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e10);
                this.f26921a = g.e0.a();
            }
        }
    }

    private class i extends j {

        /* renamed from: b, reason: collision with root package name */
        float f26930b;

        /* renamed from: c, reason: collision with root package name */
        float f26931c;

        /* renamed from: d, reason: collision with root package name */
        RectF f26932d;

        i(float f10, float f11) {
            super(h.this, null);
            this.f26932d = new RectF();
            this.f26930b = f10;
            this.f26931c = f11;
        }

        @Override // e2.h.j
        public boolean a(g.y0 y0Var) {
            if (!(y0Var instanceof g.z0)) {
                return true;
            }
            g.z0 z0Var = (g.z0) y0Var;
            g.n0 q10 = y0Var.f26824a.q(z0Var.f26878o);
            if (q10 == null) {
                h.F("TextPath path reference '%s' not found", z0Var.f26878o);
                return false;
            }
            g.v vVar = (g.v) q10;
            Path f10 = h.this.new d(vVar.f26861o).f();
            Matrix matrix = vVar.f26813n;
            if (matrix != null) {
                f10.transform(matrix);
            }
            RectF rectF = new RectF();
            f10.computeBounds(rectF, true);
            this.f26932d.union(rectF);
            return false;
        }

        @Override // e2.h.j
        public void b(String str) {
            if (h.this.Y0()) {
                Rect rect = new Rect();
                h.this.f26885d.f26924d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f26930b, this.f26931c);
                this.f26932d.union(rectF);
            }
            this.f26930b += h.this.f26885d.f26924d.measureText(str);
        }
    }

    private abstract class j {
        private j() {
        }

        public boolean a(g.y0 y0Var) {
            return true;
        }

        public abstract void b(String str);

        /* synthetic */ j(h hVar, a aVar) {
            this();
        }
    }

    private class k extends j {

        /* renamed from: b, reason: collision with root package name */
        float f26935b;

        private k() {
            super(h.this, null);
            this.f26935b = 0.0f;
        }

        @Override // e2.h.j
        public void b(String str) {
            this.f26935b += h.this.f26885d.f26924d.measureText(str);
        }

        /* synthetic */ k(h hVar, a aVar) {
            this();
        }
    }

    h(Canvas canvas, float f10) {
        this.f26882a = canvas;
        this.f26883b = f10;
    }

    private boolean A() {
        Boolean bool = this.f26885d.f26921a.A;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private void A0(g.n0 n0Var) {
        if (n0Var instanceof g.t) {
            return;
        }
        S0();
        u(n0Var);
        if (n0Var instanceof g.f0) {
            x0((g.f0) n0Var);
        } else if (n0Var instanceof g.e1) {
            E0((g.e1) n0Var);
        } else if (n0Var instanceof g.s0) {
            B0((g.s0) n0Var);
        } else if (n0Var instanceof g.m) {
            q0((g.m) n0Var);
        } else if (n0Var instanceof g.o) {
            r0((g.o) n0Var);
        } else if (n0Var instanceof g.v) {
            t0((g.v) n0Var);
        } else if (n0Var instanceof g.b0) {
            w0((g.b0) n0Var);
        } else if (n0Var instanceof g.d) {
            o0((g.d) n0Var);
        } else if (n0Var instanceof g.i) {
            p0((g.i) n0Var);
        } else if (n0Var instanceof g.q) {
            s0((g.q) n0Var);
        } else if (n0Var instanceof g.a0) {
            v0((g.a0) n0Var);
        } else if (n0Var instanceof g.z) {
            u0((g.z) n0Var);
        } else if (n0Var instanceof g.w0) {
            D0((g.w0) n0Var);
        }
        R0();
    }

    private void B(g.k0 k0Var, Path path) {
        g.o0 o0Var = this.f26885d.f26921a.f26714b;
        if (o0Var instanceof g.u) {
            g.n0 q10 = this.f26884c.q(((g.u) o0Var).f26857a);
            if (q10 instanceof g.y) {
                L(k0Var, path, (g.y) q10);
                return;
            }
        }
        this.f26882a.drawPath(path, this.f26885d.f26924d);
    }

    private void B0(g.s0 s0Var) {
        y("Switch render", new Object[0]);
        W0(this.f26885d, s0Var);
        if (A()) {
            Matrix matrix = s0Var.f26819o;
            if (matrix != null) {
                this.f26882a.concat(matrix);
            }
            p(s0Var);
            boolean m02 = m0();
            K0(s0Var);
            if (m02) {
                j0(s0Var);
            }
            U0(s0Var);
        }
    }

    private void C(Path path) {
        C0199h c0199h = this.f26885d;
        if (c0199h.f26921a.L != g.e0.i.NonScalingStroke) {
            this.f26882a.drawPath(path, c0199h.f26925e);
            return;
        }
        Matrix matrix = this.f26882a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f26882a.setMatrix(new Matrix());
        Shader shader = this.f26885d.f26925e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f26882a.drawPath(path2, this.f26885d.f26925e);
        this.f26882a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    private void C0(g.t0 t0Var, g.b bVar) {
        y("Symbol render", new Object[0]);
        if (bVar.f26684c == 0.0f || bVar.f26685d == 0.0f) {
            return;
        }
        e2.e eVar = t0Var.f26834o;
        if (eVar == null) {
            eVar = e2.e.f26641e;
        }
        W0(this.f26885d, t0Var);
        C0199h c0199h = this.f26885d;
        c0199h.f26926f = bVar;
        if (!c0199h.f26921a.f26734v.booleanValue()) {
            g.b bVar2 = this.f26885d.f26926f;
            O0(bVar2.f26682a, bVar2.f26683b, bVar2.f26684c, bVar2.f26685d);
        }
        g.b bVar3 = t0Var.f26850p;
        if (bVar3 != null) {
            this.f26882a.concat(o(this.f26885d.f26926f, bVar3, eVar));
            this.f26885d.f26927g = t0Var.f26850p;
        } else {
            Canvas canvas = this.f26882a;
            g.b bVar4 = this.f26885d.f26926f;
            canvas.translate(bVar4.f26682a, bVar4.f26683b);
        }
        boolean m02 = m0();
        F0(t0Var, true);
        if (m02) {
            j0(t0Var);
        }
        U0(t0Var);
    }

    private float D(float f10, float f11, float f12, float f13) {
        return (f10 * f12) + (f11 * f13);
    }

    private void D0(g.w0 w0Var) {
        y("Text render", new Object[0]);
        W0(this.f26885d, w0Var);
        if (A()) {
            Matrix matrix = w0Var.f26868s;
            if (matrix != null) {
                this.f26882a.concat(matrix);
            }
            List list = w0Var.f26678o;
            float f10 = 0.0f;
            float e10 = (list == null || list.size() == 0) ? 0.0f : ((g.p) w0Var.f26678o.get(0)).e(this);
            List list2 = w0Var.f26679p;
            float f11 = (list2 == null || list2.size() == 0) ? 0.0f : ((g.p) w0Var.f26679p.get(0)).f(this);
            List list3 = w0Var.f26680q;
            float e11 = (list3 == null || list3.size() == 0) ? 0.0f : ((g.p) w0Var.f26680q.get(0)).e(this);
            List list4 = w0Var.f26681r;
            if (list4 != null && list4.size() != 0) {
                f10 = ((g.p) w0Var.f26681r.get(0)).f(this);
            }
            g.e0.f O = O();
            if (O != g.e0.f.Start) {
                float n10 = n(w0Var);
                if (O == g.e0.f.Middle) {
                    n10 /= 2.0f;
                }
                e10 -= n10;
            }
            if (w0Var.f26812h == null) {
                i iVar = new i(e10, f11);
                E(w0Var, iVar);
                RectF rectF = iVar.f26932d;
                w0Var.f26812h = new g.b(rectF.left, rectF.top, rectF.width(), iVar.f26932d.height());
            }
            U0(w0Var);
            r(w0Var);
            p(w0Var);
            boolean m02 = m0();
            E(w0Var, new f(e10 + e11, f11 + f10));
            if (m02) {
                j0(w0Var);
            }
        }
    }

    private void E(g.y0 y0Var, j jVar) {
        if (A()) {
            Iterator it = y0Var.f26788i.iterator();
            boolean z10 = true;
            while (it.hasNext()) {
                g.n0 n0Var = (g.n0) it.next();
                if (n0Var instanceof g.c1) {
                    jVar.b(T0(((g.c1) n0Var).f26696c, z10, !it.hasNext()));
                } else {
                    l0(n0Var, jVar);
                }
                z10 = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void E0(g.e1 e1Var) {
        y("Use render", new Object[0]);
        g.p pVar = e1Var.f26777s;
        if (pVar == null || !pVar.h()) {
            g.p pVar2 = e1Var.f26778t;
            if (pVar2 == null || !pVar2.h()) {
                W0(this.f26885d, e1Var);
                if (A()) {
                    g.n0 q10 = e1Var.f26824a.q(e1Var.f26774p);
                    if (q10 == null) {
                        F("Use reference '%s' not found", e1Var.f26774p);
                        return;
                    }
                    Matrix matrix = e1Var.f26819o;
                    if (matrix != null) {
                        this.f26882a.concat(matrix);
                    }
                    g.p pVar3 = e1Var.f26775q;
                    float e10 = pVar3 != null ? pVar3.e(this) : 0.0f;
                    g.p pVar4 = e1Var.f26776r;
                    this.f26882a.translate(e10, pVar4 != null ? pVar4.f(this) : 0.0f);
                    p(e1Var);
                    boolean m02 = m0();
                    i0(e1Var);
                    if (q10 instanceof g.f0) {
                        g.b f02 = f0(null, null, e1Var.f26777s, e1Var.f26778t);
                        S0();
                        y0((g.f0) q10, f02);
                    } else {
                        if (!(q10 instanceof g.t0)) {
                            A0(q10);
                            h0();
                            if (m02) {
                                j0(e1Var);
                            }
                            U0(e1Var);
                        }
                        g.p pVar5 = e1Var.f26777s;
                        if (pVar5 == null) {
                            pVar5 = new g.p(100.0f, g.d1.percent);
                        }
                        g.p pVar6 = e1Var.f26778t;
                        if (pVar6 == null) {
                            pVar6 = new g.p(100.0f, g.d1.percent);
                        }
                        g.b f03 = f0(null, null, pVar5, pVar6);
                        S0();
                        C0((g.t0) q10, f03);
                    }
                    R0();
                    h0();
                    if (m02) {
                    }
                    U0(e1Var);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void F(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    private void F0(g.j0 j0Var, boolean z10) {
        if (z10) {
            i0(j0Var);
        }
        Iterator it = j0Var.a().iterator();
        while (it.hasNext()) {
            A0((g.n0) it.next());
        }
        if (z10) {
            h0();
        }
    }

    private void G(g.y0 y0Var, StringBuilder sb2) {
        Iterator it = y0Var.f26788i.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            g.n0 n0Var = (g.n0) it.next();
            if (n0Var instanceof g.y0) {
                G((g.y0) n0Var, sb2);
            } else if (n0Var instanceof g.c1) {
                sb2.append(T0(((g.c1) n0Var).f26696c, z10, !it.hasNext()));
            }
            z10 = false;
        }
    }

    private void H(g.j jVar, String str) {
        g.n0 q10 = jVar.f26824a.q(str);
        if (q10 == null) {
            Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(q10 instanceof g.j)) {
            F("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (q10 == jVar) {
            F("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        g.j jVar2 = (g.j) q10;
        if (jVar.f26804i == null) {
            jVar.f26804i = jVar2.f26804i;
        }
        if (jVar.f26805j == null) {
            jVar.f26805j = jVar2.f26805j;
        }
        if (jVar.f26806k == null) {
            jVar.f26806k = jVar2.f26806k;
        }
        if (jVar.f26803h.isEmpty()) {
            jVar.f26803h = jVar2.f26803h;
        }
        try {
            if (jVar instanceof g.m0) {
                I((g.m0) jVar, (g.m0) q10);
            } else {
                J((g.q0) jVar, (g.q0) q10);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = jVar2.f26807l;
        if (str2 != null) {
            H(jVar, str2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0106, code lost:
    
        if (r7 != 8) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void H0(g.r rVar, c cVar) {
        float f10;
        g.b bVar;
        boolean m02;
        float f11;
        float f12;
        float f13;
        S0();
        Float f14 = rVar.f26849v;
        float f15 = 0.0f;
        if (f14 != null) {
            if (Float.isNaN(f14.floatValue())) {
                float f16 = cVar.f26904c;
                if (f16 != 0.0f || cVar.f26905d != 0.0f) {
                    f10 = (float) Math.toDegrees(Math.atan2(cVar.f26905d, f16));
                }
            } else {
                f10 = rVar.f26849v.floatValue();
            }
            float b10 = !rVar.f26844q ? 1.0f : this.f26885d.f26921a.f26719g.b(this.f26883b);
            this.f26885d = M(rVar);
            Matrix matrix = new Matrix();
            matrix.preTranslate(cVar.f26902a, cVar.f26903b);
            matrix.preRotate(f10);
            matrix.preScale(b10, b10);
            g.p pVar = rVar.f26845r;
            float e10 = pVar == null ? pVar.e(this) : 0.0f;
            g.p pVar2 = rVar.f26846s;
            float f17 = pVar2 == null ? pVar2.f(this) : 0.0f;
            g.p pVar3 = rVar.f26847t;
            float e11 = pVar3 == null ? pVar3.e(this) : 3.0f;
            g.p pVar4 = rVar.f26848u;
            float f18 = pVar4 != null ? pVar4.f(this) : 3.0f;
            bVar = rVar.f26850p;
            if (bVar == null) {
                float f19 = e11 / bVar.f26684c;
                float f20 = f18 / bVar.f26685d;
                e2.e eVar = rVar.f26834o;
                if (eVar == null) {
                    eVar = e2.e.f26641e;
                }
                if (!eVar.equals(e2.e.f26640d)) {
                    f19 = eVar.b() == e.b.slice ? Math.max(f19, f20) : Math.min(f19, f20);
                    f20 = f19;
                }
                matrix.preTranslate((-e10) * f19, (-f17) * f20);
                this.f26882a.concat(matrix);
                g.b bVar2 = rVar.f26850p;
                float f21 = bVar2.f26684c * f19;
                float f22 = bVar2.f26685d * f20;
                int[] iArr = a.f26890a;
                switch (iArr[eVar.a().ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                        f11 = (e11 - f21) / 2.0f;
                        f12 = 0.0f - f11;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        f11 = e11 - f21;
                        f12 = 0.0f - f11;
                        break;
                    default:
                        f12 = 0.0f;
                        break;
                }
                int i10 = iArr[eVar.a().ordinal()];
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 5) {
                            if (i10 != 6) {
                                if (i10 != 7) {
                                }
                            }
                        }
                    }
                    f13 = f18 - f22;
                    f15 = 0.0f - f13;
                    if (!this.f26885d.f26921a.f26734v.booleanValue()) {
                        O0(f12, f15, e11, f18);
                    }
                    matrix.reset();
                    matrix.preScale(f19, f20);
                    this.f26882a.concat(matrix);
                }
                f13 = (f18 - f22) / 2.0f;
                f15 = 0.0f - f13;
                if (!this.f26885d.f26921a.f26734v.booleanValue()) {
                }
                matrix.reset();
                matrix.preScale(f19, f20);
                this.f26882a.concat(matrix);
            } else {
                matrix.preTranslate(-e10, -f17);
                this.f26882a.concat(matrix);
                if (!this.f26885d.f26921a.f26734v.booleanValue()) {
                    O0(0.0f, 0.0f, e11, f18);
                }
            }
            m02 = m0();
            F0(rVar, false);
            if (m02) {
                j0(rVar);
            }
            R0();
        }
        f10 = 0.0f;
        if (!rVar.f26844q) {
        }
        this.f26885d = M(rVar);
        Matrix matrix2 = new Matrix();
        matrix2.preTranslate(cVar.f26902a, cVar.f26903b);
        matrix2.preRotate(f10);
        matrix2.preScale(b10, b10);
        g.p pVar5 = rVar.f26845r;
        if (pVar5 == null) {
        }
        g.p pVar22 = rVar.f26846s;
        if (pVar22 == null) {
        }
        g.p pVar32 = rVar.f26847t;
        if (pVar32 == null) {
        }
        g.p pVar42 = rVar.f26848u;
        if (pVar42 != null) {
        }
        bVar = rVar.f26850p;
        if (bVar == null) {
        }
        m02 = m0();
        F0(rVar, false);
        if (m02) {
        }
        R0();
    }

    private void I(g.m0 m0Var, g.m0 m0Var2) {
        if (m0Var.f26820m == null) {
            m0Var.f26820m = m0Var2.f26820m;
        }
        if (m0Var.f26821n == null) {
            m0Var.f26821n = m0Var2.f26821n;
        }
        if (m0Var.f26822o == null) {
            m0Var.f26822o = m0Var2.f26822o;
        }
        if (m0Var.f26823p == null) {
            m0Var.f26823p = m0Var2.f26823p;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0098 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void I0(g.l lVar) {
        g.r rVar;
        String str;
        g.r rVar2;
        String str2;
        g.r rVar3;
        List f10;
        int size;
        int i10;
        g.e0 e0Var = this.f26885d.f26921a;
        String str3 = e0Var.f26736x;
        if (str3 == null && e0Var.f26737y == null && e0Var.f26738z == null) {
            return;
        }
        if (str3 != null) {
            g.n0 q10 = lVar.f26824a.q(str3);
            if (q10 != null) {
                rVar = (g.r) q10;
                str = this.f26885d.f26921a.f26737y;
                if (str != null) {
                    g.n0 q11 = lVar.f26824a.q(str);
                    if (q11 != null) {
                        rVar2 = (g.r) q11;
                        str2 = this.f26885d.f26921a.f26738z;
                        if (str2 != null) {
                            g.n0 q12 = lVar.f26824a.q(str2);
                            if (q12 != null) {
                                rVar3 = (g.r) q12;
                                f10 = !(lVar instanceof g.v) ? new b(((g.v) lVar).f26861o).f() : lVar instanceof g.q ? k((g.q) lVar) : l((g.z) lVar);
                                if (f10 == null && (size = f10.size()) != 0) {
                                    g.e0 e0Var2 = this.f26885d.f26921a;
                                    e0Var2.f26738z = null;
                                    e0Var2.f26737y = null;
                                    e0Var2.f26736x = null;
                                    if (rVar != null) {
                                        H0(rVar, (c) f10.get(0));
                                    }
                                    if (rVar2 != null && f10.size() > 2) {
                                        c cVar = (c) f10.get(0);
                                        c cVar2 = (c) f10.get(1);
                                        i10 = 1;
                                        while (i10 < size - 1) {
                                            i10++;
                                            c cVar3 = (c) f10.get(i10);
                                            cVar = cVar2.f26906e ? n0(cVar, cVar2, cVar3) : cVar2;
                                            H0(rVar2, cVar);
                                            cVar2 = cVar3;
                                        }
                                    }
                                    if (rVar3 == null) {
                                        H0(rVar3, (c) f10.get(size - 1));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            F("Marker reference '%s' not found", this.f26885d.f26921a.f26738z);
                        }
                        rVar3 = null;
                        if (!(lVar instanceof g.v)) {
                        }
                        if (f10 == null) {
                            return;
                        }
                        g.e0 e0Var22 = this.f26885d.f26921a;
                        e0Var22.f26738z = null;
                        e0Var22.f26737y = null;
                        e0Var22.f26736x = null;
                        if (rVar != null) {
                        }
                        if (rVar2 != null) {
                            c cVar4 = (c) f10.get(0);
                            c cVar22 = (c) f10.get(1);
                            i10 = 1;
                            while (i10 < size - 1) {
                            }
                        }
                        if (rVar3 == null) {
                        }
                    } else {
                        F("Marker reference '%s' not found", this.f26885d.f26921a.f26737y);
                    }
                }
                rVar2 = null;
                str2 = this.f26885d.f26921a.f26738z;
                if (str2 != null) {
                }
                rVar3 = null;
                if (!(lVar instanceof g.v)) {
                }
                if (f10 == null) {
                }
            } else {
                F("Marker reference '%s' not found", this.f26885d.f26921a.f26736x);
            }
        }
        rVar = null;
        str = this.f26885d.f26921a.f26737y;
        if (str != null) {
        }
        rVar2 = null;
        str2 = this.f26885d.f26921a.f26738z;
        if (str2 != null) {
        }
        rVar3 = null;
        if (!(lVar instanceof g.v)) {
        }
        if (f10 == null) {
        }
    }

    private void J(g.q0 q0Var, g.q0 q0Var2) {
        if (q0Var.f26839m == null) {
            q0Var.f26839m = q0Var2.f26839m;
        }
        if (q0Var.f26840n == null) {
            q0Var.f26840n = q0Var2.f26840n;
        }
        if (q0Var.f26841o == null) {
            q0Var.f26841o = q0Var2.f26841o;
        }
        if (q0Var.f26842p == null) {
            q0Var.f26842p = q0Var2.f26842p;
        }
        if (q0Var.f26843q == null) {
            q0Var.f26843q = q0Var2.f26843q;
        }
    }

    private void J0(g.s sVar, g.k0 k0Var, g.b bVar) {
        float f10;
        float f11;
        y("Mask render", new Object[0]);
        Boolean bool = sVar.f26851o;
        if (bool == null || !bool.booleanValue()) {
            g.p pVar = sVar.f26855s;
            float d10 = pVar != null ? pVar.d(this, 1.0f) : 1.2f;
            g.p pVar2 = sVar.f26856t;
            float d11 = pVar2 != null ? pVar2.d(this, 1.0f) : 1.2f;
            f10 = d10 * bVar.f26684c;
            f11 = d11 * bVar.f26685d;
        } else {
            g.p pVar3 = sVar.f26855s;
            f10 = pVar3 != null ? pVar3.e(this) : bVar.f26684c;
            g.p pVar4 = sVar.f26856t;
            f11 = pVar4 != null ? pVar4.f(this) : bVar.f26685d;
        }
        if (f10 == 0.0f || f11 == 0.0f) {
            return;
        }
        S0();
        C0199h M = M(sVar);
        this.f26885d = M;
        M.f26921a.f26725m = Float.valueOf(1.0f);
        boolean m02 = m0();
        this.f26882a.save();
        Boolean bool2 = sVar.f26852p;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f26882a.translate(bVar.f26682a, bVar.f26683b);
            this.f26882a.scale(bVar.f26684c, bVar.f26685d);
        }
        F0(sVar, false);
        this.f26882a.restore();
        if (m02) {
            k0(k0Var, bVar);
        }
        R0();
    }

    private void K(g.y yVar, String str) {
        g.n0 q10 = yVar.f26824a.q(str);
        if (q10 == null) {
            Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(q10 instanceof g.y)) {
            F("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (q10 == yVar) {
            F("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        g.y yVar2 = (g.y) q10;
        if (yVar.f26869q == null) {
            yVar.f26869q = yVar2.f26869q;
        }
        if (yVar.f26870r == null) {
            yVar.f26870r = yVar2.f26870r;
        }
        if (yVar.f26871s == null) {
            yVar.f26871s = yVar2.f26871s;
        }
        if (yVar.f26872t == null) {
            yVar.f26872t = yVar2.f26872t;
        }
        if (yVar.f26873u == null) {
            yVar.f26873u = yVar2.f26873u;
        }
        if (yVar.f26874v == null) {
            yVar.f26874v = yVar2.f26874v;
        }
        if (yVar.f26875w == null) {
            yVar.f26875w = yVar2.f26875w;
        }
        if (yVar.f26788i.isEmpty()) {
            yVar.f26788i = yVar2.f26788i;
        }
        if (yVar.f26850p == null) {
            yVar.f26850p = yVar2.f26850p;
        }
        if (yVar.f26834o == null) {
            yVar.f26834o = yVar2.f26834o;
        }
        String str2 = yVar2.f26876x;
        if (str2 != null) {
            K(yVar, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void K0(g.s0 s0Var) {
        Set c10;
        String language = Locale.getDefault().getLanguage();
        e2.g.h();
        for (g.n0 n0Var : s0Var.a()) {
            if (n0Var instanceof g.g0) {
                g.g0 g0Var = (g.g0) n0Var;
                if (g0Var.e() == null && ((c10 = g0Var.c()) == null || (!c10.isEmpty() && c10.contains(language)))) {
                    Set requiredFeatures = g0Var.getRequiredFeatures();
                    if (requiredFeatures != null) {
                        if (f26881i == null) {
                            V();
                        }
                        if (!requiredFeatures.isEmpty() && f26881i.containsAll(requiredFeatures)) {
                        }
                    }
                    Set l10 = g0Var.l();
                    if (l10 != null) {
                        l10.isEmpty();
                    } else {
                        Set m10 = g0Var.m();
                        if (m10 == null) {
                            A0(n0Var);
                            return;
                        }
                        m10.isEmpty();
                    }
                }
            }
        }
    }

    private void L(g.k0 k0Var, Path path, g.y yVar) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        Boolean bool = yVar.f26869q;
        boolean z10 = bool != null && bool.booleanValue();
        String str = yVar.f26876x;
        if (str != null) {
            K(yVar, str);
        }
        if (z10) {
            g.p pVar = yVar.f26872t;
            f10 = pVar != null ? pVar.e(this) : 0.0f;
            g.p pVar2 = yVar.f26873u;
            f12 = pVar2 != null ? pVar2.f(this) : 0.0f;
            g.p pVar3 = yVar.f26874v;
            f13 = pVar3 != null ? pVar3.e(this) : 0.0f;
            g.p pVar4 = yVar.f26875w;
            f11 = pVar4 != null ? pVar4.f(this) : 0.0f;
        } else {
            g.p pVar5 = yVar.f26872t;
            float d10 = pVar5 != null ? pVar5.d(this, 1.0f) : 0.0f;
            g.p pVar6 = yVar.f26873u;
            float d11 = pVar6 != null ? pVar6.d(this, 1.0f) : 0.0f;
            g.p pVar7 = yVar.f26874v;
            float d12 = pVar7 != null ? pVar7.d(this, 1.0f) : 0.0f;
            g.p pVar8 = yVar.f26875w;
            float d13 = pVar8 != null ? pVar8.d(this, 1.0f) : 0.0f;
            g.b bVar = k0Var.f26812h;
            float f15 = bVar.f26682a;
            float f16 = bVar.f26684c;
            f10 = (d10 * f16) + f15;
            float f17 = bVar.f26683b;
            float f18 = bVar.f26685d;
            float f19 = d12 * f16;
            f11 = d13 * f18;
            f12 = (d11 * f18) + f17;
            f13 = f19;
        }
        if (f13 == 0.0f || f11 == 0.0f) {
            return;
        }
        e2.e eVar = yVar.f26834o;
        if (eVar == null) {
            eVar = e2.e.f26641e;
        }
        S0();
        this.f26882a.clipPath(path);
        C0199h c0199h = new C0199h();
        V0(c0199h, g.e0.a());
        c0199h.f26921a.f26734v = Boolean.FALSE;
        this.f26885d = N(yVar, c0199h);
        g.b bVar2 = k0Var.f26812h;
        Matrix matrix = yVar.f26871s;
        if (matrix != null) {
            this.f26882a.concat(matrix);
            Matrix matrix2 = new Matrix();
            if (yVar.f26871s.invert(matrix2)) {
                g.b bVar3 = k0Var.f26812h;
                g.b bVar4 = k0Var.f26812h;
                g.b bVar5 = k0Var.f26812h;
                float[] fArr = {bVar3.f26682a, bVar3.f26683b, bVar3.b(), bVar4.f26683b, bVar4.b(), k0Var.f26812h.c(), bVar5.f26682a, bVar5.c()};
                matrix2.mapPoints(fArr);
                float f20 = fArr[0];
                float f21 = fArr[1];
                RectF rectF = new RectF(f20, f21, f20, f21);
                for (int i10 = 2; i10 <= 6; i10 += 2) {
                    float f22 = fArr[i10];
                    if (f22 < rectF.left) {
                        rectF.left = f22;
                    }
                    if (f22 > rectF.right) {
                        rectF.right = f22;
                    }
                    float f23 = fArr[i10 + 1];
                    if (f23 < rectF.top) {
                        rectF.top = f23;
                    }
                    if (f23 > rectF.bottom) {
                        rectF.bottom = f23;
                    }
                }
                float f24 = rectF.left;
                float f25 = rectF.top;
                bVar2 = new g.b(f24, f25, rectF.right - f24, rectF.bottom - f25);
            }
        }
        float floor = f10 + (((float) Math.floor((bVar2.f26682a - f10) / f13)) * f13);
        float b10 = bVar2.b();
        float c10 = bVar2.c();
        g.b bVar6 = new g.b(0.0f, 0.0f, f13, f11);
        boolean m02 = m0();
        for (float floor2 = f12 + (((float) Math.floor((bVar2.f26683b - f12) / f11)) * f11); floor2 < c10; floor2 += f11) {
            float f26 = floor;
            while (f26 < b10) {
                bVar6.f26682a = f26;
                bVar6.f26683b = floor2;
                S0();
                if (this.f26885d.f26921a.f26734v.booleanValue()) {
                    f14 = floor;
                } else {
                    f14 = floor;
                    O0(bVar6.f26682a, bVar6.f26683b, bVar6.f26684c, bVar6.f26685d);
                }
                g.b bVar7 = yVar.f26850p;
                if (bVar7 != null) {
                    this.f26882a.concat(o(bVar6, bVar7, eVar));
                } else {
                    Boolean bool2 = yVar.f26870r;
                    boolean z11 = bool2 == null || bool2.booleanValue();
                    this.f26882a.translate(f26, floor2);
                    if (!z11) {
                        Canvas canvas = this.f26882a;
                        g.b bVar8 = k0Var.f26812h;
                        canvas.scale(bVar8.f26684c, bVar8.f26685d);
                    }
                }
                Iterator it = yVar.f26788i.iterator();
                while (it.hasNext()) {
                    A0((g.n0) it.next());
                }
                R0();
                f26 += f13;
                floor = f14;
            }
        }
        if (m02) {
            j0(yVar);
        }
        R0();
    }

    private void L0(g.z0 z0Var) {
        y("TextPath render", new Object[0]);
        W0(this.f26885d, z0Var);
        if (A() && Y0()) {
            g.n0 q10 = z0Var.f26824a.q(z0Var.f26878o);
            if (q10 == null) {
                F("TextPath reference '%s' not found", z0Var.f26878o);
                return;
            }
            g.v vVar = (g.v) q10;
            Path f10 = new d(vVar.f26861o).f();
            Matrix matrix = vVar.f26813n;
            if (matrix != null) {
                f10.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(f10, false);
            g.p pVar = z0Var.f26879p;
            float d10 = pVar != null ? pVar.d(this, pathMeasure.getLength()) : 0.0f;
            g.e0.f O = O();
            if (O != g.e0.f.Start) {
                float n10 = n(z0Var);
                if (O == g.e0.f.Middle) {
                    n10 /= 2.0f;
                }
                d10 -= n10;
            }
            r((g.k0) z0Var.g());
            boolean m02 = m0();
            E(z0Var, new e(f10, d10, 0.0f));
            if (m02) {
                j0(z0Var);
            }
        }
    }

    private C0199h M(g.n0 n0Var) {
        C0199h c0199h = new C0199h();
        V0(c0199h, g.e0.a());
        return N(n0Var, c0199h);
    }

    private boolean M0() {
        return this.f26885d.f26921a.f26725m.floatValue() < 1.0f || this.f26885d.f26921a.G != null;
    }

    private C0199h N(g.n0 n0Var, C0199h c0199h) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (n0Var instanceof g.l0) {
                arrayList.add(0, (g.l0) n0Var);
            }
            Object obj = n0Var.f26825b;
            if (obj == null) {
                break;
            }
            n0Var = (g.n0) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            W0(c0199h, (g.l0) it.next());
        }
        C0199h c0199h2 = this.f26885d;
        c0199h.f26927g = c0199h2.f26927g;
        c0199h.f26926f = c0199h2.f26926f;
        return c0199h;
    }

    private void N0() {
        this.f26885d = new C0199h();
        this.f26886e = new Stack();
        V0(this.f26885d, g.e0.a());
        C0199h c0199h = this.f26885d;
        c0199h.f26926f = null;
        c0199h.f26928h = false;
        this.f26886e.push(new C0199h(c0199h));
        this.f26888g = new Stack();
        this.f26887f = new Stack();
    }

    private g.e0.f O() {
        g.e0.f fVar;
        g.e0 e0Var = this.f26885d.f26921a;
        if (e0Var.f26732t == g.e0.h.LTR || (fVar = e0Var.f26733u) == g.e0.f.Middle) {
            return e0Var.f26733u;
        }
        g.e0.f fVar2 = g.e0.f.Start;
        return fVar == fVar2 ? g.e0.f.End : fVar2;
    }

    private void O0(float f10, float f11, float f12, float f13) {
        float f14 = f12 + f10;
        float f15 = f13 + f11;
        g.c cVar = this.f26885d.f26921a.f26735w;
        if (cVar != null) {
            f10 += cVar.f26695d.e(this);
            f11 += this.f26885d.f26921a.f26735w.f26692a.f(this);
            f14 -= this.f26885d.f26921a.f26735w.f26693b.e(this);
            f15 -= this.f26885d.f26921a.f26735w.f26694c.f(this);
        }
        this.f26882a.clipRect(f10, f11, f14, f15);
    }

    private Path.FillType P() {
        g.e0.a aVar = this.f26885d.f26921a.F;
        return (aVar == null || aVar != g.e0.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void P0(C0199h c0199h, boolean z10, g.o0 o0Var) {
        g.f fVar;
        g.e0 e0Var = c0199h.f26921a;
        float floatValue = (z10 ? e0Var.f26716d : e0Var.f26718f).floatValue();
        if (o0Var instanceof g.f) {
            fVar = (g.f) o0Var;
        } else if (!(o0Var instanceof g.C0198g)) {
            return;
        } else {
            fVar = c0199h.f26921a.f26726n;
        }
        (z10 ? c0199h.f26924d : c0199h.f26925e).setColor(x(fVar.f26781a, floatValue));
    }

    private void Q0(boolean z10, g.c0 c0Var) {
        C0199h c0199h;
        g.o0 o0Var;
        boolean W = W(c0Var.f26816e, 2147483648L);
        if (z10) {
            if (W) {
                C0199h c0199h2 = this.f26885d;
                g.e0 e0Var = c0199h2.f26921a;
                g.o0 o0Var2 = c0Var.f26816e.H;
                e0Var.f26714b = o0Var2;
                c0199h2.f26922b = o0Var2 != null;
            }
            if (W(c0Var.f26816e, 4294967296L)) {
                this.f26885d.f26921a.f26716d = c0Var.f26816e.I;
            }
            if (!W(c0Var.f26816e, 6442450944L)) {
                return;
            }
            c0199h = this.f26885d;
            o0Var = c0199h.f26921a.f26714b;
        } else {
            if (W) {
                C0199h c0199h3 = this.f26885d;
                g.e0 e0Var2 = c0199h3.f26921a;
                g.o0 o0Var3 = c0Var.f26816e.H;
                e0Var2.f26717e = o0Var3;
                c0199h3.f26923c = o0Var3 != null;
            }
            if (W(c0Var.f26816e, 4294967296L)) {
                this.f26885d.f26921a.f26718f = c0Var.f26816e.I;
            }
            if (!W(c0Var.f26816e, 6442450944L)) {
                return;
            }
            c0199h = this.f26885d;
            o0Var = c0199h.f26921a.f26717e;
        }
        P0(c0199h, z10, o0Var);
    }

    private void R0() {
        this.f26882a.restore();
        this.f26885d = (C0199h) this.f26886e.pop();
    }

    private void S0() {
        this.f26882a.save();
        this.f26886e.push(this.f26885d);
        this.f26885d = new C0199h(this.f26885d);
    }

    private String T0(String str, boolean z10, boolean z11) {
        String str2;
        if (this.f26885d.f26928h) {
            str2 = "[\\n\\t]";
        } else {
            str = str.replaceAll("\\n", "").replaceAll("\\t", " ");
            if (z10) {
                str = str.replaceAll("^\\s+", "");
            }
            if (z11) {
                str = str.replaceAll("\\s+$", "");
            }
            str2 = "\\s{2,}";
        }
        return str.replaceAll(str2, " ");
    }

    private Path.FillType U() {
        g.e0.a aVar = this.f26885d.f26921a.f26715c;
        return (aVar == null || aVar != g.e0.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    private void U0(g.k0 k0Var) {
        if (k0Var.f26825b == null || k0Var.f26812h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.f26888g.peek()).invert(matrix)) {
            g.b bVar = k0Var.f26812h;
            g.b bVar2 = k0Var.f26812h;
            g.b bVar3 = k0Var.f26812h;
            float[] fArr = {bVar.f26682a, bVar.f26683b, bVar.b(), bVar2.f26683b, bVar2.b(), k0Var.f26812h.c(), bVar3.f26682a, bVar3.c()};
            matrix.preConcat(this.f26882a.getMatrix());
            matrix.mapPoints(fArr);
            float f10 = fArr[0];
            float f11 = fArr[1];
            RectF rectF = new RectF(f10, f11, f10, f11);
            for (int i10 = 2; i10 <= 6; i10 += 2) {
                float f12 = fArr[i10];
                if (f12 < rectF.left) {
                    rectF.left = f12;
                }
                if (f12 > rectF.right) {
                    rectF.right = f12;
                }
                float f13 = fArr[i10 + 1];
                if (f13 < rectF.top) {
                    rectF.top = f13;
                }
                if (f13 > rectF.bottom) {
                    rectF.bottom = f13;
                }
            }
            g.k0 k0Var2 = (g.k0) this.f26887f.peek();
            g.b bVar4 = k0Var2.f26812h;
            if (bVar4 == null) {
                k0Var2.f26812h = g.b.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                bVar4.e(g.b.a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    private static synchronized void V() {
        synchronized (h.class) {
            HashSet hashSet = new HashSet();
            f26881i = hashSet;
            hashSet.add("Structure");
            f26881i.add("BasicStructure");
            f26881i.add("ConditionalProcessing");
            f26881i.add("Image");
            f26881i.add("Style");
            f26881i.add("ViewportAttribute");
            f26881i.add("Shape");
            f26881i.add("BasicText");
            f26881i.add("PaintAttribute");
            f26881i.add("BasicPaintAttribute");
            f26881i.add("OpacityAttribute");
            f26881i.add("BasicGraphicsAttribute");
            f26881i.add("Marker");
            f26881i.add("Gradient");
            f26881i.add("Pattern");
            f26881i.add("Clip");
            f26881i.add("BasicClip");
            f26881i.add("Mask");
            f26881i.add("View");
        }
    }

    private void V0(C0199h c0199h, g.e0 e0Var) {
        g.e0 e0Var2;
        Integer num;
        int intValue;
        Paint paint;
        Paint.Join join;
        Paint paint2;
        Paint.Cap cap;
        if (W(e0Var, 4096L)) {
            c0199h.f26921a.f26726n = e0Var.f26726n;
        }
        if (W(e0Var, 2048L)) {
            c0199h.f26921a.f26725m = e0Var.f26725m;
        }
        if (W(e0Var, 1L)) {
            c0199h.f26921a.f26714b = e0Var.f26714b;
            g.o0 o0Var = e0Var.f26714b;
            c0199h.f26922b = (o0Var == null || o0Var == g.f.f26780c) ? false : true;
        }
        if (W(e0Var, 4L)) {
            c0199h.f26921a.f26716d = e0Var.f26716d;
        }
        if (W(e0Var, 6149L)) {
            P0(c0199h, true, c0199h.f26921a.f26714b);
        }
        if (W(e0Var, 2L)) {
            c0199h.f26921a.f26715c = e0Var.f26715c;
        }
        if (W(e0Var, 8L)) {
            c0199h.f26921a.f26717e = e0Var.f26717e;
            g.o0 o0Var2 = e0Var.f26717e;
            c0199h.f26923c = (o0Var2 == null || o0Var2 == g.f.f26780c) ? false : true;
        }
        if (W(e0Var, 16L)) {
            c0199h.f26921a.f26718f = e0Var.f26718f;
        }
        if (W(e0Var, 6168L)) {
            P0(c0199h, false, c0199h.f26921a.f26717e);
        }
        if (W(e0Var, 34359738368L)) {
            c0199h.f26921a.L = e0Var.L;
        }
        if (W(e0Var, 32L)) {
            g.e0 e0Var3 = c0199h.f26921a;
            g.p pVar = e0Var.f26719g;
            e0Var3.f26719g = pVar;
            c0199h.f26925e.setStrokeWidth(pVar.c(this));
        }
        if (W(e0Var, 64L)) {
            c0199h.f26921a.f26720h = e0Var.f26720h;
            int i10 = a.f26891b[e0Var.f26720h.ordinal()];
            if (i10 == 1) {
                paint2 = c0199h.f26925e;
                cap = Paint.Cap.BUTT;
            } else if (i10 == 2) {
                paint2 = c0199h.f26925e;
                cap = Paint.Cap.ROUND;
            } else if (i10 == 3) {
                paint2 = c0199h.f26925e;
                cap = Paint.Cap.SQUARE;
            }
            paint2.setStrokeCap(cap);
        }
        if (W(e0Var, 128L)) {
            c0199h.f26921a.f26721i = e0Var.f26721i;
            int i11 = a.f26892c[e0Var.f26721i.ordinal()];
            if (i11 == 1) {
                paint = c0199h.f26925e;
                join = Paint.Join.MITER;
            } else if (i11 == 2) {
                paint = c0199h.f26925e;
                join = Paint.Join.ROUND;
            } else if (i11 == 3) {
                paint = c0199h.f26925e;
                join = Paint.Join.BEVEL;
            }
            paint.setStrokeJoin(join);
        }
        if (W(e0Var, 256L)) {
            c0199h.f26921a.f26722j = e0Var.f26722j;
            c0199h.f26925e.setStrokeMiter(e0Var.f26722j.floatValue());
        }
        if (W(e0Var, 512L)) {
            c0199h.f26921a.f26723k = e0Var.f26723k;
        }
        if (W(e0Var, FileUtils.ONE_KB)) {
            c0199h.f26921a.f26724l = e0Var.f26724l;
        }
        Typeface typeface = null;
        if (W(e0Var, 1536L)) {
            g.p[] pVarArr = c0199h.f26921a.f26723k;
            if (pVarArr != null) {
                int length = pVarArr.length;
                int i12 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i12];
                float f10 = 0.0f;
                for (int i13 = 0; i13 < i12; i13++) {
                    float c10 = c0199h.f26921a.f26723k[i13 % length].c(this);
                    fArr[i13] = c10;
                    f10 += c10;
                }
                if (f10 != 0.0f) {
                    float c11 = c0199h.f26921a.f26724l.c(this);
                    if (c11 < 0.0f) {
                        c11 = (c11 % f10) + f10;
                    }
                    c0199h.f26925e.setPathEffect(new DashPathEffect(fArr, c11));
                }
            }
            c0199h.f26925e.setPathEffect(null);
        }
        if (W(e0Var, 16384L)) {
            float Q = Q();
            c0199h.f26921a.f26728p = e0Var.f26728p;
            c0199h.f26924d.setTextSize(e0Var.f26728p.d(this, Q));
            c0199h.f26925e.setTextSize(e0Var.f26728p.d(this, Q));
        }
        if (W(e0Var, 8192L)) {
            c0199h.f26921a.f26727o = e0Var.f26727o;
        }
        if (W(e0Var, 32768L)) {
            if (e0Var.f26729q.intValue() == -1 && c0199h.f26921a.f26729q.intValue() > 100) {
                e0Var2 = c0199h.f26921a;
                intValue = e0Var2.f26729q.intValue() - 100;
            } else if (e0Var.f26729q.intValue() != 1 || c0199h.f26921a.f26729q.intValue() >= 900) {
                e0Var2 = c0199h.f26921a;
                num = e0Var.f26729q;
                e0Var2.f26729q = num;
            } else {
                e0Var2 = c0199h.f26921a;
                intValue = e0Var2.f26729q.intValue() + 100;
            }
            num = Integer.valueOf(intValue);
            e0Var2.f26729q = num;
        }
        if (W(e0Var, 65536L)) {
            c0199h.f26921a.f26730r = e0Var.f26730r;
        }
        if (W(e0Var, 106496L)) {
            if (c0199h.f26921a.f26727o != null && this.f26884c != null) {
                e2.g.h();
                for (String str : c0199h.f26921a.f26727o) {
                    g.e0 e0Var4 = c0199h.f26921a;
                    typeface = t(str, e0Var4.f26729q, e0Var4.f26730r);
                    if (typeface != null) {
                        break;
                    }
                }
            }
            if (typeface == null) {
                g.e0 e0Var5 = c0199h.f26921a;
                typeface = t("serif", e0Var5.f26729q, e0Var5.f26730r);
            }
            c0199h.f26924d.setTypeface(typeface);
            c0199h.f26925e.setTypeface(typeface);
        }
        if (W(e0Var, 131072L)) {
            c0199h.f26921a.f26731s = e0Var.f26731s;
            Paint paint3 = c0199h.f26924d;
            g.e0.EnumC0197g enumC0197g = e0Var.f26731s;
            g.e0.EnumC0197g enumC0197g2 = g.e0.EnumC0197g.LineThrough;
            paint3.setStrikeThruText(enumC0197g == enumC0197g2);
            Paint paint4 = c0199h.f26924d;
            g.e0.EnumC0197g enumC0197g3 = e0Var.f26731s;
            g.e0.EnumC0197g enumC0197g4 = g.e0.EnumC0197g.Underline;
            paint4.setUnderlineText(enumC0197g3 == enumC0197g4);
            c0199h.f26925e.setStrikeThruText(e0Var.f26731s == enumC0197g2);
            c0199h.f26925e.setUnderlineText(e0Var.f26731s == enumC0197g4);
        }
        if (W(e0Var, 68719476736L)) {
            c0199h.f26921a.f26732t = e0Var.f26732t;
        }
        if (W(e0Var, 262144L)) {
            c0199h.f26921a.f26733u = e0Var.f26733u;
        }
        if (W(e0Var, 524288L)) {
            c0199h.f26921a.f26734v = e0Var.f26734v;
        }
        if (W(e0Var, 2097152L)) {
            c0199h.f26921a.f26736x = e0Var.f26736x;
        }
        if (W(e0Var, 4194304L)) {
            c0199h.f26921a.f26737y = e0Var.f26737y;
        }
        if (W(e0Var, 8388608L)) {
            c0199h.f26921a.f26738z = e0Var.f26738z;
        }
        if (W(e0Var, 16777216L)) {
            c0199h.f26921a.A = e0Var.A;
        }
        if (W(e0Var, 33554432L)) {
            c0199h.f26921a.B = e0Var.B;
        }
        if (W(e0Var, FileUtils.ONE_MB)) {
            c0199h.f26921a.f26735w = e0Var.f26735w;
        }
        if (W(e0Var, 268435456L)) {
            c0199h.f26921a.E = e0Var.E;
        }
        if (W(e0Var, 536870912L)) {
            c0199h.f26921a.F = e0Var.F;
        }
        if (W(e0Var, FileUtils.ONE_GB)) {
            c0199h.f26921a.G = e0Var.G;
        }
        if (W(e0Var, 67108864L)) {
            c0199h.f26921a.C = e0Var.C;
        }
        if (W(e0Var, 134217728L)) {
            c0199h.f26921a.D = e0Var.D;
        }
        if (W(e0Var, 8589934592L)) {
            c0199h.f26921a.J = e0Var.J;
        }
        if (W(e0Var, 17179869184L)) {
            c0199h.f26921a.K = e0Var.K;
        }
        if (W(e0Var, 137438953472L)) {
            c0199h.f26921a.M = e0Var.M;
        }
    }

    private boolean W(g.e0 e0Var, long j10) {
        return (e0Var.f26713a & j10) != 0;
    }

    private void W0(C0199h c0199h, g.l0 l0Var) {
        c0199h.f26921a.b(l0Var.f26825b == null);
        g.e0 e0Var = l0Var.f26816e;
        if (e0Var != null) {
            V0(c0199h, e0Var);
        }
        if (this.f26884c.m()) {
            for (b.p pVar : this.f26884c.d()) {
                if (e2.b.l(this.f26889h, pVar.f26620a, l0Var)) {
                    V0(c0199h, pVar.f26621b);
                }
            }
        }
        g.e0 e0Var2 = l0Var.f26817f;
        if (e0Var2 != null) {
            V0(c0199h, e0Var2);
        }
    }

    private void X(boolean z10, g.b bVar, g.m0 m0Var) {
        float f10;
        float d10;
        float f11;
        float f12;
        String str = m0Var.f26807l;
        if (str != null) {
            H(m0Var, str);
        }
        Boolean bool = m0Var.f26804i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0199h c0199h = this.f26885d;
        Paint paint = z10 ? c0199h.f26924d : c0199h.f26925e;
        if (z11) {
            g.b S = S();
            g.p pVar = m0Var.f26820m;
            float e10 = pVar != null ? pVar.e(this) : 0.0f;
            g.p pVar2 = m0Var.f26821n;
            float f13 = pVar2 != null ? pVar2.f(this) : 0.0f;
            g.p pVar3 = m0Var.f26822o;
            float e11 = pVar3 != null ? pVar3.e(this) : S.f26684c;
            g.p pVar4 = m0Var.f26823p;
            f12 = e11;
            f10 = e10;
            f11 = f13;
            d10 = pVar4 != null ? pVar4.f(this) : 0.0f;
        } else {
            g.p pVar5 = m0Var.f26820m;
            float d11 = pVar5 != null ? pVar5.d(this, 1.0f) : 0.0f;
            g.p pVar6 = m0Var.f26821n;
            float d12 = pVar6 != null ? pVar6.d(this, 1.0f) : 0.0f;
            g.p pVar7 = m0Var.f26822o;
            float d13 = pVar7 != null ? pVar7.d(this, 1.0f) : 1.0f;
            g.p pVar8 = m0Var.f26823p;
            f10 = d11;
            d10 = pVar8 != null ? pVar8.d(this, 1.0f) : 0.0f;
            f11 = d12;
            f12 = d13;
        }
        S0();
        this.f26885d = M(m0Var);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(bVar.f26682a, bVar.f26683b);
            matrix.preScale(bVar.f26684c, bVar.f26685d);
        }
        Matrix matrix2 = m0Var.f26805j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = m0Var.f26803h.size();
        if (size == 0) {
            R0();
            C0199h c0199h2 = this.f26885d;
            if (z10) {
                c0199h2.f26922b = false;
                return;
            } else {
                c0199h2.f26923c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = m0Var.f26803h.iterator();
        float f14 = -1.0f;
        while (it.hasNext()) {
            g.d0 d0Var = (g.d0) ((g.n0) it.next());
            Float f15 = d0Var.f26701h;
            float floatValue = f15 != null ? f15.floatValue() : 0.0f;
            if (i10 == 0 || floatValue >= f14) {
                fArr[i10] = floatValue;
                f14 = floatValue;
            } else {
                fArr[i10] = f14;
            }
            S0();
            W0(this.f26885d, d0Var);
            g.e0 e0Var = this.f26885d.f26921a;
            g.f fVar = (g.f) e0Var.C;
            if (fVar == null) {
                fVar = g.f.f26779b;
            }
            iArr[i10] = x(fVar.f26781a, e0Var.D.floatValue());
            i10++;
            R0();
        }
        if ((f10 == f12 && f11 == d10) || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        g.k kVar = m0Var.f26806k;
        if (kVar != null) {
            if (kVar == g.k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (kVar == g.k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        LinearGradient linearGradient = new LinearGradient(f10, f11, f12, d10, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(w(this.f26885d.f26921a.f26716d.floatValue()));
    }

    private void X0() {
        g.f fVar;
        g.e0 e0Var = this.f26885d.f26921a;
        g.o0 o0Var = e0Var.J;
        if (o0Var instanceof g.f) {
            fVar = (g.f) o0Var;
        } else if (!(o0Var instanceof g.C0198g)) {
            return;
        } else {
            fVar = e0Var.f26726n;
        }
        int i10 = fVar.f26781a;
        Float f10 = e0Var.K;
        if (f10 != null) {
            i10 = x(i10, f10.floatValue());
        }
        this.f26882a.drawColor(i10);
    }

    private Path Y(g.d dVar) {
        g.p pVar = dVar.f26698o;
        float e10 = pVar != null ? pVar.e(this) : 0.0f;
        g.p pVar2 = dVar.f26699p;
        float f10 = pVar2 != null ? pVar2.f(this) : 0.0f;
        float c10 = dVar.f26700q.c(this);
        float f11 = e10 - c10;
        float f12 = f10 - c10;
        float f13 = e10 + c10;
        float f14 = f10 + c10;
        if (dVar.f26812h == null) {
            float f15 = 2.0f * c10;
            dVar.f26812h = new g.b(f11, f12, f15, f15);
        }
        float f16 = 0.5522848f * c10;
        Path path = new Path();
        path.moveTo(e10, f12);
        float f17 = e10 + f16;
        float f18 = f10 - f16;
        path.cubicTo(f17, f12, f13, f18, f13, f10);
        float f19 = f10 + f16;
        path.cubicTo(f13, f19, f17, f14, e10, f14);
        float f20 = e10 - f16;
        path.cubicTo(f20, f14, f11, f19, f11, f10);
        path.cubicTo(f11, f18, f20, f12, e10, f12);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y0() {
        Boolean bool = this.f26885d.f26921a.B;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private Path Z(g.i iVar) {
        g.p pVar = iVar.f26794o;
        float e10 = pVar != null ? pVar.e(this) : 0.0f;
        g.p pVar2 = iVar.f26795p;
        float f10 = pVar2 != null ? pVar2.f(this) : 0.0f;
        float e11 = iVar.f26796q.e(this);
        float f11 = iVar.f26797r.f(this);
        float f12 = e10 - e11;
        float f13 = f10 - f11;
        float f14 = e10 + e11;
        float f15 = f10 + f11;
        if (iVar.f26812h == null) {
            iVar.f26812h = new g.b(f12, f13, e11 * 2.0f, 2.0f * f11);
        }
        float f16 = e11 * 0.5522848f;
        float f17 = 0.5522848f * f11;
        Path path = new Path();
        path.moveTo(e10, f13);
        float f18 = e10 + f16;
        float f19 = f10 - f17;
        path.cubicTo(f18, f13, f14, f19, f14, f10);
        float f20 = f17 + f10;
        path.cubicTo(f14, f20, f18, f15, e10, f15);
        float f21 = e10 - f16;
        path.cubicTo(f21, f15, f12, f20, f12, f10);
        path.cubicTo(f12, f19, f21, f13, e10, f13);
        path.close();
        return path;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Z0(String str, Object... objArr) {
        Log.w("SVGAndroidRenderer", String.format(str, objArr));
    }

    private Path a0(g.q qVar) {
        g.p pVar = qVar.f26835o;
        float e10 = pVar == null ? 0.0f : pVar.e(this);
        g.p pVar2 = qVar.f26836p;
        float f10 = pVar2 == null ? 0.0f : pVar2.f(this);
        g.p pVar3 = qVar.f26837q;
        float e11 = pVar3 == null ? 0.0f : pVar3.e(this);
        g.p pVar4 = qVar.f26838r;
        float f11 = pVar4 != null ? pVar4.f(this) : 0.0f;
        if (qVar.f26812h == null) {
            qVar.f26812h = new g.b(Math.min(e10, e11), Math.min(f10, f11), Math.abs(e11 - e10), Math.abs(f11 - f10));
        }
        Path path = new Path();
        path.moveTo(e10, f10);
        path.lineTo(e11, f11);
        return path;
    }

    private Path b0(g.z zVar) {
        Path path = new Path();
        float[] fArr = zVar.f26877o;
        path.moveTo(fArr[0], fArr[1]);
        int i10 = 2;
        while (true) {
            float[] fArr2 = zVar.f26877o;
            if (i10 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i10], fArr2[i10 + 1]);
            i10 += 2;
        }
        if (zVar instanceof g.a0) {
            path.close();
        }
        if (zVar.f26812h == null) {
            zVar.f26812h = m(path);
        }
        return path;
    }

    private Path c0(g.b0 b0Var) {
        float e10;
        float f10;
        Path path;
        g.p pVar = b0Var.f26690s;
        if (pVar == null && b0Var.f26691t == null) {
            e10 = 0.0f;
            f10 = 0.0f;
        } else {
            if (pVar == null) {
                e10 = b0Var.f26691t.f(this);
            } else {
                g.p pVar2 = b0Var.f26691t;
                e10 = pVar.e(this);
                if (pVar2 != null) {
                    f10 = b0Var.f26691t.f(this);
                }
            }
            f10 = e10;
        }
        float min = Math.min(e10, b0Var.f26688q.e(this) / 2.0f);
        float min2 = Math.min(f10, b0Var.f26689r.f(this) / 2.0f);
        g.p pVar3 = b0Var.f26686o;
        float e11 = pVar3 != null ? pVar3.e(this) : 0.0f;
        g.p pVar4 = b0Var.f26687p;
        float f11 = pVar4 != null ? pVar4.f(this) : 0.0f;
        float e12 = b0Var.f26688q.e(this);
        float f12 = b0Var.f26689r.f(this);
        if (b0Var.f26812h == null) {
            b0Var.f26812h = new g.b(e11, f11, e12, f12);
        }
        float f13 = e11 + e12;
        float f14 = f11 + f12;
        Path path2 = new Path();
        if (min == 0.0f || min2 == 0.0f) {
            path = path2;
            path.moveTo(e11, f11);
            path.lineTo(f13, f11);
            path.lineTo(f13, f14);
            path.lineTo(e11, f14);
        } else {
            float f15 = min * 0.5522848f;
            float f16 = 0.5522848f * min2;
            float f17 = f11 + min2;
            path2.moveTo(e11, f17);
            float f18 = f17 - f16;
            float f19 = e11 + min;
            float f20 = f19 - f15;
            path2.cubicTo(e11, f18, f20, f11, f19, f11);
            float f21 = f13 - min;
            path2.lineTo(f21, f11);
            float f22 = f21 + f15;
            float f23 = f11;
            f11 = f17;
            path2.cubicTo(f22, f23, f13, f18, f13, f11);
            float f24 = f14 - min2;
            path2.lineTo(f13, f24);
            float f25 = f24 + f16;
            path = path2;
            path2.cubicTo(f13, f25, f22, f14, f21, f14);
            path.lineTo(f19, f14);
            path.cubicTo(f20, f14, e11, f25, e11, f24);
        }
        path.lineTo(e11, f11);
        path.close();
        return path;
    }

    private Path d0(g.w0 w0Var) {
        List list = w0Var.f26678o;
        float f10 = 0.0f;
        float e10 = (list == null || list.size() == 0) ? 0.0f : ((g.p) w0Var.f26678o.get(0)).e(this);
        List list2 = w0Var.f26679p;
        float f11 = (list2 == null || list2.size() == 0) ? 0.0f : ((g.p) w0Var.f26679p.get(0)).f(this);
        List list3 = w0Var.f26680q;
        float e11 = (list3 == null || list3.size() == 0) ? 0.0f : ((g.p) w0Var.f26680q.get(0)).e(this);
        List list4 = w0Var.f26681r;
        if (list4 != null && list4.size() != 0) {
            f10 = ((g.p) w0Var.f26681r.get(0)).f(this);
        }
        if (this.f26885d.f26921a.f26733u != g.e0.f.Start) {
            float n10 = n(w0Var);
            if (this.f26885d.f26921a.f26733u == g.e0.f.Middle) {
                n10 /= 2.0f;
            }
            e10 -= n10;
        }
        if (w0Var.f26812h == null) {
            i iVar = new i(e10, f11);
            E(w0Var, iVar);
            RectF rectF = iVar.f26932d;
            w0Var.f26812h = new g.b(rectF.left, rectF.top, rectF.width(), iVar.f26932d.height());
        }
        Path path = new Path();
        E(w0Var, new g(e10 + e11, f11 + f10, path));
        return path;
    }

    private void e0(boolean z10, g.b bVar, g.q0 q0Var) {
        float f10;
        float d10;
        float f11;
        String str = q0Var.f26807l;
        if (str != null) {
            H(q0Var, str);
        }
        Boolean bool = q0Var.f26804i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        C0199h c0199h = this.f26885d;
        Paint paint = z10 ? c0199h.f26924d : c0199h.f26925e;
        if (z11) {
            g.p pVar = new g.p(50.0f, g.d1.percent);
            g.p pVar2 = q0Var.f26839m;
            float e10 = pVar2 != null ? pVar2.e(this) : pVar.e(this);
            g.p pVar3 = q0Var.f26840n;
            float f12 = pVar3 != null ? pVar3.f(this) : pVar.f(this);
            g.p pVar4 = q0Var.f26841o;
            d10 = pVar4 != null ? pVar4.c(this) : pVar.c(this);
            f10 = e10;
            f11 = f12;
        } else {
            g.p pVar5 = q0Var.f26839m;
            float d11 = pVar5 != null ? pVar5.d(this, 1.0f) : 0.5f;
            g.p pVar6 = q0Var.f26840n;
            float d12 = pVar6 != null ? pVar6.d(this, 1.0f) : 0.5f;
            g.p pVar7 = q0Var.f26841o;
            f10 = d11;
            d10 = pVar7 != null ? pVar7.d(this, 1.0f) : 0.5f;
            f11 = d12;
        }
        S0();
        this.f26885d = M(q0Var);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(bVar.f26682a, bVar.f26683b);
            matrix.preScale(bVar.f26684c, bVar.f26685d);
        }
        Matrix matrix2 = q0Var.f26805j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = q0Var.f26803h.size();
        if (size == 0) {
            R0();
            C0199h c0199h2 = this.f26885d;
            if (z10) {
                c0199h2.f26922b = false;
                return;
            } else {
                c0199h2.f26923c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator it = q0Var.f26803h.iterator();
        float f13 = -1.0f;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            g.d0 d0Var = (g.d0) ((g.n0) it.next());
            Float f14 = d0Var.f26701h;
            float floatValue = f14 != null ? f14.floatValue() : 0.0f;
            if (i10 == 0 || floatValue >= f13) {
                fArr[i10] = floatValue;
                f13 = floatValue;
            } else {
                fArr[i10] = f13;
            }
            S0();
            W0(this.f26885d, d0Var);
            g.e0 e0Var = this.f26885d.f26921a;
            g.f fVar = (g.f) e0Var.C;
            if (fVar == null) {
                fVar = g.f.f26779b;
            }
            iArr[i10] = x(fVar.f26781a, e0Var.D.floatValue());
            i10++;
            R0();
        }
        if (d10 == 0.0f || size == 1) {
            R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        g.k kVar = q0Var.f26806k;
        if (kVar != null) {
            if (kVar == g.k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (kVar == g.k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        R0();
        RadialGradient radialGradient = new RadialGradient(f10, f11, d10, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(w(this.f26885d.f26921a.f26716d.floatValue()));
    }

    private g.b f0(g.p pVar, g.p pVar2, g.p pVar3, g.p pVar4) {
        float e10 = pVar != null ? pVar.e(this) : 0.0f;
        float f10 = pVar2 != null ? pVar2.f(this) : 0.0f;
        g.b S = S();
        return new g.b(e10, f10, pVar3 != null ? pVar3.e(this) : S.f26684c, pVar4 != null ? pVar4.f(this) : S.f26685d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e3, code lost:
    
        if (r7 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e5, code lost:
    
        r0.transform(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e8, code lost:
    
        r0.setFillType(P());
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0100, code lost:
    
        if (r7 != null) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Path g0(g.k0 k0Var, boolean z10) {
        Path d02;
        Matrix matrix;
        Path j10;
        this.f26886e.push(this.f26885d);
        C0199h c0199h = new C0199h(this.f26885d);
        this.f26885d = c0199h;
        W0(c0199h, k0Var);
        if (!A() || !Y0()) {
            this.f26885d = (C0199h) this.f26886e.pop();
            return null;
        }
        if (k0Var instanceof g.e1) {
            if (!z10) {
                F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            g.e1 e1Var = (g.e1) k0Var;
            g.n0 q10 = k0Var.f26824a.q(e1Var.f26774p);
            if (q10 == null) {
                F("Use reference '%s' not found", e1Var.f26774p);
                this.f26885d = (C0199h) this.f26886e.pop();
                return null;
            }
            if (!(q10 instanceof g.k0)) {
                this.f26885d = (C0199h) this.f26886e.pop();
                return null;
            }
            d02 = g0((g.k0) q10, false);
            if (d02 == null) {
                return null;
            }
            if (e1Var.f26812h == null) {
                e1Var.f26812h = m(d02);
            }
            Matrix matrix2 = e1Var.f26819o;
            if (matrix2 != null) {
                d02.transform(matrix2);
            }
        } else if (k0Var instanceof g.l) {
            g.l lVar = (g.l) k0Var;
            if (k0Var instanceof g.v) {
                d02 = new d(((g.v) k0Var).f26861o).f();
                if (k0Var.f26812h == null) {
                    k0Var.f26812h = m(d02);
                }
            } else {
                d02 = k0Var instanceof g.b0 ? c0((g.b0) k0Var) : k0Var instanceof g.d ? Y((g.d) k0Var) : k0Var instanceof g.i ? Z((g.i) k0Var) : k0Var instanceof g.z ? b0((g.z) k0Var) : null;
            }
            if (d02 == null) {
                return null;
            }
            if (lVar.f26812h == null) {
                lVar.f26812h = m(d02);
            }
            matrix = lVar.f26813n;
        } else {
            if (!(k0Var instanceof g.w0)) {
                F("Invalid %s element found in clipPath definition", k0Var.n());
                return null;
            }
            g.w0 w0Var = (g.w0) k0Var;
            d02 = d0(w0Var);
            if (d02 == null) {
                return null;
            }
            matrix = w0Var.f26868s;
        }
        if (this.f26885d.f26921a.E != null && (j10 = j(k0Var, k0Var.f26812h)) != null) {
            d02.op(j10, Path.Op.INTERSECT);
        }
        this.f26885d = (C0199h) this.f26886e.pop();
        return d02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void h(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11, float f15, float f16, g.x xVar) {
        float f17;
        g.x xVar2;
        if (f10 == f15 && f11 == f16) {
            return;
        }
        if (f12 == 0.0f) {
            f17 = f15;
            xVar2 = xVar;
        } else {
            if (f13 != 0.0f) {
                float abs = Math.abs(f12);
                float abs2 = Math.abs(f13);
                double radians = Math.toRadians(f14 % 360.0d);
                double cos = Math.cos(radians);
                double sin = Math.sin(radians);
                double d10 = (f10 - f15) / 2.0d;
                double d11 = (f11 - f16) / 2.0d;
                double d12 = (cos * d10) + (sin * d11);
                double d13 = ((-sin) * d10) + (d11 * cos);
                double d14 = abs * abs;
                double d15 = abs2 * abs2;
                double d16 = d12 * d12;
                double d17 = d13 * d13;
                double d18 = (d16 / d14) + (d17 / d15);
                if (d18 > 0.99999d) {
                    double sqrt = Math.sqrt(d18) * 1.00001d;
                    abs = (float) (abs * sqrt);
                    abs2 = (float) (sqrt * abs2);
                    d14 = abs * abs;
                    d15 = abs2 * abs2;
                }
                double d19 = z10 == z11 ? -1.0d : 1.0d;
                double d20 = d14 * d15;
                double d21 = d14 * d17;
                double d22 = d15 * d16;
                double d23 = ((d20 - d21) - d22) / (d21 + d22);
                if (d23 < 0.0d) {
                    d23 = 0.0d;
                }
                double sqrt2 = d19 * Math.sqrt(d23);
                double d24 = abs;
                double d25 = abs2;
                double d26 = ((d24 * d13) / d25) * sqrt2;
                float f18 = abs;
                float f19 = abs2;
                double d27 = sqrt2 * (-((d25 * d12) / d24));
                double d28 = ((f10 + f15) / 2.0d) + ((cos * d26) - (sin * d27));
                double d29 = ((f11 + f16) / 2.0d) + (sin * d26) + (cos * d27);
                double d30 = (d12 - d26) / d24;
                double d31 = (d13 - d27) / d25;
                double d32 = ((-d12) - d26) / d24;
                double d33 = ((-d13) - d27) / d25;
                double d34 = (d30 * d30) + (d31 * d31);
                double acos = (d31 < 0.0d ? -1.0d : 1.0d) * Math.acos(d30 / Math.sqrt(d34));
                double v10 = ((d30 * d33) - (d31 * d32) < 0.0d ? -1.0d : 1.0d) * v(((d30 * d32) + (d31 * d33)) / Math.sqrt(d34 * ((d32 * d32) + (d33 * d33))));
                if (!z11 && v10 > 0.0d) {
                    v10 -= 6.283185307179586d;
                } else if (z11 && v10 < 0.0d) {
                    v10 += 6.283185307179586d;
                }
                float[] i10 = i(acos % 6.283185307179586d, v10 % 6.283185307179586d);
                Matrix matrix = new Matrix();
                matrix.postScale(f18, f19);
                matrix.postRotate(f14);
                matrix.postTranslate((float) d28, (float) d29);
                matrix.mapPoints(i10);
                i10[i10.length - 2] = f15;
                i10[i10.length - 1] = f16;
                for (int i11 = 0; i11 < i10.length; i11 += 6) {
                    xVar.c(i10[i11], i10[i11 + 1], i10[i11 + 2], i10[i11 + 3], i10[i11 + 4], i10[i11 + 5]);
                }
                return;
            }
            xVar2 = xVar;
            f17 = f15;
        }
        xVar2.e(f17, f16);
    }

    private void h0() {
        this.f26887f.pop();
        this.f26888g.pop();
    }

    private static float[] i(double d10, double d11) {
        int ceil = (int) Math.ceil((Math.abs(d11) * 2.0d) / 3.141592653589793d);
        double d12 = d11 / ceil;
        double d13 = d12 / 2.0d;
        double sin = (Math.sin(d13) * 1.3333333333333333d) / (Math.cos(d13) + 1.0d);
        float[] fArr = new float[ceil * 6];
        int i10 = 0;
        int i11 = 0;
        while (i10 < ceil) {
            double d14 = d10 + (i10 * d12);
            double cos = Math.cos(d14);
            double sin2 = Math.sin(d14);
            double d15 = d12;
            fArr[i11] = (float) (cos - (sin * sin2));
            fArr[i11 + 1] = (float) (sin2 + (cos * sin));
            double d16 = d14 + d15;
            double cos2 = Math.cos(d16);
            double sin3 = Math.sin(d16);
            fArr[i11 + 2] = (float) ((sin * sin3) + cos2);
            fArr[i11 + 3] = (float) (sin3 - (sin * cos2));
            int i12 = i11 + 5;
            fArr[i11 + 4] = (float) cos2;
            i11 += 6;
            fArr[i12] = (float) sin3;
            i10++;
            d12 = d15;
        }
        return fArr;
    }

    private void i0(g.j0 j0Var) {
        this.f26887f.push(j0Var);
        this.f26888g.push(this.f26882a.getMatrix());
    }

    private Path j(g.k0 k0Var, g.b bVar) {
        Path g02;
        g.n0 q10 = k0Var.f26824a.q(this.f26885d.f26921a.E);
        if (q10 == null) {
            F("ClipPath reference '%s' not found", this.f26885d.f26921a.E);
            return null;
        }
        g.e eVar = (g.e) q10;
        this.f26886e.push(this.f26885d);
        this.f26885d = M(eVar);
        Boolean bool = eVar.f26712p;
        boolean z10 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z10) {
            matrix.preTranslate(bVar.f26682a, bVar.f26683b);
            matrix.preScale(bVar.f26684c, bVar.f26685d);
        }
        Matrix matrix2 = eVar.f26819o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (g.n0 n0Var : eVar.f26788i) {
            if ((n0Var instanceof g.k0) && (g02 = g0((g.k0) n0Var, true)) != null) {
                path.op(g02, Path.Op.UNION);
            }
        }
        if (this.f26885d.f26921a.E != null) {
            if (eVar.f26812h == null) {
                eVar.f26812h = m(path);
            }
            Path j10 = j(eVar, eVar.f26812h);
            if (j10 != null) {
                path.op(j10, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f26885d = (C0199h) this.f26886e.pop();
        return path;
    }

    private void j0(g.k0 k0Var) {
        k0(k0Var, k0Var.f26812h);
    }

    private List k(g.q qVar) {
        g.p pVar = qVar.f26835o;
        float e10 = pVar != null ? pVar.e(this) : 0.0f;
        g.p pVar2 = qVar.f26836p;
        float f10 = pVar2 != null ? pVar2.f(this) : 0.0f;
        g.p pVar3 = qVar.f26837q;
        float e11 = pVar3 != null ? pVar3.e(this) : 0.0f;
        g.p pVar4 = qVar.f26838r;
        float f11 = pVar4 != null ? pVar4.f(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f12 = e11 - e10;
        float f13 = f11 - f10;
        arrayList.add(new c(e10, f10, f12, f13));
        arrayList.add(new c(e11, f11, f12, f13));
        return arrayList;
    }

    private void k0(g.k0 k0Var, g.b bVar) {
        if (this.f26885d.f26921a.G != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.f26882a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f26882a.saveLayer(null, paint2, 31);
            g.s sVar = (g.s) this.f26884c.q(this.f26885d.f26921a.G);
            J0(sVar, k0Var, bVar);
            this.f26882a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.f26882a.saveLayer(null, paint3, 31);
            J0(sVar, k0Var, bVar);
            this.f26882a.restore();
            this.f26882a.restore();
        }
        R0();
    }

    private List l(g.z zVar) {
        int length = zVar.f26877o.length;
        int i10 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = zVar.f26877o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (i10 < length) {
            float[] fArr2 = zVar.f26877o;
            float f12 = fArr2[i10];
            float f13 = fArr2[i10 + 1];
            cVar.a(f12, f13);
            arrayList.add(cVar);
            i10 += 2;
            cVar = new c(f12, f13, f12 - cVar.f26902a, f13 - cVar.f26903b);
            f11 = f13;
            f10 = f12;
        }
        if (zVar instanceof g.a0) {
            float[] fArr3 = zVar.f26877o;
            float f14 = fArr3[0];
            if (f10 != f14) {
                float f15 = fArr3[1];
                if (f11 != f15) {
                    cVar.a(f14, f15);
                    arrayList.add(cVar);
                    c cVar2 = new c(f14, f15, f14 - cVar.f26902a, f15 - cVar.f26903b);
                    cVar2.b((c) arrayList.get(0));
                    arrayList.add(cVar2);
                    arrayList.set(0, cVar2);
                }
            }
        } else {
            arrayList.add(cVar);
        }
        return arrayList;
    }

    private void l0(g.n0 n0Var, j jVar) {
        float f10;
        float f11;
        float f12;
        g.e0.f O;
        if (jVar.a((g.y0) n0Var)) {
            if (n0Var instanceof g.z0) {
                S0();
                L0((g.z0) n0Var);
            } else {
                if (n0Var instanceof g.v0) {
                    y("TSpan render", new Object[0]);
                    S0();
                    g.v0 v0Var = (g.v0) n0Var;
                    W0(this.f26885d, v0Var);
                    if (A()) {
                        List list = v0Var.f26678o;
                        boolean z10 = list != null && list.size() > 0;
                        boolean z11 = jVar instanceof f;
                        float f13 = 0.0f;
                        if (z11) {
                            float e10 = !z10 ? ((f) jVar).f26914b : ((g.p) v0Var.f26678o.get(0)).e(this);
                            List list2 = v0Var.f26679p;
                            f11 = (list2 == null || list2.size() == 0) ? ((f) jVar).f26915c : ((g.p) v0Var.f26679p.get(0)).f(this);
                            List list3 = v0Var.f26680q;
                            f12 = (list3 == null || list3.size() == 0) ? 0.0f : ((g.p) v0Var.f26680q.get(0)).e(this);
                            List list4 = v0Var.f26681r;
                            if (list4 != null && list4.size() != 0) {
                                f13 = ((g.p) v0Var.f26681r.get(0)).f(this);
                            }
                            f10 = f13;
                            f13 = e10;
                        } else {
                            f10 = 0.0f;
                            f11 = 0.0f;
                            f12 = 0.0f;
                        }
                        if (z10 && (O = O()) != g.e0.f.Start) {
                            float n10 = n(v0Var);
                            if (O == g.e0.f.Middle) {
                                n10 /= 2.0f;
                            }
                            f13 -= n10;
                        }
                        r((g.k0) v0Var.g());
                        if (z11) {
                            f fVar = (f) jVar;
                            fVar.f26914b = f13 + f12;
                            fVar.f26915c = f11 + f10;
                        }
                        boolean m02 = m0();
                        E(v0Var, jVar);
                        if (m02) {
                            j0(v0Var);
                        }
                    }
                } else {
                    if (!(n0Var instanceof g.u0)) {
                        return;
                    }
                    S0();
                    g.u0 u0Var = (g.u0) n0Var;
                    W0(this.f26885d, u0Var);
                    if (A()) {
                        r((g.k0) u0Var.g());
                        g.n0 q10 = n0Var.f26824a.q(u0Var.f26859o);
                        if (q10 == null || !(q10 instanceof g.y0)) {
                            F("Tref reference '%s' not found", u0Var.f26859o);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            G((g.y0) q10, sb2);
                            if (sb2.length() > 0) {
                                jVar.b(sb2.toString());
                            }
                        }
                    }
                }
            }
            R0();
        }
    }

    private g.b m(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new g.b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    private boolean m0() {
        g.n0 q10;
        if (!M0()) {
            return false;
        }
        this.f26882a.saveLayerAlpha(null, w(this.f26885d.f26921a.f26725m.floatValue()), 31);
        this.f26886e.push(this.f26885d);
        C0199h c0199h = new C0199h(this.f26885d);
        this.f26885d = c0199h;
        String str = c0199h.f26921a.G;
        if (str != null && ((q10 = this.f26884c.q(str)) == null || !(q10 instanceof g.s))) {
            F("Mask reference '%s' not found", this.f26885d.f26921a.G);
            this.f26885d.f26921a.G = null;
        }
        return true;
    }

    private float n(g.y0 y0Var) {
        k kVar = new k(this, null);
        E(y0Var, kVar);
        return kVar.f26935b;
    }

    private c n0(c cVar, c cVar2, c cVar3) {
        float D = D(cVar2.f26904c, cVar2.f26905d, cVar2.f26902a - cVar.f26902a, cVar2.f26903b - cVar.f26903b);
        if (D == 0.0f) {
            D = D(cVar2.f26904c, cVar2.f26905d, cVar3.f26902a - cVar2.f26902a, cVar3.f26903b - cVar2.f26903b);
        }
        if (D > 0.0f) {
            return cVar2;
        }
        if (D == 0.0f && (cVar2.f26904c > 0.0f || cVar2.f26905d >= 0.0f)) {
            return cVar2;
        }
        cVar2.f26904c = -cVar2.f26904c;
        cVar2.f26905d = -cVar2.f26905d;
        return cVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        if (r12 != 8) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Matrix o(g.b bVar, g.b bVar2, e2.e eVar) {
        float f10;
        float f11;
        Matrix matrix = new Matrix();
        if (eVar == null || eVar.a() == null) {
            return matrix;
        }
        float f12 = bVar.f26684c / bVar2.f26684c;
        float f13 = bVar.f26685d / bVar2.f26685d;
        float f14 = -bVar2.f26682a;
        float f15 = -bVar2.f26683b;
        if (eVar.equals(e2.e.f26640d)) {
            matrix.preTranslate(bVar.f26682a, bVar.f26683b);
            matrix.preScale(f12, f13);
        } else {
            float max = eVar.b() == e.b.slice ? Math.max(f12, f13) : Math.min(f12, f13);
            float f16 = bVar.f26684c / max;
            float f17 = bVar.f26685d / max;
            int[] iArr = a.f26890a;
            switch (iArr[eVar.a().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    f11 = (bVar2.f26684c - f16) / 2.0f;
                    break;
                case 4:
                case 5:
                case 6:
                    f11 = bVar2.f26684c - f16;
                    break;
            }
            f14 -= f11;
            int i10 = iArr[eVar.a().ordinal()];
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 5) {
                        if (i10 != 6) {
                            if (i10 != 7) {
                            }
                        }
                    }
                }
                f10 = bVar2.f26685d - f17;
                f15 -= f10;
                matrix.preTranslate(bVar.f26682a, bVar.f26683b);
                matrix.preScale(max, max);
            }
            f10 = (bVar2.f26685d - f17) / 2.0f;
            f15 -= f10;
            matrix.preTranslate(bVar.f26682a, bVar.f26683b);
            matrix.preScale(max, max);
        }
        matrix.preTranslate(f14, f15);
        return matrix;
    }

    private void o0(g.d dVar) {
        y("Circle render", new Object[0]);
        g.p pVar = dVar.f26700q;
        if (pVar == null || pVar.h()) {
            return;
        }
        W0(this.f26885d, dVar);
        if (A() && Y0()) {
            Matrix matrix = dVar.f26813n;
            if (matrix != null) {
                this.f26882a.concat(matrix);
            }
            Path Y = Y(dVar);
            U0(dVar);
            r(dVar);
            p(dVar);
            boolean m02 = m0();
            if (this.f26885d.f26922b) {
                B(dVar, Y);
            }
            if (this.f26885d.f26923c) {
                C(Y);
            }
            if (m02) {
                j0(dVar);
            }
        }
    }

    private void p(g.k0 k0Var) {
        q(k0Var, k0Var.f26812h);
    }

    private void p0(g.i iVar) {
        y("Ellipse render", new Object[0]);
        g.p pVar = iVar.f26796q;
        if (pVar == null || iVar.f26797r == null || pVar.h() || iVar.f26797r.h()) {
            return;
        }
        W0(this.f26885d, iVar);
        if (A() && Y0()) {
            Matrix matrix = iVar.f26813n;
            if (matrix != null) {
                this.f26882a.concat(matrix);
            }
            Path Z = Z(iVar);
            U0(iVar);
            r(iVar);
            p(iVar);
            boolean m02 = m0();
            if (this.f26885d.f26922b) {
                B(iVar, Z);
            }
            if (this.f26885d.f26923c) {
                C(Z);
            }
            if (m02) {
                j0(iVar);
            }
        }
    }

    private void q(g.k0 k0Var, g.b bVar) {
        Path j10;
        if (this.f26885d.f26921a.E == null || (j10 = j(k0Var, bVar)) == null) {
            return;
        }
        this.f26882a.clipPath(j10);
    }

    private void q0(g.m mVar) {
        y("Group render", new Object[0]);
        W0(this.f26885d, mVar);
        if (A()) {
            Matrix matrix = mVar.f26819o;
            if (matrix != null) {
                this.f26882a.concat(matrix);
            }
            p(mVar);
            boolean m02 = m0();
            F0(mVar, true);
            if (m02) {
                j0(mVar);
            }
            U0(mVar);
        }
    }

    private void r(g.k0 k0Var) {
        g.o0 o0Var = this.f26885d.f26921a.f26714b;
        if (o0Var instanceof g.u) {
            z(true, k0Var.f26812h, (g.u) o0Var);
        }
        g.o0 o0Var2 = this.f26885d.f26921a.f26717e;
        if (o0Var2 instanceof g.u) {
            z(false, k0Var.f26812h, (g.u) o0Var2);
        }
    }

    private void r0(g.o oVar) {
        g.p pVar;
        String str;
        y("Image render", new Object[0]);
        g.p pVar2 = oVar.f26829s;
        if (pVar2 == null || pVar2.h() || (pVar = oVar.f26830t) == null || pVar.h() || (str = oVar.f26826p) == null) {
            return;
        }
        e2.e eVar = oVar.f26834o;
        if (eVar == null) {
            eVar = e2.e.f26641e;
        }
        Bitmap s10 = s(str);
        if (s10 == null) {
            e2.g.h();
            return;
        }
        g.b bVar = new g.b(0.0f, 0.0f, s10.getWidth(), s10.getHeight());
        W0(this.f26885d, oVar);
        if (A() && Y0()) {
            Matrix matrix = oVar.f26831u;
            if (matrix != null) {
                this.f26882a.concat(matrix);
            }
            g.p pVar3 = oVar.f26827q;
            float e10 = pVar3 != null ? pVar3.e(this) : 0.0f;
            g.p pVar4 = oVar.f26828r;
            this.f26885d.f26926f = new g.b(e10, pVar4 != null ? pVar4.f(this) : 0.0f, oVar.f26829s.e(this), oVar.f26830t.e(this));
            if (!this.f26885d.f26921a.f26734v.booleanValue()) {
                g.b bVar2 = this.f26885d.f26926f;
                O0(bVar2.f26682a, bVar2.f26683b, bVar2.f26684c, bVar2.f26685d);
            }
            oVar.f26812h = this.f26885d.f26926f;
            U0(oVar);
            p(oVar);
            boolean m02 = m0();
            X0();
            this.f26882a.save();
            this.f26882a.concat(o(this.f26885d.f26926f, bVar, eVar));
            this.f26882a.drawBitmap(s10, 0.0f, 0.0f, new Paint(this.f26885d.f26921a.M != g.e0.e.optimizeSpeed ? 2 : 0));
            this.f26882a.restore();
            if (m02) {
                j0(oVar);
            }
        }
    }

    private Bitmap s(String str) {
        int indexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (indexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(indexOf - 7, indexOf))) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str.substring(indexOf + 1), 0);
            return BitmapFactory.decodeByteArray(decode, 0, decode.length);
        } catch (Exception e10) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e10);
            return null;
        }
    }

    private void s0(g.q qVar) {
        y("Line render", new Object[0]);
        W0(this.f26885d, qVar);
        if (A() && Y0() && this.f26885d.f26923c) {
            Matrix matrix = qVar.f26813n;
            if (matrix != null) {
                this.f26882a.concat(matrix);
            }
            Path a02 = a0(qVar);
            U0(qVar);
            r(qVar);
            p(qVar);
            boolean m02 = m0();
            C(a02);
            I0(qVar);
            if (m02) {
                j0(qVar);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
    
        if (r6.equals("sans-serif") == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Typeface t(String str, Integer num, g.e0.b bVar) {
        Typeface typeface;
        char c10 = 0;
        boolean z10 = bVar == g.e0.b.Italic;
        int i10 = num.intValue() > 500 ? z10 ? 3 : 1 : z10 ? 2 : 0;
        str.hashCode();
        switch (str.hashCode()) {
            case -1536685117:
                break;
            case -1431958525:
                if (str.equals("monospace")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case -1081737434:
                if (str.equals("fantasy")) {
                    c10 = 2;
                    break;
                }
                c10 = 65535;
                break;
            case 109326717:
                if (str.equals("serif")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 1126973893:
                if (str.equals("cursive")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            default:
                c10 = 65535;
                break;
        }
        switch (c10) {
            case 0:
            case 2:
            case 4:
                typeface = Typeface.SANS_SERIF;
                break;
            case 1:
                typeface = Typeface.MONOSPACE;
                break;
            case 3:
                typeface = Typeface.SERIF;
                break;
            default:
                return null;
        }
        return Typeface.create(typeface, i10);
    }

    private void t0(g.v vVar) {
        y("Path render", new Object[0]);
        if (vVar.f26861o == null) {
            return;
        }
        W0(this.f26885d, vVar);
        if (A() && Y0()) {
            C0199h c0199h = this.f26885d;
            if (c0199h.f26923c || c0199h.f26922b) {
                Matrix matrix = vVar.f26813n;
                if (matrix != null) {
                    this.f26882a.concat(matrix);
                }
                Path f10 = new d(vVar.f26861o).f();
                if (vVar.f26812h == null) {
                    vVar.f26812h = m(f10);
                }
                U0(vVar);
                r(vVar);
                p(vVar);
                boolean m02 = m0();
                if (this.f26885d.f26922b) {
                    f10.setFillType(U());
                    B(vVar, f10);
                }
                if (this.f26885d.f26923c) {
                    C(f10);
                }
                I0(vVar);
                if (m02) {
                    j0(vVar);
                }
            }
        }
    }

    private void u(g.n0 n0Var) {
        Boolean bool;
        if ((n0Var instanceof g.l0) && (bool = ((g.l0) n0Var).f26815d) != null) {
            this.f26885d.f26928h = bool.booleanValue();
        }
    }

    private void u0(g.z zVar) {
        y("PolyLine render", new Object[0]);
        W0(this.f26885d, zVar);
        if (A() && Y0()) {
            C0199h c0199h = this.f26885d;
            if (c0199h.f26923c || c0199h.f26922b) {
                Matrix matrix = zVar.f26813n;
                if (matrix != null) {
                    this.f26882a.concat(matrix);
                }
                if (zVar.f26877o.length < 2) {
                    return;
                }
                Path b02 = b0(zVar);
                U0(zVar);
                b02.setFillType(U());
                r(zVar);
                p(zVar);
                boolean m02 = m0();
                if (this.f26885d.f26922b) {
                    B(zVar, b02);
                }
                if (this.f26885d.f26923c) {
                    C(b02);
                }
                I0(zVar);
                if (m02) {
                    j0(zVar);
                }
            }
        }
    }

    private static double v(double d10) {
        if (d10 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d10 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d10);
    }

    private void v0(g.a0 a0Var) {
        y("Polygon render", new Object[0]);
        W0(this.f26885d, a0Var);
        if (A() && Y0()) {
            C0199h c0199h = this.f26885d;
            if (c0199h.f26923c || c0199h.f26922b) {
                Matrix matrix = a0Var.f26813n;
                if (matrix != null) {
                    this.f26882a.concat(matrix);
                }
                if (a0Var.f26877o.length < 2) {
                    return;
                }
                Path b02 = b0(a0Var);
                U0(a0Var);
                r(a0Var);
                p(a0Var);
                boolean m02 = m0();
                if (this.f26885d.f26922b) {
                    B(a0Var, b02);
                }
                if (this.f26885d.f26923c) {
                    C(b02);
                }
                I0(a0Var);
                if (m02) {
                    j0(a0Var);
                }
            }
        }
    }

    private static int w(float f10) {
        int i10 = (int) (f10 * 256.0f);
        if (i10 < 0) {
            return 0;
        }
        return i10 > 255 ? j3.f23711c : i10;
    }

    private void w0(g.b0 b0Var) {
        y("Rect render", new Object[0]);
        g.p pVar = b0Var.f26688q;
        if (pVar == null || b0Var.f26689r == null || pVar.h() || b0Var.f26689r.h()) {
            return;
        }
        W0(this.f26885d, b0Var);
        if (A() && Y0()) {
            Matrix matrix = b0Var.f26813n;
            if (matrix != null) {
                this.f26882a.concat(matrix);
            }
            Path c02 = c0(b0Var);
            U0(b0Var);
            r(b0Var);
            p(b0Var);
            boolean m02 = m0();
            if (this.f26885d.f26922b) {
                B(b0Var, c02);
            }
            if (this.f26885d.f26923c) {
                C(c02);
            }
            if (m02) {
                j0(b0Var);
            }
        }
    }

    private static int x(int i10, float f10) {
        int i11 = j3.f23711c;
        int round = Math.round(((i10 >> 24) & j3.f23711c) * f10);
        if (round < 0) {
            i11 = 0;
        } else if (round <= 255) {
            i11 = round;
        }
        return (i10 & 16777215) | (i11 << 24);
    }

    private void x0(g.f0 f0Var) {
        z0(f0Var, f0(f0Var.f26782q, f0Var.f26783r, f0Var.f26784s, f0Var.f26785t), f0Var.f26850p, f0Var.f26834o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(String str, Object... objArr) {
    }

    private void y0(g.f0 f0Var, g.b bVar) {
        z0(f0Var, bVar, f0Var.f26850p, f0Var.f26834o);
    }

    private void z(boolean z10, g.b bVar, g.u uVar) {
        g.n0 q10 = this.f26884c.q(uVar.f26857a);
        if (q10 != null) {
            if (q10 instanceof g.m0) {
                X(z10, bVar, (g.m0) q10);
                return;
            } else if (q10 instanceof g.q0) {
                e0(z10, bVar, (g.q0) q10);
                return;
            } else {
                if (q10 instanceof g.c0) {
                    Q0(z10, (g.c0) q10);
                    return;
                }
                return;
            }
        }
        Object[] objArr = new Object[2];
        objArr[0] = z10 ? "Fill" : "Stroke";
        objArr[1] = uVar.f26857a;
        F("%s reference '%s' not found", objArr);
        g.o0 o0Var = uVar.f26858b;
        if (o0Var != null) {
            P0(this.f26885d, z10, o0Var);
        } else if (z10) {
            this.f26885d.f26922b = false;
        } else {
            this.f26885d.f26923c = false;
        }
    }

    private void z0(g.f0 f0Var, g.b bVar, g.b bVar2, e2.e eVar) {
        y("Svg render", new Object[0]);
        if (bVar.f26684c == 0.0f || bVar.f26685d == 0.0f) {
            return;
        }
        if (eVar == null && (eVar = f0Var.f26834o) == null) {
            eVar = e2.e.f26641e;
        }
        W0(this.f26885d, f0Var);
        if (A()) {
            C0199h c0199h = this.f26885d;
            c0199h.f26926f = bVar;
            if (!c0199h.f26921a.f26734v.booleanValue()) {
                g.b bVar3 = this.f26885d.f26926f;
                O0(bVar3.f26682a, bVar3.f26683b, bVar3.f26684c, bVar3.f26685d);
            }
            q(f0Var, this.f26885d.f26926f);
            Canvas canvas = this.f26882a;
            if (bVar2 != null) {
                canvas.concat(o(this.f26885d.f26926f, bVar2, eVar));
                this.f26885d.f26927g = f0Var.f26850p;
            } else {
                g.b bVar4 = this.f26885d.f26926f;
                canvas.translate(bVar4.f26682a, bVar4.f26683b);
            }
            boolean m02 = m0();
            X0();
            F0(f0Var, true);
            if (m02) {
                j0(f0Var);
            }
            U0(f0Var);
        }
    }

    void G0(e2.g gVar, e2.f fVar) {
        g.b bVar;
        e2.e eVar;
        if (fVar == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.f26884c = gVar;
        g.f0 l10 = gVar.l();
        if (l10 == null) {
            Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (fVar.d()) {
            g.l0 g10 = this.f26884c.g(fVar.f26668e);
            if (g10 == null || !(g10 instanceof g.f1)) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" not found.", fVar.f26668e));
                return;
            }
            g.f1 f1Var = (g.f1) g10;
            bVar = f1Var.f26850p;
            if (bVar == null) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" is missing a viewBox attribute.", fVar.f26668e));
                return;
            }
            eVar = f1Var.f26834o;
        } else {
            bVar = fVar.e() ? fVar.f26667d : l10.f26850p;
            eVar = fVar.b() ? fVar.f26665b : l10.f26834o;
        }
        if (fVar.a()) {
            gVar.a(fVar.f26664a);
        }
        if (fVar.c()) {
            b.q qVar = new b.q();
            this.f26889h = qVar;
            qVar.f26623a = gVar.g(fVar.f26666c);
        }
        N0();
        u(l10);
        S0();
        g.b bVar2 = new g.b(fVar.f26669f);
        g.p pVar = l10.f26784s;
        if (pVar != null) {
            bVar2.f26684c = pVar.d(this, bVar2.f26684c);
        }
        g.p pVar2 = l10.f26785t;
        if (pVar2 != null) {
            bVar2.f26685d = pVar2.d(this, bVar2.f26685d);
        }
        z0(l10, bVar2, bVar, eVar);
        R0();
        if (fVar.a()) {
            gVar.b();
        }
    }

    float Q() {
        return this.f26885d.f26924d.getTextSize();
    }

    float R() {
        return this.f26885d.f26924d.getTextSize() / 2.0f;
    }

    g.b S() {
        C0199h c0199h = this.f26885d;
        g.b bVar = c0199h.f26927g;
        return bVar != null ? bVar : c0199h.f26926f;
    }

    float T() {
        return this.f26883b;
    }
}
