package t1;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f14675b;

    /* renamed from: c, reason: collision with root package name */
    private static final RootTelemetryConfiguration f14676c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    private RootTelemetryConfiguration f14677a;

    private f() {
    }

    public static synchronized f b() {
        f fVar;
        synchronized (f.class) {
            try {
                if (f14675b == null) {
                    f14675b = new f();
                }
                fVar = f14675b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public RootTelemetryConfiguration a() {
        return this.f14677a;
    }

    public final synchronized void c(RootTelemetryConfiguration rootTelemetryConfiguration) {
        if (rootTelemetryConfiguration == null) {
            this.f14677a = f14676c;
            return;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f14677a;
        if (rootTelemetryConfiguration2 != null && rootTelemetryConfiguration2.x0() >= rootTelemetryConfiguration.x0()) {
            return;
        }
        this.f14677a = rootTelemetryConfiguration;
    }
}
