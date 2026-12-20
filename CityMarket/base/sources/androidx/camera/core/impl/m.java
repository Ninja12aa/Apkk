package androidx.camera.core.impl;

import O.I;
import androidx.camera.core.InterfaceC1416c0;
import androidx.camera.core.U;

/* JADX INFO: compiled from: ImageCaptureConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class m implements v<U>, o, S.g {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final d f13758Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final d f13759R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final d f13760S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final d f13761T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final d f13762U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final d f13763V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final d f13764W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final d f13765X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final d f13766Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final d f13767Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final d f13768a0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final r f13769P;

    static {
        Class cls = Integer.TYPE;
        f13758Q = Config.a.a(cls, "camerax.core.imageCapture.captureMode");
        f13759R = Config.a.a(cls, "camerax.core.imageCapture.flashMode");
        f13760S = Config.a.a(I.class, "camerax.core.imageCapture.captureBundle");
        f13761T = Config.a.a(Integer.class, "camerax.core.imageCapture.bufferFormat");
        f13762U = Config.a.a(Integer.class, "camerax.core.imageCapture.outputFormat");
        Config.a.a(Integer.class, "camerax.core.imageCapture.maxCaptureStages");
        f13763V = Config.a.a(InterfaceC1416c0.class, "camerax.core.imageCapture.imageReaderProxyProvider");
        f13764W = Config.a.a(Boolean.TYPE, "camerax.core.imageCapture.useSoftwareJpegEncoder");
        f13765X = Config.a.a(cls, "camerax.core.imageCapture.flashType");
        Config.a.a(cls, "camerax.core.imageCapture.jpegCompressionQuality");
        f13766Y = Config.a.a(U.j.class, "camerax.core.imageCapture.screenFlash");
        f13767Z = Config.a.a(Z.c.class, "camerax.core.useCase.postviewResolutionSelector");
        f13768a0 = Config.a.a(Boolean.class, "camerax.core.useCase.isPostviewEnabled");
    }

    public m(r rVar) {
        this.f13769P = rVar;
    }

    @Override // androidx.camera.core.impl.t
    /* JADX INFO: renamed from: l */
    public final Config getF1124P() {
        return this.f13769P;
    }

    @Override // androidx.camera.core.impl.n
    public final int m() {
        return ((Integer) a(n.f13770l)).intValue();
    }
}
