package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import j$.util.Objects;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class WindowInsetsCompat {

    /* renamed from: b, reason: collision with root package name */
    public static final WindowInsetsCompat f2938b;

    /* renamed from: a, reason: collision with root package name */
    private final l f2939a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class Type {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        /* loaded from: classes.dex */
        public @interface InsetsType {
        }

        public static int a() {
            return 8;
        }

        static int b(int i6) {
            if (i6 != 1) {
                if (i6 == 2) {
                    return 1;
                }
                if (i6 == 4) {
                    return 2;
                }
                if (i6 != 8) {
                    if (i6 == 16) {
                        return 4;
                    }
                    if (i6 != 32) {
                        if (i6 != 64) {
                            if (i6 != 128) {
                                if (i6 == 256) {
                                    return 8;
                                }
                                throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i6);
                            }
                            return 7;
                        }
                        return 6;
                    }
                    return 5;
                }
                return 3;
            }
            return 0;
        }

        public static int c() {
            return 32;
        }

        public static int d() {
            return 7;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static Field f2940a;

        /* renamed from: b, reason: collision with root package name */
        private static Field f2941b;

        /* renamed from: c, reason: collision with root package name */
        private static Field f2942c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f2943d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f2940a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f2941b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f2942c = declaredField3;
                declaredField3.setAccessible(true);
                f2943d = true;
            } catch (ReflectiveOperationException e6) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e6.getMessage(), e6);
            }
        }

        public static WindowInsetsCompat a(View view) {
            if (f2943d && view.isAttachedToWindow()) {
                try {
                    Object obj = f2940a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f2941b.get(obj);
                        Rect rect2 = (Rect) f2942c.get(obj);
                        if (rect != null && rect2 != null) {
                            WindowInsetsCompat a7 = new b().b(androidx.core.graphics.f.c(rect)).c(androidx.core.graphics.f.c(rect2)).a();
                            a7.u(a7);
                            a7.d(view.getRootView());
                            return a7;
                        }
                    }
                } catch (IllegalAccessException e6) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e6.getMessage(), e6);
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class e extends d {
        e() {
        }

        e(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class f {

        /* renamed from: a, reason: collision with root package name */
        private final WindowInsetsCompat f2952a;

        /* renamed from: b, reason: collision with root package name */
        androidx.core.graphics.f[] f2953b;

        f() {
            this(new WindowInsetsCompat((WindowInsetsCompat) null));
        }

        protected final void a() {
            androidx.core.graphics.f[] fVarArr = this.f2953b;
            if (fVarArr != null) {
                androidx.core.graphics.f fVar = fVarArr[Type.b(1)];
                androidx.core.graphics.f fVar2 = this.f2953b[Type.b(2)];
                if (fVar2 == null) {
                    fVar2 = this.f2952a.f(2);
                }
                if (fVar == null) {
                    fVar = this.f2952a.f(1);
                }
                f(androidx.core.graphics.f.a(fVar, fVar2));
                androidx.core.graphics.f fVar3 = this.f2953b[Type.b(16)];
                if (fVar3 != null) {
                    e(fVar3);
                }
                androidx.core.graphics.f fVar4 = this.f2953b[Type.b(32)];
                if (fVar4 != null) {
                    c(fVar4);
                }
                androidx.core.graphics.f fVar5 = this.f2953b[Type.b(64)];
                if (fVar5 != null) {
                    g(fVar5);
                }
            }
        }

        @NonNull
        abstract WindowInsetsCompat b();

        abstract void d(@NonNull androidx.core.graphics.f fVar);

        abstract void f(@NonNull androidx.core.graphics.f fVar);

        f(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f2952a = windowInsetsCompat;
        }

        void c(@NonNull androidx.core.graphics.f fVar) {
        }

        void e(@NonNull androidx.core.graphics.f fVar) {
        }

        void g(@NonNull androidx.core.graphics.f fVar) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class i extends h {
        i(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat a() {
            return WindowInsetsCompat.x(this.f2959c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            if (Objects.equals(this.f2959c, iVar.f2959c) && Objects.equals(this.f2963g, iVar.f2963g)) {
                return true;
            }
            return false;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @Nullable
        androidx.core.view.d f() {
            return androidx.core.view.d.e(this.f2959c.getDisplayCutout());
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        public int hashCode() {
            return this.f2959c.hashCode();
        }

        i(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull i iVar) {
            super(windowInsetsCompat, iVar);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class k extends j {

        /* renamed from: q, reason: collision with root package name */
        static final WindowInsetsCompat f2968q;

        static {
            WindowInsets windowInsets;
            windowInsets = WindowInsets.CONSUMED;
            f2968q = WindowInsetsCompat.x(windowInsets);
        }

        k(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.l
        @NonNull
        public androidx.core.graphics.f g(int i6) {
            return androidx.core.graphics.f.d(this.f2959c.getInsets(m.a(i6)));
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.l
        @NonNull
        public androidx.core.graphics.f h(int i6) {
            return androidx.core.graphics.f.d(this.f2959c.getInsetsIgnoringVisibility(m.a(i6)));
        }

        k(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull k kVar) {
            super(windowInsetsCompat, kVar);
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.l
        final void d(@NonNull View view) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class m {
        static int a(int i6) {
            int statusBars;
            int i7 = 0;
            for (int i8 = 1; i8 <= 256; i8 <<= 1) {
                if ((i6 & i8) != 0) {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            if (i8 != 4) {
                                if (i8 != 8) {
                                    if (i8 != 16) {
                                        if (i8 != 32) {
                                            if (i8 != 64) {
                                                if (i8 == 128) {
                                                    statusBars = WindowInsets.Type.displayCutout();
                                                }
                                            } else {
                                                statusBars = WindowInsets.Type.tappableElement();
                                            }
                                        } else {
                                            statusBars = WindowInsets.Type.mandatorySystemGestures();
                                        }
                                    } else {
                                        statusBars = WindowInsets.Type.systemGestures();
                                    }
                                } else {
                                    statusBars = WindowInsets.Type.ime();
                                }
                            } else {
                                statusBars = WindowInsets.Type.captionBar();
                            }
                        } else {
                            statusBars = WindowInsets.Type.navigationBars();
                        }
                    } else {
                        statusBars = WindowInsets.Type.statusBars();
                    }
                    i7 |= statusBars;
                }
            }
            return i7;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f2938b = k.f2968q;
        } else {
            f2938b = l.f2969b;
        }
    }

    private WindowInsetsCompat(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            this.f2939a = new k(this, windowInsets);
            return;
        }
        if (i6 >= 29) {
            this.f2939a = new j(this, windowInsets);
        } else if (i6 >= 28) {
            this.f2939a = new i(this, windowInsets);
        } else {
            this.f2939a = new h(this, windowInsets);
        }
    }

    static androidx.core.graphics.f p(androidx.core.graphics.f fVar, int i6, int i7, int i8, int i9) {
        int max = Math.max(0, fVar.f2749a - i6);
        int max2 = Math.max(0, fVar.f2750b - i7);
        int max3 = Math.max(0, fVar.f2751c - i8);
        int max4 = Math.max(0, fVar.f2752d - i9);
        if (max == i6 && max2 == i7 && max3 == i8 && max4 == i9) {
            return fVar;
        }
        return androidx.core.graphics.f.b(max, max2, max3, max4);
    }

    public static WindowInsetsCompat x(WindowInsets windowInsets) {
        return y(windowInsets, null);
    }

    public static WindowInsetsCompat y(WindowInsets windowInsets, View view) {
        WindowInsetsCompat windowInsetsCompat = new WindowInsetsCompat((WindowInsets) androidx.core.util.f.f(windowInsets));
        if (view != null && ViewCompat.T(view)) {
            windowInsetsCompat.u(ViewCompat.I(view));
            windowInsetsCompat.d(view.getRootView());
        }
        return windowInsetsCompat;
    }

    public WindowInsetsCompat a() {
        return this.f2939a.a();
    }

    public WindowInsetsCompat b() {
        return this.f2939a.b();
    }

    public WindowInsetsCompat c() {
        return this.f2939a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(View view) {
        this.f2939a.d(view);
    }

    public androidx.core.view.d e() {
        return this.f2939a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WindowInsetsCompat)) {
            return false;
        }
        return androidx.core.util.b.a(this.f2939a, ((WindowInsetsCompat) obj).f2939a);
    }

    public androidx.core.graphics.f f(int i6) {
        return this.f2939a.g(i6);
    }

    public androidx.core.graphics.f g(int i6) {
        return this.f2939a.h(i6);
    }

    public androidx.core.graphics.f h() {
        return this.f2939a.j();
    }

    public int hashCode() {
        l lVar = this.f2939a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public androidx.core.graphics.f i() {
        return this.f2939a.k();
    }

    public int j() {
        return this.f2939a.l().f2752d;
    }

    public int k() {
        return this.f2939a.l().f2749a;
    }

    public int l() {
        return this.f2939a.l().f2751c;
    }

    public int m() {
        return this.f2939a.l().f2750b;
    }

    public boolean n() {
        return !this.f2939a.l().equals(androidx.core.graphics.f.f2748e);
    }

    public WindowInsetsCompat o(int i6, int i7, int i8, int i9) {
        return this.f2939a.n(i6, i7, i8, i9);
    }

    public boolean q() {
        return this.f2939a.o();
    }

    public WindowInsetsCompat r(int i6, int i7, int i8, int i9) {
        return new b(this).c(androidx.core.graphics.f.b(i6, i7, i8, i9)).a();
    }

    void s(androidx.core.graphics.f[] fVarArr) {
        this.f2939a.q(fVarArr);
    }

    void t(androidx.core.graphics.f fVar) {
        this.f2939a.r(fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(WindowInsetsCompat windowInsetsCompat) {
        this.f2939a.s(windowInsetsCompat);
    }

    void v(androidx.core.graphics.f fVar) {
        this.f2939a.t(fVar);
    }

    public WindowInsets w() {
        l lVar = this.f2939a;
        if (lVar instanceof g) {
            return ((g) lVar).f2959c;
        }
        return null;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private static Field f2945e = null;

        /* renamed from: f, reason: collision with root package name */
        private static boolean f2946f = false;

        /* renamed from: g, reason: collision with root package name */
        private static Constructor f2947g = null;

        /* renamed from: h, reason: collision with root package name */
        private static boolean f2948h = false;

        /* renamed from: c, reason: collision with root package name */
        private WindowInsets f2949c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.f f2950d;

        c() {
            this.f2949c = h();
        }

        @Nullable
        private static WindowInsets h() {
            if (!f2946f) {
                try {
                    f2945e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e6);
                }
                f2946f = true;
            }
            Field field = f2945e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e7);
                }
            }
            if (!f2948h) {
                try {
                    f2947g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e8);
                }
                f2948h = true;
            }
            Constructor constructor = f2947g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e9) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e9);
                }
            }
            return null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        @NonNull
        WindowInsetsCompat b() {
            a();
            WindowInsetsCompat x6 = WindowInsetsCompat.x(this.f2949c);
            x6.s(this.f2953b);
            x6.v(this.f2950d);
            return x6;
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void d(@Nullable androidx.core.graphics.f fVar) {
            this.f2950d = fVar;
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void f(@NonNull androidx.core.graphics.f fVar) {
            WindowInsets windowInsets = this.f2949c;
            if (windowInsets != null) {
                this.f2949c = windowInsets.replaceSystemWindowInsets(fVar.f2749a, fVar.f2750b, fVar.f2751c, fVar.f2752d);
            }
        }

        c(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            this.f2949c = windowInsetsCompat.w();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class d extends f {

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f2951c;

        d() {
            this.f2951c = y.a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        @NonNull
        WindowInsetsCompat b() {
            a();
            WindowInsetsCompat x6 = WindowInsetsCompat.x(this.f2951c.build());
            x6.s(this.f2953b);
            return x6;
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void c(@NonNull androidx.core.graphics.f fVar) {
            this.f2951c.setMandatorySystemGestureInsets(fVar.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void d(@NonNull androidx.core.graphics.f fVar) {
            this.f2951c.setStableInsets(fVar.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void e(@NonNull androidx.core.graphics.f fVar) {
            this.f2951c.setSystemGestureInsets(fVar.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void f(@NonNull androidx.core.graphics.f fVar) {
            this.f2951c.setSystemWindowInsets(fVar.e());
        }

        @Override // androidx.core.view.WindowInsetsCompat.f
        void g(@NonNull androidx.core.graphics.f fVar) {
            this.f2951c.setTappableElementInsets(fVar.e());
        }

        d(@NonNull WindowInsetsCompat windowInsetsCompat) {
            super(windowInsetsCompat);
            WindowInsets.Builder a7;
            WindowInsets w6 = windowInsetsCompat.w();
            if (w6 != null) {
                a7 = x.a(w6);
            } else {
                a7 = y.a();
            }
            this.f2951c = a7;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class h extends g {

        /* renamed from: m, reason: collision with root package name */
        private androidx.core.graphics.f f2964m;

        h(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f2964m = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat b() {
            return WindowInsetsCompat.x(this.f2959c.consumeStableInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat c() {
            return WindowInsetsCompat.x(this.f2959c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        final androidx.core.graphics.f j() {
            if (this.f2964m == null) {
                this.f2964m = androidx.core.graphics.f.b(this.f2959c.getStableInsetLeft(), this.f2959c.getStableInsetTop(), this.f2959c.getStableInsetRight(), this.f2959c.getStableInsetBottom());
            }
            return this.f2964m;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        boolean o() {
            return this.f2959c.isConsumed();
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        public void t(@Nullable androidx.core.graphics.f fVar) {
            this.f2964m = fVar;
        }

        h(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull h hVar) {
            super(windowInsetsCompat, hVar);
            this.f2964m = null;
            this.f2964m = hVar.f2964m;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class g extends l {

        /* renamed from: h, reason: collision with root package name */
        private static boolean f2954h = false;

        /* renamed from: i, reason: collision with root package name */
        private static Method f2955i;

        /* renamed from: j, reason: collision with root package name */
        private static Class f2956j;

        /* renamed from: k, reason: collision with root package name */
        private static Field f2957k;

        /* renamed from: l, reason: collision with root package name */
        private static Field f2958l;

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets f2959c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.f[] f2960d;

        /* renamed from: e, reason: collision with root package name */
        private androidx.core.graphics.f f2961e;

        /* renamed from: f, reason: collision with root package name */
        private WindowInsetsCompat f2962f;

        /* renamed from: g, reason: collision with root package name */
        androidx.core.graphics.f f2963g;

        g(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat);
            this.f2961e = null;
            this.f2959c = windowInsets;
        }

        @NonNull
        @SuppressLint({"WrongConstant"})
        private androidx.core.graphics.f u(int i6, boolean z6) {
            androidx.core.graphics.f fVar = androidx.core.graphics.f.f2748e;
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    fVar = androidx.core.graphics.f.a(fVar, v(i7, z6));
                }
            }
            return fVar;
        }

        private androidx.core.graphics.f w() {
            WindowInsetsCompat windowInsetsCompat = this.f2962f;
            if (windowInsetsCompat != null) {
                return windowInsetsCompat.h();
            }
            return androidx.core.graphics.f.f2748e;
        }

        @Nullable
        private androidx.core.graphics.f x(@NonNull View view) {
            if (Build.VERSION.SDK_INT < 30) {
                if (!f2954h) {
                    y();
                }
                Method method = f2955i;
                if (method != null && f2956j != null && f2957k != null) {
                    try {
                        Object invoke = method.invoke(view, null);
                        if (invoke == null) {
                            Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                            return null;
                        }
                        Rect rect = (Rect) f2957k.get(f2958l.get(invoke));
                        if (rect == null) {
                            return null;
                        }
                        return androidx.core.graphics.f.c(rect);
                    } catch (ReflectiveOperationException e6) {
                        Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
                    }
                }
                return null;
            }
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }

        @SuppressLint({"PrivateApi"})
        private static void y() {
            try {
                f2955i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f2956j = cls;
                f2957k = cls.getDeclaredField("mVisibleInsets");
                f2958l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f2957k.setAccessible(true);
                f2958l.setAccessible(true);
            } catch (ReflectiveOperationException e6) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
            }
            f2954h = true;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        void d(@NonNull View view) {
            androidx.core.graphics.f x6 = x(view);
            if (x6 == null) {
                x6 = androidx.core.graphics.f.f2748e;
            }
            r(x6);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        void e(@NonNull WindowInsetsCompat windowInsetsCompat) {
            windowInsetsCompat.u(this.f2962f);
            windowInsetsCompat.t(this.f2963g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        public boolean equals(Object obj) {
            if (!super.equals(obj)) {
                return false;
            }
            return Objects.equals(this.f2963g, ((g) obj).f2963g);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        public androidx.core.graphics.f g(int i6) {
            return u(i6, false);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        public androidx.core.graphics.f h(int i6) {
            return u(i6, true);
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        final androidx.core.graphics.f l() {
            if (this.f2961e == null) {
                this.f2961e = androidx.core.graphics.f.b(this.f2959c.getSystemWindowInsetLeft(), this.f2959c.getSystemWindowInsetTop(), this.f2959c.getSystemWindowInsetRight(), this.f2959c.getSystemWindowInsetBottom());
            }
            return this.f2961e;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat n(int i6, int i7, int i8, int i9) {
            b bVar = new b(WindowInsetsCompat.x(this.f2959c));
            bVar.c(WindowInsetsCompat.p(l(), i6, i7, i8, i9));
            bVar.b(WindowInsetsCompat.p(j(), i6, i7, i8, i9));
            return bVar.a();
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        boolean p() {
            return this.f2959c.isRound();
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        public void q(androidx.core.graphics.f[] fVarArr) {
            this.f2960d = fVarArr;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        void r(@NonNull androidx.core.graphics.f fVar) {
            this.f2963g = fVar;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        void s(@Nullable WindowInsetsCompat windowInsetsCompat) {
            this.f2962f = windowInsetsCompat;
        }

        @NonNull
        protected androidx.core.graphics.f v(int i6, boolean z6) {
            int i7;
            androidx.core.view.d f6;
            if (i6 != 1) {
                androidx.core.graphics.f fVar = null;
                if (i6 != 2) {
                    if (i6 != 8) {
                        if (i6 != 16) {
                            if (i6 != 32) {
                                if (i6 != 64) {
                                    if (i6 != 128) {
                                        return androidx.core.graphics.f.f2748e;
                                    }
                                    WindowInsetsCompat windowInsetsCompat = this.f2962f;
                                    if (windowInsetsCompat != null) {
                                        f6 = windowInsetsCompat.e();
                                    } else {
                                        f6 = f();
                                    }
                                    if (f6 != null) {
                                        return androidx.core.graphics.f.b(f6.b(), f6.d(), f6.c(), f6.a());
                                    }
                                    return androidx.core.graphics.f.f2748e;
                                }
                                return m();
                            }
                            return i();
                        }
                        return k();
                    }
                    androidx.core.graphics.f[] fVarArr = this.f2960d;
                    if (fVarArr != null) {
                        fVar = fVarArr[Type.b(8)];
                    }
                    if (fVar != null) {
                        return fVar;
                    }
                    androidx.core.graphics.f l6 = l();
                    androidx.core.graphics.f w6 = w();
                    int i8 = l6.f2752d;
                    if (i8 > w6.f2752d) {
                        return androidx.core.graphics.f.b(0, 0, 0, i8);
                    }
                    androidx.core.graphics.f fVar2 = this.f2963g;
                    if (fVar2 != null && !fVar2.equals(androidx.core.graphics.f.f2748e) && (i7 = this.f2963g.f2752d) > w6.f2752d) {
                        return androidx.core.graphics.f.b(0, 0, 0, i7);
                    }
                    return androidx.core.graphics.f.f2748e;
                }
                if (z6) {
                    androidx.core.graphics.f w7 = w();
                    androidx.core.graphics.f j6 = j();
                    return androidx.core.graphics.f.b(Math.max(w7.f2749a, j6.f2749a), 0, Math.max(w7.f2751c, j6.f2751c), Math.max(w7.f2752d, j6.f2752d));
                }
                androidx.core.graphics.f l7 = l();
                WindowInsetsCompat windowInsetsCompat2 = this.f2962f;
                if (windowInsetsCompat2 != null) {
                    fVar = windowInsetsCompat2.h();
                }
                int i9 = l7.f2752d;
                if (fVar != null) {
                    i9 = Math.min(i9, fVar.f2752d);
                }
                return androidx.core.graphics.f.b(l7.f2749a, 0, l7.f2751c, i9);
            }
            if (z6) {
                return androidx.core.graphics.f.b(0, Math.max(w().f2750b, l().f2750b), 0, 0);
            }
            return androidx.core.graphics.f.b(0, l().f2750b, 0, 0);
        }

        g(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull g gVar) {
            this(windowInsetsCompat, new WindowInsets(gVar.f2959c));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class j extends i {

        /* renamed from: n, reason: collision with root package name */
        private androidx.core.graphics.f f2965n;

        /* renamed from: o, reason: collision with root package name */
        private androidx.core.graphics.f f2966o;

        /* renamed from: p, reason: collision with root package name */
        private androidx.core.graphics.f f2967p;

        j(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull WindowInsets windowInsets) {
            super(windowInsetsCompat, windowInsets);
            this.f2965n = null;
            this.f2966o = null;
            this.f2967p = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        androidx.core.graphics.f i() {
            if (this.f2966o == null) {
                this.f2966o = androidx.core.graphics.f.d(this.f2959c.getMandatorySystemGestureInsets());
            }
            return this.f2966o;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        androidx.core.graphics.f k() {
            if (this.f2965n == null) {
                this.f2965n = androidx.core.graphics.f.d(this.f2959c.getSystemGestureInsets());
            }
            return this.f2965n;
        }

        @Override // androidx.core.view.WindowInsetsCompat.l
        @NonNull
        androidx.core.graphics.f m() {
            if (this.f2967p == null) {
                this.f2967p = androidx.core.graphics.f.d(this.f2959c.getTappableElementInsets());
            }
            return this.f2967p;
        }

        @Override // androidx.core.view.WindowInsetsCompat.g, androidx.core.view.WindowInsetsCompat.l
        @NonNull
        WindowInsetsCompat n(int i6, int i7, int i8, int i9) {
            return WindowInsetsCompat.x(this.f2959c.inset(i6, i7, i8, i9));
        }

        j(@NonNull WindowInsetsCompat windowInsetsCompat, @NonNull j jVar) {
            super(windowInsetsCompat, jVar);
            this.f2965n = null;
            this.f2966o = null;
            this.f2967p = null;
        }

        @Override // androidx.core.view.WindowInsetsCompat.h, androidx.core.view.WindowInsetsCompat.l
        public void t(@Nullable androidx.core.graphics.f fVar) {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final f f2944a;

        public b() {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                this.f2944a = new e();
            } else if (i6 >= 29) {
                this.f2944a = new d();
            } else {
                this.f2944a = new c();
            }
        }

        public WindowInsetsCompat a() {
            return this.f2944a.b();
        }

        public b b(androidx.core.graphics.f fVar) {
            this.f2944a.d(fVar);
            return this;
        }

        public b c(androidx.core.graphics.f fVar) {
            this.f2944a.f(fVar);
            return this;
        }

        public b(WindowInsetsCompat windowInsetsCompat) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                this.f2944a = new e(windowInsetsCompat);
            } else if (i6 >= 29) {
                this.f2944a = new d(windowInsetsCompat);
            } else {
                this.f2944a = new c(windowInsetsCompat);
            }
        }
    }

    public WindowInsetsCompat(WindowInsetsCompat windowInsetsCompat) {
        if (windowInsetsCompat != null) {
            l lVar = windowInsetsCompat.f2939a;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30 && (lVar instanceof k)) {
                this.f2939a = new k(this, (k) lVar);
            } else if (i6 >= 29 && (lVar instanceof j)) {
                this.f2939a = new j(this, (j) lVar);
            } else if (i6 >= 28 && (lVar instanceof i)) {
                this.f2939a = new i(this, (i) lVar);
            } else if (lVar instanceof h) {
                this.f2939a = new h(this, (h) lVar);
            } else if (lVar instanceof g) {
                this.f2939a = new g(this, (g) lVar);
            } else {
                this.f2939a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.f2939a = new l(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: b, reason: collision with root package name */
        static final WindowInsetsCompat f2969b = new b().a().a().b().c();

        /* renamed from: a, reason: collision with root package name */
        final WindowInsetsCompat f2970a;

        l(@NonNull WindowInsetsCompat windowInsetsCompat) {
            this.f2970a = windowInsetsCompat;
        }

        @NonNull
        WindowInsetsCompat a() {
            return this.f2970a;
        }

        @NonNull
        WindowInsetsCompat b() {
            return this.f2970a;
        }

        @NonNull
        WindowInsetsCompat c() {
            return this.f2970a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            if (p() == lVar.p() && o() == lVar.o() && androidx.core.util.b.a(l(), lVar.l()) && androidx.core.util.b.a(j(), lVar.j()) && androidx.core.util.b.a(f(), lVar.f())) {
                return true;
            }
            return false;
        }

        @Nullable
        androidx.core.view.d f() {
            return null;
        }

        @NonNull
        androidx.core.graphics.f g(int i6) {
            return androidx.core.graphics.f.f2748e;
        }

        @NonNull
        androidx.core.graphics.f h(int i6) {
            if ((i6 & 8) == 0) {
                return androidx.core.graphics.f.f2748e;
            }
            throw new IllegalArgumentException("Unable to query the maximum insets for IME");
        }

        public int hashCode() {
            return androidx.core.util.b.b(Boolean.valueOf(p()), Boolean.valueOf(o()), l(), j(), f());
        }

        @NonNull
        androidx.core.graphics.f i() {
            return l();
        }

        @NonNull
        androidx.core.graphics.f j() {
            return androidx.core.graphics.f.f2748e;
        }

        @NonNull
        androidx.core.graphics.f k() {
            return l();
        }

        @NonNull
        androidx.core.graphics.f l() {
            return androidx.core.graphics.f.f2748e;
        }

        @NonNull
        androidx.core.graphics.f m() {
            return l();
        }

        @NonNull
        WindowInsetsCompat n(int i6, int i7, int i8, int i9) {
            return f2969b;
        }

        boolean o() {
            return false;
        }

        boolean p() {
            return false;
        }

        void d(@NonNull View view) {
        }

        void e(@NonNull WindowInsetsCompat windowInsetsCompat) {
        }

        public void q(androidx.core.graphics.f[] fVarArr) {
        }

        void r(@NonNull androidx.core.graphics.f fVar) {
        }

        void s(@Nullable WindowInsetsCompat windowInsetsCompat) {
        }

        public void t(androidx.core.graphics.f fVar) {
        }
    }
}
