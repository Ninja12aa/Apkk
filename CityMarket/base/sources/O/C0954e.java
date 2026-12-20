package O;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: O.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AutoValue_CameraThreadConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class C0954e extends E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f5338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f5339b;

    public C0954e(Executor executor, Handler handler) {
        if (executor == null) {
            throw new NullPointerException("Null cameraExecutor");
        }
        this.f5338a = executor;
        if (handler == null) {
            throw new NullPointerException("Null schedulerHandler");
        }
        this.f5339b = handler;
    }

    @Override // O.E
    public final Executor a() {
        return this.f5338a;
    }

    @Override // O.E
    public final Handler b() {
        return this.f5339b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return this.f5338a.equals(e10.a()) && this.f5339b.equals(e10.b());
    }

    public final int hashCode() {
        return ((this.f5338a.hashCode() ^ 1000003) * 1000003) ^ this.f5339b.hashCode();
    }

    public final String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f5338a + ", schedulerHandler=" + this.f5339b + "}";
    }
}
