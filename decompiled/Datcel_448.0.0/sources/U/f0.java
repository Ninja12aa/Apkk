package U;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class f0 extends m0 {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f6676i = false;

    /* renamed from: j, reason: collision with root package name */
    public static Method f6677j;

    /* renamed from: k, reason: collision with root package name */
    public static Class f6678k;
    public static Field l;
    public static Field m;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f6679c;

    /* renamed from: d, reason: collision with root package name */
    public L.c[] f6680d;

    /* renamed from: e, reason: collision with root package name */
    public L.c f6681e;

    /* renamed from: f, reason: collision with root package name */
    public q0 f6682f;

    /* renamed from: g, reason: collision with root package name */
    public L.c f6683g;

    /* renamed from: h, reason: collision with root package name */
    public int f6684h;

    public f0(q0 q0Var, WindowInsets windowInsets) {
        super(q0Var);
        this.f6681e = null;
        this.f6679c = windowInsets;
    }

    public static boolean A(int i9, int i10) {
        return (i9 & 6) == (i10 & 6);
    }

    @SuppressLint({"WrongConstant"})
    private L.c t(int i9, boolean z8) {
        L.c cVar = L.c.f4119e;
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((i9 & i10) != 0) {
                cVar = L.c.a(cVar, u(i10, z8));
            }
        }
        return cVar;
    }

    private L.c v() {
        q0 q0Var = this.f6682f;
        return q0Var != null ? q0Var.f6712a.h() : L.c.f4119e;
    }

    private L.c w(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f6676i) {
            y();
        }
        Method method = f6677j;
        if (method != null && f6678k != null && l != null) {
            try {
                Object invoke = method.invoke(view, new Object[0]);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) l.get(m.get(invoke));
                if (rect != null) {
                    return L.c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e9) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e9.getMessage(), e9);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void y() {
        try {
            f6677j = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f6678k = cls;
            l = cls.getDeclaredField("mVisibleInsets");
            m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            l.setAccessible(true);
            m.setAccessible(true);
        } catch (ReflectiveOperationException e9) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e9.getMessage(), e9);
        }
        f6676i = true;
    }

    @Override // U.m0
    public void d(View view) {
        L.c w9 = w(view);
        if (w9 == null) {
            w9 = L.c.f4119e;
        }
        z(w9);
    }

    @Override // U.m0
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Objects.equals(this.f6683g, f0Var.f6683g) && A(this.f6684h, f0Var.f6684h);
    }

    @Override // U.m0
    public L.c f(int i9) {
        return t(i9, false);
    }

    @Override // U.m0
    public final L.c j() {
        if (this.f6681e == null) {
            WindowInsets windowInsets = this.f6679c;
            this.f6681e = L.c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f6681e;
    }

    @Override // U.m0
    public q0 l(int i9, int i10, int i11, int i12) {
        q0 g2 = q0.g(null, this.f6679c);
        int i13 = Build.VERSION.SDK_INT;
        e0 d0Var = i13 >= 34 ? new d0(g2) : i13 >= 31 ? new c0(g2) : i13 >= 30 ? new b0(g2) : i13 >= 29 ? new a0(g2) : new Z(g2);
        d0Var.g(q0.e(j(), i9, i10, i11, i12));
        d0Var.e(q0.e(h(), i9, i10, i11, i12));
        return d0Var.b();
    }

    @Override // U.m0
    public boolean n() {
        return this.f6679c.isRound();
    }

    @Override // U.m0
    @SuppressLint({"WrongConstant"})
    public boolean o(int i9) {
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((i9 & i10) != 0 && !x(i10)) {
                return false;
            }
        }
        return true;
    }

    @Override // U.m0
    public void p(L.c[] cVarArr) {
        this.f6680d = cVarArr;
    }

    @Override // U.m0
    public void q(q0 q0Var) {
        this.f6682f = q0Var;
    }

    @Override // U.m0
    public void s(int i9) {
        this.f6684h = i9;
    }

    public L.c u(int i9, boolean z8) {
        L.c h9;
        int i10;
        L.c cVar = L.c.f4119e;
        if (i9 != 1) {
            if (i9 != 2) {
                if (i9 == 8) {
                    L.c[] cVarArr = this.f6680d;
                    h9 = cVarArr != null ? cVarArr[P7.i.m(8)] : null;
                    if (h9 != null) {
                        return h9;
                    }
                    L.c j9 = j();
                    L.c v9 = v();
                    int i11 = j9.f4123d;
                    if (i11 > v9.f4123d) {
                        return L.c.b(0, 0, 0, i11);
                    }
                    L.c cVar2 = this.f6683g;
                    if (cVar2 != null && !cVar2.equals(cVar) && (i10 = this.f6683g.f4123d) > v9.f4123d) {
                        return L.c.b(0, 0, 0, i10);
                    }
                } else {
                    if (i9 == 16) {
                        return i();
                    }
                    if (i9 == 32) {
                        return g();
                    }
                    if (i9 == 64) {
                        return k();
                    }
                    if (i9 == 128) {
                        q0 q0Var = this.f6682f;
                        C0283h e9 = q0Var != null ? q0Var.f6712a.e() : e();
                        if (e9 != null) {
                            int i12 = Build.VERSION.SDK_INT;
                            return L.c.b(i12 >= 28 ? M.b.f(e9.f6694a) : 0, i12 >= 28 ? M.b.h(e9.f6694a) : 0, i12 >= 28 ? M.b.g(e9.f6694a) : 0, i12 >= 28 ? M.b.e(e9.f6694a) : 0);
                        }
                    }
                }
            } else {
                if (z8) {
                    L.c v10 = v();
                    L.c h10 = h();
                    return L.c.b(Math.max(v10.f4120a, h10.f4120a), 0, Math.max(v10.f4122c, h10.f4122c), Math.max(v10.f4123d, h10.f4123d));
                }
                if ((this.f6684h & 2) == 0) {
                    L.c j10 = j();
                    q0 q0Var2 = this.f6682f;
                    h9 = q0Var2 != null ? q0Var2.f6712a.h() : null;
                    int i13 = j10.f4123d;
                    if (h9 != null) {
                        i13 = Math.min(i13, h9.f4123d);
                    }
                    return L.c.b(j10.f4120a, 0, j10.f4122c, i13);
                }
            }
        } else {
            if (z8) {
                return L.c.b(0, Math.max(v().f4121b, j().f4121b), 0, 0);
            }
            if ((this.f6684h & 4) == 0) {
                return L.c.b(0, j().f4121b, 0, 0);
            }
        }
        return cVar;
    }

    public boolean x(int i9) {
        if (i9 != 1 && i9 != 2) {
            if (i9 == 4) {
                return false;
            }
            if (i9 != 8 && i9 != 128) {
                return true;
            }
        }
        return !u(i9, false).equals(L.c.f4119e);
    }

    public void z(L.c cVar) {
        this.f6683g = cVar;
    }
}
