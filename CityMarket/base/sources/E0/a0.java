package E0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: WindowInsetsCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public static final a0 f1527b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f1528a;

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    @SuppressLint({"SoonBlockedPrivateApi"})
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Field f1529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Field f1530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Field f1531c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final boolean f1532d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f1529a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f1530b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f1531c = declaredField3;
                declaredField3.setAccessible(true);
                f1532d = true;
            } catch (ReflectiveOperationException e10) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e10.getMessage(), e10);
            }
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f f1533a;

        public b() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f1533a = new e();
            } else if (i10 >= 29) {
                this.f1533a = new d();
            } else {
                this.f1533a = new c();
            }
        }

        public b(@NonNull a0 a0Var) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                this.f1533a = new e(a0Var);
            } else if (i10 >= 29) {
                this.f1533a = new d(a0Var);
            } else {
                this.f1533a = new c(a0Var);
            }
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static Field f1534e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static boolean f1535f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static Constructor<WindowInsets> f1536g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static boolean f1537h;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public WindowInsets f1538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p318u0.b f1539d;

        public c() {
            this.f1538c = i();
        }

        public c(@NonNull a0 a0Var) {
            super(a0Var);
            this.f1538c = a0Var.f();
        }

        private static WindowInsets i() {
            if (!f1535f) {
                try {
                    f1534e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f1535f = true;
            }
            Field field = f1534e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e11) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
                }
            }
            if (!f1537h) {
                try {
                    f1536g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f1537h = true;
            }
            Constructor<WindowInsets> constructor = f1536g;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // E0.a0.f
        @NonNull
        public a0 b() {
            a();
            a0 a0VarG = a0.g(null, this.f1538c);
            p318u0.b[] bVarArr = this.f1542b;
            l lVar = a0VarG.f1528a;
            lVar.q(bVarArr);
            lVar.t(this.f1539d);
            return a0VarG;
        }

        @Override // E0.a0.f
        public void e(p318u0.b bVar) {
            this.f1539d = bVar;
        }

        @Override // E0.a0.f
        public void g(@NonNull p318u0.b bVar) {
            WindowInsets windowInsets = this.f1538c;
            if (windowInsets != null) {
                this.f1538c = windowInsets.replaceSystemWindowInsets(bVar.f36476a, bVar.f36477b, bVar.f36478c, bVar.f36479d);
            }
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class d extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WindowInsets.Builder f1540c;

        public d() {
            this.f1540c = b0.j();
        }

        public d(@NonNull a0 a0Var) {
            super(a0Var);
            WindowInsets windowInsetsF = a0Var.f();
            this.f1540c = windowInsetsF != null ? A.N.o(windowInsetsF) : b0.j();
        }

        @Override // E0.a0.f
        @NonNull
        public a0 b() {
            a();
            a0 a0VarG = a0.g(null, this.f1540c.build());
            a0VarG.f1528a.q(this.f1542b);
            return a0VarG;
        }

        @Override // E0.a0.f
        public void d(@NonNull p318u0.b bVar) {
            this.f1540c.setMandatorySystemGestureInsets(bVar.d());
        }

        @Override // E0.a0.f
        public void e(@NonNull p318u0.b bVar) {
            this.f1540c.setStableInsets(bVar.d());
        }

        @Override // E0.a0.f
        public void f(@NonNull p318u0.b bVar) {
            this.f1540c.setSystemGestureInsets(bVar.d());
        }

        @Override // E0.a0.f
        public void g(@NonNull p318u0.b bVar) {
            this.f1540c.setSystemWindowInsets(bVar.d());
        }

        @Override // E0.a0.f
        public void h(@NonNull p318u0.b bVar) {
            this.f1540c.setTappableElementInsets(bVar.d());
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class e extends d {
        public e() {
        }

        public e(@NonNull a0 a0Var) {
            super(a0Var);
        }

        @Override // E0.a0.f
        public void c(int i10, @NonNull p318u0.b bVar) {
            this.f1540c.setInsets(n.a(i10), bVar.d());
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a0 f1541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public p318u0.b[] f1542b;

        public f() {
            this(new a0((a0) null));
        }

        public f(@NonNull a0 a0Var) {
            this.f1541a = a0Var;
        }

        public final void a() {
            p318u0.b[] bVarArr = this.f1542b;
            if (bVarArr != null) {
                p318u0.b bVarG = bVarArr[0];
                p318u0.b bVarG2 = bVarArr[1];
                a0 a0Var = this.f1541a;
                if (bVarG2 == null) {
                    bVarG2 = a0Var.f1528a.g(2);
                }
                if (bVarG == null) {
                    bVarG = a0Var.f1528a.g(1);
                }
                g(p318u0.b.a(bVarG, bVarG2));
                p318u0.b bVar = this.f1542b[m.a(16)];
                if (bVar != null) {
                    f(bVar);
                }
                p318u0.b bVar2 = this.f1542b[m.a(32)];
                if (bVar2 != null) {
                    d(bVar2);
                }
                p318u0.b bVar3 = this.f1542b[m.a(64)];
                if (bVar3 != null) {
                    h(bVar3);
                }
            }
        }

        @NonNull
        public a0 b() {
            a();
            return this.f1541a;
        }

        public void c(int i10, @NonNull p318u0.b bVar) {
            if (this.f1542b == null) {
                this.f1542b = new p318u0.b[9];
            }
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    this.f1542b[m.a(i11)] = bVar;
                }
            }
        }

        public void d(@NonNull p318u0.b bVar) {
        }

        public void e(@NonNull p318u0.b bVar) {
        }

        public void f(@NonNull p318u0.b bVar) {
        }

        public void g(@NonNull p318u0.b bVar) {
        }

        public void h(@NonNull p318u0.b bVar) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class g extends l {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static boolean f1543h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Method f1544i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static Class<?> f1545j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static Field f1546k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static Field f1547l;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NonNull
        public final WindowInsets f1548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p318u0.b[] f1549d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p318u0.b f1550e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public a0 f1551f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public p318u0.b f1552g;

        public g(@NonNull a0 a0Var, @NonNull g gVar) {
            this(a0Var, new WindowInsets(gVar.f1548c));
        }

        public g(@NonNull a0 a0Var, @NonNull WindowInsets windowInsets) {
            super(a0Var);
            this.f1550e = null;
            this.f1548c = windowInsets;
        }

        @NonNull
        @SuppressLint({"WrongConstant"})
        private p318u0.b u(int i10, boolean z10) {
            p318u0.b bVarA = p318u0.b.f36475e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    bVarA = p318u0.b.a(bVarA, v(i11, z10));
                }
            }
            return bVarA;
        }

        private p318u0.b w() {
            a0 a0Var = this.f1551f;
            return a0Var != null ? a0Var.f1528a.i() : p318u0.b.f36475e;
        }

        private p318u0.b x(@NonNull View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f1543h) {
                z();
            }
            Method method = f1544i;
            if (method != null && f1545j != null && f1546k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f1546k.get(f1547l.get(objInvoke));
                    if (rect == null) {
                        return null;
                    }
                    p318u0.b bVar = p318u0.b.f36475e;
                    return p318u0.b.b(rect.left, rect.top, rect.right, rect.bottom);
                } catch (ReflectiveOperationException e10) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void z() {
            try {
                f1544i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f1545j = cls;
                f1546k = cls.getDeclaredField("mVisibleInsets");
                f1547l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f1546k.setAccessible(true);
                f1547l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f1543h = true;
        }

        @Override // E0.a0.l
        public void d(@NonNull View view) {
            p318u0.b bVarX = x(view);
            if (bVarX == null) {
                bVarX = p318u0.b.f36475e;
            }
            r(bVarX);
        }

        @Override // E0.a0.l
        public void e(@NonNull a0 a0Var) {
            a0Var.f1528a.s(this.f1551f);
            a0Var.f1528a.r(this.f1552g);
        }

        @Override // E0.a0.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f1552g, ((g) obj).f1552g);
            }
            return false;
        }

        @Override // E0.a0.l
        @NonNull
        public p318u0.b g(int i10) {
            return u(i10, false);
        }

        @Override // E0.a0.l
        @NonNull
        public final p318u0.b k() {
            if (this.f1550e == null) {
                WindowInsets windowInsets = this.f1548c;
                this.f1550e = p318u0.b.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
            }
            return this.f1550e;
        }

        @Override // E0.a0.l
        @NonNull
        public a0 m(int i10, int i11, int i12, int i13) {
            b bVar = new b(a0.g(null, this.f1548c));
            p318u0.b bVarE = a0.e(k(), i10, i11, i12, i13);
            f fVar = bVar.f1533a;
            fVar.g(bVarE);
            fVar.e(a0.e(i(), i10, i11, i12, i13));
            return fVar.b();
        }

        @Override // E0.a0.l
        public boolean o() {
            return this.f1548c.isRound();
        }

        @Override // E0.a0.l
        @SuppressLint({"WrongConstant"})
        public boolean p(int i10) {
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0 && !y(i11)) {
                    return false;
                }
            }
            return true;
        }

        @Override // E0.a0.l
        public void q(p318u0.b[] bVarArr) {
            this.f1549d = bVarArr;
        }

        @Override // E0.a0.l
        public void r(@NonNull p318u0.b bVar) {
            this.f1552g = bVar;
        }

        @Override // E0.a0.l
        public void s(a0 a0Var) {
            this.f1551f = a0Var;
        }

        @NonNull
        public p318u0.b v(int i10, boolean z10) {
            p318u0.b bVarI;
            int i11;
            if (i10 == 1) {
                return z10 ? p318u0.b.b(0, Math.max(w().f36477b, k().f36477b), 0, 0) : p318u0.b.b(0, k().f36477b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    p318u0.b bVarW = w();
                    p318u0.b bVarI2 = i();
                    return p318u0.b.b(Math.max(bVarW.f36476a, bVarI2.f36476a), 0, Math.max(bVarW.f36478c, bVarI2.f36478c), Math.max(bVarW.f36479d, bVarI2.f36479d));
                }
                p318u0.b bVarK = k();
                a0 a0Var = this.f1551f;
                bVarI = a0Var != null ? a0Var.f1528a.i() : null;
                int iMin = bVarK.f36479d;
                if (bVarI != null) {
                    iMin = Math.min(iMin, bVarI.f36479d);
                }
                return p318u0.b.b(bVarK.f36476a, 0, bVarK.f36478c, iMin);
            }
            if (i10 == 8) {
                p318u0.b[] bVarArr = this.f1549d;
                bVarI = bVarArr != null ? bVarArr[m.a(8)] : null;
                if (bVarI != null) {
                    return bVarI;
                }
                p318u0.b bVarK2 = k();
                p318u0.b bVarW2 = w();
                int i12 = bVarK2.f36479d;
                if (i12 > bVarW2.f36479d) {
                    return p318u0.b.b(0, 0, 0, i12);
                }
                p318u0.b bVar = this.f1552g;
                return (bVar == null || bVar.equals(p318u0.b.f36475e) || (i11 = this.f1552g.f36479d) <= bVarW2.f36479d) ? p318u0.b.f36475e : p318u0.b.b(0, 0, 0, i11);
            }
            if (i10 == 16) {
                return j();
            }
            if (i10 == 32) {
                return h();
            }
            if (i10 == 64) {
                return l();
            }
            if (i10 != 128) {
                return p318u0.b.f36475e;
            }
            a0 a0Var2 = this.f1551f;
            C0588i c0588iF = a0Var2 != null ? a0Var2.f1528a.f() : f();
            if (c0588iF == null) {
                return p318u0.b.f36475e;
            }
            int i13 = Build.VERSION.SDK_INT;
            return p318u0.b.b(i13 >= 28 ? C0588i.a.d(c0588iF.f1591a) : 0, i13 >= 28 ? C0588i.a.f(c0588iF.f1591a) : 0, i13 >= 28 ? C0588i.a.e(c0588iF.f1591a) : 0, i13 >= 28 ? C0588i.a.c(c0588iF.f1591a) : 0);
        }

        public boolean y(int i10) {
            if (i10 != 1 && i10 != 2) {
                if (i10 == 4) {
                    return false;
                }
                if (i10 != 8 && i10 != 128) {
                    return true;
                }
            }
            return !v(i10, false).equals(p318u0.b.f36475e);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class h extends g {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public p318u0.b f1553m;

        public h(@NonNull a0 a0Var, @NonNull h hVar) {
            super(a0Var, hVar);
            this.f1553m = null;
            this.f1553m = hVar.f1553m;
        }

        public h(@NonNull a0 a0Var, @NonNull WindowInsets windowInsets) {
            super(a0Var, windowInsets);
            this.f1553m = null;
        }

        @Override // E0.a0.l
        @NonNull
        public a0 b() {
            return a0.g(null, this.f1548c.consumeStableInsets());
        }

        @Override // E0.a0.l
        @NonNull
        public a0 c() {
            return a0.g(null, this.f1548c.consumeSystemWindowInsets());
        }

        @Override // E0.a0.l
        @NonNull
        public final p318u0.b i() {
            if (this.f1553m == null) {
                WindowInsets windowInsets = this.f1548c;
                this.f1553m = p318u0.b.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
            }
            return this.f1553m;
        }

        @Override // E0.a0.l
        public boolean n() {
            return this.f1548c.isConsumed();
        }

        @Override // E0.a0.l
        public void t(p318u0.b bVar) {
            this.f1553m = bVar;
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class i extends h {
        public i(@NonNull a0 a0Var, @NonNull i iVar) {
            super(a0Var, iVar);
        }

        public i(@NonNull a0 a0Var, @NonNull WindowInsets windowInsets) {
            super(a0Var, windowInsets);
        }

        @Override // E0.a0.l
        @NonNull
        public a0 a() {
            return a0.g(null, this.f1548c.consumeDisplayCutout());
        }

        @Override // E0.a0.g, E0.a0.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f1548c, iVar.f1548c) && Objects.equals(this.f1552g, iVar.f1552g);
        }

        @Override // E0.a0.l
        public C0588i f() {
            return C0588i.a(this.f1548c.getDisplayCutout());
        }

        @Override // E0.a0.l
        public int hashCode() {
            return this.f1548c.hashCode();
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class j extends i {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public p318u0.b f1554n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public p318u0.b f1555o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public p318u0.b f1556p;

        public j(@NonNull a0 a0Var, @NonNull j jVar) {
            super(a0Var, jVar);
            this.f1554n = null;
            this.f1555o = null;
            this.f1556p = null;
        }

        public j(@NonNull a0 a0Var, @NonNull WindowInsets windowInsets) {
            super(a0Var, windowInsets);
            this.f1554n = null;
            this.f1555o = null;
            this.f1556p = null;
        }

        @Override // E0.a0.l
        @NonNull
        public p318u0.b h() {
            if (this.f1555o == null) {
                this.f1555o = p318u0.b.c(this.f1548c.getMandatorySystemGestureInsets());
            }
            return this.f1555o;
        }

        @Override // E0.a0.l
        @NonNull
        public p318u0.b j() {
            if (this.f1554n == null) {
                this.f1554n = p318u0.b.c(this.f1548c.getSystemGestureInsets());
            }
            return this.f1554n;
        }

        @Override // E0.a0.l
        @NonNull
        public p318u0.b l() {
            if (this.f1556p == null) {
                this.f1556p = p318u0.b.c(this.f1548c.getTappableElementInsets());
            }
            return this.f1556p;
        }

        @Override // E0.a0.g, E0.a0.l
        @NonNull
        public a0 m(int i10, int i11, int i12, int i13) {
            return a0.g(null, this.f1548c.inset(i10, i11, i12, i13));
        }

        @Override // E0.a0.h, E0.a0.l
        public void t(p318u0.b bVar) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class k extends j {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @NonNull
        public static final a0 f1557q = a0.g(null, WindowInsets.CONSUMED);

        public k(@NonNull a0 a0Var, @NonNull k kVar) {
            super(a0Var, kVar);
        }

        public k(@NonNull a0 a0Var, @NonNull WindowInsets windowInsets) {
            super(a0Var, windowInsets);
        }

        @Override // E0.a0.g, E0.a0.l
        public final void d(@NonNull View view) {
        }

        @Override // E0.a0.g, E0.a0.l
        @NonNull
        public p318u0.b g(int i10) {
            return p318u0.b.c(this.f1548c.getInsets(n.a(i10)));
        }

        @Override // E0.a0.g, E0.a0.l
        public boolean p(int i10) {
            return this.f1548c.isVisible(n.a(i10));
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static class l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public static final a0 f1558b = new b().f1533a.b().f1528a.a().f1528a.b().f1528a.c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a0 f1559a;

        public l(@NonNull a0 a0Var) {
            this.f1559a = a0Var;
        }

        @NonNull
        public a0 a() {
            return this.f1559a;
        }

        @NonNull
        public a0 b() {
            return this.f1559a;
        }

        @NonNull
        public a0 c() {
            return this.f1559a;
        }

        public void d(@NonNull View view) {
        }

        public void e(@NonNull a0 a0Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && Objects.equals(k(), lVar.k()) && Objects.equals(i(), lVar.i()) && Objects.equals(f(), lVar.f());
        }

        public C0588i f() {
            return null;
        }

        @NonNull
        public p318u0.b g(int i10) {
            return p318u0.b.f36475e;
        }

        @NonNull
        public p318u0.b h() {
            return k();
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        @NonNull
        public p318u0.b i() {
            return p318u0.b.f36475e;
        }

        @NonNull
        public p318u0.b j() {
            return k();
        }

        @NonNull
        public p318u0.b k() {
            return p318u0.b.f36475e;
        }

        @NonNull
        public p318u0.b l() {
            return k();
        }

        @NonNull
        public a0 m(int i10, int i11, int i12, int i13) {
            return f1558b;
        }

        public boolean n() {
            return false;
        }

        public boolean o() {
            return false;
        }

        public boolean p(int i10) {
            return true;
        }

        public void q(p318u0.b[] bVarArr) {
        }

        public void r(@NonNull p318u0.b bVar) {
        }

        public void s(a0 a0Var) {
        }

        public void t(p318u0.b bVar) {
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class m {
        private m() {
        }

        public static int a(int i10) {
            if (i10 == 1) {
                return 0;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 4) {
                return 2;
            }
            if (i10 == 8) {
                return 3;
            }
            if (i10 == 16) {
                return 4;
            }
            if (i10 == 32) {
                return 5;
            }
            if (i10 == 64) {
                return 6;
            }
            if (i10 == 128) {
                return 7;
            }
            if (i10 == 256) {
                return 8;
            }
            throw new IllegalArgumentException(Dc.a.k(i10, "type needs to be >= FIRST and <= LAST, type="));
        }
    }

    /* JADX INFO: compiled from: WindowInsetsCompat.java */
    public static final class n {
        private n() {
        }

        public static int a(int i10) {
            int iStatusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= iStatusBars;
                }
            }
            return i11;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f1527b = k.f1557q;
        } else {
            f1527b = l.f1558b;
        }
    }

    public a0(a0 a0Var) {
        if (a0Var == null) {
            this.f1528a = new l(this);
            return;
        }
        l lVar = a0Var.f1528a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30 && (lVar instanceof k)) {
            this.f1528a = new k(this, (k) lVar);
        } else if (i10 >= 29 && (lVar instanceof j)) {
            this.f1528a = new j(this, (j) lVar);
        } else if (i10 >= 28 && (lVar instanceof i)) {
            this.f1528a = new i(this, (i) lVar);
        } else if (lVar instanceof h) {
            this.f1528a = new h(this, (h) lVar);
        } else if (lVar instanceof g) {
            this.f1528a = new g(this, (g) lVar);
        } else {
            this.f1528a = new l(this);
        }
        lVar.e(this);
    }

    private a0(@NonNull WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f1528a = new k(this, windowInsets);
            return;
        }
        if (i10 >= 29) {
            this.f1528a = new j(this, windowInsets);
        } else if (i10 >= 28) {
            this.f1528a = new i(this, windowInsets);
        } else {
            this.f1528a = new h(this, windowInsets);
        }
    }

    public static p318u0.b e(@NonNull p318u0.b bVar, int i10, int i11, int i12, int i13) {
        int iMax = Math.max(0, bVar.f36476a - i10);
        int iMax2 = Math.max(0, bVar.f36477b - i11);
        int iMax3 = Math.max(0, bVar.f36478c - i12);
        int iMax4 = Math.max(0, bVar.f36479d - i13);
        return (iMax == i10 && iMax2 == i11 && iMax3 == i12 && iMax4 == i13) ? bVar : p318u0.b.b(iMax, iMax2, iMax3, iMax4);
    }

    @NonNull
    public static a0 g(View view, @NonNull WindowInsets windowInsets) {
        windowInsets.getClass();
        a0 a0Var = new a0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            a0 a0VarA = L.e.a(view);
            l lVar = a0Var.f1528a;
            lVar.s(a0VarA);
            lVar.d(view.getRootView());
        }
        return a0Var;
    }

    @Deprecated
    public final int a() {
        return this.f1528a.k().f36479d;
    }

    @Deprecated
    public final int b() {
        return this.f1528a.k().f36476a;
    }

    @Deprecated
    public final int c() {
        return this.f1528a.k().f36478c;
    }

    @Deprecated
    public final int d() {
        return this.f1528a.k().f36477b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        return Objects.equals(this.f1528a, ((a0) obj).f1528a);
    }

    public final WindowInsets f() {
        l lVar = this.f1528a;
        if (lVar instanceof g) {
            return ((g) lVar).f1548c;
        }
        return null;
    }

    public final int hashCode() {
        l lVar = this.f1528a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }
}
