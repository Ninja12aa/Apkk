package U;

import android.animation.ValueAnimator;
import android.view.View;
import k.C0890J;

/* loaded from: classes.dex */
public final /* synthetic */ class O implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6632a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6633b;

    public /* synthetic */ O(androidx.lifecycle.G g2, View view) {
        this.f6633b = g2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f6632a) {
            case 0:
                ((View) ((C0890J) ((androidx.lifecycle.G) this.f6633b).f9048b).f13498e.getParent()).invalidate();
                break;
            default:
                l4.j jVar = (l4.j) this.f6633b;
                jVar.getClass();
                jVar.f14100d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }

    public /* synthetic */ O(l4.j jVar) {
        this.f6633b = jVar;
    }
}
