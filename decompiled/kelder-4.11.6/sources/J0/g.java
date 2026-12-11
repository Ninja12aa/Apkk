package J0;

import X2.A2;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class g extends A2 {

    /* renamed from: a, reason: collision with root package name */
    public final f f2149a;

    public g(TextView textView) {
        this.f2149a = new f(textView);
    }

    @Override // X2.A2
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(H0.i.f1776k != null) ? inputFilterArr : this.f2149a.a(inputFilterArr);
    }

    @Override // X2.A2
    public final boolean b() {
        return this.f2149a.f2148c;
    }

    @Override // X2.A2
    public final void c(boolean z2) {
        if (H0.i.f1776k != null) {
            this.f2149a.c(z2);
        }
    }

    @Override // X2.A2
    public final void d(boolean z2) {
        boolean z6 = H0.i.f1776k != null;
        f fVar = this.f2149a;
        if (z6) {
            fVar.d(z2);
        } else {
            fVar.f2148c = z2;
        }
    }

    @Override // X2.A2
    public final TransformationMethod e(TransformationMethod transformationMethod) {
        return !(H0.i.f1776k != null) ? transformationMethod : this.f2149a.e(transformationMethod);
    }
}
