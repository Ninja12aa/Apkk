package y0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import w0.AbstractC1861g;
import w0.C1863i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1915c extends AbstractC1861g {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f14101a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f14102b;

    public C1915c(TextView textView, C1916d c1916d) {
        this.f14101a = new WeakReference(textView);
        this.f14102b = new WeakReference(c1916d);
    }

    @Override // w0.AbstractC1861g
    public final void b() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f14101a.get();
        InputFilter inputFilter = (InputFilter) this.f14102b.get();
        if (inputFilter != null && textView != null && (filters = textView.getFilters()) != null) {
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    if (textView.isAttachedToWindow()) {
                        CharSequence text = textView.getText();
                        C1863i a6 = C1863i.a();
                        if (text == null) {
                            length = 0;
                        } else {
                            a6.getClass();
                            length = text.length();
                        }
                        CharSequence e5 = a6.e(text, 0, length);
                        if (text != e5) {
                            int selectionStart = Selection.getSelectionStart(e5);
                            int selectionEnd = Selection.getSelectionEnd(e5);
                            textView.setText(e5);
                            if (e5 instanceof Spannable) {
                                Spannable spannable = (Spannable) e5;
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
                    return;
                }
            }
        }
    }
}
