package t;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class d implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f14622a;

    /* renamed from: b, reason: collision with root package name */
    private EmojiCompat.d f14623b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a extends EmojiCompat.d {

        /* renamed from: a, reason: collision with root package name */
        private final Reference f14624a;

        /* renamed from: b, reason: collision with root package name */
        private final Reference f14625b;

        a(TextView textView, d dVar) {
            this.f14624a = new WeakReference(textView);
            this.f14625b = new WeakReference(dVar);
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

        @Override // androidx.emoji2.text.EmojiCompat.d
        public void b() {
            CharSequence text;
            CharSequence o6;
            super.b();
            TextView textView = (TextView) this.f14624a.get();
            if (c(textView, (InputFilter) this.f14625b.get()) && textView.isAttachedToWindow() && text != (o6 = EmojiCompat.b().o((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(o6);
                int selectionEnd = Selection.getSelectionEnd(o6);
                textView.setText(o6);
                if (o6 instanceof Spannable) {
                    d.b((Spannable) o6, selectionStart, selectionEnd);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(TextView textView) {
        this.f14622a = textView;
    }

    private EmojiCompat.d a() {
        if (this.f14623b == null) {
            this.f14623b = new a(this.f14622a, this);
        }
        return this.f14623b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Spannable spannable, int i6, int i7) {
        if (i6 >= 0 && i7 >= 0) {
            Selection.setSelection(spannable, i6, i7);
        } else if (i6 >= 0) {
            Selection.setSelection(spannable, i6);
        } else if (i7 >= 0) {
            Selection.setSelection(spannable, i7);
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i6, int i7, Spanned spanned, int i8, int i9) {
        if (!this.f14622a.isInEditMode()) {
            int d6 = EmojiCompat.b().d();
            if (d6 != 0) {
                if (d6 != 1) {
                    if (d6 != 3) {
                        return charSequence;
                    }
                } else {
                    if (i9 == 0 && i8 == 0 && spanned.length() == 0 && charSequence == this.f14622a.getText()) {
                        return charSequence;
                    }
                    if (charSequence != null) {
                        if (i6 != 0 || i7 != charSequence.length()) {
                            charSequence = charSequence.subSequence(i6, i7);
                        }
                        return EmojiCompat.b().p(charSequence, 0, charSequence.length());
                    }
                    return charSequence;
                }
            }
            EmojiCompat.b().s(a());
            return charSequence;
        }
        return charSequence;
    }
}
