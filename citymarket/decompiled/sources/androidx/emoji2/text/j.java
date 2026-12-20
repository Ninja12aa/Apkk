package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* loaded from: classes.dex */
public abstract class j extends ReplacementSpan {

    /* renamed from: b, reason: collision with root package name */
    private final h f3409b;

    /* renamed from: a, reason: collision with root package name */
    private final Paint.FontMetricsInt f3408a = new Paint.FontMetricsInt();

    /* renamed from: c, reason: collision with root package name */
    private short f3410c = -1;

    /* renamed from: d, reason: collision with root package name */
    private short f3411d = -1;

    /* renamed from: e, reason: collision with root package name */
    private float f3412e = 1.0f;

    j(h hVar) {
        androidx.core.util.h.h(hVar, "metadata cannot be null");
        this.f3409b = hVar;
    }

    public final h a() {
        return this.f3409b;
    }

    final int b() {
        return this.f3410c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f3408a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f3408a;
        this.f3412e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f3409b.e();
        this.f3411d = (short) (this.f3409b.e() * this.f3412e);
        short i12 = (short) (this.f3409b.i() * this.f3412e);
        this.f3410c = i12;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f3408a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i12;
    }
}
