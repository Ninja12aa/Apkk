package androidx.core.text;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d implements Spannable {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final TextPaint f2882a;

        /* renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f2883b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2884c;

        /* renamed from: d, reason: collision with root package name */
        private final int f2885d;

        /* renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f2886e;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.core.text.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0028a {

            /* renamed from: a, reason: collision with root package name */
            private final TextPaint f2887a;

            /* renamed from: c, reason: collision with root package name */
            private int f2889c = 1;

            /* renamed from: d, reason: collision with root package name */
            private int f2890d = 1;

            /* renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f2888b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0028a(TextPaint textPaint) {
                this.f2887a = textPaint;
            }

            public a a() {
                return new a(this.f2887a, this.f2888b, this.f2889c, this.f2890d);
            }

            public C0028a b(int i6) {
                this.f2889c = i6;
                return this;
            }

            public C0028a c(int i6) {
                this.f2890d = i6;
                return this;
            }

            public C0028a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f2888b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i6, int i7) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f2886e = c.a(textPaint).setBreakStrategy(i6).setHyphenationFrequency(i7).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f2886e = null;
            }
            this.f2882a = textPaint;
            this.f2883b = textDirectionHeuristic;
            this.f2884c = i6;
            this.f2885d = i7;
        }

        public boolean a(a aVar) {
            int i6 = Build.VERSION.SDK_INT;
            if (this.f2884c != aVar.b() || this.f2885d != aVar.c() || this.f2882a.getTextSize() != aVar.e().getTextSize() || this.f2882a.getTextScaleX() != aVar.e().getTextScaleX() || this.f2882a.getTextSkewX() != aVar.e().getTextSkewX() || this.f2882a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f2882a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f2882a.getFlags() != aVar.e().getFlags()) {
                return false;
            }
            if (i6 >= 24) {
                if (!this.f2882a.getTextLocales().equals(aVar.e().getTextLocales())) {
                    return false;
                }
            } else if (!this.f2882a.getTextLocale().equals(aVar.e().getTextLocale())) {
                return false;
            }
            if (this.f2882a.getTypeface() == null) {
                if (aVar.e().getTypeface() != null) {
                    return false;
                }
                return true;
            }
            if (!this.f2882a.getTypeface().equals(aVar.e().getTypeface())) {
                return false;
            }
            return true;
        }

        public int b() {
            return this.f2884c;
        }

        public int c() {
            return this.f2885d;
        }

        public TextDirectionHeuristic d() {
            return this.f2883b;
        }

        public TextPaint e() {
            return this.f2882a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (a(aVar) && this.f2883b == aVar.d()) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            if (Build.VERSION.SDK_INT >= 24) {
                return androidx.core.util.b.b(Float.valueOf(this.f2882a.getTextSize()), Float.valueOf(this.f2882a.getTextScaleX()), Float.valueOf(this.f2882a.getTextSkewX()), Float.valueOf(this.f2882a.getLetterSpacing()), Integer.valueOf(this.f2882a.getFlags()), this.f2882a.getTextLocales(), this.f2882a.getTypeface(), Boolean.valueOf(this.f2882a.isElegantTextHeight()), this.f2883b, Integer.valueOf(this.f2884c), Integer.valueOf(this.f2885d));
            }
            return androidx.core.util.b.b(Float.valueOf(this.f2882a.getTextSize()), Float.valueOf(this.f2882a.getTextScaleX()), Float.valueOf(this.f2882a.getTextSkewX()), Float.valueOf(this.f2882a.getLetterSpacing()), Integer.valueOf(this.f2882a.getFlags()), this.f2882a.getTextLocale(), this.f2882a.getTypeface(), Boolean.valueOf(this.f2882a.isElegantTextHeight()), this.f2883b, Integer.valueOf(this.f2884c), Integer.valueOf(this.f2885d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f2882a.getTextSize());
            sb.append(", textScaleX=" + this.f2882a.getTextScaleX());
            sb.append(", textSkewX=" + this.f2882a.getTextSkewX());
            int i6 = Build.VERSION.SDK_INT;
            sb.append(", letterSpacing=" + this.f2882a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f2882a.isElegantTextHeight());
            if (i6 >= 24) {
                sb.append(", textLocale=" + this.f2882a.getTextLocales());
            } else {
                sb.append(", textLocale=" + this.f2882a.getTextLocale());
            }
            sb.append(", typeface=" + this.f2882a.getTypeface());
            if (i6 >= 26) {
                sb.append(", variationSettings=" + this.f2882a.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f2883b);
            sb.append(", breakStrategy=" + this.f2884c);
            sb.append(", hyphenationFrequency=" + this.f2885d);
            sb.append("}");
            return sb.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f2882a = params.getTextPaint();
            this.f2883b = params.getTextDirection();
            this.f2884c = params.getBreakStrategy();
            this.f2885d = params.getHyphenationFrequency();
            this.f2886e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
