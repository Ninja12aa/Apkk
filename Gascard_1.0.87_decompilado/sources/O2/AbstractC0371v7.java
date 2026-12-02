package O2;

import android.graphics.Paint;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.view.ActionMode;
import android.widget.TextView;
import c0.AbstractC0747F;
import l0.C1378a;
import n.C1407A;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.v7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0371v7 {
    public static C1378a a(C1407A c1407a) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            return new C1378a(AbstractC0747F.n(c1407a));
        }
        TextPaint textPaint = new TextPaint(c1407a.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = c1407a.getBreakStrategy();
        int hyphenationFrequency = c1407a.getHyphenationFrequency();
        if (c1407a.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else {
            boolean z3 = true;
            if (i6 >= 28 && (c1407a.getInputType() & 15) == 3) {
                byte directionality = Character.getDirectionality(AbstractC0747F.f(DecimalFormatSymbols.getInstance(c1407a.getTextLocale()))[0].codePointAt(0));
                textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            } else {
                if (c1407a.getLayoutDirection() != 1) {
                    z3 = false;
                }
                switch (c1407a.getTextDirection()) {
                    case 2:
                        textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                        break;
                    case 3:
                        textDirectionHeuristic = TextDirectionHeuristics.LTR;
                        break;
                    case 4:
                        textDirectionHeuristic = TextDirectionHeuristics.RTL;
                        break;
                    case 5:
                        textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                        break;
                    default:
                        if (z3) {
                            textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                            break;
                        }
                        break;
                }
            }
        }
        return new C1378a(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static void b(TextView textView, int i6) {
        int i7;
        if (i6 >= 0) {
            if (Build.VERSION.SDK_INT >= 28) {
                AbstractC0747F.r(textView, i6);
                return;
            }
            Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
            if (textView.getIncludeFontPadding()) {
                i7 = fontMetricsInt.top;
            } else {
                i7 = fontMetricsInt.ascent;
            }
            if (i6 > Math.abs(i7)) {
                textView.setPadding(textView.getPaddingLeft(), i6 + i7, textView.getPaddingRight(), textView.getPaddingBottom());
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void c(TextView textView, int i6) {
        int i7;
        if (i6 >= 0) {
            Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
            if (textView.getIncludeFontPadding()) {
                i7 = fontMetricsInt.bottom;
            } else {
                i7 = fontMetricsInt.descent;
            }
            if (i6 > Math.abs(i7)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i6 - i7);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void d(TextView textView, int i6) {
        if (i6 >= 0) {
            if (i6 != textView.getPaint().getFontMetricsInt(null)) {
                textView.setLineSpacing(i6 - r0, 1.0f);
                return;
            }
            return;
        }
        throw new IllegalArgumentException();
    }

    public static ActionMode.Callback e(ActionMode.Callback callback) {
        if ((callback instanceof q0.h) && Build.VERSION.SDK_INT >= 26) {
            return ((q0.h) callback).f12403a;
        }
        return callback;
    }

    public static ActionMode.Callback f(ActionMode.Callback callback, TextView textView) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26 && i6 <= 27 && !(callback instanceof q0.h) && callback != null) {
            return new q0.h(callback, textView);
        }
        return callback;
    }
}
