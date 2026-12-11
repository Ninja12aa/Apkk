package D;

import android.os.Handler;
import java.util.concurrent.Executor;

/* renamed from: D.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0071b {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f1057a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f1058b;

    public C0071b(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f1057a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f1058b = handler;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0071b) {
            C0071b c0071b = (C0071b) obj;
            if (this.f1057a.equals(c0071b.f1057a) && this.f1058b.equals(c0071b.f1058b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f1057a.hashCode() ^ 1000003) * 1000003) ^ this.f1058b.hashCode();
    }

    public final String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f1057a + ", schedulerHandler=" + this.f1058b + "}";
    }
}
