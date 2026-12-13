package l4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes.dex */
public final class c extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14042a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f14043b;

    public /* synthetic */ c(d dVar, int i9) {
        this.f14042a = i9;
        this.f14043b = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f14042a) {
            case 1:
                this.f14043b.f14098b.h(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f14042a) {
            case 0:
                this.f14043b.f14098b.h(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
