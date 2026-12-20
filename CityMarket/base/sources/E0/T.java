package E0;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1490b;

    public /* synthetic */ T(F6.q qVar, int i10) {
        this.f1489a = i10;
        this.f1490b = qVar;
    }

    public /* synthetic */ T(k.t.c cVar, View view) {
        this.f1489a = 0;
        this.f1490b = cVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f1489a) {
            case 0:
                ((View) ((k.t.c) this.f1490b).f30994a.f30971d.getParent()).invalidate();
                break;
            case 1:
                F6.f fVar = (F6.f) this.f1490b;
                fVar.getClass();
                fVar.f2049d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                F6.o oVar = (F6.o) this.f1490b;
                oVar.getClass();
                oVar.f2049d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
