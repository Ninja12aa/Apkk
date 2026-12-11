package J0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* loaded from: classes.dex */
public final class j implements TransformationMethod {

    /* renamed from: a, reason: collision with root package name */
    public final TransformationMethod f2155a;

    public j(TransformationMethod transformationMethod) {
        this.f2155a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f2155a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || H0.i.a().b() != 1) {
            return charSequence;
        }
        H0.i a3 = H0.i.a();
        a3.getClass();
        return a3.e(charSequence, 0, charSequence.length());
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z2, int i5, Rect rect) {
        TransformationMethod transformationMethod = this.f2155a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z2, i5, rect);
        }
    }
}
