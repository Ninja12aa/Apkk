package d0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.f;
import com.google.android.gms.common.api.Api;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class g implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    private final EditText f26049a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f26050b;

    /* renamed from: c, reason: collision with root package name */
    private f.e f26051c;

    /* renamed from: d, reason: collision with root package name */
    private int f26052d = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* renamed from: e, reason: collision with root package name */
    private int f26053e = 0;

    /* renamed from: f, reason: collision with root package name */
    private boolean f26054f = true;

    private static class a extends f.e {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f26055a;

        a(EditText editText) {
            this.f26055a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.f.e
        public void b() {
            super.b();
            g.c((EditText) this.f26055a.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f26049a = editText;
        this.f26050b = z10;
    }

    private f.e a() {
        if (this.f26051c == null) {
            this.f26051c = new a(this.f26049a);
        }
        return this.f26051c;
    }

    static void c(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.f.b().o(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean e() {
        return (this.f26054f && (this.f26050b || androidx.emoji2.text.f.h())) ? false : true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    public boolean b() {
        return this.f26054f;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    public void d(boolean z10) {
        if (this.f26054f != z10) {
            if (this.f26051c != null) {
                androidx.emoji2.text.f.b().t(this.f26051c);
            }
            this.f26054f = z10;
            if (z10) {
                c(this.f26049a, androidx.emoji2.text.f.b().d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f26049a.isInEditMode() || e() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int d10 = androidx.emoji2.text.f.b().d();
        if (d10 != 0) {
            if (d10 == 1) {
                androidx.emoji2.text.f.b().r((Spannable) charSequence, i10, i10 + i12, this.f26052d, this.f26053e);
                return;
            } else if (d10 != 3) {
                return;
            }
        }
        androidx.emoji2.text.f.b().s(a());
    }
}
