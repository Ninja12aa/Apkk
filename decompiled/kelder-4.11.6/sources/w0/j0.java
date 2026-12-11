package w0;

import Y2.J4;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;

/* loaded from: classes.dex */
public class j0 extends J4 {

    /* renamed from: a, reason: collision with root package name */
    public final WindowInsetsController f12353a;

    /* renamed from: b, reason: collision with root package name */
    public final Window f12354b;

    public j0(Window window) {
        WindowInsetsController insetsController;
        insetsController = window.getInsetsController();
        this.f12353a = insetsController;
        this.f12354b = window;
    }

    @Override // Y2.J4
    public void a(boolean z2) {
        c(16, z2, 16);
    }

    @Override // Y2.J4
    public void b(boolean z2) {
        c(UserMetadata.MAX_INTERNAL_KEY_SIZE, z2, 8);
    }

    public final void c(int i5, boolean z2, int i6) {
        Window window = this.f12354b;
        if (window == null) {
            if (z2) {
                this.f12353a.setSystemBarsAppearance(i6, i6);
                return;
            } else {
                this.f12353a.setSystemBarsAppearance(0, i6);
                return;
            }
        }
        if (z2) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(i5 | decorView.getSystemUiVisibility());
        } else {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility((~i5) & decorView2.getSystemUiVisibility());
        }
    }
}
