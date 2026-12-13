package N1;

import android.animation.ValueAnimator;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;

/* renamed from: N1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0150k implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4600a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4601b;

    public /* synthetic */ C0150k(Object obj, int i9) {
        this.f4600a = i9;
        this.f4601b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f4600a) {
            case 0:
                int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                C0151l c0151l = (C0151l) this.f4601b;
                c0151l.f4608c.setAlpha(floatValue);
                c0151l.f4609d.setAlpha(floatValue);
                c0151l.f4622s.invalidate();
                break;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i4.g gVar = ((BottomSheetBehavior) this.f4601b).f10295i;
                if (gVar != null) {
                    i4.f fVar = gVar.f12493a;
                    if (fVar.f12477i != floatValue2) {
                        fVar.f12477i = floatValue2;
                        gVar.f12497e = true;
                        gVar.invalidateSelf();
                        break;
                    }
                }
                break;
            default:
                ((TextInputLayout) this.f4601b).f10509H0.k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
