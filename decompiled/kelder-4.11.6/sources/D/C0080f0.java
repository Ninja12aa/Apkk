package D;

/* renamed from: D.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0080f0 implements a1, InterfaceC0084h0, I.h {

    /* renamed from: T, reason: collision with root package name */
    public static final C0073c f1099T;

    /* renamed from: U, reason: collision with root package name */
    public static final C0073c f1100U;

    /* renamed from: V, reason: collision with root package name */
    public static final C0073c f1101V;

    /* renamed from: W, reason: collision with root package name */
    public static final C0073c f1102W;

    /* renamed from: X, reason: collision with root package name */
    public static final C0073c f1103X;

    /* renamed from: Y, reason: collision with root package name */
    public static final C0073c f1104Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final C0073c f1105Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final C0073c f1106a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final C0073c f1107b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final C0073c f1108c0;

    /* renamed from: d0, reason: collision with root package name */
    public static final C0073c f1109d0;

    /* renamed from: S, reason: collision with root package name */
    public final C0111v0 f1110S;

    static {
        Class cls = Integer.TYPE;
        f1099T = new C0073c("camerax.core.imageCapture.captureMode", cls, null);
        f1100U = new C0073c("camerax.core.imageCapture.flashMode", cls, null);
        f1101V = new C0073c("camerax.core.imageCapture.captureBundle", B.B.class, null);
        f1102W = new C0073c("camerax.core.imageCapture.bufferFormat", Integer.class, null);
        f1103X = new C0073c("camerax.core.imageCapture.outputFormat", Integer.class, null);
        f1104Y = new C0073c("camerax.core.imageCapture.imageReaderProxyProvider", B.j0.class, null);
        f1105Z = new C0073c("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE, null);
        f1106a0 = new C0073c("camerax.core.imageCapture.flashType", cls, null);
        f1107b0 = new C0073c("camerax.core.imageCapture.jpegCompressionQuality", cls, null);
        f1108c0 = new C0073c("camerax.core.imageCapture.screenFlash", I.j.class, null);
        f1109d0 = new C0073c("camerax.core.useCase.isPostviewEnabled", Boolean.class, null);
    }

    public C0080f0(C0111v0 c0111v0) {
        this.f1110S = c0111v0;
    }

    @Override // D.F0
    public final S n() {
        return this.f1110S;
    }

    @Override // D.InterfaceC0082g0
    public final int p() {
        return ((Integer) f(InterfaceC0082g0.f1112g)).intValue();
    }
}
