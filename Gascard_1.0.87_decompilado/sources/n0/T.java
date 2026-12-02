package n0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import f0.C0929b;
import java.lang.reflect.Field;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T {

    /* renamed from: b, reason: collision with root package name */
    public static final T f12061b;

    /* renamed from: a, reason: collision with root package name */
    public final P f12062a;

    static {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            f12061b = O.f12058s;
        } else if (i6 >= 30) {
            f12061b = M.f12057r;
        } else {
            f12061b = P.f12059b;
        }
    }

    public T(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34) {
            this.f12062a = new O(this, windowInsets);
            return;
        }
        if (i6 >= 31) {
            this.f12062a = new N(this, windowInsets);
            return;
        }
        if (i6 >= 30) {
            this.f12062a = new M(this, windowInsets);
            return;
        }
        if (i6 >= 29) {
            this.f12062a = new L(this, windowInsets);
        } else if (i6 >= 28) {
            this.f12062a = new K(this, windowInsets);
        } else {
            this.f12062a = new J(this, windowInsets);
        }
    }

    public static C0929b a(C0929b c0929b, int i6, int i7, int i8, int i9) {
        int max = Math.max(0, c0929b.f7367a - i6);
        int max2 = Math.max(0, c0929b.f7368b - i7);
        int max3 = Math.max(0, c0929b.f7369c - i8);
        int max4 = Math.max(0, c0929b.f7370d - i9);
        if (max == i6 && max2 == i7 && max3 == i8 && max4 == i9) {
            return c0929b;
        }
        return C0929b.a(max, max2, max3, max4);
    }

    public static T c(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        T t6 = new T(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = z.f12105a;
            T a6 = AbstractC1472t.a(view);
            P p6 = t6.f12062a;
            p6.p(a6);
            p6.d(view.getRootView());
            p6.r(view.getWindowSystemUiVisibility());
        }
        return t6;
    }

    public final WindowInsets b() {
        P p6 = this.f12062a;
        if (p6 instanceof AbstractC1453I) {
            return ((AbstractC1453I) p6).f12047c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T)) {
            return false;
        }
        return Objects.equals(this.f12062a, ((T) obj).f12062a);
    }

    public final int hashCode() {
        P p6 = this.f12062a;
        if (p6 == null) {
            return 0;
        }
        return p6.hashCode();
    }

    public T() {
        this.f12062a = new P(this);
    }
}
