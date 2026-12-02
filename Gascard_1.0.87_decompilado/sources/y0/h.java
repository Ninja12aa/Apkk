package y0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import n.AbstractC1433n;
import n.q0;
import w0.C1863i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements TextWatcher {

    /* renamed from: H, reason: collision with root package name */
    public final AbstractC1433n f14111H;

    /* renamed from: L, reason: collision with root package name */
    public q0 f14112L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f14113M = true;

    public h(AbstractC1433n abstractC1433n) {
        this.f14111H = abstractC1433n;
    }

    public static void a(EditText editText, int i6) {
        int length;
        if (i6 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C1863i a6 = C1863i.a();
            if (editableText == null) {
                length = 0;
            } else {
                a6.getClass();
                length = editableText.length();
            }
            a6.e(editableText, 0, length);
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
    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        AbstractC1433n abstractC1433n = this.f14111H;
        if (!abstractC1433n.isInEditMode() && this.f14113M && C1863i.f13881k != null && i7 <= i8 && (charSequence instanceof Spannable)) {
            int b6 = C1863i.a().b();
            if (b6 != 0) {
                if (b6 != 1) {
                    if (b6 != 3) {
                        return;
                    }
                } else {
                    C1863i.a().e((Spannable) charSequence, i6, i8 + i6);
                    return;
                }
            }
            C1863i a6 = C1863i.a();
            if (this.f14112L == null) {
                this.f14112L = new q0(abstractC1433n);
            }
            a6.f(this.f14112L);
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }
}
