package S1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class x extends AnimatorListenerAdapter implements l {

    /* renamed from: a, reason: collision with root package name */
    public final View f6280a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6281b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f6282c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6284e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6285f = false;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6283d = true;

    public x(View view, int i9) {
        this.f6280a = view;
        this.f6281b = i9;
        this.f6282c = (ViewGroup) view.getParent();
        f(true);
    }

    @Override // S1.l
    public final void b() {
        f(false);
    }

    @Override // S1.l
    public final void c(m mVar) {
        if (!this.f6285f) {
            t.f6270a.t(this.f6280a, this.f6281b);
            ViewGroup viewGroup = this.f6282c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
        mVar.v(this);
    }

    @Override // S1.l
    public final void d() {
        f(true);
    }

    public final void f(boolean z8) {
        ViewGroup viewGroup;
        if (!this.f6283d || this.f6284e == z8 || (viewGroup = this.f6282c) == null) {
            return;
        }
        this.f6284e = z8;
        AbstractC1198l.A(viewGroup, z8);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f6285f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f6285f) {
            t.f6270a.t(this.f6280a, this.f6281b);
            ViewGroup viewGroup = this.f6282c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (this.f6285f) {
            return;
        }
        t.f6270a.t(this.f6280a, this.f6281b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (this.f6285f) {
            return;
        }
        t.f6270a.t(this.f6280a, 0);
    }

    @Override // S1.l
    public final void e() {
    }

    @Override // S1.l
    public final void a(m mVar) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
