package H;

import B.InterfaceC0021k0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0072e0 implements W0, InterfaceC0076g0, L.h {

    /* renamed from: L, reason: collision with root package name */
    public static final C0075g f1298L;

    /* renamed from: M, reason: collision with root package name */
    public static final C0075g f1299M;

    /* renamed from: Q, reason: collision with root package name */
    public static final C0075g f1300Q;

    /* renamed from: X, reason: collision with root package name */
    public static final C0075g f1301X;

    /* renamed from: Y, reason: collision with root package name */
    public static final C0075g f1302Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final C0075g f1303Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final C0075g f1304a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final C0075g f1305b0;

    /* renamed from: c0, reason: collision with root package name */
    public static final C0075g f1306c0;

    /* renamed from: H, reason: collision with root package name */
    public final C0099s0 f1307H;

    static {
        Class cls = Integer.TYPE;
        f1298L = new C0075g("camerax.core.imageCapture.captureMode", cls, null);
        f1299M = new C0075g("camerax.core.imageCapture.flashMode", cls, null);
        f1300Q = new C0075g("camerax.core.imageCapture.bufferFormat", Integer.class, null);
        f1301X = new C0075g("camerax.core.imageCapture.outputFormat", Integer.class, null);
        f1302Y = new C0075g("camerax.core.imageCapture.imageReaderProxyProvider", InterfaceC0021k0.class, null);
        f1303Z = new C0075g("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE, null);
        f1304a0 = new C0075g("camerax.core.imageCapture.flashType", cls, null);
        f1305b0 = new C0075g("camerax.core.imageCapture.screenFlash", L.i.class, null);
        f1306c0 = new C0075g("camerax.core.useCase.isPostviewEnabled", Boolean.class, null);
    }

    public C0072e0(C0099s0 c0099s0) {
        this.f1307H = c0099s0;
    }

    @Override // H.InterfaceC0074f0
    public final int A() {
        return ((Integer) b(InterfaceC0074f0.f1310g)).intValue();
    }

    @Override // H.InterfaceC0113z0
    public final U x() {
        return this.f1307H;
    }
}
