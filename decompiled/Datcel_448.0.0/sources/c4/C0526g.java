package c4;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import org.apache.tika.utils.StringUtils;

/* renamed from: c4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0526g {

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f9811a;

    /* renamed from: b, reason: collision with root package name */
    public final TextPaint f9812b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9813c;

    /* renamed from: d, reason: collision with root package name */
    public int f9814d;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9820j;

    /* renamed from: e, reason: collision with root package name */
    public Layout.Alignment f9815e = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: f, reason: collision with root package name */
    public int f9816f = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    /* renamed from: g, reason: collision with root package name */
    public float f9817g = 1.0f;

    /* renamed from: h, reason: collision with root package name */
    public int f9818h = 1;

    /* renamed from: i, reason: collision with root package name */
    public boolean f9819i = true;

    /* renamed from: k, reason: collision with root package name */
    public TextUtils.TruncateAt f9821k = null;

    public C0526g(CharSequence charSequence, TextPaint textPaint, int i9) {
        this.f9811a = charSequence;
        this.f9812b = textPaint;
        this.f9813c = i9;
        this.f9814d = charSequence.length();
    }

    public final StaticLayout a() {
        if (this.f9811a == null) {
            this.f9811a = StringUtils.EMPTY;
        }
        int max = Math.max(0, this.f9813c);
        CharSequence charSequence = this.f9811a;
        int i9 = this.f9816f;
        TextPaint textPaint = this.f9812b;
        if (i9 == 1) {
            charSequence = TextUtils.ellipsize(charSequence, textPaint, max, this.f9821k);
        }
        int min = Math.min(charSequence.length(), this.f9814d);
        this.f9814d = min;
        if (this.f9820j && this.f9816f == 1) {
            this.f9815e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, 0, min, textPaint, max);
        obtain.setAlignment(this.f9815e);
        obtain.setIncludePad(this.f9819i);
        obtain.setTextDirection(this.f9820j ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f9821k;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f9816f);
        float f9 = this.f9817g;
        if (f9 != 1.0f) {
            obtain.setLineSpacing(0.0f, f9);
        }
        if (this.f9816f > 1) {
            obtain.setHyphenationFrequency(this.f9818h);
        }
        return obtain.build();
    }
}
