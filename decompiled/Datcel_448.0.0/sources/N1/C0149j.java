package N1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.WeakHashMap;

/* renamed from: N1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0149j extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4597a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4598b = false;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4599c;

    public C0149j(View view) {
        this.f4599c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f4597a) {
            case 0:
                this.f4598b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f4597a) {
            case 0:
                if (!this.f4598b) {
                    C0151l c0151l = (C0151l) this.f4599c;
                    if (((Float) c0151l.f4629z.getAnimatedValue()).floatValue() != 0.0f) {
                        c0151l.f4604A = 2;
                        c0151l.f4622s.invalidate();
                        break;
                    } else {
                        c0151l.f4604A = 0;
                        c0151l.f(0);
                        break;
                    }
                } else {
                    this.f4598b = false;
                    break;
                }
            default:
                S1.u uVar = S1.t.f6270a;
                View view = (View) this.f4599c;
                uVar.s(view, 1.0f);
                if (this.f4598b) {
                    view.setLayerType(0, null);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f4597a) {
            case 1:
                WeakHashMap weakHashMap = U.L.f6624a;
                View view = (View) this.f4599c;
                if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
                    this.f4598b = true;
                    view.setLayerType(2, null);
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public C0149j(C0151l c0151l) {
        this.f4599c = c0151l;
    }
}
