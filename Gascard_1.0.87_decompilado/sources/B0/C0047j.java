package B0;

import android.animation.AnimatorSet;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import e.C0910b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B0.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0047j extends j0 {

    /* renamed from: c, reason: collision with root package name */
    public final C0045h f585c;

    /* renamed from: d, reason: collision with root package name */
    public AnimatorSet f586d;

    public C0047j(C0045h c0045h) {
        this.f585c = c0045h;
    }

    @Override // B0.j0
    public final void a(ViewGroup viewGroup) {
        String str;
        k0 k0Var = (k0) this.f585c.f602a;
        G5.i.f("container", viewGroup);
        AnimatorSet animatorSet = this.f586d;
        if (animatorSet == null) {
            k0Var.c(this);
            return;
        }
        if (k0Var.f596g) {
            if (Build.VERSION.SDK_INT >= 26) {
                C0049l.f601a.a(animatorSet);
            }
        } else {
            animatorSet.end();
        }
        if (Y.K(2)) {
            StringBuilder sb = new StringBuilder("Animator from operation ");
            sb.append(k0Var);
            sb.append(" has been canceled");
            if (k0Var.f596g) {
                str = " with seeking.";
            } else {
                str = ".";
            }
            sb.append(str);
            sb.append(' ');
            Log.v("FragmentManager", sb.toString());
        }
    }

    @Override // B0.j0
    public final void b(ViewGroup viewGroup) {
        G5.i.f("container", viewGroup);
        k0 k0Var = (k0) this.f585c.f602a;
        AnimatorSet animatorSet = this.f586d;
        if (animatorSet == null) {
            k0Var.c(this);
            return;
        }
        animatorSet.start();
        if (Y.K(2)) {
            Log.v("FragmentManager", "Animator from operation " + k0Var + " has started.");
        }
    }

    @Override // B0.j0
    public final void c(C0910b c0910b, ViewGroup viewGroup) {
        G5.i.f("backEvent", c0910b);
        G5.i.f("container", viewGroup);
        k0 k0Var = (k0) this.f585c.f602a;
        AnimatorSet animatorSet = this.f586d;
        if (animatorSet == null) {
            k0Var.c(this);
            return;
        }
        if (Build.VERSION.SDK_INT >= 34 && k0Var.f592c.f374f0) {
            if (Y.K(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + k0Var);
            }
            long a6 = C0048k.f589a.a(animatorSet);
            long j = c0910b.f7190c * ((float) a6);
            if (j == 0) {
                j = 1;
            }
            if (j == a6) {
                j = a6 - 1;
            }
            if (Y.K(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + k0Var);
            }
            C0049l.f601a.b(animatorSet, j);
        }
    }

    @Override // B0.j0
    public final void d(ViewGroup viewGroup) {
        AnimatorSet animatorSet;
        boolean z3;
        C0047j c0047j;
        G5.i.f("container", viewGroup);
        C0045h c0045h = this.f585c;
        if (!c0045h.j()) {
            Context context = viewGroup.getContext();
            G5.i.e("context", context);
            io.sentry.internal.debugmeta.b o6 = c0045h.o(context);
            if (o6 != null) {
                animatorSet = (AnimatorSet) o6.f9934M;
            } else {
                animatorSet = null;
            }
            this.f586d = animatorSet;
            k0 k0Var = (k0) c0045h.f602a;
            C c6 = k0Var.f592c;
            if (k0Var.f590a == o0.GONE) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z4 = z3;
            View view = c6.f392z0;
            viewGroup.startViewTransition(view);
            AnimatorSet animatorSet2 = this.f586d;
            if (animatorSet2 != null) {
                c0047j = this;
                animatorSet2.addListener(new C0046i(viewGroup, view, z4, k0Var, c0047j));
            } else {
                c0047j = this;
            }
            AnimatorSet animatorSet3 = c0047j.f586d;
            if (animatorSet3 != null) {
                animatorSet3.setTarget(view);
            }
        }
    }
}
