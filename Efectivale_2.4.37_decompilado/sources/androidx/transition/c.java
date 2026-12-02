package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c extends Visibility {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends k {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f4615a;

        a(View view) {
            this.f4615a = view;
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void c(Transition transition) {
            u.g(this.f4615a, 1.0f);
            u.a(this.f4615a);
            transition.O(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private final View f4617a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f4618b = false;

        b(View view) {
            this.f4617a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            u.g(this.f4617a, 1.0f);
            if (this.f4618b) {
                this.f4617a.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.Q(this.f4617a) && this.f4617a.getLayerType() == 0) {
                this.f4618b = true;
                this.f4617a.setLayerType(2, null);
            }
        }
    }

    public c(int i6) {
        h0(i6);
    }

    private Animator i0(View view, float f6, float f7) {
        if (f6 == f7) {
            return null;
        }
        u.g(view, f6);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) u.f4660b, f7);
        ofFloat.addListener(new b(view));
        a(new a(view));
        return ofFloat;
    }

    private static float j0(p pVar, float f6) {
        Float f7;
        if (pVar != null && (f7 = (Float) pVar.f4649a.get("android:fade:transitionAlpha")) != null) {
            return f7.floatValue();
        }
        return f6;
    }

    @Override // androidx.transition.Visibility
    public Animator d0(ViewGroup viewGroup, View view, p pVar, p pVar2) {
        float f6 = 0.0f;
        float j02 = j0(pVar, 0.0f);
        if (j02 != 1.0f) {
            f6 = j02;
        }
        return i0(view, f6, 1.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator f0(ViewGroup viewGroup, View view, p pVar, p pVar2) {
        u.e(view);
        return i0(view, j0(pVar, 1.0f), 0.0f);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void i(p pVar) {
        super.i(pVar);
        pVar.f4649a.put("android:fade:transitionAlpha", Float.valueOf(u.c(pVar.f4650b)));
    }

    public c() {
    }
}
