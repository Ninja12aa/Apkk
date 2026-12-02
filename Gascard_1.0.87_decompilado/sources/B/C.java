package B;

import H.C0075g;
import H.C0099s0;
import H.C0105v0;
import android.os.Handler;
import java.util.concurrent.Executor;
import s.C1638a;
import s.C1639b;
import s.C1640c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C implements L.l {

    /* renamed from: L, reason: collision with root package name */
    public static final C0075g f84L = new C0075g("camerax.core.appConfig.cameraFactoryProvider", C1638a.class, null);

    /* renamed from: M, reason: collision with root package name */
    public static final C0075g f85M = new C0075g("camerax.core.appConfig.deviceSurfaceManagerProvider", C1639b.class, null);

    /* renamed from: Q, reason: collision with root package name */
    public static final C0075g f86Q = new C0075g("camerax.core.appConfig.useCaseConfigFactoryProvider", C1640c.class, null);

    /* renamed from: X, reason: collision with root package name */
    public static final C0075g f87X = new C0075g("camerax.core.appConfig.cameraExecutor", Executor.class, null);

    /* renamed from: Y, reason: collision with root package name */
    public static final C0075g f88Y = new C0075g("camerax.core.appConfig.schedulerHandler", Handler.class, null);

    /* renamed from: Z, reason: collision with root package name */
    public static final C0075g f89Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final C0075g f90a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final C0075g f91b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final C0075g f92c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final C0075g f93d0;

    /* renamed from: e0, reason: collision with root package name */
    public static final C0075g f94e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final C0075g f95f0;

    /* renamed from: H, reason: collision with root package name */
    public final C0099s0 f96H;

    static {
        Class cls = Integer.TYPE;
        f89Z = new C0075g("camerax.core.appConfig.minimumLoggingLevel", cls, null);
        f90a0 = new C0075g("camerax.core.appConfig.availableCamerasLimiter", C0032u.class, null);
        f91b0 = new C0075g("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE, null);
        f92c0 = new C0075g("camerax.core.appConfig.cameraProviderInitRetryPolicy", v0.class, null);
        f93d0 = new C0075g("camerax.core.appConfig.quirksSettings", C0105v0.class, null);
        f94e0 = new C0075g("camerax.core.appConfig.configImplType", cls, null);
        f95f0 = new C0075g("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE, null);
    }

    public C(C0099s0 c0099s0) {
        this.f96H = c0099s0;
    }

    public final C0032u c() {
        return (C0032u) this.f96H.h(f90a0, null);
    }

    public final C1638a k() {
        return (C1638a) this.f96H.h(f84L, null);
    }

    public final long p() {
        return ((Long) this.f96H.h(f91b0, -1L)).longValue();
    }

    public final C1639b q() {
        return (C1639b) this.f96H.h(f85M, null);
    }

    public final C1640c r() {
        return (C1640c) this.f96H.h(f86Q, null);
    }

    @Override // H.InterfaceC0113z0
    public final H.U x() {
        return this.f96H;
    }
}
