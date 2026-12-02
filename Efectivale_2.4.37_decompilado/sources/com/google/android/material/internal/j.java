package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f9734a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private b f9735b = null;

    /* renamed from: c, reason: collision with root package name */
    ValueAnimator f9736c = null;

    /* renamed from: d, reason: collision with root package name */
    private final Animator.AnimatorListener f9737d = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            j jVar = j.this;
            if (jVar.f9736c == animator) {
                jVar.f9736c = null;
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        final int[] f9739a;

        /* renamed from: b, reason: collision with root package name */
        final ValueAnimator f9740b;

        b(int[] iArr, ValueAnimator valueAnimator) {
            this.f9739a = iArr;
            this.f9740b = valueAnimator;
        }
    }

    public void a(int[] iArr, ValueAnimator valueAnimator) {
        b bVar = new b(iArr, valueAnimator);
        valueAnimator.addListener(this.f9737d);
        this.f9734a.add(bVar);
    }
}
