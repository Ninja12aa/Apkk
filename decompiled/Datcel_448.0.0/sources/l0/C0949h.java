package l0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: l0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0949h extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f13910a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f13911b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f13912c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f13913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0950i f13914e;

    public C0949h(ViewGroup viewGroup, View view, boolean z8, a0 a0Var, C0950i c0950i) {
        this.f13910a = viewGroup;
        this.f13911b = view;
        this.f13912c = z8;
        this.f13913d = a0Var;
        this.f13914e = c0950i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator anim) {
        kotlin.jvm.internal.k.f(anim, "anim");
        ViewGroup viewGroup = this.f13910a;
        View viewToAnimate = this.f13911b;
        viewGroup.endViewTransition(viewToAnimate);
        boolean z8 = this.f13912c;
        a0 a0Var = this.f13913d;
        if (z8 || a0Var.f13871a == 3) {
            int i9 = a0Var.f13871a;
            kotlin.jvm.internal.k.e(viewToAnimate, "viewToAnimate");
            h.e.a(i9, viewToAnimate, viewGroup);
        }
        C0950i c0950i = this.f13914e;
        ((a0) c0950i.f13915c.f10757a).c(c0950i);
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Animator from operation " + a0Var + " has ended.");
        }
    }
}
