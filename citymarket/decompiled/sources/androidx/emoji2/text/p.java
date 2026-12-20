package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class p extends j {

    /* renamed from: f, reason: collision with root package name */
    private static Paint f3438f;

    public p(h hVar) {
        super(hVar);
    }

    private static Paint c() {
        if (f3438f == null) {
            TextPaint textPaint = new TextPaint();
            f3438f = textPaint;
            textPaint.setColor(f.b().c());
            f3438f.setStyle(Paint.Style.FILL);
        }
        return f3438f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        if (f.b().i()) {
            canvas.drawRect(f10, i12, f10 + b(), i14, c());
        }
        a().a(canvas, f10, i13, paint);
    }
}
