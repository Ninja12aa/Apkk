package F6;

import android.animation.ValueAnimator;
import android.widget.RelativeLayout;
import com.google.android.material.internal.CheckableImageButton;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2009b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f2008a = i10;
        this.f2009b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f2009b;
        switch (this.f2008a) {
            case 0:
                f fVar = (f) obj;
                fVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                CheckableImageButton checkableImageButton = fVar.f2049d;
                checkableImageButton.setScaleX(fFloatValue);
                checkableImageButton.setScaleY(fFloatValue);
                break;
            case 1:
                p042ca.p pVar = p042ca.p.f16619a;
                RelativeLayout view = (RelativeLayout) obj;
                Intrinsics.checkNotNullParameter(view, "$view");
                Intrinsics.checkNotNullParameter(valueAnimator, "valueAnimator");
                Object animatedValue = valueAnimator.getAnimatedValue();
                Intrinsics.d(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                view.setBackgroundColor(((Integer) animatedValue).intValue());
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p190m.b bVar = (p190m.b) obj;
                if (bVar.f33163i != fFloatValue2) {
                    bVar.f33163i = fFloatValue2;
                    bVar.invalidateSelf();
                }
                break;
        }
    }
}
