package y3;

import android.app.Service;
import android.os.Build;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final Service f36284a;

    public k(Service service) {
        aa.k.f(service, "service");
        this.f36284a = service;
    }

    public final void a(boolean z10) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f36284a.stopForeground(1);
        } else {
            this.f36284a.stopForeground(z10);
        }
    }
}
