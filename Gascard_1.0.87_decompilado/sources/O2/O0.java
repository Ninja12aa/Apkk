package O2;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class O0 {
    public static J.a a() {
        if (J.a.f1505L != null) {
            return J.a.f1505L;
        }
        synchronized (J.a.class) {
            try {
                if (J.a.f1505L == null) {
                    J.a.f1505L = new J.a(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return J.a.f1505L;
    }

    public static J.e b() {
        if (J.e.f1514M != null) {
            return J.e.f1514M;
        }
        synchronized (J.e.class) {
            try {
                if (J.e.f1514M == null) {
                    J.e.f1514M = new J.e(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return J.e.f1514M;
    }

    public static J.f c() {
        if (J.f.f1517M != null) {
            return J.f.f1517M;
        }
        synchronized (J.f.class) {
            try {
                if (J.f.f1517M == null) {
                    J.f.f1517M = new J.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return J.f.f1517M;
    }

    public static J.c d() {
        if (J.g.f1520a != null) {
            return J.g.f1520a;
        }
        synchronized (J.g.class) {
            try {
                if (J.g.f1520a == null) {
                    J.g.f1520a = new J.c(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return J.g.f1520a;
    }
}
