package n;

import X2.A2;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import i.AbstractC1449a;

/* renamed from: n.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1612p {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f11198a;

    /* renamed from: b, reason: collision with root package name */
    public final J3.c f11199b;

    public C1612p(TextView textView) {
        this.f11198a = textView;
        this.f11199b = new J3.c(textView);
    }

    public final void a(AttributeSet attributeSet, int i5) {
        TypedArray obtainStyledAttributes = this.f11198a.getContext().obtainStyledAttributes(attributeSet, AbstractC1449a.f9964g, i5, 0);
        try {
            boolean z2 = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            ((A2) this.f11199b.f2167T).d(z2);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
