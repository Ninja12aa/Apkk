package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class WindowInsetsControllerCompat {

    /* renamed from: a, reason: collision with root package name */
    private final e f2971a;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnControllableInsetsChangedListener {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a extends e {

        /* renamed from: a, reason: collision with root package name */
        protected final Window f2972a;

        /* renamed from: b, reason: collision with root package name */
        private final View f2973b;

        a(Window window, View view) {
            this.f2972a = window;
            this.f2973b = view;
        }

        private void d(int i6) {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 8) {
                        return;
                    }
                    ((InputMethodManager) this.f2972a.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f2972a.getDecorView().getWindowToken(), 0);
                    return;
                }
                e(2);
                return;
            }
            e(4);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.e
        void a(int i6) {
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    d(i7);
                }
            }
        }

        protected void e(int i6) {
            View decorView = this.f2972a.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        protected void f(int i6) {
            this.f2972a.addFlags(i6);
        }

        protected void g(int i6) {
            View decorView = this.f2972a.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }

        protected void h(int i6) {
            this.f2972a.clearFlags(i6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class b extends a {
        b(Window window, View view) {
            super(window, view);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.e
        public void c(boolean z6) {
            if (z6) {
                h(67108864);
                f(Integer.MIN_VALUE);
                e(8192);
                return;
            }
            g(8192);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class c extends b {
        c(Window window, View view) {
            super(window, view);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.e
        public void b(boolean z6) {
            if (z6) {
                h(134217728);
                f(Integer.MIN_VALUE);
                e(16);
                return;
            }
            g(16);
        }
    }

    private WindowInsetsControllerCompat(WindowInsetsController windowInsetsController) {
        this.f2971a = new d(windowInsetsController, this);
    }

    public static WindowInsetsControllerCompat d(WindowInsetsController windowInsetsController) {
        return new WindowInsetsControllerCompat(windowInsetsController);
    }

    public void a(int i6) {
        this.f2971a.a(i6);
    }

    public void b(boolean z6) {
        this.f2971a.b(z6);
    }

    public void c(boolean z6) {
        this.f2971a.c(z6);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        final WindowInsetsControllerCompat f2974a;

        /* renamed from: b, reason: collision with root package name */
        final WindowInsetsController f2975b;

        /* renamed from: c, reason: collision with root package name */
        private final k.g f2976c;

        /* renamed from: d, reason: collision with root package name */
        protected Window f2977d;

        d(Window window, WindowInsetsControllerCompat windowInsetsControllerCompat) {
            this(window.getInsetsController(), windowInsetsControllerCompat);
            this.f2977d = window;
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.e
        void a(int i6) {
            this.f2975b.hide(i6);
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.e
        public void b(boolean z6) {
            if (z6) {
                if (this.f2977d != null) {
                    d(16);
                }
                this.f2975b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f2977d != null) {
                    e(16);
                }
                this.f2975b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.WindowInsetsControllerCompat.e
        public void c(boolean z6) {
            if (z6) {
                if (this.f2977d != null) {
                    d(8192);
                }
                this.f2975b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f2977d != null) {
                    e(8192);
                }
                this.f2975b.setSystemBarsAppearance(0, 8);
            }
        }

        protected void d(int i6) {
            View decorView = this.f2977d.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        protected void e(int i6) {
            View decorView = this.f2977d.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, WindowInsetsControllerCompat windowInsetsControllerCompat) {
            this.f2976c = new k.g();
            this.f2975b = windowInsetsController;
            this.f2974a = windowInsetsControllerCompat;
        }
    }

    public WindowInsetsControllerCompat(Window window, View view) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            this.f2971a = new d(window, this);
        } else if (i6 >= 26) {
            this.f2971a = new c(window, view);
        } else {
            this.f2971a = new b(window, view);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class e {
        e() {
        }

        abstract void a(int i6);

        public abstract void c(boolean z6);

        public void b(boolean z6) {
        }
    }
}
