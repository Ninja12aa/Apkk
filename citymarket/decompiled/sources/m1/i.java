package m1;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import k1.x;

/* loaded from: classes.dex */
public class i extends a {
    private final n1.a A;
    private n1.q B;

    /* renamed from: r, reason: collision with root package name */
    private final String f30894r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f30895s;

    /* renamed from: t, reason: collision with root package name */
    private final androidx.collection.d f30896t;

    /* renamed from: u, reason: collision with root package name */
    private final androidx.collection.d f30897u;

    /* renamed from: v, reason: collision with root package name */
    private final RectF f30898v;

    /* renamed from: w, reason: collision with root package name */
    private final r1.g f30899w;

    /* renamed from: x, reason: collision with root package name */
    private final int f30900x;

    /* renamed from: y, reason: collision with root package name */
    private final n1.a f30901y;

    /* renamed from: z, reason: collision with root package name */
    private final n1.a f30902z;

    public i(com.airbnb.lottie.o oVar, s1.b bVar, r1.f fVar) {
        super(oVar, bVar, fVar.b().b(), fVar.g().b(), fVar.i(), fVar.k(), fVar.m(), fVar.h(), fVar.c());
        this.f30896t = new androidx.collection.d();
        this.f30897u = new androidx.collection.d();
        this.f30898v = new RectF();
        this.f30894r = fVar.j();
        this.f30899w = fVar.f();
        this.f30895s = fVar.n();
        this.f30900x = (int) (oVar.H().d() / 32.0f);
        n1.a a10 = fVar.e().a();
        this.f30901y = a10;
        a10.a(this);
        bVar.i(a10);
        n1.a a11 = fVar.l().a();
        this.f30902z = a11;
        a11.a(this);
        bVar.i(a11);
        n1.a a12 = fVar.d().a();
        this.A = a12;
        a12.a(this);
        bVar.i(a12);
    }

    private int[] j(int[] iArr) {
        n1.q qVar = this.B;
        if (qVar != null) {
            Integer[] numArr = (Integer[]) qVar.h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    private int k() {
        int round = Math.round(this.f30902z.f() * this.f30900x);
        int round2 = Math.round(this.A.f() * this.f30900x);
        int round3 = Math.round(this.f30901y.f() * this.f30900x);
        int i10 = round != 0 ? 527 * round : 17;
        if (round2 != 0) {
            i10 = i10 * 31 * round2;
        }
        return round3 != 0 ? i10 * 31 * round3 : i10;
    }

    private LinearGradient l() {
        long k10 = k();
        LinearGradient linearGradient = (LinearGradient) this.f30896t.f(k10);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointF = (PointF) this.f30902z.h();
        PointF pointF2 = (PointF) this.A.h();
        r1.d dVar = (r1.d) this.f30901y.h();
        LinearGradient linearGradient2 = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, j(dVar.c()), dVar.d(), Shader.TileMode.CLAMP);
        this.f30896t.j(k10, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient m() {
        long k10 = k();
        RadialGradient radialGradient = (RadialGradient) this.f30897u.f(k10);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointF = (PointF) this.f30902z.h();
        PointF pointF2 = (PointF) this.A.h();
        r1.d dVar = (r1.d) this.f30901y.h();
        int[] j10 = j(dVar.c());
        float[] d10 = dVar.d();
        RadialGradient radialGradient2 = new RadialGradient(pointF.x, pointF.y, (float) Math.hypot(pointF2.x - r7, pointF2.y - r8), j10, d10, Shader.TileMode.CLAMP);
        this.f30897u.j(k10, radialGradient2);
        return radialGradient2;
    }

    @Override // m1.a, m1.e
    public void f(Canvas canvas, Matrix matrix, int i10) {
        if (this.f30895s) {
            return;
        }
        c(this.f30898v, matrix, false);
        Shader l10 = this.f30899w == r1.g.LINEAR ? l() : m();
        l10.setLocalMatrix(matrix);
        this.f30829i.setShader(l10);
        super.f(canvas, matrix, i10);
    }

    @Override // m1.a, p1.f
    public void g(Object obj, x1.c cVar) {
        super.g(obj, cVar);
        if (obj == x.L) {
            n1.q qVar = this.B;
            if (qVar != null) {
                this.f30826f.G(qVar);
            }
            if (cVar == null) {
                this.B = null;
                return;
            }
            n1.q qVar2 = new n1.q(cVar);
            this.B = qVar2;
            qVar2.a(this);
            this.f30826f.i(this.B);
        }
    }

    @Override // m1.c
    public String getName() {
        return this.f30894r;
    }
}
