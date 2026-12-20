package p382y1;

import E0.L;
import E0.V;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import p302t0.j;

/* JADX INFO: renamed from: y1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Fade.java */
/* JADX INFO: loaded from: classes.dex */
public class C3357d extends G {

    /* JADX INFO: renamed from: y1.d$a */
    /* JADX INFO: compiled from: Fade.java */
    public static class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f37714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f37715b = false;

        public a(View view) {
            this.f37714a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C c10 = y.f37791a;
            View view = this.f37714a;
            c10.c(view, 1.0f);
            if (this.f37715b) {
                view.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            View view = this.f37714a;
            if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                this.f37715b = true;
                view.setLayerType(2, null);
            }
        }
    }

    public C3357d() {
    }

    public C3357d(int i10) {
        M(i10);
    }

    @SuppressLint({"RestrictedApi"})
    public C3357d(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m.f37732d);
        M(j.c(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, this.f37674x));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // p382y1.G
    public final Animator K(View view, u uVar) {
        Float f10;
        float fFloatValue = (uVar == null || (f10 = (Float) uVar.f37782a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f10.floatValue();
        return N(view, fFloatValue != 1.0f ? fFloatValue : 0.0f, 1.0f);
    }

    @Override // p382y1.G
    public final Animator L(View view, u uVar) {
        Float f10;
        y.f37791a.getClass();
        return N(view, (uVar == null || (f10 = (Float) uVar.f37782a.get("android:fade:transitionAlpha")) == null) ? 1.0f : f10.floatValue(), 0.0f);
    }

    public final ObjectAnimator N(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        y.f37791a.c(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, y.f37792b, f11);
        objectAnimatorOfFloat.addListener(new a(view));
        a(new C3356c(this, view));
        return objectAnimatorOfFloat;
    }

    @Override // p382y1.G, p382y1.n
    public final void i(@NonNull u uVar) {
        G.I(uVar);
        uVar.f37782a.put("android:fade:transitionAlpha", Float.valueOf(y.f37791a.b(uVar.f37783b)));
    }
}
