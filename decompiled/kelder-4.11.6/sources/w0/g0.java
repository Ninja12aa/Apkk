package w0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: b, reason: collision with root package name */
    public static final g0 f12345b;

    /* renamed from: a, reason: collision with root package name */
    public final d0 f12346a;

    static {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34) {
            f12345b = b0.f12329w;
        } else if (i5 >= 30) {
            f12345b = Z.f12324v;
        } else {
            f12345b = d0.f12339b;
        }
    }

    public g0(WindowInsets windowInsets) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 35) {
            this.f12346a = new c0(this, windowInsets);
            return;
        }
        if (i5 >= 34) {
            this.f12346a = new b0(this, windowInsets);
            return;
        }
        if (i5 >= 31) {
            this.f12346a = new a0(this, windowInsets);
            return;
        }
        if (i5 >= 30) {
            this.f12346a = new Z(this, windowInsets);
            return;
        }
        if (i5 >= 29) {
            this.f12346a = new Y(this, windowInsets);
        } else if (i5 >= 28) {
            this.f12346a = new X(this, windowInsets);
        } else {
            this.f12346a = new W(this, windowInsets);
        }
    }

    public static o0.b a(o0.b bVar, int i5, int i6, int i7, int i8) {
        int max = Math.max(0, bVar.f11396a - i5);
        int max2 = Math.max(0, bVar.f11397b - i6);
        int max3 = Math.max(0, bVar.f11398c - i7);
        int max4 = Math.max(0, bVar.f11399d - i8);
        return (max == i5 && max2 == i6 && max3 == i7 && max4 == i8) ? bVar : o0.b.b(max, max2, max3, max4);
    }

    public static g0 c(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        g0 g0Var = new g0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = I.f12291a;
            g0 a3 = AbstractC1814C.a(view);
            d0 d0Var = g0Var.f12346a;
            d0Var.v(a3);
            View rootView = view.getRootView();
            d0Var.d(rootView);
            d0Var.n(rootView);
            d0Var.o();
            d0Var.x(view.getWindowSystemUiVisibility());
        }
        return g0Var;
    }

    public final WindowInsets b() {
        d0 d0Var = this.f12346a;
        if (d0Var instanceof V) {
            return ((V) d0Var).f12311c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        return Objects.equals(this.f12346a, ((g0) obj).f12346a);
    }

    public final int hashCode() {
        d0 d0Var = this.f12346a;
        if (d0Var == null) {
            return 0;
        }
        return d0Var.hashCode();
    }

    public g0() {
        this.f12346a = new d0(this);
    }
}
