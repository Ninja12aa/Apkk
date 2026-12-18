package t;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class g implements TextWatcher {

    /* renamed from: b, reason: collision with root package name */
    private final EditText f14633b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f14634e;

    /* renamed from: f, reason: collision with root package name */
    private EmojiCompat.d f14635f;

    /* renamed from: g, reason: collision with root package name */
    private int f14636g = Integer.MAX_VALUE;

    /* renamed from: h, reason: collision with root package name */
    private int f14637h = 0;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14638i = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a extends EmojiCompat.d {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f14639a;

        a(EditText editText) {
            this.f14639a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.EmojiCompat.d
        public void b() {
            super.b();
            g.b((EditText) this.f14639a.get(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(EditText editText, boolean z6) {
        this.f14633b = editText;
        this.f14634e = z6;
    }

    private EmojiCompat.d a() {
        if (this.f14635f == null) {
            this.f14635f = new a(this.f14633b);
        }
        return this.f14635f;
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
        if (this.f14638i) {
            if (this.f14634e || EmojiCompat.h()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void c(boolean z6) {
        if (this.f14638i != z6) {
            if (this.f14635f != null) {
                EmojiCompat.b().t(this.f14635f);
            }
            this.f14638i = z6;
            if (z6) {
                b(this.f14633b, EmojiCompat.b().d());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        if (!this.f14633b.isInEditMode() && !d() && i7 <= i8 && (charSequence instanceof Spannable)) {
            int d6 = EmojiCompat.b().d();
            if (d6 != 0) {
                if (d6 != 1) {
                    if (d6 != 3) {
                        return;
                    }
                } else {
                    EmojiCompat.b().r((Spannable) charSequence, i6, i6 + i8, this.f14636g, this.f14637h);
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
