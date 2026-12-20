package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import p182l6.e;

/* JADX INFO: compiled from: FabTransformationBehavior.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f20497a;

    public c(FabTransformationBehavior fabTransformationBehavior, e eVar) {
        this.f20497a = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        e eVar = this.f20497a;
        e.C0415e revealInfo = eVar.getRevealInfo();
        revealInfo.f33057c = Float.MAX_VALUE;
        eVar.setRevealInfo(revealInfo);
    }
}
