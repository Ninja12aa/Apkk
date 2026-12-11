package a1;

import android.animation.ValueAnimator;

/* renamed from: a1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0606e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0607f f5171a;

    public C0606e(C0607f c0607f) {
        this.f5171a = c0607f;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C0607f c0607f = this.f5171a;
        c0607f.f5175b.setAlpha(floatValue);
        c0607f.f5176c.setAlpha(floatValue);
        c0607f.f5186n.invalidate();
    }
}
