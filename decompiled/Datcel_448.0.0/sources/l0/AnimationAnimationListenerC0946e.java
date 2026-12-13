package l0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* renamed from: l0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AnimationAnimationListenerC0946e implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f13902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f13903b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f13904c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0947f f13905d;

    public AnimationAnimationListenerC0946e(a0 a0Var, ViewGroup viewGroup, View view, C0947f c0947f) {
        this.f13902a = a0Var;
        this.f13903b = viewGroup;
        this.f13904c = view;
        this.f13905d = c0947f;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        kotlin.jvm.internal.k.f(animation, "animation");
        View view = this.f13904c;
        C0947f c0947f = this.f13905d;
        ViewGroup viewGroup = this.f13903b;
        viewGroup.post(new B2.j(viewGroup, view, c0947f, 12));
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f13902a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        kotlin.jvm.internal.k.f(animation, "animation");
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        kotlin.jvm.internal.k.f(animation, "animation");
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f13902a + " has reached onAnimationStart.");
        }
    }
}
