package w0;

import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public final class i0 extends h0 {
    @Override // Y2.J4
    public final void a(boolean z2) {
        Window window = this.f12347a;
        if (!z2) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
        } else {
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
        }
    }
}
