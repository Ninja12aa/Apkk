package q;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import j.AbstractC0847a;
import w0.AbstractC1404c;

/* renamed from: q.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1143w {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f15396a;

    /* renamed from: b, reason: collision with root package name */
    public final Y6.f f15397b;

    public C1143w(TextView textView) {
        this.f15396a = textView;
        this.f15397b = new Y6.f(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((AbstractC1404c) this.f15397b.f8065b).m(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i9) {
        TypedArray obtainStyledAttributes = this.f15396a.getContext().obtainStyledAttributes(attributeSet, AbstractC0847a.f13284i, i9, 0);
        try {
            boolean z8 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            d(z8);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z8) {
        ((AbstractC1404c) this.f15397b.f8065b).t(z8);
    }

    public final void d(boolean z8) {
        ((AbstractC1404c) this.f15397b.f8065b).u(z8);
    }
}
