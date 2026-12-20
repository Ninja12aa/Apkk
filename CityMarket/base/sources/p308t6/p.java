package p308t6;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: StaticLayoutBuilderCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f36151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f36152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36154d;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f36160j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f36155e = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36156f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f36157g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36158h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f36159i = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextUtils.TruncateAt f36161k = null;

    /* JADX INFO: compiled from: StaticLayoutBuilderCompat.java */
    public static class a extends Exception {
        public a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    private p(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f36151a = charSequence;
        this.f36152b = textPaint;
        this.f36153c = i10;
        this.f36154d = charSequence.length();
    }

    @NonNull
    public static p b(@NonNull CharSequence charSequence, @NonNull TextPaint textPaint, int i10) {
        return new p(charSequence, textPaint, i10);
    }

    public final StaticLayout a() {
        if (this.f36151a == null) {
            this.f36151a = "";
        }
        int iMax = Math.max(0, this.f36153c);
        CharSequence charSequenceEllipsize = this.f36151a;
        int i10 = this.f36156f;
        TextPaint textPaint = this.f36152b;
        if (i10 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f36161k);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f36154d);
        this.f36154d = iMin;
        if (this.f36160j && this.f36156f == 1) {
            this.f36155e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f36155e);
        builderObtain.setIncludePad(this.f36159i);
        builderObtain.setTextDirection(this.f36160j ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f36161k;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f36156f);
        float f10 = this.f36157g;
        if (f10 != 1.0f) {
            builderObtain.setLineSpacing(0.0f, f10);
        }
        if (this.f36156f > 1) {
            builderObtain.setHyphenationFrequency(this.f36158h);
        }
        return builderObtain.build();
    }
}
