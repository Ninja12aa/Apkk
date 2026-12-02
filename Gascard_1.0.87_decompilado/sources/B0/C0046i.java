package B0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0046i extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f578a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f579b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f580c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0047j f582e;

    public C0046i(ViewGroup viewGroup, View view, boolean z3, k0 k0Var, C0047j c0047j) {
        this.f578a = viewGroup;
        this.f579b = view;
        this.f580c = z3;
        this.f581d = k0Var;
        this.f582e = c0047j;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        G5.i.f("anim", animator);
        ViewGroup viewGroup = this.f578a;
        View view = this.f579b;
        viewGroup.endViewTransition(view);
        boolean z3 = this.f580c;
        k0 k0Var = this.f581d;
        if (z3) {
            o0 o0Var = k0Var.f590a;
            G5.i.e("viewToAnimate", view);
            o0Var.a(view, viewGroup);
        }
        C0047j c0047j = this.f582e;
        ((k0) c0047j.f585c.f602a).c(c0047j);
        if (Y.K(2)) {
            Log.v("FragmentManager", "Animator from operation " + k0Var + " has ended.");
        }
    }
}
