package W0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiInputFilter.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f8728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f8729b;

    /* JADX INFO: compiled from: EmojiInputFilter.java */
    public static class a extends androidx.emoji2.text.d.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f8730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WeakReference f8731b;

        public a(TextView textView, d dVar) {
            this.f8730a = new WeakReference(textView);
            this.f8731b = new WeakReference(dVar);
        }

        @Override // androidx.emoji2.text.d.f
        public final void b() {
            InputFilter[] filters;
            int length;
            TextView textView = (TextView) this.f8730a.get();
            InputFilter inputFilter = (InputFilter) this.f8731b.get();
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    if (textView.isAttachedToWindow()) {
                        CharSequence text = textView.getText();
                        androidx.emoji2.text.d dVarA = androidx.emoji2.text.d.a();
                        if (text == null) {
                            length = 0;
                        } else {
                            dVarA.getClass();
                            length = text.length();
                        }
                        CharSequence charSequenceF = dVarA.f(text, 0, length);
                        if (text == charSequenceF) {
                            return;
                        }
                        int selectionStart = Selection.getSelectionStart(charSequenceF);
                        int selectionEnd = Selection.getSelectionEnd(charSequenceF);
                        textView.setText(charSequenceF);
                        if (charSequenceF instanceof Spannable) {
                            Spannable spannable = (Spannable) charSequenceF;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else if (selectionStart >= 0) {
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            } else {
                                if (selectionEnd >= 0) {
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public d(@NonNull TextView textView) {
        this.f8728a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        TextView textView = this.f8728a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int iB = androidx.emoji2.text.d.a().b();
        if (iB != 0) {
            if (iB == 1) {
                if ((i13 == 0 && i12 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i10 != 0 || i11 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i10, i11);
                }
                return androidx.emoji2.text.d.a().f(charSequence, 0, charSequence.length());
            }
            if (iB != 3) {
                return charSequence;
            }
        }
        androidx.emoji2.text.d dVarA = androidx.emoji2.text.d.a();
        if (this.f8729b == null) {
            this.f8729b = new a(textView, this);
        }
        dVarA.g(this.f8729b);
        return charSequence;
    }
}
