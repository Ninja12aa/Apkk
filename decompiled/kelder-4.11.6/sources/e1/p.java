package e1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;

/* loaded from: classes.dex */
public final class p extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8575a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8576b;

    public /* synthetic */ p(int i5, Object obj) {
        this.f8575a = i5;
        this.f8576b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f8575a) {
            case 1:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f8576b;
                actionBarOverlayLayout.f5396o0 = null;
                actionBarOverlayLayout.f5386d0 = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f8575a) {
            case 0:
                ((s) this.f8576b).q();
                animator.removeListener(this);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f8576b;
                actionBarOverlayLayout.f5396o0 = null;
                actionBarOverlayLayout.f5386d0 = false;
                break;
        }
    }
}
