package s1;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.airbnb.lottie.o;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import n1.a;
import n1.p;
import r1.h;
import s1.e;
import u1.j;
import w1.l;

/* loaded from: classes.dex */
public abstract class b implements m1.e, a.b, p1.f {
    private Paint A;
    float B;
    BlurMaskFilter C;

    /* renamed from: a, reason: collision with root package name */
    private final Path f33616a = new Path();

    /* renamed from: b, reason: collision with root package name */
    private final Matrix f33617b = new Matrix();

    /* renamed from: c, reason: collision with root package name */
    private final Matrix f33618c = new Matrix();

    /* renamed from: d, reason: collision with root package name */
    private final Paint f33619d = new l1.a(1);

    /* renamed from: e, reason: collision with root package name */
    private final Paint f33620e;

    /* renamed from: f, reason: collision with root package name */
    private final Paint f33621f;

    /* renamed from: g, reason: collision with root package name */
    private final Paint f33622g;

    /* renamed from: h, reason: collision with root package name */
    private final Paint f33623h;

    /* renamed from: i, reason: collision with root package name */
    private final RectF f33624i;

    /* renamed from: j, reason: collision with root package name */
    private final RectF f33625j;

    /* renamed from: k, reason: collision with root package name */
    private final RectF f33626k;

    /* renamed from: l, reason: collision with root package name */
    private final RectF f33627l;

    /* renamed from: m, reason: collision with root package name */
    private final RectF f33628m;

    /* renamed from: n, reason: collision with root package name */
    private final String f33629n;

    /* renamed from: o, reason: collision with root package name */
    final Matrix f33630o;

    /* renamed from: p, reason: collision with root package name */
    final o f33631p;

    /* renamed from: q, reason: collision with root package name */
    final e f33632q;

    /* renamed from: r, reason: collision with root package name */
    private n1.h f33633r;

    /* renamed from: s, reason: collision with root package name */
    private n1.d f33634s;

    /* renamed from: t, reason: collision with root package name */
    private b f33635t;

    /* renamed from: u, reason: collision with root package name */
    private b f33636u;

    /* renamed from: v, reason: collision with root package name */
    private List f33637v;

    /* renamed from: w, reason: collision with root package name */
    private final List f33638w;

    /* renamed from: x, reason: collision with root package name */
    final p f33639x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f33640y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f33641z;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f33642a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f33643b;

