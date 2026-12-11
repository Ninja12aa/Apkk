package e1;

import X2.AbstractC0251g4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: e1.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1285E extends AnimatorListenerAdapter implements r {

    /* renamed from: a, reason: collision with root package name */
    public final View f8533a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8534b;

    /* renamed from: c, reason: collision with root package name */
    public final ViewGroup f8535c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8537e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8538f = false;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8536d = true;

    public C1285E(View view, int i5) {
        this.f8533a = view;
        this.f8534b = i5;
        this.f8535c = (ViewGroup) view.getParent();
        f(true);
    }

    @Override // e1.r
    public final void a() {
        f(false);
    }

    @Override // e1.r
    public final void b() {
        f(true);
    }

    @Override // e1.r
    public final void e(s sVar) {
        if (!this.f8538f) {
            AbstractC1281A.f8523a.c(this.f8533a, this.f8534b);
            ViewGroup viewGroup = this.f8535c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
        sVar.z(this);
    }

    public final void f(boolean z2) {
        ViewGroup viewGroup;
        if (!this.f8536d || this.f8537e == z2 || (viewGroup = this.f8535c) == null) {
            return;
        }
        this.f8537e = z2;
        AbstractC0251g4.a(viewGroup, z2);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f8538f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (!this.f8538f) {
            AbstractC1281A.f8523a.c(this.f8533a, this.f8534b);
            ViewGroup viewGroup = this.f8535c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) {
        if (this.f8538f) {
            return;
        }
        AbstractC1281A.f8523a.c(this.f8533a, this.f8534b);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) {
        if (this.f8538f) {
            return;
        }
        AbstractC1281A.f8523a.c(this.f8533a, 0);
    }

    @Override // e1.r
    public final void c() {
    }

    @Override // e1.r
    public final void d(s sVar) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
