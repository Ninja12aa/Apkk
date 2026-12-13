package i0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import g0.C0736i;

/* renamed from: i0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0804j implements TransformationMethod {

    /* renamed from: a, reason: collision with root package name */
    public final TransformationMethod f12438a;

    public C0804j(TransformationMethod transformationMethod) {
        this.f12438a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f12438a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || C0736i.a().b() != 1) {
            return charSequence;
        }
        C0736i a2 = C0736i.a();
        a2.getClass();
        return a2.e(charSequence, 0, charSequence.length());
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z8, int i9, Rect rect) {
        TransformationMethod transformationMethod = this.f12438a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z8, i9, rect);
        }
    }
}
