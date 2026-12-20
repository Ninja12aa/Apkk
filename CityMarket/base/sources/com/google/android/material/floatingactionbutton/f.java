package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: FloatingActionButtonImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f20065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h.g f20066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f20067d;

    public f(h hVar, boolean z10, h.g gVar) {
        this.f20067d = hVar;
        this.f20065b = z10;
        this.f20066c = gVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f20064a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h hVar = this.f20067d;
        hVar.f20103s = 0;
        hVar.f20097m = null;
        if (this.f20064a) {
            return;
        }
        boolean z10 = this.f20065b;
        hVar.f20107w.b(z10 ? 8 : 4, z10);
        h.g gVar = this.f20066c;
        if (gVar != null) {
            e eVar = (e) gVar;
            eVar.f20062a.a(eVar.f20063b);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        h hVar = this.f20067d;
        hVar.f20107w.b(0, this.f20065b);
        hVar.f20103s = 1;
        hVar.f20097m = animator;
        this.f20064a = false;
    }
}
