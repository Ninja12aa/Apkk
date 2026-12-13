package l0;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import f.C0710a;

/* renamed from: l0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0950i extends Z {

    /* renamed from: c, reason: collision with root package name */
    public final C0948g f13915c;

    /* renamed from: d, reason: collision with root package name */
    public AnimatorSet f13916d;

    public C0950i(C0948g c0948g) {
        this.f13915c = c0948g;
    }

    @Override // l0.Z
    public final void a(ViewGroup container) {
        kotlin.jvm.internal.k.f(container, "container");
        AnimatorSet animatorSet = this.f13916d;
        C0948g c0948g = this.f13915c;
        if (animatorSet == null) {
            ((a0) c0948g.f10757a).c(this);
            return;
        }
        a0 a0Var = (a0) c0948g.f10757a;
        if (!a0Var.f13877g) {
            animatorSet.end();
        } else if (Build.VERSION.SDK_INT >= 26) {
            C0952k.f13918a.a(animatorSet);
        }
        if (C0930M.J(2)) {
            StringBuilder sb = new StringBuilder("Animator from operation ");
            sb.append(a0Var);
            sb.append(" has been canceled");
            sb.append(a0Var.f13877g ? " with seeking." : ".");
            sb.append(' ');
            Log.v("FragmentManager", sb.toString());
        }
    }

    @Override // l0.Z
    public final void b(ViewGroup container) {
        kotlin.jvm.internal.k.f(container, "container");
        a0 a0Var = (a0) this.f13915c.f10757a;
        AnimatorSet animatorSet = this.f13916d;
        if (animatorSet == null) {
            a0Var.c(this);
            return;
        }
        animatorSet.start();
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Animator from operation " + a0Var + " has started.");
        }
    }

    @Override // l0.Z
    public final void c(C0710a backEvent, ViewGroup container) {
        kotlin.jvm.internal.k.f(backEvent, "backEvent");
        kotlin.jvm.internal.k.f(container, "container");
        C0948g c0948g = this.f13915c;
        AnimatorSet animatorSet = this.f13916d;
        a0 a0Var = (a0) c0948g.f10757a;
        if (animatorSet == null) {
            a0Var.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT < 34 || !a0Var.f13873c.f14010z) {
            return;
        }
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + a0Var);
        }
        long a2 = C0951j.f13917a.a(animatorSet);
        long j9 = (long) (backEvent.f11839c * a2);
        if (j9 == 0) {
            j9 = 1;
        }
        if (j9 == a2) {
            j9 = a2 - 1;
        }
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "Setting currentPlayTime to " + j9 + " for Animator " + animatorSet + " on operation " + a0Var);
        }
        C0952k.f13918a.b(animatorSet, j9);
    }

    @Override // l0.Z
    public final void d(ViewGroup container) {
        C0950i c0950i;
        kotlin.jvm.internal.k.f(container, "container");
        C0948g c0948g = this.f13915c;
        if (c0948g.d()) {
            return;
        }
        Context context = container.getContext();
        kotlin.jvm.internal.k.e(context, "context");
        b5.m l = c0948g.l(context);
        this.f13916d = l != null ? (AnimatorSet) l.f9452c : null;
        a0 a0Var = (a0) c0948g.f10757a;
        AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x = a0Var.f13873c;
        boolean z8 = a0Var.f13871a == 3;
        View view = abstractComponentCallbacksC0965x.f13984U;
        container.startViewTransition(view);
        AnimatorSet animatorSet = this.f13916d;
        if (animatorSet != null) {
            c0950i = this;
            animatorSet.addListener(new C0949h(container, view, z8, a0Var, c0950i));
        } else {
            c0950i = this;
        }
        AnimatorSet animatorSet2 = c0950i.f13916d;
        if (animatorSet2 != null) {
            animatorSet2.setTarget(view);
        }
    }
}
