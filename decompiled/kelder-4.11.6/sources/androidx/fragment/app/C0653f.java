package androidx.fragment.app;

import X2.O3;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import mx.kelder.R;

/* renamed from: androidx.fragment.app.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0653f extends AbstractC0661k {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f5938b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f5939c;

    /* renamed from: d, reason: collision with root package name */
    public N f5940d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0653f(F0 operation, boolean z2) {
        super(operation);
        kotlin.jvm.internal.l.f(operation, "operation");
        this.f5938b = z2;
    }

    public final N b(Context context) {
        Animation loadAnimation;
        N n4;
        if (this.f5939c) {
            return this.f5940d;
        }
        F0 f02 = this.f5995a;
        H h6 = f02.f5853c;
        boolean z2 = f02.f5851a == 2;
        int nextTransition = h6.getNextTransition();
        int popEnterAnim = this.f5938b ? z2 ? h6.getPopEnterAnim() : h6.getPopExitAnim() : z2 ? h6.getEnterAnim() : h6.getExitAnim();
        h6.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = h6.mContainer;
        N n5 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            h6.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = h6.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation onCreateAnimation = h6.onCreateAnimation(nextTransition, z2, popEnterAnim);
            if (onCreateAnimation != null) {
                n5 = new N(onCreateAnimation);
            } else {
                Animator onCreateAnimator = h6.onCreateAnimator(nextTransition, z2, popEnterAnim);
                if (onCreateAnimator != null) {
                    n5 = new N(onCreateAnimator);
                } else {
                    if (popEnterAnim == 0 && nextTransition != 0) {
                        popEnterAnim = nextTransition != 4097 ? nextTransition != 8194 ? nextTransition != 8197 ? nextTransition != 4099 ? nextTransition != 4100 ? -1 : z2 ? O3.a(context, android.R.attr.activityOpenEnterAnimation) : O3.a(context, android.R.attr.activityOpenExitAnimation) : z2 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit : z2 ? O3.a(context, android.R.attr.activityCloseEnterAnimation) : O3.a(context, android.R.attr.activityCloseExitAnimation) : z2 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit : z2 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                    }
                    if (popEnterAnim != 0) {
                        boolean equals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
                        try {
                            if (equals) {
                                try {
                                    loadAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                                } catch (Resources.NotFoundException e6) {
                                    throw e6;
                                } catch (RuntimeException unused) {
                                }
                                if (loadAnimation != null) {
                                    n4 = new N(loadAnimation);
                                    n5 = n4;
                                }
                            }
                            Animator loadAnimator = AnimatorInflater.loadAnimator(context, popEnterAnim);
                            if (loadAnimator != null) {
                                n4 = new N(loadAnimator);
                                n5 = n4;
                            }
                        } catch (RuntimeException e7) {
                            if (equals) {
                                throw e7;
                            }
                            Animation loadAnimation2 = AnimationUtils.loadAnimation(context, popEnterAnim);
                            if (loadAnimation2 != null) {
                                n5 = new N(loadAnimation2);
                            }
                        }
                    }
                }
            }
        }
        this.f5940d = n5;
        this.f5939c = true;
        return n5;
    }
}
