package d0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.f;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class d implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f26038a;

    /* renamed from: b, reason: collision with root package name */
    private f.e f26039b;

    private static class a extends f.e {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f26040a;

        /* renamed from: b, reason: collision with root package name */
        private final Reference f26041b;

        a(TextView textView, d dVar) {
            this.f26040a = new WeakReference(textView);
            this.f26041b = new WeakReference(dVar);
        }

        private boolean c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.f.e
        public void b() {
            CharSequence text;
            CharSequence o10;
            super.b();
            TextView textView = (TextView) this.f26040a.get();
            if (c(textView, (InputFilter) this.f26041b.get()) && textView.isAttachedToWindow() && text != (o10 = androidx.emoji2.text.f.b().o((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(o10);
                int selectionEnd = Selection.getSelectionEnd(o10);
                textView.setText(o10);
                if (o10 instanceof Spannable) {
                    d.b((Spannable) o10, selectionStart, selectionEnd);
                }
            }
        }
    }

    d(TextView textView) {
        this.f26038a = textView;
    }

    private f.e a() {
        if (this.f26039b == null) {
            this.f26039b = new a(this.f26038a, this);
        }
        return this.f26039b;
    }

    static void b(Spannable spannable, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0) {
            Selection.setSelection(spannable, i10, i11);
        } else if (i10 >= 0) {
            Selection.setSelection(spannable, i10);
        } else if (i11 >= 0) {
            Selection.setSelection(spannable, i11);
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        if (this.f26038a.isInEditMode()) {
            return charSequence;
        }
        int d10 = androidx.emoji2.text.f.b().d();
        if (d10 != 0) {
            if (d10 == 1) {
                if ((i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == this.f26038a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i10 != 0 || i11 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return androidx.emoji2.text.f.b().p(charSequence, 0, charSequence.length());
            }
            if (d10 != 3) {
                return charSequence;
            }
        }
        androidx.emoji2.text.f.b().s(a());
        return charSequence;
    }
}
