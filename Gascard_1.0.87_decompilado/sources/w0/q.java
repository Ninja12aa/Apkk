package w0;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q implements TextWatcher, SpanWatcher {

    /* renamed from: H, reason: collision with root package name */
    public final Object f13908H;

    /* renamed from: L, reason: collision with root package name */
    public final AtomicInteger f13909L = new AtomicInteger(0);

    public q(Object obj) {
        this.f13908H = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f13908H).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        ((TextWatcher) this.f13908H).beforeTextChanged(charSequence, i6, i7, i8);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i6, int i7) {
        if (this.f13909L.get() > 0 && (obj instanceof t)) {
            return;
        }
        ((SpanWatcher) this.f13908H).onSpanAdded(spannable, obj, i6, i7);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        if (this.f13909L.get() > 0 && (obj instanceof t)) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28) {
            if (i6 > i7) {
                i6 = 0;
            }
            if (i8 > i9) {
                i10 = i6;
                i11 = 0;
                ((SpanWatcher) this.f13908H).onSpanChanged(spannable, obj, i10, i7, i11, i9);
            }
        }
        i10 = i6;
        i11 = i8;
        ((SpanWatcher) this.f13908H).onSpanChanged(spannable, obj, i10, i7, i11, i9);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i6, int i7) {
        if (this.f13909L.get() > 0 && (obj instanceof t)) {
            return;
        }
        ((SpanWatcher) this.f13908H).onSpanRemoved(spannable, obj, i6, i7);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        ((TextWatcher) this.f13908H).onTextChanged(charSequence, i6, i7, i8);
    }
}
