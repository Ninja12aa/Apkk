package L0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: L0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0118e extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1799a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0120g f1800b;

    public C0118e(C0120g c0120g) {
        this.f1800b = c0120g;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f1799a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f1799a) {
            this.f1799a = false;
            return;
        }
        C0120g c0120g = this.f1800b;
        if (((Float) c0120g.f1823u.getAnimatedValue()).floatValue() == 0.0f) {
            c0120g.f1824v = 0;
            c0120g.e(0);
        } else {
            c0120g.f1824v = 2;
            c0120g.f1816n.invalidate();
        }
    }
}
