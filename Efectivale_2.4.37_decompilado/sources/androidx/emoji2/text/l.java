package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class l extends g {

    /* renamed from: i, reason: collision with root package name */
    private static Paint f3295i;

    public l(EmojiMetadata emojiMetadata) {
        super(emojiMetadata);
    }

    private static Paint c() {
        if (f3295i == null) {
            TextPaint textPaint = new TextPaint();
            f3295i = textPaint;
            textPaint.setColor(EmojiCompat.b().c());
            f3295i.setStyle(Paint.Style.FILL);
        }
        return f3295i;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f6, int i8, int i9, int i10, Paint paint) {
        Canvas canvas2;
        float f7;
        if (EmojiCompat.b().i()) {
            canvas2 = canvas;
            f7 = f6;
            canvas2.drawRect(f7, i8, f6 + b(), i10, c());
        } else {
            canvas2 = canvas;
            f7 = f6;
        }
        a().a(canvas2, f7, i9, paint);
    }
}
