package e1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import h0.C1434e;

/* renamed from: e1.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1302o extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1434e f8573a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f8574b;

    public C1302o(s sVar, C1434e c1434e) {
        this.f8574b = sVar;
        this.f8573a = c1434e;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f8573a.remove(animator);
        this.f8574b.f8594c0.remove(animator);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f8574b.f8594c0.add(animator);
    }
}
