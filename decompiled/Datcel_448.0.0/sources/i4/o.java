package i4;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import h4.C0782a;

/* loaded from: classes.dex */
public final class o extends s {

    /* renamed from: c, reason: collision with root package name */
    public final q f12533c;

    /* renamed from: d, reason: collision with root package name */
    public final float f12534d;

    /* renamed from: e, reason: collision with root package name */
    public final float f12535e;

    public o(q qVar, float f9, float f10) {
        this.f12533c = qVar;
        this.f12534d = f9;
        this.f12535e = f10;
    }

    @Override // i4.s
    public final void a(Matrix matrix, C0782a c0782a, int i9, Canvas canvas) {
        q qVar = this.f12533c;
        float f9 = qVar.f12544c;
        float f10 = this.f12535e;
        float f11 = qVar.f12543b;
        float f12 = this.f12534d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f9 - f10, f11 - f12), 0.0f);
        Matrix matrix2 = this.f12547a;
        matrix2.set(matrix);
        matrix2.preTranslate(f12, f10);
        matrix2.preRotate(b());
        c0782a.getClass();
        rectF.bottom += i9;
        rectF.offset(0.0f, -i9);
        int[] iArr = C0782a.f12331i;
        iArr[0] = c0782a.f12339f;
        iArr[1] = c0782a.f12338e;
        iArr[2] = c0782a.f12337d;
        Paint paint = c0782a.f12336c;
        float f13 = rectF.left;
        paint.setShader(new LinearGradient(f13, rectF.top, f13, rectF.bottom, iArr, C0782a.f12332j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    public final float b() {
        q qVar = this.f12533c;
        return (float) Math.toDegrees(Math.atan((qVar.f12544c - this.f12535e) / (qVar.f12543b - this.f12534d)));
    }
}
