package J0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class d implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f2142a;

    /* renamed from: b, reason: collision with root package name */
    public c f2143b;

    public d(TextView textView) {
        this.f2142a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i5, int i6, Spanned spanned, int i7, int i8) {
        TextView textView = this.f2142a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int b2 = H0.i.a().b();
        if (b2 != 0) {
            if (b2 == 1) {
                if ((i8 == 0 && i7 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i5 != 0 || i6 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i5, i6);
                }
                return H0.i.a().e(charSequence, 0, charSequence.length());
            }
            if (b2 != 3) {
                return charSequence;
            }
        }
        H0.i a3 = H0.i.a();
        if (this.f2143b == null) {
            this.f2143b = new c(textView, this);
        }
        a3.f(this.f2143b);
        return charSequence;
    }
}
