package androidx.fragment.app;

import D.RunnableC0092l0;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* renamed from: androidx.fragment.app.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AnimationAnimationListenerC0649d implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F0 f5932a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f5933b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f5934c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0651e f5935d;

    public AnimationAnimationListenerC0649d(F0 f02, ViewGroup viewGroup, View view, C0651e c0651e) {
        this.f5932a = f02;
        this.f5933b = viewGroup;
        this.f5934c = view;
        this.f5935d = c0651e;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.l.f(animation, "animation");
        View view = this.f5934c;
        C0651e c0651e = this.f5935d;
        ViewGroup viewGroup = this.f5933b;
        viewGroup.post(new RunnableC0092l0(viewGroup, view, c0651e, 14));
        if (j0.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f5932a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.l.f(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.l.f(animation, "animation");
        if (j0.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f5932a + " has reached onAnimationStart.");
        }
    }
}
