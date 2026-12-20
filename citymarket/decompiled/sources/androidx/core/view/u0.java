package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* loaded from: classes.dex */
public class u0 {

    /* renamed from: b, reason: collision with root package name */
    public static final u0 f3110b;

    /* renamed from: a, reason: collision with root package name */
    private final l f3111a;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static Field f3112a;

        /* renamed from: b, reason: collision with root package name */
        private static Field f3113b;

        /* renamed from: c, reason: collision with root package name */
        private static Field f3114c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f3115d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f3112a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f3113b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f3114c = declaredField3;
                declaredField3.setAccessible(true);
                f3115d = true;
            } catch (ReflectiveOperationException e10) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e10.getMessage(), e10);
            }
        }

        public static u0 a(View view) {
            if (f3115d && view.isAttachedToWindow()) {
                try {
                    Object obj = f3112a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f3113b.get(obj);
                        Rect rect2 = (Rect) f3114c.get(obj);
                        if (rect != null && rect2 != null) {
                            u0 a10 = new b().b(androidx.core.graphics.e.c(rect)).c(androidx.core.graphics.e.c(rect2)).a();
                            a10.t(a10);
                            a10.d(view.getRootView());
                            return a10;
                        }
                    }
                } catch (IllegalAccessException e10) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e10.getMessage(), e10);
                }
            }
            return null;
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final f f3116a;

        public b() {
            int i10 = Build.VERSION.SDK_INT;
            this.f3116a = i10 >= 30 ? new e() : i10 >= 29 ? new d() : new c();
        }

        public u0 a() {
            return this.f3116a.b();
        }

        public b b(androidx.core.graphics.e eVar) {
            this.f3116a.d(eVar);
            return this;
        }

        public b c(androidx.core.graphics.e eVar) {
            this.f3116a.f(eVar);
            return this;
        }

        public b(u0 u0Var) {
            int i10 = Build.VERSION.SDK_INT;
            this.f3116a = i10 >= 30 ? new e(u0Var) : i10 >= 29 ? new d(u0Var) : new c(u0Var);
        }
    }

    private static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private static Field f3117e = null;

        /* renamed from: f, reason: collision with root package name */
        private static boolean f3118f = false;

        /* renamed from: g, reason: collision with root package name */
        private static Constructor f3119g = null;

        /* renamed from: h, reason: collision with root package name */
        private static boolean f3120h = false;

        /* renamed from: c, reason: collision with root package name */
        private WindowInsets f3121c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.e f3122d;

        c() {
            this.f3121c = h();
        }

        private static WindowInsets h() {
            if (!f3118f) {
                try {
                    f3117e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e10) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
                }
                f3118f = true;
            }
            Field field = f3117e;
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
            if (!f3120h) {
                try {
                    f3119g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e12) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
                }
                f3120h = true;
            }
            Constructor constructor = f3119g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e13) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
                }
            }
            return null;
        }

        @Override // androidx.core.view.u0.f
        u0 b() {
            a();
            u0 w10 = u0.w(this.f3121c);
            w10.r(this.f3125b);
            w10.u(this.f3122d);
            return w10;
        }

        @Override // androidx.core.view.u0.f
        void d(androidx.core.graphics.e eVar) {
            this.f3122d = eVar;
        }

        @Override // androidx.core.view.u0.f
        void f(androidx.core.graphics.e eVar) {
            WindowInsets windowInsets = this.f3121c;
            if (windowInsets != null) {
                this.f3121c = windowInsets.replaceSystemWindowInsets(eVar.f2852a, eVar.f2853b, eVar.f2854c, eVar.f2855d);
            }
        }

        c(u0 u0Var) {
            super(u0Var);
            this.f3121c = u0Var.v();
        }
    }

    private static class d extends f {

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f3123c;

        d() {
            this.f3123c = b1.a();
        }

        @Override // androidx.core.view.u0.f
        u0 b() {
            WindowInsets build;
            a();
            build = this.f3123c.build();
            u0 w10 = u0.w(build);
            w10.r(this.f3125b);
            return w10;
        }

        @Override // androidx.core.view.u0.f
        void c(androidx.core.graphics.e eVar) {
            this.f3123c.setMandatorySystemGestureInsets(eVar.e());
        }

        @Override // androidx.core.view.u0.f
        void d(androidx.core.graphics.e eVar) {
            this.f3123c.setStableInsets(eVar.e());
        }

        @Override // androidx.core.view.u0.f
        void e(androidx.core.graphics.e eVar) {
            this.f3123c.setSystemGestureInsets(eVar.e());
        }

        @Override // androidx.core.view.u0.f
        void f(androidx.core.graphics.e eVar) {
            this.f3123c.setSystemWindowInsets(eVar.e());
        }

        @Override // androidx.core.view.u0.f
        void g(androidx.core.graphics.e eVar) {
            this.f3123c.setTappableElementInsets(eVar.e());
        }

        d(u0 u0Var) {
            super(u0Var);
            WindowInsets v10 = u0Var.v();
            this.f3123c = v10 != null ? c1.a(v10) : b1.a();
        }
    }

    private static class e extends d {
        e() {
        }

        e(u0 u0Var) {
            super(u0Var);
        }
    }

    private static class f {

        /* renamed from: a, reason: collision with root package name */
        private final u0 f3124a;

        /* renamed from: b, reason: collision with root package name */
        androidx.core.graphics.e[] f3125b;

        f() {
            this(new u0((u0) null));
        }

        protected final void a() {
            androidx.core.graphics.e[] eVarArr = this.f3125b;
            if (eVarArr != null) {
                androidx.core.graphics.e eVar = eVarArr[m.a(1)];
                androidx.core.graphics.e eVar2 = this.f3125b[m.a(2)];
                if (eVar2 == null) {
                    eVar2 = this.f3124a.f(2);
                }
                if (eVar == null) {
                    eVar = this.f3124a.f(1);
                }
                f(androidx.core.graphics.e.a(eVar, eVar2));
                androidx.core.graphics.e eVar3 = this.f3125b[m.a(16)];
                if (eVar3 != null) {
                    e(eVar3);
                }
                androidx.core.graphics.e eVar4 = this.f3125b[m.a(32)];
                if (eVar4 != null) {
                    c(eVar4);
                }
                androidx.core.graphics.e eVar5 = this.f3125b[m.a(64)];
                if (eVar5 != null) {
                    g(eVar5);
                }
            }
        }

        abstract u0 b();

        void c(androidx.core.graphics.e eVar) {
        }

        abstract void d(androidx.core.graphics.e eVar);

        void e(androidx.core.graphics.e eVar) {
        }

        abstract void f(androidx.core.graphics.e eVar);

        void g(androidx.core.graphics.e eVar) {
        }

        f(u0 u0Var) {
            this.f3124a = u0Var;
        }
    }

    private static class g extends l {

        /* renamed from: h, reason: collision with root package name */
        private static boolean f3126h = false;

        /* renamed from: i, reason: collision with root package name */
        private static Method f3127i;

        /* renamed from: j, reason: collision with root package name */
        private static Class f3128j;

        /* renamed from: k, reason: collision with root package name */
        private static Field f3129k;

        /* renamed from: l, reason: collision with root package name */
        private static Field f3130l;

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets f3131c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.e[] f3132d;

        /* renamed from: e, reason: collision with root package name */
        private androidx.core.graphics.e f3133e;

        /* renamed from: f, reason: collision with root package name */
        private u0 f3134f;

        /* renamed from: g, reason: collision with root package name */
        androidx.core.graphics.e f3135g;

        g(u0 u0Var, WindowInsets windowInsets) {
            super(u0Var);
            this.f3133e = null;
            this.f3131c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private androidx.core.graphics.e t(int i10, boolean z10) {
            androidx.core.graphics.e eVar = androidx.core.graphics.e.f2851e;
            for (int i11 = 1; i11 <= 256; i11 <<= 1) {
                if ((i10 & i11) != 0) {
                    eVar = androidx.core.graphics.e.a(eVar, u(i11, z10));
                }
            }
            return eVar;
        }

        private androidx.core.graphics.e v() {
            u0 u0Var = this.f3134f;
            return u0Var != null ? u0Var.h() : androidx.core.graphics.e.f2851e;
        }

        private androidx.core.graphics.e w(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f3126h) {
                x();
            }
            Method method = f3127i;
            if (method != null && f3128j != null && f3129k != null) {
                try {
                    Object invoke = method.invoke(view, new Object[0]);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f3129k.get(f3130l.get(invoke));
                    if (rect != null) {
                        return androidx.core.graphics.e.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e10) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void x() {
            try {
                f3127i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f3128j = cls;
                f3129k = cls.getDeclaredField("mVisibleInsets");
                f3130l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f3129k.setAccessible(true);
                f3130l.setAccessible(true);
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
            f3126h = true;
        }

        @Override // androidx.core.view.u0.l
        void d(View view) {
            androidx.core.graphics.e w10 = w(view);
            if (w10 == null) {
                w10 = androidx.core.graphics.e.f2851e;
            }
            q(w10);
        }

        @Override // androidx.core.view.u0.l
        void e(u0 u0Var) {
            u0Var.t(this.f3134f);
            u0Var.s(this.f3135g);
        }

        @Override // androidx.core.view.u0.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f3135g, ((g) obj).f3135g);
            }
            return false;
        }

        @Override // androidx.core.view.u0.l
        public androidx.core.graphics.e g(int i10) {
            return t(i10, false);
        }

        @Override // androidx.core.view.u0.l
        final androidx.core.graphics.e k() {
            if (this.f3133e == null) {
                this.f3133e = androidx.core.graphics.e.b(this.f3131c.getSystemWindowInsetLeft(), this.f3131c.getSystemWindowInsetTop(), this.f3131c.getSystemWindowInsetRight(), this.f3131c.getSystemWindowInsetBottom());
            }
            return this.f3133e;
        }

        @Override // androidx.core.view.u0.l
        u0 m(int i10, int i11, int i12, int i13) {
            b bVar = new b(u0.w(this.f3131c));
            bVar.c(u0.o(k(), i10, i11, i12, i13));
            bVar.b(u0.o(i(), i10, i11, i12, i13));
            return bVar.a();
        }

        @Override // androidx.core.view.u0.l
        boolean o() {
            return this.f3131c.isRound();
        }

        @Override // androidx.core.view.u0.l
        public void p(androidx.core.graphics.e[] eVarArr) {
            this.f3132d = eVarArr;
        }

        @Override // androidx.core.view.u0.l
        void q(androidx.core.graphics.e eVar) {
            this.f3135g = eVar;
        }

        @Override // androidx.core.view.u0.l
        void r(u0 u0Var) {
            this.f3134f = u0Var;
        }

        protected androidx.core.graphics.e u(int i10, boolean z10) {
            androidx.core.graphics.e h10;
            int i11;
            if (i10 == 1) {
                return z10 ? androidx.core.graphics.e.b(0, Math.max(v().f2853b, k().f2853b), 0, 0) : androidx.core.graphics.e.b(0, k().f2853b, 0, 0);
            }
            if (i10 == 2) {
                if (z10) {
                    androidx.core.graphics.e v10 = v();
                    androidx.core.graphics.e i12 = i();
                    return androidx.core.graphics.e.b(Math.max(v10.f2852a, i12.f2852a), 0, Math.max(v10.f2854c, i12.f2854c), Math.max(v10.f2855d, i12.f2855d));
                }
                androidx.core.graphics.e k10 = k();
                u0 u0Var = this.f3134f;
                h10 = u0Var != null ? u0Var.h() : null;
                int i13 = k10.f2855d;
                if (h10 != null) {
                    i13 = Math.min(i13, h10.f2855d);
                }
                return androidx.core.graphics.e.b(k10.f2852a, 0, k10.f2854c, i13);
            }
            if (i10 != 8) {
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
                    return androidx.core.graphics.e.f2851e;
                }
                u0 u0Var2 = this.f3134f;
                androidx.core.view.n e10 = u0Var2 != null ? u0Var2.e() : f();
                return e10 != null ? androidx.core.graphics.e.b(e10.b(), e10.d(), e10.c(), e10.a()) : androidx.core.graphics.e.f2851e;
            }
            androidx.core.graphics.e[] eVarArr = this.f3132d;
            h10 = eVarArr != null ? eVarArr[m.a(8)] : null;
            if (h10 != null) {
                return h10;
            }
            androidx.core.graphics.e k11 = k();
            androidx.core.graphics.e v11 = v();
            int i14 = k11.f2855d;
            if (i14 > v11.f2855d) {
                return androidx.core.graphics.e.b(0, 0, 0, i14);
            }
            androidx.core.graphics.e eVar = this.f3135g;
            return (eVar == null || eVar.equals(androidx.core.graphics.e.f2851e) || (i11 = this.f3135g.f2855d) <= v11.f2855d) ? androidx.core.graphics.e.f2851e : androidx.core.graphics.e.b(0, 0, 0, i11);
        }

        g(u0 u0Var, g gVar) {
            this(u0Var, new WindowInsets(gVar.f3131c));
        }
    }

    private static class h extends g {

        /* renamed from: m, reason: collision with root package name */
        private androidx.core.graphics.e f3136m;

        h(u0 u0Var, WindowInsets windowInsets) {
            super(u0Var, windowInsets);
            this.f3136m = null;
        }

        @Override // androidx.core.view.u0.l
        u0 b() {
            return u0.w(this.f3131c.consumeStableInsets());
        }

        @Override // androidx.core.view.u0.l
        u0 c() {
            return u0.w(this.f3131c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.u0.l
        final androidx.core.graphics.e i() {
            if (this.f3136m == null) {
                this.f3136m = androidx.core.graphics.e.b(this.f3131c.getStableInsetLeft(), this.f3131c.getStableInsetTop(), this.f3131c.getStableInsetRight(), this.f3131c.getStableInsetBottom());
            }
            return this.f3136m;
        }

        @Override // androidx.core.view.u0.l
        boolean n() {
            return this.f3131c.isConsumed();
        }

        @Override // androidx.core.view.u0.l
        public void s(androidx.core.graphics.e eVar) {
            this.f3136m = eVar;
        }

        h(u0 u0Var, h hVar) {
            super(u0Var, hVar);
            this.f3136m = null;
            this.f3136m = hVar.f3136m;
        }
    }

    private static class i extends h {
        i(u0 u0Var, WindowInsets windowInsets) {
            super(u0Var, windowInsets);
        }

        @Override // androidx.core.view.u0.l
        u0 a() {
            WindowInsets consumeDisplayCutout;
            consumeDisplayCutout = this.f3131c.consumeDisplayCutout();
            return u0.w(consumeDisplayCutout);
        }

        @Override // androidx.core.view.u0.g, androidx.core.view.u0.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f3131c, iVar.f3131c) && Objects.equals(this.f3135g, iVar.f3135g);
        }

        @Override // androidx.core.view.u0.l
        androidx.core.view.n f() {
            DisplayCutout displayCutout;
            displayCutout = this.f3131c.getDisplayCutout();
            return androidx.core.view.n.e(displayCutout);
        }

        @Override // androidx.core.view.u0.l
        public int hashCode() {
            return this.f3131c.hashCode();
        }

        i(u0 u0Var, i iVar) {
            super(u0Var, iVar);
        }
    }

    private static class j extends i {

        /* renamed from: n, reason: collision with root package name */
        private androidx.core.graphics.e f3137n;

        /* renamed from: o, reason: collision with root package name */
        private androidx.core.graphics.e f3138o;

        /* renamed from: p, reason: collision with root package name */
        private androidx.core.graphics.e f3139p;

        j(u0 u0Var, WindowInsets windowInsets) {
            super(u0Var, windowInsets);
            this.f3137n = null;
            this.f3138o = null;
            this.f3139p = null;
        }

        @Override // androidx.core.view.u0.l
        androidx.core.graphics.e h() {
            Insets mandatorySystemGestureInsets;
            if (this.f3138o == null) {
                mandatorySystemGestureInsets = this.f3131c.getMandatorySystemGestureInsets();
                this.f3138o = androidx.core.graphics.e.d(mandatorySystemGestureInsets);
            }
            return this.f3138o;
        }

        @Override // androidx.core.view.u0.l
        androidx.core.graphics.e j() {
            Insets systemGestureInsets;
            if (this.f3137n == null) {
                systemGestureInsets = this.f3131c.getSystemGestureInsets();
                this.f3137n = androidx.core.graphics.e.d(systemGestureInsets);
            }
            return this.f3137n;
        }

        @Override // androidx.core.view.u0.l
        androidx.core.graphics.e l() {
            Insets tappableElementInsets;
            if (this.f3139p == null) {
                tappableElementInsets = this.f3131c.getTappableElementInsets();
                this.f3139p = androidx.core.graphics.e.d(tappableElementInsets);
            }
            return this.f3139p;
        }

        @Override // androidx.core.view.u0.g, androidx.core.view.u0.l
        u0 m(int i10, int i11, int i12, int i13) {
            WindowInsets inset;
            inset = this.f3131c.inset(i10, i11, i12, i13);
            return u0.w(inset);
        }

        @Override // androidx.core.view.u0.h, androidx.core.view.u0.l
        public void s(androidx.core.graphics.e eVar) {
        }

        j(u0 u0Var, j jVar) {
            super(u0Var, jVar);
            this.f3137n = null;
            this.f3138o = null;
            this.f3139p = null;
        }
    }

    private static class k extends j {

        /* renamed from: q, reason: collision with root package name */
        static final u0 f3140q;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            f3140q = u0.w(windowInsets);
        }

        k(u0 u0Var, WindowInsets windowInsets) {
            super(u0Var, windowInsets);
        }

        @Override // androidx.core.view.u0.g, androidx.core.view.u0.l
        final void d(View view) {
        }

        @Override // androidx.core.view.u0.g, androidx.core.view.u0.l
        public androidx.core.graphics.e g(int i10) {
            Insets insets;
            insets = this.f3131c.getInsets(n.a(i10));
            return androidx.core.graphics.e.d(insets);
        }

        k(u0 u0Var, k kVar) {
            super(u0Var, kVar);
        }
    }

    private static class l {

        /* renamed from: b, reason: collision with root package name */
        static final u0 f3141b = new b().a().a().b().c();

        /* renamed from: a, reason: collision with root package name */
        final u0 f3142a;

        l(u0 u0Var) {
            this.f3142a = u0Var;
        }

        u0 a() {
            return this.f3142a;
        }

        u0 b() {
            return this.f3142a;
        }

        u0 c() {
            return this.f3142a;
        }

        void d(View view) {
        }

        void e(u0 u0Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && androidx.core.util.c.a(k(), lVar.k()) && androidx.core.util.c.a(i(), lVar.i()) && androidx.core.util.c.a(f(), lVar.f());
        }

        androidx.core.view.n f() {
            return null;
        }

        androidx.core.graphics.e g(int i10) {
            return androidx.core.graphics.e.f2851e;
        }

        androidx.core.graphics.e h() {
            return k();
        }

        public int hashCode() {
            return androidx.core.util.c.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        androidx.core.graphics.e i() {
            return androidx.core.graphics.e.f2851e;
        }

        androidx.core.graphics.e j() {
            return k();
        }

        androidx.core.graphics.e k() {
            return androidx.core.graphics.e.f2851e;
        }

        androidx.core.graphics.e l() {
            return k();
        }

        u0 m(int i10, int i11, int i12, int i13) {
            return f3141b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        public void p(androidx.core.graphics.e[] eVarArr) {
        }

        void q(androidx.core.graphics.e eVar) {
        }

        void r(u0 u0Var) {
        }

        public void s(androidx.core.graphics.e eVar) {
        }
    }

    public static final class m {
        static int a(int i10) {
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
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i10);
        }

        public static int b() {
            return 7;
        }
    }

    private static final class n {
        static int a(int i10) {
            int statusBars;
            int i11 = 0;
            for (int i12 = 1; i12 <= 256; i12 <<= 1) {
                if ((i10 & i12) != 0) {
                    if (i12 == 1) {
                        statusBars = WindowInsets.Type.statusBars();
                    } else if (i12 == 2) {
                        statusBars = WindowInsets.Type.navigationBars();
                    } else if (i12 == 4) {
                        statusBars = WindowInsets.Type.captionBar();
                    } else if (i12 == 8) {
                        statusBars = WindowInsets.Type.ime();
                    } else if (i12 == 16) {
                        statusBars = WindowInsets.Type.systemGestures();
                    } else if (i12 == 32) {
                        statusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i12 == 64) {
                        statusBars = WindowInsets.Type.tappableElement();
                    } else if (i12 == 128) {
                        statusBars = WindowInsets.Type.displayCutout();
                    }
                    i11 |= statusBars;
                }
            }
            return i11;
        }
    }

    static {
        f3110b = Build.VERSION.SDK_INT >= 30 ? k.f3140q : l.f3141b;
    }

    private u0(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        this.f3111a = i10 >= 30 ? new k(this, windowInsets) : i10 >= 29 ? new j(this, windowInsets) : i10 >= 28 ? new i(this, windowInsets) : new h(this, windowInsets);
    }

    static androidx.core.graphics.e o(androidx.core.graphics.e eVar, int i10, int i11, int i12, int i13) {
        int max = Math.max(0, eVar.f2852a - i10);
        int max2 = Math.max(0, eVar.f2853b - i11);
        int max3 = Math.max(0, eVar.f2854c - i12);
        int max4 = Math.max(0, eVar.f2855d - i13);
        return (max == i10 && max2 == i11 && max3 == i12 && max4 == i13) ? eVar : androidx.core.graphics.e.b(max, max2, max3, max4);
    }

    public static u0 w(WindowInsets windowInsets) {
        return x(windowInsets, null);
    }

    public static u0 x(WindowInsets windowInsets, View view) {
        u0 u0Var = new u0((WindowInsets) androidx.core.util.h.g(windowInsets));
        if (view != null && k0.V(view)) {
            u0Var.t(k0.L(view));
            u0Var.d(view.getRootView());
        }
        return u0Var;
    }

    public u0 a() {
        return this.f3111a.a();
    }

    public u0 b() {
        return this.f3111a.b();
    }

    public u0 c() {
        return this.f3111a.c();
    }

    void d(View view) {
        this.f3111a.d(view);
    }

    public androidx.core.view.n e() {
        return this.f3111a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u0) {
            return androidx.core.util.c.a(this.f3111a, ((u0) obj).f3111a);
        }
        return false;
    }

    public androidx.core.graphics.e f(int i10) {
        return this.f3111a.g(i10);
    }

    public androidx.core.graphics.e g() {
        return this.f3111a.h();
    }

    public androidx.core.graphics.e h() {
        return this.f3111a.i();
    }

    public int hashCode() {
        l lVar = this.f3111a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public int i() {
        return this.f3111a.k().f2855d;
    }

    public int j() {
        return this.f3111a.k().f2852a;
    }

    public int k() {
        return this.f3111a.k().f2854c;
    }

    public int l() {
        return this.f3111a.k().f2853b;
    }

    public boolean m() {
        return !this.f3111a.k().equals(androidx.core.graphics.e.f2851e);
    }

    public u0 n(int i10, int i11, int i12, int i13) {
        return this.f3111a.m(i10, i11, i12, i13);
    }

    public boolean p() {
        return this.f3111a.n();
    }

    public u0 q(int i10, int i11, int i12, int i13) {
        return new b(this).c(androidx.core.graphics.e.b(i10, i11, i12, i13)).a();
    }

    void r(androidx.core.graphics.e[] eVarArr) {
        this.f3111a.p(eVarArr);
    }

    void s(androidx.core.graphics.e eVar) {
        this.f3111a.q(eVar);
    }

    void t(u0 u0Var) {
        this.f3111a.r(u0Var);
    }

    void u(androidx.core.graphics.e eVar) {
        this.f3111a.s(eVar);
    }

    public WindowInsets v() {
        l lVar = this.f3111a;
        if (lVar instanceof g) {
            return ((g) lVar).f3131c;
        }
        return null;
    }

    public u0(u0 u0Var) {
        if (u0Var == null) {
            this.f3111a = new l(this);
            return;
        }
        l lVar = u0Var.f3111a;
        int i10 = Build.VERSION.SDK_INT;
        this.f3111a = (i10 < 30 || !(lVar instanceof k)) ? (i10 < 29 || !(lVar instanceof j)) ? (i10 < 28 || !(lVar instanceof i)) ? lVar instanceof h ? new h(this, (h) lVar) : lVar instanceof g ? new g(this, (g) lVar) : new l(this) : new i(this, (i) lVar) : new j(this, (j) lVar) : new k(this, (k) lVar);
        lVar.e(this);
    }
}
