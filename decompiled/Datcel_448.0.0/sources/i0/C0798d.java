package i0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import g0.C0736i;

/* renamed from: i0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0798d implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f12425a;

    /* renamed from: b, reason: collision with root package name */
    public C0797c f12426b;

    public C0798d(TextView textView) {
        this.f12425a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i9, int i10, Spanned spanned, int i11, int i12) {
        TextView textView = this.f12425a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int b9 = C0736i.a().b();
        if (b9 != 0) {
            if (b9 == 1) {
                if ((i12 == 0 && i11 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i9 != 0 || i10 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i9, i10);
                }
                return C0736i.a().e(charSequence, 0, charSequence.length());
            }
            if (b9 != 3) {
                return charSequence;
            }
        }
        C0736i a2 = C0736i.a();
        if (this.f12426b == null) {
            this.f12426b = new C0797c(textView, this);
        }
        a2.f(this.f12426b);
        return charSequence;
    }
}