        static {
            int[] iArr = new int[h.a.values().length];
            f33643b = iArr;
            try {
                iArr[h.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33643b[h.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33643b[h.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33643b[h.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.a.values().length];
            f33642a = iArr2;
            try {
                iArr2[e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33642a[e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33642a[e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33642a[e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f33642a[e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f33642a[e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f33642a[e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    b(o oVar, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f33620e = new l1.a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f33621f = new l1.a(1, mode2);
        l1.a aVar = new l1.a(1);
        this.f33622g = aVar;
        this.f33623h = new l1.a(PorterDuff.Mode.CLEAR);
        this.f33624i = new RectF();
        this.f33625j = new RectF();
        this.f33626k = new RectF();
        this.f33627l = new RectF();
        this.f33628m = new RectF();
        this.f33630o = new Matrix();
        this.f33638w = new ArrayList();
        this.f33640y = true;
        this.B = 0.0f;
        this.f33631p = oVar;
        this.f33632q = eVar;
        this.f33629n = eVar.i() + "#draw";
        aVar.setXfermode(eVar.h() == e.b.INVERT ? new PorterDuffXfermode(mode2) : new PorterDuffXfermode(mode));
        p b10 = eVar.w().b();
        this.f33639x = b10;
        b10.b(this);
        if (eVar.g() != null && !eVar.g().isEmpty()) {
            n1.h hVar = new n1.h(eVar.g());
            this.f33633r = hVar;
            Iterator it = hVar.a().iterator();
            while (it.hasNext()) {
                ((n1.a) it.next()).a(this);
            }
            for (n1.a aVar2 : this.f33633r.c()) {
                i(aVar2);
                aVar2.a(this);
            }
        }
        N();
    }

    private void B(RectF rectF, Matrix matrix) {
        this.f33626k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (z()) {
            int size = this.f33633r.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                r1.h hVar = (r1.h) this.f33633r.b().get(i10);
                Path path = (Path) ((n1.a) this.f33633r.a().get(i10)).h();
                if (path != null) {
                    this.f33616a.set(path);
                    this.f33616a.transform(matrix);
                    int i11 = a.f33643b[hVar.a().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && hVar.d()) {
                        return;
                    }
                    this.f33616a.computeBounds(this.f33628m, false);
                    RectF rectF2 = this.f33626k;
                    if (i10 == 0) {
                        rectF2.set(this.f33628m);
                    } else {
                        rectF2.set(Math.min(rectF2.left, this.f33628m.left), Math.min(this.f33626k.top, this.f33628m.top), Math.max(this.f33626k.right, this.f33628m.right), Math.max(this.f33626k.bottom, this.f33628m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f33626k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void C(RectF rectF, Matrix matrix) {
        if (A() && this.f33632q.h() != e.b.INVERT) {
            this.f33627l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f33635t.c(this.f33627l, matrix, true);
            if (rectF.intersect(this.f33627l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void D() {
        this.f33631p.invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        M(this.f33634s.p() == 1.0f);
    }

    private void F(float f10) {
        this.f33631p.H().n().a(this.f33632q.i(), f10);
    }

    private void M(boolean z10) {
        if (z10 != this.f33640y) {
            this.f33640y = z10;
            D();
        }
    }

    private void N() {
        if (this.f33632q.e().isEmpty()) {
            M(true);
            return;
        }
        n1.d dVar = new n1.d(this.f33632q.e());
        this.f33634s = dVar;
        dVar.l();
        this.f33634s.a(new a.b() { // from class: s1.a
            @Override // n1.a.b
            public final void a() {
                b.this.E();
            }
        });
        M(((Float) this.f33634s.h()).floatValue() == 1.0f);
        i(this.f33634s);
    }

    private void j(Canvas canvas, Matrix matrix, n1.a aVar, n1.a aVar2) {
        this.f33616a.set((Path) aVar.h());
        this.f33616a.transform(matrix);
        this.f33619d.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        canvas.drawPath(this.f33616a, this.f33619d);
    }

    private void k(Canvas canvas, Matrix matrix, n1.a aVar, n1.a aVar2) {
        l.m(canvas, this.f33624i, this.f33620e);
        this.f33616a.set((Path) aVar.h());
        this.f33616a.transform(matrix);
        this.f33619d.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        canvas.drawPath(this.f33616a, this.f33619d);
        canvas.restore();
    }

    private void l(Canvas canvas, Matrix matrix, n1.a aVar, n1.a aVar2) {
        l.m(canvas, this.f33624i, this.f33619d);
        canvas.drawRect(this.f33624i, this.f33619d);
        this.f33616a.set((Path) aVar.h());
        this.f33616a.transform(matrix);
        this.f33619d.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        canvas.drawPath(this.f33616a, this.f33621f);
        canvas.restore();
    }

    private void m(Canvas canvas, Matrix matrix, n1.a aVar, n1.a aVar2) {
        l.m(canvas, this.f33624i, this.f33620e);
        canvas.drawRect(this.f33624i, this.f33619d);
        this.f33621f.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        this.f33616a.set((Path) aVar.h());
        this.f33616a.transform(matrix);
        canvas.drawPath(this.f33616a, this.f33621f);
        canvas.restore();
    }

    private void n(Canvas canvas, Matrix matrix, n1.a aVar, n1.a aVar2) {
        l.m(canvas, this.f33624i, this.f33621f);
        canvas.drawRect(this.f33624i, this.f33619d);
        this.f33621f.setAlpha((int) (((Integer) aVar2.h()).intValue() * 2.55f));
        this.f33616a.set((Path) aVar.h());
        this.f33616a.transform(matrix);
        canvas.drawPath(this.f33616a, this.f33621f);
        canvas.restore();
    }

    private void o(Canvas canvas, Matrix matrix) {
        k1.e.b("Layer#saveLayer");
        l.n(canvas, this.f33624i, this.f33620e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            s(canvas);
        }
        k1.e.c("Layer#saveLayer");
        for (int i10 = 0; i10 < this.f33633r.b().size(); i10++) {
            r1.h hVar = (r1.h) this.f33633r.b().get(i10);
            n1.a aVar = (n1.a) this.f33633r.a().get(i10);
            n1.a aVar2 = (n1.a) this.f33633r.c().get(i10);
            int i11 = a.f33643b[hVar.a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f33619d.setColor(-16777216);
                        this.f33619d.setAlpha(j3.f23711c);
                        canvas.drawRect(this.f33624i, this.f33619d);
                    }
                    if (hVar.d()) {
                        n(canvas, matrix, aVar, aVar2);
                    } else {
                        p(canvas, matrix, aVar);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (hVar.d()) {
                            l(canvas, matrix, aVar, aVar2);
                        } else {
                            j(canvas, matrix, aVar, aVar2);
                        }
                    }
                } else if (hVar.d()) {
                    m(canvas, matrix, aVar, aVar2);
                } else {
                    k(canvas, matrix, aVar, aVar2);
                }
            } else if (q()) {
                this.f33619d.setAlpha(j3.f23711c);
                canvas.drawRect(this.f33624i, this.f33619d);
            }
        }
        k1.e.b("Layer#restoreLayer");
        canvas.restore();
        k1.e.c("Layer#restoreLayer");
    }

    private void p(Canvas canvas, Matrix matrix, n1.a aVar) {
        this.f33616a.set((Path) aVar.h());
        this.f33616a.transform(matrix);
        canvas.drawPath(this.f33616a, this.f33621f);
    }

    private boolean q() {
        if (this.f33633r.a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f33633r.b().size(); i10++) {
            if (((r1.h) this.f33633r.b().get(i10)).a() != h.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    private void r() {
        if (this.f33637v != null) {
            return;
        }
        if (this.f33636u == null) {
            this.f33637v = Collections.emptyList();
            return;
        }
        this.f33637v = new ArrayList();
        for (b bVar = this.f33636u; bVar != null; bVar = bVar.f33636u) {
            this.f33637v.add(bVar);
        }
    }

    private void s(Canvas canvas) {
        k1.e.b("Layer#clearLayer");
        RectF rectF = this.f33624i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f33623h);
        k1.e.c("Layer#clearLayer");
    }

    static b u(c cVar, e eVar, o oVar, k1.i iVar) {
        switch (a.f33642a[eVar.f().ordinal()]) {
            case 1:
                return new g(oVar, eVar, cVar, iVar);
            case 2:
                return new c(oVar, eVar, iVar.o(eVar.m()), iVar);
            case 3:
                return new h(oVar, eVar);
            case 4:
                return new d(oVar, eVar);
            case 5:
                return new f(oVar, eVar);
            case 6:
                return new i(oVar, eVar);
            default:
                w1.f.c("Unknown layer type " + eVar.f());
                return null;
        }
    }

    boolean A() {
        return this.f33635t != null;
    }

    public void G(n1.a aVar) {
        this.f33638w.remove(aVar);
    }

    void H(p1.e eVar, int i10, List list, p1.e eVar2) {
    }

    void I(b bVar) {
        this.f33635t = bVar;
    }

    void J(boolean z10) {
        if (z10 && this.A == null) {
            this.A = new l1.a();
        }
        this.f33641z = z10;
    }

    void K(b bVar) {
        this.f33636u = bVar;
    }

    void L(float f10) {
        k1.e.b("BaseLayer#setProgress");
        k1.e.b("BaseLayer#setProgress.transform");
        this.f33639x.j(f10);
        k1.e.c("BaseLayer#setProgress.transform");
        if (this.f33633r != null) {
            k1.e.b("BaseLayer#setProgress.mask");
            for (int i10 = 0; i10 < this.f33633r.a().size(); i10++) {
                ((n1.a) this.f33633r.a().get(i10)).m(f10);
            }
            k1.e.c("BaseLayer#setProgress.mask");
        }
        if (this.f33634s != null) {
            k1.e.b("BaseLayer#setProgress.inout");
            this.f33634s.m(f10);
            k1.e.c("BaseLayer#setProgress.inout");
        }
        if (this.f33635t != null) {
            k1.e.b("BaseLayer#setProgress.matte");
            this.f33635t.L(f10);
            k1.e.c("BaseLayer#setProgress.matte");
        }
        k1.e.b("BaseLayer#setProgress.animations." + this.f33638w.size());
        for (int i11 = 0; i11 < this.f33638w.size(); i11++) {
            ((n1.a) this.f33638w.get(i11)).m(f10);
        }
        k1.e.c("BaseLayer#setProgress.animations." + this.f33638w.size());
        k1.e.c("BaseLayer#setProgress");
    }

    @Override // n1.a.b
    public void a() {
        D();
    }

    @Override // m1.c
    public void b(List list, List list2) {
    }

    @Override // m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        this.f33624i.set(0.0f, 0.0f, 0.0f, 0.0f);
        r();
        this.f33630o.set(matrix);
        if (z10) {
            List list = this.f33637v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f33630o.preConcat(((b) this.f33637v.get(size)).f33639x.f());
                }
            } else {
                b bVar = this.f33636u;
                if (bVar != null) {
                    this.f33630o.preConcat(bVar.f33639x.f());
                }
            }
        }
        this.f33630o.preConcat(this.f33639x.f());
    }

    @Override // p1.f
    public void e(p1.e eVar, int i10, List list, p1.e eVar2) {
        b bVar = this.f33635t;
        if (bVar != null) {
            p1.e a10 = eVar2.a(bVar.getName());
            if (eVar.c(this.f33635t.getName(), i10)) {
                list.add(a10.i(this.f33635t));
            }
            if (eVar.h(getName(), i10)) {
                this.f33635t.H(eVar, eVar.e(this.f33635t.getName(), i10) + i10, list, a10);
            }
        }
        if (eVar.g(getName(), i10)) {
            if (!"__container".equals(getName())) {
                eVar2 = eVar2.a(getName());
                if (eVar.c(getName(), i10)) {
                    list.add(eVar2.i(this));
                }
            }
            if (eVar.h(getName(), i10)) {
                H(eVar, i10 + eVar.e(getName(), i10), list, eVar2);
            }
        }
    }

    @Override // m1.e
    public void f(Canvas canvas, Matrix matrix, int i10) {
        Paint paint;
        Integer num;
        k1.e.b(this.f33629n);
        if (!this.f33640y || this.f33632q.x()) {
            k1.e.c(this.f33629n);
            return;
        }
        r();
        k1.e.b("Layer#parentMatrix");
        this.f33617b.reset();
        this.f33617b.set(matrix);
        for (int size = this.f33637v.size() - 1; size >= 0; size--) {
            this.f33617b.preConcat(((b) this.f33637v.get(size)).f33639x.f());
        }
        k1.e.c("Layer#parentMatrix");
        n1.a h10 = this.f33639x.h();
        int intValue = (int) ((((i10 / 255.0f) * ((h10 == null || (num = (Integer) h10.h()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
        if (!A() && !z()) {
            this.f33617b.preConcat(this.f33639x.f());
            k1.e.b("Layer#drawLayer");
            t(canvas, this.f33617b, intValue);
            k1.e.c("Layer#drawLayer");
            F(k1.e.c(this.f33629n));
            return;
        }
        k1.e.b("Layer#computeBounds");
        c(this.f33624i, this.f33617b, false);
        C(this.f33624i, matrix);
        this.f33617b.preConcat(this.f33639x.f());
        B(this.f33624i, this.f33617b);
        this.f33625j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f33618c);
        if (!this.f33618c.isIdentity()) {
            Matrix matrix2 = this.f33618c;
            matrix2.invert(matrix2);
            this.f33618c.mapRect(this.f33625j);
        }
        if (!this.f33624i.intersect(this.f33625j)) {
            this.f33624i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        k1.e.c("Layer#computeBounds");
        if (this.f33624i.width() >= 1.0f && this.f33624i.height() >= 1.0f) {
            k1.e.b("Layer#saveLayer");
            this.f33619d.setAlpha(j3.f23711c);
            l.m(canvas, this.f33624i, this.f33619d);
            k1.e.c("Layer#saveLayer");
            s(canvas);
            k1.e.b("Layer#drawLayer");
            t(canvas, this.f33617b, intValue);
            k1.e.c("Layer#drawLayer");
            if (z()) {
                o(canvas, this.f33617b);
            }
            if (A()) {
                k1.e.b("Layer#drawMatte");
                k1.e.b("Layer#saveLayer");
                l.n(canvas, this.f33624i, this.f33622g, 19);
                k1.e.c("Layer#saveLayer");
                s(canvas);
                this.f33635t.f(canvas, matrix, intValue);
                k1.e.b("Layer#restoreLayer");
                canvas.restore();
                k1.e.c("Layer#restoreLayer");
                k1.e.c("Layer#drawMatte");
            }
            k1.e.b("Layer#restoreLayer");
            canvas.restore();
            k1.e.c("Layer#restoreLayer");
        }
        if (this.f33641z && (paint = this.A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.A.setColor(-251901);
            this.A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f33624i, this.A);
            this.A.setStyle(Paint.Style.FILL);
            this.A.setColor(1357638635);
            canvas.drawRect(this.f33624i, this.A);
        }
        F(k1.e.c(this.f33629n));
    }

    @Override // p1.f
    public void g(Object obj, x1.c cVar) {
        this.f33639x.c(obj, cVar);
    }

    @Override // m1.c
    public String getName() {
        return this.f33632q.i();
    }

    public void i(n1.a aVar) {
        if (aVar == null) {
            return;
        }
        this.f33638w.add(aVar);
    }

    abstract void t(Canvas canvas, Matrix matrix, int i10);

    public r1.a v() {
        return this.f33632q.a();
    }

    public BlurMaskFilter w(float f10) {
        if (this.B == f10) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f10;
        return blurMaskFilter;
    }

    public j x() {
        return this.f33632q.c();
    }

    e y() {
        return this.f33632q;
    }

    boolean z() {
        n1.h hVar = this.f33633r;
        return (hVar == null || hVar.a().isEmpty()) ? false : true;
    }
}
