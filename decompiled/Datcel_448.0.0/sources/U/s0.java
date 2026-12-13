package U;

import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final class s0 extends r0 {
    @Override // a.AbstractC0345a
    public final void p(boolean z8) {
        if (!z8) {
            y(16);
            return;
        }
        Window window = this.f6713a;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(16 | decorView.getSystemUiVisibility());
    }
}
