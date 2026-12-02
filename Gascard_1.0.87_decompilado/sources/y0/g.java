package y0;

import P2.AbstractC0510o;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import w0.C1863i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends AbstractC0510o {

    /* renamed from: a, reason: collision with root package name */
    public final C1918f f14110a;

    public g(TextView textView) {
        this.f14110a = new C1918f(textView);
    }

    @Override // P2.AbstractC0510o
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z3;
        if (C1863i.f13881k != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            return inputFilterArr;
        }
        return this.f14110a.a(inputFilterArr);
    }

    @Override // P2.AbstractC0510o
    public final boolean b() {
        return this.f14110a.f14109c;
    }

    @Override // P2.AbstractC0510o
    public final void c(boolean z3) {
        boolean z4;
        if (C1863i.f13881k != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4) {
            return;
        }
        this.f14110a.c(z3);
    }

    @Override // P2.AbstractC0510o
    public final void d(boolean z3) {
        boolean z4;
        C1918f c1918f = this.f14110a;
        if (C1863i.f13881k != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4) {
            c1918f.f14109c = z3;
        } else {
            c1918f.d(z3);
        }
    }

    @Override // P2.AbstractC0510o
    public final TransformationMethod e(TransformationMethod transformationMethod) {
        boolean z3;
        if (C1863i.f13881k != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            return transformationMethod;
        }
        return this.f14110a.e(transformationMethod);
    }
}
