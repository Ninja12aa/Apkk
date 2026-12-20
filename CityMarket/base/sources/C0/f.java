package C0;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import java.util.Objects;

/* JADX INFO: compiled from: PrecomputedTextCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Spannable f927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final b f928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PrecomputedText f929c;

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    public static class a {
        private a() {
        }

        public static Spannable a(PrecomputedText precomputedText) {
            return precomputedText;
        }
    }

    /* JADX INFO: compiled from: PrecomputedTextCompat.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final TextPaint f930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextDirectionHeuristic f931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f933d;

        /* JADX INFO: compiled from: PrecomputedTextCompat.java */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NonNull
            public final TextPaint f934a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f935b = 1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f936c = 1;

            public a(@NonNull TextPaint textPaint) {
                this.f934a = textPaint;
                TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }
        }

        public b(@NonNull PrecomputedText.Params params) {
            this.f930a = params.getTextPaint();
            this.f931b = params.getTextDirection();
            this.f932c = params.getBreakStrategy();
            this.f933d = params.getHyphenationFrequency();
        }

        public b(@NonNull TextPaint textPaint, @NonNull TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                d.k(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            }
            this.f930a = textPaint;
            this.f931b = textDirectionHeuristic;
            this.f932c = i10;
            this.f933d = i11;
        }

        public final boolean a(@NonNull b bVar) {
            if (this.f932c != bVar.f932c || this.f933d != bVar.f933d) {
                return false;
            }
            TextPaint textPaint = this.f930a;
            if (textPaint.getTextSize() != bVar.f930a.getTextSize()) {
                return false;
            }
            float textScaleX = textPaint.getTextScaleX();
            TextPaint textPaint2 = bVar.f930a;
            if (textScaleX != textPaint2.getTextScaleX() || textPaint.getTextSkewX() != textPaint2.getTextSkewX() || textPaint.getLetterSpacing() != textPaint2.getLetterSpacing() || !TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) || textPaint.getFlags() != textPaint2.getFlags() || !textPaint.getTextLocales().equals(textPaint2.getTextLocales())) {
                return false;
            }
            if (textPaint.getTypeface() == null) {
                return textPaint2.getTypeface() == null;
            }
            return textPaint.getTypeface().equals(textPaint2.getTypeface());
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return a(bVar) && this.f931b == bVar.f931b;
        }

        public final int hashCode() {
            TextPaint textPaint = this.f930a;
            return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f931b, Integer.valueOf(this.f932c), Integer.valueOf(this.f933d));
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            StringBuilder sb3 = new StringBuilder("textSize=");
            TextPaint textPaint = this.f930a;
            sb3.append(textPaint.getTextSize());
            sb2.append(sb3.toString());
            sb2.append(", textScaleX=" + textPaint.getTextScaleX());
            sb2.append(", textSkewX=" + textPaint.getTextSkewX());
            sb2.append(", letterSpacing=" + textPaint.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
            sb2.append(", textLocale=" + textPaint.getTextLocales());
            sb2.append(", typeface=" + textPaint.getTypeface());
            sb2.append(", variationSettings=" + textPaint.getFontVariationSettings());
            sb2.append(", textDir=" + this.f931b);
            sb2.append(", breakStrategy=" + this.f932c);
            sb2.append(", hyphenationFrequency=" + this.f933d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    private f(@NonNull PrecomputedText precomputedText, @NonNull b bVar) {
        this.f927a = a.a(precomputedText);
        this.f928b = bVar;
        this.f929c = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    private f(@NonNull CharSequence charSequence, @NonNull b bVar, @NonNull int[] iArr) {
        this.f927a = new SpannableString(charSequence);
        this.f928b = bVar;
        this.f929c = null;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f927a.charAt(i10);
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f927a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f927a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f927a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f929c.getSpans(i10, i11, cls) : (T[]) this.f927a.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f927a.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f927a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f929c.removeSpan(obj);
        } else {
            this.f927a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f929c.setSpan(obj, i10, i11, i12);
        } else {
            this.f927a.setSpan(obj, i10, i11, i12);
        }
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return this.f927a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    @NonNull
    public final String toString() {
        return this.f927a.toString();
    }
}
