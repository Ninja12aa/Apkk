package s1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.o;
import java.util.Collections;
import java.util.List;
import r1.p;
import u1.j;

/* loaded from: classes.dex */
public class g extends b {
    private final m1.d D;
    private final c E;

    g(o oVar, e eVar, c cVar, k1.i iVar) {
        super(oVar, eVar);
        this.E = cVar;
        m1.d dVar = new m1.d(oVar, this, new p("__container", eVar.n(), false), iVar);
        this.D = dVar;
        dVar.b(Collections.emptyList(), Collections.emptyList());
    }

    @Override // s1.b
    protected void H(p1.e eVar, int i10, List list, p1.e eVar2) {
        this.D.e(eVar, i10, list, eVar2);
    }

    @Override // s1.b, m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        this.D.c(rectF, this.f33630o, z10);
    }

    @Override // s1.b
    void t(Canvas canvas, Matrix matrix, int i10) {
        this.D.f(canvas, matrix, i10);
    }

    @Override // s1.b
    public r1.a v() {
        r1.a v10 = super.v();
        return v10 != null ? v10 : this.E.v();
    }

    @Override // s1.b
    public j x() {
        j x10 = super.x();
        return x10 != null ? x10 : this.E.x();
    }
}
