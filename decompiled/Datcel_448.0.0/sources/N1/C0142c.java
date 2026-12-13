package N1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: N1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0142c extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4527a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f4528b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f4529c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f4530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0147h f4531e;

    public C0142c(C0147h c0147h, X x8, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f4531e = c0147h;
        this.f4528b = x8;
        this.f4530d = viewPropertyAnimator;
        this.f4529c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f4527a) {
            case 1:
                this.f4529c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f4527a) {
            case 0:
                this.f4530d.setListener(null);
                this.f4529c.setAlpha(1.0f);
                C0147h c0147h = this.f4531e;
                X x8 = this.f4528b;
                c0147h.c(x8);
                c0147h.f4590q.remove(x8);
                c0147h.i();
                break;
            default:
                this.f4530d.setListener(null);
                C0147h c0147h2 = this.f4531e;
                X x9 = this.f4528b;
                c0147h2.c(x9);
                c0147h2.f4588o.remove(x9);
                c0147h2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f4527a) {
            case 0:
                this.f4531e.getClass();
                break;
            default:
                this.f4531e.getClass();
                break;
        }
    }

    public C0142c(C0147h c0147h, X x8, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f4531e = c0147h;
        this.f4528b = x8;
        this.f4529c = view;
        this.f4530d = viewPropertyAnimator;
    }
}
