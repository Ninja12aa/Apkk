package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g extends ReplacementSpan {

    /* renamed from: e, reason: collision with root package name */
    private final EmojiMetadata f3269e;

    /* renamed from: b, reason: collision with root package name */
    private final Paint.FontMetricsInt f3268b = new Paint.FontMetricsInt();

    /* renamed from: f, reason: collision with root package name */
    private short f3270f = -1;

    /* renamed from: g, reason: collision with root package name */
    private short f3271g = -1;

    /* renamed from: h, reason: collision with root package name */
    private float f3272h = 1.0f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(EmojiMetadata emojiMetadata) {
        androidx.core.util.f.g(emojiMetadata, "metadata cannot be null");
        this.f3269e = emojiMetadata;
    }

    public final EmojiMetadata a() {
        return this.f3269e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int b() {
        return this.f3270f;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f3268b);
        Paint.FontMetricsInt fontMetricsInt2 = this.f3268b;
        this.f3272h = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f3269e.e();
        this.f3271g = (short) (this.f3269e.e() * this.f3272h);
        short i8 = (short) (this.f3269e.i() * this.f3272h);
        this.f3270f = i8;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f3268b;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i8;
    }
}
