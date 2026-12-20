package androidx.camera.core.impl;

import androidx.camera.core.InterfaceC1416c0;
import androidx.camera.core.L;

/* JADX INFO: compiled from: ImageAnalysisConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class l implements v<L>, o, S.p {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final d f13751Q = Config.a.a(L.b.class, "camerax.core.imageAnalysis.backpressureStrategy");

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final d f13752R = Config.a.a(Integer.TYPE, "camerax.core.imageAnalysis.imageQueueDepth");

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final d f13753S = Config.a.a(InterfaceC1416c0.class, "camerax.core.imageAnalysis.imageReaderProxyProvider");

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final d f13754T = Config.a.a(L.e.class, "camerax.core.imageAnalysis.outputImageFormat");

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final d f13755U = Config.a.a(Boolean.class, "camerax.core.imageAnalysis.onePixelShiftEnabled");

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final d f13756V = Config.a.a(Boolean.class, "camerax.core.imageAnalysis.outputImageRotationEnabled");

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final r f13757P;

    public l(r rVar) {
        this.f13757P = rVar;
    }

    @Override // androidx.camera.core.impl.t
    /* JADX INFO: renamed from: l */
    public final Config getF1124P() {
        return this.f13757P;
    }

    @Override // androidx.camera.core.impl.n
    public final int m() {
        return 35;
    }
}
