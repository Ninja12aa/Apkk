package E0;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import androidx.annotation.NonNull;
import okio.Segment;

/* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f1561a;

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    public static class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        public final Window f1562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        public final A f1563b;

        public a(@NonNull Window window, @NonNull A a10) {
            this.f1562a = window;
            this.f1563b = a10;
        }

        @Override // E0.c0.e
        public final void a() {
            for (int i10 = 1; i10 <= 256; i10 <<= 1) {
                if ((8 & i10) != 0) {
                    if (i10 == 1) {
                        e(4);
                    } else if (i10 == 2) {
                        e(2);
                    } else if (i10 == 8) {
                        this.f1563b.f1458a.a();
                    }
                }
            }
        }

        @Override // E0.c0.e
        public final void d() {
            for (int i10 = 1; i10 <= 256; i10 <<= 1) {
                if ((8 & i10) != 0) {
                    if (i10 == 1) {
                        f(4);
                        this.f1562a.clearFlags(1024);
                    } else if (i10 == 2) {
                        f(2);
                    } else if (i10 == 8) {
                        this.f1563b.f1458a.b();
                    }
                }
            }
        }

        public final void e(int i10) {
            View decorView = this.f1562a.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        }

        public final void f(int i10) {
            View decorView = this.f1562a.getDecorView();
            decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    public static class b extends a {
        public b(@NonNull Window window, @NonNull A a10) {
            super(window, a10);
        }

        @Override // E0.c0.e
        public final void c(boolean z10) {
            if (!z10) {
                f(Segment.SIZE);
                return;
            }
            Window window = this.f1562a;
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            e(Segment.SIZE);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    public static class c extends b {
        public c(@NonNull Window window, @NonNull A a10) {
            super(window, a10);
        }

        @Override // E0.c0.e
        public final void b(boolean z10) {
            if (!z10) {
                f(16);
                return;
            }
            Window window = this.f1562a;
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            e(16);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsetsController f1564a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final A f1565b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Window f1566c;

        public d(@NonNull Window window, @NonNull c0 c0Var, @NonNull A a10) {
            this(window.getInsetsController(), c0Var, a10);
            this.f1566c = window;
        }

        public d(@NonNull WindowInsetsController windowInsetsController, @NonNull c0 c0Var, @NonNull A a10) {
            new p080f0.h();
            this.f1564a = windowInsetsController;
            this.f1565b = a10;
        }

        @Override // E0.c0.e
        public final void a() {
            this.f1565b.f1458a.a();
            this.f1564a.hide(0);
        }

        @Override // E0.c0.e
        public final void b(boolean z10) {
            Window window = this.f1566c;
            if (z10) {
                if (window != null) {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
                }
                this.f1564a.setSystemBarsAppearance(16, 16);
                return;
            }
            if (window != null) {
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
            }
            this.f1564a.setSystemBarsAppearance(0, 16);
        }

        @Override // E0.c0.e
        public final void c(boolean z10) {
            Window window = this.f1566c;
            if (z10) {
                if (window != null) {
                    View decorView = window.getDecorView();
                    decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | Segment.SIZE);
                }
                this.f1564a.setSystemBarsAppearance(8, 8);
                return;
            }
            if (window != null) {
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
            }
            this.f1564a.setSystemBarsAppearance(0, 8);
        }

        @Override // E0.c0.e
        public final void d() {
            this.f1565b.f1458a.b();
            this.f1564a.show(0);
        }
    }

    /* JADX INFO: compiled from: WindowInsetsControllerCompat.java */
    public static class e {
        public void a() {
        }

        public void b(boolean z10) {
        }

        public void c(boolean z10) {
        }

        public void d() {
        }
    }

    public c0(@NonNull Window window, @NonNull View view) {
        A a10 = new A(view);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f1561a = new d(window, this, a10);
        } else {
            this.f1561a = new c(window, a10);
        }
    }

    @Deprecated
    private c0(@NonNull WindowInsetsController windowInsetsController) {
        this.f1561a = new d(windowInsetsController, this, new A(windowInsetsController));
    }

    @NonNull
    @Deprecated
    public static c0 a(@NonNull WindowInsetsController windowInsetsController) {
        return new c0(windowInsetsController);
    }
}
