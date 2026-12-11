package androidx.fragment.app;

import android.view.View;

/* loaded from: classes.dex */
public final class A extends P {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ H f5812S;

    public A(H h6) {
        this.f5812S = h6;
    }

    @Override // androidx.fragment.app.P
    public final View b(int i5) {
        H h6 = this.f5812S;
        View view = h6.mView;
        if (view != null) {
            return view.findViewById(i5);
        }
        throw new IllegalStateException("Fragment " + h6 + " does not have a view");
    }

    @Override // androidx.fragment.app.P
    public final boolean c() {
        return this.f5812S.mView != null;
    }
}
