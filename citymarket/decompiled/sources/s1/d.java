package s1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.o;
import k1.u;
import k1.x;
import n1.q;
import w1.l;

/* loaded from: classes.dex */
public class d extends b {
    private final Paint D;
    private final Rect E;
    private final Rect F;
    private final u G;
    private n1.a H;
    private n1.a I;

    d(o oVar, e eVar) {
        super(oVar, eVar);
        this.D = new l1.a(3);
        this.E = new Rect();
        this.F = new Rect();
        this.G = oVar.N(eVar.m());
    }

    private Bitmap O() {
        Bitmap bitmap;
        n1.a aVar = this.I;
        if (aVar != null && (bitmap = (Bitmap) aVar.h()) != null) {
            return bitmap;
        }
        Bitmap F = this.f33631p.F(this.f33632q.m());
        if (F != null) {
            return F;
        }
        u uVar = this.G;
        if (uVar != null) {
            return uVar.a();
        }
        return null;
    }

    @Override // s1.b, m1.e
    public void c(RectF rectF, Matrix matrix, boolean z10) {
        super.c(rectF, matrix, z10);
        if (this.G != null) {
            float e10 = l.e();
            rectF.set(0.0f, 0.0f, this.G.e() * e10, this.G.c() * e10);
            this.f33630o.mapRect(rectF);
        }
    }

    @Override // s1.b, p1.f
    public void g(Object obj, x1.c cVar) {
        super.g(obj, cVar);
        if (obj == x.K) {
            if (cVar == null) {
                this.H = null;
                return;
            } else {
                this.H = new q(cVar);
                return;
            }
        }
        if (obj == x.N) {
            if (cVar == null) {
                this.I = null;
            } else {
                this.I = new q(cVar);
            }
        }
    }

    @Override // s1.b
    public void t(Canvas canvas, Matrix matrix, int i10) {
        Rect rect;
        int width;
        int height;
        Bitmap O = O();
        if (O == null || O.isRecycled() || this.G == null) {
            return;
        }
        float e10 = l.e();
        this.D.setAlpha(i10);
        n1.a aVar = this.H;
        if (aVar != null) {
            this.D.setColorFilter((ColorFilter) aVar.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.E.set(0, 0, O.getWidth(), O.getHeight());
        if (this.f33631p.O()) {
            rect = this.F;
            width = (int) (this.G.e() * e10);
            height = this.G.c();
        } else {
            rect = this.F;
            width = (int) (O.getWidth() * e10);
            height = O.getHeight();
        }
        rect.set(0, 0, width, (int) (height * e10));
        canvas.drawBitmap(O, this.E, this.F, this.D);
        canvas.restore();
    }
}
