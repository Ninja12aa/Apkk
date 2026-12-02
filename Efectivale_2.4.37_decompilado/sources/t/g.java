package t;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class g implements TextWatcher {

    /* renamed from: b, reason: collision with root package name */
    private final EditText f14635b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14636e;

    /* renamed from: f, reason: collision with root package name */
    private EmojiCompat.d f14637f;

    /* renamed from: g, reason: collision with root package name */
    private int f14638g = Integer.MAX_VALUE;

    /* renamed from: h, reason: collision with root package name */
    private int f14639h = 0;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14640i = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends EmojiCompat.d {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f14641a;

        a(EditText editText) {
            this.f14641a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.d
        public void b() {
            super.b();
            g.b((EditText) this.f14641a.get(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(EditText editText, boolean z6) {
        this.f14635b = editText;
        this.f14636e = z6;
    }

    private EmojiCompat.d a() {
        if (this.f14637f == null) {
            this.f14637f = new a(this.f14635b);
        }
        return this.f14637f;
    }

    static void b(EditText editText, int i6) {
        if (i6 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            EmojiCompat.b().o(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.f14640i) {
            if (this.f14636e || EmojiCompat.h()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void c(boolean z6) {
        if (this.f14640i != z6) {
            if (this.f14637f != null) {
                EmojiCompat.b().t(this.f14637f);
            }
            this.f14640i = z6;
            if (z6) {
                b(this.f14635b, EmojiCompat.b().d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        if (!this.f14635b.isInEditMode() && !d() && i7 <= i8 && (charSequence instanceof Spannable)) {
            int d6 = EmojiCompat.b().d();
            if (d6 != 0) {
                if (d6 != 1) {
                    if (d6 != 3) {
                        return;
                    }
                } else {
                    EmojiCompat.b().r((Spannable) charSequence, i6, i6 + i8, this.f14638g, this.f14639h);
                    return;
                }
            }
            EmojiCompat.b().s(a());
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
    }
}
