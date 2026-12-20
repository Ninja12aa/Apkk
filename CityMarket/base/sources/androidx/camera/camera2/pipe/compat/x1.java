package androidx.camera.camera2.pipe.compat;

import okhttp3.internal.connection.RealConnection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f13105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f13106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final G.g[] f13107c;

    static {
        int i10 = G.g.f2336b;
        f13105a = RealConnection.IDLE_CONNECTION_HEALTHY_NS;
        f13106b = 1800000000000L;
        f13107c = new G.g[]{G.g.a(120000000000L), G.g.a(300000000000L)};
    }
}
