package B0;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import n0.ViewTreeObserverOnPreDrawListenerC1462i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I extends AnimationSet implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final ViewGroup f409H;

    /* renamed from: L, reason: collision with root package name */
    public final View f410L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f411M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f412Q;

    /* renamed from: X, reason: collision with root package name */
    public boolean f413X;

    public I(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f413X = true;
        this.f409H = viewGroup;
        this.f410L = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f413X = true;
        if (this.f411M) {
            return !this.f412Q;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f411M = true;
            ViewTreeObserverOnPreDrawListenerC1462i.a(this.f409H, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3 = this.f411M;
        ViewGroup viewGroup = this.f409H;
        if (!z3 && this.f413X) {
            this.f413X = false;
            viewGroup.post(this);
        } else {
            viewGroup.endViewTransition(this.f410L);
            this.f412Q = true;
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f2) {
        this.f413X = true;
        if (this.f411M) {
            return !this.f412Q;
        }
        if (!super.getTransformation(j, transformation, f2)) {
            this.f411M = true;
            ViewTreeObserverOnPreDrawListenerC1462i.a(this.f409H, this);
        }
        return true;
    }
}
