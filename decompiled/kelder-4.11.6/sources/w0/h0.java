package w0;

import Y2.J4;
import android.view.View;
import android.view.Window;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* loaded from: classes.dex */
public class h0 extends J4 {

    /* renamed from: a, reason: collision with root package name */
    public final Window f12347a;

    public h0(Window window) {
        this.f12347a = window;
    }

    @Override // Y2.J4
    public final void b(boolean z2) {
        Window window = this.f12347a;
        if (!z2) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
        } else {
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | UserMetadata.MAX_INTERNAL_KEY_SIZE);
        }
    }
}
