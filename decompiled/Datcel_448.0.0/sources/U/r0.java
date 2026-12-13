package U;

import a.AbstractC0345a;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public class r0 extends AbstractC0345a {

    /* renamed from: a, reason: collision with root package name */
    public final Window f6713a;

    public r0(Window window, i4.e eVar) {
        this.f6713a = window;
    }

    @Override // a.AbstractC0345a
    public final void q(boolean z8) {
        if (!z8) {
            y(8192);
            return;
        }
        Window window = this.f6713a;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(8192 | decorView.getSystemUiVisibility());
    }

    public final void y(int i9) {
        View decorView = this.f6713a.getDecorView();
        decorView.setSystemUiVisibility((~i9) & decorView.getSystemUiVisibility());
    }
}
