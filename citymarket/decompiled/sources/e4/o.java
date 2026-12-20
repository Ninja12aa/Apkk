package e4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.style.ReplacementSpan;

/* loaded from: classes.dex */
public class o extends ReplacementSpan {

    /* renamed from: a, reason: collision with root package name */
    private Integer f27313a;

    /* renamed from: b, reason: collision with root package name */
    private Integer f27314b;

    /* renamed from: c, reason: collision with root package name */
    private p3.f f27315c;

    /* renamed from: d, reason: collision with root package name */
    private Rect f27316d = new Rect();

    public o(Integer num, Integer num2, p3.f fVar) {
        this.f27313a = num;
        this.f27314b = num2;
        this.f27315c = fVar;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        int round = Math.round(paint.measureText(charSequence, i10, i11));
        int color = paint.getColor();
        Rect rect = this.f27316d;
        p3.f fVar = this.f27315c;
        rect.set(i10 - fVar.f32564a, i12 - (fVar.f32565b / 2), i11 + round + fVar.f32566c, i14 + (fVar.f32567d / 2));
        paint.setColor(this.f27313a.intValue());
        canvas.drawRect(this.f27316d, paint);
        Integer num = this.f27314b;
        if (num != null) {
            color = num.intValue();
        }
        paint.setColor(color);
        canvas.drawText(charSequence.toString(), f10 + (this.f27315c.f32564a / 2), i13, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        int round = Math.round(paint.measureText(charSequence, i10, i11));
        p3.f fVar = this.f27315c;
        return round + fVar.f32564a + fVar.f32566c;
    }
}
