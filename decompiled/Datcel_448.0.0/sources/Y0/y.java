package Y0;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.Surface;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final C0322e f7789a;

    /* renamed from: b, reason: collision with root package name */
    public final w f7790b;

    /* renamed from: c, reason: collision with root package name */
    public final x f7791c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7792d;

    /* renamed from: e, reason: collision with root package name */
    public Surface f7793e;

    /* renamed from: f, reason: collision with root package name */
    public float f7794f;

    /* renamed from: g, reason: collision with root package name */
    public float f7795g;

    /* renamed from: h, reason: collision with root package name */
    public float f7796h;

    /* renamed from: i, reason: collision with root package name */
    public float f7797i;

    /* renamed from: j, reason: collision with root package name */
    public int f7798j;

    /* renamed from: k, reason: collision with root package name */
    public long f7799k;
    public long l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public long f7800n;

    /* renamed from: o, reason: collision with root package name */
    public long f7801o;

    /* renamed from: p, reason: collision with root package name */
    public long f7802p;

    /* renamed from: q, reason: collision with root package name */
    public long f7803q;

    public y(Context context) {
        DisplayManager displayManager;
        C0322e c0322e = new C0322e();
        c0322e.f7671a = new C0321d();
        c0322e.f7672b = new C0321d();
        c0322e.f7674d = -9223372036854775807L;
        this.f7789a = c0322e;
        w wVar = (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : new w(this, displayManager, 0);
        this.f7790b = wVar;
        this.f7791c = wVar != null ? x.f7784e : null;
        this.f7799k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.f7794f = -1.0f;
        this.f7797i = 1.0f;
        this.f7798j = 0;
    }

    public static void a(y yVar, Display display) {
        yVar.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            yVar.f7799k = refreshRate;
            yVar.l = (refreshRate * 80) / 100;
        } else {
            AbstractC1506a.A("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            yVar.f7799k = -9223372036854775807L;
            yVar.l = -9223372036854775807L;
        }
    }

    public final void b() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f7793e) == null || this.f7798j == Integer.MIN_VALUE || this.f7796h == 0.0f) {
            return;
        }
        this.f7796h = 0.0f;
        try {
            surface.setFrameRate(0.0f, 0);
        } catch (IllegalStateException e9) {
            AbstractC1506a.n("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        float f9;
        float f10;
        if (Build.VERSION.SDK_INT < 30 || this.f7793e == null) {
            return;
        }
        C0322e c0322e = this.f7789a;
        if (!c0322e.f7671a.a()) {
            f9 = this.f7794f;
        } else if (c0322e.f7671a.a()) {
            f9 = (float) (1.0E9d / (c0322e.f7671a.f7667e != 0 ? r2.f7668f / r4 : 0L));
        } else {
            f9 = -1.0f;
        }
        float f11 = this.f7795g;
        if (f9 == f11) {
            return;
        }
        if (f9 != -1.0f && f11 != -1.0f) {
            if (c0322e.f7671a.a()) {
                if ((c0322e.f7671a.a() ? c0322e.f7671a.f7668f : -9223372036854775807L) >= 5000000000L) {
                    f10 = 0.02f;
                    if (Math.abs(f9 - this.f7795g) < f10) {
                        return;
                    }
                }
            }
            f10 = 1.0f;
            if (Math.abs(f9 - this.f7795g) < f10) {
            }
        } else if (f9 == -1.0f && c0322e.f7675e < 30) {
            return;
        }
        this.f7795g = f9;
        d(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(boolean z8) {
        Surface surface;
        float f9;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f7793e) == null || this.f7798j == Integer.MIN_VALUE) {
            return;
        }
        try {
            if (this.f7792d) {
                float f10 = this.f7795g;
                if (f10 != -1.0f) {
                    f9 = f10 * this.f7797i;
                    if (z8 && this.f7796h == f9) {
                        return;
                    }
                    this.f7796h = f9;
                    surface.setFrameRate(f9, f9 != 0.0f ? 0 : 1);
                    return;
                }
            }
            surface.setFrameRate(f9, f9 != 0.0f ? 0 : 1);
            return;
        } catch (IllegalStateException e9) {
            AbstractC1506a.n("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e9);
            return;
        }
        f9 = 0.0f;
        if (z8) {
        }
        this.f7796h = f9;
    }
}
