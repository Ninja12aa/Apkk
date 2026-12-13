package U;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: b, reason: collision with root package name */
    public static final q0 f6711b;

    /* renamed from: a, reason: collision with root package name */
    public final m0 f6712a;

    static {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 34) {
            f6711b = l0.f6704s;
        } else if (i9 >= 30) {
            f6711b = j0.f6698r;
        } else {
            f6711b = m0.f6705b;
        }
    }

    public q0(WindowInsets windowInsets) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 34) {
            this.f6712a = new l0(this, windowInsets);
            return;
        }
        if (i9 >= 31) {
            this.f6712a = new k0(this, windowInsets);
            return;
        }
        if (i9 >= 30) {
            this.f6712a = new j0(this, windowInsets);
            return;
        }
        if (i9 >= 29) {
            this.f6712a = new i0(this, windowInsets);
        } else if (i9 >= 28) {
            this.f6712a = new h0(this, windowInsets);
        } else {
            this.f6712a = new g0(this, windowInsets);
        }
    }

    public static L.c e(L.c cVar, int i9, int i10, int i11, int i12) {
        int max = Math.max(0, cVar.f4120a - i9);
        int max2 = Math.max(0, cVar.f4121b - i10);
        int max3 = Math.max(0, cVar.f4122c - i11);
        int max4 = Math.max(0, cVar.f4123d - i12);
        return (max == i9 && max2 == i10 && max3 == i11 && max4 == i12) ? cVar : L.c.b(max, max2, max3, max4);
    }

    public static q0 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        q0 q0Var = new q0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = L.f6624a;
            q0 a2 = E.a(view);
            m0 m0Var = q0Var.f6712a;
            m0Var.q(a2);
            m0Var.d(view.getRootView());
            m0Var.s(view.getWindowSystemUiVisibility());
        }
        return q0Var;
    }

    public final int a() {
        return this.f6712a.j().f4123d;
    }

    public final int b() {
        return this.f6712a.j().f4120a;
    }

    public final int c() {
        return this.f6712a.j().f4122c;
    }

    public final int d() {
        return this.f6712a.j().f4121b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        return Objects.equals(this.f6712a, ((q0) obj).f6712a);
    }

    public final WindowInsets f() {
        m0 m0Var = this.f6712a;
        if (m0Var instanceof f0) {
            return ((f0) m0Var).f6679c;
        }
        return null;
    }

    public final int hashCode() {
        m0 m0Var = this.f6712a;
        if (m0Var == null) {
            return 0;
        }
        return m0Var.hashCode();
    }

    public q0() {
        this.f6712a = new m0(this);
    }
}
