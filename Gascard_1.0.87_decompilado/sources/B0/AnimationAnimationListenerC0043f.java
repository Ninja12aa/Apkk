package B0;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class AnimationAnimationListenerC0043f implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f552b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f553c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0044g f554d;

    public AnimationAnimationListenerC0043f(k0 k0Var, ViewGroup viewGroup, View view, C0044g c0044g) {
        this.f551a = k0Var;
        this.f552b = viewGroup;
        this.f553c = view;
        this.f554d = c0044g;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        G5.i.f("animation", animation);
        ViewGroup viewGroup = this.f552b;
        viewGroup.post(new RunnableC0042e(viewGroup, this.f553c, this.f554d, 0));
        if (Y.K(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f551a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        G5.i.f("animation", animation);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        G5.i.f("animation", animation);
        if (Y.K(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.f551a + " has reached onAnimationStart.");
        }
    }
}
