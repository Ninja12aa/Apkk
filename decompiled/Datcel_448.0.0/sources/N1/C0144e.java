package N1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: N1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0144e extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4543a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0145f f4544b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f4545c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f4546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0147h f4547e;

    public /* synthetic */ C0144e(C0147h c0147h, C0145f c0145f, ViewPropertyAnimator viewPropertyAnimator, View view, int i9) {
        this.f4543a = i9;
        this.f4547e = c0147h;
        this.f4544b = c0145f;
        this.f4545c = viewPropertyAnimator;
        this.f4546d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f4543a) {
            case 0:
                this.f4545c.setListener(null);
                View view = this.f4546d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                C0145f c0145f = this.f4544b;
                X x8 = c0145f.f4558a;
                C0147h c0147h = this.f4547e;
                c0147h.c(x8);
                c0147h.f4591r.remove(c0145f.f4558a);
                c0147h.i();
                break;
            default:
                this.f4545c.setListener(null);
                View view2 = this.f4546d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                C0145f c0145f2 = this.f4544b;
                X x9 = c0145f2.f4559b;
                C0147h c0147h2 = this.f4547e;
                c0147h2.c(x9);
                c0147h2.f4591r.remove(c0145f2.f4559b);
                c0147h2.i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f4543a) {
            case 0:
                X x8 = this.f4544b.f4558a;
                this.f4547e.getClass();
                break;
            default:
                X x9 = this.f4544b.f4559b;
                this.f4547e.getClass();
                break;
        }
    }
}
