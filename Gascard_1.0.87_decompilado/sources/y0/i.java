package y0;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import w0.C1863i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements TransformationMethod {

    /* renamed from: H, reason: collision with root package name */
    public final TransformationMethod f14114H;

    public i(TransformationMethod transformationMethod) {
        this.f14114H = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f14114H;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence != null && C1863i.a().b() == 1) {
            C1863i a6 = C1863i.a();
            a6.getClass();
            return a6.e(charSequence, 0, charSequence.length());
        }
        return charSequence;
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z3, int i6, Rect rect) {
        TransformationMethod transformationMethod = this.f14114H;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z3, i6, rect);
        }
    }
}
