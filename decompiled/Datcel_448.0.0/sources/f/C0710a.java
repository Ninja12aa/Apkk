package f;

import U.AbstractC0295u;
import android.os.Build;
import android.window.BackEvent;

/* renamed from: f.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0710a {

    /* renamed from: a, reason: collision with root package name */
    public final float f11837a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11838b;

    /* renamed from: c, reason: collision with root package name */
    public final float f11839c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11840d;

    /* renamed from: e, reason: collision with root package name */
    public final long f11841e;

    public C0710a(BackEvent backEvent) {
        float l = AbstractC0295u.l(backEvent);
        float m = AbstractC0295u.m(backEvent);
        float h9 = AbstractC0295u.h(backEvent);
        int k2 = AbstractC0295u.k(backEvent);
        long b9 = Build.VERSION.SDK_INT >= 36 ? V.f.b(backEvent) : 0L;
        this.f11837a = l;
        this.f11838b = m;
        this.f11839c = h9;
        this.f11840d = k2;
        this.f11841e = b9;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f11837a + ", touchY=" + this.f11838b + ", progress=" + this.f11839c + ", swipeEdge=" + this.f11840d + ", frameTimeMillis=" + this.f11841e + '}';
    }
}
