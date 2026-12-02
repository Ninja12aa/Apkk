package n0;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import c0.AbstractC0747F;
import f0.C0929b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1453I extends P {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f12043i = false;
    public static Method j;

    /* renamed from: k, reason: collision with root package name */
    public static Class f12044k;

    /* renamed from: l, reason: collision with root package name */
    public static Field f12045l;

    /* renamed from: m, reason: collision with root package name */
    public static Field f12046m;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f12047c;

    /* renamed from: d, reason: collision with root package name */
    public C0929b[] f12048d;

    /* renamed from: e, reason: collision with root package name */
    public C0929b f12049e;

    /* renamed from: f, reason: collision with root package name */
    public T f12050f;

    /* renamed from: g, reason: collision with root package name */
    public C0929b f12051g;

    /* renamed from: h, reason: collision with root package name */
    public int f12052h;

    public AbstractC1453I(T t6, WindowInsets windowInsets) {
        super(t6);
        this.f12049e = null;
        this.f12047c = windowInsets;
    }

    private C0929b t() {
        T t6 = this.f12050f;
        if (t6 != null) {
            return t6.f12062a.g();
        }
        return C0929b.f7366e;
    }

    private C0929b u(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!f12043i) {
                w();
            }
            Method method = j;
            if (method != null && f12044k != null && f12045l != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f12045l.get(f12046m.get(invoke));
                    if (rect != null) {
                        return C0929b.a(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e5) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    private static void w() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f12044k = cls;
            f12045l = cls.getDeclaredField("mVisibleInsets");
            f12046m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f12045l.setAccessible(true);
            f12046m.setAccessible(true);
        } catch (ReflectiveOperationException e5) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e5.getMessage(), e5);
        }
        f12043i = true;
    }

    public static boolean y(int i6, int i7) {
        if ((i6 & 6) == (i7 & 6)) {
            return true;
        }
        return false;
    }

    @Override // n0.P
    public void d(View view) {
        C0929b u6 = u(view);
        if (u6 == null) {
            u6 = C0929b.f7366e;
        }
        x(u6);
    }

    @Override // n0.P
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        AbstractC1453I abstractC1453I = (AbstractC1453I) obj;
        if (!Objects.equals(this.f12051g, abstractC1453I.f12051g) || !y(this.f12052h, abstractC1453I.f12052h)) {
            return false;
        }
        return true;
    }

    @Override // n0.P
    public final C0929b i() {
        if (this.f12049e == null) {
            WindowInsets windowInsets = this.f12047c;
            this.f12049e = C0929b.a(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f12049e;
    }

    @Override // n0.P
    public T k(int i6, int i7, int i8, int i9) {
        AbstractC1452H c1447c;
        T c6 = T.c(null, this.f12047c);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            c1447c = new C1451G(c6);
        } else if (i10 >= 31) {
            c1447c = new C1450F(c6);
        } else if (i10 >= 30) {
            c1447c = new C1449E(c6);
        } else if (i10 >= 29) {
            c1447c = new C1448D(c6);
        } else {
            c1447c = new C1447C(c6);
        }
        c1447c.d(T.a(i(), i6, i7, i8, i9));
        c1447c.c(T.a(g(), i6, i7, i8, i9));
        return c1447c.b();
    }

    @Override // n0.P
    public boolean m() {
        return this.f12047c.isRound();
    }

    @Override // n0.P
    public boolean n(int i6) {
        for (int i7 = 1; i7 <= 512; i7 <<= 1) {
            if ((i6 & i7) != 0 && !v(i7)) {
                return false;
            }
        }
        return true;
    }

    @Override // n0.P
    public void o(C0929b[] c0929bArr) {
        this.f12048d = c0929bArr;
    }

    @Override // n0.P
    public void p(T t6) {
        this.f12050f = t6;
    }

    @Override // n0.P
    public void r(int i6) {
        this.f12052h = i6;
    }

    public C0929b s(int i6, boolean z3) {
        int i7;
        C1457d e5;
        int i8;
        int i9;
        int i10;
        C0929b c0929b = C0929b.f7366e;
        int i11 = 0;
        if (i6 != 1) {
            C0929b c0929b2 = null;
            if (i6 != 2) {
                if (i6 != 8) {
                    if (i6 != 16) {
                        if (i6 != 32) {
                            if (i6 != 64) {
                                if (i6 == 128) {
                                    T t6 = this.f12050f;
                                    if (t6 != null) {
                                        e5 = t6.f12062a.e();
                                    } else {
                                        e5 = e();
                                    }
                                    if (e5 != null) {
                                        int i12 = Build.VERSION.SDK_INT;
                                        if (i12 >= 28) {
                                            i8 = AbstractC0747F.j(e5.f12078a);
                                        } else {
                                            i8 = 0;
                                        }
                                        if (i12 >= 28) {
                                            i9 = AbstractC0747F.l(e5.f12078a);
                                        } else {
                                            i9 = 0;
                                        }
                                        if (i12 >= 28) {
                                            i10 = AbstractC0747F.k(e5.f12078a);
                                        } else {
                                            i10 = 0;
                                        }
                                        if (i12 >= 28) {
                                            i11 = AbstractC0747F.i(e5.f12078a);
                                        }
                                        return C0929b.a(i8, i9, i10, i11);
                                    }
                                }
                            } else {
                                return j();
                            }
                        } else {
                            return f();
                        }
                    } else {
                        return h();
                    }
                } else {
                    C0929b[] c0929bArr = this.f12048d;
                    if (c0929bArr != null) {
                        c0929b2 = c0929bArr[3];
                    }
                    if (c0929b2 != null) {
                        return c0929b2;
                    }
                    C0929b i13 = i();
                    C0929b t7 = t();
                    int i14 = i13.f7370d;
                    if (i14 > t7.f7370d) {
                        return C0929b.a(0, 0, 0, i14);
                    }
                    C0929b c0929b3 = this.f12051g;
                    if (c0929b3 != null && !c0929b3.equals(c0929b) && (i7 = this.f12051g.f7370d) > t7.f7370d) {
                        return C0929b.a(0, 0, 0, i7);
                    }
                }
            } else {
                if (z3) {
                    C0929b t8 = t();
                    C0929b g6 = g();
                    return C0929b.a(Math.max(t8.f7367a, g6.f7367a), 0, Math.max(t8.f7369c, g6.f7369c), Math.max(t8.f7370d, g6.f7370d));
                }
                if ((this.f12052h & 2) == 0) {
                    C0929b i15 = i();
                    T t9 = this.f12050f;
                    if (t9 != null) {
                        c0929b2 = t9.f12062a.g();
                    }
                    int i16 = i15.f7370d;
                    if (c0929b2 != null) {
                        i16 = Math.min(i16, c0929b2.f7370d);
                    }
                    return C0929b.a(i15.f7367a, 0, i15.f7369c, i16);
                }
            }
        } else {
            if (z3) {
                return C0929b.a(0, Math.max(t().f7368b, i().f7368b), 0, 0);
            }
            if ((this.f12052h & 4) == 0) {
                return C0929b.a(0, i().f7368b, 0, 0);
            }
        }
        return c0929b;
    }

    public boolean v(int i6) {
        if (i6 != 1 && i6 != 2) {
            if (i6 == 4) {
                return false;
            }
            if (i6 != 8 && i6 != 128) {
                return true;
            }
        }
        return !s(i6, false).equals(C0929b.f7366e);
    }

    public void x(C0929b c0929b) {
        this.f12051g = c0929b;
    }
}
