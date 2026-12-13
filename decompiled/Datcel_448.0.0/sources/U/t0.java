package U;

import a.AbstractC0345a;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* loaded from: classes.dex */
public class t0 extends AbstractC0345a {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f6715a;

    /* renamed from: b, reason: collision with root package name */
    public Window f6716b;

    public t0(WindowInsetsController windowInsetsController, i4.e eVar) {
        this.f6715a = windowInsetsController;
    }

    @Override // a.AbstractC0345a
    public final void p(boolean z8) {
        Window window = this.f6716b;
        if (z8) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f6715a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f6715a.setSystemBarsAppearance(0, 16);
    }

    @Override // a.AbstractC0345a
    public final void q(boolean z8) {
        Window window = this.f6716b;
        if (z8) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f6715a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f6715a.setSystemBarsAppearance(0, 8);
    }
}
