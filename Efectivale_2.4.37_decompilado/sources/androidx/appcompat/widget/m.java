package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class m {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f1574a;

    /* renamed from: b, reason: collision with root package name */
    private final t.f f1575b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(TextView textView) {
        this.f1574a = textView;
        this.f1575b = new t.f(textView, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f1575b.a(inputFilterArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(AttributeSet attributeSet, int i6) {
        TypedArray obtainStyledAttributes = this.f1574a.getContext().obtainStyledAttributes(attributeSet, c.j.f5591g0, i6, 0);
        try {
            int i7 = c.j.f5661u0;
            boolean z6 = true;
            if (obtainStyledAttributes.hasValue(i7)) {
                z6 = obtainStyledAttributes.getBoolean(i7, true);
            }
            obtainStyledAttributes.recycle();
            d(z6);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(boolean z6) {
        this.f1575b.b(z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(boolean z6) {
        this.f1575b.c(z6);
    }
}
