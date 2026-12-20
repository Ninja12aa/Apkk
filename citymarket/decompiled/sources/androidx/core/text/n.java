package androidx.core.text;

import android.os.Build;
import android.os.LocaleList;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract class n implements Spannable {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final TextPaint f2975a;

        /* renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f2976b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2977c;

        /* renamed from: d, reason: collision with root package name */
        private final int f2978d;

        /* renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f2979e;

        /* renamed from: androidx.core.text.n$a$a, reason: collision with other inner class name */
        public static class C0037a {

            /* renamed from: a, reason: collision with root package name */
            private final TextPaint f2980a;

            /* renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f2981b;

            /* renamed from: c, reason: collision with root package name */
            private int f2982c;

            /* renamed from: d, reason: collision with root package name */
            private int f2983d;

            public C0037a(TextPaint textPaint) {
                this.f2980a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f2982c = 1;
                    this.f2983d = 1;
                } else {
                    this.f2983d = 0;
                    this.f2982c = 0;
                }
                this.f2981b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            }

            public a a() {
                return new a(this.f2980a, this.f2981b, this.f2982c, this.f2983d);
            }

            public C0037a b(int i10) {
                this.f2982c = i10;
                return this;
            }

            public C0037a c(int i10) {
                this.f2983d = i10;
                return this;
            }

            public C0037a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f2981b = textDirectionHeuristic;
                return this;
            }
        }

        public a(PrecomputedText.Params params) {
            TextPaint textPaint;
            TextDirectionHeuristic textDirection;
            int breakStrategy;
            int hyphenationFrequency;
            textPaint = params.getTextPaint();
            this.f2975a = textPaint;
            textDirection = params.getTextDirection();
            this.f2976b = textDirection;
            breakStrategy = params.getBreakStrategy();
            this.f2977c = breakStrategy;
            hyphenationFrequency = params.getHyphenationFrequency();
            this.f2978d = hyphenationFrequency;
            this.f2979e = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        public boolean a(a aVar) {
            LocaleList textLocales;
            LocaleList textLocales2;
            boolean equals;
            int i10 = Build.VERSION.SDK_INT;
            if ((i10 >= 23 && (this.f2977c != aVar.b() || this.f2978d != aVar.c())) || this.f2975a.getTextSize() != aVar.e().getTextSize() || this.f2975a.getTextScaleX() != aVar.e().getTextScaleX() || this.f2975a.getTextSkewX() != aVar.e().getTextSkewX() || this.f2975a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f2975a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f2975a.getFlags() != aVar.e().getFlags()) {
                return false;
            }
            if (i10 >= 24) {
                textLocales = this.f2975a.getTextLocales();
                textLocales2 = aVar.e().getTextLocales();
                equals = textLocales.equals(textLocales2);
                if (!equals) {
                    return false;
                }
            } else if (!this.f2975a.getTextLocale().equals(aVar.e().getTextLocale())) {
                return false;
            }
            return this.f2975a.getTypeface() == null ? aVar.e().getTypeface() == null : this.f2975a.getTypeface().equals(aVar.e().getTypeface());
        }

        public int b() {
            return this.f2977c;
        }

        public int c() {
            return this.f2978d;
        }

        public TextDirectionHeuristic d() {
            return this.f2976b;
        }

        public TextPaint e() {
            return this.f2975a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f2976b == aVar.d();
        }

        public int hashCode() {
            LocaleList textLocales;
            if (Build.VERSION.SDK_INT < 24) {
                return androidx.core.util.c.b(Float.valueOf(this.f2975a.getTextSize()), Float.valueOf(this.f2975a.getTextScaleX()), Float.valueOf(this.f2975a.getTextSkewX()), Float.valueOf(this.f2975a.getLetterSpacing()), Integer.valueOf(this.f2975a.getFlags()), this.f2975a.getTextLocale(), this.f2975a.getTypeface(), Boolean.valueOf(this.f2975a.isElegantTextHeight()), this.f2976b, Integer.valueOf(this.f2977c), Integer.valueOf(this.f2978d));
            }
            textLocales = this.f2975a.getTextLocales();
            return androidx.core.util.c.b(Float.valueOf(this.f2975a.getTextSize()), Float.valueOf(this.f2975a.getTextScaleX()), Float.valueOf(this.f2975a.getTextSkewX()), Float.valueOf(this.f2975a.getLetterSpacing()), Integer.valueOf(this.f2975a.getFlags()), textLocales, this.f2975a.getTypeface(), Boolean.valueOf(this.f2975a.isElegantTextHeight()), this.f2976b, Integer.valueOf(this.f2977c), Integer.valueOf(this.f2978d));
        }

        public String toString() {
            StringBuilder sb2;
            Object textLocale;
            String fontVariationSettings;
            StringBuilder sb3 = new StringBuilder("{");
            sb3.append("textSize=" + this.f2975a.getTextSize());
            sb3.append(", textScaleX=" + this.f2975a.getTextScaleX());
            sb3.append(", textSkewX=" + this.f2975a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb3.append(", letterSpacing=" + this.f2975a.getLetterSpacing());
            sb3.append(", elegantTextHeight=" + this.f2975a.isElegantTextHeight());
            if (i10 >= 24) {
                sb2 = new StringBuilder();
                sb2.append(", textLocale=");
                textLocale = this.f2975a.getTextLocales();
            } else {
                sb2 = new StringBuilder();
                sb2.append(", textLocale=");
                textLocale = this.f2975a.getTextLocale();
            }
            sb2.append(textLocale);
            sb3.append(sb2.toString());
            sb3.append(", typeface=" + this.f2975a.getTypeface());
            if (i10 >= 26) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(", variationSettings=");
                fontVariationSettings = this.f2975a.getFontVariationSettings();
                sb4.append(fontVariationSettings);
                sb3.append(sb4.toString());
            }
            sb3.append(", textDir=" + this.f2976b);
            sb3.append(", breakStrategy=" + this.f2977c);
            sb3.append(", hyphenationFrequency=" + this.f2978d);
            sb3.append("}");
            return sb3.toString();
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            PrecomputedText.Params params;
            PrecomputedText.Params.Builder breakStrategy;
            PrecomputedText.Params.Builder hyphenationFrequency;
            PrecomputedText.Params.Builder textDirection;
            if (Build.VERSION.SDK_INT >= 29) {
                breakStrategy = d.a(textPaint).setBreakStrategy(i10);
                hyphenationFrequency = breakStrategy.setHyphenationFrequency(i11);
                textDirection = hyphenationFrequency.setTextDirection(textDirectionHeuristic);
                params = textDirection.build();
            } else {
                params = null;
            }
            this.f2979e = params;
            this.f2975a = textPaint;
            this.f2976b = textDirectionHeuristic;
            this.f2977c = i10;
            this.f2978d = i11;
        }
    }
}
