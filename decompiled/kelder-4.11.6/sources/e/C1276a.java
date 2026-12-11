package e;

import android.os.Build;
import android.window.BackEvent;

/* renamed from: e.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1276a {

    /* renamed from: a, reason: collision with root package name */
    public final float f8458a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8459b;

    /* renamed from: c, reason: collision with root package name */
    public final float f8460c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8461d;

    /* renamed from: e, reason: collision with root package name */
    public final long f8462e;

    public C1276a(S0.b navigationEvent) {
        kotlin.jvm.internal.l.f(navigationEvent, "navigationEvent");
        this.f8458a = navigationEvent.f3005c;
        this.f8459b = navigationEvent.f3006d;
        this.f8460c = navigationEvent.f3004b;
        this.f8461d = navigationEvent.f3003a;
        this.f8462e = navigationEvent.f3007e;
    }

    public final BackEvent a() {
        if (Build.VERSION.SDK_INT >= 36) {
            J1.a.q();
            return S0.j.d(this.f8458a, this.f8459b, this.f8460c, this.f8461d, this.f8462e);
        }
        J1.a.q();
        return J1.a.o(this.f8461d, this.f8458a, this.f8459b, this.f8460c);
    }

    public final String toString() {
        return "BackEventCompat(touchX=" + this.f8458a + ", touchY=" + this.f8459b + ", progress=" + this.f8460c + ", swipeEdge=" + this.f8461d + ", frameTimeMillis=" + this.f8462e + ')';
    }
}
