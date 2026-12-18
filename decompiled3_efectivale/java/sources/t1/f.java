package t1;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f14673b;

    /* renamed from: c, reason: collision with root package name */
    private static final RootTelemetryConfiguration f14674c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    private RootTelemetryConfiguration f14675a;

    private f() {
    }

    public static synchronized f b() {
        f fVar;
        synchronized (f.class) {
            try {
                if (f14673b == null) {
                    f14673b = new f();
                }
                fVar = f14673b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public RootTelemetryConfiguration a() {
        return this.f14675a;
    }

    public final synchronized void c(RootTelemetryConfiguration rootTelemetryConfiguration) {
        if (rootTelemetryConfiguration == null) {
            this.f14675a = f14674c;
            return;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration2 = this.f14675a;
        if (rootTelemetryConfiguration2 != null && rootTelemetryConfiguration2.x0() >= rootTelemetryConfiguration.x0()) {
            return;
        }
        this.f14675a = rootTelemetryConfiguration;
    }
}
