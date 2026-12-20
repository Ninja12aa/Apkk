package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes.dex */
class o {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f1913a;

    /* renamed from: b, reason: collision with root package name */
    private final d0.f f1914b;

    o(TextView textView) {
        this.f1913a = textView;
        this.f1914b = new d0.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f1914b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f1914b.b();
    }

    void c(AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = this.f1913a.getContext().obtainStyledAttributes(attributeSet, f.j.f27643i0, i10, 0);
        try {
            boolean z10 = obtainStyledAttributes.hasValue(f.j.f27713w0) ? obtainStyledAttributes.getBoolean(f.j.f27713w0, true) : true;
            obtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z10) {
        this.f1914b.c(z10);
    }

    void e(boolean z10) {
        this.f1914b.d(z10);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f1914b.e(transformationMethod);
    }
}
