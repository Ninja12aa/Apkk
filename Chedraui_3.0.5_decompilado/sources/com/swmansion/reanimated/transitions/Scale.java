package com.swmansion.reanimated.transitions;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.TransitionListenerAdapter;
import androidx.transition.TransitionValues;
import androidx.transition.Visibility;

/* loaded from: classes2.dex */
public class Scale extends Visibility {
    static final String PROPNAME_SCALE_X = "scale:scaleX";
    static final String PROPNAME_SCALE_Y = "scale:scaleY";

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        transitionValues.values.put(PROPNAME_SCALE_X, Float.valueOf(transitionValues.view.getScaleX()));
        transitionValues.values.put(PROPNAME_SCALE_Y, Float.valueOf(transitionValues.view.getScaleY()));
    }

    public Scale setDisappearedScale(float disappearedScale) {
        if (disappearedScale >= 0.0f) {
            return this;
        }
        throw new IllegalArgumentException("disappearedScale cannot be negative!");
    }

    private Animator createAnimation(final View view, float startScale, float endScale, TransitionValues values) {
        final float scaleX = view.getScaleX();
        final float scaleY = view.getScaleY();
        float f = scaleX * startScale;
        float f2 = scaleX * endScale;
        float f3 = startScale * scaleY;
        float f4 = endScale * scaleY;
        if (values != null) {
            Float f5 = (Float) values.values.get(PROPNAME_SCALE_X);
            Float f6 = (Float) values.values.get(PROPNAME_SCALE_Y);
            if (f5 != null && f5.floatValue() != scaleX) {
                f = f5.floatValue();
            }
            if (f6 != null && f6.floatValue() != scaleY) {
                f3 = f6.floatValue();
            }
        }
        view.setScaleX(f);
        view.setScaleY(f3);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, f, f2), ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, f3, f4));
        addListener(new TransitionListenerAdapter() { // from class: com.swmansion.reanimated.transitions.Scale.1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                view.setScaleX(scaleX);
                view.setScaleY(scaleY);
                transition.removeListener(this);
            }
        });
        return animatorSet;
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup sceneRoot, View view, TransitionValues startValues, TransitionValues endValues) {
        return createAnimation(view, 0.0f, 1.0f, startValues);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup sceneRoot, View view, TransitionValues startValues, TransitionValues endValues) {
        return createAnimation(view, 1.0f, 0.0f, startValues);
    }
}
