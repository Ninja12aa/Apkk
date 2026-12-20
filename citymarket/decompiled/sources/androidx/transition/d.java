package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class d extends o0 {

    class a extends n {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4707a;

        a(View view) {
            this.f4707a = view;
        }

        @Override // androidx.transition.m.g
        public void onTransitionEnd(m mVar) {
            b0.g(this.f4707a, 1.0f);
            b0.a(this.f4707a);
            mVar.removeListener(this);
        }
    }

    private static class b extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private final View f4709a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f4710b = false;

        b(View view) {
            this.f4709a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b0.g(this.f4709a, 1.0f);
            if (this.f4710b) {
                this.f4709a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (androidx.core.view.k0.S(this.f4709a) && this.f4709a.getLayerType() == 0) {
                this.f4710b = true;
                this.f4709a.setLayerType(2, null);
            }
        }
    }

    public d(int i10) {
        setMode(i10);
    }

    private Animator s(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        b0.g(view, f10);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) b0.f4668b, f11);
        ofFloat.addListener(new b(view));
        addListener(new a(view));
        return ofFloat;
    }

    private static float t(t tVar, float f10) {
        Float f11;
        return (tVar == null || (f11 = (Float) tVar.f4783a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // androidx.transition.o0, androidx.transition.m
    public void captureStartValues(t tVar) {
        super.captureStartValues(tVar);
        tVar.f4783a.put("android:fade:transitionAlpha", Float.valueOf(b0.c(tVar.f4784b)));
    }

    @Override // androidx.transition.o0
    public Animator onAppear(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        float t10 = t(tVar, 0.0f);
        return s(view, t10 != 1.0f ? t10 : 0.0f, 1.0f);
    }

    @Override // androidx.transition.o0
    public Animator onDisappear(ViewGroup viewGroup, View view, t tVar, t tVar2) {
        b0.e(view);
        return s(view, t(tVar, 1.0f), 0.0f);
    }
}
