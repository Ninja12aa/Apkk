package J0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import n.AbstractC1609m;

/* loaded from: classes.dex */
public final class i implements TextWatcher {

    /* renamed from: S, reason: collision with root package name */
    public final AbstractC1609m f2152S;

    /* renamed from: T, reason: collision with root package name */
    public h f2153T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f2154U = true;

    public i(AbstractC1609m abstractC1609m) {
        this.f2152S = abstractC1609m;
    }

    public static void a(EditText editText, int i5) {
        int length;
        if (i5 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            H0.i a3 = H0.i.a();
            if (editableText == null) {
                length = 0;
            } else {
                a3.getClass();
                length = editableText.length();
            }
            a3.e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        AbstractC1609m abstractC1609m = this.f2152S;
        if (abstractC1609m.isInEditMode() || !this.f2154U || H0.i.f1776k == null || i6 > i7 || !(charSequence instanceof Spannable)) {
            return;
        }
        int b2 = H0.i.a().b();
        if (b2 != 0) {
            if (b2 == 1) {
                H0.i.a().e((Spannable) charSequence, i5, i7 + i5);
                return;
            } else if (b2 != 3) {
                return;
            }
        }
        H0.i a3 = H0.i.a();
        if (this.f2153T == null) {
            this.f2153T = new h(abstractC1609m);
        }
        a3.f(this.f2153T);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
    }
}
