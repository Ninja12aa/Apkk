package H;

import android.os.Handler;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0073f {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f1308a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f1309b;

    public C0073f(Executor executor, Handler handler) {
        if (executor != null) {
            this.f1308a = executor;
            if (handler != null) {
                this.f1309b = handler;
                return;
            }
            throw new NullPointerException("Null schedulerHandler");
        }
        throw new NullPointerException("Null cameraExecutor");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0073f) {
            C0073f c0073f = (C0073f) obj;
            if (this.f1308a.equals(c0073f.f1308a) && this.f1309b.equals(c0073f.f1309b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f1308a.hashCode() ^ 1000003) * 1000003) ^ this.f1309b.hashCode();
    }

    public final String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f1308a + ", schedulerHandler=" + this.f1309b + "}";
    }
}
