package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.A f15795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f15796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f15797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f15798d;

    public d(c cVar, RecyclerView.A a10, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f15798d = cVar;
        this.f15795a = a10;
        this.f15796b = viewPropertyAnimator;
        this.f15797c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f15796b.setListener(null);
        this.f15797c.setAlpha(1.0f);
        c cVar = this.f15798d;
        RecyclerView.A a10 = this.f15795a;
        cVar.h(a10);
        cVar.f15776q.remove(a10);
        cVar.r();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f15798d.getClass();
    }
}
