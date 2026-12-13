package g5;

import android.hardware.display.DisplayManager;
import io.flutter.embedding.engine.FlutterJNI;
import j5.C0875m;
import java.util.Objects;

/* renamed from: g5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0765h implements e5.u {

    /* renamed from: f, reason: collision with root package name */
    public static C0765h f12196f;

    /* renamed from: t, reason: collision with root package name */
    public static Y0.w f12197t;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12198a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12199b;

    /* renamed from: c, reason: collision with root package name */
    public long f12200c;

    /* renamed from: d, reason: collision with root package name */
    public Object f12201d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f12202e;

    public /* synthetic */ C0765h(C0771n c0771n, C0764g c0764g, long j9, C0875m c0875m, int i9) {
        this.f12198a = i9;
        this.f12202e = c0771n;
        this.f12199b = c0764g;
        this.f12200c = j9;
        this.f12201d = c0875m;
    }

    public static C0765h a(DisplayManager displayManager, FlutterJNI flutterJNI) {
        if (f12196f == null) {
            f12196f = new C0765h(flutterJNI);
        }
        if (f12197t == null) {
            C0765h c0765h = f12196f;
            Objects.requireNonNull(c0765h);
            Y0.w wVar = new Y0.w(c0765h, displayManager, 1);
            f12197t = wVar;
            displayManager.registerDisplayListener(wVar, null);
        }
        if (f12196f.f12200c == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            f12196f.f12200c = (long) (1.0E9d / refreshRate);
            flutterJNI.setRefreshRateFPS(refreshRate);
        }
        return f12196f;
    }

    @Override // e5.u
    public void g(String str, String str2) {
        switch (this.f12198a) {
            case 0:
                b5.c c3 = C0771n.c(str, str2);
                C0771n c0771n = (C0771n) this.f12202e;
                C0764g c0764g = (C0764g) this.f12199b;
                C0771n.d(c0771n, "updateChildren", c0764g, c3);
                C0771n.e(c0771n, this.f12200c, c0764g, c3);
                c0771n.i((C0875m) this.f12201d, c3, c0764g);
                break;
            default:
                b5.c c9 = C0771n.c(str, str2);
                C0771n c0771n2 = (C0771n) this.f12202e;
                C0764g c0764g2 = (C0764g) this.f12199b;
                C0771n.d(c0771n2, "setValue", c0764g2, c9);
                C0771n.e(c0771n2, this.f12200c, c0764g2, c9);
                c0771n2.i((C0875m) this.f12201d, c9, c0764g2);
                break;
        }
    }

    public C0765h(FlutterJNI flutterJNI) {
        this.f12198a = 2;
        this.f12200c = -1L;
        this.f12201d = new io.flutter.view.q(this, 0L);
        this.f12202e = new io.flutter.view.b(this);
        this.f12199b = flutterJNI;
    }
}
