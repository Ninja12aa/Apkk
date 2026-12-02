package w0;

import O3.y;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;
import m0.AbstractC1394c;
import x0.C1882a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t extends ReplacementSpan {

    /* renamed from: L, reason: collision with root package name */
    public final s f13917L;

    /* renamed from: X, reason: collision with root package name */
    public TextPaint f13920X;

    /* renamed from: H, reason: collision with root package name */
    public final Paint.FontMetricsInt f13916H = new Paint.FontMetricsInt();

    /* renamed from: M, reason: collision with root package name */
    public short f13918M = -1;

    /* renamed from: Q, reason: collision with root package name */
    public float f13919Q = 1.0f;

    public t(s sVar) {
        AbstractC1394c.e("rasterizer cannot be null", sVar);
        this.f13917L = sVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f2, int i8, int i9, int i10, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i6, i7, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f13920X;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f13920X = textPaint2;
                    }
                    textPaint = textPaint2;
                    textPaint.set(paint);
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        characterStyle.updateDrawState(textPaint);
                    }
                }
            }
            if (paint instanceof TextPaint) {
                textPaint = (TextPaint) paint;
            }
        } else if (paint instanceof TextPaint) {
            textPaint = (TextPaint) paint;
        }
        TextPaint textPaint3 = textPaint;
        if (textPaint3 != null && textPaint3.bgColor != 0) {
            int color = textPaint3.getColor();
            Paint.Style style = textPaint3.getStyle();
            textPaint3.setColor(textPaint3.bgColor);
            textPaint3.setStyle(Paint.Style.FILL);
            canvas.drawRect(f2, i8, f2 + this.f13918M, i10, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        C1863i.a().getClass();
        float f6 = i9;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        s sVar = this.f13917L;
        y yVar = sVar.f13914b;
        Typeface typeface = (Typeface) yVar.f3287Q;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) yVar.f3285L, sVar.f13913a * 2, 2, f2, f6, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        short s6;
        Paint.FontMetricsInt fontMetricsInt2 = this.f13916H;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        s sVar = this.f13917L;
        C1882a b6 = sVar.b();
        int a6 = b6.a(14);
        short s7 = 0;
        if (a6 != 0) {
            s6 = ((ByteBuffer) b6.f12100Q).getShort(a6 + b6.f12097H);
        } else {
            s6 = 0;
        }
        this.f13919Q = abs / s6;
        C1882a b7 = sVar.b();
        int a7 = b7.a(14);
        if (a7 != 0) {
            ((ByteBuffer) b7.f12100Q).getShort(a7 + b7.f12097H);
        }
        C1882a b8 = sVar.b();
        int a8 = b8.a(12);
        if (a8 != 0) {
            s7 = ((ByteBuffer) b8.f12100Q).getShort(a8 + b8.f12097H);
        }
        short s8 = (short) (s7 * this.f13919Q);
        this.f13918M = s8;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s8;
    }
}
