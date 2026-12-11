package H0;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class t implements TextWatcher, SpanWatcher {

    /* renamed from: S, reason: collision with root package name */
    public final Object f1813S;

    /* renamed from: T, reason: collision with root package name */
    public final AtomicInteger f1814T = new AtomicInteger(0);

    public t(Object obj) {
        this.f1813S = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f1813S).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        ((TextWatcher) this.f1813S).beforeTextChanged(charSequence, i5, i6, i7);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i5, int i6) {
        if (this.f1814T.get() <= 0 || !(obj instanceof w)) {
            ((SpanWatcher) this.f1813S).onSpanAdded(spannable, obj, i5, i6);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i5, int i6, int i7, int i8) {
        int i9;
        int i10;
        if (this.f1814T.get() <= 0 || !(obj instanceof w)) {
            if (Build.VERSION.SDK_INT < 28) {
                if (i5 > i6) {
                    i5 = 0;
                }
                if (i7 > i8) {
                    i9 = i5;
                    i10 = 0;
                    ((SpanWatcher) this.f1813S).onSpanChanged(spannable, obj, i9, i6, i10, i8);
                }
            }
            i9 = i5;
            i10 = i7;
            ((SpanWatcher) this.f1813S).onSpanChanged(spannable, obj, i9, i6, i10, i8);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i5, int i6) {
        if (this.f1814T.get() <= 0 || !(obj instanceof w)) {
            ((SpanWatcher) this.f1813S).onSpanRemoved(spannable, obj, i5, i6);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i5, int i6, int i7) {
        ((TextWatcher) this.f1813S).onTextChanged(charSequence, i5, i6, i7);
    }
}
