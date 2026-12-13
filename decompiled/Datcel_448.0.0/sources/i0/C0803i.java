package i0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import g0.C0736i;

/* renamed from: i0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0803i implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f12435a;

    /* renamed from: b, reason: collision with root package name */
    public C0802h f12436b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f12437c = true;

    public C0803i(EditText editText) {
        this.f12435a = editText;
    }

    public static void a(EditText editText, int i9) {
        int length;
        if (i9 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C0736i a2 = C0736i.a();
            if (editableText == null) {
                length = 0;
            } else {
                a2.getClass();
                length = editableText.length();
            }
            a2.e(editableText, 0, length);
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
    public final void onTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
        EditText editText = this.f12435a;
        if (editText.isInEditMode() || !this.f12437c || C0736i.f12053k == null || i10 > i11 || !(charSequence instanceof Spannable)) {
            return;
        }
        int b9 = C0736i.a().b();
        if (b9 != 0) {
            if (b9 == 1) {
                C0736i.a().e((Spannable) charSequence, i9, i11 + i9);
                return;
            } else if (b9 != 3) {
                return;
            }
        }
        C0736i a2 = C0736i.a();
        if (this.f12436b == null) {
            this.f12436b = new C0802h(editText);
        }
        a2.f(this.f12436b);
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i9, int i10, int i11) {
    }
}
