package n0;

import O2.AbstractC0292n7;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class W extends AbstractC0292n7 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f12064a;

    /* renamed from: b, reason: collision with root package name */
    public final Window f12065b;

    public W(Window window) {
        this.f12064a = window.getInsetsController();
        this.f12065b = window;
    }

    @Override // O2.AbstractC0292n7
    public final void a(boolean z3) {
        Window window = this.f12065b;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f12064a.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f12064a.setSystemBarsAppearance(0, 16);
    }

    @Override // O2.AbstractC0292n7
    public final void b(boolean z3) {
        Window window = this.f12065b;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f12064a.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f12064a.setSystemBarsAppearance(0, 8);
    }
}
