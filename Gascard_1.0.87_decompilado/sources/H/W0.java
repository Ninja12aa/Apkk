package H;

import android.util.Range;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface W0 extends L.l, InterfaceC0074f0 {

    /* renamed from: A, reason: collision with root package name */
    public static final C0075g f1237A;

    /* renamed from: B, reason: collision with root package name */
    public static final C0075g f1238B;

    /* renamed from: C, reason: collision with root package name */
    public static final C0075g f1239C;

    /* renamed from: D, reason: collision with root package name */
    public static final C0075g f1240D;

    /* renamed from: E, reason: collision with root package name */
    public static final C0075g f1241E;

    /* renamed from: F, reason: collision with root package name */
    public static final C0075g f1242F;

    /* renamed from: G, reason: collision with root package name */
    public static final C0075g f1243G;

    /* renamed from: I, reason: collision with root package name */
    public static final C0075g f1244I;

    /* renamed from: t, reason: collision with root package name */
    public static final C0075g f1245t = new C0075g("camerax.core.useCase.defaultSessionConfig", G0.class, null);

    /* renamed from: u, reason: collision with root package name */
    public static final C0075g f1246u = new C0075g("camerax.core.useCase.defaultCaptureConfig", S.class, null);

    /* renamed from: v, reason: collision with root package name */
    public static final C0075g f1247v = new C0075g("camerax.core.useCase.sessionConfigUnpacker", u.H.class, null);

    /* renamed from: w, reason: collision with root package name */
    public static final C0075g f1248w = new C0075g("camerax.core.useCase.captureConfigUnpacker", u.E.class, null);

    /* renamed from: x, reason: collision with root package name */
    public static final C0075g f1249x;

    /* renamed from: y, reason: collision with root package name */
    public static final C0075g f1250y;

    /* renamed from: z, reason: collision with root package name */
    public static final C0075g f1251z;

    static {
        Class cls = Integer.TYPE;
        f1249x = new C0075g("camerax.core.useCase.surfaceOccupancyPriority", cls, null);
        f1250y = new C0075g("camerax.core.useCase.sessionType", cls, null);
        f1251z = new C0075g("camerax.core.useCase.targetFrameRate", Range.class, null);
        f1237A = new C0075g("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class, null);
        Class cls2 = Boolean.TYPE;
        f1238B = new C0075g("camerax.core.useCase.zslDisabled", cls2, null);
        f1239C = new C0075g("camerax.core.useCase.highResolutionDisabled", cls2, null);
        f1240D = new C0075g("camerax.core.useCase.captureType", Y0.class, null);
        f1241E = new C0075g("camerax.core.useCase.previewStabilizationMode", cls, null);
        f1242F = new C0075g("camerax.core.useCase.videoStabilizationMode", cls, null);
        f1243G = new C0075g("camerax.core.useCase.takePictureManagerProvider", U0.class, null);
        f1244I = new C0075g("camerax.core.useCase.streamUseCase", J0.class, null);
    }

    default int D() {
        return ((Integer) h(f1241E, 0)).intValue();
    }

    default J0 j() {
        J0 j02 = (J0) h(f1244I, J0.DEFAULT);
        Objects.requireNonNull(j02);
        return j02;
    }

    default Y0 m() {
        return (Y0) b(f1240D);
    }
}
