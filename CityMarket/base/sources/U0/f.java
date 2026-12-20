package U0;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: EmojiSpan.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final i f8248b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f8247a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short f8249c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8250d = 1.0f;

    public f(@NonNull i iVar) {
        D0.f.f(iVar, "rasterizer cannot be null");
        this.f8248b = iVar;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(@NonNull Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        Paint.FontMetricsInt fontMetricsInt2 = this.f8247a;
        paint.getFontMetricsInt(fontMetricsInt2);
        float fAbs = Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f;
        i iVar = this.f8248b;
        V0.a aVarC = iVar.c();
        int iA = aVarC.a(14);
        this.f8250d = fAbs / (iA != 0 ? aVarC.f8417b.getShort(iA + aVarC.f8416a) : (short) 0);
        V0.a aVarC2 = iVar.c();
        int iA2 = aVarC2.a(14);
        if (iA2 != 0) {
            aVarC2.f8417b.getShort(iA2 + aVarC2.f8416a);
        }
        V0.a aVarC3 = iVar.c();
        int iA3 = aVarC3.a(12);
        short s10 = (short) ((iA3 != 0 ? aVarC3.f8417b.getShort(iA3 + aVarC3.f8416a) : (short) 0) * this.f8250d);
        this.f8249c = s10;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return s10;
    }
}
