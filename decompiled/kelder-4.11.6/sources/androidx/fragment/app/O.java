package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import w0.ViewTreeObserverOnPreDrawListenerC1832q;

/* loaded from: classes.dex */
public final class O extends AnimationSet implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final ViewGroup f5872S;

    /* renamed from: T, reason: collision with root package name */
    public final View f5873T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f5874U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f5875V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f5876W;

    public O(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f5876W = true;
        this.f5872S = viewGroup;
        this.f5873T = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation) {
        this.f5876W = true;
        if (this.f5874U) {
            return !this.f5875V;
        }
        if (!super.getTransformation(j, transformation)) {
            this.f5874U = true;
            ViewTreeObserverOnPreDrawListenerC1832q.a(this.f5872S, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2 = this.f5874U;
        ViewGroup viewGroup = this.f5872S;
        if (z2 || !this.f5876W) {
            viewGroup.endViewTransition(this.f5873T);
            this.f5875V = true;
        } else {
            this.f5876W = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j, Transformation transformation, float f6) {
        this.f5876W = true;
        if (this.f5874U) {
            return !this.f5875V;
        }
        if (!super.getTransformation(j, transformation, f6)) {
            this.f5874U = true;
            ViewTreeObserverOnPreDrawListenerC1832q.a(this.f5872S, this);
        }
        return true;
    }
}
