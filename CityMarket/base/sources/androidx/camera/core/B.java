package androidx.camera.core;

import O.InterfaceC0967s;
import O.InterfaceC0968t;
import android.os.Handler;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.UseCaseConfigFactory;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CameraXConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class B implements S.o<CameraX> {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13417Q = Config.a.a(InterfaceC0968t.b.class, "camerax.core.appConfig.cameraFactoryProvider");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13418R = Config.a.a(InterfaceC0967s.a.class, "camerax.core.appConfig.deviceSurfaceManagerProvider");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13419S = Config.a.a(UseCaseConfigFactory.b.class, "camerax.core.appConfig.useCaseConfigFactoryProvider");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13420T = Config.a.a(Executor.class, "camerax.core.appConfig.cameraExecutor");

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13421U = Config.a.a(Handler.class, "camerax.core.appConfig.schedulerHandler");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13422V = Config.a.a(Integer.TYPE, "camerax.core.appConfig.minimumLoggingLevel");

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13423W = Config.a.a(C1435w.class, "camerax.core.appConfig.availableCamerasLimiter");

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13424X = Config.a.a(Long.TYPE, "camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming");

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13425Y = Config.a.a(o0.class, "camerax.core.appConfig.cameraProviderInitRetryPolicy");

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13426Z = Config.a.a(O.f0.class, "camerax.core.appConfig.quirksSettings");

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final androidx.camera.core.impl.d f13427a0 = Config.a.a(Boolean.TYPE, "camerax.core.appConfig.repeatingStreamForced");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final androidx.camera.core.impl.r f13428P;

    /* JADX INFO: compiled from: CameraXConfig.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.camera.core.impl.q f13429a;

        public a() {
            this(androidx.camera.core.impl.q.W());
        }

        private a(androidx.camera.core.impl.q qVar) {
            this.f13429a = qVar;
            androidx.camera.core.impl.d dVar = S.o.f6716c;
            Class cls = (Class) qVar.e(dVar, null);
            if (cls != null && !cls.equals(CameraX.class)) {
                throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
            }
            qVar.s(dVar, CameraX.class);
            androidx.camera.core.impl.d dVar2 = S.o.f6715b;
            if (qVar.e(dVar2, null) == null) {
                qVar.s(dVar2, CameraX.class.getCanonicalName() + "-" + UUID.randomUUID());
            }
        }

        public static a a(B b10) {
            return new a(androidx.camera.core.impl.q.X(b10));
        }
    }

    /* JADX INFO: compiled from: CameraXConfig.java */
    public interface b {
        B getCameraXConfig();
    }

    public B(androidx.camera.core.impl.r rVar) {
        this.f13428P = rVar;
    }

    public final C1435w V() {
        return (C1435w) this.f13428P.e(f13423W, null);
    }

    public final InterfaceC0968t.b W() {
        return (InterfaceC0968t.b) this.f13428P.e(f13417Q, null);
    }

    public final long X() {
        return ((Long) this.f13428P.e(f13424X, -1L)).longValue();
    }

    public final InterfaceC0967s.a Y() {
        return (InterfaceC0967s.a) this.f13428P.e(f13418R, null);
    }

    public final UseCaseConfigFactory.b Z() {
        return (UseCaseConfigFactory.b) this.f13428P.e(f13419S, null);
    }

    @Override // androidx.camera.core.impl.t
    /* JADX INFO: renamed from: l */
    public final Config getF1124P() {
        return this.f13428P;
    }
}
