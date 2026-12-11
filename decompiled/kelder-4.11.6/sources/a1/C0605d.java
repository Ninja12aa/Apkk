package a1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import e1.AbstractC1281A;
import e1.C1282B;
import java.lang.reflect.Field;

/* renamed from: a1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0605d extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5168a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5169b = false;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5170c;

    public C0605d(View view) {
        this.f5170c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f5168a) {
            case 0:
                this.f5169b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f5168a) {
            case 0:
                if (!this.f5169b) {
                    C0607f c0607f = (C0607f) this.f5170c;
                    if (((Float) c0607f.f5193u.getAnimatedValue()).floatValue() != 0.0f) {
                        c0607f.f5194v = 2;
                        c0607f.f5186n.invalidate();
                        break;
                    } else {
                        c0607f.f5194v = 0;
                        c0607f.e(0);
                        break;
                    }
                } else {
                    this.f5169b = false;
                    break;
                }
            default:
                C1282B c1282b = AbstractC1281A.f8523a;
                View view = (View) this.f5170c;
                c1282b.b(view, 1.0f);
                if (this.f5169b) {
                    view.setLayerType(0, null);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f5168a) {
            case 1:
                Field field = w0.I.f12291a;
                View view = (View) this.f5170c;
                if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                    this.f5169b = true;
                    view.setLayerType(2, null);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public C0605d(C0607f c0607f) {
        this.f5170c = c0607f;
    }
}
