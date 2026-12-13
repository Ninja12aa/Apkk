package N1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: N1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0143d extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f4533a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f4534b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f4535c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4536d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f4537e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0147h f4538f;

    public C0143d(C0147h c0147h, X x8, int i9, View view, int i10, ViewPropertyAnimator viewPropertyAnimator) {
        this.f4538f = c0147h;
        this.f4533a = x8;
        this.f4534b = i9;
        this.f4535c = view;
        this.f4536d = i10;
        this.f4537e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i9 = this.f4534b;
        View view = this.f4535c;
        if (i9 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f4536d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f4537e.setListener(null);
        C0147h c0147h = this.f4538f;
        X x8 = this.f4533a;
        c0147h.c(x8);
        c0147h.f4589p.remove(x8);
        c0147h.i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f4538f.getClass();
    }
}
