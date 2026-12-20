package O;

import android.os.SystemClock;
import androidx.camera.core.C1436x;

/* JADX INFO: compiled from: CameraProviderExecutionState.java */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Throwable f5268c;

    public B(long j10, int i10, Throwable th) {
        this.f5267b = SystemClock.elapsedRealtime() - j10;
        if (th instanceof G.a) {
            this.f5266a = 2;
            this.f5268c = th;
            return;
        }
        if (!(th instanceof androidx.camera.core.f0)) {
            this.f5266a = 0;
            this.f5268c = th;
            return;
        }
        Throwable cause = th.getCause();
        th = cause != null ? cause : th;
        this.f5268c = th;
        if (th instanceof C1436x) {
            this.f5266a = 2;
        } else if (th instanceof IllegalArgumentException) {
            this.f5266a = 1;
        } else {
            this.f5266a = 0;
        }
    }
}
