package W0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: EmojiTextWatcher.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f8739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f8741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8742d = true;

    /* JADX INFO: compiled from: EmojiTextWatcher.java */
    public static class a extends androidx.emoji2.text.d.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference f8743a;

        public a(EditText editText) {
            this.f8743a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.d.f
        public final void b() {
            g.a((EditText) this.f8743a.get(), 1);
        }
    }

    public g(EditText editText, boolean z10) {
        this.f8739a = editText;
        this.f8740b = z10;
    }

    public static void a(EditText editText, int i10) {
        int length;
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.d dVarA = androidx.emoji2.text.d.a();
            if (editableText == null) {
                length = 0;
            } else {
                dVarA.getClass();
                length = editableText.length();
            }
            dVarA.f(editableText, 0, length);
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
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        EditText editText = this.f8739a;
        if (editText.isInEditMode() || !this.f8742d) {
            return;
        }
        if ((this.f8740b || androidx.emoji2.text.d.f14845k != null) && i11 <= i12 && (charSequence instanceof Spannable)) {
            int iB = androidx.emoji2.text.d.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    androidx.emoji2.text.d.a().f((Spannable) charSequence, i10, i12 + i10);
                    return;
                } else if (iB != 3) {
                    return;
                }
            }
            androidx.emoji2.text.d dVarA = androidx.emoji2.text.d.a();
            if (this.f8741c == null) {
                this.f8741c = new a(editText);
            }
            dVarA.g(this.f8741c);
        }
    }
}
