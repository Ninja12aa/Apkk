package L0;

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: L0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0119f implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0120g f1801a;

    public C0119f(C0120g c0120g) {
        this.f1801a = c0120g;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C0120g c0120g = this.f1801a;
        c0120g.f1805b.setAlpha(floatValue);
        c0120g.f1806c.setAlpha(floatValue);
        c0120g.f1816n.invalidate();
    }
}
