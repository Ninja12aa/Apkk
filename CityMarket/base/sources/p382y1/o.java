package p382y1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import p080f0.a;

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f37762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f37763b;

    public o(n nVar, a aVar) {
        this.f37763b = nVar;
        this.f37762a = aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f37762a.remove(animator);
        this.f37763b.f37749m.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f37763b.f37749m.add(animator);
    }
}
