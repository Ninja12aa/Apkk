package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: CameraXExecutors.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    private a() {
    }

    public static b a() {
        if (b.f13819a != null) {
            return b.f13819a;
        }
        synchronized (b.class) {
            try {
                if (b.f13819a == null) {
                    b.f13819a = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b.f13819a;
    }

    public static d b() {
        if (d.f13830b != null) {
            return d.f13830b;
        }
        synchronized (d.class) {
            try {
                if (d.f13830b == null) {
                    d.f13830b = new d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d.f13830b;
    }

    public static e c() {
        if (e.f13832b != null) {
            return e.f13832b;
        }
        synchronized (e.class) {
            try {
                if (e.f13832b == null) {
                    e.f13832b = new e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return e.f13832b;
    }

    public static c d() {
        if (f.f13835a != null) {
            return f.f13835a;
        }
        synchronized (f.class) {
            try {
                if (f.f13835a == null) {
                    f.f13835a = new c(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f.f13835a;
    }
}
