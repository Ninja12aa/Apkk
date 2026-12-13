package l0;

import U.ViewTreeObserverOnPreDrawListenerC0291p;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* renamed from: l0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0919B extends AnimationSet implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f13737a;

    /* renamed from: b, reason: collision with root package name */
    public final View f13738b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13739c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f13740d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13741e;

    public RunnableC0919B(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f13741e = true;
        this.f13737a = viewGroup;
        this.f13738b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j9, Transformation transformation) {
        this.f13741e = true;
        if (this.f13739c) {
            return !this.f13740d;
        }
        if (!super.getTransformation(j9, transformation)) {
            this.f13739c = true;
            ViewTreeObserverOnPreDrawListenerC0291p.a(this.f13737a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z8 = this.f13739c;
        ViewGroup viewGroup = this.f13737a;
        if (z8 || !this.f13741e) {
            viewGroup.endViewTransition(this.f13738b);
            this.f13740d = true;
        } else {
            this.f13741e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j9, Transformation transformation, float f9) {
        this.f13741e = true;
        if (this.f13739c) {
            return !this.f13740d;
        }
        if (!super.getTransformation(j9, transformation, f9)) {
            this.f13739c = true;
            ViewTreeObserverOnPreDrawListenerC0291p.a(this.f13737a, this);
        }
        return true;
    }
}
