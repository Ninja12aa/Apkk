package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class U implements View.OnAttachStateChangeListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ q0 f5886S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ V f5887T;

    public U(V v3, q0 q0Var) {
        this.f5887T = v3;
        this.f5886S = q0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        q0 q0Var = this.f5886S;
        q0Var.k();
        C0666p.j((ViewGroup) q0Var.f6056c.mView.getParent(), this.f5887T.f5888S).i();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
