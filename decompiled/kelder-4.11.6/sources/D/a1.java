package D;

import android.util.Range;
import u.C1754F;

/* loaded from: classes.dex */
public interface a1 extends I.l, InterfaceC0082g0 {

    /* renamed from: A, reason: collision with root package name */
    public static final C0073c f1046A;

    /* renamed from: B, reason: collision with root package name */
    public static final C0073c f1047B;

    /* renamed from: C, reason: collision with root package name */
    public static final C0073c f1048C;

    /* renamed from: s, reason: collision with root package name */
    public static final C0073c f1049s = new C0073c("camerax.core.useCase.defaultSessionConfig", Q0.class, null);

    /* renamed from: t, reason: collision with root package name */
    public static final C0073c f1050t = new C0073c("camerax.core.useCase.defaultCaptureConfig", O.class, null);

    /* renamed from: u, reason: collision with root package name */
    public static final C0073c f1051u = new C0073c("camerax.core.useCase.sessionConfigUnpacker", u.U.class, null);

    /* renamed from: v, reason: collision with root package name */
    public static final C0073c f1052v = new C0073c("camerax.core.useCase.captureConfigUnpacker", C1754F.class, null);

    /* renamed from: w, reason: collision with root package name */
    public static final C0073c f1053w;

    /* renamed from: x, reason: collision with root package name */
    public static final C0073c f1054x;

    /* renamed from: y, reason: collision with root package name */
    public static final C0073c f1055y;

    /* renamed from: z, reason: collision with root package name */
    public static final C0073c f1056z;

    static {
        Class cls = Integer.TYPE;
        f1053w = new C0073c("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        f1054x = new C0073c("camerax.core.useCase.targetFrameRate", Range.class, null);
        Class cls2 = Boolean.TYPE;
        f1055y = new C0073c("camerax.core.useCase.zslDisabled", cls2, null);
        f1056z = new C0073c("camerax.core.useCase.highResolutionDisabled", cls2, null);
        f1046A = new C0073c("camerax.core.useCase.captureType", c1.class, null);
        f1047B = new C0073c("camerax.core.useCase.previewStabilizationMode", cls, null);
        f1048C = new C0073c("camerax.core.useCase.videoStabilizationMode", cls, null);
    }

    default c1 i() {
        return (c1) f(f1046A);
    }

    default int j() {
        return ((Integer) g(f1048C, 0)).intValue();
    }

    default int r() {
        return ((Integer) g(f1047B, 0)).intValue();
    }
}
