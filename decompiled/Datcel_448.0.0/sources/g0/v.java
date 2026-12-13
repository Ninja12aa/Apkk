package g0;

import J5.B;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import h0.C0777a;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class v extends ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    public final C0748u f12092b;

    /* renamed from: e, reason: collision with root package name */
    public TextPaint f12095e;

    /* renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f12091a = new Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    public short f12093c = -1;

    /* renamed from: d, reason: collision with root package name */
    public float f12094d = 1.0f;

    public v(C0748u c0748u) {
        B2.x.e(c0748u, "rasterizer cannot be null");
        this.f12092b = c0748u;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i9, int i10, float f9, int i11, int i12, int i13, Paint paint) {
        TextPaint textPaint = null;
        if (charSequence instanceof Spanned) {
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i9, i10, CharacterStyle.class);
            if (characterStyleArr.length != 0) {
                if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                    TextPaint textPaint2 = this.f12095e;
                    if (textPaint2 == null) {
                        textPaint2 = new TextPaint();
                        this.f12095e = textPaint2;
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
            canvas.drawRect(f9, i11, f9 + this.f12093c, i13, textPaint3);
            textPaint3.setStyle(style);
            textPaint3.setColor(color);
        }
        C0736i.a().getClass();
        float f10 = i12;
        Paint paint2 = textPaint3;
        if (textPaint3 == null) {
            paint2 = paint;
        }
        C0748u c0748u = this.f12092b;
        B b9 = c0748u.f12089b;
        Typeface typeface = (Typeface) b9.f3833e;
        Typeface typeface2 = paint2.getTypeface();
        paint2.setTypeface(typeface);
        canvas.drawText((char[]) b9.f3831c, c0748u.f12088a * 2, 2, f9, f10, paint2);
        paint2.setTypeface(typeface2);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i9, int i10, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f12091a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float abs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        C0748u c0748u = this.f12092b;
        this.f12094d = abs / (c0748u.b().a(14) != 0 ? ((ByteBuffer) r8.f6616d).getShort(r1 + r8.f6613a) : (short) 0);
        C0777a b9 = c0748u.b();
        int a2 = b9.a(14);
        if (a2 != 0) {
            ((ByteBuffer) b9.f6616d).getShort(a2 + b9.f6613a);
        }
        short s5 = (short) ((c0748u.b().a(12) != 0 ? ((ByteBuffer) r5.f6616d).getShort(r7 + r5.f6613a) : (short) 0) * this.f12094d);
        this.f12093c = s5;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s5;
    }
}
