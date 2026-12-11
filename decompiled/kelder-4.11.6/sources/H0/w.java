package H0;

import C0.C0058o;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class w extends ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    public final v f1822b;

    /* renamed from: e, reason: collision with root package name */
    public TextPaint f1825e;

    /* renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f1821a = new Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    public short f1823c = -1;

    /* renamed from: d, reason: collision with root package name */
    public float f1824d = 1.0f;

    public w(v vVar) {
        v0.e.f(vVar, "rasterizer cannot be null");
        this.f1822b = vVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i5, int i6, float f6, int i7, int i8, int i9, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i5, i6, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f1825e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f1825e = textPaint2;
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
            canvas.drawRect(f6, i7, f6 + this.f1823c, i9, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        i.a().getClass();
        float f7 = i8;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        v vVar = this.f1822b;
        C0058o c0058o = vVar.f1819b;
        Typeface typeface = (Typeface) c0058o.f703V;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) c0058o.f701T, vVar.f1818a * 2, 2, f6, f7, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i5, int i6, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f1821a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        v vVar = this.f1822b;
        this.f1824d = abs / (vVar.b().a(14) != 0 ? ((ByteBuffer) r8.f2035V).getShort(r1 + r8.f2032S) : (short) 0);
        I0.a b2 = vVar.b();
        int a3 = b2.a(14);
        if (a3 != 0) {
            ((ByteBuffer) b2.f2035V).getShort(a3 + b2.f2032S);
        }
        short s6 = (short) ((vVar.b().a(12) != 0 ? ((ByteBuffer) r5.f2035V).getShort(r7 + r5.f2032S) : (short) 0) * this.f1824d);
        this.f1823c = s6;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s6;
    }
}
