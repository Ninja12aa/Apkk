package i4;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import h4.C0782a;

/* loaded from: classes.dex */
public final class n extends s {

    /* renamed from: c, reason: collision with root package name */
    public final p f12532c;

    public n(p pVar) {
        this.f12532c = pVar;
    }

    @Override // i4.s
    public final void a(Matrix matrix, C0782a c0782a, int i9, Canvas canvas) {
        p pVar = this.f12532c;
        float f9 = pVar.f12541f;
        float f10 = pVar.f12542g;
        RectF rectF = new RectF(pVar.f12537b, pVar.f12538c, pVar.f12539d, pVar.f12540e);
        c0782a.getClass();
        boolean z8 = f10 < 0.0f;
        Path path = c0782a.f12340g;
        int[] iArr = C0782a.f12333k;
        if (z8) {
            iArr[0] = 0;
            iArr[1] = c0782a.f12339f;
            iArr[2] = c0782a.f12338e;
            iArr[3] = c0782a.f12337d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f9, f10);
            path.close();
            float f11 = -i9;
            rectF.inset(f11, f11);
            iArr[0] = 0;
            iArr[1] = c0782a.f12337d;
            iArr[2] = c0782a.f12338e;
            iArr[3] = c0782a.f12339f;
        }
        float width = rectF.width() / 2.0f;
        if (width <= 0.0f) {
            return;
        }
        float f12 = 1.0f - (i9 / width);
        float[] fArr = C0782a.l;
        fArr[1] = f12;
        fArr[2] = ((1.0f - f12) / 2.0f) + f12;
        RadialGradient radialGradient = new RadialGradient(rectF.centerX(), rectF.centerY(), width, iArr, fArr, Shader.TileMode.CLAMP);
        Paint paint = c0782a.f12335b;
        paint.setShader(radialGradient);
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z8) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, c0782a.f12341h);
        }
        canvas.drawArc(rectF, f9, f10, true, paint);
        canvas.restore();
    }
}
