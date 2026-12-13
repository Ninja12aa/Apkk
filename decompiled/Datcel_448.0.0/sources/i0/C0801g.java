package i0;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import g0.C0736i;
import w0.AbstractC1404c;

/* renamed from: i0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0801g extends AbstractC1404c {

    /* renamed from: b, reason: collision with root package name */
    public final C0800f f12432b;

    public C0801g(TextView textView) {
        this.f12432b = new C0800f(textView);
    }

    @Override // w0.AbstractC1404c
    public final InputFilter[] m(InputFilter[] inputFilterArr) {
        return !(C0736i.f12053k != null) ? inputFilterArr : this.f12432b.m(inputFilterArr);
    }

    @Override // w0.AbstractC1404c
    public final boolean p() {
        return this.f12432b.f12431d;
    }

    @Override // w0.AbstractC1404c
    public final void t(boolean z8) {
        if (C0736i.f12053k != null) {
            this.f12432b.t(z8);
        }
    }

    @Override // w0.AbstractC1404c
    public final void u(boolean z8) {
        boolean z9 = C0736i.f12053k != null;
        C0800f c0800f = this.f12432b;
        if (z9) {
            c0800f.u(z8);
        } else {
            c0800f.f12431d = z8;
        }
    }

    @Override // w0.AbstractC1404c
    public final TransformationMethod x(TransformationMethod transformationMethod) {
        return !(C0736i.f12053k != null) ? transformationMethod : this.f12432b.x(transformationMethod);
    }
}
