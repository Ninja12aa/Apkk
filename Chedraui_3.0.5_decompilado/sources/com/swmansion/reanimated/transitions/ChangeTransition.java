package com.swmansion.reanimated.transitions;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.view.ViewGroup;
import androidx.transition.ChangeBounds;
import androidx.transition.ChangeTransform;
import androidx.transition.Transition;
import androidx.transition.TransitionPropagation;
import androidx.transition.TransitionValues;

/* loaded from: classes2.dex */
final class ChangeTransition extends Transition {
    private final ChangeTransform mChangeTransform = new ChangeTransform();
    private final ChangeBounds mChangeBounds = new ChangeBounds();

    @Override // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        this.mChangeTransform.captureStartValues(transitionValues);
        this.mChangeBounds.captureStartValues(transitionValues);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        this.mChangeTransform.captureEndValues(transitionValues);
        this.mChangeBounds.captureEndValues(transitionValues);
    }

    @Override // androidx.transition.Transition
    public Transition setDuration(long duration) {
        this.mChangeTransform.setDuration(duration);
        this.mChangeBounds.setDuration(duration);
        return super.setDuration(duration);
    }

    @Override // androidx.transition.Transition
    public Transition setStartDelay(long startDelay) {
        this.mChangeTransform.setStartDelay(startDelay);
        this.mChangeBounds.setStartDelay(startDelay);
        return super.setStartDelay(startDelay);
    }

    @Override // androidx.transition.Transition
    public Transition setInterpolator(TimeInterpolator interpolator) {
        this.mChangeTransform.setInterpolator(interpolator);
        this.mChangeBounds.setInterpolator(interpolator);
        return super.setInterpolator(interpolator);
    }

    @Override // androidx.transition.Transition
    public void setPropagation(TransitionPropagation transitionPropagation) {
        this.mChangeTransform.setPropagation(transitionPropagation);
        this.mChangeBounds.setPropagation(transitionPropagation);
        super.setPropagation(transitionPropagation);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup sceneRoot, TransitionValues startValues, TransitionValues endValues) {
        this.mChangeTransform.setReparent(false);
        Animator createAnimator = this.mChangeTransform.createAnimator(sceneRoot, startValues, endValues);
        Animator createAnimator2 = this.mChangeBounds.createAnimator(sceneRoot, startValues, endValues);
        if (createAnimator == null) {
            return createAnimator2;
        }
        if (createAnimator2 == null) {
            return createAnimator;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(createAnimator, createAnimator2);
        return animatorSet;
    }
}
