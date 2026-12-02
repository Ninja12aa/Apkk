package com.swmansion.reanimated.transitions;

import android.view.ViewGroup;
import androidx.transition.SidePropagation;
import androidx.transition.Transition;
import androidx.transition.TransitionValues;

/* loaded from: classes2.dex */
public class SaneSidePropagation extends SidePropagation {
    @Override // androidx.transition.SidePropagation, androidx.transition.TransitionPropagation
    public long getStartDelay(ViewGroup sceneRoot, Transition transition, TransitionValues startValues, TransitionValues endValues) {
        long startDelay = super.getStartDelay(sceneRoot, transition, startValues, endValues);
        return startDelay != 0 ? (endValues == null || getViewVisibility(startValues) == 0) ? -startDelay : startDelay : startDelay;
    }
}
