package n0;

import O2.AbstractC0292n7;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class U extends AbstractC0292n7 {

    /* renamed from: a, reason: collision with root package name */
    public final Window f12063a;

    public U(Window window) {
        this.f12063a = window;
    }

    @Override // O2.AbstractC0292n7
    public final void b(boolean z3) {
        Window window = this.f12063a;
        if (z3) {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            return;
        }
        View decorView2 = window.getDecorView();
        decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
    }
}
