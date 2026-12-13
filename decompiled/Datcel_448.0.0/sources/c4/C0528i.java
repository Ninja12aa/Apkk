package c4;

import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* renamed from: c4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0528i {

    /* renamed from: c, reason: collision with root package name */
    public float f9824c;

    /* renamed from: e, reason: collision with root package name */
    public final WeakReference f9826e;

    /* renamed from: f, reason: collision with root package name */
    public f4.d f9827f;

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f9822a = new TextPaint(1);

    /* renamed from: b, reason: collision with root package name */
    public final X3.b f9823b = new X3.b(this, 1);

    /* renamed from: d, reason: collision with root package name */
    public boolean f9825d = true;

    public C0528i(X3.f fVar) {
        this.f9826e = new WeakReference(null);
        this.f9826e = new WeakReference(fVar);
    }

    public final float a(String str) {
        if (!this.f9825d) {
            return this.f9824c;
        }
        TextPaint textPaint = this.f9822a;
        this.f9824c = str == null ? 0.0f : textPaint.measureText((CharSequence) str, 0, str.length());
        if (str != null) {
            Math.abs(textPaint.getFontMetrics().ascent);
        }
        this.f9825d = false;
        return this.f9824c;
    }
}
