package company.codeman.efectivale.navigations.home.cardmanagement.beans;

import android.text.InputFilter;
import android.text.Spanned;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class DecimalsInputFilter implements InputFilter {
    private final String DOT = ".";
    private double mMax;
    private int mMaxDigitsAfterLength;
    private int mMaxIntegerDigitsLength;

    public DecimalsInputFilter(int i6, int i7, double d6) {
        this.mMaxIntegerDigitsLength = i6;
        this.mMaxDigitsAfterLength = i7;
        this.mMax = d6;
    }

    private CharSequence checkMaxValueRule(double d6, String str) {
        if (d6 > this.mMax) {
            return "";
        }
        return handleInputRules(str);
    }

    private CharSequence checkRuleForDecimalDigits(String str) {
        if (str.substring(str.indexOf("."), str.length() - 1).length() > this.mMaxDigitsAfterLength) {
            return "";
        }
        return null;
    }

    private CharSequence checkRuleForIntegerDigits(int i6) {
        if (i6 > this.mMaxIntegerDigitsLength) {
            return "";
        }
        return null;
    }

    private String deleteCharAtIndex(Spanned spanned, int i6) {
        StringBuilder sb = new StringBuilder(spanned);
        sb.deleteCharAt(i6);
        return sb.toString();
    }

    private String getAllText(CharSequence charSequence, Spanned spanned, int i6) {
        if (!spanned.toString().isEmpty()) {
            if (charSequence.toString().isEmpty()) {
                return deleteCharAtIndex(spanned, i6);
            }
            return new StringBuilder(spanned).insert(i6, charSequence).toString();
        }
        return "";
    }

    private String getOnlyDigitsPart(String str) {
        return str.replaceAll("[^0-9?!\\.]", "");
    }

    private CharSequence handleInputRules(String str) {
        if (isDecimalDigit(str)) {
            return checkRuleForDecimalDigits(str);
        }
        return checkRuleForIntegerDigits(str.length());
    }

    private boolean isDecimalDigit(String str) {
        return str.contains(".");
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i6, int i7, Spanned spanned, int i8, int i9) {
        String allText = getAllText(charSequence, spanned, i8);
        String onlyDigitsPart = getOnlyDigitsPart(allText);
        if (allText.isEmpty()) {
            return null;
        }
        try {
            return checkMaxValueRule(Double.parseDouble(onlyDigitsPart), onlyDigitsPart);
        } catch (NumberFormatException unused) {
            return "";
        }
    }
}
