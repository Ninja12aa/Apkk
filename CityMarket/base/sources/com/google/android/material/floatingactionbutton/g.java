package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f20068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h.g f20069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f20070c;

    public g(h hVar, boolean z10, h.g gVar) {
        this.f20070c = hVar;
        this.f20068a = z10;
        this.f20069b = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h hVar = this.f20070c;
        hVar.f20103s = 0;
        hVar.f20097m = null;
        h.g gVar = this.f20069b;
        if (gVar != null) {
            ((e) gVar).f20062a.b();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        h hVar = this.f20070c;
        hVar.f20107w.b(0, this.f20068a);
        hVar.f20103s = 2;
        hVar.f20097m = animator;
    }
}
