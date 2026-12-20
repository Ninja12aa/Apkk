package s1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.airbnb.lottie.o;
import com.medallia.digital.mobilesdk.j3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k1.x;
import n1.q;
import s1.e;
import w1.l;

/* loaded from: classes.dex */
public class c extends b {
    private n1.a D;
    private final List E;
    private final RectF F;
    private final RectF G;
    private final Paint H;
    private float I;
    private boolean J;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f33644a;

        static {
            int[] iArr = new int[e.b.values().length];
            f33644a = iArr;
            try {
                iArr[e.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33644a[e.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public c(o oVar, e eVar, List list, k1.i iVar) {
        super(oVar, eVar);
        int i10;
        b bVar;
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new Paint();
        this.J = true;
        q1.b u10 = eVar.u();
        if (u10 != null) {
            n1.a a10 = u10.a();
            this.D = a10;
            i(a10);
            this.D.a(this);
        } else {
            this.D = null;
        }
        androidx.collection.d dVar = new androidx.collection.d(iVar.k().size());
        int size = list.size() - 1;
        b bVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar2 = (e) list.get(size);
            b u11 = b.u(this, eVar2, oVar, iVar);
            if (u11 != null) {
                dVar.j(u11.y().d(), u11);
                if (bVar2 != null) {
                    bVar2.I(u11);
                    bVar2 = null;
                } else {
                    this.E.add(0, u11);
                    int i11 = a.f33644a[eVar2.h().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        bVar2 = u11;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < dVar.m(); i10++) {
            b bVar3 = (b) dVar.f(dVar.i(i10));
            if (bVar3 != null && (bVar = (b) dVar.f(bVar3.y().j())) != null) {
                bVar3.K(bVar);
            }
        }
    }

    @Override // s1.b
    protected void H(p1.e eVar, int i10, List list, p1.e eVar2) {
        for (int i11 = 0; i11 < this.E.size(); i11++) {
            ((b) this.E.get(i11)).e(eVar, i10, list, eVar2);
        }
    }

    @Override // s1.b
    public void J(boolean z10) {
        super.J(z10);
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((b) it.next()).J(z10);
        }
    }

    @Override // s1.b
    public void L(float f10) {
        k1.e.b("CompositionLayer#setProgress");
        this.I = f10;
        super.L(f10);
        if (this.D != null) {
            f10 = ((((Float) this.D.h()).floatValue() * this.f33632q.b().i()) - this.f33632q.b().p()) / (this.f33631p.H().e() + 0.01f);
        }
        if (this.D == null) {
            f10 -= this.f33632q.r();
        }
        if (this.f33632q.v() != 0.0f && !"__container".equals(this.f33632q.i())) {
            f10 /= this.f33632q.v();
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            ((b) this.E.get(size)).L(f10);
        }
        k1.e.c("CompositionLayer#setProgress");
    }

    public float O() {
        return this.I;
    }

    public void P(boolean z10) {
        this.J = z10;
    }

    @Override // s1.b, m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        for (int size = this.E.size() - 1; size >= 0; size--) {
            this.F.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((b) this.E.get(size)).c(this.F, this.f33630o, true);
            rectF.union(this.F);
        }
    }

    @Override // s1.b, p1.f
    public void g(Object obj, x1.c cVar) {
        super.g(obj, cVar);
        if (obj == x.E) {
            if (cVar == null) {
                n1.a aVar = this.D;
                if (aVar != null) {
                    aVar.n(null);
                    return;
                }
                return;
            }
            q qVar = new q(cVar);
            this.D = qVar;
            qVar.a(this);
            i(this.D);
        }
    }

    @Override // s1.b
    void t(Canvas canvas, Matrix matrix, int i10) {
        k1.e.b("CompositionLayer#draw");
        this.G.set(0.0f, 0.0f, this.f33632q.l(), this.f33632q.k());
        matrix.mapRect(this.G);
        boolean z10 = this.f33631p.c0() && this.E.size() > 1 && i10 != 255;
        if (z10) {
            this.H.setAlpha(i10);
            l.m(canvas, this.G, this.H);
        } else {
            canvas.save();
        }
        if (z10) {
            i10 = j3.f23711c;
        }
        for (int size = this.E.size() - 1; size >= 0; size--) {
            if ((!this.J && "__container".equals(this.f33632q.i())) || this.G.isEmpty() || canvas.clipRect(this.G)) {
                ((b) this.E.get(size)).f(canvas, matrix, i10);
            }
        }
        canvas.restore();
        k1.e.c("CompositionLayer#draw");
    }
}
