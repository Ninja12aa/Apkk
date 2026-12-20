package p117h6;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import p308t6.f;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28662b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f28661a = i10;
        this.f28662b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f28662b;
        switch (this.f28661a) {
            case 0:
                ColorDrawable colorDrawable = d.f28664z;
                d dVar = (d) obj;
                dVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dVar.f28674j.setAlpha((int) (255.0f * fFloatValue));
                dVar.f28688x = fFloatValue;
                break;
            case 1:
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) obj;
                clippableRoundedCornerLayout.a(clippableRoundedCornerLayout.getLeft(), clippableRoundedCornerLayout.getTop(), clippableRoundedCornerLayout.getRight(), clippableRoundedCornerLayout.getBottom(), ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                ((f) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
