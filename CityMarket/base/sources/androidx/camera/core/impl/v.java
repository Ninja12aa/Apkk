package androidx.camera.core.impl;

import N.O;
import N.Q;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.G;
import androidx.camera.core.U;
import androidx.camera.core.UseCase;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: UseCaseConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface v<T extends UseCase> extends S.o<T>, n {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final d f13838C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final d f13839D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final d f13840E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final d f13841F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final d f13842G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final d f13843H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final d f13844I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final d f13845J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final d f13846K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final d f13847L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final d f13848M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final d f13849N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final d f13850O;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final d f13851y = Config.a.a(SessionConfig.class, "camerax.core.useCase.defaultSessionConfig");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final d f13852z = Config.a.a(i.class, "camerax.core.useCase.defaultCaptureConfig");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final d f13836A = Config.a.a(SessionConfig.e.class, "camerax.core.useCase.sessionConfigUnpacker");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final d f13837B = Config.a.a(i.b.class, "camerax.core.useCase.captureConfigUnpacker");

    /* JADX INFO: compiled from: UseCaseConfig.java */
    public class a implements O.b {
        public a() {
        }

        @Override // N.O.b
        public final Q a(U.a aVar) {
            return new Q(aVar);
        }
    }

    /* JADX INFO: compiled from: UseCaseConfig.java */
    public interface b<T extends UseCase, C extends v<T>, B> extends G<T> {
        C c();
    }

    static {
        Class cls = Integer.TYPE;
        f13838C = Config.a.a(cls, "camerax.core.useCase.surfaceOccupancyPriority");
        f13839D = Config.a.a(cls, "camerax.core.useCase.sessionType");
        f13840E = Config.a.a(Range.class, "camerax.core.useCase.targetFrameRate");
        f13841F = Config.a.a(Boolean.class, "camerax.core.useCase.isStrictFrameRateRequired");
        f13842G = Config.a.a(Map.class, "camerax.core.useCase.resolutionToMaxFrameRate");
        Class cls2 = Boolean.TYPE;
        f13843H = Config.a.a(cls2, "camerax.core.useCase.zslDisabled");
        f13844I = Config.a.a(cls2, "camerax.core.useCase.highResolutionDisabled");
        f13845J = Config.a.a(UseCaseConfigFactory.CaptureType.class, "camerax.core.useCase.captureType");
        f13846K = Config.a.a(cls, "camerax.core.useCase.previewStabilizationMode");
        f13847L = Config.a.a(cls, "camerax.core.useCase.videoStabilizationMode");
        f13848M = Config.a.a(Boolean.class, "camerax.core.useCase.isVideoQualitySelectorDefault");
        f13849N = Config.a.a(O.b.class, "camerax.core.useCase.takePictureManagerProvider");
        f13850O = Config.a.a(StreamUseCase.class, "camerax.core.useCase.streamUseCase");
    }

    default StreamUseCase B() {
        StreamUseCase streamUseCase = (StreamUseCase) e(f13850O, StreamUseCase.DEFAULT);
        Objects.requireNonNull(streamUseCase);
        return streamUseCase;
    }

    default UseCaseConfigFactory.CaptureType D() {
        return (UseCaseConfigFactory.CaptureType) a(f13845J);
    }

    default int E() {
        return ((Integer) e(f13847L, 0)).intValue();
    }

    default int G(Size size) {
        Map map = (Map) e(f13842G, null);
        if (map == null || !map.containsKey(size)) {
            return Integer.MAX_VALUE;
        }
        Integer num = (Integer) map.get(size);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    default int H() {
        return ((Integer) e(f13839D, 0)).intValue();
    }

    default Range<Integer> J(Range<Integer> range) {
        return (Range) e(f13840E, range);
    }

    default int N() {
        return ((Integer) e(f13846K, 0)).intValue();
    }

    default boolean O() {
        Boolean bool = (Boolean) e(f13841F, Boolean.FALSE);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    default boolean P() {
        return b(f13840E);
    }

    default boolean R() {
        return ((Boolean) e(f13843H, Boolean.FALSE)).booleanValue();
    }

    default O.b o() {
        O.b bVar = (O.b) e(f13849N, new a());
        Objects.requireNonNull(bVar);
        return bVar;
    }

    default SessionConfig q() {
        return (SessionConfig) e(f13851y, null);
    }

    default int r() {
        return ((Integer) e(f13838C, 0)).intValue();
    }

    default SessionConfig.e t() {
        return (SessionConfig.e) e(f13836A, null);
    }

    default boolean u() {
        return ((Boolean) e(f13844I, Boolean.FALSE)).booleanValue();
    }

    default SessionConfig x() {
        return (SessionConfig) a(f13851y);
    }
}
