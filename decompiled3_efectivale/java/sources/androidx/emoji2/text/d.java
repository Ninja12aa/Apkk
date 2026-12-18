package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class d implements EmojiCompat.GlyphChecker {

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f3244b = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final TextPaint f3245a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d() {
        TextPaint textPaint = new TextPaint();
        this.f3245a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal threadLocal = f3244b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.EmojiCompat.GlyphChecker
    public boolean a(CharSequence charSequence, int i6, int i7, int i8) {
        StringBuilder b7 = b();
        b7.setLength(0);
        while (i6 < i7) {
            b7.append(charSequence.charAt(i6));
            i6++;
        }
        return androidx.core.graphics.g.a(this.f3245a, b7.toString());
    }
}
