package androidx.fragment.app;

import android.transition.Transition;

/* renamed from: androidx.fragment.app.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0665o extends AbstractC0661k {

    /* renamed from: b, reason: collision with root package name */
    public final Object f6029b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f6030c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f6031d;

    public C0665o(F0 f02, boolean z2, boolean z6) {
        super(f02);
        int i5 = f02.f5851a;
        H h6 = f02.f5853c;
        this.f6029b = i5 == 2 ? z2 ? h6.getReenterTransition() : h6.getEnterTransition() : z2 ? h6.getReturnTransition() : h6.getExitTransition();
        this.f6030c = f02.f5851a == 2 ? z2 ? h6.getAllowReturnTransitionOverlap() : h6.getAllowEnterTransitionOverlap() : true;
        this.f6031d = z6 ? z2 ? h6.getSharedElementReturnTransition() : h6.getSharedElementEnterTransition() : null;
    }

    public final A0 b() {
        Object obj = this.f6029b;
        A0 c6 = c(obj);
        Object obj2 = this.f6031d;
        A0 c7 = c(obj2);
        if (c6 == null || c7 == null || c6 == c7) {
            return c6 == null ? c7 : c6;
        }
        throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + this.f5995a.f5853c + " returned Transition " + obj + " which uses a different Transition  type than its shared element transition " + obj2).toString());
    }

    public final A0 c(Object obj) {
        if (obj == null) {
            return null;
        }
        y0 y0Var = t0.f6075a;
        if (obj instanceof Transition) {
            return y0Var;
        }
        A0 a02 = t0.f6076b;
        if (a02 != null && a02.e(obj)) {
            return a02;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f5995a.f5853c + " is not a valid framework Transition or AndroidX Transition");
    }
}
