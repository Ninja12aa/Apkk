package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.A f15799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f15800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f15801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f15802d;

    public e(c cVar, RecyclerView.A a10, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f15802d = cVar;
        this.f15799a = a10;
        this.f15800b = view;
        this.f15801c = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f15800b.setAlpha(1.0f);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f15801c.setListener(null);
        c cVar = this.f15802d;
        RecyclerView.A a10 = this.f15799a;
        cVar.h(a10);
        cVar.f15774o.remove(a10);
        cVar.r();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f15802d.getClass();
    }
}
