package i0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import g0.AbstractC0734g;
import g0.C0736i;
import java.lang.ref.WeakReference;

/* renamed from: i0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0797c extends AbstractC0734g {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f12423a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f12424b;

    public C0797c(TextView textView, C0798d c0798d) {
        this.f12423a = new WeakReference(textView);
        this.f12424b = new WeakReference(c0798d);
    }

    @Override // g0.AbstractC0734g
    public final void b() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f12423a.get();
        InputFilter inputFilter = (InputFilter) this.f12424b.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    C0736i a2 = C0736i.a();
                    if (text == null) {
                        length = 0;
                    } else {
                        a2.getClass();
                        length = text.length();
                    }
                    CharSequence e9 = a2.e(text, 0, length);
                    if (text == e9) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(e9);
                    int selectionEnd = Selection.getSelectionEnd(e9);
                    textView.setText(e9);
                    if (e9 instanceof Spannable) {
                        Spannable spannable = (Spannable) e9;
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
