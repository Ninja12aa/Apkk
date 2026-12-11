package B;

import D.C0073c;
import D.C0111v0;
import android.os.Handler;
import java.util.concurrent.Executor;
import s.C1725a;

/* loaded from: classes.dex */
public final class A implements I.l {

    /* renamed from: T, reason: collision with root package name */
    public static final C0073c f46T = new C0073c("camerax.core.appConfig.cameraFactoryProvider", C1725a.class, null);

    /* renamed from: U, reason: collision with root package name */
    public static final C0073c f47U = new C0073c("camerax.core.appConfig.deviceSurfaceManagerProvider", s.b.class, null);

    /* renamed from: V, reason: collision with root package name */
    public static final C0073c f48V = new C0073c("camerax.core.appConfig.useCaseConfigFactoryProvider", s.c.class, null);

    /* renamed from: W, reason: collision with root package name */
    public static final C0073c f49W = new C0073c("camerax.core.appConfig.cameraExecutor", Executor.class, null);

    /* renamed from: X, reason: collision with root package name */
    public static final C0073c f50X = new C0073c("camerax.core.appConfig.schedulerHandler", Handler.class, null);

    /* renamed from: Y, reason: collision with root package name */
    public static final C0073c f51Y = new C0073c("camerax.core.appConfig.minimumLoggingLevel", Integer.TYPE, null);

    /* renamed from: Z, reason: collision with root package name */
    public static final C0073c f52Z = new C0073c("camerax.core.appConfig.availableCamerasLimiter", C0033v.class, null);

    /* renamed from: a0, reason: collision with root package name */
    public static final C0073c f53a0 = new C0073c("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE, null);

    /* renamed from: b0, reason: collision with root package name */
    public static final C0073c f54b0 = new C0073c("camerax.core.appConfig.cameraProviderInitRetryPolicy", t0.class, null);

    /* renamed from: c0, reason: collision with root package name */
    public static final C0073c f55c0 = new C0073c("camerax.core.appConfig.quirksSettings", D.A0.class, null);

    /* renamed from: S, reason: collision with root package name */
    public final C0111v0 f56S;

    public A(C0111v0 c0111v0) {
        this.f56S = c0111v0;
    }

    @Override // D.F0
    public final D.S n() {
        return this.f56S;
    }

    public final C0033v q() {
        Object obj;
        try {
            obj = this.f56S.f(f52Z);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        return (C0033v) obj;
    }

    public final C1725a s() {
        Object obj;
        try {
            obj = this.f56S.f(f46T);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        return (C1725a) obj;
    }

    public final long v() {
        C0073c c0073c = f53a0;
        Object obj = -1L;
        C0111v0 c0111v0 = this.f56S;
        c0111v0.getClass();
        try {
            obj = c0111v0.f(c0073c);
        } catch (IllegalArgumentException unused) {
        }
        return ((Long) obj).longValue();
    }

    public final s.b w() {
        Object obj;
        try {
            obj = this.f56S.f(f47U);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        return (s.b) obj;
    }

    public final s.c x() {
        Object obj;
        try {
            obj = this.f56S.f(f48V);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        return (s.c) obj;
    }
}
