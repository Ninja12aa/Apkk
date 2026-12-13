package S1;

import U.U;
import U.Y;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import x.C1427e;

/* loaded from: classes.dex */
public final class j extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6227a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6228b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6229c;

    public j(Y y8, View view) {
        this.f6228b = y8;
        this.f6229c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6227a) {
            case 0:
                ((C1427e) this.f6228b).remove(animator);
                ((m) this.f6229c).f6256z.remove(animator);
                break;
            default:
                ((Y) this.f6228b).f6655a.d(1.0f);
                U.e((View) this.f6229c);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f6227a) {
            case 0:
                ((m) this.f6229c).f6256z.add(animator);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public j(m mVar, C1427e c1427e) {
        this.f6229c = mVar;
        this.f6228b = c1427e;
    }
}
