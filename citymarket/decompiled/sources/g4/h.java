package g4;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final View f28129a;

    public h(View view) {
        aa.k.f(view, "view");
        this.f28129a = view;
    }

    private final int b() {
        Object parent = this.f28129a.getParent();
        aa.k.d(parent, "null cannot be cast to non-null type android.view.View");
        return ((View) parent).getHeight();
    }

    private final int c() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    private final NestedScrollView d() {
        ViewParent parent = this.f28129a.getParent();
        while (parent != null && !(parent instanceof NestedScrollView)) {
            parent = parent.getParent();
            if (parent instanceof NestedScrollView) {
                return (NestedScrollView) parent;
            }
        }
        return null;
    }

    private final int e() {
        int[] iArr = new int[2];
        this.f28129a.getLocationInWindow(iArr);
        return iArr[1];
    }

    public final boolean a() {
        if (!(this.f28129a.getParent() instanceof ViewGroup)) {
            return false;
        }
        ViewParent parent = this.f28129a.getParent();
        aa.k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        return aa.k.a(((ViewGroup) parent).getFocusedChild(), this.f28129a);
    }

    public final void f() {
        NestedScrollView d10 = d();
        if (d10 != null) {
            int c10 = c();
            d10.V(0, (e() - c10) + b());
        }
    }
}
