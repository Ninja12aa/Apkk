package w0;

import Y2.F4;
import Y2.I4;
import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class V extends d0 {

    /* renamed from: m, reason: collision with root package name */
    public static boolean f12306m = false;

    /* renamed from: n, reason: collision with root package name */
    public static Method f12307n;

    /* renamed from: o, reason: collision with root package name */
    public static Class f12308o;

    /* renamed from: p, reason: collision with root package name */
    public static Field f12309p;

    /* renamed from: q, reason: collision with root package name */
    public static Field f12310q;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f12311c;

    /* renamed from: d, reason: collision with root package name */
    public o0.b[] f12312d;

    /* renamed from: e, reason: collision with root package name */
    public o0.b f12313e;

    /* renamed from: f, reason: collision with root package name */
    public g0 f12314f;

    /* renamed from: g, reason: collision with root package name */
    public o0.b f12315g;

    /* renamed from: h, reason: collision with root package name */
    public int f12316h;

    /* renamed from: i, reason: collision with root package name */
    public int f12317i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public Rect[][] f12318k;

    /* renamed from: l, reason: collision with root package name */
    public Rect[][] f12319l;

    public V(g0 g0Var, WindowInsets windowInsets) {
        super(g0Var);
        this.f12313e = null;
        this.f12318k = new Rect[10][];
        this.f12319l = new Rect[10][];
        this.f12311c = windowInsets;
    }

    private C1821f A(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.f12340a.f12346a.r()) {
            return C1821f.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        r a3 = F4.a(display, 0);
        r a6 = F4.a(display, 1);
        r a7 = F4.a(display, 2);
        r a8 = F4.a(display, 3);
        return C1821f.a(point.x, point.y, false, a3 != null ? a3.f12367b : 0, a6 != null ? a6.f12367b : 0, a7 != null ? a7.f12367b : 0, a8 != null ? a8.f12367b : 0);
    }

    private static List<Rect> B(Rect[][] rectArr, int i5) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i6 = 1; i6 <= 512; i6 <<= 1) {
            if ((i5 & i6) != 0 && (rectArr2 = rectArr[I4.a(i6)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] C(o0.b bVar) {
        ArrayList arrayList = new ArrayList();
        if (bVar.f11396a != 0) {
            arrayList.add(new Rect(0, 0, bVar.f11396a, this.f12317i));
        }
        int i5 = bVar.f11397b;
        if (i5 != 0) {
            arrayList.add(new Rect(0, 0, this.j, i5));
        }
        int i6 = bVar.f11398c;
        if (i6 != 0) {
            int i7 = this.j;
            arrayList.add(new Rect(i7 - i6, 0, i7, this.f12317i));
        }
        int i8 = bVar.f11399d;
        if (i8 != 0) {
            int i9 = this.f12317i;
            arrayList.add(new Rect(0, i9 - i8, this.j, i9));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    @SuppressLint({"WrongConstant"})
    private o0.b D(int i5, boolean z2) {
        o0.b bVar = o0.b.f11395e;
        for (int i6 = 1; i6 <= 512; i6 <<= 1) {
            if ((i5 & i6) != 0) {
                bVar = o0.b.a(bVar, E(i6, z2));
            }
        }
        return bVar;
    }

    private o0.b G() {
        g0 g0Var = this.f12314f;
        return g0Var != null ? g0Var.f12346a.j() : o0.b.f11395e;
    }

    private o0.b H(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f12306m) {
            J();
        }
        Method method = f12307n;
        if (method != null && f12308o != null && f12309p != null) {
            try {
                Object invoke = method.invoke(view, new Object[0]);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f12309p.get(f12310q.get(invoke));
                if (rect != null) {
                    return o0.b.b(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e6) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    private static void J() {
        try {
            f12307n = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f12308o = cls;
            f12309p = cls.getDeclaredField("mVisibleInsets");
            f12310q = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f12309p.setAccessible(true);
            f12310q.setAccessible(true);
        } catch (ReflectiveOperationException e6) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
        }
        f12306m = true;
    }

    public static boolean L(int i5, int i6) {
        return (i5 & 6) == (i6 & 6);
    }

    public o0.b E(int i5, boolean z2) {
        o0.b j;
        int i6;
        o0.b bVar = o0.b.f11395e;
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 8) {
                    o0.b[] bVarArr = this.f12312d;
                    j = bVarArr != null ? bVarArr[I4.a(8)] : null;
                    if (j != null) {
                        return j;
                    }
                    o0.b l6 = l();
                    o0.b G5 = G();
                    int i7 = l6.f11399d;
                    if (i7 > G5.f11399d) {
                        return o0.b.b(0, 0, 0, i7);
                    }
                    o0.b bVar2 = this.f12315g;
                    if (bVar2 != null && !bVar2.equals(bVar) && (i6 = this.f12315g.f11399d) > G5.f11399d) {
                        return o0.b.b(0, 0, 0, i6);
                    }
                } else {
                    if (i5 == 16) {
                        return k();
                    }
                    if (i5 == 32) {
                        return i();
                    }
                    if (i5 == 64) {
                        return m();
                    }
                    if (i5 == 128) {
                        g0 g0Var = this.f12314f;
                        C1819d g2 = g0Var != null ? g0Var.f12346a.g() : g();
                        if (g2 != null) {
                            int i8 = Build.VERSION.SDK_INT;
                            return o0.b.b(i8 >= 28 ? k0.l.i(g2.f12338a) : 0, i8 >= 28 ? k0.l.k(g2.f12338a) : 0, i8 >= 28 ? k0.l.j(g2.f12338a) : 0, i8 >= 28 ? k0.l.h(g2.f12338a) : 0);
                        }
                    }
                }
            } else {
                if (z2) {
                    o0.b G6 = G();
                    o0.b j6 = j();
                    return o0.b.b(Math.max(G6.f11396a, j6.f11396a), 0, Math.max(G6.f11398c, j6.f11398c), Math.max(G6.f11399d, j6.f11399d));
                }
                if ((this.f12316h & 2) == 0) {
                    o0.b l7 = l();
                    g0 g0Var2 = this.f12314f;
                    j = g0Var2 != null ? g0Var2.f12346a.j() : null;
                    int i9 = l7.f11399d;
                    if (j != null) {
                        i9 = Math.min(i9, j.f11399d);
                    }
                    return o0.b.b(l7.f11396a, 0, l7.f11398c, i9);
                }
            }
        } else {
            if (z2) {
                return o0.b.b(0, Math.max(G().f11397b, l().f11397b), 0, 0);
            }
            if ((this.f12316h & 4) == 0) {
                return o0.b.b(0, l().f11397b, 0, 0);
            }
        }
        return bVar;
    }

    public o0.b F(int i5) {
        return D(i5, true);
    }

    public boolean I(int i5) {
        if (i5 != 1 && i5 != 2) {
            if (i5 == 4) {
                return false;
            }
            if (i5 != 8 && i5 != 128) {
                return true;
            }
        }
        return !E(i5, false).equals(o0.b.f11395e);
    }

    public void K(o0.b bVar) {
        this.f12315g = bVar;
    }

    @Override // w0.d0
    public void d(View view) {
        this.j = view.getWidth();
        this.f12317i = view.getHeight();
        o0.b H5 = H(view);
        if (H5 == null) {
            H5 = o0.b.f11395e;
        }
        K(H5);
    }

    @Override // w0.d0
    public List<Rect> e(int i5) {
        return B(this.f12318k, i5);
    }

    @Override // w0.d0
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        V v3 = (V) obj;
        return Objects.equals(this.f12315g, v3.f12315g) && L(this.f12316h, v3.f12316h);
    }

    @Override // w0.d0
    public List<Rect> f(int i5) {
        return B(this.f12319l, i5);
    }

    @Override // w0.d0
    public o0.b h(int i5) {
        return D(i5, false);
    }

    @Override // w0.d0
    public final o0.b l() {
        if (this.f12313e == null) {
            WindowInsets windowInsets = this.f12311c;
            this.f12313e = o0.b.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f12313e;
    }

    @Override // w0.d0
    public void n(View view) {
        A(view);
    }

    @Override // w0.d0
    @SuppressLint({"WrongConstant"})
    public void o() {
        for (int i5 = 1; i5 <= 512; i5 <<= 1) {
            int a3 = I4.a(i5);
            this.f12318k[a3] = C(h(i5));
            if (i5 != 8) {
                this.f12319l[a3] = C(F(i5));
            }
        }
    }

    @Override // w0.d0
    public g0 p(int i5, int i6, int i7, int i8) {
        g0 c6 = g0.c(this.f12311c, null);
        int i9 = Build.VERSION.SDK_INT;
        U t3 = i9 >= 36 ? new T(c6) : i9 >= 35 ? new S(c6) : i9 >= 34 ? new Q(c6) : i9 >= 31 ? new P(c6) : i9 >= 30 ? new O(c6) : i9 >= 29 ? new N(c6) : new L(c6);
        t3.h(g0.a(l(), i5, i6, i7, i8));
        t3.f(g0.a(j(), i5, i6, i7, i8));
        return t3.b();
    }

    @Override // w0.d0
    public boolean r() {
        return this.f12311c.isRound();
    }

    @Override // w0.d0
    @SuppressLint({"WrongConstant"})
    public boolean s(int i5) {
        for (int i6 = 1; i6 <= 512; i6 <<= 1) {
            if ((i5 & i6) != 0 && !I(i6)) {
                return false;
            }
        }
        return true;
    }

    @Override // w0.d0
    public void u(o0.b[] bVarArr) {
        this.f12312d = bVarArr;
    }

    @Override // w0.d0
    public void v(g0 g0Var) {
        this.f12314f = g0Var;
    }

    @Override // w0.d0
    public void x(int i5) {
        this.f12316h = i5;
    }

    @Override // w0.d0
    public void y(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f12318k = (Rect[][]) rectArr.clone();
    }

    @Override // w0.d0
    public void z(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f12319l = (Rect[][]) rectArr.clone();
    }

    @Override // w0.d0
    public void t(C1821f c1821f) {
    }
}
