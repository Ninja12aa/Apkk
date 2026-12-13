package U;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class T implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public final J5.v f6640a;

    /* renamed from: b, reason: collision with root package name */
    public q0 f6641b;

    public T(View view, J5.v vVar) {
        q0 q0Var;
        this.f6640a = vVar;
        WeakHashMap weakHashMap = L.f6624a;
        q0 a2 = E.a(view);
        if (a2 != null) {
            int i9 = Build.VERSION.SDK_INT;
            q0Var = (i9 >= 34 ? new d0(a2) : i9 >= 31 ? new c0(a2) : i9 >= 30 ? new b0(a2) : i9 >= 29 ? new a0(a2) : new Z(a2)).b();
        } else {
            q0Var = null;
        }
        this.f6641b = q0Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        m0 m0Var;
        boolean z8 = true;
        if (!view.isLaidOut()) {
            this.f6641b = q0.g(view, windowInsets);
            return U.i(view, windowInsets);
        }
        q0 g2 = q0.g(view, windowInsets);
        if (this.f6641b == null) {
            WeakHashMap weakHashMap = L.f6624a;
            this.f6641b = E.a(view);
        }
        if (this.f6641b == null) {
            this.f6641b = g2;
            return U.i(view, windowInsets);
        }
        J5.v j9 = U.j(view);
        if (j9 != null && Objects.equals((q0) j9.f3956c, g2)) {
            return U.i(view, windowInsets);
        }
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        q0 q0Var = this.f6641b;
        int i9 = 1;
        while (true) {
            m0Var = g2.f6712a;
            if (i9 > 512) {
                break;
            }
            L.c f9 = m0Var.f(i9);
            L.c f10 = q0Var.f6712a.f(i9);
            int i10 = f9.f4120a;
            int i11 = f10.f4120a;
            int i12 = f9.f4123d;
            int i13 = f9.f4122c;
            int i14 = f9.f4121b;
            int i15 = f10.f4123d;
            boolean z9 = z8;
            int i16 = f10.f4122c;
            int i17 = f10.f4121b;
            boolean z10 = (i10 > i11 || i14 > i17 || i13 > i16 || i12 > i15) ? z9 : false;
            if (z10 != ((i10 < i11 || i14 < i17 || i13 < i16 || i12 < i15) ? z9 : false)) {
                if (z10) {
                    iArr[0] = iArr[0] | i9;
                } else {
                    iArr2[0] = iArr2[0] | i9;
                }
            }
            i9 <<= 1;
            z8 = z9;
        }
        int i18 = iArr[0];
        int i19 = iArr2[0];
        int i20 = i18 | i19;
        if (i20 == 0) {
            this.f6641b = g2;
            return U.i(view, windowInsets);
        }
        q0 q0Var2 = this.f6641b;
        Y y8 = new Y(i20, (i18 & 8) != 0 ? U.f6642e : (i19 & 8) != 0 ? U.f6643f : (i18 & 519) != 0 ? U.f6644g : (i19 & 519) != 0 ? U.f6645h : null, (i20 & 8) != 0 ? 160L : 250L);
        y8.f6655a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(y8.f6655a.a());
        L.c f11 = m0Var.f(i20);
        L.c f12 = q0Var2.f6712a.f(i20);
        int min = Math.min(f11.f4120a, f12.f4120a);
        int i21 = f11.f4121b;
        int i22 = f12.f4121b;
        int min2 = Math.min(i21, i22);
        int i23 = f11.f4122c;
        int i24 = f12.f4122c;
        int min3 = Math.min(i23, i24);
        int i25 = f11.f4123d;
        int i26 = f12.f4123d;
        R2.C c3 = new R2.C(5, L.c.b(min, min2, min3, Math.min(i25, i26)), L.c.b(Math.max(f11.f4120a, f12.f4120a), Math.max(i21, i22), Math.max(i23, i24), Math.max(i25, i26)));
        U.f(view, g2, false);
        duration.addUpdateListener(new S(y8, g2, q0Var2, i20, view));
        duration.addListener(new S1.j(y8, view));
        ViewTreeObserverOnPreDrawListenerC0291p.a(view, new D6.m(view, y8, c3, duration));
        this.f6641b = g2;
        return U.i(view, windowInsets);
    }
}
