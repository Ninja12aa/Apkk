package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: androidx.fragment.app.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0655g extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f5943a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f5944b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5945c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F0 f5946d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0657h f5947e;

    public C0655g(ViewGroup viewGroup, View view, boolean z2, F0 f02, C0657h c0657h) {
        this.f5943a = viewGroup;
        this.f5944b = view;
        this.f5945c = z2;
        this.f5946d = f02;
        this.f5947e = c0657h;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator anim) {
        kotlin.jvm.internal.l.f(anim, "anim");
        ViewGroup viewGroup = this.f5943a;
        View viewToAnimate = this.f5944b;
        viewGroup.endViewTransition(viewToAnimate);
        boolean z2 = this.f5945c;
        F0 f02 = this.f5946d;
        if (z2) {
            int i5 = f02.f5851a;
            kotlin.jvm.internal.l.e(viewToAnimate, "viewToAnimate");
            android.support.v4.media.session.a.a(i5, viewToAnimate, viewGroup);
        }
        C0657h c0657h = this.f5947e;
        c0657h.f5948c.f5995a.c(c0657h);
        if (j0.J(2)) {
            Log.v("FragmentManager", "Animator from operation " + f02 + " has ended.");
        }
    }
}
