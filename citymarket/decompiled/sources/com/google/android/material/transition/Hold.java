package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.o0;
import androidx.transition.t;

/* loaded from: classes2.dex */
public final class Hold extends o0 {
    @Override // androidx.transition.o0
    public Animator onAppear(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        return ValueAnimator.ofFloat(0.0f);
    }

    @Override // androidx.transition.o0
    public Animator onDisappear(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        return ValueAnimator.ofFloat(0.0f);
    }
}
