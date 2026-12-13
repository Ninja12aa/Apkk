package U;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* loaded from: classes.dex */
public final class S implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f6635a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f6636b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q0 f6637c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f6638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f6639e;

    public S(Y y8, q0 q0Var, q0 q0Var2, int i9, View view) {
        this.f6635a = y8;
        this.f6636b = q0Var;
        this.f6637c = q0Var2;
        this.f6638d = i9;
        this.f6639e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f9;
        int i9;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        Y y8 = this.f6635a;
        y8.f6655a.d(animatedFraction);
        float b9 = y8.f6655a.b();
        PathInterpolator pathInterpolator = U.f6642e;
        int i10 = Build.VERSION.SDK_INT;
        q0 q0Var = this.f6636b;
        e0 d0Var = i10 >= 34 ? new d0(q0Var) : i10 >= 31 ? new c0(q0Var) : i10 >= 30 ? new b0(q0Var) : i10 >= 29 ? new a0(q0Var) : new Z(q0Var);
        int i11 = 1;
        while (i11 <= 512) {
            int i12 = this.f6638d & i11;
            m0 m0Var = q0Var.f6712a;
            if (i12 == 0) {
                d0Var.c(i11, m0Var.f(i11));
                f9 = b9;
                i9 = 1;
            } else {
                L.c f10 = m0Var.f(i11);
                L.c f11 = this.f6637c.f6712a.f(i11);
                float f12 = 1.0f - b9;
                f9 = b9;
                i9 = 1;
                d0Var.c(i11, q0.e(f10, (int) (((f10.f4120a - f11.f4120a) * f12) + 0.5d), (int) (((f10.f4121b - f11.f4121b) * f12) + 0.5d), (int) (((f10.f4122c - f11.f4122c) * f12) + 0.5d), (int) (((f10.f4123d - f11.f4123d) * f12) + 0.5d)));
            }
            i11 <<= i9;
            b9 = f9;
        }
        U.g(this.f6639e, d0Var.b(), Collections.singletonList(y8));
    }
}
