package p308t6;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: FadeThroughUpdateListener.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f36127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f36128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f36129c = new float[2];

    public g(View view, View view2) {
        this.f36127a = view;
        this.f36128b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float[] fArr = this.f36129c;
        h.a(fFloatValue, fArr);
        View view = this.f36127a;
        if (view != null) {
            view.setAlpha(fArr[0]);
        }
        View view2 = this.f36128b;
        if (view2 != null) {
            view2.setAlpha(fArr[1]);
        }
    }
}
