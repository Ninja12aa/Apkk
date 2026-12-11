package S0;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* loaded from: classes.dex */
public final class k extends f {

    /* renamed from: c, reason: collision with root package name */
    public final OnBackInvokedDispatcher f3031c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3032d;

    /* renamed from: e, reason: collision with root package name */
    public final OnBackInvokedCallback f3033e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3034f;

    public k(OnBackInvokedDispatcher onBackInvokedDispatcher, int i5) {
        this.f3031c = onBackInvokedDispatcher;
        this.f3032d = i5;
        this.f3033e = Build.VERSION.SDK_INT == 33 ? new l(0, this) : new m(this);
    }

    @Override // S0.f
    public final void b(boolean z2) {
        if (z2 && !this.f3034f) {
            this.f3031c.registerOnBackInvokedCallback(this.f3032d, this.f3033e);
            this.f3034f = true;
        } else {
            if (z2 || !this.f3034f) {
                return;
            }
            this.f3031c.unregisterOnBackInvokedCallback(this.f3033e);
            this.f3034f = false;
        }
    }
}
