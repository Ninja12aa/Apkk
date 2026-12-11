package X2;

import android.os.Handler;
import android.os.Looper;

/* renamed from: X2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0329u {
    public static G.b a() {
        if (G.b.f1664T != null) {
            return G.b.f1664T;
        }
        synchronized (G.b.class) {
            try {
                if (G.b.f1664T == null) {
                    G.b.f1664T = new G.b(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return G.b.f1664T;
    }

    public static G.g b() {
        if (G.g.f1675U != null) {
            return G.g.f1675U;
        }
        synchronized (G.g.class) {
            try {
                if (G.g.f1675U == null) {
                    G.g.f1675U = new G.g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return G.g.f1675U;
    }

    public static G.h c() {
        if (G.h.f1678U != null) {
            return G.h.f1678U;
        }
        synchronized (G.h.class) {
            try {
                if (G.h.f1678U == null) {
                    G.h.f1678U = new G.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return G.h.f1678U;
    }

    public static G.e d() {
        if (G.i.f1681a != null) {
            return G.i.f1681a;
        }
        synchronized (G.i.class) {
            try {
                if (G.i.f1681a == null) {
                    G.i.f1681a = new G.e(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return G.i.f1681a;
    }
}
