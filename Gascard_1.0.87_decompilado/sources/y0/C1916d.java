package y0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import w0.C1863i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1916d implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f14103a;

    /* renamed from: b, reason: collision with root package name */
    public C1915c f14104b;

    public C1916d(TextView textView) {
        this.f14103a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i6, int i7, Spanned spanned, int i8, int i9) {
        TextView textView = this.f14103a;
        if (!textView.isInEditMode()) {
            int b6 = C1863i.a().b();
            if (b6 != 0) {
                if (b6 != 1) {
                    if (b6 != 3) {
                        return charSequence;
                    }
                } else {
                    if ((i9 != 0 || i8 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                        if (i6 != 0 || i7 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i6, i7);
                        }
                        return C1863i.a().e(charSequence, 0, charSequence.length());
                    }
                    return charSequence;
                }
            }
            C1863i a6 = C1863i.a();
            if (this.f14104b == null) {
                this.f14104b = new C1915c(textView, this);
            }
            a6.f(this.f14104b);
            return charSequence;
        }
        return charSequence;
    }
}
