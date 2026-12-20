package androidx.emoji2.text;

import android.text.TextPaint;

/* JADX INFO: compiled from: DefaultGlyphChecker.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<StringBuilder> f14841b = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f14842a;

    public b() {
        TextPaint textPaint = new TextPaint();
        this.f14842a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
